package com.rahul.etl.source

import org.scalatest.flatspec.AnyFlatSpec

class CsvSourceSpec extends AnyFlatSpec {
  "CsvSource" should "resturn one Customer" in {
    val source = new CsvSource
    assert(
      source.read().size == 1
    )
  }
}
