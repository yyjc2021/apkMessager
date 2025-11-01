package p000X;

/* renamed from: X.1Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28901Gt {
    public static volatile C4FQ A00;

    public static final C4FQ A00() {
        if (A00 == null) {
            synchronized (C28901Gt.class) {
                if (A00 == null) {
                    A00 = new C3TW();
                }
            }
        }
        C4FQ c4fq = A00;
        if (c4fq != null) {
            return c4fq;
        }
        throw AnonymousClass001.A0O();
    }

    public static final void A01(C1HA c1ha, String str, String str2, Throwable th) {
        C4FQ c4fqA00;
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        if (A00 == null || (c4fqA00 = A00) == null) {
            c4fqA00 = A00();
        }
        c4fqA00.CqR(c1ha, str, str2, th, 0);
    }
}
