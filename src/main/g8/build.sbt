import Dependencies.*

ThisBuild / organization := "$organization;format="lower,package"$"
ThisBuild / version      := "1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.9.0"
ThisBuild / semanticdbEnabled := true
ThisBuild / scalacOptions ++= Seq(
  "-unchecked", 
  "-deprecation", 
  "-feature",
  "-P:semanticdb:synthetics:on"
)

lazy val root = rootProject
  .settings(
    name := "$name;format="norm"$",
    libraryDependencies ++= backendDeps
  )
