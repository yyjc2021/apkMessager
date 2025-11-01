package p000X;

/* renamed from: X.8AU */
/* loaded from: classes5.dex */
public final class C8AU {
    public Long A00;
    public boolean A01;
    public final C273418w A02 = AbstractC93734aB.A0X();

    public static final void A00(C8AU c8au) {
        Long l = c8au.A00;
        if (l != null) {
            AbstractC202289ih.A00(C273418w.A03(c8au.A02), "thread_closed", "not_applicable", "not_applicable", l.longValue());
        }
        c8au.A01 = false;
        c8au.A00 = null;
    }
}
