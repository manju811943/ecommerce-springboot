FROM mcr.microsoft.com/openjdk/jdk:21-azurelinux
COPY target/ecommerce.jar  /usr/app/
WORKDIR /usr/app/
EXPOSE 9090
ENTRYPOINT ["java", "-jar", "ecommerce.jar"]