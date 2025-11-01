package p000X;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class BuC extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A04;

    public BuC() {
        super("MessengerBugReporterConsentFlowComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        S2B s2b = this.A02;
        View.OnClickListener onClickListener = this.A00;
        InterfaceC36401HRb interfaceC36401HRb = this.A04;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, s2b, onClickListener);
        C24750yX.A0G(interfaceC36401HRb, 5);
        Object objA05 = AbstractC272018e.A05(82090);
        String strA0P = c41681s6.A0P(2132019489);
        SpannableString spannableString = new SpannableString(c41681s6.A0P(2132019490));
        spannableString.setSpan(new C22580Anz(fbUserSession, objA05, 21), 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilderAppend = AbstractC165607oQ.A0A(strA0P).append((CharSequence) " ").append((CharSequence) spannableString);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
        c93934aXA0l.A2X(c41681s6.A0P(2132019479));
        c93934aXA0l.A2Q();
        c93934aXA0l.A2V(interfaceC36401HRb);
        c93934aXA0l.A2Z(false);
        c93934aXA0l.A2a(false);
        c93934aXA0l.A1o(C28u.STRETCH);
        c93934aXA0l.A10(8.0f);
        c93934aXA0l.A0x(24.0f);
        c26uA01.A2O(c93934aXA0l);
        c26uA01.A2O(C27752D2n.A00(c41681s6, C29V.A09, C29T.A0C, migColorScheme, c41681s6.A0P(2132019485)));
        String strA0P2 = c41681s6.A0P(2132019488);
        C29V c29v = C29V.A0B;
        C29T c29t = C29T.A02;
        c26uA01.A2O(C27752D2n.A00(c41681s6, c29v, c29t, migColorScheme, strA0P2));
        c26uA01.A2O(C27752D2n.A00(c41681s6, c29v, c29t, migColorScheme, spannableStringBuilderAppend));
        C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s6);
        c22935Au7A05.A2L("");
        c22935Au7A05.A2Q(migColorScheme);
        c22935Au7A05.A2S(c41681s6.A0P(2132019487));
        c22935Au7A05.A0G();
        c22935Au7A05.A01.A01 = s2b;
        c22935Au7A05.A0G();
        c22935Au7A05.A0y(40.0f);
        c22935Au7A05.A0x(4.0f);
        c26uA01.A2O(c22935Au7A05);
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s6);
        c22934Au6A05.A2L("");
        c22934Au6A05.A2R(migColorScheme);
        c22934Au6A05.A2T(c41681s6.A0P(2132019486));
        c22934Au6A05.A0G();
        c22934Au6A05.A2Q(onClickListener);
        c22934Au6A05.A0G();
        c22934Au6A05.A0z(4.0f);
        c26uA01.A2O(c22934Au6A05);
        C26T c26t = c26uA01.A00;
        C24750yX.A0C(c26t);
        return c26t;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A03, this.A00, this.A01, this.A02};
    }
}
