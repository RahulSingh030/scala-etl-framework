package com.rahul.etl.app

import com.rahul.etl.source.SourceFactory

object Main extends App {
  println("Scala ETL Framework Started")

  val source = SourceFactory.create("csv")
  println(source.read())

}
