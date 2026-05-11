package first;
import mpi.*;
public class MPISum {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		MPI.Init(args);
		
		int N=10;
		int []arr= {1,2,3,4,5,6,7,8,9,10};
		
		int rank=MPI.COMM_WORLD.Rank();
		int size=MPI.COMM_WORLD.Size();
		
		int elePerProcess=N/size;
		int rem=N%size;
		
		int start=rank*elePerProcess+Math.min(rank,rem);
		int localCnt=elePerProcess+(rank<rem?1:0);
		int end=start+localCnt;
		
		int localSum=0;
		
		for(int i=start;i<end;i++) {
			localSum+=arr[i];
		}
		System.out.println("Process:"+rank+" Partial sum is:-"+localSum);
		
		if(rank!=0) {
			int []sendBuff= {localSum};
			MPI.COMM_WORLD.Send(sendBuff, 0, 1,MPI.INT, 0,0);
		}
		else {
			int totalSum=localSum;
			
			for(int i=1;i<size;i++) {
				int []recBuff=new int[1];
				MPI.COMM_WORLD.Recv(recBuff, 0,1, MPI.INT, i, 0);
				totalSum+=recBuff[0];
			}
			
			System.out.println("TOtal sum is:-"+totalSum);
			
		}
		
		MPI.Finalize();

	}

}

//properties -> Java Build Path → Libraries
//Click Add External JARs (Classpath)
//browse home:\mpj\lib\mpj.jar

//open CMD-> dir bin\first (See MPI_SUM.class)
//(on terminal in Assign4)
//export MPJ_HOME=~/mpj-v0_44
//export PATH=$MPJ_HOME/bin:$PATH

//(/C/MPI)mpjrun.bat -np 4 -cp .\bin first.MPI_Sum
