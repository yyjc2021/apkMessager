package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gcq */
/* loaded from: classes7.dex */
public final class C34640Gcq implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageAudienceModeHelper";
    public Context A00;
    public AnonymousClass497 A01;
    public C0M4 A02;
    public C1Ae A03;
    public C273418w A04;

    @NeverInline
    public final Integer A00() {
        User userAwz = this.A01.Awz();
        if (userAwz != null) {
            return userAwz.A11;
        }
        throw AnonymousClass001.A0O();
    }

    public final void A01(Context context, FbUserSession fbUserSession, HPB hpb, Integer num) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, num);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        String strA01 = AbstractC28071Cf.A01(num);
        C06T c06tA02 = anonymousClass067.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strA01, "audience_mode");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31103Eh7.class, "UnifiedStoriesAudienceModeUpdate", null, "input", "fbandroid", 1719804760, 384, 2673482756L, 2673482756L, false, zA0Q));
        C34820Gfu c34820GfuA01 = ((GDQ) this.A02.get()).A01(context, 2132034968);
        c34820GfuA01.ABM();
        ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), c99824lLA02, 1567251216773138L);
        C273418w.A0J(this.A04, new C30430EMt(6, hpb, num, fbUserSession, c34820GfuA01, this), listenableFutureA0p);
    }
}
