package p000X;

import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* renamed from: X.42P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42P implements HttpEntity {
    public InterfaceC93314Yr A00;
    public final int A01;
    public final C38F A02;

    public C42P(C38F c38f, InterfaceC93314Yr interfaceC93314Yr, int i) {
        this.A02 = c38f;
        this.A01 = i;
        this.A00 = interfaceC93314Yr;
    }

    public int A00() {
        return this.A01;
    }

    public C38F A01() {
        return this.A02;
    }

    @Override // org.apache.http.HttpEntity
    public void consumeContent() {
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() {
        throw AnonymousClass001.A0q("Unsupported");
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentEncoding() {
        return null;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return -1L;
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return new BasicHeader("Content-Type", AbstractC93724aA.A00(493));
    }

    @Override // org.apache.http.HttpEntity
    public boolean isChunked() {
        return true;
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
        throw AnonymousClass001.A0q(C18M.A00(2122));
    }
}
