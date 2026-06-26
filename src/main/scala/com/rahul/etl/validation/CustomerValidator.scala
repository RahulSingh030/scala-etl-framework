package com.rahul.etl.validation

import com.rahul.etl.domain.Customer

class CustomerValidator extends Validator[Customer] {

  override def validate(customer: Customer): Either[String, Customer] = {
    if (customer.id <= 0)
      Left("Customer id must be positive")
    else if (customer.name.trim.isEmpty)
      Left("Customer name is mandatory")
    else if (!customer.email.contains("@"))
      Left("Invalid Email")
    else
      Right(customer)
  }

}
