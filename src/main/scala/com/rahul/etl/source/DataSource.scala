package com.rahul.etl.source

trait DataSource[T] {
  def read():List[T]
}
