package p000X;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Be5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24332Be5 extends C1H4 {
    public FbUserSession A00;
    public E7K A01;
    public MigColorScheme A02;
    public CharSequence A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29261Dpm.A00);
        GradientDrawable gradientDrawable = new GradientDrawable();
        C41681s6 c41681s6 = c479229a.A06;
        float dimension = AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f19000d);
        float[] fArr = {dimension, 0.0f, 0.0f, 0.0f, dimension, dimension, dimension, dimension};
        AbstractC22360AkL.A1U(fArr, dimension);
        gradientDrawable.setCornerRadii(fArr);
        MigColorScheme migColorScheme = this.A02;
        gradientDrawable.setColor(migColorScheme.AbC());
        C29Y c29y = C29X.A02;
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A0C, 0.0f, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0N = AbstractC22363AkO.A0N(c29xA0S, enumC45451zD, 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C169057vI c169057vIA05 = C169037vG.A05(c41681s62, 0);
        c169057vIA05.A01.A06 = 5;
        c169057vIA05.A2R(5);
        AbstractC93744aC.A1D(c169057vIA05, enumC45451zD);
        AbstractC165617oR.A1D(c169057vIA05, enumC45451zD);
        c169057vIA05.A2X(this.A03);
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A0i = true;
        c169037vG.A09 = AbstractC22352AkD.A01(c169057vIA05, C2IH.A07.textSizeSp);
        C1282762f c1282762f = new C1282762f();
        c1282762f.A01(migColorScheme.B7S());
        c169057vIA05.A2T(c1282762f.A00());
        C1282762f c1282762f2 = new C1282762f();
        c1282762f2.A01(migColorScheme.B5o());
        c169057vIA05.A2S(c1282762f2.A00());
        c169057vIA05.A1Q(gradientDrawable);
        c169057vIA05.A01.A01 = 8388611;
        c169057vIA05.A2W(C29971E3m.A00(c2jgA00, this, 9));
        c169057vIA05.A2U(new InputFilter.LengthFilter(400));
        c169057vIA05.A1i(AbstractC165607oQ.A0b(C22557Anc.A01(this, 47)));
        c2h4A0V.A00(c169057vIA05.A2O());
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        AbstractC165617oR.A1D(c2heA0n, EnumC45451zD.A09);
        AbstractC165617oR.A1J(c2heA0n, EnumC45451zD.A07, AnonymousClass277.RIGHT);
        c2heA0n.A0H();
        c2heA0n.A2O(Layout.Alignment.ALIGN_OPPOSITE);
        c2heA0n.A2q(AbstractC480029j.A0A(c2h4A0V, AnonymousClass001.A1a(c2jgA00.A00(), 400), 2132021263));
        c2heA0n.A2V();
        c2heA0n.A2Z();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0N);
    }
}
