package $package$.app

import cats.effect.{IO, IOApp}
import $package$.core.ExampleCore

object Main extends IOApp.Simple:
  val run: IO[Unit] =
    val result = ExampleCore.add(2, 3)
    IO.println(s"2 + 3 = \$result")

