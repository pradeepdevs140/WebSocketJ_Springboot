package pradeepdevs.project.webchatapplication.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import pradeepdevs.project.webchatapplication.DTO.LoginRequestDTO;
import pradeepdevs.project.webchatapplication.DTO.LoginResponseDTO;
import pradeepdevs.project.webchatapplication.DTO.RegisterDTO;
import pradeepdevs.project.webchatapplication.DTO.UserDTO;
import pradeepdevs.project.webchatapplication.JWT.JwtService;
import pradeepdevs.project.webchatapplication.Repository.UserRepository;
import pradeepdevs.project.webchatapplication.modal.User;

@Service
public class AuthenticationService {
	@Autowired
	private UserRepository userRepository;
	@Autowired 
	private JwtService jwtService;
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private PasswordEncoder passwordEncoder;
	public UserDTO signup(RegisterDTO registerDTO) {
		if(userRepository.findByUsername(registerDTO.getUsername()).isPresent()) {
			throw new RuntimeException("Username is already in Use");
		}
		User user = new User();
		
		user.setUsername(registerDTO.getUsername());
		user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
		user.setEmail(registerDTO.getEmail());
		User savedUser = userRepository.save(user);
		
		return convertToUserDTO(savedUser);
	}
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
		User user = userRepository.findByUsername(loginRequestDTO.getUsername()).
				orElseThrow(()->new RuntimeException("User Not Found"));
		
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername() , loginRequestDTO.getPassword()));
		String jwtToken =jwtService.generateToken(user);
		return LoginResponseDTO.builder().token(jwtToken).userDTO(user).build();
		
		
	}
	public ResponseEntity<String> logout(){
		ResponseCookie responseCookie = ResponseCookie.from("JWT" , "")
				.httpOnly(true)
				.secure(true)
				.path("/")
				.maxAge(0)
				.sameSite("Strict")
				.build();
		return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, responseCookie.toString())
				.body("Logged out successfully");
		
	}
	public Map<String , Object> getOnlineUsers(){
		List<User> userList = userRepository.findByIsOnlineTrue();
		Map<String , Object> onlineusers = userList.stream().collect(Collectors.toMap(User::getUsername , user->user ));
		return onlineusers;
	}
	public UserDTO convertToUserDTO(User user) {
		UserDTO userDTO = new UserDTO();
		userDTO.setEmail(user.getEmail());
		userDTO.setUsername(user.getUsername());
		userDTO.setEmail(user.getEmail());
		 return userDTO;
		
	}
}
