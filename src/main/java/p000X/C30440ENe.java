package p000X;

/* renamed from: X.ENe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30440ENe {
    public static final C30440ENe A00 = new C30440ENe();

    public static final EnumC81693qi A00(EnumC680638i enumC680638i) {
        AbstractC33391Fok abstractC33391Fok = AbstractC33391Fok.$redex_init_class;
        int iOrdinal = enumC680638i.ordinal();
        return iOrdinal != 2 ? iOrdinal != 0 ? EnumC81693qi.A1C : EnumC81693qi.A1B : EnumC81693qi.A0c;
    }

    public static final C2KN A01(EnumC28011By enumC28011By) {
        AbstractC33391Fok abstractC33391Fok = AbstractC33391Fok.$redex_init_class;
        int iOrdinal = enumC28011By.ordinal();
        if (iOrdinal == 4) {
            return C2KN.A03;
        }
        if (iOrdinal == 14) {
            return C2KN.A0H;
        }
        if (iOrdinal == 2) {
            return C2KN.A0K;
        }
        if (iOrdinal == 3) {
            return C2KN.A0J;
        }
        if (iOrdinal != 16) {
            throw AnonymousClass001.A0O();
        }
        return C2KN.A0I;
    }

    public static final void A02(B0O b0o, EnumC28011By enumC28011By) {
        C62112rg c62112rgA08 = ECJ.A08();
        if (c62112rgA08.isSampled()) {
            C2KN c2knA01 = A01(enumC28011By);
            ERZ erz = new ERZ();
            AbstractC22360AkL.A14(c2knA01, erz);
            erz.A01(EnumC131656Hr.A0F, "entry_point");
            C30521ERa c30521ERa = new C30521ERa();
            AbstractC22352AkD.A1A(C2KS.A06, c30521ERa);
            AbstractC22363AkO.A1A(c30521ERa, b0o, erz, c62112rgA08, "button");
        }
    }

    public static final void A03(EnumC680638i enumC680638i, EnumC28011By enumC28011By, int i) {
        C62112rg c62112rgA08 = ECJ.A08();
        if (c62112rgA08.isSampled()) {
            C2KN c2knA01 = A01(enumC28011By);
            ERZ erz = new ERZ();
            AbstractC22360AkL.A14(c2knA01, erz);
            erz.A01(EnumC131656Hr.A0F, "entry_point");
            B0O b0o = new B0O();
            b0o.A01(A00(enumC680638i), "type");
            C30521ERa c30521ERa = new C30521ERa();
            AbstractC22355AkG.A18(C2KS.A06, c30521ERa, b0o);
            c62112rgA08.A0C();
            C62112rg.A01(erz, c30521ERa, c62112rgA08);
            c62112rgA08.A6X("num_threads", C18N.A0l(i));
            c62112rgA08.Beo();
        }
    }

    public final void A04(EnumC28011By enumC28011By) {
        C62112rg c62112rgA08 = ECJ.A08();
        if (c62112rgA08.isSampled()) {
            C2KN c2knA01 = A01(enumC28011By);
            ERZ erz = new ERZ();
            AbstractC22360AkL.A14(c2knA01, erz);
            erz.A01(EnumC131656Hr.A0F, "entry_point");
            B0O b0o = new B0O();
            b0o.A01(EnumC81693qi.A1F, "type");
            C30521ERa c30521ERa = new C30521ERa();
            AbstractC22355AkG.A18(C2KS.A06, c30521ERa, b0o);
            AbstractC22362AkN.A1F(erz, c30521ERa, c62112rgA08);
        }
    }
}
