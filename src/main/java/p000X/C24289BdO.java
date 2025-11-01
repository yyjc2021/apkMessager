package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BdO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24289BdO extends C1H4 {
    public FbUserSession A00;
    public C27015CnR A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.FLEX_START;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        C9YR c9yr = C9YR.A03;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29975E3q.A01(this, 42));
        C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, null, 2));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(enumC45451zD);
        C29X c29xA00 = C61682qx.A00(c29xA0d2, C0RG.A09, 0, jA05);
        Integer num2 = C0RG.A0D;
        AbstractC165627oS.A1H(new C9NO(c49332FjA0b, C61682qx.A00(c29xA00, num2, 0, jA052), c9yr, migColorScheme, "", true), c41681s6, c2h4A0V2, c2h4A0V, c29xA0d);
        FbUserSession fbUserSession = this.A00;
        CAZ cazA00 = CAZ.A00(COA.A0u, null);
        MigColorScheme migColorScheme2 = this.A02;
        C27035Cnl c27035Cnl = (C27035Cnl) AbstractC272018e.A05(82103);
        C29X c29xA002 = C61682qx.A00(null, num2, 0, AbstractC480029j.A05(c2h4A0V, 0));
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1M(migColorScheme2, 2, c27035Cnl);
        C24455Bg4 c24455Bg4 = new C24455Bg4();
        c24455Bg4.A00 = fbUserSession;
        c24455Bg4.A04 = migColorScheme2;
        c24455Bg4.A02 = cazA00;
        c24455Bg4.A03 = c27035Cnl;
        c24455Bg4.A01 = c29xA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24455Bg4);
        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6);
        c22790ArhA05.A0Y(1.0f);
        c22790ArhA05.A2P(EnumC45451zD.A04.sizeRes);
        c22790ArhA05.A21(AnonymousClass277.HORIZONTAL, enumC45451zD.sizeRes);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme3 = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132033562);
        C29X c29xA003 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC480029j.A05(c2h4A0V, 0));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c22790ArhA05.A2Q(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, null, enumC49722Gy, c29v, null, c29t, migColorScheme3, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
        C29T c29t2 = C29T.A02;
        c22790ArhA05.A2Q(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22361AkM.A0N(null, c2h4A0V, num2, EnumC45451zD.A06.sizeRes, 0), null, enumC49722Gy, C29V.A0B, null, c29t2, this.A02, null, AbstractC480029j.A08(c2h4A0V, 2132033561), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A2R(this.A02);
        c22824AsIA05.A2Q(2132033560);
        AbstractC165617oR.A1L(c22824AsIA05, C29975E3q.A01(this, 43));
        AbstractC165617oR.A1G(c22824AsIA05, enumC45451zD);
        return AbstractC165617oR.A0H(C22790Arh.A06(c22824AsIA05.A2N(), c22790ArhA05), c41681s6A0N, c2h4A0V);
    }
}
