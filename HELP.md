### Algorhythms

#### How to run the tests using maven cmds
- Build the project without running tests: `mvn clean install -DskipTests=true`
- Run tests for one class: `mvn test -Dtest="ClassName"`
- Run tests for multiple classes: `mvn test -Dtest="ClassName1,ClassName2"`
- Run tests by tag name: `mvn test -Dgroups=TagName`
- Generate Allure Test Report

#### Generate Allure Test Report
- Ensure to delete the target directory to prevent showing the test results from the previous run
- Ensure the Build is successful by running: `mvn clean install -DskipTests=true` or `mvn clean install`
- After the test run, a new target directory is overridden. Then Run the Allure cmd to view the report: `allure serve .\target\allure-results`

#### Generate Code Coverage Report
- Generate a JaCoCo report: `mvn jacoco:report`

#### Generate Javadocs
- Generate JavaDoc HTML Documentation: `mvn javadoc:javadoc`. This will generate the HTML documentation in: `target/site/apidocs/`
- Then open the `index.html` file in `target` folder with your browser to view the documentation.

#### Generate and Install Jar file
1. Generate JAR: `mvn clean package` or `mvn clean package -DskipTests`
2. Install the JAR in your local repository: `mvn install:install-file -Dfile=<path-to-your-jar> -DgroupId=<group-id> -DartifactId=<artifact-id> -Dversion=<version> -Dpackaging=jar`  
   Note: Replace <path-to-your-jar>, <group-id>, <artifact-id>, and <version> with the path to your JAR file, the group ID, the artifact ID, and the version of your project, respectively.
3. Then, add it as a dependency in your project's pom.xml:
```xml  
<dependency>  
    <groupId><group-id></groupId>  
    <artifactId><artifact-id></artifactId>  
    <version><version></version>  
</dependency>  
```
Example: mvn install:install-file -Dfile=<path-to-your-jar> -DgroupId=<group-id> -DartifactId=<artifact-id> -Dversion=<version> -Dpackaging=jar
- `mvn install:install-file "-Dfile=C:\dev\royal-it\argonaut\github-projects\utils\QE-Automation-itravel-test-data-generator\algorhythms-0.0.1-SNAPSHOT.jar" "-DgroupId=com.rccl" "-DartifactId=algorhythms "-Dversion=0.0.1-SNAPSHOT" "-Dpackaging=jar"`
```xml  
mvn install:install-file: This is the Maven command to install a file into the local repository.
-Dfile=...: This is the path to the .jar file you want to install. Please replace ... with the actual path to your .jar file.
-DgroupId=..., -DartifactId=..., -Dversion=...: These are the Maven coordinates for your .jar file. Please replace ... with the actual values.
-Dpackaging=jar: This indicates that the file is a .jar file.
```
