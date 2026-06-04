/**
 * 
 */
package com.example.bank.application;


import com.example.bank.domain.DepositEvent;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationEventPublisher;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


/**
 * @author nasiba_huseynova
 *
 */

public class AccountCommandServiceTest {

    @Test
    void shouldPublishDepositEvent() {
        ApplicationEventPublisher publisher = mock(ApplicationEventPublisher.class);
        AccountCommandService service = new AccountCommandService(publisher);
        service.deposit(1000);
        verify(publisher, times(1))
                .publishEvent(any(DepositEvent.class));
    }

    @Test
    void shouldThrowExceptionWhenAmountIsNegative() {
        ApplicationEventPublisher publisher = mock(ApplicationEventPublisher.class);
        AccountCommandService service = new AccountCommandService(publisher);
        assertThrows(IllegalArgumentException.class, () -> {
            service.deposit(-100);
        });
    }
}
