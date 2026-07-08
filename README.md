# AI Destekli Teknik Mülakat Simülasyonu (Backend API)

Bu proje, yazılımcı adayları için teknik mülakat süreçlerini simüle etmeyi amaçlayan bir REST API mimarisidir. 

Şu an **MVP (Minimum Viable Product)** aşamasında olan bu sistem, adaylardan gelen teknik metin cevaplarını alıp, kurduğumuz iş kuralları (Rule-Based Engine) üzerinden anahtar kelime analizi yaparak puanlamakta ve geri bildirim dönmektedir.

## 🚀 Teknolojiler (Tech Stack)
* **Dil:** Java 17 / 21
* **Framework:** Spring Boot 3.x
* **Veritabanı:** H2 In-Memory Database
* **ORM:** Spring Data JPA / Hibernate
* **Proje Yönetimi:** Maven

## ⚙️ Kurulum ve Çalıştırma

Projeyi lokal ortamınızda çalıştırmak için harici bir veritabanı kurulumuna ihtiyaç yoktur.

1. Depoyu klonlayın:
   `git clone https://github.com/Bnymn9681/AI_Destekli_Mulakat_Simulasyonu.git`

2. Proje dizinine gidin ve Spring Boot uygulamasını başlatın:
   `./mvnw spring-boot:run`

3. Sunucu `localhost:8080` portunda çalışmaya başlayacaktır.

## 📡 API Kullanımı (Endpoint)

**POST** `/api/interviews/submit`

**Örnek İstek (Request Body - JSON):**
{
  "candidateId": 1,
  "questionId": 101,
  "answerText": "oop prensiplerinden encapsulation sistemin guvenligini saglar."
}

**Örnek Yanıt (Response - JSON):**
{
  "status": "success",
  "candidateId": 1,
  "questionId": 101,
  "aiScore": 85,
  "feedback": "Tebrikler, cevabiniz dogru."
}

## 🗺️ Yol Haritası (Roadmap)
- [ ] **Gerçek AI Entegrasyonu:** Mevcut kural tabanlı değerlendirme motorunun, asenkron bir Python mikroservisi veya doğrudan Büyük Dil Modeli (LLM) API'si ile değiştirilmesi.
- [ ] **Oturum (Session) Yönetimi:** Adayın önceki cevaplarına göre şekillenen dinamik follow-up (devam) sorularının sorulabileceği oturum mimarisinin kurulması.
- [ ] **Kalıcı Veritabanı:** Üretim (production) ortamı için MySQL / PostgreSQL geçişinin yapılması.