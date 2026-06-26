package com.rahul.etl.source

import org.scalatest.flatspec.AnyFlatSpec

class FactorySpec extends AnyFlatSpec {
  "Factory" should "creae csv source" in {
    val source = SourceFactory.create("csv")

    assert(source.isInstanceOf[CsvSource])

  }

}
