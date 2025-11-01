package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OHC implements Callable {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C46877MUb A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public OHC(FbUserSession fbUserSession, C46877MUb c46877MUb, String str, String str2, String str3) {
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A00 = fbUserSession;
        this.A01 = c46877MUb;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A02, "actor_id");
        C06T.A00(c06tA0Q, this.A03, "game_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, this.A04, "request_payload");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45887Llr.class, "InstantGameGetSignedPlayerInfoMutation", null, "input", "fbandroid", 1415812011, 384, 142272858L, 142272858L, false, true));
        C1OB c1obA02 = C1O9.A02(this.A00);
        AbstractC36438HSt.A1N(c99824lLA02);
        return c1obA02.A04(c99824lLA02);
    }
}
