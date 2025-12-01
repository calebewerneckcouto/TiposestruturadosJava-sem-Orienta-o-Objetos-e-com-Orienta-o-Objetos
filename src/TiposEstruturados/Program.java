package TiposEstruturados;

public class Program {
	
		public static void main(String[] args) {
		
			var p = new Product("Laptotp", 1000.00, 5);
			var p2 = new Product("Headphones", 200.00, 2);
			
			
			
			System.out.println(p);
			System.out.println(p2);
			
			System.out.println("Total price: " + p.total());
			System.out.println("Total price: " + p2.total());
			
			System.out.println("Updated price: " + p.updatePrice(10.0));
			System.out.println("Updated price: " + p2.updatePrice(15.0));
	}

}
