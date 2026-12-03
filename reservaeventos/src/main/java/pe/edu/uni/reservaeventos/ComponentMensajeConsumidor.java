package pe.edu.uni.reservaeventos;

import java.util.Map;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component 
public class ComponentMensajeConsumidor {

    @JmsListener(destination = "cola.mq")
    public void recibirMensaje(String mensaje) {
        System.out.println("Mensaje recibido: "+mensaje);
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> map = om.readValue(mensaje, Map.class);
        System.out.println("Recibido: "+map);
    }
}