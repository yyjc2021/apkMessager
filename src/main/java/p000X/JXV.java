package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public abstract class JXV {
    public static void A00(C62112rg c62112rg, JXV jxv) {
        c62112rg.A5q(jxv instanceof IYA ? EnumC56828SXq.SUGGESTED_REPLY : EnumC56828SXq.SUGGEST_AS_YOU_TYPE, "suggestion_type");
        c62112rg.Beo();
    }

    public InterfaceC12540aG A01() {
        return this instanceof IYA ? C273418w.A03(((IYA) this).A00) : AbstractC93734aB.A0J(((IYB) this).A00);
    }

    public void A02(FbUserSession fbUserSession, String str) {
        C62112rg c62112rgA0A = C18O.A0A(A01(), "biim_smart_suggestions_suggested_replies_submit_feedback");
        if (c62112rgA0A.isSampled()) {
            AbstractC36436HSr.A1I(c62112rgA0A);
            C37694Hv7 c37694Hv7 = new C37694Hv7();
            c37694Hv7.A07("genai_suggestion_feedback", str);
            AbstractC36439HSu.A1H(c37694Hv7, c62112rgA0A, fbUserSession);
            c62112rgA0A.A5q(EnumC56828SXq.BIIM_GENAI_SUGGESTED_REPLY, "suggestion_type");
            c62112rgA0A.Beo();
        }
    }
}
