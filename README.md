# Book API — الوظيفة العملية الثالثة (الطبقات + CI + Docker)

Web API بسيط لإدارة الكتب (Spring Boot + Maven، Java 17)، يخزّن البيانات في List داخل الذاكرة.

## البنية (ثلاث طبقات، الربط عبر Interface وحقن الاعتمادية في الـ constructor)

```
BookController  ──►  BookService (interface)  ──►  BookRepository (interface)
  (العرض)             BookServiceImpl (المنطق)       InMemoryBookRepository (البيانات)
```

- الـ Controller يتعامل مع `BookService` فقط ولا يصل إلى الـ Repository.
- التحقق (العنوان/المؤلف) في `BookServiceImpl`، وتحويل الأخطاء إلى 400/404 في `GlobalExceptionHandler`.

## نقاط النهاية

| العملية | الطلب | النتيجة |
|---|---|---|
| عرض كل الكتب | `GET /api/books` | 200 + قائمة JSON |
| إضافة كتاب | `POST /api/books` | 201 + الكتاب (مع id) — أو 400 إذا العنوان/المؤلف فارغ |
| حذف كتاب | `DELETE /api/books/{id}` | 204 — أو 404 إذا غير موجود |

## التشغيل عبر Docker (المطلوب)

```bash
docker compose up --build
```

التطبيق يعمل على `http://localhost:8080`.

## التشغيل بدون Docker

```bash
mvn -B package
java -jar target/app.jar
```

## أمثلة اختبار

### PowerShell (Windows)

```powershell
# عرض كل الكتب في جدول واضح
Invoke-RestMethod -Uri "http://localhost:8080/api/books" -Method Get |
  Format-Table id, title, author, isbn, publishedYear -AutoSize

# إضافة كتاب
$body = @{
  title = "Clean Code"
  author = "Robert C. Martin"
  isbn = "9780132350884"
  publishedYear = 2008
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/books" `
  -Method Post -ContentType "application/json" -Body $body

# حذف الكتاب رقم 1
Invoke-RestMethod -Uri "http://localhost:8080/api/books/1" -Method Delete

# حذف كتاب غير موجود يعيد 404
Invoke-RestMethod -Uri "http://localhost:8080/api/books/999" -Method Delete
```

### Bash / curl

```bash
# عرض كل الكتب
curl -i http://localhost:8080/api/books

# إضافة كتاب
curl -i -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code","author":"Robert C. Martin","isbn":"9780132350884","publishedYear":2008}'

# حذف الكتاب رقم 1
curl -i -X DELETE http://localhost:8080/api/books/1

# حذف كتاب غير موجود يعيد 404
curl -i -X DELETE http://localhost:8080/api/books/999
```

## CI

الملف `.github/workflows/ci.yml` يعمل عند كل Push وينفّذ `mvn -B package`.

## الصور المطلوبة

- `screenshots/pipeline.png` — نجاح الـ Pipeline في GitHub Actions
- `screenshots/docker.png` — التطبيق يعمل عبر Docker ويستجيب
