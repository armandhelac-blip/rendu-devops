public class Inventaire {

  private static int nombreArticles = 0;

  public static void ajouterArticle() {
    nombreArticles++;
  }

  public static void main(String[] args) {
    System.out.println("Inventaire : " + nombreArticles + " article");
  }
}
