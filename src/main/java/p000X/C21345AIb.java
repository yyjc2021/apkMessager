package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AIb, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21345AIb implements InterfaceC22036AeY {
    public View A00;
    public FbUserSession A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC1519178w);
        if (C9ID.A00(zA0Q ? 1 : 0, interfaceC1519178w) && ((C9ID) interfaceC1519178w).A00 == C6FS.A06) {
            String strA15 = AbstractC93734aB.A15(this.A02);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("page_id", strA15);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9EX.class, null, "GetB2PCallConsentStatusQuery", null, "fbandroid", null, 780565428, 0, 3584795330L, 3584795330L, false, zA0Q));
            C1OB c1obA02 = C1O9.A02(this.A01);
            C24750yX.A0C(c1obA02);
            C1E6.A0E(new C28534DcO(this, 13), c1obA02.A06(c84793wtA0F), AbstractC93734aB.A1F(16398));
        }
    }
}
