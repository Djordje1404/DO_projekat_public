package strategy;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class LogSaveStrategy implements SaveStrategy {

	private List<String> logEntries;
	
	public LogSaveStrategy(List<String> logEntries) {
		this.logEntries = new ArrayList<>(logEntries);
	}
	
	@Override
	public void save(File file) throws IOException {
		Files.write(file.toPath(), logEntries, StandardCharsets.UTF_8);
	}

	
}
