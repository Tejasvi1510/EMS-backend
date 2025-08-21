package com.taskmanager.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthFilter extends OncePerRequestFilter{

	   @Autowired
	    private JwtUtils jwtUtils;
		
	    @Autowired
	    private CustomUserDetailsService detailsService;

	    @Autowired
	    private HandlerExceptionResolver handlerExceptionResolver;
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		  final String authHeader = request.getHeader("Authorization");
			 
	        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	            filterChain.doFilter(request, response);
	            return;
	        }
	        
	        
	        try {
	            final String jwt = authHeader.substring(7);
	            final String userEmail = jwtUtils.extractUsername(jwt);

	            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

	            if (userEmail != null && authentication == null) {
	                UserDetails userDetails = this.detailsService.loadUserByUsername(userEmail);

	                if (jwtUtils.isTokenValid(jwt, userDetails)) {
	                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
	                        userDetails,
	                        null,
	                        userDetails.getAuthorities()
	                    );

	                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                    SecurityContextHolder.getContext().setAuthentication(authToken);
	                }
	            }

	            filterChain.doFilter(request, response);
	            
	        } 
	        catch (ExpiredJwtException ex) {
	            // 🔴 Handle expired token explicitly
	            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	            response.setContentType("application/json");
	            response.getWriter().write("{\"statusCode\":401, \"message\":\"JWT token expired. Please log in again.\", \"error\":\"Unauthorized\"}");
	            response.getWriter().flush();
	        }
	        
	        catch (Exception exception) {
	            handlerExceptionResolver.resolveException(request, response, null, exception);
	        }
		
	     }

}
