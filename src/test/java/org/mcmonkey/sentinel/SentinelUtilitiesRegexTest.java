package org.mcmonkey.sentinel;

import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SentinelUtilitiesRegexTest {

    @Test
    public void regexMatchingIsCaseInsensitiveAndCached() {
        Pattern first = SentinelUtilities.regexFor("guard");
        Pattern second = SentinelUtilities.regexFor("guard");
        assertSame(first, second);
        assertTrue(SentinelUtilities.isRegexTarget("Town Guard", "guard"));
        assertFalse(SentinelUtilities.isRegexTarget("Merchant", "guard"));
    }
}
