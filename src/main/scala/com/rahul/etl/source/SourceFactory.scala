package com.rahul.etl.source

object SourceFactory {
  def create(SourceType: String): DataSource[_] = {
    SourceType.toLowerCase match {
      case "csv"  => new CsvSource
      case "json" => new JsonSource
      case _      =>
        throw new IllegalArgumentException(
          s"Unknown source: $SourceType"
        )
    }
  }

}
