package p000X;

import android.graphics.Color;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerViewerPopupUiState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bif, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24616Bif extends C1H4 {
    public View.OnClickListener A00;
    public MigColorScheme A01;
    public Function1 A02;
    public Function1 A03;
    public C0WF A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25096BqP c25096BqP;
        C24750yX.A0G(c479229a, 0);
        MusicStickerViewerPopupUiState musicStickerViewerPopupUiState = (MusicStickerViewerPopupUiState) AbstractC51082Nu.A00(c479229a, this.A04);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        long jA0B = AbstractC165627oS.A0B();
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A1G;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, 0, jA06);
        Integer num3 = C0RG.A1O;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 0, jA0B);
        Integer num4 = C0RG.A02;
        C29X c29xA003 = C61682qx.A00(c29xA002, num4, 0, jA06);
        Integer num5 = C0RG.A03;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(c29xA003, num5, 0, jA0B), C0RG.A0Y, this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132028806);
        C29T c29t = C29T.A0C;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A01;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        C28u c28u = C28u.FLEX_START;
        C29X c29xA004 = C61682qx.A00(C61672qw.A00(null, num, 90.0f, 0), num3, 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA0A = AbstractC22357AkI.A0A();
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA0V = AbstractC22362AkN.A0V(null, AbstractC165607oQ.A0s(C0RG.A15, 0, jA0A), 0, jA0A);
        int iArgb = Color.argb(25, 0, 0, 0);
        Integer numValueOf = Integer.valueOf(iArgb);
        long jA07 = AbstractC22356AkH.A07();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s63, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c2h4A0V2, anonymousClass277, numValueOf, iArgb), anonymousClass277, jA07);
        c1287564uA0K.A04(AbstractC165617oR.A02(c2h4A0V2, jA0F));
        C1287664v c1287664vA01 = c1287564uA0K.A01();
        Integer num6 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(c29xA0V, num6, c1287664vA01, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(musicStickerViewerPopupUiState.A00, null);
        C53G c53g = new C53G(C53F.A0P);
        AbstractC22352AkD.A1F(c53g);
        AbstractC165607oQ.A1J(c53g, AbstractC22358AkJ.A01(c2h4A0V3, jA0F));
        ((HTF) c53g).A07 = C8AF.A01(AbstractC165617oR.A02(c2h4A0V3, jA0A), AbstractC165617oR.A02(c2h4A0V3, jA0A));
        C53F c53fA0G = AbstractC22352AkD.A0G(c53g);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C53E c53eA06 = C53C.A06(c41681s64);
        c53eA06.A2S(interfaceC162197iLA02);
        c53eA06.A2R(c53fA0G);
        c53eA06.A2T(c41681s64);
        c53eA06.A2O(1.0f);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V3);
        AbstractC22354AkF.A1J(c41681s63, c2h4A0V3, c2h4A0V2, c29xA01);
        C29X c29xA005 = C61682qx.A00(AbstractC22362AkN.A0M(null, 56.0d, 0), C0RG.A09, 0, jA06);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String str = musicStickerViewerPopupUiState.A02;
        MigColorScheme migColorScheme2 = this.A01;
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        String str2 = musicStickerViewerPopupUiState.A01;
        C29T c29t2 = C29T.A02;
        boolean z = this.A05;
        if (z) {
            c29v = C29V.A07;
        }
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C80U.A00(AbstractC165637oT.A0R(C61692qy.A01(null, num2, this.A03, 2), num6, 2, z), num2, AbstractC165627oS.A0H()), null, enumC49722Gy, c29v, null, c29t2, migColorScheme2, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A0V2.A00(C2H5.A06(c41681s63, c2h4A0V4, c29xA005));
        c2h4A0V.A00(C2H5.A0i(c41681s62, c2h4A0V2, c29xA004, c28u));
        C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num2, 0, jA06), num3, 0, jA0B), num4, 0, jA06), AbstractC165607oQ.A0s(num5, 0, AbstractC165627oS.A0G()), num, 90.0f, 0);
        if (musicStickerViewerPopupUiState.A03) {
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132028805);
            String strA083 = AbstractC480029j.A08(c2h4A0V, 2132028805);
            c25096BqP = new C25096BqP(null, AbstractC165607oQ.A0b(E0H.A00), c29xA0M, EnumC112645Ps.A03, EnumC94054aj.A02, this.A01, strA082, strA083, true);
        } else {
            String strA084 = AbstractC480029j.A08(c2h4A0V, 2132028803);
            String strA085 = AbstractC480029j.A08(c2h4A0V, 2132028803);
            c25096BqP = new C25096BqP(null, C29959E3a.A00(this, 10), c29xA0M, EnumC112645Ps.A03, EnumC94054aj.A02, this.A01, strA084, strA085, true);
        }
        return AbstractC165607oQ.A0Z(c25096BqP, c41681s6, c2h4A0V, c29xA0Y);
    }
}
