package com.rahul.etl.app

import com.rahul.etl.domain.Customer
import com.rahul.etl.source.SourceFactory
import com.rahul.etl.validation.CustomerValidator

object Main extends App {
  println("Scala ETL Framework Started")

  val source = SourceFactory.create("csv")
  println(source.read())

  val customer =
    Customer(
      1,
      "Rahul",
      "rahul@test.com"
    )

  val validator =
    new CustomerValidator

  val result =
    validator.validate(customer)

  println(result)

  result match {
    case Right(customer) => println(s"Valid customer: ${customer.name}")
    case Left(error)     => println(s"Validation Failure $error")
  }

}
