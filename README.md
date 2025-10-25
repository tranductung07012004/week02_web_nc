# Sakila Film Management API

## Tổng quan
API RESTful để quản lý phim trong database Sakila với validation đầy đủ và documentation OpenAPI 3. Project này được xây dựng bằng Spring Boot, JPA, MySQL và tích hợp Swagger/OpenAPI 3.

## Tính năng chính
- ✅ **Validation đầy đủ**: Validate client parameters (số lượng fields, datatype, field value)
- ✅ **RESTful APIs**: 10 endpoints với OpenAPI 3 documentation
- ✅ **Swagger UI**: Giao diện thân thiện để test APIs
- ✅ **Docker Compose**: Setup MySQL database tự động
- ✅ **Pagination & Sorting**: Hỗ trợ phân trang và sắp xếp
- ✅ **Advanced Search**: Tìm kiếm với nhiều bộ lọc
- ✅ **Error Handling**: Xử lý lỗi toàn diện
- ✅ **Database Integration**: Kết nối với Sakila MySQL database

## Cài đặt và chạy

### Yêu cầu hệ thống
- Java 21+
- Maven 3.6+
- Docker & Docker Compose
- MySQL 8.0+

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
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

## API Endpoints

### Core CRUD Operations
| Method | Endpoint | Mô tả |
|--------|----------|-------|
| GET | `/api/films` | Lấy danh sách phim (có phân trang) |
| GET | `/api/films/{id}` | Lấy phim theo ID |
| POST | `/api/films` | Tạo phim mới |
| PUT | `/api/films/{id}` | Cập nhật phim |
| DELETE | `/api/films/{id}` | Xóa phim |

### Search & Filter Operations
| Method | Endpoint | Mô tả |
|--------|----------|-------|
| POST | `/api/films/search` | Tìm kiếm phim với bộ lọc |
| GET | `/api/films/search/title` | Tìm theo tiêu đề |
| GET | `/api/films/search/rating` | Tìm theo xếp hạng |
| GET | `/api/films/search/language` | Tìm theo ngôn ngữ |
| GET | `/api/films/search/year` | Tìm theo năm phát hành |

## Validation Rules

### FilmRequestDTO Validation
- **title**: Bắt buộc, không được trống, tối đa 255 ký tự
- **description**: Tối đa 1000 ký tự
- **releaseYear**: Từ 1900 đến 2100
- **languageId**: Bắt buộc, phải là số dương
- **rentalDuration**: Từ 1 đến 365 ngày
- **rentalRate**: Từ 0.0 đến 999.99
- **length**: Từ 1 đến 9999 phút
- **replacementCost**: Từ 0.0 đến 999.99
- **rating**: Chỉ chấp nhận: G, PG, PG-13, R, NC-17
- **specialFeatures**: Tối đa 255 ký tự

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

## Testing

### 1. Sử dụng Swagger UI
- Truy cập: http://localhost:8080/swagger-ui.html
- Test trực tiếp các endpoints với giao diện thân thiện

### 2. Sử dụng Test Script
```bash
# Chạy script test tự động
./test-api.sh
```

### 3. Sử dụng Postman
- Import collection từ Swagger UI
- Test các endpoints với dữ liệu mẫu

## Cấu trúc Project

```
src/main/java/com/api/validation/
├── config/
│   └── OpenApiConfig.java          # Cấu hình Swagger/OpenAPI
├── controller/
│   └── FilmController.java         # REST Controller
├── dto/
│   ├── ApiResponseDTO.java        # Response wrapper
│   ├── FilmRequestDTO.java        # Request DTO
│   ├── FilmResponseDTO.java      # Response DTO
│   └── FilmSearchDTO.java         # Search DTO
├── entity/
│   ├── Film.java                   # Film entity
│   └── Language.java               # Language entity
├── exception/
│   └── GlobalExceptionHandler.java # Exception handling
├── repository/
│   ├── FilmRepository.java         # Film repository
│   └── LanguageRepository.java    # Language repository
└── service/
    └── FilmService.java            # Business logic
```

## Database Schema

### Film Table (Bảng chính)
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
1. Kiểm tra Docker container: `docker-compose ps`
2. Kiểm tra logs: `docker-compose logs mysql`
3. Kiểm tra kết nối: `docker exec -it sakila-mysql mysql -u root -p`

### Application Issues
1. Kiểm tra logs ứng dụng
2. Kiểm tra port 8080 có bị chiếm không
3. Kiểm tra database connection trong application.properties

### Validation Issues
1. Kiểm tra request body format
2. Kiểm tra các validation rules
3. Sử dụng Swagger UI để test với UI thân thiện

## Tài liệu tham khảo

- [API Documentation](./API_DOCUMENTATION.md) - Chi tiết về các endpoints
- [Sakila Database Schema](./README.md) - Cấu trúc database Sakila
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [OpenAPI 3 Specification](https://swagger.io/specification/)
