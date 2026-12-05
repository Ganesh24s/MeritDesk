package com.meritdesk;

import com.meritdesk.service.AuthService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(
    name = "meritdesk.reset.employee.passwords",
    havingValue = "true"
)public class EmployeePasswordResetRunner implements ApplicationRunner {

    private final AuthService authService;

@Value("${meritdesk.temp.password}")
    private String temporaryPassword;

    public EmployeePasswordResetRunner(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public void run(ApplicationArguments args) {
        System.out.println("EMPLOYEE PASSWORD RESET RUNNER STARTED");

    int count = authService.resetEmployeePasswords(temporaryPassword);

    System.out.println("Employee passwords reset successfully. Count: " + count);
    }
}