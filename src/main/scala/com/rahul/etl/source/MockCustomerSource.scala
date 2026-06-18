package com.rahul.etl.source

import com.rahul.etl.domain.Customer


class MockCustomerSource extends DataSource[Customer] {

  override def read(): List[Customer] =
    List(
      Customer(1,"Rahul","Rahul@xyz.com"),
      Customer(2,"Rahul","Amit@test.com"),
      Customer(3,"Rahul","Amit@test.com")
    )

}
