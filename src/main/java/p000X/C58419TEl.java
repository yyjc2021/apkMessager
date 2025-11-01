package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.service.model.EditUsernameResult;
import redex.C$StoreFenceHelper;

/* renamed from: X.TEl */
/* loaded from: classes11.dex */
public final class C58419TEl {
    public Context A00;
    public C1Ae A01;

    public static final C99824lL A00(String str, String str2, boolean z) {
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        C06T.A00(c06tA02, str2, "actor_id");
        C06T.A00(c06tA02, str, "username");
        C06T.A00(c06tA02, Boolean.valueOf(z), C18M.A00(240));
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSet, "input");
        C84803wu c84803wu = new C84803wu(SDI.class, "EditUsernameMutation", null, "input", "fbandroid", -1284434384, 384, 871803477L, 871803477L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        return new C99824lL(c84803wu);
    }

    public final EditUsernameResult A01(FbUserSession fbUserSession, String str) {
        if (ECI.A0p(C1O9.A02(fbUserSession), A00(str, ((FbUserSessionImpl) fbUserSession).A00, C24750yX.A0V(fbUserSession, str)), 612618412962237L).get() == null) {
            throw new IllegalStateException();
        }
        EditUsernameResult editUsernameResult = new EditUsernameResult();
        editUsernameResult.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return editUsernameResult;
    }
}
