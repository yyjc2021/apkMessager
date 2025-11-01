package p000X;

/* renamed from: X.Cxo */
/* loaded from: classes6.dex */
public final class C27570Cxo {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(String str, String str2, long j) {
        C24750yX.A0G(str, 1);
        if (str2 == null) {
            str2 = "Unknown Error";
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "msgr_sinbox_item_detail_render_failed");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("item_id", str);
            c62112rgA0A.A7f("exception_message", str2);
            c62112rgA0A.A6X(AbstractC44809L6o.A00(7), Long.valueOf(j));
            c62112rgA0A.Beo();
        }
    }

    public final void A01(String str, String str2, String str3) {
        C24750yX.A0G(str2, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "msgr_sinbox_item_action_tap");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action_name_id", str);
            c62112rgA0A.A7f("item_id", str2);
            c62112rgA0A.A7f(ECE.A00(33), str3);
            c62112rgA0A.Beo();
        }
    }
}
