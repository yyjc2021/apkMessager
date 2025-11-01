package p000X;

import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.AbstractHttpEntity;

/* renamed from: X.42Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42Q extends AbstractHttpEntity {
    public final long A00;
    public final C47763Mnn A01;

    public C42Q(C47763Mnn c47763Mnn, long j) {
        this.A01 = c47763Mnn;
        this.A00 = j;
    }

    public C47763Mnn A00() {
        return this.A01;
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() {
        return null;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.A00;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) {
    }
}
