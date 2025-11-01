package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Fdb */
/* loaded from: classes7.dex */
public final class C32863Fdb {
    public Context A00;
    public C1Ae A01;

    public final void A00(FbUserSession fbUserSession, String str, String str2, String str3) {
        C24750yX.A0G(fbUserSession, 0);
        C30645EZf c30645EZf = new C30645EZf();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, AbstractC76793hO.A00(587));
        C06T.A00(c06tA0Q, str2, "target_id");
        C06T.A00(c06tA0Q, str3, "nickname");
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30645EZf).A00, "input");
        C99824lL c99824lL = new C99824lL(c30645EZf);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lL, 934144090404428L);
        c1obA02.A04(c99824lL);
    }
}
