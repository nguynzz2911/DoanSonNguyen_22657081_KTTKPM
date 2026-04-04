public class XmlService {
    public String processData(String xmlInput) {
        System.out.println("[XmlService] Đang xử lý XML: " + xmlInput);
        return "<response>success_from_xml</response>";  // kết quả XML
    }
}