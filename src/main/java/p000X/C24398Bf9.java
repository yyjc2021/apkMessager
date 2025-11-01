package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bf9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24398Bf9 extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;

    /* JADX WARN: Removed duplicated region for block: B:36:0x01cd  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        CO9 co9;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A03.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A03;
        AbstractC272018e.A05(82108);
        BT7 bt7 = new BT7(this.A01, null, AbstractC480029j.A08(c2h4A0V, 2132025987), null);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132025986);
        C41681s6 c41681s62 = c2h4A0V.A00;
        String language = AbstractC165617oR.A0A(c41681s62.A0C).getLocales().get(zA1b ? 1 : 0).getLanguage();
        if (language == null) {
            co9 = CO9.A0B;
        } else {
            int iHashCode = language.hashCode();
            if (iHashCode != 3121) {
                if (iHashCode != 3246) {
                    if (iHashCode != 3355) {
                        if (iHashCode != 3588) {
                            if (iHashCode != 3700) {
                                if (iHashCode == 3763 && language.equals("vi")) {
                                    co9 = CO9.A0C;
                                }
                            } else if (language.equals("th")) {
                                co9 = CO9.A0A;
                            }
                        } else if (language.equals("pt")) {
                            co9 = CO9.A09;
                        }
                    } else if (language.equals("id")) {
                        co9 = CO9.A08;
                    }
                } else if (language.equals("es")) {
                    co9 = CO9.A07;
                }
            } else if (language.equals("ar")) {
                co9 = CO9.A06;
            }
        }
        CAX cax = new CAX(co9, 1.7f, zA1b);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4w;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132025983);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132025980);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A03, new BW5(bt7, cax, null, AbstractC480029j.A08(c2h4A0V, 2132025979), strA08, AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, strA082, strA083, null), new BSR(EnumC34131dQ.A51, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132025985), AbstractC480029j.A08(c2h4A0V, 2132025982), null), new BSR(EnumC34131dQ.A7o, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132025984), C27824D8e.A00(this.A02, c41681s62, this.A03, AbstractC480029j.A08(c2h4A0V, 2132025981), AbstractC480029j.A08(c2h4A0V, 2132031028)), null)), true, true), null, migColorScheme, zA1b));
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        long jA08 = AbstractC22357AkI.A08();
        Integer num2 = C0RG.A0C;
        C29X c29xA0L = AbstractC22361AkM.A0L(AbstractC22363AkO.A0J(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, jA08), num, zA1b ? 1 : 0), EnumC45451zD.A04, zA1b ? 1 : 0), 1);
        long jA04 = AbstractC165617oR.A04();
        Integer num3 = C0RG.A0N;
        C29X c29xA00 = C61682qx.A00(c29xA0L, num3, 1, jA04);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        long jA0D = AbstractC165627oS.A0D();
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(null, num, zA1b ? 1 : 0, jA0D), num2, zA1b ? 1 : 0, jA0D), num, C28u.CENTER, 1);
        MigColorScheme migColorScheme2 = this.A03;
        AbstractC22363AkO.A0w(AbstractC22356AkH.A09(EnumC34131dQ.A2J, c45761zkA0O, migColorScheme2), c2h4A0V2.A00, c2h4A0V2, C61692qy.A01(C61692qy.A01(AbstractC22360AkL.A0W(C61692qy.A01(c29xA01, num, AbstractC50172Iv.A02(migColorScheme2, AbstractC22358AkJ.A01(c2h4A0V2, jA0D) / 2.0f), 2), C22404Al4.A0B(this, 6), 2), C0RG.A01, "android.widget.ImageView", zA1b ? 1 : 0), num3, AbstractC480029j.A08(c2h4A0V2, 2132020105), zA1b ? 1 : 0), zA1b ? 1 : 0);
        return AbstractC165607oQ.A0Y(C2H5.A0Y(c41681s6, c2h4A0V2, c29xA00), c41681s6, c2h4A0V, c29xA0d);
    }
}
