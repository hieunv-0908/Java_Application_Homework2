package re.java_application_session15_bai02.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "todos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Todo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nội dung công việc không được để trống")
    @Column(nullable = false, length = 500)
    private String content;
    
    @FutureOrPresent(message = "Ngày hết hạn phải là ngày hiện tại hoặc trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "due_date")
    private LocalDate dueDate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TodoStatus status;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TodoPriority priority;
    
    public enum TodoStatus {
        PENDING("Chờ thực hiện"),
        IN_PROGRESS("Đang thực hiện"),
        COMPLETED("Đã hoàn thành");
        
        private final String displayName;
        
        TodoStatus(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    public enum TodoPriority {
        LOW("Thấp"),
        MEDIUM("Trung bình"),
        HIGH("Cao"),
        URGENT("Khẩn cấp");
        
        private final String displayName;
        
        TodoPriority(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
}
