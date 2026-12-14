package step02;


class Student extends Person {
  private String major;

  public Student(String name, String major) {
    super(name);
    this.major = major;
  }

  public String getMajor() {
    return major;
  } 

  @Override
  public String describe() {
    return getName() + ", student in " + major;
  }

}
