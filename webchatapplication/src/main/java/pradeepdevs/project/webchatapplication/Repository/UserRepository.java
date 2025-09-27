package pradeepdevs.project.webchatapplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import pradeepdevs.project.webchatapplication.modal.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
 
	public boolean existByUsername(String username);
}
