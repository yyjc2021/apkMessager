package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Gdv */
/* loaded from: classes7.dex */
public final class C34703Gdv implements C4EX {
    public C475727j A00;
    public C4G2 A01;
    public final FbUserSession A02;
    public final C273418w A03 = AbstractC165607oQ.A0J();
    public final G4l A04;
    public final Context A05;

    public C34703Gdv(FbUserSession fbUserSession, Context context) {
        this.A05 = context;
        this.A02 = fbUserSession;
        this.A04 = ((HTL) C273418w.A0D(C273318u.A01(context, 683))).A0w(context, fbUserSession);
    }

    public void A00(G4B g4b) {
        if (this.A01 != null) {
            G4l g4l = this.A04;
            FbUserSession fbUserSession = this.A02;
            String str = g4b.A02;
            String str2 = g4b.A03;
            int i = g4b.A00;
            String str3 = g4b.A01;
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "query");
            C06T.A00(c06tA0Q, str2, "thread_fbid");
            C64352vo c64352voA00 = C64352vo.A00(80);
            GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "query_params");
            c64352voA00.A07("messages_limit", Integer.valueOf(i));
            c64352voA00.A08("end_cursor", str3);
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            c84793wtA00.A04 = 0L;
            c84793wtA00.A0F(false);
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c84793wtA00, 2971616476299527L);
            SettableFuture settableFutureA06 = c1obA02.A06(c84793wtA00);
            C2AH c2ahA0o = ECI.A0o(g4l.A02, new H78(str2, g4l, 1), settableFutureA06);
            C4G2 c4g2 = this.A01;
            if (c4g2 != null) {
                c4g2.CD3(c2ahA0o, g4b);
            }
            C30616EWi c30616EWi = new C30616EWi(this, g4b, 15);
            this.A00 = new C475727j(c30616EWi, c2ahA0o);
            C273418w.A0J(this.A03, c30616EWi, c2ahA0o);
        }
    }

    @Override // p000X.C4EX
    public void AEA() {
        C475727j c475727j = this.A00;
        if (c475727j != null) {
            c475727j.A00(true);
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A01 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
