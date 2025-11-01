package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IKw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38425IKw extends C1H4 {
    public C29X A00;
    public boolean A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C38527IOu c38527IOu;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A01;
        String strA08 = AbstractC480029j.A08(c479229a, z ? 2132026507 : 2132026506);
        String strA082 = AbstractC480029j.A08(c479229a, 2132026505);
        C29X c29x = this.A00;
        Integer num = C0RG.A00;
        C61672qw c61672qwA0f = AbstractC22355AkG.A0f(num, 0);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0f);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0P = AbstractC165647oU.A0P(null, num, 0, Double.doubleToRawLongBits(88.0d));
        if (z) {
            long jA08 = AbstractC22358AkJ.A08();
            C38427IKy c38427IKy = new C38427IKy();
            c38427IKy.A00 = jA08;
            c38427IKy.A01 = c29xA0P;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38527IOu = c38427IKy;
        } else {
            c38527IOu = new C38527IOu(c29xA0P, KP9.A00, false);
        }
        c2h4A0V.A00(c38527IOu);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0R;
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        long jA0F = AbstractC165627oS.A0F();
        Integer num2 = C0RG.A0D;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jA0F);
        long jA05 = AbstractC22357AkI.A05();
        Integer num3 = C0RG.A08;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 0, jA05);
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V.A00(new IQY(null, c29xA002, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA08, null, null, null, 0, 0, false));
        return AbstractC165607oQ.A0a(new IQY(null, C61682qx.A00(AbstractC165637oT.A0O(AbstractC165637oT.A0O(null, num, 262.0d, 0), num2, 16.0d, 0), num3, 0, jA05), enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A02, c39687ItF, strA082, null, null, null, 0, 0, false), c41681s6, c2h4A0V, c29xA0d);
    }
}
