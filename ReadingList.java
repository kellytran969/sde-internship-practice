public class ReadingList {
    public static void main(String[] args) { //static: call main without creating ReadingList object
        String[] titles = {"The Midnight Library", "Pride and Prejudice", "The Hunger Games"};
        //String[]: 3 titles
        for (String title : titles) {
            System.out.println(title);
        }
    }
}
