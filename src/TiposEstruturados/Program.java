package TiposEstruturados;

public class Program {
	
		public static void main(String[] args) {
		
			var p = new Product("Laptotp", 1000.00, 5);
			var p2 = new Product("Headphones", 200.00, 2);
			
			
			
			System.out.println(p);
			System.out.println(p2);
			
			System.out.println("Total price: " + p.total(p));
			System.out.println("Total price: " + p2.total(p2));
			var update1 = p.updatePrice(p, 10);
			var update2 =p2.updatePrice(p2, 15);
			System.out.println("After price update:"+ update1);
			System.out.println("After price update:"+ update2);
			
			System.out.println("Updated price: " + p.getPrice());
			System.out.println("Updated price: " + p2.getPrice());
	}

}
