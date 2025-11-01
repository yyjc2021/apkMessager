package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;

/* renamed from: X.5pL */
/* loaded from: classes4.dex */
public final class C122295pL {
    public static final String A03 = C122295pL.class.getName();
    public final C273418w A00 = C273518x.A00(49725);
    public final C4LW A02 = new C4LW() { // from class: X.5pM
        @Override // p000X.C4LW
        public void onFailure(Throwable th) {
            C18960nH.A0E(C122295pL.A03, "Failed to fetch custom font.");
        }

        @Override // p000X.C4LW
        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
            if (obj == null) {
                C18960nH.A0E(C122295pL.A03, "Fetched custom font successfully but was null.");
            }
        }
    };
    public final C273418w A01 = C273518x.A00(16421);

    public static final void A00(FbUserSession fbUserSession, C122295pL c122295pL, C4LW c4lw) {
        C64352vo c64352vo = new C64352vo(64);
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, "android_public_test_v2", "name"), c64352vo.A00, "textStyleGroupInput");
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A0C(1209600L);
        c84793wtA00.A0B(1209600L);
        FbInjector.A00();
        C273418w.A0J(c122295pL.A01, c4lw, C1O9.A02(fbUserSession).A03(c84793wtA00));
    }
}
