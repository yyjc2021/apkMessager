package p000X;

/* renamed from: X.QCl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53329QCl {
    public static final Class A00;
    public static final boolean A01;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        A00 = cls;
        boolean z = Class.forName("org.robolectric.Robolectric") != null;
        A01 = z;
    }
}
