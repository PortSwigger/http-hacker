package httpraider.model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.UUID;

public class StreamModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String id;
    private String name;
    private byte[] clientRequest;
    private byte[] requestQueue;
    private byte[] responseQueue;
    private ConnectionSettingsModel connectionSettingsModel;
    private ArrayList<HistoryEntry> history;
    private int historyCounter;

    private static final int HISTORY_LIMIT = 50;

    public StreamModel(){
        id = UUID.randomUUID().toString();
        connectionSettingsModel = new ConnectionSettingsModel();
        clientRequest = new byte[0];
        requestQueue = new byte[0];
        responseQueue = new byte[0];
        name = "";
        history = new ArrayList<>();
        historyCounter = 0;
    }

    public StreamModel(String name) {
        id = UUID.randomUUID().toString();
        connectionSettingsModel = new ConnectionSettingsModel();
        clientRequest = new byte[0];
        requestQueue = new byte[0];
        responseQueue = new byte[0];
        this.name = name;
        history = new ArrayList<>();
        historyCounter = 0;
    }

    public StreamModel(String name, byte[] clientRequest, byte[] requestQueue, byte[] responseQueue, ConnectionSettingsModel connectionSettingsModel) {
        id = UUID.randomUUID().toString();
        this.clientRequest = clientRequest;
        this.requestQueue = requestQueue;
        this.responseQueue = responseQueue;
        this.connectionSettingsModel = connectionSettingsModel;
        this.name = name;
        history = new ArrayList<>();
        historyCounter = 0;
    }

    public String getId() { return id; }

    public byte[] getClientRequest() {
        return clientRequest;
    }

    public void setClientRequest(byte[] v) {
        clientRequest = v;
    }

    public byte[] getRequestQueue() {
        return requestQueue;
    }

    public void setRequestQueue(byte[] v) {
        requestQueue = v;
    }

    public byte[] getResponseQueue() {
        return responseQueue;
    }

    public void setResponseQueue(byte[] v) {
        responseQueue = v;
    }

    public ConnectionSettingsModel getConnectionSettings() {
        return connectionSettingsModel;
    }

    public void setConnectionSettings(ConnectionSettingsModel v) {
        connectionSettingsModel = v;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<HistoryEntry> getHistory() {
        return history;
    }

    public void addHistoryEntry(byte[] req, byte[] res) {
        historyCounter++;
        history.add(new HistoryEntry(historyCounter, req, res));
        enforceHistoryLimit();
    }

    private void enforceHistoryLimit() {
        while (history.size() > HISTORY_LIMIT) {
            history.remove(0);
        }
    }

    @Serial
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        if (history == null) {
            history = new ArrayList<>();
            historyCounter = 0;
        }
    }
}
