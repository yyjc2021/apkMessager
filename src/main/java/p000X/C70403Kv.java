package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.3Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70403Kv {
    public static final C3EN A01 = new C3EN();
    public static volatile C70403Kv A02;
    public C0NX A00;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.3Kv) */
    public static final synchronized void A00(C70403Kv c70403Kv, Function0 function0) {
        synchronized (c70403Kv) {
            if (c70403Kv.A00 != null) {
                function0.invoke();
            }
        }
    }
}
