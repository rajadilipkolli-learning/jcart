/**
 *
 */
package com.sivalabs.jcart.entities;

import static jakarta.persistence.GenerationType.IDENTITY;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Siva
 *
 */
@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
public class Customer implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer id;

	@Column(name = "firstname", nullable = false)
	@NotEmpty
	private String firstName;

	@Column(name = "lastname")
	private String lastName;

	@NotEmpty
	@Email
	@Column(name = "email", unique = true, nullable = false)
	private String email;

	@NotEmpty
	@Column(name = "password", nullable = false)
	private String password;

	private String phone;

}
