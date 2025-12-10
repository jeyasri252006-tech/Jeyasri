package Pattern;

public class Pattern6 {
	public static void main(String[] args) {
		int n=5;
		for(int i=0; i<=n; i++) {
			for(int k=n; k>i;k--) {
				System.out.print("");
			}
			for(int j=0; j<=i*2;j++) {
				System.out.print("*");
			}
			System.out.println();	
		}
		

	}

}
