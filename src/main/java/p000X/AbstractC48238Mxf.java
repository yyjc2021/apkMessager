package p000X;

import java.io.InputStream;
import java.net.URL;

/* renamed from: X.Mxf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48238Mxf {
    public static final AbstractC48238Mxf A00;
    public static volatile AbstractC48238Mxf A01;

    static {
        LP3 lp3 = new LP3();
        A00 = lp3;
        A01 = lp3;
    }

    public InputStream A00(URL url) {
        try {
            return url.openStream();
        } catch (ArrayIndexOutOfBoundsException unused) {
            return url.openStream();
        }
    }
}
