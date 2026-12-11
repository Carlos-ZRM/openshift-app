package com.bcore.poc;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Prints the full HTTP exchange for every request: request line, connection
 * info, all request headers, and the response status code, reason phrase and
 * all response headers, plus the processing time.
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class HttpLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        long start = System.currentTimeMillis();
        try {
            chain.doFilter(request, response);
        } finally {
            long elapsed = System.currentTimeMillis() - start;
            System.out.println(buildLog(request, response, elapsed));
        }
    }

    private String buildLog(HttpServletRequest req, HttpServletResponse res, long elapsed) {
        StringBuilder sb = new StringBuilder();
        String query = req.getQueryString() != null ? "?" + req.getQueryString() : "";

        sb.append("\n==================== HTTP REQUEST ====================\n");
        sb.append(req.getMethod()).append(' ').append(req.getRequestURI()).append(query)
          .append(' ').append(req.getProtocol()).append('\n');
        sb.append("Full URL        : ").append(req.getRequestURL()).append(query).append('\n');
        sb.append("Scheme          : ").append(req.getScheme()).append(" (secure=").append(req.isSecure()).append(")\n");
        sb.append("Remote          : ").append(req.getRemoteAddr()).append(':').append(req.getRemotePort())
          .append(" (host=").append(req.getRemoteHost()).append(")\n");
        sb.append("Local           : ").append(req.getLocalAddr()).append(':').append(req.getLocalPort())
          .append(" (name=").append(req.getLocalName()).append(")\n");
        sb.append("Server          : ").append(req.getServerName()).append(':').append(req.getServerPort()).append('\n');
        sb.append("Context path    : ").append(req.getContextPath()).append('\n');
        sb.append("Content-Type    : ").append(req.getContentType()).append('\n');
        sb.append("Content-Length  : ").append(req.getContentLengthLong()).append('\n');
        sb.append("Char encoding   : ").append(req.getCharacterEncoding()).append('\n');
        sb.append("Locale          : ").append(req.getLocale()).append('\n');
        sb.append("Session id      : ").append(req.getRequestedSessionId()).append('\n');

        sb.append("--- Request headers ---\n");
        Enumeration<String> names = req.getHeaderNames();
        if (names != null) {
            for (String name : Collections.list(names)) {
                for (String value : Collections.list(req.getHeaders(name))) {
                    sb.append(name).append(": ").append(value).append('\n');
                }
            }
        }

        if (!req.getParameterMap().isEmpty()) {
            sb.append("--- Request parameters ---\n");
            req.getParameterMap().forEach((k, v) -> sb.append(k).append(" = ").append(String.join(",", v)).append('\n'));
        }

        int status = res.getStatus();
        HttpStatus resolved = HttpStatus.resolve(status);
        sb.append("==================== HTTP RESPONSE ===================\n");
        sb.append("Status          : ").append(status).append(' ')
          .append(resolved != null ? resolved.getReasonPhrase() : "").append('\n');
        sb.append("Content-Type    : ").append(res.getContentType()).append('\n');
        sb.append("Duration        : ").append(elapsed).append(" ms\n");
        sb.append("--- Response headers ---\n");
        Collection<String> resNames = res.getHeaderNames();
        for (String name : resNames) {
            for (String value : res.getHeaders(name)) {
                sb.append(name).append(": ").append(value).append('\n');
            }
        }
        sb.append("======================================================");
        return sb.toString();
    }
}
