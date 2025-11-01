package p000X;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* renamed from: X.OKo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50293OKo extends URLConnection {
    public byte[] A00;

    public C50293OKo(URL url, byte[] bArr) {
        super(url);
        this.A00 = bArr;
    }

    @Override // java.net.URLConnection
    public void connect() {
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.A00);
    }
}
