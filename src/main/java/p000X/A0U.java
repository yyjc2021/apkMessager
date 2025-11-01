package p000X;

/* loaded from: classes5.dex */
public final class A0U {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(EnumC198489Zf enumC198489Zf, A0U a0u, Long l, String str, String str2, int i) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(a0u.A00), "mwb_actor_experience_event");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "action", i);
            c62112rgA0A.A5q(enumC198489Zf, "restriction_type");
            c62112rgA0A.A7f("surface", str2);
            C9BT c9bt = new C9BT();
            c9bt.A06("id", Long.valueOf(AbstractC93754aD.A09(l)));
            c9bt.A03("is_fbid", AnonymousClass001.A0K());
            c62112rgA0A.A7h(c9bt, "other_user");
            if (str == null) {
                str = "";
            }
            AbstractC165617oR.A13(c62112rgA0A, str);
        }
    }
}
