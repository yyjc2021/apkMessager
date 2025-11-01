package p000X;

import android.content.Context;
import com.facebook.fds.text.FDSText;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQ4 extends C1H4 {
    public final C40710JPd A00;
    public final EnumC39950IxX A01;
    public final AbstractC40805JTg A02;
    public final SY2 A03;
    public final I1L A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;

    public IQ4(SY2 sy2, C40710JPd c40710JPd, I1L i1l, EnumC39950IxX enumC39950IxX, AbstractC40805JTg abstractC40805JTg, String str, boolean z, boolean z2) {
        C24750yX.A0G(str, 1);
        this.A05 = str;
        this.A02 = abstractC40805JTg;
        this.A06 = z;
        this.A01 = enumC39950IxX;
        this.A03 = sy2;
        this.A07 = z2;
        this.A00 = c40710JPd;
        this.A04 = i1l;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C62O c62oA0T;
        IRE ire;
        EnumC41571rt enumC41571rt;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C29Y c29y = C29X.A02;
        FDSText fDSText = null;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 0.0f, 1)), C0RG.A0C, 0.0f, 1);
        boolean z = this.A07;
        if (z) {
            Context contextA00 = C41681s6.A00(c41681s6A0N);
            c62oA0T = AbstractC22353AkE.A0T();
            C40710JPd c40710JPd = this.A00;
            if (c40710JPd == null || (enumC41571rt = (EnumC41571rt) c40710JPd.A01) == null) {
                enumC41571rt = this.A02.A00;
            }
            AbstractC36436HSr.A0x(contextA00, c62oA0T, enumC41571rt, C41601rw.A02);
            c62oA0T.setCornerRadius(AbstractC36435HSq.A02(contextA00, this.A01.cornerRadiusDip));
        } else {
            c62oA0T = null;
        }
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, c62oA0T, 2);
        EnumC39950IxX enumC39950IxX = this.A01;
        C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0L(c29xA01, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22352AkD.A05(enumC39950IxX.horizontalPaddingDip)), 0, AbstractC22352AkD.A05(enumC39950IxX.verticalPaddingDip)), num, C28u.FLEX_START, 1);
        long jA05 = AbstractC22352AkD.A05(enumC39950IxX.heightDip);
        Integer num2 = C0RG.A0u;
        C29X c29xA0R = AbstractC165637oT.A0R(C61682qx.A00(c29xA012, num2, 0, jA05), num2, 2, AbstractC879047q.A00(c41681s6A0N.A0C));
        String str = this.A05;
        if (str != null) {
            c29xA0R = AbstractC165637oT.A0U(c29xA0R, str, 0);
        }
        I1L i1l = this.A04;
        C29X c29xA002 = c29xA0R.A00(i1l != null ? i1l.A01 : null);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        SY2 sy2 = this.A03;
        if (sy2 == null) {
            ire = null;
        } else {
            EnumC40081Izv enumC40081Izv = EnumC40081Izv.FILLED;
            EnumC40079Izt enumC40079Izt = enumC39950IxX.iconSize;
            AbstractC40805JTg abstractC40805JTg = this.A02;
            ire = new IRE(sy2, enumC40079Izt, enumC40081Izv, z ? abstractC40805JTg.A01 : abstractC40805JTg.A03, this.A06 ? null : (HTO) I1I.A0A(HTO.A00, AbstractC22352AkD.A0f(AbstractC165627oS.A0F())));
        }
        c2h4A0V.A00(ire);
        if (!this.A06) {
            AbstractC40805JTg abstractC40805JTg2 = this.A02;
            EnumC39850Ivv enumC39850Ivv = abstractC40805JTg2.A05;
            EnumC41571rt enumC41571rt2 = z ? abstractC40805JTg2.A02 : abstractC40805JTg2.A04;
            IF1 if1 = new IF1(null, null, null, null, null, 0, 1, 524223, false, false);
            Boolean boolA0q = AbstractC22353AkE.A0q(z);
            C40608JKz c40608JKz = new C40608JKz();
            c40608JKz.A00 = boolA0q;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            fDSText = new FDSText(enumC41571rt2, null, enumC39850Ivv, c40608JKz, EnumC39824IvV.A07, if1, str);
        }
        return AbstractC41013Jak.A01(AbstractC22354AkF.A0b(fDSText, c41681s6A0N, c2h4A0V, c29xA002), c41681s6A0N, "FDSInfoChip");
    }
}
