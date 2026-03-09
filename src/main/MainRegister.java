/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;
import Team.*;
import exception.InvalidRosterException;


/**
 *
 * @author Lab Informatika
 */
public class MainRegister {
	public static void startRegister(Team t) {
		t.prepareArena();
		
		try {
			t.validateroster();
			System.out.println("jumlah roster valid.\n");
			
		} catch (InvalidRosterException e ) {
			System.out.println("ERROR: " + e.getMessage() + "\n");
		}
		
	public static void main(String[] args) {
		Team team1 = new Team("tim Moba, 5");
		Team team2 = new Team ("tim FPS, 3");
		
		startRegister(tim1);
		startRegister(tim2);
	}
		
}
