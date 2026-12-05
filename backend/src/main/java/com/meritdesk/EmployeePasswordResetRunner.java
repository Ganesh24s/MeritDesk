package com.meritdesk;

import com.meritdesk.service.AuthService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "MERITDESK_RESET_EMPLOYEE_PASSWORDS", havingValue = "true")
public class EmployeePasswordResetRunner implements ApplicationRunner {

    private final AuthService authService;

    @Value("${MERITDESK_TEMP_PASSWORD}")
    private String temporaryPassword;

    public EmployeePasswordResetRunner(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public void run(ApplicationArguments args) {
        int count = authService.resetEmployeePasswords(temporaryPassword);
        System.out.println("Employee passwords reset successfully. Count: " + count);
    }
}