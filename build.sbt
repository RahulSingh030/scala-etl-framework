name := "scala-etl-framework"

ThisBuild / version := "0.1.0"

ThisBuild / scalaVersion := "2.13.18"

lazy val root = (project in file("."))
  .settings(
    name := "scala-etl-framework"
  )

libraryDependencies ++= Seq(
  "org.scalatest" %% "scalatest" % "3.2.19" % Test,
  "com.typesafe"   % "config"    % "1.4.3"
)
