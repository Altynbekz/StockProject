package spring.code.project.stockproject.advice;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice
public class APIResponse implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(Class<?> aClass, Class<?> aClass1) {
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body, org.springframework.http.MediaType mediaType, Class<?> aClass, Class<?> aClass1, org.springframework.http.server.ServerHttpRequest serverHttpRequest, org.springframework.http.server.ServerHttpResponse serverHttpResponse) {
        return null;
    }
}
