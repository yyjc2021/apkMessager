package p000X;

/* renamed from: X.AsR */
/* loaded from: classes6.dex */
public final class C22833AsR {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static void A00(C62112rg c62112rg, String str, String str2, String str3, String str4) {
        c62112rg.A7f(str, str2);
        c62112rg.A7f("pymk_location", str3);
        c62112rg.A7f("pymk_signature", str4);
        c62112rg.Beo();
    }

    public final void A01(long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "friend_request_navigate_to_profile");
        if (c62112rgA0A.isSampled()) {
            AbstractC22364AkP.A0v(c62112rgA0A, j, j2);
            c62112rgA0A.A5q(Pj2.A01, "request_location");
            c62112rgA0A.A5q(Pj5.A07, "request_channel");
            c62112rgA0A.Beo();
        }
    }

    public final void A02(long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "friend_request_impression");
        if (c62112rgA0A.isSampled()) {
            AbstractC22364AkP.A0v(c62112rgA0A, j, j2);
            c62112rgA0A.A5q(Pj2.A01, "request_location");
            c62112rgA0A.A5q(Pj5.A07, "request_channel");
            c62112rgA0A.Beo();
        }
    }

    public final void A03(long j, String str, long j2, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(558));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("pymk_id", Long.valueOf(j));
            c62112rgA0A.A7f("pymk_location", str);
            c62112rgA0A.A7f("pymk_signature", str2);
            c62112rgA0A.A6X(AbstractC93724aA.A00(1515), Long.valueOf(j2 + 1));
            c62112rgA0A.Beo();
        }
    }

    public final void A04(long j, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(2061));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, "pymk_id", String.valueOf(j), str, str2);
        }
    }

    public final void A05(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, C2KN c2kn, C2KO c2ko) {
        A06(enumC81693qi, enumC131656Hr, c2kn, c2ko, C2KS.A06, C2KL.SINGLE_CLICK, null, null, null, null, null);
    }

    public final void A06(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, C2KN c2kn, C2KO c2ko, C2KS c2ks, C2KL c2kl, Long l, Long l2, String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1740));
        if (c62112rgA0A.isSampled()) {
            B18 b18 = new B18();
            AbstractC76803hP.A0R(c2kn, c2ko, enumC131656Hr, b18);
            B19 b19 = new B19();
            b19.A01(enumC81693qi, "type");
            B1A b1a = new B1A();
            AbstractC22355AkG.A18(c2ks, b1a, b19);
            if (l != null) {
                B1B b1b = new B1B();
                b1b.A06("absolute_position", l);
                b1a.A02(b1b, "ranking");
            }
            if (l2 != null) {
                b1a.A06("num_items", l2);
            }
            c62112rgA0A.A5q(c2kl, "event_type");
            C62112rg.A01(b18, b1a, c62112rgA0A);
            A00(c62112rgA0A, AbstractC44809L6o.A00(11), str, str2, str3);
        }
    }

    public final void A07(EnumC131656Hr enumC131656Hr, C2KN c2kn, C2KO c2ko, C2KS c2ks) {
        A06(null, enumC131656Hr, c2kn, c2ko, c2ks, C2KL.ONE_PX_IMPRESSION, null, null, null, null, null);
    }

    public final void A08(String str, String str2, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(2060));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, "pymk_id", String.valueOf(j), str, str2);
        }
    }

    public final void A09(String str, String str2, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(2062));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, "pymk_id", String.valueOf(j), str, str2);
        }
    }
}
