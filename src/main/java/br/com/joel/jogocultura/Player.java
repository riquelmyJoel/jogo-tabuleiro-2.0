package br.com.joel.jogocultura;
public class Player {
    private final int id; private final String name; private int position=0; private int safePosition=0;
    public Player(int id,String name){this.id=id;this.name=name;}
    public int id(){return id;} public String name(){return name;} public int position(){return position;}
    public int safePosition(){return safePosition;} public void setPosition(int p){position=p;} public void setSafePosition(int p){safePosition=p;}
}
