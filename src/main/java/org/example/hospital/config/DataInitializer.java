package org.example.hospital.config;

import org.example.hospital.entities.Consultation;
import org.example.hospital.entities.Medecin;
import org.example.hospital.entities.Patient;
import org.example.hospital.entities.Product;
import org.example.hospital.entities.RendezVous;
import org.example.hospital.entities.RendezVousStatus;
import org.example.hospital.entities.Specialite;
import org.example.hospital.repository.ConsultationRepository;
import org.example.hospital.repository.MedecinRepository;
import org.example.hospital.repository.PatientRepository;
import org.example.hospital.repository.RendezVousRepository;
import org.example.hospital.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner start(
            ProductService productService,
            PatientRepository patientRepository,
            MedecinRepository medecinRepository,
            RendezVousRepository rendezVousRepository,
            ConsultationRepository consultationRepository
    ) {
        return args -> {
            if (productService.findAll().isEmpty()) {
                productService.save(Product.builder().name("Laptop").price(8500).quantity(5).build());
                productService.save(Product.builder().name("Mouse").price(120).quantity(25).build());
                productService.save(Product.builder().name("Keyboard").price(300).quantity(12).build());
            }

            if (patientRepository.count() == 0) {
                Patient patient = patientRepository.save(Patient.builder()
                        .nom("Ahmed Ali")
                        .dateNaissance(LocalDate.of(1998, 5, 14))
                        .malade(true)
                        .build());

                Medecin medecin = medecinRepository.save(Medecin.builder()
                        .nom("Dr. Sarah")
                        .email("sarah@hospital.com")
                        .specialite(Specialite.CARDIOLOGIE)
                        .build());

                RendezVous rendezVous = rendezVousRepository.save(RendezVous.builder()
                        .dateRendezVous(LocalDateTime.now().plusDays(1))
                        .status(RendezVousStatus.PENDING)
                        .patient(patient)
                        .medecin(medecin)
                        .build());

                consultationRepository.save(Consultation.builder()
                        .dateConsultation(LocalDateTime.now())
                        .rapport("Consultation de test creee au demarrage.")
                        .rendezVous(rendezVous)
                        .build());
            }
        };
    }
}
