package p000X;

/* renamed from: X.15W, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C15W {
    public static final void A00(AutoCloseable autoCloseable, Throwable th) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                AbstractC22810u3.A01(th, th2);
            }
        }
    }
}
