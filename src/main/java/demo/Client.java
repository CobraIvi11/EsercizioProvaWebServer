package demo;

import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.URL;

public class Client {

    public static void main(String[] args) throws Exception {

        URL wsdlUrl = new URL("http://localhost:8080/hello?wsdl");

        QName serviceName = new QName("http://demo/", "HelloServiceService");
        QName portName = new QName("http://demo/", "HelloServicePort");

        Service service = Service.create(wsdlUrl, serviceName);

        HelloService port = service.getPort(portName, HelloService.class);

        String risposta = port.hello("Cobra");

        System.out.println(risposta);
    }
}
