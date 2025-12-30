# FSWEB-s19-Challenge — Twitter API

## Hedef
Bu projenin amacı, Spring Boot ile öğrendiğimiz tüm konuları pratik etmek için bir Backend projesi tasarlamaktır.  
“Twitter uygulamasını biz yazsaydık nasıl yazardık?” sorusunu **Design (tasarım)** ve **Implementation (uygulama)** açısından test etmektir.

---

## Fonksiyonel Zorunluluklar
- Proje **Spring Boot** ile geliştirilecektir.
- Veritabanı **PostgreSQL** olacaktır.
- Backend URL: `http://localhost:3000`

---

## Endpoint Zorunlulukları

### EASY
- `http://localhost:3000/tweet` **[POST]**  
  Tweet oluşturur ve veritabanına kaydeder.  
  Tweet’in hangi kullanıcıya ait olduğu mutlaka tutulmalıdır.  
  **Anonymous tweet olmayacaktır** (tweet bir user’a bağlı olmak zorundadır).

- `http://localhost:3000/tweet/findByUserId` **[GET]**  
  Bir kullanıcının tüm tweetlerini döndürür.

- `http://localhost:3000/tweet/findById` **[GET]**  
  Bir tweet için tüm bilgileri döndürür.

- `http://localhost:3000/tweet/:id` **[PUT]**  
  Bir tweet üzerinde değiştirilecek kısımları update eder.

- `http://localhost:3000/tweet/:id` **[DELETE]**  
  Id bilgisi verilen tweeti siler.  
  **Sadece tweet sahibi ilgili tweeti silebilmelidir.**

---

### MEDIUM
- `http://localhost:3000/comment/` **[POST]**  
  Bir tweete, bir kullanıcı tarafından yorum yazılmasını sağlar.

- `http://localhost:3000/comment/:id` **[PUT]**  
  Bir tweete bir kullanıcı tarafından yapılan yorumun update edilmesini sağlar.

- `http://localhost:3000/comment/:id` **[DELETE]**  
  Bir tweete bir kullanıcı tarafından yapılan yorumun silinmesini sağlar.  
  **Sadece tweet sahibi veya yorum sahibi ilgili yorumu silebilmelidir.**

- `http://localhost:3000/like/` **[POST]**  
  Bir tweete bir kullanıcı tarafından like atılmasını sağlar.

- `http://localhost:3000/dislike/` **[POST]**  
  Bir tweete bir kullanıcı tarafından like atıldıysa bunun silinmesini sağlar.  
  (dislike = like kaldırma)

---

### HARD
- `http://localhost:3000/retweet/` **[POST]**  
  Bir tweetin bir kullanıcı tarafından retweet edilmesini sağlar.  
  (Twitter’daki retweet özelliği örnek alınarak test edilir.)

- `http://localhost:3000/retweet/:id` **[DELETE]**  
  Retweet edilmiş bir tweetin silinmesi sağlanmalıdır.

---

## Mimari Zorunluluklar
- API hazırlanırken önce `tweet`, `user`, `comment`, `like`, `retweet` özelliklerini ekleyebilmek için  
  veritabanının nasıl olması gerektiği tasarlanacaktır.  
  **Veritabanı dizaynı proje için ilk adımdır.**

- Sistem **katmanlı mimari** ile tasarlanmalıdır:  
  **Controller / Service / Repository / Entity**

- Sistem için tek bir merkezden **Global Exception Handling** yapılmalıdır.

- **Entity** katmanı üzerinde veritabanına gidecek field’lar için **validasyon** yapılmalıdır.  
  (Örn: `@NotBlank`, `@Size`, `@Email`)

- **Dependency Injection (DI)** kurallarına uyulmalıdır.

- Yukarıdaki endpointlere ek olarak şu endpointler de olmalıdır:  
  - `/register`  
  - `/login`  
  Security katmanı **Spring Security** kullanılarak yönetilmelidir.

- Projede yazılmış fonksiyonların **%30’u için Unit Test** yazılması beklenmektedir.

---
