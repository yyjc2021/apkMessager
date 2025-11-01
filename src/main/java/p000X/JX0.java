package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class JX0 {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;
    public C84883x4 A05;

    public static SettableFuture A00(FbUserSession fbUserSession, C84793wt c84793wt, JX0 jx0) {
        c84793wt.A00 = C1CL.A02(fbUserSession);
        c84793wt.A04 = 0L;
        c84793wt.A0F(false);
        AbstractC93734aB.A1N(c84793wt, 767124943859008L);
        SettableFuture settableFutureA0f = C18N.A0f();
        C5LB c5lbA0b = AbstractC36439HSu.A0b(jx0.A02);
        EnumC39825IvW enumC39825IvW = EnumC39825IvW.FETCH_METADATA;
        c5lbA0b.A04(new C188778v3(new KJI(settableFutureA0f, jx0, 15), 0), ECG.A0A(fbUserSession, c84793wt), enumC39825IvW);
        return settableFutureA0f;
    }

    public void A01(FbUserSession fbUserSession, String str) {
        C30653EZo c30653EZo = new C30653EZo();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, ECE.A00(80));
        C06T.A00(c06tA0Q, ((FbUserSessionImpl) fbUserSession).A02, "actor_id");
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30653EZo).A00, "input");
        C99824lL c99824lL = new C99824lL(c30653EZo);
        c99824lL.A00 = C1CL.A02(fbUserSession);
        this.A01.get();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lL, 767124943859008L);
        c1obA02.A04(c99824lL);
    }
}
