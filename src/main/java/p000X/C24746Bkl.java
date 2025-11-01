package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bkl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24746Bkl extends C1H4 {
    public float A00;
    public FbUserSession A01;
    public C29W A02;
    public MigColorScheme A03;
    public C81443qI A04;
    public BSc A05;
    public EBA A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2HE c2heA05 = C2H9.A05(c41681s6A0N, 0);
        c2heA05.A0G();
        c2heA05.A2p(this.A03);
        C23943BRu c23943BRu = this.A05.A02;
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(c23943BRu.A02);
        Context context = c41681s6A0N.A0C;
        C0DK c0dk = new C0DK(C18N.A0F(context), spannableStringBuilderA0A);
        c0dk.A07("[[subject]]", SpannableString.valueOf(c23943BRu.A01));
        String strA0r = AbstractC22360AkL.A0r(context.getResources(), this.A05.A02.A00, R.plurals._name_removed__res_0x7f1200c6);
        C24750yX.A0C(strA0r);
        c0dk.A07("[[expiration]]", SpannableString.valueOf(strA0r));
        SpannableString spannableString = new SpannableString(AbstractC480029j.A08(c479229a, 2132029258));
        spannableString.setSpan(new C23028Avh(this, 6), 0, spannableString.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(this.A03.AwF()), 0, spannableString.length(), 33);
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        c0dk.A07("[[Change]]", SpannableString.valueOf(spannableString));
        AbstractC165627oS.A1O(c2heA05, new SpannableString(AbstractC18130li.A0A(c0dk.A00())));
        c2heA05.A2l(this.A02);
        c2heA05.A1L(C01882._name_removed__res_0x7f19000e);
        c2heA05.A0Z(this.A00);
        c2heA05.A2H(true);
        c2heA05.A2s(true);
        boolean z = this.A07;
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        if (z) {
            c2heA05.A1t(anonymousClass277, 10.0f);
        } else {
            c2heA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f19001b);
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
