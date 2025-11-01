package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.GQl */
/* loaded from: classes7.dex */
public final class C34419GQl {
    public String A00;

    public static Long A00(FbUserSession fbUserSession) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        String str = fbUserSessionImpl.A00;
        if (fbUserSessionImpl.A04) {
            return null;
        }
        return C18O.A0c(str);
    }

    public static void A01(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, FbUserSession fbUserSession) {
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A6X("page_id", A00(fbUserSession));
        c62112rg.Beo();
    }

    public void A02(FbUserSession fbUserSession) {
        this.A00 = "null_state_cta";
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_save_reply_creation_null_state_cta_click");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business__inbox__saved__replies");
            A01(new ES1(), c62112rgA0A, fbUserSession);
        }
    }

    public void A03(FbUserSession fbUserSession) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1677));
        if (this.A00 != null && c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business__inbox__saved__replies");
            C30545ERy c30545ERy = new C30545ERy();
            c30545ERy.A07("entrypoint", this.A00);
            A01(c30545ERy, c62112rgA0A, fbUserSession);
        }
        this.A00 = null;
    }

    public void A04(FbUserSession fbUserSession) {
        this.A00 = "persistent_create_button";
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1681));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business__inbox__saved__replies");
            A01(new ES3(), c62112rgA0A, fbUserSession);
        }
    }

    public void A05(FbUserSession fbUserSession) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1682));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business__inbox__saved__replies");
            A01(new ES4(), c62112rgA0A, fbUserSession);
        }
    }

    public void A06(FbUserSession fbUserSession) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_save_reply_bar_button_click");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business__inbox__saved__replies");
            A01(new C30544ERx(), c62112rgA0A, fbUserSession);
        }
    }
}
