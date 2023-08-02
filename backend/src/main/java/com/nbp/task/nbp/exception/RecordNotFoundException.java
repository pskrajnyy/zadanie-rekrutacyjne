package com.nbp.task.nbp.exception;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RecordNotFoundException extends RuntimeException {

    public RecordNotFoundException(final String message) {
        super(message);
        log.error(message);
    }
}