package com.digitaltolk.translationmanagementservice;

import com.digitaltolk.translationmanagementservice.jwt.JwtUtil;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.*;

public class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeMethod
    public void setup() {
        jwtUtil = new JwtUtil();
    }

    @Test
    public void testGenerateAndValidateToken() {
        String token = jwtUtil.generateToken("user");
        assertNotNull(token);
        assertEquals("user", jwtUtil.extractUsername(token));
        assertTrue(jwtUtil.validateToken(token, "user"));
    }
}
