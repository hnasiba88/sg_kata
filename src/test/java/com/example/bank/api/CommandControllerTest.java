/**
 * 
 */
package com.example.bank.api;

import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import com.example.bank.application.AccountCommandService;

/**
 * @author nasiba_huseynova
 *
 */

@WebMvcTest(CommandController.class)
@AutoConfigureMockMvc(addFilters = false)
public class CommandControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private AccountCommandService service;

	@Test
	public void shouldCallDepositEndpoint() throws Exception {
		mockMvc.perform(post("/account/deposit").param("amount", "1000")).andExpect(status().isOk());
		verify(service).deposit(1000);
	}
}
