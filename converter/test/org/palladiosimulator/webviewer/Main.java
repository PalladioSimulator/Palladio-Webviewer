package org.palladiosimulator.webviewer;

import org.junit.Test;
import org.palladiosimulator.webviewer.transformer.*;

import java.io.IOException;
import java.nio.file.Path;

public final class Main {

	String base = "C:/Users/alexa/Projects/Palladio/example/Minimum_Project_Example";
	String savePath = "../webViewer/public";
	
	String allocation = "default.allocation";
	String repository = "default.repository";
	String resourceEnvironment = "My.resourceenvironment";
	String system = "default.system";
	String usageModel = "default.usagemodel";
	
	@Test
	public void main() throws IOException {
	    PCMJSONConverter fileLoader = new PCMJSONConverter();

	    fileLoader.loadFile(
	        Path.of(base, allocation),
	        new AllocationTransformer(),
	        "allocation"
	    );

	    fileLoader.loadFile(
	        Path.of(base, repository),
	        new RepositoryTransformer(),
	        "repository"
	    );

	    fileLoader.loadFile(
	        Path.of(base, resourceEnvironment),
	        new ResourceEnvironmentTransformer(),
	        "resourceEnvironment"
	    );

	    fileLoader.loadFile(
	        Path.of(base, system),
	        new SystemTransformer(),
	        "system"
	    );

	    fileLoader.loadFile(
	        Path.of(base, usageModel),
	        new UsageModelTransformer(),
	        "usageModel"
	    );
	    
	    fileLoader.save(Path.of(savePath));
	}
}
