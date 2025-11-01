package p000X;

/* renamed from: X.8vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC189058vW {
    public final String A00;

    public AbstractC189058vW(String str) {
        this.A00 = str;
    }

    public final void A00(int i, int i2, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((AnonymousClass873) this).A00), "messaging_ai_agent_interactions");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "action_type", i);
            C62112rg.A07(c62112rgA0A, "view_name", i2);
            c62112rgA0A.A7f("selected_item", str);
            c62112rgA0A.A7f(C18M.A00(105), this.A00);
            AbstractC93734aB.A1K(EnumC77263iL.A01, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }
}
