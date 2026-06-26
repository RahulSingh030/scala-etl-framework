package com.rahul.etl.source

import com.rahul.etl.domain.Customer

class ApiSource extends DataSource[Customer] {
  override def read(): List[Customer] = {
    println("Reading API")
    List(Customer(3, "API USER", "API@gmail.com"))
  }

}
