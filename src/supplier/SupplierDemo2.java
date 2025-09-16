package supplier;

import java.util.function.Supplier;

record  Player(Integer id,String name) {
	
}
public class SupplierDemo2 {

	public static void main(String[] args) {
		Supplier<Player> player=()->new Player(1001, "Kalia Gouda");
		Player p1=player.get();
		System.out.println(p1);
	}

}
