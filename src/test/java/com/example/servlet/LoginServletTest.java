package com.example.servlet;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.io.StringWriter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LoginServletTest {

    @Test
    void supportsLoginFromBrowserGetRequest() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        HttpSession session = mock(HttpSession.class);
        StringWriter body = new StringWriter();
        when(request.getParameter("username")).thenReturn("admin");
        when(request.getParameter("password")).thenReturn("123456");
        when(request.getSession()).thenReturn(session);
        when(response.getWriter()).thenReturn(new PrintWriter(body));

        new LoginServlet().doGet(request, response);

        verify(session).setAttribute("user", "admin");
        assertEquals("登录成功", body.toString());
    }

    @Test
    void createsSessionAndReturnsSuccessForValidCredentials() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        HttpSession session = mock(HttpSession.class);
        StringWriter body = new StringWriter();
        when(request.getParameter("username")).thenReturn("admin");
        when(request.getParameter("password")).thenReturn("123456");
        when(request.getSession()).thenReturn(session);
        when(response.getWriter()).thenReturn(new PrintWriter(body));

        new LoginServlet().doPost(request, response);

        verify(session).setAttribute("user", "admin");
        assertEquals("登录成功", body.toString());
    }

    @Test
    void rejectsInvalidCredentialsWithoutCreatingSession() throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        StringWriter body = new StringWriter();
        when(request.getParameter("username")).thenReturn("admin");
        when(request.getParameter("password")).thenReturn("wrong");
        when(response.getWriter()).thenReturn(new PrintWriter(body));

        new LoginServlet().doPost(request, response);

        verify(request, never()).getSession();
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        assertEquals("账号或密码错误！", body.toString());
    }
}
