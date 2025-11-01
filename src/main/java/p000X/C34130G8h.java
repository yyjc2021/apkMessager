package p000X;

/* renamed from: X.G8h */
/* loaded from: classes7.dex */
public final class C34130G8h {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(String str, String str2, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "profile_engagement");
        if (c62112rgA0A.isSampled()) {
            ECI.A1I(c62112rgA0A, "click");
            c62112rgA0A.A7f("profile_id", str);
            c62112rgA0A.A7f("profile_product_bucket", "messenger_profile_account_switcher");
            c62112rgA0A.A7f("profile_subsurface", "switch_account_continue_page");
            c62112rgA0A.A7f("profile_item_type", z ? AbstractC22351AkC.A00(141) : "now_now");
            c62112rgA0A.A6Z("event_metadata", ECI.A15("profile_id", str2));
            c62112rgA0A.Beo();
        }
    }
}
