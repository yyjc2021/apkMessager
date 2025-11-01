package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bja, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24673Bja extends C1H4 {
    public FbUserSession A00;
    public BR7 A01;
    public MigColorScheme A02;
    public Integer A03;
    public Function1 A04;
    public Function1 A05;
    public boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:17:0x019d  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1)), num, true, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        CallerContext callerContextA0B = CallerContext.A0B("UserInputComponent");
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C53E c53eA06 = C53C.A06(c41681s64);
        AbstractC22358AkJ.A19(c53eA06, AbstractC165607oQ.A0E(), C53U.A00(C0CS.A00(C41681s6.A00(c41681s64), 4.0f)));
        c53eA06.A1K(C01882._name_removed__res_0x7f19000e);
        c53eA06.A1A(C01882._name_removed__res_0x7f19000e);
        c53eA06.A0G();
        c53eA06.A2T(callerContextA0B);
        BR7 br7 = this.A01;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(br7.A01);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1I(c53eA06, enumC45451zD);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        AbstractC165617oR.A1J(c53eA06, enumC45451zD2, anonymousClass277);
        c53eA06.A2H(true);
        c53eA06.A2L(br7.A02);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V3);
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s64);
        c24072BZtA05.A2S(this.A02);
        C24072BZt.A07(c24072BZtA05, c2h4A0V3, 2132029063);
        c24072BZtA05.A0Y(1.0f);
        CJ7 cj7 = CJ7.A03;
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0G = cj7;
        c25503Bxf.A02 = 2;
        int iA00 = AbstractC22353AkE.A00();
        C25503Bxf c25503Bxf2 = c24072BZtA05.A01;
        c25503Bxf2.A01 = iA00;
        C29T c29t = C29T.A04;
        c25503Bxf2.A0F = c29t;
        c24072BZtA05.A01.A08 = AbstractC165607oQ.A0b(C29963E3e.A00(this, 36));
        C24072BZt.A08(c24072BZtA05, C29963E3e.A00(this, 37));
        c24072BZtA05.A01.A0J = new BRX("", this.A03 != C0RG.A00);
        AbstractC22359AkK.A1H(C24072BZt.A06(c24072BZtA05), c41681s63, c2h4A0V3, c2h4A0V2);
        boolean zA00 = AbstractC33231bW.A00(AbstractC22358AkJ.A0E(c41681s63));
        int i2 = C01872._name_removed__res_0x7f18010b;
        if (zA00) {
            i2 = C01872._name_removed__res_0x7f18010c;
        }
        int iA03 = c2h4A0V2.BAl().A03(i2);
        BWX bwxA05 = C25396Bvw.A05(c41681s63);
        C25396Bvw c25396Bvw = bwxA05.A01;
        c25396Bvw.A06 = iA03;
        C41731sB c41731sB = bwxA05.A02;
        c25396Bvw.A00 = c41731sB.A01(4.0f);
        bwxA05.A01.A02 = c41731sB.A01(2.0f);
        bwxA05.A0R();
        bwxA05.A22(AnonymousClass277.HORIZONTAL, zA1b ? 1 : 0);
        bwxA05.A22(AnonymousClass277.TOP, 5);
        bwxA05.A22(anonymousClass277, 5);
        bwxA05.A0D();
        C25396Bvw c25396Bvw2 = bwxA05.A01;
        C24750yX.A0C(c25396Bvw2);
        AbstractC165627oS.A1G(c25396Bvw2, c41681s62, c2h4A0V2, c2h4A0V);
        int iIntValue = this.A03.intValue();
        C1GB c2h1 = null;
        if (iIntValue != 1) {
            i = iIntValue == 2 ? 2132023414 : 2132034132;
            c2h4A0V.A00(c2h1);
            return AbstractC165607oQ.A0Y(this.A06 ? new C24936Bnp(AbstractC22363AkO.A0K(null, EnumC45451zD.A04, zA1b ? 1 : 0), EnumC45781zm.A02, this.A02, null) : null, c41681s6, c2h4A0V, c29xA01);
        }
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0r(zA1b ? 1 : 0, C18O.A05(enumC45451zD)), zA1b ? 1 : 0, C18O.A05(enumC45451zD2)), null, EnumC49722Gy.A04, C29V.A06, null, c29t, this.A02, null, strA08, null, strA08, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b);
        c2h4A0V.A00(c2h1);
        return AbstractC165607oQ.A0Y(this.A06 ? new C24936Bnp(AbstractC22363AkO.A0K(null, EnumC45451zD.A04, zA1b ? 1 : 0), EnumC45781zm.A02, this.A02, null) : null, c41681s6, c2h4A0V, c29xA01);
    }
}
