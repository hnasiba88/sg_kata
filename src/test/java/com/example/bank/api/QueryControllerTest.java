/**
 * 
 */
package com.example.bank.api;

import com.example.bank.application.AccountProjectionService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * @author nasiba_huseynova
 *
 */

@WebMvcTest(QueryController.class)
@AutoConfigureMockMvc(addFilters = false)
public class QueryControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private AccountProjectionService service;

	@Test
	public void shouldReturnBalance() throws Exception {
		when(service.getBalance()).thenReturn(800);
		mockMvc.perform(get("/account/balance")).andExpect(status().isOk()).andExpect(content().string("800"));
	}
}
