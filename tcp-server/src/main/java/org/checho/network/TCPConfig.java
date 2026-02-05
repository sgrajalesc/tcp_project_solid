package org.checho.network;

import org.checho.common.IConfigReader;

public class TCPConfig implements ITCPConfig{
    private final IConfigReader configReader;

    public TCPConfig(IConfigReader configReader) {
        this.configReader = configReader;
    }

    @Override
    public int getPort() {
        return configReader.getInt("server.port");
    }
}
