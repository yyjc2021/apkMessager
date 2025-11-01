package p000X;

/* loaded from: classes9.dex */
public final class N1W {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_onboarding_event");
        LO9 lo9 = new LO9();
        lo9.A01(C2KN.A0C, "major_surface");
        lo9.A01(z ? C2KO.A07 : C2KO.A09, "minor_surface");
        lo9.A01(EnumC131656Hr.A04, "entry_point");
        LOA loa = new LOA();
        loa.A01(null, "type");
        LOB lob = new LOB();
        lob.A02(loa, "button");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0B();
            C62112rg.A01(lo9, lob, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(boolean z, boolean z2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_onboarding_event");
        LO9 lo9 = new LO9();
        lo9.A01(C2KN.A0C, "major_surface");
        lo9.A01(z ? C2KO.A07 : C2KO.A09, "minor_surface");
        lo9.A01(EnumC131656Hr.A04, "entry_point");
        LOA loa = new LOA();
        loa.A01(z2 ? EnumC81693qi.A01 : EnumC81693qi.A0g, "type");
        LOB lob = new LOB();
        lob.A02(loa, "button");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0C();
            C62112rg.A01(lo9, lob, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }
}
