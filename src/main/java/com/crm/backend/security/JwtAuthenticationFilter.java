package com.crm.backend.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");

        // 1. Check if header exists and starts with Bearer
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        final String jwt = authHeader.substring(7);

        try {
            // 2. Validate Token
            if (!jwtService.isTokenValid(jwt)) {
                sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Invalid or Expired Token");
                return;
            }

            // 3. Extract Claims
            Long userId = jwtService.extractUserId(jwt);
            String role = jwtService.extractRole(jwt);

            if (userId == null) {
                sendErrorResponse(response, HttpServletResponse.SC_UNAUTHORIZED, "Invalid Token Payload: Missing UserId");
                return;
            }

            // 4. Create Authentication Object
            // We use userId as principal. 
            // We convert the role string to a GrantedAuthority (e.g., "ADMIN" -> "ROLE_ADMIN")
            SimpleGrantedAuthority authority = new SimpleGrantedAuthority(
                role != null ? "ROLE_" + role.toUpperCase() : "ROLE_USER"
            );

            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    userId,
                    null, // Credentials are not needed after validation
                    Collections.singletonList(authority)
            );

            // 5. Set Authentication in Context
            SecurityContextHolder.getContext().setAuthentication(authentication);

            log.debug("Authenticated user: {} with role: {}", userId, role);

        } catch (Exception e) {
            log.error("Cannot set user authentication: {}", e.getMessage());
            sendErrorResponse(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Authentication Error");
            return;
        }

        filterChain.doFilter(request, response);
    }

    private void sendErrorResponse(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // Simple JSON response
        String jsonResponse = String.format(
            "{\"valid\": false, \"statusCode\": %d, \"message\": \"%s\"}", 
            status, 
            message.replace("\"", "\\\"") // Escape quotes in message
        );
        
        response.getWriter().write(jsonResponse);
    }
}