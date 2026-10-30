package br.com.paulo.spring_boot_and_java.exception;

import java.time.LocalDateTime;

public record ExceptionResponse(LocalDateTime data, String mensagem, String detalhes) {
}
