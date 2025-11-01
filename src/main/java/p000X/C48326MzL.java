package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.MzL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48326MzL {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final String A01 = AbstractC47519Mjh.A00;

    public final void A00(AnonymousClass397 anonymousClass397, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "mwa_mobile_login");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, AbstractC165597oP.A00(71));
            c62112rgA0A.A7f(TraceFieldType.RequestID, this.A01);
            c62112rgA0A.A7f("sdk_name", "NATIVE");
            c62112rgA0A.A7f("action_name", str);
            c62112rgA0A.A5q(anonymousClass397, "screen_name");
            c62112rgA0A.A7f("checkpoint_id", str2);
            c62112rgA0A.Beo();
        }
    }
}
