package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.IMk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38465IMk extends C1H4 {
    public View.OnTouchListener A00;
    public FbUserSession A01;
    public C27053Co4 A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41966Jsb c41966Jsb = C41922Jrn.A05;
        C41681s6 c41681s6 = c479229a.A06;
        C41922Jrn c41922JrnA03 = c41966Jsb.A03(c41681s6);
        C62O c62oA0T = AbstractC22353AkE.A0T();
        AbstractC36436HSr.A0x(c41681s6.A0C, c62oA0T, EnumC41571rt.A15, C41601rw.A02);
        c62oA0T.setCornerRadius(AbstractC165637oT.A05(c479229a, c41922JrnA03.A05(EnumC40026Iyq.A0D)));
        C2JG c2jgA00 = C2JB.A00(c479229a, C43472Kg1.A00);
        C2JI.A00(c479229a, new C22688Apo(25, c2jgA00, this), AbstractC22352AkD.A1a());
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A04, new C187868si(this, 23), 2);
        EnumC40031Iyv enumC40031Iyv = EnumC40031Iyv.A1W;
        C29X c29xA0P = AbstractC22362AkN.A0P(c29xA01, c41922JrnA03.A02(enumC40031Iyv), 0);
        Integer num = C0RG.A00;
        C29X c29xA0P2 = AbstractC165637oT.A0P(c29xA0P, num, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0N = AbstractC22362AkN.A0N(C61692qy.A01(null, num, c62oA0T, 2), c41922JrnA03.A02(enumC40031Iyv), 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(new IP4(EnumC39938IxL.A03, new C45441zC(c2jgA00.A00()), num, "Recording"));
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, AbstractC36437HSs.A0Q(c41922JrnA03, enumC40031Iyv));
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V3.A00(new IRE(SY2.A7q, EnumC40079Izt.SIZE_24, EnumC40081Izv.FILLED, EnumC41571rt.A1W, (HTO) I1I.A08(HTO.A00, AbstractC36438HSt.A0n(c41922JrnA03.A02(enumC40031Iyv)))));
        String str = this.A03;
        EnumC39829Iva enumC39829Iva = EnumC39829Iva.A08;
        C22477AmH c22477AmH = new C22477AmH(33, this, c2h4A0V3);
        I1L i1l = (I1L) I1I.A08(I1L.A00, AbstractC36438HSt.A0n(c41922JrnA03.A02(enumC40031Iyv)));
        EnumC39762IuV enumC39762IuV = EnumC39762IuV.A03;
        c2h4A0V3.A00(new C38567IQi(null, i1l, enumC39762IuV, enumC39829Iva, num, str, c22477AmH, true));
        c2h4A0V3.A00(new C38567IQi(null, null, enumC39762IuV, EnumC39829Iva.A05, num, this.A04, new C22477AmH(34, this, c2h4A0V3), true));
        AbstractC165627oS.A1I(C2H5.A0X(c41681s63, c2h4A0V3, c29xA00), c41681s62, c2h4A0V2, c2h4A0V, c29xA0N);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0P2);
    }
}
