# spring-boot-authentik-demo

Demonstrates usage of `spring-boot-starter-security` with OAuth2 e.g. using [authentik](https://goauthentik.io/) to secure parts of your [Spring Boot](https://spring.io/projects/spring-boot) application.

## Configuration

Register new application with OAuth2/OpenID provider in your authentik instance with standard scopes: 
- openid
- profile
- email

Then set the OAuth2 configuration parameters in [src/main/resources/application.yaml](src/main/resources/application.yaml).

Routes except `/secure/*` are served to the public. Visit `http://localhost:8080/secure/me` to check the authentication flow and it should return your user claims.

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/4.1.0/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.1.0/maven-plugin/build-image.html)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

