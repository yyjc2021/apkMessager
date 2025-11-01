package p000X;

/* renamed from: X.CWz */
/* loaded from: classes6.dex */
public final class C26187CWz {
    public C273418w A00;
    public Long A01;
    public Long A02;
    public String A03;

    public final void A00(String str, String str2, int i, int i2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "msgr_cm_nickname_update");
        if (this.A01 == null || this.A02 == null || !c62112rgA0A.isSampled()) {
            return;
        }
        String str3 = this.A03;
        if (str3 == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        AbstractC93734aB.A1L(c62112rgA0A, str3);
        c62112rgA0A.A0H("product");
        C62112rg.A07(c62112rgA0A, "step", i);
        Long l = this.A01;
        if (l != null) {
            c62112rgA0A.A6X("community_id", l);
            c62112rgA0A.A0J("group_id");
            Long l2 = this.A02;
            if (l2 != null) {
                c62112rgA0A.A6X("target_profile_id", l2);
                if (str != null) {
                    c62112rgA0A.A7f("current_value", str);
                    if (str2 != null) {
                        c62112rgA0A.A7f("update_value", str2);
                        C62112rg.A07(c62112rgA0A, "entry_point", i2);
                        c62112rgA0A.Beo();
                    }
                }
            }
        }
    }
}
