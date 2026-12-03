package strategy;

import java.io.File;
import java.io.IOException;

public class SaveManager {

	private SaveStrategy saveStrategy;
	
	public void setSaveStrategy(SaveStrategy saveStrategy) {
		this.saveStrategy = saveStrategy;
	}
	
	public void save(File file) throws IOException {
		if(saveStrategy == null) {
			throw new IllegalStateException("Save strategy is not set.");
		}
		
		saveStrategy.save(file);
	}
}
