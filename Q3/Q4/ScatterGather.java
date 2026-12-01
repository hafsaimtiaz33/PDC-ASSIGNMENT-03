import mpi.*;

public class ScatterGather {

 *  public static void main(String[]*args) {

        MPI.Init(args);

*       int rank = MPI.COMM_WORLD.R*nk*);
        int size = MPI.COMM_WOR*D.Size();

        System.out.prin*ln("Process Rank: " + rank);

    *   int[] sendbuf = new int[16];
  *     int[] recvbuf = new int[4];
 *      int[] gatherbuf = new int[16];

        if(rank == 0){

       *    for(int i = 0; i < 16; i++) {
*               sendbuf[i] = i + 1;*            }

            System.*ut.println("Original Data");

    *       for(int i = 0; i < 16; i++) {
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

    }
}