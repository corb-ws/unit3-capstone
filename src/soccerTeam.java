public class soccerTeam {

   private String manager;
   private String teamName;
   private int numPlayers;
   private double budget;
   private String location;
   private boolean wonTrophies;
   private player player;
   
   public soccerTeam() {
      manager="Alonso";
      teamName="Chelsea";
      numPlayers=25;
      budget=635.3;
      location="London";
      wonTrophies=true;
      player=player;
   }
  
   public soccerTeam(String manager, String teamName, int numPlayers, double budget, String location, boolean wonTrophies, player player) {
      this.manager=manager;
      this.teamName=teamName;
      this.numPlayers=numPlayers;
      this.budget=budget;
      this.location=location;
      this.wonTrophies=wonTrophies;
      this.player=player;
   }
   public soccerTeam(String manager, String teamName, int numPlayers) {
      this.numPlayers=numPlayers;
      this.manager=manager;
      this.teamName=teamName;
   }
   public String getManager() {
      return manager;
   }
   public String getTeamName() {
      return teamName;
   }
   public int getNumPlayers() {
      return numPlayers;
   }
   public double getBudget() {
      return budget;
   }
   public String getLocation() {
      return location;
   }
   public boolean getWonTrophies() {
      return wonTrophies;
   }
   public player getPlayer() {
      return player;
   }
   public void setPlayer(player player) {
      this.player=player;
   }
   public void setManager(String manager) {
      this.manager=manager;
   }
   public void setTeamName(String teamName) {
      this.teamName=teamName;
   }
   public void setNumPlayers(int numPlayers) {
      this.numPlayers=numPlayers;
   }
   public void setBudget(double budget) {
      this.budget=budget;
   }
   public void setLocation(String location) {
      this.location=location;
   }
   public void setWonTrophies(boolean wonTrophies) {
      this.wonTrophies=wonTrophies;
   }
   public String toString() {
      String returnString="";
      returnString+="Manager: " + manager;
      returnString+="\nTeam Name: " + teamName;
      returnString+="\nNumber of Players: " + numPlayers;
      returnString+="\nBudget: " + budget;
      returnString+="\nLocation: " + location;
      returnString+="\nWon Trophies: " + wonTrophies;
      returnString+="\nPlayer: " + player;
      return returnString;
   }
}