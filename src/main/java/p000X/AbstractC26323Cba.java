package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Cba, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26323Cba {
    public static final void A00(Context context, FbUserSession fbUserSession, C4LW c4lw, long j) {
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("community_id", String.valueOf(j));
        C1E6.A0D(c4lw, AbstractC22360AkL.A0k(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BBC.class, null, "JoinSheetCommunityDataQuery", null, "fbandroid", null, 140534204, 0, 277171479L, 277171479L, false, zA0Q))));
    }
}
