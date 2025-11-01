package p000X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.BlP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24786BlP extends C1H4 {
    public int A00;
    public long A01;
    public View.OnClickListener A02;
    public FbUserSession A03;
    public C273418w A04;
    public Cw5 A05;
    public MigColorScheme A06;
    public CharSequence A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A06)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        DBA dbaA00 = DBA.A00();
        DBA.A06(dbaA00, c2h4A0V, 2132023626);
        MigColorScheme migColorScheme = this.A06;
        dbaA00.A0B(migColorScheme);
        DBA.A07(dbaA00, this, 62);
        dbaA00.A09();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2a(zA1b);
        C28261DSh.A03(c93934aXA0X, this, 135);
        c93934aXA0X.A2U(this.A08 ? EnumC34121dP.A02 : EnumC34121dP.A06);
        AbstractC22361AkM.A1G(c2h4A0V, migColorScheme, c93934aXA0X);
        MigColorScheme migColorScheme2 = this.A06;
        String strA09 = AbstractC480029j.A09(c2h4A0V, AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(this.A04), C0RG.A0V, this.A01), 2132023631);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) AbstractC22360AkL.A0r(resourcesA09, this.A00, R.plurals._name_removed__res_0x7f12004c)).append((CharSequence) "\n\n").append(this.A09 ? D0T.A01(resourcesA09, new C23030Avj(C22452Als.A00(this, 49), this.A06.AwF(), zA1b ? 1 : 0), AbstractC480029j.A08(c2h4A0V, 2132023628), AbstractC480029j.A08(c2h4A0V, 2132023629), "[[learn-more]]") : AbstractC480029j.A08(c2h4A0V, 2132023630));
        C24750yX.A0C(spannableStringBuilderAppend);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(this.A02, null, this.A07, null), CAZ.A00(COA.A0F, null), spannableStringBuilderAppend, null, strA09, null, true, true), null, migColorScheme2, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
