package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BdT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24294BdT extends C1H4 {
    public C27379Ctt A00;
    public C23905BQi A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c25080Bq9;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C23905BQi c23905BQi = this.A01;
        FbUserSession fbUserSession = c23905BQi.A00;
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(c23905BQi.A01.A02);
        MigColorScheme migColorScheme = this.A02;
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        C28u c28u = C28u.CENTER;
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num2, c28u, 1);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        c2h4A0V.A00(new C33Q(fbUserSession, null, c29xA01, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListA0y, immutableListM410of, 0, false, false));
        String str = this.A01.A05;
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme2 = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        C29X c29xA0c = AbstractC22362AkN.A0c(null, enumC45451zD2, num, 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0c, null, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
        String str2 = this.A01.A03;
        C29T c29t2 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        MigColorScheme migColorScheme3 = this.A02;
        long jA052 = C18O.A05(enumC45451zD2);
        long jA053 = C18O.A05(enumC45451zD);
        Integer num3 = C0RG.A0G;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(null, num3, 0, jA053), num, 0, jA052), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme3, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        EFW efwA0p = AbstractC165627oS.A0p();
        C41681s6 c41681s6 = c2h4A0V.A00;
        Context contextA00 = C41681s6.A00(c41681s6);
        AbstractC30254EFd abstractC30254EFdA01 = efwA0p.A01(contextA00, DFH.A01(this, 156), this.A02, num2);
        C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
        c0dkA0H.A03("[[learn_more]]");
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(AbstractC22362AkN.A0c(null, enumC45451zD, num3, 0), C0RG.A0D, 0, C18O.A05(enumC45451zD2)), null, enumC49722Gy, c29v2, null, C29T.A0E, this.A02, null, AbstractC22359AkK.A0D(c0dkA0H, abstractC30254EFdA01, "[[learn_more]]", this.A01.A06), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC22359AkK.A08(enumC45451zD)), 0, AbstractC22359AkK.A08(EnumC45451zD.A05)), num2, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C23905BQi c23905BQi2 = this.A01;
        int iIntValue = c23905BQi2.A02.intValue();
        if (iIntValue == 0) {
            MigColorScheme migColorScheme4 = this.A02;
            String str3 = c23905BQi2.A04;
            C49332Fj c49332FjA0L = AbstractC22359AkK.A0L(this, 25);
            boolean z = !c23905BQi2.A07;
            EnumC112645Ps enumC112645Ps = EnumC112645Ps.A02;
            EnumC94054aj enumC94054aj = EnumC94054aj.A02;
            C18O.A1L(str3, 1, migColorScheme4);
            C24661BjO c24661BjO = new C24661BjO();
            c24661BjO.A05 = str3;
            c24661BjO.A04 = migColorScheme4;
            c24661BjO.A00 = 28;
            c24661BjO.A02 = enumC112645Ps;
            c24661BjO.A03 = enumC94054aj;
            c24661BjO.A06 = z;
            c24661BjO.A01 = c49332FjA0L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25080Bq9 = c24661BjO;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            c25080Bq9 = new C25080Bq9(AbstractC22359AkK.A0L(this, 26), null, EnumC112645Ps.A03, EnumC94054aj.A02, this.A02, c23905BQi2.A04, null, !c23905BQi2.A07);
        }
        c2h4A0V2.A00(c25080Bq9);
        return AbstractC165617oR.A0H(C2H5.A0D(c41681s6, c2h4A0V2, c29xA0P), c41681s6A0N, c2h4A0V);
    }
}
