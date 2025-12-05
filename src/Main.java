public class Main {
	public static void main(String[] args) {
		ReportSubmission info = new InformationReport();
		ReportSubmission english = new EnglishReport();

		System.out.println("=== 情報レポート ===");
		info.submitReport();

		System.out.println("\n=== 英語レポート ===");
		english.submitReport();
	}
}