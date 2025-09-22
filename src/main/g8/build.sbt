ThisBuild / scalaVersion := V.scala3
ThisBuild / scalafmtOnCompile := true

lazy val commonSettings = Seq(
  organization := "$org$",
  version := "0.0.1-SNAPSHOT",
  scalacOptions ++= Seq(
    "-deprecation",
    "-feature",
    "-unchecked",
    "-Xfatal-warnings"
  ),
  testFrameworks += new TestFramework("munit.Framework")
)

lazy val root = (project in file("."))
  .aggregate(core, app)
  .settings(
    name := "$name$",
    publish / skip := true
  )

lazy val core = (project in file("core"))
  .settings(commonSettings)
  .settings(
    name := s"$name$-core",
    libraryDependencies ++= Seq(
      Dep.catsCore,
      // test
      Dep.catsLaws         % Test,
      Dep.munit            % Test,
      Dep.munitScalaCheck  % Test,
      Dep.scalacheck       % Test,
      Dep.disciplineMunit  % Test
    )
  )

lazy val app = (project in file("app"))
  .dependsOn(core)
  .settings(commonSettings)
  .settings(
    name := s"$name$-app",
    libraryDependencies ++= Seq(
      Dep.catsCore,
      Dep.catsEffect,
      // test
      Dep.munit % Test
    )
  )
