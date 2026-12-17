public class soccerTeamTester {
   public static void main(String[] args) {
      player a = new player("Palmer");
      soccerTeam team1=new soccerTeam();
      soccerTeam team2=new soccerTeam("Arteta","Arsenal",25,0.0,"London",false,a);
      soccerTeam team3=new soccerTeam("Bro","FC",11);
      team1.setManager("hi");
      team1.getManager();
      
      team1.setTeamName("yo");
      team1.getTeamName();
      
      team1.setNumPlayers(11);
      team1.getNumPlayers();
      
      team1.setBudget(10.1);
      team1.getBudget();
      
      team1.setLocation("Seattle");
      team1.getLocation();
      
      team1.setWonTrophies(false);
      team1.getWonTrophies();
      
      team1.setPlayer(a);
      team1.getPlayer();
      
      
   }
}