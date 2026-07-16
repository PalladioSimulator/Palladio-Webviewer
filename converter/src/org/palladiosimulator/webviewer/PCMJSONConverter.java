package org.palladiosimulator.webviewer;

import java.io.IOException;
import java.nio.file.Path;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.nio.file.Files;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.palladiosimulator.webviewer.transformer.AbstractTransformer;
import org.palladiosimulator.pcm.PcmPackage;
import org.palladiosimulator.pcm.util.PcmResourceFactoryImpl;
import org.palladiosimulator.webviewer.jsonmodel.JsonObject;


public class PCMJSONConverter {

	private final Map<String, byte[]> files;
	private final ObjectMapper mapper;
	private final ResourceSet resourceSet;
	
	public PCMJSONConverter() {
		PcmPackage.eINSTANCE.eClass();
		PCMJSONConverter.registerResourceLoaders();
		
		files = new HashMap<>();
		mapper = new ObjectMapper();
		resourceSet = new ResourceSetImpl();
	}
	
	public void save(Path folder) throws IOException {		
		Files.createDirectories(folder);
		for (var pair : files.entrySet()) {
			Path path = folder.resolve(pair.getKey() + ".json");
			Files.write(path, pair.getValue());
		}
	}
	
	public<T extends EObject> void loadFile(Path file, AbstractTransformer<T> transformer, String key) throws IOException {
		URI uri = URI.createFileURI(file.toAbsolutePath().toString());
		Resource resource = loadResource(uri);
		List<JsonObject> l = resource.getContents().stream().map(e -> transformer.transform((T)e)).toList();
		byte[] json = mapper.writeValueAsBytes(l);
		files.put(key, json);
	}
	
	private Resource loadResource(URI uri) {

	    return resourceSet.getResource(uri, true);
	}
	
	private static void registerResourceLoaders() {
		String[] keys = new String[]{"allocation", "repository", "system", "resourceenvironment", "usagemodel", "nodecharacteristics"};
		for (String key : keys) {
			Resource.Factory.Registry.INSTANCE
		    .getExtensionToFactoryMap()
		    .put(
		        key,
		        new PcmResourceFactoryImpl()
		    );
		}
	}
}
