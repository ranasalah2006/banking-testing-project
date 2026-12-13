
package banking.state;

import banking.Account;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class AccountStateTransitionTest {

    @ParameterizedTest
    @CsvSource({
        // Unverified
        "Unverified, Verify, Verified",
        "Unverified, Violation, Unverified",
        "Unverified, AdminAction, Closed",
        "Unverified, Appeal, Unverified",

        // Verified
        "Verified, Verify, Verified",
        "Verified, Violation, Suspended",
        "Verified, AdminAction, Closed",
        "Verified, Appeal, Verified",

        // Suspended
        "Suspended, Verify, Suspended",
        "Suspended, Violation, Suspended",
        "Suspended, AdminAction, Closed",
        "Suspended, Appeal, Verified",

        // Closed
        "Closed, Verify, Closed",
        "Closed, Violation, Closed",
        "Closed, AdminAction, Closed",
        "Closed, Appeal, Closed"
    })
    void testStateTransitions(
            String initialStatus,
            String trigger,
            String expectedStatus) {

        // Arrange
        Account account =
            new Account("ACC-1001", 1000, initialStatus);

        // Act
        account.updateStatus(trigger);

        // Assert
        assertEquals(
            expectedStatus,
            account.getStatus(),
            "Incorrect transition from " +
            initialStatus + " using " + trigger
        );
    }

    @org.junit.jupiter.api.Test
    void invalidTriggerDoesNotChangeState() {

        Account account =
            new Account("ACC-1001", 1000, "Verified");

        account.updateStatus("InvalidEvent");

        assertEquals("Verified", account.getStatus());
    }
}
