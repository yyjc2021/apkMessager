package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class OBA implements Runnable {
    public static final String __redex_internal_original_name = "LithoRootUITracker$onAttachedToWindow$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C78193kC A01;

    public OBA(FbUserSession fbUserSession, C78193kC c78193kC) {
        this.A01 = c78193kC;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        C78193kC c78193kC = this.A01;
        C45236LaO c45236LaOA00 = C45238LaS.A00.A00(c78193kC);
        if (c45236LaOA00 != null) {
            FbUserSession fbUserSession = this.A00;
            C92074Sf c92074Sf = c78193kC.A04;
            C47714Mmz c47714Mmz = c78193kC.A03;
            C24750yX.A0G(fbUserSession, 0);
            boolean zA1Z = AbstractC22357AkI.A1Z(c47714Mmz);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("hierarchy_json", C24750yX.A03(AbstractC47148MdB.A00(c45236LaOA00)));
            graphQlQueryParamSetA0U.A06("hierarchy_platform", "ANDROID");
            N1I n1i = LaR.A00;
            View view = (View) c45236LaOA00.A03;
            graphQlQueryParamSetA0U.A05("hierarchy_screen_width", Integer.valueOf(n1i.A00(view).width()));
            graphQlQueryParamSetA0U.A05("hierarchy_screen_height", Integer.valueOf(n1i.A00(view).height()));
            C84783ws c84783ws = new C84783ws(C45586LgQ.class, null, "FDSAdoptionViewerQuery", null, "fbandroid", null, -1575053716, 0, 1037566202L, 1037566202L, false, zA1Z);
            c84783ws.A00 = graphQlQueryParamSetA0U;
            C1F6 c1f6 = new C1F6();
            ECG.A1R(c1f6, 110746355);
            c1f6.build();
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, AbstractC22354AkF.A07(c84783ws));
            C273418w.A0J(c92074Sf.A01, LFk.A00(c47714Mmz, 9), settableFutureA0T);
        }
    }
}
