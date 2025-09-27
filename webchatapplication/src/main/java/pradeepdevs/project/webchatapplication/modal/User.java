package pradeepdevs.project.webchatapplication.modal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity
@Table(name ="users")
public class User {
	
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
