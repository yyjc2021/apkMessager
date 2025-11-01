package p000X;

/* renamed from: X.Cxp */
/* loaded from: classes6.dex */
public final class C27571Cxp {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(EnumC81693qi enumC81693qi, CJZ cjz) {
        C24750yX.A0G(cjz, 2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_invite_click_event");
        if (c62112rgA0A.isSampled()) {
            int iOrdinal = cjz.ordinal();
            EnumC131656Hr enumC131656Hr = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? null : EnumC131656Hr.A0Y : EnumC131656Hr.A0f : EnumC131656Hr.A0P;
            C23288B0u c23288B0u = new C23288B0u();
            AbstractC22360AkL.A14(C2KN.A0E, c23288B0u);
            c23288B0u.A01(enumC131656Hr, "entry_point");
            C23289B0v c23289B0v = new C23289B0v();
            c23289B0v.A01(enumC81693qi, "type");
            C23290B0w c23290B0w = new C23290B0w();
            c23290B0w.A01(C2KS.A06, "type");
            AbstractC22363AkO.A1A(c23290B0w, c23289B0v, c23288B0u, c62112rgA0A, "button");
        }
    }

    public final void A01(C2KS c2ks, CJZ cjz) {
        C24750yX.A0G(cjz, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_invite_impression_event");
        if (c62112rgA0A.isSampled()) {
            int iOrdinal = cjz.ordinal();
            EnumC131656Hr enumC131656Hr = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? null : EnumC131656Hr.A0Y : EnumC131656Hr.A0f : EnumC131656Hr.A0P;
            C23291B0x c23291B0x = new C23291B0x();
            AbstractC22360AkL.A14(C2KN.A0E, c23291B0x);
            c23291B0x.A01(enumC131656Hr, "entry_point");
            C23292B0y c23292B0y = new C23292B0y();
            AbstractC22352AkD.A1A(c2ks, c23292B0y);
            AbstractC22362AkN.A1F(c23291B0x, c23292B0y, c62112rgA0A);
        }
    }
}
