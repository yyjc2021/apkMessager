package p000X;

/* renamed from: X.5wg */
/* loaded from: classes4.dex */
public final class C126165wg {
    public final C273418w A01 = C273518x.A00(16661);
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A02 = C273518x.A00(65663);

    public final void A00(String str, String str2, String str3, String str4) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "push_notif_decrypted");
        ((C35261ff) this.A01.A00.get()).A00(AbstractC10760Rg.A0Z("push_notification_decrypted_", str3));
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("error", str);
            c62112rgA00.A7f("pnid", str2);
            AbstractC93744aC.A1B(c62112rgA00, "result", str3, str4);
            c62112rgA00.Beo();
        }
    }
}
