package com.digitaltolk.translationmanagementservice;

import com.digitaltolk.translationmanagementservice.controller.AuthController;
import com.digitaltolk.translationmanagementservice.jwt.JwtRequest;
import com.digitaltolk.translationmanagementservice.jwt.JwtResponse;
import com.digitaltolk.translationmanagementservice.jwt.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.mockito.Mockito.*;
import static org.testng.AssertJUnit.assertNotNull;
import static org.testng.AssertJUnit.fail;

public class AuthControllerTest {

    private AuthenticationManager authManager;
    private JwtUtil jwtUtil;
    private AuthController controller;

    @BeforeMethod
    public void setup() {
        authManager = mock(AuthenticationManager.class);
        jwtUtil = new JwtUtil();
        controller = new AuthController();
        controller.authManager = authManager;
        controller.jwtUtil = jwtUtil;
    }

    @Test
    public void testLoginSuccess() throws Exception {
        JwtRequest request = new JwtRequest();
        request.setUsername("user");
        request.setPassword("password");

        Authentication auth = mock(Authentication.class);
        when(authManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(auth);

        JwtResponse response = controller.login(request);
        assertNotNull(response.getToken());
    }
    @Test
    public void testLoginFailure() {
        JwtRequest request = new JwtRequest();
        request.setUsername("user");
        request.setPassword("wrong");

        doThrow(new RuntimeException()).when(authManager)
                .authenticate(any(UsernamePasswordAuthenticationToken.class));

        try {
            controller.login(request);
            fail("Expected Exception");
        } catch (Exception e) {
            assertNotNull(e);
        }
    }
}