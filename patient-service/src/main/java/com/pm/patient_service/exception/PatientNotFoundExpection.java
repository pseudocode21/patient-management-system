package com.pm.patient_service.exception;

import java.util.UUID;

public class PatientNotFoundExpection extends RuntimeException {
    public PatientNotFoundExpection(String message, UUID id) {
        super(message);
    }
}
