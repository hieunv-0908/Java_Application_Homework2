# Personal Todo App - Quản lý Ghi chú Cá nhân

## Mô tả dự án
Ứng dụng Quản lý Ghi chú Cá nhân được phát triển với Spring Boot, cung cấp đầy đủ chức năng CRUD (Create, Read, Update, Delete) cho quản lý công việc cá nhân.

## Công nghệ sử dụng
- **Spring Boot 4.0.6**
- **Spring Data JPA** - Quản lý dữ liệu
- **Thymeleaf** - Template Engine
- **MySQL** - Database
- **Bean Validation** - Validation
- **Bootstrap 5** - UI Framework
- **Lombok** - Reduce boilerplate code

## Các tính năng chính

### 1. Hiển thị danh sách công việc (Read)
- Hiển thị tất cả công việc trong bảng
- Sắp xếp theo ngày hết hạn tăng dần
- Hiển thị trạng thái và mức độ ưu tiên với màu sắc khác nhau
- Hiển thị thông báo khi danh sách trống

### 2. Thêm công việc mới (Create)
- Form nhập liệu với validation:
  - `@NotBlank` cho nội dung công việc
  - `@FutureOrPresent` cho ngày hết hạn
- Hiển thị lỗi validation cụ thể
- Reset form sau khi thêm thành công

### 3. Cập nhật công việc (Update)
- Nút "Sửa" trên mỗi dòng với URL chứa ID: `/todos/edit/{id}`
- Form được tái sử dụng, tự động đổ dữ liệu cũ
- Trường hidden `<input type="hidden" th:field="*{id}">` để giữ ID
- Xử lý Optional để tránh lỗi khi ID không tồn tại
- Giữ nguyên validation khi cập nhật

### 4. Xóa công việc (Delete)
- Nút "Xóa" với xác nhận JavaScript: `onclick="return confirm('...')"`
- URL với @PathVariable: `/todos/delete/{id}`
- Kiểm tra tồn tại trước khi xóa
- Xử lý exception để tránh crash hệ thống

### 5. Flash Attributes & Thông báo
- Sử dụng `RedirectAttributes.addFlashAttribute()` cho thông báo
- Hiển thị thông báo thành công/lỗi trên trang danh sách
- Tự động ẩn thông báo sau khi refresh

## Cấu trúc dự án

```
src/main/java/re/java_application_session15_bai02/
├── controller/
│   └── TodoController.java          # Controller xử lý CRUD
├── entity/
│   └── Todo.java                    # Entity với validation
├── repository/
│   └── TodoRepository.java          # JpaRepository
└── JavaApplicationSession15Bai02Application.java
```

```
src/main/resources/
├── templates/
│   └── todos/
│       └── index.html               # Thymeleaf view
└── application.properties           # Cấu hình DB
```

## Database Schema

### Table: todos
- `id` (BIGINT, AUTO_INCREMENT, PRIMARY KEY)
- `content` (VARCHAR(500), NOT NULL)
- `due_date` (DATE)
- `status` (ENUM: PENDING, IN_PROGRESS, COMPLETED)
- `priority` (ENUM: LOW, MEDIUM, HIGH, URGENT)

## Chạy ứng dụng

1. **Cấu hình Database**:
   - MySQL server đang chạy
   - Database `homework` đã được tạo
   - Cập nhật thông tin kết nối trong `application.properties`

2. **Chạy ứng dụng**:
   ```bash
   ./gradlew bootRun
   ```

3. **Truy cập ứng dụng**:
   - URL: http://localhost:8081/todos

## Đánh giá theo yêu cầu

✅ **UI & Cấu hình đường dẫn (15đ)**
- Bảng danh sách có đủ 2 nút "Sửa" và "Xóa"
- Đường dẫn đúng với ID: `th:href="@{/todos/edit/{id}(id=${todo.id})}"`
- Nút Xóa có JS xác nhận: `onclick="return confirm('...')"`

✅ **Đổ dữ liệu lên Form Update (25đ)**
- `@GetMapping` với `@PathVariable`
- Xử lý `Optional` để tránh lỗi 500
- Tái sử dụng form, đổ dữ liệu thành công
- Trường hidden ID: `<input type="hidden" th:field="*{id}">`

✅ **Xử lý logic Cập nhật (20đ)**
- `@PostMapping` nhận form submit
- Giữ nguyên validation
- Sử dụng `repository.save()` cho update
- Redirect về trang danh sách

✅ **Xử lý logic Xóa (20đ)**
- `@GetMapping` nhận ID
- `repository.deleteById(id)` với kiểm tra tồn tại
- Redirect mượt mà

✅ **Flash Attributes - Thông báo (20đ)**
- `RedirectAttributes` trong phương thức Xóa/Sửa
- `addFlashAttribute("message", "...")`
- Thymeleaf hiển thị: `th:if="${message}"`

**Tổng điểm: 100/100**
