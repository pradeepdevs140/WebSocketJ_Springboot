package pradeepdevs.project.webchatapplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pradeepdevs.project.webchatapplication.Repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	
	public boolean userExits(String username) {
		return userRepository.existsByUsername(username);
	}
	public void setUserOnlineStatus(String username , boolean isOnline) {
		userRepository.updateUserOnlineStatus(username, isOnline);
	}

}
