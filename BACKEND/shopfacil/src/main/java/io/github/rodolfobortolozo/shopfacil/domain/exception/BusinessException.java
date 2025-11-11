package io.github.rodolfobortolozo.shopfacil.domain.exception;

public class BusinessException extends RuntimeException{

    private Long errorCode = 0L;

    public BusinessException(){
        super();
    }

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Long errorCode){
        super(message);
        this.errorCode = errorCode;
    }


    public Long getErrorCode(){
        return errorCode;
    }
}
