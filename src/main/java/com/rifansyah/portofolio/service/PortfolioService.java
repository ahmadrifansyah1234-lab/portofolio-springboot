package com.rifansyah.portofolio.service;

import com.rifansyah.portofolio.model.ContactMessage;
import com.rifansyah.portofolio.model.Education;
import com.rifansyah.portofolio.model.Profile;
import com.rifansyah.portofolio.model.Project;
import com.rifansyah.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PortfolioService {

    private final Profile profile;
    private final List<Skill> skills;
    private final List<Project> projects = new CopyOnWriteArrayList<>();
    private final List<ContactMessage> messages = new CopyOnWriteArrayList<>();
    private final AtomicLong projectSeq = new AtomicLong(1);
    private final AtomicLong messageSeq = new AtomicLong(1);

    public PortfolioService() {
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

        this.skills = List.of(
                new Skill("Microsoft Word", "Menengah", 75),
                new Skill("Microsoft Excel", "Menengah", 70),
                new Skill("Problem Solving", "Menengah", 75),
                new Skill("Pemrograman", "Dasar", 45),
                new Skill("Teamwork", "Menengah", 80)
        );

        projects.add(new Project(
                projectSeq.getAndIncrement(),
                "Sistem Pendataan Penjara (Mini CRUD)",
                "Aplikasi latihan CRUD untuk mencatat, menampilkan, memperbarui, dan menghapus data warga binaan serta blok hunian.",
                "Java, ArrayList"
        ));
        projects.add(new Project(
                projectSeq.getAndIncrement(),
                "Portofolio Web Retro Spring Boot",
                "Website portofolio pribadi dengan tampilan retro 8-bit, halaman Thymeleaf, dan REST API untuk proyek serta pesan kontak.",
                "Java, Spring Boot, Thymeleaf, CSS"
        ));
        projects.add(new Project(
                projectSeq.getAndIncrement(),
                "Sistem Peminjaman Kendaraan Kampus",
                "Aplikasi untuk mencatat data kendaraan kampus, pengajuan peminjaman oleh civitas akademika, dan jadwal pengembalian.",
                "Java, HTML, CSS"
        ));
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public List<Project> getAllProjects() {
        return projects;
    }

    public Optional<Project> getProjectById(Long id) {
        return projects.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

    public Project addProject(Project input) {
        Project created = new Project(
                projectSeq.getAndIncrement(),
                input.getJudul(),
                input.getDeskripsi(),
                input.getTeknologi()
        );
        projects.add(created);
        return created;
    }

    public Optional<Project> updateProject(Long id, Project input) {
        for (Project item : projects) {
            if (item.getId().equals(id)) {
                item.setJudul(input.getJudul());
                item.setDeskripsi(input.getDeskripsi());
                item.setTeknologi(input.getTeknologi());
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(item -> item.getId().equals(id));
    }

    public ContactMessage saveMessage(ContactMessage input) {
        ContactMessage saved = new ContactMessage(
                messageSeq.getAndIncrement(),
                input.getNama(),
                input.getEmail(),
                input.getPesan()
        );
        messages.add(saved);
        return saved;
    }

    public List<ContactMessage> getAllMessages() {
        return messages;
    }
}
