/* Include MPI library for parallel communication functions */
#include <mpi.h>
/* Include standard I/O library for printf */
#include <stdio.h>
/* Include standard library for malloc and free */
#include <stdlib.h>

/*
 * mpi_sum.c - Parallel Array Sum using MPI
 * This program distributes an array of N integers across multiple MPI processes,
 * computes a partial sum on each process, and reduces all partial sums
 * into a final total sum on the root process (rank 0).
 */

int main(int argc, char* argv[]) {

    /* rank  - the ID of the current process (0 to size-1)
     * size  - total number of MPI processes
     * N     - total number of elements in the array
     */
    int rank, size, N = 16;

    /* array      - full array initialized only on the root process (rank 0)
     * local_sum  - partial sum computed by each individual process
     * total_sum  - final accumulated sum collected on the root process
     */
    int array[N], local_sum = 0, total_sum = 0;

    /* Initialize the MPI execution environment */
    MPI_Init(&argc, &argv);

    /* Get the rank (ID) of the current process within MPI_COMM_WORLD */
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);

    /* Get the total number of processes in the MPI communicator */
    MPI_Comm_size(MPI_COMM_WORLD, &size);

    /* Calculate how many array elements each process will receive */
    int elements_per_proc = N / size;

    /* Allocate memory for the sub-array that this process will work on */
    int *sub_array = (int*)malloc(elements_per_proc * sizeof(int));

    /* Only the root process (rank 0) initializes the full array */
    if (rank == 0) {
        for (int i = 0; i < N; i++) {
            array[i] = i + 1; // [1,2,3,...,16]
        }
    }

    /* Scatter equal-sized chunks of the array from root (rank 0) to all processes
     * Each process receives 'elements_per_proc' integers into its sub_array */
    MPI_Scatter(array, elements_per_proc, MPI_INT, sub_array, elements_per_proc,
    MPI_INT, 0, MPI_COMM_WORLD);

    /* Each process computes the sum of its own sub-array portion */
    for (int i = 0; i < elements_per_proc; i++) {
        local_sum += sub_array[i];
    }

    /* Each process prints its rank and the partial sum it computed */
    printf("Processor %d - Partial Sum: %d\n", rank, local_sum);

    /* Reduce all local_sum values from every process into total_sum on root (rank 0)
     * using MPI_SUM operation — adds all partial sums together */
    MPI_Reduce(&local_sum, &total_sum, 1, MPI_INT, MPI_SUM, 0, MPI_COMM_WORLD);

    /* Only the root process prints the final total sum */
    if (rank == 0) {
        printf("Total Sum: %d\n", total_sum);
    }

    /* Free the dynamically allocated sub-array memory */
    free(sub_array);

    /* Finalize and clean up the MPI execution environment */
    MPI_Finalize();
    return 0;
}
