package br.com.securefinances.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> emailDuplicado(IllegalArgumentException erro){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(erro.getMessage());

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarErrosValidacao(MethodArgumentNotValidException erro){
        Map<String, String> erros = new HashMap<>();

        Map<String, Object> resposta = new HashMap<>();

        for (FieldError campo : erro.getBindingResult().getFieldErrors()) {
            erros.put(campo.getField(), campo.getDefaultMessage());
        }
        resposta.put("erros", erros);
        resposta.put("status", 400);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resposta);

    }

    @ExceptionHandler(ConstraintViolationException.class)
    public  ResponseEntity<Map<String, Object>> tratarMesAnoInvalidos(ConstraintViolationException erro){
        Map<String, String> erros = new HashMap<>();

        Map<String, Object> resposta = new HashMap<>();

        for (ConstraintViolation<?> campo : erro.getConstraintViolations()){
            erros.put(campo.getPropertyPath().toString(), campo.getMessage());
        }

        resposta.put("erros", erros);
        resposta.put("status", 400);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resposta);

    }

    @ExceptionHandler(CredenciaisInvalidasException.class)
    public ResponseEntity<String> tratarCredenciaisInvalidas(
            CredenciaisInvalidasException erro) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(erro.getMessage());
    }

    @ExceptionHandler(DatasAndUserInvalidosException.class)
    public ResponseEntity<String> tratarDatasReceitas(DatasAndUserInvalidosException erro){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro.getMessage());
    }

    @ExceptionHandler(ReceitaNAoEncontradaException.class)
    public ResponseEntity<String> tratarReceitaNaoEncontradas(ReceitaNAoEncontradaException erro){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro.getMessage());
    }

    @ExceptionHandler(DespesaNaoEncontradaException.class)
    public ResponseEntity<String> tratarDespesaNaoEncontradas(DespesaNaoEncontradaException erro){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro.getMessage());
    }


}
