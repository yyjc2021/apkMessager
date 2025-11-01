package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bi0 */
/* loaded from: classes6.dex */
public final class C24575Bi0 extends C1H4 {
    public FbUserSession A00;
    public AbstractC27651CzM A01;
    public MigColorScheme A02;
    public List A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(null, num, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(enumC45451zD);
        long jA053 = C18O.A05(EnumC45451zD.A04);
        Integer num2 = C0RG.A06;
        C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(c29xA0P, num2, 0, jA05), AbstractC22353AkE.A0l(0, jA052), 0, jA053);
        Integer num3 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0K, num3, 0.0f, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132024571);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        C2HE c2heA0n = AbstractC165607oQ.A0n(AbstractC22352AkD.A0M(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c2h4A0V2), migColorScheme, 0);
        AbstractC165607oQ.A1S(c2heA0n, c2h4A0V2, 2132024574);
        c2heA0n.A2o(c29t);
        boolean z = this.A04;
        c2heA0n.A2M(z);
        c2heA0n.A2g(1);
        c2heA0n.A2O(Layout.Alignment.ALIGN_OPPOSITE);
        c2heA0n.A0H();
        c2heA0n.A2i(truncateAt);
        c2heA0n.A2n(z ? C29V.A07 : C29V.A05);
        AbstractC22361AkM.A1H(c2h4A0V2, c2heA0n, C29962E3d.A00(this, 8));
        c2h4A0V.A00(C2H5.A0b(c41681s6, c2h4A0V2, c29xA00));
        C29X c29xA002 = C61672qw.A00(AbstractC165637oT.A0L(AbstractC165637oT.A0P(null, num, 0), AbstractC165607oQ.A0s(num2, 0, C18O.A05(enumC45451zD)), 0, AbstractC22359AkK.A06()), num3, 0.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        AbstractC165627oS.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, AbstractC480029j.A08(c2h4A0V3, 2132024570), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V3, c2h4A0V, c29xA002);
        int i = 0;
        for (Object obj : this.A03) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C03R c03r = (C03R) obj;
            C35578Guf c35578Guf = new C35578Guf(i, 1, this, c03r);
            DAl dAlA01 = DAl.A01();
            dAlA01.A08((CharSequence) c03r.first);
            dAlA01.A07((CharSequence) c03r.second);
            C24750yX.A0G(migColorScheme, 0);
            dAlA01.A05 = AbstractC22601AoK.A00(AbstractC22357AkI.A1X(c41681s6) ? EnumC34131dQ.A1t : EnumC34131dQ.A1u, EnumC45771zl.SIZE_32, EnumC45781zm.A0K, migColorScheme, "Used to add new example prompt/response for AI");
            C1086658n c1086658nA02 = DAl.A02(dAlA01, migColorScheme);
            FbUserSession fbUserSession = this.A00;
            C25292Btt c25292BttA00 = C1086558m.A00(fbUserSession, c41681s6, c1086658nA02);
            C24750yX.A0C(c25292BttA00);
            c2h4A0V.A00(C5E0.A00(fbUserSession, c25292BttA00, AbstractC22364AkP.A0V(c35578Guf, migColorScheme)));
            i = i2;
        }
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
