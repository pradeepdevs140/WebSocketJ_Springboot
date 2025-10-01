package pradeepdevs.project.webchatapplication.Controller;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pradeepdevs.project.webchatapplication.DTO.LoginRequestDTO;
import pradeepdevs.project.webchatapplication.DTO.LoginResponseDTO;
import pradeepdevs.project.webchatapplication.DTO.RegisterDTO;
import pradeepdevs.project.webchatapplication.DTO.UserDTO;
import pradeepdevs.project.webchatapplication.Repository.UserRepository;
import pradeepdevs.project.webchatapplication.Service.AuthenticationService;
import pradeepdevs.project.webchatapplication.modal.User;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private AuthenticationService authenticationService;
	@PostMapping("/signup")
	public ResponseEntity<UserDTO> signup(@RequestBody RegisterDTO registerDTO){
		
		return ResponseEntity.ok(authenticationService.signup(registerDTO));
		
	}
	@PostMapping("/login")
	public ResponseEntity<UserDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
		LoginResponseDTO loginResponseDTO = authenticationService.login(loginRequestDTO);
		ResponseCookie responseCookie = ResponseCookie.from("JWT", loginResponseDTO.getToken()  )
				.httpOnly(true)
				.secure(true)
				.path("/")
				.maxAge(1*60*60)
				.sameSite("strict")
				.build();
		return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE,responseCookie.toString() )
			
				.body(loginResponseDTO.getUserDTO());
	}
	@PostMapping("/logout")
	public ResponseEntity<String> logout(){
		return authenticationService.logout();
	}
	@GetMapping("/getonlineUsers")
	public ResponseEntity<Map<String,Object>> getOnlineUsers(){
		return ResponseEntity.ok(authenticationService.getOnlineUsers());
	}
	
	@GetMapping("/getCurrentUser")
	public ResponseEntity<?> getCurrentUser(Authentication authentication){
		if(authentication==null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("USER NOT FOUND");
			
		}
		String username = authentication.getName();
		User user = userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("USER NOT AUTHORIZED"));
		
		return ResponseEntity.ok(convertToUserDTO(user));
	}
	
	public UserDTO convertToUserDTO(User user) {
		UserDTO userDTO = new UserDTO();
		userDTO.setUsername(user.getUsername());
		userDTO.setEmail(user.getEmail());
		userDTO.setId(user.getId());
		
		return userDTO;
	}
}
