package Thyme_wizards;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@SpringBootTest
@AutoConfigureMockMvc
class ThymeWizardsApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void indexTemplateRendersSidebarFragments() throws Exception {
		mockMvc.perform(get("/")).andExpect(status().isOk());
	}

	@Test
	void teamsTemplateRendersSidebarFragments() throws Exception {
		mockMvc.perform(get("/teams/all")).andExpect(status().isOk());
	}

	@Test
	void usersTemplateRenders() throws Exception {
		mockMvc.perform(get("/users"))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("lang=\"en\"")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("name=\"lang\" onchange=\"this.form.submit()\"")))
				.andExpect(content().string(org.hamcrest.Matchers.not(org.hamcrest.Matchers.containsString("type=\"submit\""))))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Language")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Users</h1>")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Add user <!--.-->")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("</html>")));
	}

	@Test
	void usersPageRendersInFrenchWhenLanguageIsSelected() throws Exception {
		mockMvc.perform(get("/users").param("lang", "fr"))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("lang=\"fr\"")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Utilisateurs")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Ajouter un utilisateur <!--.-->")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Tableau de bord")));
	}

	@Test
	void userCreationFormRendersEnglishLabels() throws Exception {
		mockMvc.perform(get("/users/create"))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Create user</h1>")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Gender<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Male<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Female<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Other<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">First name<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Last name<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Email address<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Phone number<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Birthday<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("placeholder=\"YYYY-MM-DD\"")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Cancel<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Save<")));
	}

	@Test
	void userCreationFormRendersFrenchLabels() throws Exception {
		mockMvc.perform(get("/users/create").param("lang", "fr"))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Cr\u00E9er un utilisateur</h1>")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Genre<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Homme<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Femme<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Autre<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Pr\u00E9nom<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Nom de famille<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Adresse e-mail<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Num\u00E9ro de t\u00E9l\u00E9phone<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Date de naissance<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("placeholder=\"AAAA-MM-JJ\"")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Annuler<")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString(">Enregistrer<")));
	}

	@Test
	void selectedLanguagePersistsAcrossRequests() throws Exception {
		MvcResult result = mockMvc.perform(get("/users").param("lang", "fr"))
				.andExpect(status().isOk())
				.andReturn();
		MockHttpSession session = (MockHttpSession) result.getRequest().getSession(false);

		mockMvc.perform(get("/teams/all").session(session))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Équipes")));
	}
}
