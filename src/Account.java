
public class Account {
	
	String username;
	String password;
	String status;
	
	Account(String name){
		
		username = name;
		password = "temp1234";
		status = "仮登録";
		
		System.out.println("[INFO]" + name + "さんの仮登録を作成しました。");
	}
	
	Account(String name, String pass, String confirm){
		
		username = name;
		if(!pass.equals(confirm)) {
			System.out.println("[NG]パスワードが一致しません。仮登録に切り替えます。");
			password = "temp1234";
			status = "エラー(パスワード不一致)";
			return;
		}else if(pass.length() < 6) {
			System.out.println("[NG]パスワードが短すぎます(6文字以上)仮登録に切り替えます。");
			password = "temp1234";
			status = "エラー(短すぎ)";
			return;
		}
		
		password = pass;
		status = "登録済";
		System.out.println("[OK]登録が完了しました。");
		
	}
	
	void showInfo(){
		System.out.println("ユーザー名:" + username + "/状態:" + status + "/パスワード文字数:" + password.length() + "文字");
	}
	

}
