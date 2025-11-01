package p000X;

/* loaded from: classes7.dex */
public final class GS7 {
    public static final GS7 A00 = new GS7();

    public static final EnumC81693qi A00(EnumC680638i enumC680638i) {
        switch (enumC680638i) {
            case READ:
                return EnumC81693qi.A1B;
            case UNREAD:
                return EnumC81693qi.A1C;
            case DELETE:
                return EnumC81693qi.A0c;
            case ARCHIVE:
                return EnumC81693qi.A0E;
            case HIDE:
                return EnumC81693qi.A0z;
            case LEAVE:
                return EnumC81693qi.A16;
            default:
                throw C18N.A16();
        }
    }

    public static final void A01(B0O b0o) {
        C62112rg c62112rgA08 = ECJ.A08();
        if (c62112rgA08.isSampled()) {
            ERZ erz = new ERZ();
            ECF.A1M(C2KN.A0C, erz);
            erz.A01(C2KO.A0X, "minor_surface");
            C30521ERa c30521ERa = new C30521ERa();
            AbstractC22355AkG.A18(C2KS.A06, c30521ERa, b0o);
            AbstractC22362AkN.A1F(erz, c30521ERa, c62112rgA08);
        }
    }

    public static final void A02(B0O b0o) {
        C62112rg c62112rgA08 = ECJ.A08();
        if (c62112rgA08.isSampled()) {
            ERZ erz = new ERZ();
            ECF.A1M(C2KN.A0C, erz);
            erz.A01(C2KO.A0X, "minor_surface");
            C30521ERa c30521ERa = new C30521ERa();
            AbstractC22352AkD.A1A(C2KS.A06, c30521ERa);
            AbstractC22363AkO.A1A(c30521ERa, b0o, erz, c62112rgA08, "button");
        }
    }

    public final void A03(FNi fNi, EnumC680638i enumC680638i, Long l) {
        C62112rg c62112rgA08 = ECJ.A08();
        if (c62112rgA08.isSampled()) {
            ERZ erz = new ERZ();
            ECF.A1M(C2KN.A0C, erz);
            ECH.A1D(C2KO.A0Y, null, erz, "minor_surface");
            EnumC81693qi enumC81693qiA00 = A00(enumC680638i);
            B0O b0o = new B0O();
            b0o.A01(enumC81693qiA00, "type");
            C30521ERa c30521ERa = new C30521ERa();
            c30521ERa.A01(C2KS.A0S, "type");
            EU9 eu9A00 = EU9.A00(fNi, c30521ERa, b0o, c62112rgA08, l);
            C62112rg.A01(erz, c30521ERa, c62112rgA08);
            c62112rgA08.A7h(eu9A00, "action_context");
            c62112rgA08.Beo();
        }
    }

    public final void A04(EnumC680638i enumC680638i, int i) {
        C62112rg c62112rgA08 = ECJ.A08();
        if (c62112rgA08.isSampled()) {
            ERZ erz = new ERZ();
            ECF.A1M(C2KN.A0C, erz);
            ECH.A1D(C2KO.A0Y, null, erz, "minor_surface");
            EnumC81693qi enumC81693qiA00 = A00(enumC680638i);
            B0O b0o = new B0O();
            b0o.A01(enumC81693qiA00, "type");
            C30521ERa c30521ERa = new C30521ERa();
            AbstractC22355AkG.A18(C2KS.A06, c30521ERa, b0o);
            c62112rgA08.A0C();
            C62112rg.A01(erz, c30521ERa, c62112rgA08);
            c62112rgA08.A6X("num_threads", C18N.A0l(i));
            c62112rgA08.Beo();
        }
    }
}
