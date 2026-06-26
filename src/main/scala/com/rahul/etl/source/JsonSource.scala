package com.rahul.etl.source

import com.rahul.etl.domain.Customer

class JsonSource extends DataSource[Customer] {
  override def read(): List[Customer] = {
    println("Rading Json")
    List(Customer(11, "Json User", "Jsonuser@gmail.com"))
  }

}
