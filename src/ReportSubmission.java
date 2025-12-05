abstract class ReportSubmission {
	public final void submitReport() {
		writeTitle();
		writeContent();
		if (needsCheck()) {
			checkByTeacher(); // オプション処理 
		}
		printReport();
		submit();
	}

	protected boolean needsCheck() {
		return false;
	} // デフォルト false 

	protected void checkByTeacher() {
		System.out.println("先生に確認してもらいました。");
	}

	protected abstract void writeContent();

	private void writeTitle() {
		System.out.println("タイトルを書きました。");
	}

	private void printReport() { System.out.println("レポートを印刷しました。"); } 

	private void submit() {
		System.out.println("レポートを提出しました。");
	}
}

class EnglishReport extends ReportSubmission {
	@Override
	protected void writeContent() {
		System.out.println("英語でエッセイを書きました。");
	}

	@Override
	protected boolean needsCheck() {
		return true;
	}
	// チェックが必要 
}

class InformationReport extends ReportSubmission {
	@Override
	protected void writeContent() {
		System.out.println(("コンパイルと実行をしました。"));
	}
	
	@Override
	protected boolean needsCheck() {
		return true;
	}
}