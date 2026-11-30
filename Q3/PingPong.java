import mpi.*;

public class PingPong {

    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        System.out.println("Total Processes = " + size);

        int[] message = new int[1];

        if (rank == 0) {

            message[0] = 0;

            System.out.println("Process 0 started");

            MPI.COMM_WORLD.Send(
                    message,
                    0,
                    1,
                    MPI.INT,
                    1,
                    0);

            MPI.COMM_WORLD.Recv(
                    message,
                    0,
                    1,
                    MPI.INT,
                    1,
                    0);

            System.out.println("Final Value = " + message[0]);

        } else if (rank == 1) {

            MPI.COMM_WORLD.Recv(
                    message,
                    0,
                    1,
                    MPI.INT,
                    0,
                    0);

            message[0]++;

            System.out.println("Value = " + message[0]);

            MPI.COMM_WORLD.Send(
                    message,
                    0,
                    1,
                    MPI.INT,
                    0,
                    0);
        }

        MPI.Finalize();
    }
}