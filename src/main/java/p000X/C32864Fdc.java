package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Fdc */
/* loaded from: classes7.dex */
public final class C32864Fdc {
    public C1Ae A00;
    public C273418w A01;

    public final void A00(FbUserSession fbUserSession, ThreadKey threadKey, int i) {
        if (threadKey == null || i <= 0) {
            return;
        }
        C30649EZk c30649EZk = new C30649EZk();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, AbstractC93734aB.A15(threadKey), "contact_id");
        C06T.A00(c06tA0Q, Integer.valueOf(i), "delay_seconds");
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30649EZk).A00, "input");
        C99824lL c99824lL = new C99824lL(c30649EZk);
        C273418w.A0G(this.A01);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lL, 578781263070712L);
        c1obA02.A05(c99824lL, C1081055s.A00);
    }
}
