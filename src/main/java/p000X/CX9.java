package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class CX9 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C36705Hbs A04;

    public final void A00(Context context, FbUserSession fbUserSession, EnumC46568MFv enumC46568MFv, String str, String str2, String str3, List list, List list2, Function1 function1, boolean z) {
        C18O.A1N(fbUserSession, 0, str2);
        if (str == null) {
            AbstractC165617oR.A1Z(function1, false);
            return;
        }
        C28524DcE c28524DcE = new C28524DcE(1, context, fbUserSession, this, function1);
        String strValueOf = String.valueOf(enumC46568MFv);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(34);
        c58472jeA0H.A0A("app_id", str);
        c58472jeA0H.A0B("selected_permissions", list);
        c58472jeA0H.A0B("requested_permissions", list2);
        c58472jeA0H.A0A("selected_privacy_option", str2);
        c58472jeA0H.A0A("tracking_preference", "INSTALL_FROM_FIRST_PARTY_SURFACE");
        c58472jeA0H.A0A("selected_profile_type", String.valueOf(strValueOf));
        c58472jeA0H.A0A("gaming_user_name", str3);
        c58472jeA0H.A07("is_coplay", Boolean.valueOf(z));
        graphQlQueryParamSetA0U.A01(c58472jeA0H, "input");
        AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, this.A03);
        C84783ws c84783ws = new C84783ws(C23429B7y.class, null, "GamingLoginOpenWinbackExperienceDialogActionQuery", null, "fbandroid", null, -2145185551, 0, 1146558804L, 1146558804L, false, true);
        AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
        C273418w.A0J(this.A01, c28524DcE, AbstractC93744aC.A0T(fbUserSession, AbstractC22354AkF.A07(c84783ws)));
    }
}
