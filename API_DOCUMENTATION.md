# Sakila Film Management API Documentation

## Tổng quan
API RESTful để quản lý film trong database Sakila với validation đầy đủ và documentation OpenAPI 3.

## Cài đặt và chạy

### 1. Khởi động Database
```bash
# Khởi động MySQL với Docker Compose
docker-compose up -d

# Kiểm tra database đã sẵn sàng
docker-compose logs mysql
```

### 2. Chạy ứng dụng Spring Boot
```bash
# Build và chạy ứng dụng
./mvnw spring-boot:run

# Hoặc sử dụng Maven wrapper
mvn spring-boot:run
```

### 3. Truy cập Swagger UI
- URL: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs

## API Endpoints (10 endpoints)

### 1. **GET /api/films** - Lấy danh sách phim
- **Mô tả**: Lấy tất cả phim với phân trang và sắp xếp
- **Parameters**:
  - `page` (int, default: 0): Số trang
  - `size` (int, default: 10): Kích thước trang
  - `sortBy` (string, default: "filmId"): Trường sắp xếp
  - `sortDir` (string, default: "asc"): Hướng sắp xếp (asc/desc)
- **Response**: Danh sách phim với thông tin phân trang

### 2. **GET /api/films/{id}** - Lấy phim theo ID
- **Mô tả**: Lấy thông tin chi tiết của một phim
- **Parameters**:
  - `id` (int): ID của phim
- **Response**: Thông tin chi tiết phim

### 3. **POST /api/films** - Tạo phim mới
- **Mô tả**: Tạo một phim mới với validation
- **Request Body**: FilmRequestDTO
- **Validation**:
  - `title`: Bắt buộc, tối đa 255 ký tự
  - `description`: Tối đa 1000 ký tự
  - `releaseYear`: Từ 1900 đến 2100
  - `languageId`: Bắt buộc, phải là số dương
  - `rentalDuration`: Từ 1 đến 365 ngày
  - `rentalRate`: Từ 0.0 đến 999.99
  - `length`: Từ 1 đến 9999 phút
  - `replacementCost`: Từ 0.0 đến 999.99
  - `rating`: G, PG, PG-13, R, NC-17
  - `specialFeatures`: Tối đa 255 ký tự

### 4. **PUT /api/films/{id}** - Cập nhật phim
- **Mô tả**: Cập nhật thông tin phim
- **Parameters**:
  - `id`: ID của phim cần cập nhật
- **Request Body**: FilmRequestDTO
- **Response**: Thông tin phim đã cập nhật

### 5. **DELETE /api/films/{id}** - Xóa phim
- **Mô tả**: Xóa phim theo ID
- **Parameters**:
  - `id`: ID của phim cần xóa
- **Response**: Thông báo xóa thành công

### 6. **POST /api/films/search** - Tìm kiếm phim
- **Mô tả**: Tìm kiếm phim với nhiều bộ lọc
- **Request Body**: FilmSearchDTO
- **Parameters**: page, size, sortBy, sortDir
- **Response**: Danh sách phim phù hợp

### 7. **GET /api/films/search/title?title={title}** - Tìm theo tiêu đề
- **Mô tả**: Tìm phim theo tiêu đề (không phân biệt hoa thường)
- **Parameters**:
  - `title`: Từ khóa tìm kiếm

### 8. **GET /api/films/search/rating?rating={rating}** - Tìm theo xếp hạng
- **Mô tả**: Tìm phim theo xếp hạng
- **Parameters**:
  - `rating`: G, PG, PG-13, R, NC-17

### 9. **GET /api/films/search/language?languageId={id}** - Tìm theo ngôn ngữ
- **Mô tả**: Tìm phim theo ngôn ngữ
- **Parameters**:
  - `languageId`: ID ngôn ngữ

### 10. **GET /api/films/search/year?releaseYear={year}** - Tìm theo năm phát hành
- **Mô tả**: Tìm phim theo năm phát hành
- **Parameters**:
  - `releaseYear`: Năm phát hành


## Validation Rules

### FilmRequestDTO Validation
- **title**: Bắt buộc, không được trống, tối đa 255 ký tự
- **description**: Tối đa 1000 ký tự
- **releaseYear**: Từ 1900 đến 2100
- **languageId**: Bắt buộc, phải là số dương
- **originalLanguageId**: Phải là số dương (nếu có)
- **rentalDuration**: Từ 1 đến 365 ngày
- **rentalRate**: Từ 0.0 đến 999.99, tối đa 3 chữ số thập phân và 2 chữ số sau dấu phẩy
- **length**: Từ 1 đến 9999 phút
- **replacementCost**: Từ 0.0 đến 999.99, tối đa 3 chữ số thập phân và 2 chữ số sau dấu phẩy
- **rating**: Chỉ chấp nhận: G, PG, PG-13, R, NC-17
- **specialFeatures**: Tối đa 255 ký tự

### FilmSearchDTO Validation
- **title**: Tối đa 255 ký tự
- **rating**: Chỉ chấp nhận: G, PG, PG-13, R, NC-17
- **languageId**: Phải là số dương
- **minReleaseYear/maxReleaseYear**: Từ 1900 đến 2100
- **minRentalRate/maxRentalRate**: Từ 0.0 đến 999.99
- **minLength/maxLength**: Từ 1 đến 9999 phút
- **minReplacementCost/maxReplacementCost**: Từ 0.0 đến 999.99
- **specialFeature**: Tối đa 255 ký tự

## Response Format

Tất cả API responses đều có format chuẩn:

```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "errors": null,
  "timestamp": "2024-01-01T12:00:00",
  "statusCode": 200
}
```

## Error Handling

- **400 Bad Request**: Dữ liệu đầu vào không hợp lệ
- **404 Not Found**: Không tìm thấy resource
- **500 Internal Server Error**: Lỗi server

## Testing với Postman

### 1. Import Collection
- Tạo collection mới trong Postman
- Import các request từ Swagger UI

### 2. Test Cases

#### Tạo phim mới
```http
POST http://localhost:8080/api/films
Content-Type: application/json

{
  "title": "Test Film",
  "description": "A test film description",
  "releaseYear": 2024,
  "languageId": 1,
  "rentalDuration": 3,
  "rentalRate": 4.99,
  "length": 120,
  "replacementCost": 19.99,
  "rating": "PG-13",
  "specialFeatures": "Trailers,Commentaries"
}
```

#### Tìm kiếm phim
```http
POST http://localhost:8080/api/films/search
Content-Type: application/json

{
  "title": "action",
  "rating": "PG-13",
  "minRentalRate": 2.0,
  "maxRentalRate": 6.0
}
```

#### Lấy danh sách phim
```http
GET http://localhost:8080/api/films?page=0&size=10&sortBy=title&sortDir=asc
```

## Database Schema

### Film Table
- `film_id` (PK): ID phim
- `title`: Tiêu đề phim
- `description`: Mô tả
- `release_year`: Năm phát hành
- `language_id` (FK): ID ngôn ngữ
- `original_language_id` (FK): ID ngôn ngữ gốc
- `rental_duration`: Thời gian cho thuê
- `rental_rate`: Giá cho thuê
- `length`: Độ dài phim
- `replacement_cost`: Chi phí thay thế
- `rating`: Xếp hạng
- `special_features`: Tính năng đặc biệt
- `last_update`: Thời gian cập nhật cuối

### Language Table
- `language_id` (PK): ID ngôn ngữ
- `name`: Tên ngôn ngữ
- `last_update`: Thời gian cập nhật cuối

## Troubleshooting

### Database Connection Issues
1. Kiểm tra Docker container đang chạy: `docker-compose ps`
2. Kiểm tra logs: `docker-compose logs mysql`
3. Kiểm tra kết nối: `docker exec -it sakila-mysql mysql -u sakila_user -p`

### Application Issues
1. Kiểm tra logs ứng dụng
2. Kiểm tra port 8080 có bị chiếm không
3. Kiểm tra database connection trong application.properties

### Validation Issues
1. Kiểm tra request body format
2. Kiểm tra các validation rules
3. Sử dụng Swagger UI để test với UI thân thiện
