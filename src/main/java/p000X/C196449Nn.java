package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Nn */
/* loaded from: classes5.dex */
public final class C196449Nn extends C1H4 {
    public static final C2JK A0A = C2JK.SIZE_36;
    public int A00;
    public int A01;
    public Uri A02;
    public View.OnClickListener A03;
    public FbUserSession A04;
    public EnumC34141dR A05;
    public MigColorScheme A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c79043ls;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0u, true, 2)), C0RG.A0Y, zA1b ? 1 : 0, Double.doubleToRawLongBits(75.0d)), C0RG.A0j, Integer.valueOf(EnumC49692Gu.A04.asInt), zA1b ? 1 : 0), C0RG.A1G, new C22439Ald(this, 9), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Uri uri = this.A02;
        if (uri != null) {
            C57392hg c57392hgA05 = C56852gf.A05(c2h4A0V.A00);
            c57392hgA05.A2R(this.A06);
            c57392hgA05.A2Q(AbstractC53282Ze.A06);
            c57392hgA05.A2P(uri);
            c2h4A0V.A00(c57392hgA05.A2N());
        } else {
            if (this.A08) {
                int iA03 = AbstractC93754aD.A0O().A03(this.A05, A0A);
                C79083lw c79083lwA05 = C79073lv.A05(c2h4A0V.A00);
                c79083lwA05.A2T(this.A06);
                AbstractC165617oR.A1O(c79083lwA05, C0RG.A0C);
                c79083lwA05.A2R(iA03);
                EnumC45781zm enumC45781zm = EnumC45781zm.A04;
                C79073lv c79073lv = c79083lwA05.A01;
                c79073lv.A04 = enumC45781zm;
                c79073lv.A05 = EnumC84673wg.A07;
                AbstractC165617oR.A1L(c79083lwA05, new C22439Ald(this, 6));
                c79083lwA05.A2Q(this.A00);
                c79043ls = c79083lwA05.A2O();
            } else if (this.A09) {
                C22736Aqj c22736AqjA06 = C22735Aqi.A06(c2h4A0V.A00);
                c22736AqjA06.A2R(this.A04);
                EnumC34141dR enumC34141dR = this.A05;
                C2JK c2jk = A0A;
                MigColorScheme migColorScheme = this.A06;
                c22736AqjA06.A2S(new C79043ls(enumC34141dR, c2jk, AbstractC165607oQ.A0b(new C22439Ald(this, 8)), null, null, null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, AbstractC480029j.A08(c2h4A0V, this.A00), true));
                c22736AqjA06.A2U(migColorScheme);
                c22736AqjA06.A2T(new C42271tO(1, "RED_DOT_SMALL"));
                c22736AqjA06.A2Q(C5CC.A00(C0RG.A0C));
                c22736AqjA06.A2P(1.0f);
                c22736AqjA06.A0w(6.0f);
                c79043ls = c22736AqjA06.A2N();
            } else {
                c79043ls = new C79043ls(this.A05, A0A, AbstractC165607oQ.A0b(new C22439Ald(this, 7)), null, null, null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, this.A06, AbstractC480029j.A08(c2h4A0V, this.A00), this.A07);
            }
            c2h4A0V.A00(c79043ls);
        }
        C29T c29t = C18N.A1X(C1CO.A08(), 36317805368456156L) ? C29T.A0A : C29T.A04;
        return AbstractC165607oQ.A0Z(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, this.A07 ? C29V.A09 : C29V.A05, null, c29t, this.A06, null, AbstractC480029j.A08(c2h4A0V, this.A01), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA01);
    }
}
