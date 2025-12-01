package NaomiIsaac.AssignmentsTasks;

import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface AssignmentRepository extends CrudRepository<Assignment, Integer> {

   // List<Assignment> findAllByOrderByPriorityDesc();
   // List<Assignment> findAllByOrderByPriorityAsc();

    List<Assignment> findAllByOrderByDdateAsc();
    List<Assignment> findAllByOrderByDdateDesc();
}