package strategy;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

public class LogLoadStrategy implements LoadStrategy<List<String>> {

	@Override
	public List<String> load(File file) throws Exception {
		return Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
	}

	
}
