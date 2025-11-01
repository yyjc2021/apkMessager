package p000X;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

/* renamed from: X.7f9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C160237f9 extends URLStreamHandler {
    public byte[] A00;

    @Override // java.net.URLStreamHandler
    public URLConnection openConnection(URL url) {
        return new C50293OKo(url, this.A00);
    }
}
