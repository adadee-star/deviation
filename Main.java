public class Main {
    public static void main(String[] args) {
        DataSet dataset = new DataSet(100);
        dataset.add(10);
        dataset.add(12);
        dataset.add(14);
        dataset.add(16);
        dataset.add(18);
        System.out.println("Standard Deviation: " + dataset.getStandardDeviation());

        DataSet[] datasets = new DataSet[3];

        DataSet ds1 = new DataSet(10);
        ds1.add(2);
        ds1.add(4);
        ds1.add(6);

        DataSet ds2 = new DataSet(10);
        ds2.add(1);
        ds2.add(3);
        ds2.add(5);
        DataSet ds3 = new DataSet(10);
        ds3.add(10);
        ds3.add(20);

        datasets[0] = ds1;
        datasets[1] = ds2;
        datasets[2] = ds3;

        System.out.println("Average of Averages: " + DataSet.calculateAverage(datasets));
    }
}