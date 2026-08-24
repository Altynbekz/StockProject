package spring.code.project.stockproject.exceptions;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException
{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
