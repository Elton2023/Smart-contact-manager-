package pkg;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import pkg.Repozitory.userRepo;
import pkg.entities.usar;

/** Runs the whole app on an in-memory database: public pages, access control, sign-up and login. */
@SpringBootTest
@AutoConfigureMockMvc
class ContactManagerApplicationTests {

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private userRepo userRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@MockBean
	private JavaMailSender mailSender;

	@Test
	void publicPagesAreReachable() throws Exception {
		mockMvc.perform(get("/home")).andExpect(status().isOk());
		mockMvc.perform(get("/signup")).andExpect(status().isOk());
		mockMvc.perform(get("/signin")).andExpect(status().isOk());
	}

	@Test
	void userPagesRequireLogin() throws Exception {
		mockMvc.perform(get("/user/index"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrlPattern("**/signin"));
	}

	@Test
	void signUpStoresHashedPasswordAndUserCanLogIn() throws Exception {
		mockMvc.perform(post("/registered")
				.param("name", "Jane")
				.param("email", "jane@example.com")
				.param("password", "secret123")
				.param("about", "Hi")
				.param("agreement", "true"))
				.andExpect(status().isOk());

		usar saved = userRepo.getUsarByEmail("jane@example.com");
		assertThat(saved).isNotNull();
		assertThat(saved.getPassword()).isNotEqualTo("secret123");
		assertThat(passwordEncoder.matches("secret123", saved.getPassword())).isTrue();
		assertThat(saved.getRole()).isEqualTo("ROLE_USER");

		mockMvc.perform(formLogin("/dologin").user("jane@example.com").password("secret123"))
				.andExpect(authenticated().withRoles("USER"));
	}

	@Test
	void signUpWithoutAcceptingTermsIsRejected() throws Exception {
		mockMvc.perform(post("/registered")
				.param("name", "Bob")
				.param("email", "bob@example.com")
				.param("password", "secret123")
				.param("agreement", "false"))
				.andExpect(status().isOk());

		assertThat(userRepo.getUsarByEmail("bob@example.com")).isNull();
	}
}
