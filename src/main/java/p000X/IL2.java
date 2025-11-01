package p000X;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public final class IL2 extends C1H4 {
    public C29X A00;
    public String A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0).A00(this.A00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA05 = AbstractC165617oR.A05();
        long jA08 = AbstractC22358AkJ.A08();
        Integer num3 = C0RG.A0G;
        C29X c29xA0X = AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, jA08);
        CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(AbstractC480029j.A08(c2h4A0V2, 2132025554), this.A01);
        C24750yX.A0C(charSequenceExpandTemplate);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        long jA03 = AbstractC165617oR.A03();
        c2h4A0V2.A00(new IQY(null, c29xA0X, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39688ItG.A00(jA03), charSequenceExpandTemplate, null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b));
        AbstractC22358AkJ.A1C(new IQY(null, AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, Double.doubleToRawLongBits(25.0d)), zA1b ? 1 : 0, jA05), enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0e, C39688ItG.A00(jA03), AbstractC480029j.A08(c2h4A0V2, 2132025553), null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        C29X c29xA003 = C61672qw.A00(AbstractC165637oT.A0J(AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, AbstractC36440HSv.A0C()), zA1b ? 1 : 0, jA08), 42.0d, zA1b ? 1 : 0), num, 100.0f, zA1b ? 1 : 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA004 = new C29X(null, null).A00(C61682qx.A00(null, C0RG.A0I, zA1b ? 1 : 0, jA05));
        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132025605);
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2H;
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A2K;
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0G;
        C43752Kka c43752KkaA00 = C43752Kka.A00(c2h4A0V3, this, 15);
        Integer numA0n = AbstractC36436HSr.A0n();
        AbstractC22358AkJ.A1B(new C38563IQe(c29xA004, null, enumC40033Iyx2, enumC40033Iyx3, null, null, enumC40028Iys2, strA08, num, num, num, numA0n, numA0n, c43752KkaA00, true), c41681s62, c2h4A0V3, c2h4A0V, c29xA003);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
