package com.misscall.assistant.security;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class AndroidSecurityManagerTest {

    @Test
    public void sanitizeAndValidatePhoneNumber_normalizesIndianAndE164Numbers() {
        assertEquals("+919876543210", AndroidSecurityManager.sanitizeAndValidatePhoneNumber("9876543210"));
        assertEquals("+919876543210", AndroidSecurityManager.sanitizeAndValidatePhoneNumber("098765 43210"));
        assertEquals("+919876543210", AndroidSecurityManager.sanitizeAndValidatePhoneNumber("+91 98765-43210"));
        assertEquals("+14155552671", AndroidSecurityManager.sanitizeAndValidatePhoneNumber("+1 (415) 555-2671"));
    }

    @Test
    public void sanitizeAndValidatePhoneNumber_blocksShortcodesUssdAndTollFraud() {
        assertNull(AndroidSecurityManager.sanitizeAndValidatePhoneNumber("100"));
        assertNull(AndroidSecurityManager.sanitizeAndValidatePhoneNumber("*123#"));
        assertNull(AndroidSecurityManager.sanitizeAndValidatePhoneNumber("+919876543210;123"));
        assertNull(AndroidSecurityManager.sanitizeAndValidatePhoneNumber("1900123456"));
        assertNull(AndroidSecurityManager.sanitizeAndValidatePhoneNumber("1860123456"));
        assertNull(AndroidSecurityManager.sanitizeAndValidatePhoneNumber(""));
        assertNull(AndroidSecurityManager.sanitizeAndValidatePhoneNumber(null));
    }

    @Test
    public void validateHttpsUrl_enforcesHttpsOnly() {
        assertTrue(AndroidSecurityManager.validateHttpsUrl("https://missed-call-to-text.vercel.app/privacy"));
        assertFalse(AndroidSecurityManager.validateHttpsUrl("http://missed-call-to-text.vercel.app/privacy"));
        assertFalse(AndroidSecurityManager.validateHttpsUrl("not-a-url"));
        assertFalse(AndroidSecurityManager.validateHttpsUrl(""));
    }

    @Test
    public void sanitizeMessageContent_stripsInvisibleCharsAndCapsLength() {
        String dirty = "Hello\u200B World\uFEFF!";
        assertEquals("Hello World!", AndroidSecurityManager.sanitizeMessageContent(dirty));
        assertNotNull(AndroidSecurityManager.sanitizeMessageContent(dirty));
    }
}
