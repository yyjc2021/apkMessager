package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;

/* renamed from: X.GKx */
/* loaded from: classes7.dex */
public final class C34382GKx {
    public static BTL A04 = new BTL(null, null, null, 7, 5, false);
    public boolean A02;
    public final C273418w A03 = AbstractC22354AkF.A0A();
    public BTL A00 = new BTL(null, null, null, 7, 5, false);
    public boolean A01 = true;

    public final BTL A00() {
        if (((List) this.A00.A02).isEmpty() && !((List) A04.A02).isEmpty()) {
            BTL btl = A04;
            this.A00 = btl;
            this.A01 = btl.A01;
        }
        return this.A00;
    }

    public final void A01(Context context, FbUserSession fbUserSession, HPD hpd, String str) {
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        if (this.A02 || !this.A01) {
            return;
        }
        this.A02 = zA0Q;
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        if (str != null && str.length() != 0) {
            graphQlQueryParamSetA0U.A06("cursor", str);
        }
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31151Eht.class, null, "GetEligibleContentForMetaGallery", null, "fbandroid", null, -522102333, 0, 632461932L, 632461932L, false, zA0Q)));
        C273418w.A0J(this.A03, ED8.A00(this, hpd, 46), settableFutureA0T);
    }
}
