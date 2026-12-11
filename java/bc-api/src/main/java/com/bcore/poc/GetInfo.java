package com.bcore.poc;

import java.util.Map;

public class GetInfo {

    
    private String LocalAddr;
    private String LocalName;
    private int LocalPort;
    
    private String RemoteAddr;
    private String RemoteName;
    private int RemotePort;


    private String ServerName;
    private int ServerPort;

    private String Date;

    private String Method;
    private String RequestURL;
    private String QueryString;
    private String Protocol;
    private String Scheme;
    private Map<String, String> Headers;

    public String getMethod() { return Method; }
    public void setMethod(String method) { this.Method = method; }
    public String getRequestURL() { return RequestURL; }
    public void setRequestURL(String requestURL) { this.RequestURL = requestURL; }
    public String getQueryString() { return QueryString; }
    public void setQueryString(String queryString) { this.QueryString = queryString; }
    public String getProtocol() { return Protocol; }
    public void setProtocol(String protocol) { this.Protocol = protocol; }
    public String getScheme() { return Scheme; }
    public void setScheme(String scheme) { this.Scheme = scheme; }
    public Map<String, String> getHeaders() { return Headers; }
    public void setHeaders(Map<String, String> headers) { this.Headers = headers; }


    public String getLocalAddr() {
        return LocalAddr;
    }
    public String getServerName() {
        return ServerName;
    }
    public void setServerName(String serverName) {
        this.ServerName = serverName;
    }
    public int getServerPort() {
        return ServerPort;
    }
    public void setServerPort(int serverPort) {
        this.ServerPort = serverPort;
    }
    public String getDate() {
        return Date;
    }
    public void setDate(String date) {
        this.Date = date;
    }
    public int getRemotePort() {
        return RemotePort;
    }
    public void setRemotePort(int remotePort) {
        this.RemotePort = remotePort;
    }
    public String getRemoteName() {
        return RemoteName;
    }
    public void setRemoteName(String remoteName) {
        this.RemoteName = remoteName;
    }
    public String getRemoteAddr() {
        return RemoteAddr;
    }
    public void setRemoteAddr(String remoteAddr) {
        this.RemoteAddr = remoteAddr;
    }
    public int getLocalPort() {
        return LocalPort;
    }
    public void setLocalPort( int localPort) {
        this.LocalPort = localPort;
    }
    public String getLocalName() {
        return LocalName;
    }
    public void setLocalName(String localName) {
        this.LocalName = localName;
    }
    public void setLocalAddr(String localAddr) {
        this.LocalAddr = localAddr;
    }
    @Override
    public String toString() {
        return "{Date:" + Date + ", LocalAddr:" + LocalAddr + ", LocalName:" + LocalName + ", LocalPort:"
                + LocalPort + ", RemoteAddr:" + RemoteAddr + ", RemoteName:" + RemoteName + ", RemotePort:" + RemotePort
                + ", ServerName:" + ServerName + ", ServerPort:" + ServerPort
                + ", Method:" + Method + ", RequestURL:" + RequestURL + ", QueryString:" + QueryString
                + ", Protocol:" + Protocol + ", Scheme:" + Scheme + ", Headers:" + Headers + "}";
    }

}