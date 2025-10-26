package com.ehr.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

record ScheduleAppointmentRequest(String specialist, String urgency) {}
record SendNotificationRequest(String message) {}
record LogNoteRequest(String note) {}
record ActionResponse(String message) {}


@RestController
@RequestMapping("/actions")
class ActionController {

    @PostMapping("/{patientId}/schedule-appointment")
    public ResponseEntity<ActionResponse> scheduleAppointment(
            @PathVariable String patientId,
            @RequestBody ScheduleAppointmentRequest request) {

        System.out.println("API: Received 'schedule_appointment' request for patient: " + patientId);
        String specialist = request.specialist() != null ? request.specialist() : "a general physician";
        String urgency = request.urgency() != null ? request.urgency() : "a standard";

        String confirmationMessage = "Successfully scheduled " + urgency + " appointment for patient '"
                + patientId + "' with " + specialist + ".";

        System.out.println("API: Action successful. Confirmation: " + confirmationMessage);
        return ResponseEntity.ok(new ActionResponse(confirmationMessage));
    }

    @PostMapping("/{patientId}/send-notification")
    public ResponseEntity<ActionResponse> sendNotification(
            @PathVariable String patientId,
            @RequestBody SendNotificationRequest request) {

        System.out.println("API: Received 'send_notification' request for patient: " + patientId);
        String message = request.message() != null ? request.message() : "Please review your results.";

        String confirmationMessage = "Successfully sent notification to patient '" + patientId + "': '" + message + "'";

        System.out.println("API: Action successful. Confirmation: " + confirmationMessage);
        return ResponseEntity.ok(new ActionResponse(confirmationMessage));
    }

    @PostMapping("/{patientId}/log-note")
    public ResponseEntity<ActionResponse> logNote(
            @PathVariable String patientId,
            @RequestBody LogNoteRequest request) {

        System.out.println("API: Received 'log_note' request for patient: " + patientId);
        String note = request.note() != null ? request.note() : "No details provided.";

        String confirmationMessage = "Successfully logged note to EHR for patient '" + patientId + "': '" + note + "'";

        System.out.println("API: Action successful. Confirmation: " + confirmationMessage);
        return ResponseEntity.ok(new ActionResponse(confirmationMessage));
    }
}