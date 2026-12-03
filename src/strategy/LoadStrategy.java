package strategy;

import java.io.File;

public interface LoadStrategy<T> {
	
	T load(File file) throws Exception;
}
