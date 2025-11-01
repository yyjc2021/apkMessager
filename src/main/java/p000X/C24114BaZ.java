package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BaZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24114BaZ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A01.BHB()), 2));
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A01;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132019165);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C29T c29t2 = C29T.A0C;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22363AkO.A0K(null, EnumC45451zD.A04, zA1b ? 1 : 0), null, enumC49722Gy, C29V.A0B, null, c29t2, this.A01, null, AbstractC480029j.A08(c2h4A0V, 2132019164), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4A0V2.A00);
        c24067BZoA05.A2P(2132019163);
        c24067BZoA05.A2R(this.A01);
        c24067BZoA05.A0Z(1.0f);
        AbstractC93744aC.A1E(c24067BZoA05, EnumC45451zD.A06);
        C22667ApT c22667ApT = new C22667ApT(zA1b ? 1 : 0, c2h4A0V2, this, fbUserSession);
        Integer num = C0RG.A1G;
        AbstractC22361AkM.A1D(c24067BZoA05, null, num, c22667ApT, 2);
        C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
        C24750yX.A0C(c25457BwvA2N);
        c2h4A0V2.A00(c25457BwvA2N);
        c2h4A0V.A00(C2H5.A0g(c41681s62, c2h4A0V2, null, null, null, null, null, enumC25949CKv, zA1b));
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s62);
        c22934Au6A05.A2P(2132019166);
        c22934Au6A05.A2R(this.A01);
        c22934Au6A05.A1o(c28u);
        AbstractC93744aC.A1E(c22934Au6A05, EnumC45451zD.A05);
        AbstractC22361AkM.A1D(c22934Au6A05, null, num, C29974E3p.A00(this, c2h4A0V, 12), 2);
        return AbstractC165607oQ.A0Z(c22934Au6A05.A2N(), c41681s6, c2h4A0V, c29xA0d);
    }
}
