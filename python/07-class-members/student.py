"""Python equivalent of java/07-class-members/Student.java.

Mapping:
  static variable    -> class attribute
  instance variable  -> self.attr set in __init__
  constructor        -> __init__ (no overloading; use default args)
  static method      -> @staticmethod (or @classmethod when it needs the class)
  static block       -> code at class level runs once, when the class is defined
  instance block     -> no equivalent; put it at the top of __init__
"""


class Student:
    # class attributes (like Java static variables)
    count = 0
    school_name = "Springfield High"
    print(f"[class body] runs once, school = {school_name}")  # like a static block

    def __init__(self, name="Unknown", age=0):    # default args replace overloading
        Student.count += 1
        self.name = name                            # instance variables
        self.age = age
        print(f"[__init__] {name} created (#{Student.count})")

    def introduce(self):                            # instance method
        print(f"Hi, I'm {self.name}, age {self.age}, from {Student.school_name}")

    @staticmethod
    def show_count():                               # static method
        print(f"Total students: {Student.count}")

    class Address:                                  # nested class
        def __init__(self, city):
            self.city = city


if __name__ == "__main__":
    print("[main] started")
    s1 = Student("Gokul", 30)
    s2 = Student()
    s1.introduce()
    s2.introduce()
    Student.show_count()
    home = Student.Address("Chicago")
    print(f"{s1.name} lives in {home.city}")
