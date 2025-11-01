package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Biy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24635Biy extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(96.0d);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132031417);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A01;
        long jA06 = AbstractC22357AkI.A06();
        long jA0G = AbstractC165627oS.A0G();
        Integer num = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA06);
        Integer num2 = C0RG.A03;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA0G);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132031418);
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, C22690Apq.A00(this, 35), C61682qx.A00(C61682qx.A00(null, num, 0, jA06), num2, 0, jA0G), null, enumC49722Gy, C29V.A07, null, c29t, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A0V.A00(C2H5.A0p(c41681s62, c2h4A0V2, enumC49622Gn));
        C29X c29xA003 = C61682qx.A00(AbstractC165637oT.A0J(null, 161.0d, 0), C0RG.A0D, 0, jA06);
        long jA0B = AbstractC165627oS.A0B();
        C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(jA0B), AbstractC22352AkD.A0f(jA06), AbstractC22352AkD.A0f(jA0B));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC16950jO.A1N(this.A02), E1D.A00, new E41(this, jDoubleToRawLongBits));
        c2h4A0V.A00(new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA003, null, AnonymousClass657.A08(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        return AbstractC165617oR.A0H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(null, num, 0, jA06), num2, 0, jA0G), null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, AbstractC480029j.A08(c2h4A0V, 2132022954), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V);
    }
}
