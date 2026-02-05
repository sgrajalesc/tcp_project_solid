package org.checho;

import org.checho.common.IConfigReader;
import org.checho.common.PropertiesManager;
import org.checho.network.IMessageService;
import org.checho.network.ITCPConfig;
import org.checho.network.TCPConfig;
import org.checho.network.TCPclient;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        IConfigReader reader = new PropertiesManager("application.properties");
        ITCPConfig itcpConfig = new TCPConfig(reader);
        IMessageService client = new TCPclient(itcpConfig);
        String response = client.sendMessage("checho");
        System.out.println("Respuesta: %s".formatted(response));
    }
}

