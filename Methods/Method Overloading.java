
	// Online Free Java compiler to run Java program online

	public class Main {
		 static int  add(int p,int q){
			int sum  = p+q;
			return sum;
		}
		 static int add(int p,int q,int r){
			int ans = p+q+r;
			return ans;
		}
		public static void main(String[] args) {
			int ans1 = add(1,2);
			int ann2 = add(3,3);
			System.out.println("ans1: " + ans1 );
			System.out.println("ans2: " + ann2);
		}
	}