package pradeepdevs.project.webchatapplication.DTO;



public class RegisterDTO {
	
	private String Username;
	public RegisterDTO(String username, String email, String password) {
		super();
		Username = username;
		Email = email;
		this.password = password;
	}
	public RegisterDTO() {
		
	}
	public String getUsername() {
		return Username;
	}
	public void setUsername(String username) {
		Username = username;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	private String Email;
	private String password;

}
