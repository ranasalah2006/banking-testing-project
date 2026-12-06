package bank.tdd;

import bank.creditscore.CreditScoreService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Owner: Member 3 | TODO: write real tests FIRST (TDD01...), then remove @Disabled. */
class CreditScoreServiceTest {
    @Disabled("Remove once the feature rules are defined")
    @Test
    void highScoreIsEligible() {
        assertTrue(new CreditScoreService().isEligible(750));
    }
}
