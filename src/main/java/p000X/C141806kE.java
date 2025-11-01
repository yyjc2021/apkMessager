package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.6kE */
/* loaded from: classes4.dex */
public final class C141806kE implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C141806kE(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = C273318u.A00(115555);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 98698);
        this.A02 = C273518x.A00(16437);
    }

    public static final void A00(C141806kE c141806kE, String str) {
        FUD fud = (FUD) C273418w.A0D(c141806kE.A03);
        C24750yX.A0G(str, 0);
        String strA0q = AbstractC93754aD.A0q(C273418w.A0B(fud.A00), fud.A01.A06(str));
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A07(C18M.A00(253), AbstractC93734aB.A0y(str));
        graphQlQueryParamSetA0U.A06("combined_config_hash", strA0q);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C7HH.class, null, "MsgrAvatarSocialStickersRefreshQuery", null, "fbandroid", null, 2048898935, 0, 3622262849L, 3622262849L, false, true));
        c84793wtA0F.A04 = 0L;
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(c141806kE.A01, c84793wtA0F);
        C273418w.A0J(c141806kE.A02, new AOH(str, c141806kE, 0), settableFutureA0T);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            throw C18P.A0c(str);
        }
        OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
        C24750yX.A0G(onThreadVisible, 0);
        ThreadKey threadKey = onThreadVisible.A00;
        boolean zA0q = ThreadKey.A0q(threadKey);
        if (zA0q || threadKey.A12()) {
            C141816kF c141816kF = (C141816kF) this.A04.A00.get();
            if (((C34331dm) c141816kF.A00.A00.get()).A03(this.A01, 15) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320043046617017L)) {
                if (threadKey.A12()) {
                    ((C200959g8) C273318u.A05(this.A00, 115559)).A00(threadKey, new C22557Anc(this, 19));
                } else if (zA0q) {
                    A00(this, AbstractC93734aB.A15(threadKey));
                }
            }
        }
    }
}
