package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class GPb {
    public static String A02;
    public static final C28051Cd A03 = C18N.A0S(C1DM.A2X, "e2e_pre_read_failure_serialized");
    public final ELR A00;
    public final InterfaceC90164Io A01;

    public GPb() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A01 = interfaceC90164IoA08;
        ELR elr = (ELR) AbstractC272018e.A05(100208);
        boolean zA1X = C18N.A1X(interfaceC90164IoA08, 36311470292012260L);
        int iA00 = C1Vd.A00(AbstractC104154tz.A00, interfaceC90164IoA08, 500);
        int iA002 = C1Vd.A00(AbstractC104154tz.A02, interfaceC90164IoA08, 72);
        C104164u0 c104164u0 = new C104164u0();
        c104164u0.A00 = iA00;
        c104164u0.A01 = iA002;
        c104164u0.A03 = zA1X;
        c104164u0.A02 = "e2e_pre_serialization_failed";
        this.A00 = elr;
        C28051Cd c28051Cd = A03;
        elr.A00 = c104164u0;
        elr.A01 = c28051Cd;
        elr.A02 = C34102G5i.class;
    }

    public static void A00(C34102G5i c34102G5i, GPb gPb, String str, String str2, String str3, String str4, int i, long j, boolean z) {
        C2R7 c2r7A0H = ECF.A0H("message_read_failure");
        c2r7A0H.A0E("thread_key", str);
        c2r7A0H.A0E("thread_type", str2);
        c2r7A0H.A0C("has_failed", z ? 1 : 0);
        c2r7A0H.A0E("error_msg", str3);
        c2r7A0H.A0C(TraceFieldType.ErrorCode, i);
        c2r7A0H.A0E("exception", c34102G5i.A09);
        c2r7A0H.A0D("attempt_id", j);
        c2r7A0H.A0E("mark", str4);
        gPb.A00.A04(c2r7A0H, c34102G5i);
    }
}
