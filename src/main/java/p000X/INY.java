package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class INY extends C1H4 {
    public FbUserSession A00;
    public MediaViewerTheme A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object objA00 = C2J4.A00(c479229a, new C22443Alj(this, 43), AbstractC22352AkD.A1b(c479229a));
        Integer num = this.A01.A03;
        int iIntValue = num != null ? num.intValue() : this.A02.AXN();
        C29Y c29y = C29X.A02;
        C29X c29xA0R = AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num2, objA00, 2);
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC22362AkN.A0X(c29xA01, AbstractC165607oQ.A0s(C0RG.A09, 0, jA0B), 0, jA0B), AbstractC165607oQ.A0s(C0RG.A0B, 0, jA0B), 0, this.A07 ? jA0B : AbstractC22357AkI.A0A());
        Integer num3 = C0RG.A0N;
        C29X c29xA0R2 = AbstractC165637oT.A0R(c29xA0Y, num3, 2, true);
        String str = this.A03;
        if (str != null) {
            c29xA0R2 = C61692qy.A01(c29xA0R2, num3, str, 0);
        }
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA0G = AbstractC165627oS.A0G();
        Integer num4 = C0RG.A1G;
        C29X c29xA012 = C61692qy.A01(AbstractC165627oS.A0Y(AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(num4, 0, jA0B), 0, jA0G), num2, new ECa(this, 3)), num4, new ED7(32, c2h4A0V2, this), 2);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C24090BaB c24090BaB = new C24090BaB();
        c24090BaB.A00 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(c24090BaB);
        C29T c29t = C29T.A05;
        MigColorScheme migColorScheme = this.A02;
        C29V c29v = C29V.A0D;
        AbstractC165627oS.A1H(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0O(C61692qy.A01(null, num2, c28u, 1), num4, 2.0d, 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s63, c2h4A0V3, c2h4A0V2, c29xA012);
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA0R2);
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0R, enumC49622Gn);
    }
}
