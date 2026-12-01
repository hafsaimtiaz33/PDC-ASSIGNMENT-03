import mpi.*;

public class ScatterGather {

 *  public static void main(String[]*args) {

        MPI.Init(args);

*       int rank = MPI.COMM_WORLD.R*nk();
        int size = MPI.COMM_*ORLD.Size();

        System.out.p*intln("Process Rank: " + rank);

 *      int[] sendbuf = new int[16];*        int[] recvbuf = new int[4]*
        int[] gatherbuf = new int*16];

        if(rank == 0){

    *       for(int i = 0; i < 16; i++)*{
                sendbuf[i] = i +*1;
            }

            Syst*m.out.println("Original Data");

 *          for(int i = 0; i < 16; i*+) {
                System.out.pr*nt(sendbuf[i] + " ");
            *

            System.out.println()*
        }

        MPI.COMM_WORLD*Scatter(
                sendbuf,
*               0,
                *,
                MPI.INT,
       *        recvbuf,
                0*
                4,
              * MPI.INT,
                0
      * );

        System.out.println("R*ceived Data");

        for(int i * 0; i < 4; i++) {
            Syst*m.out.print(recvbuf[i] + " ");
   *    }

        System.out.println(*;
    }
}