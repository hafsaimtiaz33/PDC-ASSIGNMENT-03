import mpi.*;

public class ScatterGather {

    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        System.out.println("Process Rank: " + rank);

        int[] sendbuf = new int[16];
        int[] recvbuf = new int[4];
        int[] gatherbuf = new int[16];

        if(rank == 0){

            sendbuf[0] = 1;
            sendbuf[1] = 2;
            sendbuf[2] = 3;
            sendbuf[3] = 4;

        }

    }
}