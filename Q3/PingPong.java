import mpi.*;

public class PingPong {

    public static void main(String[] args) {

        MPI.Init(args);

        int rank;
        int size;

        rank = MPI.COMM_WORLD.Rank();
        size = MPI.COMM_WORLD.Size();

        int[] message = new int[1];

        if(rank == 0)
        {
            message[0] = 0;

            System.out.println("Process 0 started");
        }

    }

}