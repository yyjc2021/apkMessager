package p000X;

import java.io.Closeable;

/* renamed from: X.0GM, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0GM {
    public static final void A00(Closeable closeable, Throwable th) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC22810u3.A01(th, th2);
            }
        }
    }
}
