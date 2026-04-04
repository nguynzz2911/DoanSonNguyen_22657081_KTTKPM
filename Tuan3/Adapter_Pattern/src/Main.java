//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        XmlService legacyXmlSystem = new XmlService();

        IJsonService adapter = new XmlJsonAdapter(legacyXmlSystem);

        String jsonRequest = "{\"user\":\"Sơn Nguyên\", \"action\":\"login\"}";
        String jsonResponse = adapter.processData(jsonRequest);

        System.out.println("[WebClient] Kết quả JSON nhận được: " + jsonResponse);
    }
}