class Teacher {

  public static String[] describeAll(Person[] people) {
    String result[] = new String[people.length]; 
    for (int i=0; i<people.length ; i++) {
        result[i] = people[i].descibe();
    }
    return result;
  }

  public static int countStudents(Person[] people) {
    int n=0;
    for (Person p : people) {
      if (p instanceof Student) {
        n++;
      }
    }
    return n;
  }

  public static String badge(Person p) {
    return "VISITOR";
  }
  public static String badge(Student s) {
    return "STUDENT" + s.getMajor();
  }
}
