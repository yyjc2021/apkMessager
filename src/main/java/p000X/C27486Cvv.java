package p000X;

/* renamed from: X.Cvv */
/* loaded from: classes6.dex */
public final class C27486Cvv {
    public C273418w A00;
    public String A01;

    public static final void A00(C2w4 c2w4, C27486Cvv c27486Cvv, String str, String str2, String str3, String str4, int i) {
        String strA0e = c27486Cvv.A01;
        if (strA0e == null) {
            strA0e = C18O.A0e();
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27486Cvv.A00), C18M.A00(1867));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("msgr_hiding_privacy_control_event_session_id", strA0e);
            c62112rgA0A.A6X("target_id", C18O.A0c(str));
            AbstractC93734aB.A1M(c62112rgA0A, str2);
            c62112rgA0A.A7f("action", str3);
            c62112rgA0A.A7f(AbstractC44809L6o.A00(378), str4);
            c62112rgA0A.A6X("position", C18N.A0l(i));
            c62112rgA0A.A5q(c2w4, ECE.A00(652));
            c62112rgA0A.Beo();
        }
    }

    public final void A01(C2w4 c2w4, String str, String str2, String str3, int i) {
        A00(c2w4, this, str, str2, "hide", str3, i);
    }
}
