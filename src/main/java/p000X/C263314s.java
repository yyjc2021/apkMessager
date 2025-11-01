package p000X;

/* renamed from: X.14s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C263314s {
    public static C14U A00;
    public static final C263314s A01 = new C263314s();

    public static final synchronized C14U A00() {
        C14U c14u;
        synchronized (A01) {
            try {
                if (A00 == null) {
                    A00 = new C14U();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c14u = A00;
        if (c14u == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        return c14u;
    }
}
