package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.FeF */
/* loaded from: classes7.dex */
public final class C32895FeF {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    public final void A00(FbUserSession fbUserSession, InterfaceC36326HOb interfaceC36326HOb, String str, String str2, String str3) {
        C24750yX.A0G(fbUserSession, 0);
        C64352vo c64352voA00 = C64352vo.A00(6);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "app_id");
        C06T.A00(c06tA0Q, str2, "page_id");
        C06T.A00(c06tA0Q, str3, "extension_uri");
        GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "input");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        ECI.A1K(c84793wtA00);
        AbstractC93734aB.A1N(c84793wtA00, 1821849584635946L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA00);
        C273418w.A0J(this.A02, new C30616EWi(this, interfaceC36326HOb, 0), c85303yDA03);
    }
}
