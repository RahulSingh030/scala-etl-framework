package com.rahul.etl.source
import com.rahul.etl.source.MockCustomerSource

import org.scalatest.flatspec.AnyFlatSpec

class MakeCustomerSourceSpec extends AnyFlatSpec {

  "Mock Source" should "return customer" in {
    val source=new MockCustomerSource()

    assert(source.read().size==3)
  }

}
