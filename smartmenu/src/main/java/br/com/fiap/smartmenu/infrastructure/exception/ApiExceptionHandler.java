package br.com.fiap.smartmenu.infrastructure.exception;

import br.com.fiap.smartmenu.shared.domain.exception.EntidadeNaoEncontradaException;
import br.com.fiap.smartmenu.shared.domain.exception.RegraNegocioException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(RegraNegocioException.class)
    public ProblemDetail tratarRegraNegocio(RegraNegocioException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.UNPROCESSABLE_ENTITY,
                ex.getMessage()
        );
        problemDetail.setTitle("Erro de Regra de Negócio");
        return problemDetail;
    }

    @ExceptionHandler(EntidadeNaoEncontradaException.class)
    public ProblemDetail tratarEntidadeNaoEncontrada(EntidadeNaoEncontradaException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                ex.getMessage()
        );
        problemDetail.setTitle("Entidade não encontrada");
        return problemDetail;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail tratarErro(Exception ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ex.getMessage()
        );
        problemDetail.setTitle("Erro inesperado");
        return problemDetail;
    }

    //TODO caso o instace nao apareca diretamente a forma de popular ela seria assim
    /*
    *@ExceptionHandler(RegraNegocioException.class)
public ProblemDetail tratarRegraNegocio(
        RegraNegocioException ex,
        HttpServletRequest request) {

    ProblemDetail problemDetail =
            ProblemDetail.forStatusAndDetail(
                    HttpStatus.UNPROCESSABLE_ENTITY,
                    ex.getMessage()
            );

    problemDetail.setTitle(
            "Regra de negócio violada"
    );

    problemDetail.setInstance(
            URI.create(request.getRequestURI())
    );

    return problemDetail;
}
    */

}
