package day2306.music.string;
import day2306.music.Playable;
public class Veena implements Playable{
	double time;
	public Veena(double time) {
		this.time = time;
	}
	public void play() {
		System.out.println("Veena Playing Time: "+this.time);
	}
}
