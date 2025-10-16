
public class AccountApp {

	public static void main(String[] args) {
		
		Account a1 = new Account("taro");
		Account a2 = new Account("hanako","abc","abc");
		Account a3 = new Account("jiro","secret1","secret1");
		Account a4 = new Account("mika","pass123","pass124");
		
		
		a1.showInfo();
		a2.showInfo();
		a3.showInfo();
		a4.showInfo();
		
	}

}
