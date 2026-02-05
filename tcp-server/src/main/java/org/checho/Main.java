package org.checho;

import org.checho.bussiness.IMessageProcessor;
import org.checho.bussiness.NameProcessor;
import org.checho.common.IConfigReader;
import org.checho.common.PropertiesManager;
import org.checho.network.INetworkService;
import org.checho.network.ITCPConfig;
import org.checho.network.TCPConfig;
import org.checho.network.TCPServer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        IConfigReader reader = new PropertiesManager("application.properties");
        ITCPConfig itcpConfig = new TCPConfig(reader);
        IMessageProcessor processor = new NameProcessor();
        INetworkService server = new TCPServer(itcpConfig, processor);
        server.start();
        }
    }
