package WebSocket.maya.socket.controller;

import WebSocket.maya.socket.model.Message;
import WebSocket.maya.socket.model.OutputMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.text.SimpleDateFormat;
import java.util.Date;

@Controller
public class ChatController {
    @MessageMapping("/send")
    @SendTo("/topic/chat")
    public OutputMessage sendMessage(Message message){
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        return  new OutputMessage(message.getSender(),message.getContent(),time);
    }
}
