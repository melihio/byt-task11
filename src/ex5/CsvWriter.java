package ex5;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;

public class CsvWriter {
	private final PrintWriter out;
	private final CsvFormatter formatter = new CsvFormatter();

	public CsvWriter() {
		this(new OutputStreamWriter(System.out));
	}

	public CsvWriter(Writer out) {
		this.out = new PrintWriter(out);
	}

	public void write(String[][] lines) {
		for (String[] line : lines) {
			out.println(formatter.formatLine(line));
		}
		out.flush();
	}
}
