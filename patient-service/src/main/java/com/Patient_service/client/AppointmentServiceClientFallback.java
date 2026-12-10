package com.Patient_service.client;

import com.Patient_service.dto.AppointmentHistoryResponse;
import com.Patient_service.exception.ServiceUnavailableException;

import java.util.List;

public class AppointmentServiceClientFallback implements AppointmentServiceClient{

    @Override
    public List<AppointmentHistoryResponse> getAppointmentsByPatientId(Long patientId) {
        throw new ServiceUnavailableException("APPOINTMENT-SERVICE is unavailable");
    }
}
