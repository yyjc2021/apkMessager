package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GE2 {
    public FbUserSession A00;

    public static final String A00(String str) {
        if (str.equals("inbox_qp")) {
            return "inbox_qp";
        }
        if (str.equals("me_settings")) {
            return "me_settings";
        }
        if (str.equals("message_action")) {
            return "message_action";
        }
        return null;
    }

    public final void A01() {
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1649));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C62112rg.A03(new C30532ERl(), c62112rgA0A, fbUserSession);
        }
    }

    public final void A02() {
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_faq_message_action_click");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C62112rg.A03(new C30525ERe(), c62112rgA0A, fbUserSession);
        }
    }

    public final void A03(String str) {
        C24750yX.A0G(str, 0);
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1646));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C30529ERi c30529ERi = new C30529ERi();
            c30529ERi.A07(AbstractC76793hO.A00(664), str);
            C62112rg.A03(c30529ERi, c62112rgA0A, fbUserSession);
        }
    }

    public final void A04(String str) {
        C24750yX.A0G(str, 0);
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1645));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C30528ERh c30528ERh = new C30528ERh();
            c30528ERh.A07("error_message", str);
            C62112rg.A03(c30528ERh, c62112rgA0A, fbUserSession);
        }
    }

    public final void A05(String str) {
        FbUserSession fbUserSession = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1651));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C30534ERn c30534ERn = new C30534ERn();
            c30534ERn.A07("entrypoint", A00(str));
            C62112rg.A03(c30534ERn, c62112rgA0A, fbUserSession);
        }
    }
}
