package pradeepdevs.project.webchatapplication.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

public class UserDTO {
	

	private Long id;
	public UserDTO(Long id, String username, String email, boolean type) {
		super();
		this.id = id;
		Username = username;
		this.email = email;
		this.type = type;
	}
	public UserDTO() {
		
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUsername() {
		return Username;
	}
	public void setUsername(String username) {
		Username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public boolean isType() {
		return type;
	}
	public void setType(boolean type) {
		this.type = type;
	}
	@Column(unique=true , nullable =false )
	private String Username;
	
	@Column(unique=true , nullable =false )
	private String email ;
	@Column(nullable = false , name = "is_online" )
	private boolean type;


}
