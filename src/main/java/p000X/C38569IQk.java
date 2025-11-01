package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IQk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38569IQk extends C1H4 {
    public J0I A00;
    public Integer A01;

    public static final C38461IMg A05(C38569IQk c38569IQk) {
        Integer num;
        Integer num2 = c38569IQk.A01;
        int iIntValue = num2.intValue();
        if (iIntValue == 0) {
            num = C0RG.A00;
        } else if (iIntValue == 1) {
            num = C0RG.A01;
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            num = C0RG.A0C;
        }
        boolean zA1W = C18O.A1W(num2, C0RG.A01);
        Integer num3 = C0RG.A00;
        EnumC39730Itz enumC39730Itz = EnumC39730Itz.A02;
        I1L i1l = (I1L) I1I.A0D(I1I.A0D(I1L.A00.A0Q(C2GD.ABSOLUTE), AbstractC36437HSs.A0n(-4.0d), null), null, AbstractC36437HSs.A0n(-8.0d));
        AbstractC22360AkL.A1N(num3, num);
        C38461IMg c38461IMg = new C38461IMg();
        c38461IMg.A03 = num3;
        c38461IMg.A00 = enumC39730Itz;
        c38461IMg.A04 = zA1W;
        c38461IMg.A02 = num;
        c38461IMg.A01 = i1l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38461IMg;
    }

    public static final EnumC39822IvT A06(C38569IQk c38569IQk) {
        int iIntValue = c38569IQk.A01.intValue();
        if (iIntValue == 0) {
            return EnumC39822IvT.A07;
        }
        if (iIntValue == 1) {
            return EnumC39822IvT.A03;
        }
        if (iIntValue == 2) {
            return EnumC39822IvT.A02;
        }
        throw C18N.A16();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c479229a);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43083KXf(c41797JnkA0d, this, c479229a, c03gA0x), "FDSSubNavigationBarKComponent", c03gA0x);
    }
}
