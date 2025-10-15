
public class TaskManagerApp {

	public static void main(String[] args) {
		
		Task jyugyo = new Task("授業資料の作成","2025-10-16",3);
		Task daigakusai = new Task("大学祭の準備","2025-10-30",1);
		Task okyan = new Task("オープンキャンパスの準備","2025-10-25",2);
		Task num = new Task();
		
		jyugyo.showInfo();
		daigakusai.showInfo();
		okyan.showInfo();
		num.showInfo();
	}

}
