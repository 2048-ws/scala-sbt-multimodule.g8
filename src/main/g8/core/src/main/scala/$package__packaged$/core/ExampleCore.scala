package $package$.core

import cats._
import cats.syntax.all._

object ExampleCore:
  // Simple pure function, total and referentially transparent
  def add[A: Numeric](a: A, b: A): A =
    val N = summon[Numeric[A]]
    N.plus(a, b)

  // Example of using type class abstraction
  def combineAll[F[_]: Foldable, A: Monoid](fa: F[A]): A =
    fa.fold

