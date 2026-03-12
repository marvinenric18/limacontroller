package Database.data;


import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;
import Database.enums.AuthUserStatus;

import com.vladmihalcea.hibernate.type.basic.PostgreSQLEnumType;

@Entity
@Table(name="auth_users")
@TypeDef(name = "pgsql_enum", typeClass = PostgreSQLEnumType.class)
public class AuthUser {
	@Id
	@Column(name="username")
	private String username = null;
	
	@Column(name="password")
	private String password = null;
	
	@Column(name="token_expiry_sec")
	private Long tokenExpirySec = null;
	
	@Column(name="date_created")
	private LocalDateTime dateCreated = null;
	
	@Column(name="date_modified")
	private LocalDateTime dateModified = null;
	
	@Enumerated(EnumType.STRING)
	@Column(name="status")
	@Type(type="pgsql_enum")
	private AuthUserStatus status = null;
	
	public AuthUser() {
		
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

	public Long getTokenExpirySec() {
		return tokenExpirySec;
	}

	public void setTokenExpirySec(Long tokenExpirySec) {
		this.tokenExpirySec = tokenExpirySec;
	}

	public LocalDateTime getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(LocalDateTime dateCreated) {
		this.dateCreated = dateCreated;
	}

	public LocalDateTime getDateModified() {
		return dateModified;
	}

	public void setDateModified(LocalDateTime dateModified) {
		this.dateModified = dateModified;
	}

	public AuthUserStatus getStatus() {
		return status;
	}

	public void setStatus(AuthUserStatus status) {
		this.status = status;
	}
}

