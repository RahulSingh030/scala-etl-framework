package com.rahul.etl.source

import com.rahul.etl.domain.Customer

class CsvSource extends DataSource[Customer] {
  override def read(): List[Customer] = {
    println("Reading:CSv")
    List(Customer(1, "CSV", "85.CSVuser.s@gmail.com"))
  }
}
