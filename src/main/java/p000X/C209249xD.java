package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.9xD */
/* loaded from: classes5.dex */
public final class C209249xD {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(EnumC52250Piv enumC52250Piv, C9ZZ c9zz) {
        C24750yX.A0G(enumC52250Piv, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "msgr_messaging_restrictions_face_recognition_client_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c9zz, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(C9ZQ.MESSAGING_RESTRICTION_FACE_REC_APPEAL_DIALOG, "current_module");
            c62112rgA0A.A5q(enumC52250Piv, "trigger");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(C9ZZ c9zz) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "msgr_messaging_restrictions_face_recognition_client_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c9zz, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(C9ZQ.MSGR_FACE_REC_COMPOSER_BLOCK, "current_module");
            c62112rgA0A.A5q(EnumC52250Piv.MESSAGE_THREAD, "trigger");
            c62112rgA0A.Beo();
        }
    }
}
