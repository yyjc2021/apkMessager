package p000X;

import java.io.InputStream;

/* loaded from: classes10.dex */
public final class PdB extends InputStream {
    public final /* synthetic */ C5MX A00;

    public PdB(C5MX c5mx) {
        this.A00 = c5mx;
    }

    @Override // java.io.InputStream
    public int available() {
        return AbstractC50863Ofy.A09(this.A00.A00, 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return this.A00.A03(bArr, i, i2);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(".inputStream()", sbA0k);
    }

    @Override // java.io.InputStream
    public int read() {
        C5MX c5mx = this.A00;
        if (c5mx.A00 > 0) {
            return c5mx.readByte() & 255;
        }
        return -1;
    }
}
