class Teacher extends Person {
  private String subject;

  public Teacher(String name, String subject) {
    super(name);
    this.subject = subject;
  }

  @Override
  public String describe() {
    return getName() + ", teacher of " + subject;
  }

}
