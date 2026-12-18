public class soccerTeamTester {
   public static void main(String[] args) {
      player a = new player();
      soccerTeam team1=new soccerTeam();
      soccerTeam team2=new soccerTeam("Arteta","Arsenal",25,0.0,"London",false,a);
      soccerTeam team3=new soccerTeam("Bro","FC",11);
      team1.setManager("hi");
      System.out.println(team1.getManager());
      
      team1.setTeamName("yo");
      System.out.println(team1.getTeamName());
      
      team1.setNumPlayers(11);
      System.out.println(team1.getNumPlayers());
      
      team1.setBudget(10.1);
      System.out.println(team1.getBudget());
      
      team1.setLocation("Seattle");
      System.out.println(team1.getLocation());
      
      team1.setWonTrophies(false);
      System.out.println(team1.getWonTrophies());
      
      team1.setPlayer(a);
      System.out.println(team1.getPlayer());
      System.out.println(a);
      System.out.println(team2);
      
      
   }
}