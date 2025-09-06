# Todo MVC Application

Một ứng dụng quản lý công việc đơn giản được xây dựng bằng Spring Boot với kiến trúc MVC.

## Tính năng

- ✅ Tạo, đọc, cập nhật, xóa công việc (CRUD)
- ✅ Đánh dấu công việc hoàn thành/chưa hoàn thành
- ✅ Giao diện web đơn giản và responsive
- ✅ REST API endpoints
- ✅ Lưu trữ dữ liệu trong bộ nhớ (in-memory)

## Kiến trúc MVC

Dự án được tổ chức theo kiến trúc MVC:

```
src/main/java/com/example/demo/
├── controller/          # Controllers xử lý HTTP requests
│   ├── HomeController.java
│   └── TodoController.java
├── service/            # Business logic layer
│   └── TodoService.java
├── model/              # Data models
│   └── Todo.java
└── repository/         # Data access layer
    └── TodoRepository.java
```

## Cách chạy

### Yêu cầu hệ thống
- Java 17+
- Maven 3.6+

### Chạy ứng dụng
```bash
mvn spring-boot:run
```

Ứng dụng sẽ chạy trên: http://localhost:8080

## Sử dụng

### Giao diện Web
1. Truy cập http://localhost:8080
2. Bạn sẽ được chuyển hướng đến trang danh sách công việc
3. Sử dụng các nút để:
   - **Create New Todo**: Tạo công việc mới
   - **Mark Complete/Incomplete**: Đánh dấu trạng thái công việc
   - **Edit**: Chỉnh sửa công việc
   - **Delete**: Xóa công việc

### REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/todos/api` | Lấy tất cả công việc |
| GET | `/todos/api/{id}` | Lấy công việc theo ID |
| POST | `/todos/api` | Tạo công việc mới |
| PUT | `/todos/api/{id}` | Cập nhật công việc |
| DELETE | `/todos/api/{id}` | Xóa công việc |

### Ví dụ API Request

```bash
# Tạo công việc mới
curl -X POST http://localhost:8080/todos/api \
  -H "Content-Type: application/json" \
  -d '{"title":"Học Spring Boot","description":"Học kiến trúc MVC"}'

# Lấy tất cả công việc
curl http://localhost:8080/todos/api
```

## Công nghệ sử dụng

- **Spring Boot 3.5.5**: Framework chính
- **Spring MVC**: Xử lý web requests
- **Thymeleaf**: Template engine cho giao diện web
- **Spring Boot Starter Web**: REST API support
- **Java 17**: Ngôn ngữ lập trình

## Cấu trúc dữ liệu

Model `Todo` bao gồm:
- `id`: ID duy nhất (tự động tạo)
- `title`: Tiêu đề công việc
- `description`: Mô tả chi tiết
- `completed`: Trạng thái hoàn thành
- `createdAt`: Thời gian tạo
- `updatedAt`: Thời gian cập nhật cuối

## Phát triển thêm

Để mở rộng ứng dụng, bạn có thể:
1. Thêm database (MySQL, PostgreSQL)
2. Thêm authentication và authorization
3. Thêm validation cho form inputs
4. Thêm pagination cho danh sách
5. Thêm tìm kiếm và lọc công việc
6. Thêm categories/tags cho công việc
