/**
 *
 */
package com.sivalabs.jcart.entities;

import static jakarta.persistence.GenerationType.AUTO;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Siva
 *
 */
@Entity
@Table(name = "permissions")
@Data
@NoArgsConstructor
public class Permission implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = AUTO)
	private Integer id;

	@Column(unique = true, nullable = false)
	private String name;

	@Column(length = 1024)
	private String description;

	@ManyToMany(mappedBy = "permissions")
	private List<Role> roles;

}
