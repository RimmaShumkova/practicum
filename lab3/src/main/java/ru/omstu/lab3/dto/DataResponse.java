package ru.omstu.lab3.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL) // не включать поля со значением null
public class DataResponse {

    private String value; // значение, извлеченное из данных
    private String error;

    public static DataResponse success(String value) {
        DataResponse r = new DataResponse();
        r.value = value;
        return r;
    }

    public static DataResponse error(String error) {
        DataResponse r = new DataResponse();
        r.error = error;
        return r;
    }

    public String getValue() { return value; }
    public String getError() { return error; }
}
