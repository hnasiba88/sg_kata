/**
 * 
 */
package com.example.bank.application;

import com.example.bank.domain.DepositEvent;
import com.example.bank.infrastructure.*;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * @author nasiba_huseynova
 *
 */

public class AccountProjectionServiceTest {

	@Test
	void shouldIncreaseBalanceWhenDepositEventReceived() {
		ProjectionRepository repo = mock(ProjectionRepository.class);
		TransactionRepository transactionRepo = mock(TransactionRepository.class);
		ProjectionEntity entity = new ProjectionEntity();
		entity.setBalance(100);
		when(repo.findById(1L)).thenReturn(Optional.of(entity));
		AccountProjectionService service = new AccountProjectionService(repo, transactionRepo);
		service.onDeposit(new DepositEvent(200));
		assertEquals(300, entity.getBalance());
		verify(repo).save(entity);
		verify(transactionRepo).save(any());
	}
}
