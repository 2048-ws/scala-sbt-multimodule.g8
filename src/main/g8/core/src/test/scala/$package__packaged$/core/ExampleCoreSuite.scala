package $package$.core

import munit.FunSuite

class ExampleCoreSuite extends FunSuite:
  test("add works for Int"):
    assertEquals(ExampleCore.add(2, 3), 5)
