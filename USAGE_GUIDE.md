# Hướng dẫn sử dụng Sakila Film Management API

## Tổng quan
Hướng dẫn chi tiết về cách sử dụng các API endpoints để quản lý phim trong database Sakila.

## 1. Khởi động và truy cập

### 1.1. Khởi động ứng dụng
```bash
# Khởi động database
docker-compose up -d

# Khởi động ứng dụng
./mvnw spring-boot:run
```

### 1.2. Truy cập Swagger UI
- URL: http://localhost:8080/swagger-ui.html
- Giao diện thân thiện để test các API endpoints

## 2. CRUD Operations

### 2.1. Lấy danh sách phim (GET /api/films)

**Mô tả**: Lấy tất cả phim với phân trang và sắp xếp

**Parameters**:
- `page` (int, default: 0): Số trang (bắt đầu từ 0)
- `size` (int, default: 10): Số lượng phim mỗi trang
- `sortBy` (string, default: "filmId"): Trường sắp xếp
- `sortDir` (string, default: "asc"): Hướng sắp xếp (asc/desc)

**Ví dụ**:
```bash
# Lấy trang đầu tiên, 10 phim mỗi trang, sắp xếp theo title
curl "http://localhost:8080/api/films?page=0&size=10&sortBy=title&sortDir=asc"
```

**Response**:
```json
{
  "success": true,
  "message": "Films retrieved successfully",
  "data": {
    "content": [...],
    "pageable": {...},
    "totalElements": 1000,
    "totalPages": 100
  },
  "timestamp": "2024-01-01T12:00:00",
  "statusCode": 200
}
```

### 2.2. Lấy phim theo ID (GET /api/films/{id})

**Mô tả**: Lấy thông tin chi tiết của một phim

**Ví dụ**:
```bash
curl "http://localhost:8080/api/films/1"
```

**Response**:
```json
{
  "success": true,
  "message": "Film found",
  "data": {
    "filmId": 1,
    "title": "ACADEMY DINOSAUR",
    "description": "A Epic Drama of a Feminist And a Mad Scientist...",
    "releaseYear": 2006,
    "languageId": 1,
    "languageName": "English",
    "rentalDuration": 6,
    "rentalRate": 0.99,
    "length": 86,
    "replacementCost": 20.99,
    "rating": "PG",
    "specialFeatures": "Deleted Scenes,Behind the Scenes",
    "lastUpdate": "2006-02-15T05:03:42"
  },
  "timestamp": "2024-01-01T12:00:00",
  "statusCode": 200
}
```

### 2.3. Tạo phim mới (POST /api/films)

**Mô tả**: Tạo một phim mới với validation

**Request Body**:
```json
{
  "title": "New Test Film",
  "description": "A test film description",
  "releaseYear": 2024,
  "languageId": 1,
  "originalLanguageId": 1,
  "rentalDuration": 3,
  "rentalRate": 4.99,
  "length": 120,
  "replacementCost": 19.99,
  "rating": "PG-13",
  "specialFeatures": "Trailers,Commentaries"
}
```

**Ví dụ**:
```bash
curl -X POST "http://localhost:8080/api/films" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "New Test Film",
    "description": "A test film description",
    "releaseYear": 2024,
    "languageId": 1,
    "rentalDuration": 3,
    "rentalRate": 4.99,
    "length": 120,
    "replacementCost": 19.99,
    "rating": "PG-13",
    "specialFeatures": "Trailers,Commentaries"
  }'
```

**Validation Rules**:
- `title`: Bắt buộc, tối đa 255 ký tự
- `description`: Tối đa 1000 ký tự
- `releaseYear`: Từ 1900 đến 2100
- `languageId`: Bắt buộc, phải là số dương
- `rentalDuration`: Từ 1 đến 365 ngày
- `rentalRate`: Từ 0.0 đến 999.99
- `length`: Từ 1 đến 9999 phút
- `replacementCost`: Từ 0.0 đến 999.99
- `rating`: Chỉ chấp nhận: G, PG, PG-13, R, NC-17
- `specialFeatures`: Tối đa 255 ký tự

### 2.4. Cập nhật phim (PUT /api/films/{id})

**Mô tả**: Cập nhật thông tin phim

**Ví dụ**:
```bash
curl -X PUT "http://localhost:8080/api/films/1" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Film Title",
    "description": "Updated description",
    "releaseYear": 2024,
    "languageId": 1,
    "rentalDuration": 5,
    "rentalRate": 5.99,
    "length": 150,
    "replacementCost": 25.99,
    "rating": "R",
    "specialFeatures": "Trailers,Commentaries,Deleted Scenes"
  }'
```

### 2.5. Xóa phim (DELETE /api/films/{id})

**Mô tả**: Xóa phim theo ID

**Ví dụ**:
```bash
curl -X DELETE "http://localhost:8080/api/films/1"
```

## 3. Search Operations (5 endpoints)

### 3.1. Tìm kiếm nâng cao (POST /api/films/search)

**Mô tả**: Tìm kiếm phim với nhiều bộ lọc

**Request Body**:
```json
{
  "title": "action",
  "rating": "PG-13",
  "languageId": 1,
  "minRentalRate": 2.0,
  "maxRentalRate": 6.0
}
```

**Ví dụ**:
```bash
curl -X POST "http://localhost:8080/api/films/search?page=0&size=10&sortBy=title&sortDir=asc" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "action",
    "rating": "PG-13",
    "languageId": 1,
    "minRentalRate": 2.0,
    "maxRentalRate": 6.0
  }'
```

### 3.2. Tìm theo tiêu đề (GET /api/films/search/title)

**Mô tả**: Tìm phim theo tiêu đề (không phân biệt hoa thường)

**Ví dụ**:
```bash
curl "http://localhost:8080/api/films/search/title?title=action"
```

### 3.3. Tìm theo xếp hạng (GET /api/films/search/rating)

**Mô tả**: Tìm phim theo xếp hạng

**Ví dụ**:
```bash
curl "http://localhost:8080/api/films/search/rating?rating=PG-13"
```

### 3.4. Tìm theo ngôn ngữ (GET /api/films/search/language)

**Mô tả**: Tìm phim theo ngôn ngữ

**Ví dụ**:
```bash
curl "http://localhost:8080/api/films/search/language?languageId=1"
```

### 3.5. Tìm theo năm phát hành (GET /api/films/search/year)

**Mô tả**: Tìm phim theo năm phát hành

**Ví dụ**:
```bash
curl "http://localhost:8080/api/films/search/year?releaseYear=2006"
```

## 4. Error Handling

### 4.1. Validation Errors (400 Bad Request)

**Ví dụ lỗi validation**:
```json
{
  "success": false,
  "message": "Validation failed",
  "data": null,
  "errors": [
    "title: Title is required",
    "releaseYear: Release year must be at least 1900",
    "rating: Rating must be one of: G, PG, PG-13, R, NC-17"
  ],
  "timestamp": "2024-01-01T12:00:00",
  "statusCode": 400
}
```

### 4.2. Not Found Errors (404 Not Found)

**Ví dụ**:
```json
{
  "success": false,
  "message": "Film not found with ID: 99999",
  "data": null,
  "errors": null,
  "timestamp": "2024-01-01T12:00:00",
  "statusCode": 404
}
```

### 4.3. Internal Server Errors (500)

**Ví dụ**:
```json
{
  "success": false,
  "message": "Internal server error: Database connection failed",
  "data": null,
  "errors": null,
  "timestamp": "2024-01-01T12:00:00",
  "statusCode": 500
}
```

## 5. Testing với Postman

### 5.1. Import Collection
1. Mở Postman
2. Click "Import"
3. Chọn "Link" và nhập: `http://localhost:8080/api-docs`
4. Click "Import"

### 5.2. Test các endpoints
1. Chọn collection "Sakila Film Management API"
2. Chọn endpoint cần test
3. Điền thông tin request
4. Click "Send"
5. Kiểm tra response

### 5.3. Test với dữ liệu mẫu

**Tạo phim mới**:
```json
{
  "title": "The Matrix",
  "description": "A computer hacker learns about the true nature of reality",
  "releaseYear": 1999,
  "languageId": 1,
  "rentalDuration": 7,
  "rentalRate": 4.99,
  "length": 136,
  "replacementCost": 19.99,
  "rating": "R",
  "specialFeatures": "Trailers,Commentaries"
}
```

**Tìm kiếm phim**:
```json
{
  "title": "matrix",
  "rating": "R",
  "minReleaseYear": 1990,
  "maxReleaseYear": 2000
}
```

## 6. Best Practices

### 6.1. Pagination
- Luôn sử dụng pagination cho danh sách lớn
- Khuyến nghị: page=0, size=10-50
- Sử dụng sortBy và sortDir để sắp xếp

### 6.2. Search
- Sử dụng POST /api/films/search cho tìm kiếm phức tạp
- Sử dụng GET endpoints cho tìm kiếm đơn giản
- Kết hợp nhiều bộ lọc để có kết quả chính xác

### 6.3. Error Handling
- Luôn kiểm tra statusCode trong response
- Xử lý các lỗi validation một cách thân thiện
- Log lỗi để debug

### 6.4. Performance
- Sử dụng pagination để tránh load quá nhiều dữ liệu
- Cache kết quả tìm kiếm nếu có thể
- Sử dụng indexes cho các trường tìm kiếm thường xuyên

## 7. Advanced Usage

### 7.1. Batch Operations
```bash
# Tạo nhiều phim cùng lúc
for i in {1..5}; do
  curl -X POST "http://localhost:8080/api/films" \
    -H "Content-Type: application/json" \
    -d "{
      \"title\": \"Test Film $i\",
      \"description\": \"Test description $i\",
      \"releaseYear\": 2024,
      \"languageId\": 1,
      \"rentalDuration\": 3,
      \"rentalRate\": 4.99,
      \"length\": 120,
      \"replacementCost\": 19.99,
      \"rating\": \"PG-13\"
    }"
done
```

### 7.2. Data Export
```bash
# Export tất cả phim
curl "http://localhost:8080/api/films?page=0&size=1000" > films_export.json
```

### 7.3. Monitoring
```bash
# Kiểm tra health của API
curl "http://localhost:8080/api/films?page=0&size=1"

# Kiểm tra response time
time curl "http://localhost:8080/api/films?page=0&size=10"
```

## 8. Troubleshooting

### 8.1. Common Issues

**Lỗi kết nối database**:
```bash
# Kiểm tra MySQL container
docker-compose ps

# Restart container
docker-compose restart mysql
```

**Lỗi validation**:
- Kiểm tra format JSON
- Kiểm tra các validation rules
- Sử dụng Swagger UI để test

**Lỗi timeout**:
- Tăng timeout trong request
- Kiểm tra performance của database
- Sử dụng pagination

### 8.2. Debug Tips

**Enable SQL logging**:
```properties
# Trong application.properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Check database connection**:
```bash
# Kết nối vào MySQL
docker exec -it sakila-mysql mysql -u root -p123

# Kiểm tra tables
USE sakila;
SHOW TABLES;
SELECT COUNT(*) FROM film;
```

## 9. Security Considerations

### 9.1. Input Validation
- Tất cả input đều được validate
- Sử dụng DTOs để kiểm soát dữ liệu
- Tránh SQL injection với JPA

### 9.2. Error Information
- Không expose thông tin nhạy cảm trong error messages
- Log chi tiết cho debugging
- Return user-friendly error messages

### 9.3. Rate Limiting
- Cân nhắc implement rate limiting
- Monitor API usage
- Set up alerts cho unusual activity

## 10. Future Enhancements

### 10.1. Planned Features
- Authentication & Authorization
- Caching với Redis
- Full-text search
- File upload cho images
- API versioning

### 10.2. Performance Improvements
- Database indexing
- Query optimization
- Response compression
- CDN integration

## Liên hệ hỗ trợ

Nếu cần hỗ trợ thêm:
1. Kiểm tra [Setup Guide](./SETUP_GUIDE.md)
2. Tham khảo [API Documentation](./API_DOCUMENTATION.md)
3. Sử dụng Swagger UI để test
4. Kiểm tra logs chi tiết
