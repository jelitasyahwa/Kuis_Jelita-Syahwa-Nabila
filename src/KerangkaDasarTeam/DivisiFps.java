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
public class DivisiFps {
	public DivisiFps (String name, int player, int playerCount,
		int totalPoints){
		super(name, playerCount, totalPoints );
		
	}
	
	@Override 
	public void validatePlayer() throws InvalidRosterException {
		if(getPlayerCount() = <4 | >=5){
			throw new InvalidRosterException(
			"Player minimal 4 orang dan maksimal 5!");
			
		
	}
		
	}
	
	@Override
	public void prepareArena() {
		System.out.println("Mempersiapkan Arena MOBA 5v5 untuk tim "
		+getName() + "...");
	}
	
	public void setTotalPlayer(int points) {
		if (player = <4 | >5) ) {
			throw new IllegalArgumentException(
				"Jumlah player tidak valid");
			
		}
		
		this.totalRoster = roster;
		
	}
	
	public abstract void validateroster() throws
		InvalidRosterException;
	
	public abstract void prepareArena(); 
}
