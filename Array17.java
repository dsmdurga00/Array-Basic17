package arrays;

public class Array17 {

	public static void main(String[] args) {
		
		System.out.println("Deletion opeartion in Array.................\n");
		
		int[]arr = {10,20,30,40};
		
		int index = 2;
		int j=0;
		
		int[] newArr = new int[arr.length-1];
		
		for(int i=0; i<arr.length;i++)
		{
			if(i==index)
			{
				continue;
			}
			
			newArr[j] = arr[i];
			j++;
		}
		
		for(int x:newArr)
		{
			System.out.print(x + " ");
		}
	}

}
