public class TestFactory{

    public static void main(String[] args){
        Document doc1 = new WordDocument();
        doc1.open();
        Document doc2 = new PdfDocument();
        doc2.open();
        Document doc3 = new ExcelDocument();
        doc3.open();

    }
}