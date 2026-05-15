import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class ListTester {

    public static void main(String[] args)throws IOException {
        int[] Nvalues = {10, 100, 1000, 10000, 100000};
        Random rand = new Random();

        FileWriter fw = new FileWriter("testrunn.txt");

        for(int N:  Nvalues){
            fw.write("\n================ N = " + N + " ================\n");
            MyArrayList<Integer> list = new MyArrayList<>();
            ArrayList<Integer> list2 = new ArrayList<>();
            MyLinkedList<Integer> list3 = new MyLinkedList<>();
            LinkedList<Integer> list4 = new LinkedList<>();

            long [] insertMyarray = new long[3];
            long [] insertThearray = new long[3];
            long [] insertMylinklist = new long[3];
            long [] insertThelinklist = new long[3];


            //Insertion TEST
            fw.write("Insert@start(ms)\tInsert@end(ms)\tInsert@random(ms)\n");

            //Insert at Start
            //MyArray
            long startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                list.add(0, rand.nextInt(2 * N));
            }
            insertMyarray[0] = (System.nanoTime() - startTime) / 1_000_000;
            list.clear();

            //TheArray
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                list2.add(0, rand.nextInt(2 * N));
            }
            insertThearray[0] = (System.nanoTime() - startTime) / 1_000_000;
            list2.clear();

            //Mylinkedlist
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                list3.add(0, rand.nextInt(2 * N));  // Changed from list to list3
            }
            insertMylinklist[0] = (System.nanoTime() - startTime) / 1_000_000;
            list3.clear();

            //Thelinkedlist
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                list4.add(0, rand.nextInt(2 * N));
            }
            insertThelinklist[0] = (System.nanoTime() - startTime) / 1_000_000;
            list4.clear();


            ///Insert at End
            //MyArray
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                list.add(rand.nextInt(2 * N));
            }
            insertMyarray[1] = (System.nanoTime() - startTime) / 1_000_000;
            list.clear();

            //TheArray
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                list2.add(rand.nextInt(2 * N));
            }
            insertThearray[1] = (System.nanoTime() - startTime) / 1_000_000;
            list2.clear();

            //Mylinkedlist
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                list3.add(rand.nextInt(2 * N));
            }
            insertMylinklist[1] = (System.nanoTime() - startTime) / 1_000_000;
            list3.clear();

            //Thelinkedlist
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                list4.add(rand.nextInt(2 * N));
            }
            insertThelinklist[1] = (System.nanoTime() - startTime) / 1_000_000;
            list4.clear();

            //Insert at Random Index
            //MyArray
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                int index = list.size() == 0 ? 0 : rand.nextInt(list.size());
                list.add(index, rand.nextInt(2 * N));
            }
            insertMyarray[2] = (System.nanoTime() - startTime) / 1_000_000;
            list.clear();

            //TheArray
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                int index = list2.size() == 0 ? 0 : rand.nextInt(list2.size());
                list2.add(index, rand.nextInt(2 * N));
            }
            insertThearray[2] = (System.nanoTime() - startTime) / 1_000_000;
            list2.clear();

            //Mylinkedlist - FIXED!
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                int index = list3.size() == 0 ? 0 : rand.nextInt(list3.size());  // Changed from list to list3
                list3.add(index, rand.nextInt(2 * N));
            }
            insertMylinklist[2] = (System.nanoTime() - startTime) / 1_000_000;
            list3.clear();

            //Thelinkedlist
            startTime = System.nanoTime();
            for (int i = 0; i < N; i++) {
                int index = list4.size() == 0 ? 0 : rand.nextInt(list4.size());
                list4.add(index, rand.nextInt(2 * N));
            }
            insertThelinklist[2] = (System.nanoTime() - startTime) / 1_000_000;
            list4.clear();

            fw.write("MyArrayList  " + insertMyarray[0] +"\t\t\t"+insertMyarray[1]+"\t\t\t"+insertMyarray[2]+ "\n");
            fw.write("ArrayList    " + insertThearray[0] +"\t\t\t"+insertThearray[1]+"\t\t\t"+insertThearray[2]+"\n");
            fw.write("MyLinkedList " + insertMylinklist[0] +"\t\t\t"+insertMylinklist[1]+"\t\t\t"+insertMylinklist[2]+ "\n");
            fw.write("LinkedList   " + insertThelinklist[0] +"\t\t\t"+insertThelinklist[1]+"\t\t\t"+insertThelinklist[2]+ "\n");

            //REMOVAL TEST
            MyArrayList<Integer> list10 = new MyArrayList<>();
            ArrayList<Integer> list20 = new ArrayList<>();
            MyLinkedList<Integer> list30 = new MyLinkedList<>();
            LinkedList<Integer> list40 = new LinkedList<>();

            fw.write("\nRemove@start(ms)\tRemove@end(ms)\tRemove@random(ms)\tRemove@byValue(ms)\n");
            long[] removeMyarray = new long[4];
            long[] removeThearray = new long[4];
            long[] removeMylinklist = new long[4];
            long[] removeThelinklist = new long[4];

            // fill lists with N random elements
            for (int i = 0; i < N; i++) {
                list10.add(rand.nextInt(2 * N));
                list20.add(rand.nextInt(2 * N));
                list30.add(rand.nextInt(2 * N));
                list40.add(rand.nextInt(2 * N));
            }

            //Remove from Start
                //My array
                 startTime = System.nanoTime();
                while (list10.size()>0) {
                    list10.remove(0);
                }
                removeMyarray[0] = (System.nanoTime() - startTime) / 1_000_000;

                //The array
                startTime = System.nanoTime();
                while (list20.size()>0){
                    list20.remove(0);
                }
                removeThearray[0] = (System.nanoTime() - startTime) / 1_000_000;

                //My linked list
                startTime = System.nanoTime();
                while (list30.size()>0){
                    list30.remove(0);
                }
                removeMylinklist[0] = (System.nanoTime() - startTime) / 1_000_000;

                //The linked list
                startTime = System.nanoTime();
                while (list40.size()>0){
                    list40.remove(0);
                }
                removeThelinklist[0] = (System.nanoTime() - startTime) / 1_000_000;

            list10.clear(); list20.clear(); list30.clear(); list40.clear();
            for (int i = 0; i < N; i++) {
                list10.add(rand.nextInt(2 * N));
                list20.add(rand.nextInt(2 * N));
                list30.add(rand.nextInt(2 * N));
                list40.add(rand.nextInt(2 * N));
            }
            //Remove at the end
                //My array
                startTime = System.nanoTime();
                while (list.size() > 0){
                    list10.remove(list10.size() - 1);
                }
                removeMyarray[1] = (System.nanoTime() - startTime) / 1_000_000;

                //The array
                startTime = System.nanoTime();
                while (list2.size() > 0){
                    list20.remove(list20.size() - 1);
                }
                removeThearray[1] = (System.nanoTime() - startTime) / 1_000_000;

                //My Linkedlist
                startTime = System.nanoTime();
                while (list3.size() > 0){
                    list30.remove(list30.size() - 1);
                }
                removeMylinklist[1] = (System.nanoTime() - startTime) / 1_000_000;

                //the linkedlist
                startTime = System.nanoTime();
                while (list4.size() > 0){
                    list40.remove(list40.size() - 1);
                }
                removeThelinklist[1] = (System.nanoTime() - startTime) / 1_000_000;

            //Remove at random index
            list10.clear(); list20.clear(); list30.clear(); list40.clear();
            for (int i = 0; i < N; i++) {
                list10.add(rand.nextInt(2 * N));
                list20.add(rand.nextInt(2 * N));
                list30.add(rand.nextInt(2 * N));
                list40.add(rand.nextInt(2 * N));
            }

            //My array
            startTime = System.nanoTime();
            while (list10.size() > 0){
                int index = rand.nextInt(list10.size());
                list10.remove(index);
            }
            removeMyarray[2] = (System.nanoTime() - startTime) / 1_000_000;

            //The array
            startTime = System.nanoTime();
            while (list20.size() > 0){
                int index = rand.nextInt(list20.size());
                list20.remove(index);
            }
            removeThearray[2] = (System.nanoTime() - startTime) / 1_000_000;

            //My Linkedlist
            startTime = System.nanoTime();
            while (list30.size() > 0){
                int index = rand.nextInt(list30.size());
                list30.remove(index);
            }
            removeMylinklist[2] = (System.nanoTime() - startTime) / 1_000_000;

            //the linkedlist
            startTime = System.nanoTime();
            while (list40.size() > 0){
                int index = rand.nextInt(list40.size());
                list40.remove(index);
            }
            removeThelinklist[2] = (System.nanoTime() - startTime) / 1_000_000;

            //Remove by value
            list10.clear(); list20.clear(); list30.clear(); list40.clear();
            for (int i = 0; i < N; i++) {
                list10.add(rand.nextInt(2 * N));
                list20.add(rand.nextInt(2 * N));
                list30.add(rand.nextInt(2 * N));
                list40.add(rand.nextInt(2 * N));
            }

            //My array
            startTime = System.nanoTime();
            while (list10.size() > 0){
                Integer valueToRemove = rand.nextInt(2 * N);
                list10.remove(valueToRemove);
            }
            removeMyarray[3] = (System.nanoTime() - startTime) / 1_000_000;

            //The array
            startTime = System.nanoTime();
            while (list20.size() > 0){
                Integer valueToRemove = rand.nextInt(2 * N);
                list20.remove(valueToRemove);
            }
            removeThearray[3] = (System.nanoTime() - startTime) / 1_000_000;

            //My Linkedlist
            startTime = System.nanoTime();
            while (list30.size() > 0){
                Integer valueToRemove = rand.nextInt(2 * N);
                list30.remove(valueToRemove);
            }
            removeMylinklist[3] = (System.nanoTime() - startTime) / 1_000_000;

            //the linkedlist
            startTime = System.nanoTime();
            while (list40.size() > 0){
                Integer valueToRemove = rand.nextInt(2 * N);
                list40.remove(valueToRemove);
            }
            removeThelinklist[3] = (System.nanoTime() - startTime) / 1_000_000;

            fw.write("MyArrayList  " + removeMyarray[0] +"\t\t\t"+removeMyarray[1]+"\t\t\t"+removeMyarray[2]+"\t\t\t"+removeMyarray[3]+ "\n");
            fw.write("ArrayList    " + removeThearray[0] +"\t\t\t"+removeThearray[1]+"\t\t\t"+removeThearray[2]+"\t\t\t"+removeThearray[3]+"\n");
            fw.write("MyLinkedList " + removeMylinklist[0] +"\t\t\t"+removeMylinklist[1]+"\t\t\t"+removeMylinklist[2]+"\t\t\t"+removeMylinklist[3]+ "\n");
            fw.write("LinkedList   " + removeThelinklist[0] + "\t\t\t"+removeThelinklist[1]+"\t\t\t"+removeThelinklist[2]+"\t\t\t"+removeThelinklist[3]+"\n");

        }

        fw.close();
    }
}
