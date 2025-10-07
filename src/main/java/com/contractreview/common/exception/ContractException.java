package com.contractreview.common.exception;

import lombok.Getter;

@Getter
public class ContractException extends RuntimeException {
    // TODO 继承errorcode
    private final String errorCode;
    private final Object[] args;
    
    public ContractException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
        this.args = null;
    }
    
    public ContractException(String errorCode, String message, Object... args) {
        super(message);
        this.errorCode = errorCode;
        this.args = args;
    }
}