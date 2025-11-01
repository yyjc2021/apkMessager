package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.Set;

/* renamed from: X.97Q */
/* loaded from: classes5.dex */
public final class C97Q {
    public final C273418w A00;
    public final Set A01;
    public final FbUserSession A02;
    public final Map A03;

    public C97Q(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = AbstractC165607oQ.A0K();
        this.A03 = C18N.A10();
        this.A01 = AbstractC165607oQ.A1B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(EnumC182828j0 enumC182828j0, C97Q c97q, String str) {
        Object obj = c97q.A03.get(str);
        if (obj != 0) {
            enumC182828j0 = obj;
        }
        for (C97T c97t : c97q.A01) {
            if (str.equals(c97t.A01)) {
                c97t.A00.A05.A03(enumC182828j0, "mm_ctm_default_opt_in_hint_card_eligiblity");
            }
        }
    }

    public final Boolean A01(FbUserSession fbUserSession, String str, String str2) {
        if (this.A03.get(str2) == EnumC182828j0.NONE) {
            return false;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("viewer_id", ((FbUserSessionImpl) fbUserSession).A02);
        graphQlQueryParamSetA0U.A06("other_participant_id", str);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194119Ed.class, null, "GetShouldShowCTMComposerBannerQuery", null, "fbandroid", null, -132767920, 0, 241630373L, 241630373L, false, true)));
        C273418w.A0J(this.A00, new AOI(str2, this, 0), settableFutureA0T);
        return null;
    }
}
