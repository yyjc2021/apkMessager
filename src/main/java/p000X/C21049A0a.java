package p000X;

/* renamed from: X.A0a */
/* loaded from: classes5.dex */
public final class C21049A0a {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(EnumC198489Zf enumC198489Zf, C21049A0a c21049A0a, Long l, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c21049A0a.A00), "mwb_actor_experience_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0H("action");
            c62112rgA0A.A5q(enumC198489Zf, "restriction_type");
            c62112rgA0A.A7f("surface", "messenger_thread_view");
            C9BT c9bt = new C9BT();
            c9bt.A06("id", Long.valueOf(AbstractC93754aD.A09(l)));
            c9bt.A03("is_fbid", true);
            c62112rgA0A.A7h(c9bt, "other_user");
            if (str == null) {
                str = "";
            }
            AbstractC165617oR.A13(c62112rgA0A, str);
        }
    }
}
