package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.0OC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0OC {
    public static final C0OC A01;
    public Throwable A00;

    static {
        Throwable th = new Throwable() { // from class: X.0Sq
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        };
        C0OC c0oc = new C0OC();
        boolean z = C0St.A01;
        c0oc.A00 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c0oc;
    }
}
