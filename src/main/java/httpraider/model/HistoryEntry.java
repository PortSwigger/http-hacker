package httpraider.model;

import java.io.Serial;
import java.io.Serializable;

public class HistoryEntry implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final int index;
    private final byte[] requestQueue;
    private final byte[] responseQueue;

    public HistoryEntry(int index, byte[] requestQueue, byte[] responseQueue) {
        this.index = index;
        this.requestQueue = requestQueue;
        this.responseQueue = responseQueue;
    }

    public int getIndex() {
        return index;
    }

    public byte[] getRequestQueue() {
        return requestQueue;
    }

    public byte[] getResponseQueue() {
        return responseQueue;
    }
}
