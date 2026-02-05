package org.checho.network;

import org.checho.common.IConfigReader;

public class TCPConfig implements ITCPConfig {
    private final IConfigReader configReader;

    //inyección de dependencias
    public TCPConfig(IConfigReader configReader) {
        this.configReader = configReader;
    }

    @Override
    public String getHost() {
        return configReader.getString("server.adress");
    }

    @Override
    public int getPort() {
        return configReader.getInt("server.port");

    }
}
