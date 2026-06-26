# IMPORTANTE
### Instalar los siguientes paquetes:
- Lombok
- Spring Boot DevTools
- Spring Web
- Spring Data JPA
- MySQL Driver
- SpringDoc OpenAPI (Para este no funciona Spring Boot Framework 4.1.0, deben usar una anterior.)
### Agregar las siguientes dependencias en el archivo `pom.xml`:
    <dependencies>
            ...(otras dependencias)...
            <dependency>
                <groupId>com.h2database</groupId>
                <artifactId>h2</artifactId>
                <scope>runtime</scope>
            </dependency>
            <dependency>
                <groupId>io.github.encryptorcode</groupId>
                <artifactId>pluralize</artifactId>
                <version>1.0.0</version>
            </dependency>
    </dependencies>