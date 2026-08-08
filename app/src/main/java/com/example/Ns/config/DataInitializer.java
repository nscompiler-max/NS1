package com.example.Ns.config;

import com.example.Ns.entity.*;
import com.example.Ns.enums.*;
import com.example.Ns.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final CourseRepository courseRepository;
    private final CodingProblemRepository codingProblemRepository;
    private final AssessmentRepository assessmentRepository;
    private final AssessmentLogRepository assessmentLogRepository;
    private final UnansweredQueryRepository unansweredQueryRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            log.info("Starting Database Initial Seeding...");
            seedPlatformData();
            log.info("Database Seeding Completed Successfully.");
        } else {
            log.info("Database already contains user records. Skipping seeding.");
        }
    }

    private void seedPlatformData() {
        User admin = userRepository.save(User.builder()
                .userId("NS-2603")
                .fullName("N Satish Kumar")
                .mobileNumber("9876543210")
                .email("nsxy09@gmail.com")
                .password(passwordEncoder.encode("AdminPass123!"))
                .role(Role.ADMIN)
                .active(true)
                .build());

        User manager = userRepository.save(User.builder()
                .userId("NS-2604")
                .fullName("K Harini")
                .mobileNumber("9876543211")
                .email("harini.04904@gmail.com")
                .password(passwordEncoder.encode("ManagerPass123!"))
                .role(Role.MANAGER)
                .active(true)
                .build());

        User employee1 = userRepository.save(User.builder()
                .userId("NS-2601")
                .fullName("K Narendra")
                .mobileNumber("9876543212")
                .email("nsxy05@gmail.com")
                .password(passwordEncoder.encode("EmployeePass123!"))
                .role(Role.EMPLOYEE)
                .active(true)
                .build());

        User employee2 = userRepository.save(User.builder()
                .userId("NS-2609")
                .fullName("Y Naveen Kumar")
                .mobileNumber("9876543213")
                .email("royalnaveen988@gmail.com")
                .password(passwordEncoder.encode("EmployeePass123!"))
                .role(Role.EMPLOYEE)
                .active(true)
                .build());

        userRepository.save(User.builder()
                .userId("NS-2607")
                .fullName("C Ajay Kumar")
                .mobileNumber("9876543214")
                .email("ajay@example.com")
                .password(passwordEncoder.encode("ManagerPass123!"))
                .role(Role.MANAGER)
                .active(true)
                .build());

        taskRepository.saveAll(List.of(
                Task.builder()
                        .title("Setup Production Database Configuration")
                        .description("Configure PostgreSQL datasource properties for deployment")
                        .status(TaskStatus.IN_PROGRESS)
                        .assignedByUserId(admin.getUserId())
                        .assignedToUserId(employee1.getUserId())
                        .deadline(LocalDateTime.now().plusDays(5))
                        .build(),
                Task.builder()
                        .title("Implement User Management UI Screen")
                        .description("Build frontend user listing and role updates")
                        .status(TaskStatus.PENDING)
                        .assignedByUserId(manager.getUserId())
                        .assignedToUserId(employee2.getUserId())
                        .deadline(LocalDateTime.now().plusDays(10))
                        .build()));

        courseRepository.saveAll(List.of(
                Course.builder()
                        .title("Java Foundations")
                        .description("Core Java and backend programming concepts")
                        .track(Track.COMPUTER_SCIENCE)
                        .durationWeeks(4)
                        .roadmap("Week 1: Syntax\nWeek 2: OOP\nWeek 3: Collections\nWeek 4: Spring Boot")
                        .build(),
                Course.builder()
                        .title("Embedded Systems Basics")
                        .description("Electronics and embedded programming fundamentals")
                        .track(Track.ELECTRONICS)
                        .durationWeeks(6)
                        .roadmap("Week 1: Circuits\nWeek 2: Microcontrollers\nWeek 3: Sensors\nWeek 4: Control Systems\nWeek 5: Protocols\nWeek 6: Projects")
                        .build()));

        CodingProblem problem = codingProblemRepository.save(CodingProblem.builder()
                .title("Reverse a String")
                .statement("Write a function that reverses a string")
                .difficulty(Difficulty.EASY)
                .timeLimitMs(1000)
                .memoryLimitMb(256)
                .starterCode("public String reverse(String input) {\n    return input;\n}")
                .solutionTemplate("return new StringBuilder(input).reverse().toString();")
                .isPublic(true)
                .build());

        codingProblemRepository.save(problem);

        assessmentRepository.save(Assessment.builder()
                .title("Java Basics Assessment")
                .description("MCQ and coding review")
                .durationMinutes(30)
                .passThreshold(70)
                .active(true)
                .build());

        assessmentLogRepository.save(AssessmentLog.builder()
                .userId(employee1.getUserId())
                .assessmentId(1L)
                .eventType("STARTED")
                .details("Assessment started")
                .build());

        unansweredQueryRepository.save(UnansweredQuery.builder()
                .userId(employee2.getUserId())
                .question("How do I debug a NullPointerException in my Spring Boot service?")
                .resolved(false)
                .build());
    }
}