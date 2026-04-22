package com.hms.user.UserMS.utility;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ErrorInfo  {

    private String errorMessage;
    private Integer errorCode;
    private LocalDateTime timeStamp;

}
