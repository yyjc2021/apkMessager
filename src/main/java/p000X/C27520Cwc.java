package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Cwc */
/* loaded from: classes6.dex */
public final class C27520Cwc {
    public final C273418w A00 = C273518x.A00(82660);
    public final C273418w A02 = C273518x.A00(81935);
    public final C273418w A01 = C273518x.A00(82704);

    public InterfaceC17500kW A00(Context context, FbUserSession fbUserSession, String str, String str2, boolean z) {
        AbstractC93764aE.A13(context, fbUserSession, str);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "prompt_id");
        C06T.A00(c06tA0Q, str2, "cursor");
        C27145Cpc c27145Cpc = (C27145Cpc) C273418w.A0D(this.A00);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "params");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BGQ.class, null, "MessengerAddYoursPromptQuery", null, "fbandroid", null, 637965680, 0, 1299266381L, 1299266381L, false, true));
        C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(c27145Cpc.A01);
        C24750yX.A0F(c84793wtA0F);
        C22440Alf c22440AlfA00 = C22440Alf.A00(C22378Ake.A0I(fbUserSession, this, null, 31), C22372AkY.A00(new AnonymousClass189((Function2) new C22494AmY(null), (InterfaceC17500kW) C22440Alf.A00(c27145Cpc, c27573CxrA0X.A01(context, fbUserSession, c84793wtA0F, str), 19), 1), 8), 16);
        if (!z) {
            return c22440AlfA00;
        }
        return new C18A((InterfaceC17500kW) C29057DmO.A01(this, c22440AlfA00, new C0Yb(C18170lm.A00, new C22372AkY(10, null), new C07380Ap(null, ((C26935Cly) C273418w.A0D(this.A02)).A00)), 10), 4);
    }
}
