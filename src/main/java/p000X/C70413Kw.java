package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.3Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70413Kw {
    public final C273418w A01 = C273518x.A00(16518);
    public final C273418w A00 = C18N.A0L();

    public static final void A00(C70413Kw c70413Kw, C39F c39f, C39B c39b, Long l, Long l2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c70413Kw.A01), "client_session");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c39b, "flow");
            c62112rgA0A.A5q(c39f, "event");
            c62112rgA0A.A6X("user_id", l);
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, l2);
            c62112rgA0A.A6Z("extra_data", null);
            c62112rgA0A.A7f("device_id", C273418w.A0B(c70413Kw.A00).BGH(C1QN.A00));
            c62112rgA0A.Beo();
        }
    }
}
