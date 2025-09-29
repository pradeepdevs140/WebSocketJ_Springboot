package pradeepdevs.project.webchatapplication.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pradeepdevs.project.webchatapplication.modal.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
 
	public boolean existByUsername(String username);
	@Modifying
	@Query("UPDATE User u SET u.isOnline = :isOnline WHERE u.username = :username")
	public void updateUserOnlineStatus(@Param("username")String username,@Param("isOnline")boolean isOnline);
	
	public Optional<User> findByUsername(String Username);
}
