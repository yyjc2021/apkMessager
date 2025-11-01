package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.H5n, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35875H5n implements InterfaceC76023eN {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C3UA A01;

    public C35875H5n(FbUserSession fbUserSession, C3UA c3ua) {
        this.A01 = c3ua;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC76023eN
    public final ListenableFuture ATr(String str) {
        C34631Gch c34631Gch = (C34631Gch) C273418w.A0D(this.A01.A02);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0F(str);
        C24750yX.A0G(str, 1);
        AbstractC272018e.A09(c34631Gch.A00.A00.A00, 66026);
        C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("profile_id", str);
        graphQlQueryParamSetA0U.A05(C18M.A00(458), Integer.valueOf(((C56662gH) C273418w.A0D(c34631Gch.A01)).A01()));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31562Eon.class, null, "UserTileProfilePictureQuery", null, "fbandroid", null, -2004074465, 0, 1683247415L, 1683247415L, false, true));
        c84793wtA0F.A0C(86400L);
        c84793wtA0F.A01 = AbstractC93744aC.A0C(c34631Gch);
        SettableFuture settableFutureA06 = c1obA0M.A06(c84793wtA0F);
        C2AH c2ahA0Z = ECJ.A0Z(c34631Gch.A02, C35917H7h.A00, settableFutureA06);
        C24750yX.A0F(c2ahA0Z);
        return c2ahA0Z;
    }
}
