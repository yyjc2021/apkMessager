package p000X;

import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes8.dex */
public final class IOL extends C1H4 {
    public static final ClickableSpan A01 = new C37175Hjt(0);
    public C181488gO A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2IK c2ikA2N;
        C26T c26tA0Z;
        C24750yX.A0G(c479229a, 0);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C40691qE c40691qEA0o = AbstractC36438HSt.A0o();
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AbstractC480329m.A00(c2h4A0V);
        C28991He c28991He = (C28991He) AbstractC272018e.A05(69206);
        C0K4 c0k4 = c28991He.A0T;
        if (fbSharedPreferencesA0W.Ac7(C18N.A0T(c0k4), false) || !fbSharedPreferencesA0W.Ac7(c28991He.A01(C18M.A00(59)), false)) {
            c2ikA2N = null;
        } else {
            AbstractC22359AkK.A1Q(fbSharedPreferencesA0W.edit(), C18N.A0T(c0k4));
            C2IM c2imA05 = C2IK.A05(c2h4A0V.A00, 0);
            c2imA05.A36(false);
            c2imA05.A2r(2132032813);
            c2imA05.A2t(C01882._name_removed__res_0x7f190030);
            c2imA05.A2q(C01872._name_removed__res_0x7f1802dd);
            c2imA05.A1r(AnonymousClass277.HORIZONTAL);
            c2ikA2N = c2imA05.A2N();
        }
        c2h4A0V.A00(c2ikA2N);
        AbstractC480329m.A00(c2h4A0V);
        C28991He c28991He2 = (C28991He) AbstractC272018e.A05(69206);
        C0K4 c0k42 = c28991He2.A0U;
        if (fbSharedPreferencesA0W.Ac7(C18N.A0T(c0k42), false) || c40691qEA0o.A06("semi_free_messenger_received_interstitial") || fbSharedPreferencesA0W.Atr(C18N.A0T(c28991He2.A0V), 0) < 3) {
            c26tA0Z = null;
        } else {
            AbstractC22359AkK.A1Q(fbSharedPreferencesA0W.edit(), C18N.A0T(c0k42));
            C29Y c29y = C29X.A02;
            C29X c29xA0T = AbstractC22360AkL.A0T(null, 0, AbstractC480029j.A04(c2h4A0V));
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2IM c2imA052 = C2IK.A05(c41681s63, 0);
            c2imA052.A36(false);
            c2imA052.A2r(2132032808);
            c2imA052.A2t(C01882._name_removed__res_0x7f190030);
            c2imA052.A2q(C01872._name_removed__res_0x7f1802dd);
            c2h4A0V2.A00(c2imA052.A2N());
            String strA0P = c41681s63.A0P(2132032809);
            int length = strA0P.length();
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0P);
            spannableStringBuilderA0A.setSpan(A01, 0, length, 33);
            C2IM c2imA053 = C2IK.A05(c41681s63, 0);
            c2imA053.A36(false);
            c2imA053.A34(spannableStringBuilderA0A);
            c2imA053.A2t(C01882._name_removed__res_0x7f190030);
            c2imA053.A2q(C01872._name_removed__res_0x7f1802a5);
            c26tA0Z = AbstractC165607oQ.A0Z(c2imA053.A2N(), c41681s62, c2h4A0V2, c29xA0T);
        }
        c2h4A0V.A00(c26tA0Z);
        return C2H5.A01(c41681s6, c2h4A0V);
    }
}
