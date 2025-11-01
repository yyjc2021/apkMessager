package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.9w0 */
/* loaded from: classes5.dex */
public final class C208779w0 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(C9ZZ c9zz) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1866));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c9zz, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(C9ZQ.MSGR_FACE_REC_APPEAL_DIALOG, "current_module");
            c62112rgA0A.A5q(EnumC52250Piv.IN_THREAD_CALL, "entry_point");
            c62112rgA0A.Beo();
        }
    }
}
