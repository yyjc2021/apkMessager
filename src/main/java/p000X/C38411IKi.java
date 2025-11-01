package p000X;

import java.util.List;

/* renamed from: X.IKi */
/* loaded from: classes8.dex */
public final class C38411IKi extends C1H4 {
    public Integer A00;
    public List A01;

    /* JADX WARN: Removed duplicated region for block: B:37:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        AbstractC41986JtH.A03(c479229a);
        IQG iqg = null;
        List<C40230J5t> listA0p = this.A01;
        if (listA0p.size() > 3) {
            listA0p = AbstractC12100Xa.A0p(listA0p, 3);
        }
        Integer num = this.A00;
        Integer num2 = C0RG.A00;
        boolean zA1X = AbstractC93744aC.A1X(num, num2);
        int size = listA0p.size();
        if (!zA1X) {
            i = size != 0 ? size == 1 ? 40 : size * 40 : 0;
        } else if (size > 1) {
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0O = AbstractC165637oT.A0O(null, num2, i, 0);
        EnumC40080Izu enumC40080Izu = EnumC40080Izu.FILLED;
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA00 = new C29X(null, null).A00(C61682qx.A00(null, C0RG.A09, 0, jA06));
        int iIntValue = this.A00.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                iqg = new IQG(EnumC40077Izr.A01, EnumC40077Izr.A02, EnumC40078Izs.SIZE_24, enumC40080Izu, c29xA00, num2, AbstractC480029j.A08(c479229a, 2132029010), null, true);
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                iqg = new IQG(EnumC40077Izr.A0S, null, EnumC40078Izs.SIZE_24, enumC40080Izu, c29xA00, num2, AbstractC480029j.A08(c479229a, 2132029011), null, true);
            }
        }
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass271 anonymousClass271A0Y = C2H5.A0Y(c41681s6, AbstractC22360AkL.A0O(iqg, c41681s6), c29xA0O);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (C40230J5t c40230J5t : listA0p) {
            c2h4A0V.A00(new IQG(c40230J5t.A00, null, EnumC40078Izs.SIZE_24, c40230J5t.A01, new C29X(null, null).A00(C61682qx.A00(null, C0RG.A0B, 0, jA06)), c40230J5t.A02, c40230J5t.A03, c40230J5t.A04, c40230J5t.A05));
        }
        AnonymousClass271 anonymousClass271A0Y2 = C2H5.A0Y(c41681s6, c2h4A0V, c29xA0O);
        C29X c29xA0J = AbstractC165637oT.A0J(null, 52.0d, 0);
        Integer num3 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA0J, num3, 1.0f, 1);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(anonymousClass271A0Y, c41681s6);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29X c29xA0N = AbstractC165637oT.A0N(AbstractC22362AkN.A0I(C61672qw.A00(null, num3, 1.0f, 1), 8.0d, 0), AbstractC165607oQ.A0t(C0RG.A0u, true, 2), num2, true, 0);
        C41681s6 c41681s62 = c2h4A0O.A00;
        c2h4A0O.A00(C2H5.A0l(c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA0N, c28u, enumC49622Gn));
        return AbstractC165607oQ.A0c(anonymousClass271A0Y2, c41681s6, c2h4A0O, c29xA002);
    }
}
