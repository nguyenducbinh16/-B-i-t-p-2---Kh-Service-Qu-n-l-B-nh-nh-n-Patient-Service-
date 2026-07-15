package com.medical.patient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;  // 👈 THÊM IMPORT

@SpringBootApplication
@EnableDiscoveryClient  // 👈 THÊM ANNOTATION NÀY
public class PatientServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientServiceApplication.class, args);

        System.out.println("========================================");
        System.out.println("🏥 PATIENT SERVICE");
        System.out.println("✅ Đã khởi động thành công!");
        System.out.println("📌 Port: 8081");
        System.out.println("========================================");
        System.out.println("📋 API Endpoints:");
        System.out.println("  ✅ POST   /api/v1/patients");
        System.out.println("  ✅ GET    /api/v1/patients");
        System.out.println("  ✅ GET    /api/v1/patients/{id}");
        System.out.println("  ✅ PUT    /api/v1/patients/{id}");
        System.out.println("  ✅ DELETE /api/v1/patients/{id}");
        System.out.println("========================================");
    }
}