package com.rahul.etl.validation

trait Validator[T] {
  def validate(input: T): Either[String, T]
}
