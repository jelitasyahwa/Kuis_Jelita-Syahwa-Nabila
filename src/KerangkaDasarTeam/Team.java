/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package KerangkaDasarTeam;
import exception.InvalidRosterException;

/**
 *
 * @author Lab Informatika
 */
public abstract class Team {
	private String teamName;
	private int totalPoints;
	
	public Team(String name, int totalPoint) {
	}
	
	public String getName() {
		return teamName;
	}
	
	public int getTotalPoints (){
		return totalPoints;
	}
}
