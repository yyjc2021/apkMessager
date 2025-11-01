package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQD extends C1H4 {
    public static final long A08 = Double.doubleToRawLongBits(120.0d);
    public int A00;
    public int A01;
    public JAJ A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer num;
        int i;
        C24750yX.A0G(c479229a, 0);
        JAJ jaj = this.A02;
        int i2 = this.A01;
        int i3 = this.A00;
        float fA01 = AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A0g);
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        int i4 = jaj.A01;
        if (i4 != 0 || this.A04) {
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            c1287564uA0K.A07(anonymousClass277, fA01);
            AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass277, EnumC40033Iyx.A1c, this.A03);
        }
        int i5 = jaj.A00;
        if (i5 != 0 || this.A04) {
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.START;
            c1287564uA0K.A07(anonymousClass2772, fA01);
            AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass2772, EnumC40033Iyx.A1c, this.A03);
        }
        int i6 = i2 - 1;
        if (i4 == i6 && this.A04) {
            AnonymousClass277 anonymousClass2773 = AnonymousClass277.BOTTOM;
            c1287564uA0K.A07(anonymousClass2773, fA01);
            AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass2773, EnumC40033Iyx.A1c, this.A03);
        }
        int i7 = i3 - 1;
        if (i5 == i7 && this.A04) {
            AnonymousClass277 anonymousClass2774 = AnonymousClass277.END;
            c1287564uA0K.A07(anonymousClass2774, fA01);
            AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass2774, EnumC40033Iyx.A1c, this.A03);
        }
        if (this.A04 && this.A05) {
            if (i4 == 0 && i5 == 0) {
                AnonymousClass277 anonymousClass2775 = AnonymousClass277.END;
                c1287564uA0K.A07(anonymousClass2775, fA01);
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3f;
                String str = this.A03;
                AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass2775, enumC40033Iyx, str);
                AnonymousClass277 anonymousClass2776 = AnonymousClass277.BOTTOM;
                c1287564uA0K.A07(anonymousClass2776, fA01);
                AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass2776, enumC40033Iyx, str);
                i = 0;
            } else if (i4 == 0 && i5 == i7) {
                AnonymousClass277 anonymousClass2777 = AnonymousClass277.BOTTOM;
                c1287564uA0K.A07(anonymousClass2777, fA01);
                AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass2777, EnumC40033Iyx.A3f, this.A03);
                c1287564uA0K.A03(8.0f, 1);
            } else if (i4 == i6 && i5 == 0) {
                AnonymousClass277 anonymousClass2778 = AnonymousClass277.END;
                c1287564uA0K.A07(anonymousClass2778, fA01);
                AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass2778, EnumC40033Iyx.A3f, this.A03);
                i = 3;
            } else if (i4 == i2 - 1 && i5 == i3 - 1) {
                i = 2;
            }
            c1287564uA0K.A03(8.0f, i);
        }
        C1287664v c1287664vA01 = c1287564uA0K.A01();
        C37250Hlr c37250Hlr = null;
        if (this.A05) {
            int i8 = jaj.A01;
            if (i8 == 0 && jaj.A00 == 0) {
                num = C0RG.A01;
            } else if (i8 == 0 && jaj.A00 == i7) {
                num = C0RG.A0C;
            } else if (i8 == i6 && jaj.A00 == 0) {
                num = C0RG.A0N;
            } else if (i8 == i6 && jaj.A00 == i7) {
                num = C0RG.A0Y;
            }
            float fA05 = AbstractC165637oT.A05(c479229a, 8.0d);
            C24750yX.A0G(num, 1);
            c37250Hlr = new C37250Hlr();
            c37250Hlr.A00 = fA05;
            c37250Hlr.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        boolean z = jaj.A03;
        int iA03 = AbstractC42038JuL.A03(c479229a, z ? EnumC40033Iyx.A3S : this.A06 ? EnumC40033Iyx.A3P : EnumC40033Iyx.A3O, this.A03);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(AbstractC22362AkN.A0P(C61682qx.A00(null, C0RG.A0u, 0, Double.doubleToRawLongBits(26.0d)), 8.0d, 0), C0RG.A00, new C480229l(iA03), 2), C0RG.A01, c1287664vA01, 1);
        if (c37250Hlr != null) {
            c29xA01 = C61692qy.A01(AbstractC165637oT.A0R(c29xA01, C0RG.A0N, 2, true), C0RG.A05, c37250Hlr, 2);
        }
        if (this.A07) {
            c29xA01 = C61682qx.A00(c29xA01, C0RG.A0j, 0, A08);
        }
        return AbstractC165607oQ.A0Y(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, z ? EnumC40028Iys.A10 : EnumC40028Iys.A0z, C39687ItF.A00, jaj.A02, null, null, null, 0, 0, false), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA01);
    }
}
