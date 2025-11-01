package p000X;

/* renamed from: X.Jk4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41588Jk4 {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A00 = C18N.A0L();

    public static final void A00(C41588Jk4 c41588Jk4, String str, String str2, String str3, String str4, String str5) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41588Jk4.A01), C18M.A00(1062));
        if (c62112rgA0A.isSampled()) {
            C37702HvF c37702HvF = new C37702HvF();
            c37702HvF.A07("event", str);
            c37702HvF.A07("event_flow", "ntf");
            c37702HvF.A07("event_step", str2);
            c37702HvF.A07("event_category", str3);
            c37702HvF.A06(AbstractC44809L6o.A00(7), null);
            c37702HvF.A07("exception_message", str5);
            c37702HvF.A07("logged_in_identifier", null);
            c37702HvF.A07("logged_out_identifier", null);
            c37702HvF.A09("extra_client_data", null);
            c37702HvF.A07("waterfall_id", C273418w.A0B(c41588Jk4.A00).BGH(L87.A00));
            c37702HvF.A07(AbstractC44809L6o.A00(52), null);
            c62112rgA0A.A7h(c37702HvF, "core");
            C37701HvE c37701HvE = new C37701HvE();
            c37701HvE.A07(AbstractC50862Ofx.A00(115), "");
            c37701HvE.A07("state", str4);
            c62112rgA0A.A7h(c37701HvE, "acquisition_client_params");
            c62112rgA0A.Beo();
        }
    }
}
