package ru.omstu.lab3.controller;

import ru.omstu.lab3.dto.*;
import ru.omstu.lab3.service.DataProcessingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/data")
public class DataExtractorController {

    private final DataProcessingService service;

    @Autowired // автоматическое внедрение сервисов парсинга
    public DataExtractorController(DataProcessingService service) {
        this.service = service;
    }

    @PostMapping("/extract")
    public DataResponse extract(@RequestBody DataRequest request) {

        try {
            String value = service.process(
                    request.getType(),
                    request.getData(),
                    request.getPath()
            );

            return DataResponse.success(value); // формируем ответ

        } catch (Exception e) {
            return DataResponse.error(e.getMessage());
        }
    }
}
