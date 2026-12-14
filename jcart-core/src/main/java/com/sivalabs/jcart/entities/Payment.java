/**
 *
 */
package com.sivalabs.jcart.entities;

import static jakarta.persistence.GenerationType.IDENTITY;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Siva
 *
 */
@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
public class Payment implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer id;

	@Column(name = "cc_number")
	private String ccNumber;

	private String cvv;

	private BigDecimal amount;

}
