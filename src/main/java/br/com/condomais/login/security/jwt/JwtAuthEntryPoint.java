package br.com.condomais.login.security.jwt;

import br.com.condomais.compartilhado.DTO.ErrorResponseDto;
import tools.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component 
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {
    private final ObjectMapper objectMapper;

    public JwtAuthEntryPoint(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        System.out.println("=== AUTENTICAÇÃO RECUSADA ===");
        System.out.println("Requisição: " + request.getMethod() + " " + request.getRequestURI());
        
        ErrorResponseDto body = 
            new ErrorResponseDto(
                LocalDateTime.now(), 
                HttpStatus.UNAUTHORIZED.value(), 
                "Não autorizado", 
                "Autenticação necessária"
            );

        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        objectMapper.writeValue(response.getWriter(), body);
    }
}
