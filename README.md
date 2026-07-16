# Palladio Webviewer 

## Running the Converter

1) Open the converter folder in the Palladio Bench
2) You may have to add the dependencies for Jackson. To to that:
   1) Go to Help > Install New Software
   2) In the `Work with:` field enter `https://download.eclipse.org/oomph/simrel-orbit/release`
   3) Click Add
   4) Select the packages `com.fasterxml.jackson.core.jackson-databind`, `com.fasterxml.jackson.core.jackson-core` and `com.fasterxml.jackson.core.jackson-annotations`
   5) Continue the instructions the wizard gives you
3) Open `Main.java` in the `test` source folder.
4) Change the `base` path to your desired model location and update the file names if below that if neccessary.
5) Run the file as a Unit test. The output files will automatically be generated where the web viewer expects them.