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
public class DivisiMoba extends Team {
	public DivisiMoba(String name, int player, int playerCount,
		int totalPoints){
		super(name, playerCount);
		
	}
	
	@Override 
	public void validateroster() throws InvalidRosterException {
		if(getPlayercount() = 5){
			throw new InvalidRosterException(
			"Player wajib tepat 5 orang!");
			
		
	}
	
		
	}
	
	@Override
	public void prepareArena() {
		System.out.println("Mempersiapkan Arena MOBA 5v5 untuk tim "
		+getName() + "...");
	}
	
	public void setTotalPlayer(int points) {
		if (playerCount = 5) {
			throw new IllegalArgumentExzeption(
				"Jumlah player tidak valid");
			
		}
		
		this.playerCount = player;
		
	}
	
	public abstract void validateroster() throws
		InvalidRosterException;
	
	public abstract void prepareArena(); 
}
