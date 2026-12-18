public class player {
   private String name;
   private double height;
   
   public player() {
      name="Palmer";
      height=70.2;
   }
   public player(String name, double height) {
      this.name=name;
      this.height=height;
   }
   public String toString() {
      String returnString="";
      returnString+="Name: " + name;
      returnString+="\nHeight: " + height;
      return returnString;
   }
}