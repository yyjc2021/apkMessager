package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.6de */
/* loaded from: classes4.dex */
public final class C138226de {
    public final Context A03;
    public final C1Ae A04;
    public final C0M4 A00 = C273518x.A00(65727);
    public final C273418w A02 = C273518x.A00(16436);
    public final C273418w A01 = C273518x.A00(67989);

    public C138226de(C1Ae c1Ae) {
        this.A04 = c1Ae;
        this.A03 = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
    }

    public static final void A00(FbUserSession fbUserSession, C138226de c138226de, String str, String str2) {
        if (((C180888f7) C273418w.A0D(c138226de.A01)).A00()) {
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "message_id");
            C06T.A00(c06tA0Q, str2, "action_type");
            C84803wu c84803wu = new C84803wu() { // from class: X.7H1
            };
            GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c84803wu).A00, "input");
            C99824lL c99824lL = new C99824lL(c84803wu);
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lL, 870846630426547L);
            ListenableFuture listenableFutureA05 = c1obA02.A05(c99824lL, C1081055s.A00);
            C273418w.A0J(c138226de.A02, new KJG(c138226de, 3), listenableFutureA05);
        }
    }
}
