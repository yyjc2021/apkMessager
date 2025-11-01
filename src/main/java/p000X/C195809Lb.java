package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.9Lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195809Lb extends C1H4 {
    public MigColorScheme A00;
    public String A01;
    public Function1 A02;
    public Function1 A03;
    public Function2 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C0CN c0cn = new C0CN();
        C0CN c0cn2 = new C0CN();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA04 = AbstractC165617oR.A04();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(18.0d);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61682qx.A00(null, C0RG.A0G, 0, AbstractC165617oR.A06()), C0RG.A1G, new C187458rp(this, 21), 2), C0RG.A03, new C187458rp(this, 22), 2);
        Integer num = C0RG.A01;
        C29X c29xA012 = C61692qy.A01(c29xA01, num, "android.widget.Button", 0);
        MigColorScheme migColorScheme = this.A00;
        int iB7V = migColorScheme.B7V();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        c6g4A05.A2i(true);
        c6g4A05.A2W(iB7V);
        c6g4A05.A2T(AbstractC165617oR.A02(c2h4A0V, jDoubleToRawLongBits));
        AbstractC165647oU.A15(c2h4A0V, c6g4A05, jA04, false);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A01;
        C29T c29t = C29T.A09;
        C29V c29v = C29V.A09;
        c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC165627oS.A0G()), 0, Double.doubleToRawLongBits(7.0d)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        if (this.A05) {
            C29X c29xA013 = C61692qy.A01(null, num, AbstractC36434HSp.A00(96), 0);
            c2h4A0V2.A00(new C79043ls(EnumC34141dR.A1I, C2JK.SIZE_32, AbstractC165607oQ.A0b(new C22549AnT(47, c0cn2, c0cn, this)), AbstractC165607oQ.A0b(new C29974E3p(7, c0cn, c0cn2)), c29xA013, c29v, null, EnumC45781zm.A0J, EnumC79033lr.A04, null, migColorScheme, AbstractC480029j.A08(c2h4A0V2, 2132035591), true));
        }
        c6g4A05.A2d(C2H5.A0p(c41681s62, c2h4A0V2, enumC49622Gn));
        AbstractC49322Fi.A00(c6g4A05, c29xA012);
        return AbstractC165617oR.A0H(c6g4A05.A2N(), c41681s6, c2h4A0V);
    }
}
