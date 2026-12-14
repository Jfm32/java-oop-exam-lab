public class Book {
  private String title;
  private int pages;
  private int currentPage = 0;
  private static int count;

  public Book(String title, int pages) {
    this.title = title;
    this.pages = pages;
    count ++;
  }

  // Default Constructor
  public Book(String title) {
    // By default a Book as 100 pages
    this(title, 100);
  }


  public void read(int n) {
    if (n<=0 || n>pages) {
      // this method return an error message and aboard execution
      throw new IllegalArgumentException("Illegal pages number to read");
    }
    currentPage = currentPage + Math.min(n, pages-currentPage);
  }
  public String getTitle() {
    return title;
  }
  public int getPages() {
    return pages;
  }
  public int getCurrentPage() {
    return currentPage;
  }
  // Need to keep the static return type like in the parameters
  public static int getCount() {
    return count;
  }

}
