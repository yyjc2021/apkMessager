package p000X;

/* renamed from: X.G8x */
/* loaded from: classes7.dex */
public final class C34145G8x {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(String str, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "navbar_api_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(AbstractC36434HSp.A00(412), str);
            c62112rgA0A.A7f("event_type", "click");
            c62112rgA0A.A7f(C18M.A00(2147), z ? "standard_nav_bar" : "tab_nav_bar");
            c62112rgA0A.A7f("button_event_type", AbstractC93724aA.A00(990));
            c62112rgA0A.A7f("action_button_identifier", "backButton");
            c62112rgA0A.Beo();
        }
    }
}
