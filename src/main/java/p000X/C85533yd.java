package p000X;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.net.URI;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.client.methods.AbortableHttpRequest;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ConnectionReleaseTrigger;
import org.apache.http.impl.client.EntityEnclosingRequestWrapper;

/* renamed from: X.3yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85533yd extends EntityEnclosingRequestWrapper implements AbortableHttpRequest {
    public RequestLine A00;
    public final AbortableHttpRequest A01;

    public C85533yd(HttpEntityEnclosingRequest httpEntityEnclosingRequest, AbortableHttpRequest abortableHttpRequest) {
        super(httpEntityEnclosingRequest);
        if (abortableHttpRequest != null) {
            this.A01 = abortableHttpRequest;
        } else {
            Preconditions.checkNotNull(abortableHttpRequest);
            throw C0RU.createAndThrow();
        }
    }

    @Override // org.apache.http.impl.client.RequestWrapper, org.apache.http.HttpRequest
    public RequestLine getRequestLine() {
        RequestLine requestLine = this.A00;
        if (requestLine != null) {
            return requestLine;
        }
        RequestLine requestLine2 = super.getRequestLine();
        this.A00 = requestLine2;
        return requestLine2;
    }

    @Override // org.apache.http.client.methods.AbortableHttpRequest
    public void setConnectionRequest(ClientConnectionRequest clientConnectionRequest) throws IOException {
        this.A01.setConnectionRequest(clientConnectionRequest);
    }

    @Override // org.apache.http.impl.client.RequestWrapper
    public void setMethod(String str) {
        this.A00 = null;
        super.setMethod(str);
    }

    @Override // org.apache.http.impl.client.RequestWrapper
    public void setProtocolVersion(ProtocolVersion protocolVersion) {
        this.A00 = null;
        super.setProtocolVersion(protocolVersion);
    }

    @Override // org.apache.http.client.methods.AbortableHttpRequest
    public void setReleaseTrigger(ConnectionReleaseTrigger connectionReleaseTrigger) throws IOException {
        this.A01.setReleaseTrigger(connectionReleaseTrigger);
    }

    @Override // org.apache.http.impl.client.RequestWrapper
    public void setURI(URI uri) {
        this.A00 = null;
        super.setURI(uri);
    }
}
