package re.java_application_session15_bai02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.java_application_session15_bai02.entity.Todo;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    
    List<Todo> findAllByOrderByDueDateAsc();
    
    List<Todo> findByStatusOrderByDueDateAsc(Todo.TodoStatus status);
    
    List<Todo> findByPriorityOrderByDueDateAsc(Todo.TodoPriority priority);
    
    List<Todo> findByDueDateBeforeOrderByDueDateAsc(LocalDate dueDate);
}
