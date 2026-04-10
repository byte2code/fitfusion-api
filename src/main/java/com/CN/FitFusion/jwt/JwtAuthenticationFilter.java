package com.CN.FitFusion.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.stereotype.Component;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtAuthenticationHelper jwtHelper;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
	    throws ServletException, IOException {

	String authHeader = request.getHeader("Authorization");
	String token = null;
	String username = null;

	if (authHeader != null && authHeader.startsWith("Bearer ")) {
	    token = authHeader.substring(7);
	    try {
		username = jwtHelper.extractUsername(token);
	    } catch (Exception e) {
		// token parsing issue
	    }
	}

	if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
	    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
	    if (jwtHelper.isTokenValid(token, userDetails)) {
		UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
			userDetails, null, userDetails.getAuthorities());
		SecurityContextHolder.getContext().setAuthentication(authentication);
	    }
	}
	filterChain.doFilter(request, response);
    }
}
