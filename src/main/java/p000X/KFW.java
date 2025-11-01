package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestasyoutype.disclosure.SAYTDisclosureBanner;
import com.facebook.messaging.business.plugins.suggestedreply.disclosure.SuggestedReplyDisclosureBanner;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes8.dex */
public final class KFW implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f2410$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public KFW(int i, Object obj, Object obj2, Object obj3) {
        this.f2410$t = i;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
    }

    @Override // p000X.C4GU
    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        if (this.f2410$t == 0) {
            boolean zA0Q = C24750yX.A0Q(0, fbSharedPreferences, c28051Cd);
            if (fbSharedPreferences.Ac7(c28051Cd, false)) {
                Context context = (Context) this.A00;
                String strA0u = ECH.A0u(context, 2132033641);
                String string = context.getString(2132033640);
                String strA0t = C18N.A0t(context, 2132033642);
                LC1 lc1 = (LC1) this.A01;
                SAYTDisclosureBanner sAYTDisclosureBanner = (SAYTDisclosureBanner) this.A02;
                lc1.A01(new C6YA(null, null, null, null, AbstractC47232Mef.A00(new K08(6, lc1, sAYTDisclosureBanner, context), strA0t), AbstractC47232Mef.A00(new K0A(sAYTDisclosureBanner, lc1, 23), C18N.A0t(context, 2132033643)), null, "ls://circleicon?icon=message-dots&iconColor=staticwhite&circleColor=blue", string, strA0u, null, null, 0, false));
                C28051Cd c28051Cd2 = SAYTDisclosureBanner.A06;
                C18N.A1I(C273418w.A0A(((C41664JlN) C273418w.A0D(sAYTDisclosureBanner.A03)).A00).putBoolean(C41664JlN.A01, zA0Q), C41664JlN.A02, false);
                JXV jxv = (JXV) C273418w.A0D(sAYTDisclosureBanner.A04);
                FbUserSession fbUserSession = sAYTDisclosureBanner.A01;
                C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), "biim_smart_suggestions_suggestion_disclaimer_impression");
                if (c62112rgA0A.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A);
                    AbstractC36439HSu.A1H(new C37697HvA(), c62112rgA0A, fbUserSession);
                    JXV.A00(c62112rgA0A, jxv);
                    return;
                }
                return;
            }
            return;
        }
        if (fbSharedPreferences.Ac7(c28051Cd, false)) {
            Context context2 = (Context) this.A01;
            String strA0u2 = ECH.A0u(context2, 2132033715);
            String string2 = context2.getString(2132033714);
            ((LC1) this.A02).A01(new C6YA(null, null, null, null, AbstractC47232Mef.A00(K09.A00(this, 45), context2.getString(2132033716)), AbstractC47232Mef.A00(K09.A00(this, 46), context2.getString(2132033717)), null, "ls://circleicon?icon=message-dots&iconColor=staticwhite&circleColor=blue", string2, strA0u2, null, null, 0, false));
            SuggestedReplyDisclosureBanner suggestedReplyDisclosureBanner = (SuggestedReplyDisclosureBanner) this.A00;
            C41586Jk2 c41586Jk2 = (C41586Jk2) suggestedReplyDisclosureBanner.A03.get();
            FbUserSession fbUserSession2 = suggestedReplyDisclosureBanner.A01;
            C0M4 c0m4 = c41586Jk2.A00;
            AbstractC22359AkK.A1Q(C18P.A0V(c0m4), C41586Jk2.A02);
            C18N.A1I(C18P.A0V(c0m4), C41586Jk2.A01, false);
            JXV jxv2 = (JXV) suggestedReplyDisclosureBanner.A04.get();
            C62112rg c62112rgA0A2 = C18O.A0A(jxv2.A01(), "biim_smart_suggestions_suggestion_disclaimer_impression");
            if (c62112rgA0A2.isSampled()) {
                AbstractC36436HSr.A1I(c62112rgA0A2);
                AbstractC36439HSu.A1H(new C37697HvA(), c62112rgA0A2, fbUserSession2);
                JXV.A00(c62112rgA0A2, jxv2);
            }
        }
    }
}
