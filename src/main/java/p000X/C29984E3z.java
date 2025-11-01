package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.E3z, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29984E3z extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1572$t;
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29984E3z(String str, int i) {
        super(2);
        this.f1572$t = i;
        this.A00 = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (this.f1572$t == 0) {
            MWX mwx = (MWX) obj;
            C5GU c5gu = (C5GU) obj2;
            C24750yX.A0I(mwx, c5gu);
            return mwx.A00.A00(c5gu, this.A00);
        }
        C479229a c479229a = (C479229a) obj;
        long j = ((C49502Gb) obj2).A00;
        C24750yX.A0G(c479229a, 0);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A11;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        String str = this.A00;
        C29Y c29y = C29X.A02;
        long jA01 = C49502Gb.A01(j) | 9221401712017801216L;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A0u;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, num, 0, jA01), num2, 0, C49502Gb.A02(j) | 9221401712017801216L);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        AbstractC22360AkL.A1E(new IQY(null, c29xA00, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str, null, null, null, 3, 0, false), c479229a.A06, new C44301x5(), 0);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, num, 0, jA01), C0RG.A0C, 0, r2.A00 | 9221401712017801216L);
        long jA04 = AbstractC165617oR.A04();
        return new C22828AsM(new IQY(null, C61682qx.A00(AbstractC165637oT.A0P(null, num, 0), num2, 0, r2.A00 | 9221401712017801216L), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str, null, null, null, 0, 0, false), c29xA002, null, null, null, null, jA04, jA04, true, true, false, false, true, true);
    }
}
