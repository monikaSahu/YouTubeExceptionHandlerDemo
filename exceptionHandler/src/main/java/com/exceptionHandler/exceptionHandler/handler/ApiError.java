package com.exceptionHandler.exceptionHandler.handler;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;

@Setter
@Getter
public class ApiError {
    private Integer errorCode;
    private String errorDesc;
    private Date date;

    public ApiError(Integer errorCode, String errorDesc, Date date) {
        super();
        this.errorCode = errorCode;
        this.errorDesc = errorDesc;
        this.date = date;
    }
}

