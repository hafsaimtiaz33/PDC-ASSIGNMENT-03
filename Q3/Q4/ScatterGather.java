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

        if(rank == 0) {

            for(int i = 0; i < 16; i++) {
                sendbuf[i] = i + 1;
            }

            System.out.println("Original Data");

            for(int i = 0; i < 16; i++) {
                System.out.print(sendbuf[i] + " ");
            }

            System.out.println();
        }

        MPI.COMM_WORLD.Scatter(
                sendbuf,
                0,
                4,
                MPI.INT,
                recvbuf,
                0,
                4,
                MPI.INT,
                0
        );

        System.out.println("Received Data");

        for(int i = 0; i < 4; i++) {
            System.out.print(recvbuf[i] + " ");
        }

        System.out.println();

        for(int i = 0; i < 4; i++) {
            recvbuf[i] = recvbuf[i] * 2;
        }

        System.out.println("Processed Data");

        for(int i = 0; i < 4; i++) {
            System.out.print(recvbuf[i] + " ");
        }

        System.out.println();

        MPI.COMM_WORLD.Gather(
                recvbuf,
                0,
                4,
                MPI.INT,
                gatherbuf,
                0,
                4,
                MPI.INT,
                0
        );

        if(rank == 0) {

            System.out.println("Final Gathered Data");

            for(int i = 0; i < 16; i++) {
                System.out.print(gatherbuf[i] + " ");
            }

            System.out.println();
        }

        MPI.Finalize();
    }
}