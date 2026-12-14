package step02;

abstract class Person {
  private final String name;

  public Person(String name) {
    this.name = name;
  }


  public String getName() {
    if (name == null) { throw new IllegalArgumentException("The name cannot be empty.");}
    return name;
  }

  // Oblige the childs to define this class
  public abstract String describe();
}
