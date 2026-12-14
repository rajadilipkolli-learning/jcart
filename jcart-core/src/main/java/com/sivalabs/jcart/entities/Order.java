/**
 *
 */
package com.sivalabs.jcart.entities;

import static jakarta.persistence.CascadeType.ALL;
import static jakarta.persistence.CascadeType.MERGE;
import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.EnumType.STRING;
import static jakarta.persistence.GenerationType.IDENTITY;
import static jakarta.persistence.TemporalType.TIMESTAMP;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Siva
 *
 */
@Entity
@Table(name = "orders")
@DynamicInsert
@DynamicUpdate
@Getter
@Setter
public class Order implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer id;

	@Column(unique = true, nullable = false)
	private String orderNumber;

	@OneToMany(cascade = ALL, mappedBy = "order")
	private Set<OrderItem> items;

	@ManyToOne(cascade = MERGE)
	@JoinColumn(name = "cust_id")
	private Customer customer;

	@OneToOne(cascade = PERSIST)
	@JoinColumn(name = "delivery_addr_id")
	private Address deliveryAddress;

	@OneToOne(cascade = PERSIST)
	@JoinColumn(name = "billing_addr_id")
	private Address billingAddress;

	@OneToOne(cascade = PERSIST)
	@JoinColumn(name = "payment_id")
	private Payment payment;

	@Enumerated(STRING)
	private OrderStatus status;

	@Temporal(TIMESTAMP)
	@Column(name = "created_on")
	private Date createdOn;

	public Order() {
		this.items = new HashSet<>();
		this.status = OrderStatus.NEW;
		this.createdOn = new Date();
	}

	public BigDecimal getTotalAmount() {
		BigDecimal amount = new BigDecimal("0.0");
		for (OrderItem item : items) {
			amount = amount.add(item.getSubTotal());
		}
		return amount;
	}

}
