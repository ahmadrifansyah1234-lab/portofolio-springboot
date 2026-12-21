package com.rifansyah.portofolio.service;

import com.rifansyah.portofolio.model.ContactMessage;
import com.rifansyah.portofolio.model.Education;
import com.rifansyah.portofolio.model.Profile;
import com.rifansyah.portofolio.model.Project;
import com.rifansyah.portofolio.model.Skill;
import com.rifansyah.portofolio.repository.ContactMessageRepository;
import com.rifansyah.portofolio.repository.ProjectRepository;
import com.rifansyah.portofolio.repository.SkillRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {

    private final Profile profile;
    private final SkillRepository skillRepository;
    private final ProjectRepository projectRepository;
    private final ContactMessageRepository contactMessageRepository;

    public PortfolioService(SkillRepository skillRepository,
                            ProjectRepository projectRepository,
                            ContactMessageRepository contactMessageRepository) {
        this.skillRepository = skillRepository;
        this.projectRepository = projectRepository;
        this.contactMessageRepository = contactMessageRepository;

        List<Education> riwayat = List.of(
                new Education("SMP", "SMP N 3 Dumai", "2017 - 2020"),
                new Education("SMA", "SMA N 3 Dumai", "2020 - 2023"),
                new Education("D4 Teknologi Rekayasa Perangkat Lunak",
                        "Politeknik Kelapa Sawit Citra Widya Edukasi", "2025 - Sekarang")
        );

        this.profile = new Profile(
                "Ahmad Rifansyah Harahap",
                "202515013",
                "Teknologi Rekayasa Perangkat Lunak",
                "Politeknik Kelapa Sawit Citra Widya Edukasi",
                "/img/avatar.svg",
                "Mahasiswa Teknologi Rekayasa Perangkat Lunak di Politeknik Kelapa Sawit Citra Widya Edukasi. "
                        + "Fokus mempelajari logika pemrograman, pembuatan aplikasi CRUD, dan pengembangan web dengan Spring Boot.",
                "ahmadrifansyah1234@gmail.com",
                "https://github.com/ahmadrifansyah1234-lab",
                riwayat
        );
    }

    @PostConstruct
    public void seedData() {
        if (skillRepository.count() == 0) {
            skillRepository.saveAll(List.of(
                    new Skill("Microsoft Word", "Menengah", 75),
                    new Skill("Microsoft Excel", "Menengah", 70),
                    new Skill("Problem Solving", "Menengah", 75),
                    new Skill("Pemrograman", "Dasar", 45),
                    new Skill("Teamwork", "Menengah", 80)
            ));
        }

        if (projectRepository.count() == 0) {
            projectRepository.saveAll(List.of(
                    new Project(
                            null,
                            "Sistem Pendataan Penjara (Mini CRUD)",
                            "Aplikasi latihan CRUD untuk mencatat, menampilkan, memperbarui, dan menghapus data warga binaan serta blok hunian.",
                            "Java, ArrayList"
                    ),
                    new Project(
                            null,
                            "Portofolio Web Retro Spring Boot",
                            "Website portofolio pribadi dengan tampilan retro 8-bit, halaman Thymeleaf, dan REST API untuk proyek serta pesan kontak.",
                            "Java, Spring Boot, Thymeleaf, CSS"
                    ),
                    new Project(
                            null,
                            "Sistem Peminjaman Kendaraan Kampus",
                            "Aplikasi untuk mencatat data kendaraan kampus, pengajuan peminjaman oleh civitas akademika, dan jadwal pengembalian.",
                            "Java, HTML, CSS"
                    )
            ));
        }
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Skill> getSkills() {
        return skillRepository.findAll();
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    public Project addProject(Project input) {
        Project created = new Project(
                null,
                input.getJudul(),
                input.getDeskripsi(),
                input.getTeknologi()
        );
        return projectRepository.save(created);
    }

    public Optional<Project> updateProject(Long id, Project input) {
        return projectRepository.findById(id).map(existing -> {
            existing.setJudul(input.getJudul());
            existing.setDeskripsi(input.getDeskripsi());
            existing.setTeknologi(input.getTeknologi());
            return projectRepository.save(existing);
        });
    }

    public boolean deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            return false;
        }
        projectRepository.deleteById(id);
        return true;
    }

    public ContactMessage saveMessage(ContactMessage input) {
        ContactMessage saved = new ContactMessage(
                null,
                input.getNama(),
                input.getEmail(),
                input.getPesan()
        );
        return contactMessageRepository.save(saved);
    }

    public List<ContactMessage> getAllMessages() {
        return contactMessageRepository.findAll();
    }
}
