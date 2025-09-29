package pradeepdevs.project.webchatapplication.modal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity
@Table(name ="users")
public class User {
	
	public User(Long id, String username, String password, String email, boolean type) {
		super();
		this.id = id;
		Username = username;
		Password = password;
		this.email = email;
		this.type = type;
	}
	public User(){
		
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
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		Password = password;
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
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(unique=true , nullable =false )
	private String Username;
	@Column(nullable = false)
	private String Password;
	@Column(unique=true , nullable =false )
	private String email ;
	@Column(nullable = false , name = "is_online" )
	private boolean type;

}
