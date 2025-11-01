package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6VM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6VM extends C79Z implements InterfaceC165057nG {
    public ThreadKey A00;
    public boolean A01;
    public final C273418w A02 = C273518x.A00(67028);
    public final Context A03;
    public final Context A04;
    public final FbUserSession A05;

    public C6VM(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks) {
        this.A05 = fbUserSession;
        this.A03 = context;
        this.A04 = context;
        interfaceC163697ks.Cm5(this);
    }

    public static final void A00(ThreadKey threadKey, C6VM c6vm) {
        C1OB c1obA02 = C1O9.A02(c6vm.A05);
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        String strValueOf = String.valueOf(threadKey.A0w());
        C06T c06tA02 = anonymousClass067.A02();
        C06T.A00(c06tA02, strValueOf, "thread_id");
        graphQlQueryParamSet.A00.A03().A0I(c06tA02, "queryParams");
        C84783ws c84783ws = new C84783ws(C30930EeJ.class, null, "FBMMessageQuery", null, "fbandroid", null, -1672118037, 0, 125304022L, 125304022L, false, true);
        c84783ws.A00 = graphQlQueryParamSet;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        c84793wtA00.A07 = new C53582a8(225181435782594L);
        C1E6.A0E(new C190358xp(4), c1obA02.A03(c84793wtA00), C1E5.A01);
    }
}
