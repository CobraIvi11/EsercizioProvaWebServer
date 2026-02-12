package demo;

import jakarta.jws.WebService;

@WebService(
        endpointInterface = "demo.HelloService",
        serviceName = "HelloServiceService",
        portName = "HelloServicePort"
)
public class HelloServiceImpl implements HelloService {

    @Override
    public String hello(String name) {
        if (name == null || name.isBlank()) {
            return "Ciao";
        }
        return "Ciao " + name.trim();
    }
}
