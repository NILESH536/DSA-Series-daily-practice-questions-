
	// Online Free Java compiler to run Java program online

	public class Methods{
		static void print2table(){
			for(int i = 1;i <=10;i++){
				int ans =2*i;
				System.out.println("->" + ans);
			}
		}
		static void printSum(int x, int y){
			System.out.println("Sum:" + (x+y));

		}
		static void printMultiplication(int a,int b){
			int ans = a*b;
			System.out.println("Result:" + ans);
			return;
		static void fun(int m){
			if(m==0) return;
			m =m-1;
			fun(m);
			System.out.println(m);

		}
		}
		public static void main(String[] args){
			System.out.println("hi");
			fun(3);
			System.out.println("bye");

		}
	}