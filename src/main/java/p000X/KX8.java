package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes8.dex */
public final class KX8 implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFreemiumController$4";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C55W A02;

    public KX8(Activity activity, FbUserSession fbUserSession, C55W c55w) {
        this.A02 = c55w;
        this.A01 = fbUserSession;
        this.A00 = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        C42024Ju1 c42024Ju1 = (C42024Ju1) this.A02.A06.get();
        FbUserSession fbUserSession = this.A01;
        Activity activity = this.A00;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(c42024Ju1.A0Q.A00(), "nt_context");
        C84783ws c84783ws = new C84783ws(I7W.class, null, "ZeroFreeToPaidInterstitialIntentQuery", null, "fbandroid", null, -2090301655, 0, 428722948L, 428722948L, false, true);
        AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93754aD.A1B(c84793wtA07, false);
        C85303yD c85303yDA03 = AbstractC36439HSu.A0O(fbUserSession, c84793wtA07).A03(c84793wtA07);
        C1E6.A0C(c42024Ju1.A0I, new HXI(activity, fbUserSession, c42024Ju1, 13), c85303yDA03);
    }
}
