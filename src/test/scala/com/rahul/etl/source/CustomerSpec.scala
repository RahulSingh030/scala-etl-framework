package com.rahul.etl.source
import com.rahul.etl.domain.Customer
import org.scalatest.flatspec.AnyFlatSpec

class CustomerSpec extends AnyFlatSpec {
  "Customer" should "copy correctly" in{
    val c1= Customer(1,"Rahul","test@test.com")
    val c2 =c1.copy(name="Amit")
    assert(c2.name=="Amit")
  }

}
