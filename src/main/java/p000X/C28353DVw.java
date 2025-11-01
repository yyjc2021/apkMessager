package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.ref.WeakReference;

/* renamed from: X.DVw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28353DVw implements InterfaceC30095E8h {
    @Override // p000X.InterfaceC30095E8h
    public SettableFuture ATe(FbUserSession fbUserSession, C27194CqP c27194CqP, int i) {
        C24750yX.A0H(fbUserSession, 0, c27194CqP);
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c27194CqP);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05("size", Integer.valueOf(i));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23807BMm.class, null, "FetchInstantAvatarProfilePictureQuery", null, "fbandroid", null, 1850433332, 0, 1233137406L, 1233137406L, false, true));
        C28534DcO c28534DcOA00 = C28534DcO.A00(weakReferenceA1C, 74);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
        C1E6.A0E(c28534DcOA00, settableFutureA0T, AbstractC93734aB.A1F(16421));
        C24750yX.A0F(settableFutureA0T);
        return settableFutureA0T;
    }
}
