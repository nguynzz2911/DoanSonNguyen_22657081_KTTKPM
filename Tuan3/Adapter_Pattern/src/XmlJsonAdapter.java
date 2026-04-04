public class XmlJsonAdapter implements IJsonService {
    private final XmlService xmlService;

    public XmlJsonAdapter(XmlService xmlService) {
        this.xmlService = xmlService;
    }

    @Override
    public String processData(String jsonInput) {

        String xmlInput = convertJsonToXml(jsonInput);
        System.out.println("[Adapter] Đã chuyển JSON → XML: " + xmlInput);

        String xmlOutput = xmlService.processData(xmlInput);

        String jsonOutput = convertXmlToJson(xmlOutput);
        System.out.println("[Adapter] Đã chuyển XML → JSON: " + jsonOutput);

        return jsonOutput;
    }

    private String convertJsonToXml(String json) {
        return "<data><input>" + json.replace("\"", "") + "</input></data>";
    }

    // Chuyển XML → JSON (thực tế dùng thư viện)
    private String convertXmlToJson(String xml) {
        return "{\"status\":\"success\", \"message\":\"" + xml + "\"}";
    }
}