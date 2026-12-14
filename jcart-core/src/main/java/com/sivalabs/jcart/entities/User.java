package com.sivalabs.jcart.entities;

import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.GenerationType.AUTO;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Siva
 *
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
public class User implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = AUTO)
	private Integer id;

	@NotEmpty()
	@Column(nullable = false)
	private String name;

	@NotEmpty
	@Email(message = "{errors.invalid_email}")
	@Column(unique = true, nullable = false)
	private String email;

	@NotEmpty
	@Size(min = 4)
	@Column(nullable = false)
	private String password;

	private String passwordResetToken;

	@ManyToMany(cascade = MERGE)
	@JoinTable(name = "user_role", joinColumns = {
			@JoinColumn(name = "USER_ID", referencedColumnName = "ID") }, inverseJoinColumns = {
					@JoinColumn(name = "ROLE_ID", referencedColumnName = "ID") })
	private List<Role> roles;

}
