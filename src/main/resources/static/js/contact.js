document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("contactForm");
    const statusEl = document.getElementById("formStatus");
    const submitBtn = document.getElementById("submitBtn");

    if (!form) {
        return;
    }

    form.addEventListener("submit", async (event) => {
        event.preventDefault();
        statusEl.className = "form-status";
        statusEl.textContent = "Mengirim pesan...";
        submitBtn.disabled = true;

        const payload = {
            nama: form.nama.value.trim(),
            email: form.email.value.trim(),
            pesan: form.pesan.value.trim()
        };

        try {
            const response = await fetch("/api/contact", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(payload)
            });

            const data = await response.json();

            if (response.status === 201) {
                statusEl.className = "form-status success";
                statusEl.textContent = "Pesan berhasil dikirim! Terima kasih, " + data.nama + ".";
                form.reset();
            } else if (response.status === 400 && data.errors) {
                const detail = Object.values(data.errors).join(" | ");
                statusEl.className = "form-status error";
                statusEl.textContent = "Validasi gagal: " + detail;
            } else {
                statusEl.className = "form-status error";
                statusEl.textContent = "Terjadi kesalahan saat mengirim pesan.";
            }
        } catch (err) {
            statusEl.className = "form-status error";
            statusEl.textContent = "Gagal terhubung ke server.";
        } finally {
            submitBtn.disabled = false;
        }
    });
});
