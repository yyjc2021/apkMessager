package p000X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9LK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LK extends C1H4 {
    public FbUserSession A00;
    public C57162hE A01;
    public MigColorScheme A02;
    public Function1 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        c6g4A05.A2X(migColorScheme.AlR());
        c6g4A05.A2W(this.A04 ? migColorScheme.B7V() : migColorScheme.AeB());
        c6g4A05.A2U(AbstractC165607oQ.A02(EnumC45451zD.A05));
        c6g4A05.A2S(24.0f);
        C29Y c29y = C29X.A02;
        long jA05 = C18O.A05(EnumC45451zD.A04);
        long jA052 = C18O.A05(EnumC45451zD.A03);
        Integer num = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        Integer num2 = C0RG.A07;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA052);
        Integer num3 = C0RG.A00;
        C29X c29xA003 = C61672qw.A00(C61672qw.A00(c29xA002, num3, 100.0f, 0), C0RG.A01, 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
        MigColorScheme migColorScheme2 = this.A02;
        c62o.setColor(migColorScheme2.Ak7());
        C41681s6 c41681s62 = c2h4A0V.A00;
        c62o.setCornerRadius(c41681s62.A0E.A01(24.0f));
        C29X c29xA004 = C61672qw.A00(C61682qx.A00(AbstractC165637oT.A0O(AbstractC165637oT.A0T(null, num3, c62o), num, r15.A00(), 0), num2, 0, C18O.A05(EnumC45451zD.A07)), C0RG.A0C, 0.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s63, false);
        c2heA0o.A2q(C18N.A0t(C41681s6.A00(c41681s63), 2132031109));
        c2heA0o.A2p(migColorScheme2);
        c2heA0o.A2o(C29T.A0B);
        c2heA0o.A2T();
        c2heA0o.A2S();
        AbstractC165627oS.A1H(c2heA0o.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA004);
        C169057vI c169057vIA05 = C169037vG.A05(c41681s62, 0);
        c169057vIA05.A15(0);
        c169057vIA05.A2X(AbstractC480029j.A08(c2h4A0V, 2132031142));
        MigColorScheme migColorScheme3 = this.A02;
        c169057vIA05.A2S(ColorStateList.valueOf(migColorScheme3.B5o()));
        c169057vIA05.A2T(ColorStateList.valueOf(migColorScheme3.B7S()));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A0C = typeface;
        c169057vIA05.A0q(100.0f);
        c169037vG.A0i = true;
        c169057vIA05.A1m(this.A01);
        c169057vIA05.A2R(6);
        c169037vG.A01 = 8388611;
        c169057vIA05.A2U(new InputFilter.LengthFilter(75));
        c169057vIA05.A01.A09 = AbstractC165617oR.A02(c2h4A0V, AbstractC165637oT.A0A(15.0f));
        c169057vIA05.A2W(AbstractC165607oQ.A0b(new C22404Al4(this, 33)));
        c6g4A05.A2d(AbstractC165607oQ.A0Z(c169057vIA05.A2O(), c41681s6, c2h4A0V, c29xA003));
        c6g4A05.A0p(160.0f);
        c6g4A05.A0a(180.0f);
        return c6g4A05.A2N();
    }
}
