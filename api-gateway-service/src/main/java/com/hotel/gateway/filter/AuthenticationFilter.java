package com.hotel.gateway.filter;

import com.hotel.gateway.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    @Autowired
    private RouteValidator validator;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthenticationFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return ((exchange, chain) -> {
            if (validator.isSecured.test(exchange.getRequest())) {
                if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
                    throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing authorization header");
                }

                String authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);
                if (authHeader != null && authHeader.startsWith("Bearer ")) {
                    authHeader = authHeader.substring(7);
                }
                
                try {
                    jwtUtil.validateToken(authHeader);
                    String role = jwtUtil.extractRole(authHeader);
                    
                    String path = exchange.getRequest().getURI().getPath();
                    String method = exchange.getRequest().getMethod().name();

                    // Permanent RBAC Logic
                    if (path.contains("/hotels") || path.contains("/rooms")) {
                        if (method.equalsIgnoreCase("POST") || method.equalsIgnoreCase("PUT") || method.equalsIgnoreCase("DELETE")) {
                            if (!isAdminOrManager(role)) {
                                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied: You do not have permission to modify these resources.");
                            }
                        }
                    }

                    // Propagate role to downstream
                    exchange = exchange.mutate()
                            .request(r -> r.header("role", role))
                            .build();
                            
                } catch (ResponseStatusException e) {
                    throw e;
                } catch (Exception e) {
                    throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication failed: " + e.getMessage());
                }
            }
            return chain.filter(exchange);
        });
    }

    private boolean isAdminOrManager(String role) {
        if (role == null) return false;
        String r = role.toUpperCase();
        return r.equals("ROLE_ADMIN") || r.equals("ADMIN") || r.equals("ROLE_MANAGER") || r.equals("MANAGER");
    }

    public static class Config {
    }
}
