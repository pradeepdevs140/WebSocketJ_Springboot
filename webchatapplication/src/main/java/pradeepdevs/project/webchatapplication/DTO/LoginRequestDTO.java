package pradeepdevs.project.webchatapplication.DTO;

public class LoginRequestDTO {

	private String username;
	
	public LoginRequestDTO(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}

	public LoginRequestDTO() {
		
	}
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	private String password;

}
