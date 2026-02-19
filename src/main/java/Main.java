import java.util.List;

public class Main {
    public static void main(String[] args) {
        String[] columnMapping = {"id","firstName","lastName","country","age"};

        String fileName = "date.csv";
        String fileName2 = "date.xml";

        List<Employee> list = ParseWriteAndRead.parseCSV(columnMapping,fileName);
        List<Employee> list1 = ParseWriteAndRead.parseXML(fileName2);

         String json = ParseWriteAndRead.listToJson(list);
        String json1 = ParseWriteAndRead.listToJson(list1);

        ParseWriteAndRead.writeString(json,"date.json");
        ParseWriteAndRead.writeString(json1,"date2.json");

        String s = ParseWriteAndRead.readString("date.json");

        ParseWriteAndRead.jsonToList(s).forEach(System.out::println);

    }
}
