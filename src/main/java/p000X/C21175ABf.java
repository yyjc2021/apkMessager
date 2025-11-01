package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.ABf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21175ABf implements E7V {
    public final /* synthetic */ C197359Ri A00;
    public final /* synthetic */ String A01;

    public C21175ABf(C197359Ri c197359Ri, String str) {
        this.A00 = c197359Ri;
        this.A01 = str;
    }

    @Override // p000X.E7V
    public final void AIF() {
        C197359Ri c197359Ri = this.A00;
        String str = this.A01;
        FbUserSession fbUserSession = c197359Ri.A01;
        c197359Ri.A0D.set(true);
        Context context = c197359Ri.A00;
        C49W c49w = (C49W) AbstractC29061Hl.A04(context, fbUserSession, 65713);
        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 65974);
        C273418w c273418wA002 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        C273418w c273418wA003 = AbstractC29061Hl.A00(context, fbUserSession, 67469);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 68166);
        C205639pE c205639pE = (C205639pE) C273418w.A0D(c197359Ri.A05);
        String str2 = ((C40531pn) c49w).A0F;
        AOR aor = new AOR(fbUserSession, c273418wA00, c273418wA003, c273418wA002, c273418wA02, c197359Ri, str);
        boolean zA1X = AbstractC165627oS.A1X(1, context, fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "app");
        C06T.A00(c06tA0Q, str2, "server_info_data");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        C273418w.A0J(c205639pE.A00, aor, C1O9.A02(fbUserSession).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9F7.class, "CreateMatchGamingCoplay", null, "input", "fbandroid", -1262851200, 384, 2390261300L, 2390261300L, zA1X, true))));
    }
}
