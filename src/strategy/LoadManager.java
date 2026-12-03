package strategy;

import java.io.File;

public class LoadManager<T> {

	private LoadStrategy<T> loadStrategy;
	
	public void setLoadStrategy(LoadStrategy<T> loadStrategy) {
		this.loadStrategy = loadStrategy;
	}
	
	public T load(File file) throws Exception {
		if(loadStrategy == null) {
			throw new IllegalStateException("Load strategy is not set.");
		}
		
		return loadStrategy.load(file);
	}
}
