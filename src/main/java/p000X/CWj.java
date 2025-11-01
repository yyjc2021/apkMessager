package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.List;

/* loaded from: classes6.dex */
public final class CWj {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(CMS cms, FbUserSession fbUserSession, E77 e77, String str, String str2, String str3, List list, List list2) {
        C24750yX.A0G(fbUserSession, 0);
        if (str == null) {
            e77.CPd(false, null);
            return;
        }
        C28534DcO c28534DcOA00 = C28534DcO.A00(e77, 0);
        EZI ezi = new EZI(21);
        ezi.A0A("app_id", str);
        ezi.A0B("scope", list);
        ezi.A0B("seen_scope", list2);
        ezi.A0A("selected_privacy_option", str2);
        ezi.A0A("tracking_preference", "INSTALL_FROM_FIRST_PARTY_SURFACE");
        ezi.A0A(cms == CMS.FACEBOOK_AVATAR_STICKER ? "facebook_avatar_sticker_id" : "avatar_id", str3);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23419B7o.class, "GamingLoginNativeToSSubmitMutation", null, "input", "fbandroid", -1871986848, 384, 1280179610L, 1280179610L, false, true));
        C273418w.A0G(this.A02);
        C273418w.A0J(this.A01, c28534DcOA00, AbstractC93744aC.A0T(fbUserSession, c99824lLA02));
    }
}
