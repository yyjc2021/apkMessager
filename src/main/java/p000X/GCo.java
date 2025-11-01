package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GCo {
    public final C0M4 A02 = C273318u.A00(82781);
    public final C85O A03 = (C85O) AbstractC272018e.A05(82001);
    public final DHW A01 = (DHW) AbstractC272018e.A05(82782);
    public final C0M4 A00 = C273318u.A00(98346);
    public final C33058FjF A04 = (C33058FjF) AbstractC272018e.A05(99621);

    @Deprecated(message = "Use plugins instead with [ContextItemFetcherInterfaceSpec]")
    public final ListenableFuture A00(FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        if (user.A0D()) {
            return C85O.A00(fbUserSession, null, this.A03, threadSummary, ECF.A1H(user));
        }
        if (!user.A0E()) {
            return this.A01.A00(fbUserSession, ECF.A1H(user));
        }
        DHV dhv = (DHV) this.A02.get();
        String strA1H = ECF.A1H(user);
        if (!C18N.A1X(C273418w.A09(dhv.A00), 36312535443510537L)) {
            return C1FJ.A01;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("profile_id", strA1H);
        graphQlQueryParamSetA0U.A03(AbstractC93724aA.A00(155));
        graphQlQueryParamSetA0U.A05("scale", Double.valueOf(Double.parseDouble(C24750yX.A03(AbstractC84813wv.A01()))));
        C84783ws c84783ws = new C84783ws(C30897Edm.class, null, "NeoContextQuery", null, "fbandroid", null, 299138539, 0, 3277861073L, 3277861073L, false, true);
        AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        ECI.A1K(c84793wtA07);
        c84793wtA07.A01 = AbstractC93744aC.A0C(dhv);
        SettableFuture settableFutureA0a = ECJ.A0a(c84793wtA07, fbUserSession);
        return ECJ.A0Z(dhv.A01, ECW.A01(new C29963E3e(dhv, 20), 12), settableFutureA0a);
    }

    public final ListenableFuture A01(MarketplaceThreadUserData marketplaceThreadUserData, boolean z) {
        String str = marketplaceThreadUserData.A07;
        long j = marketplaceThreadUserData.A04;
        float f = marketplaceThreadUserData.A00;
        int i = marketplaceThreadUserData.A02;
        C35055Gjm c35055Gjm = new C35055Gjm();
        c35055Gjm.A07 = z;
        c35055Gjm.A06 = str;
        c35055Gjm.A02 = j;
        c35055Gjm.A00 = f;
        c35055Gjm.A01 = i;
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        c35055Gjm.A03 = c18u;
        c35055Gjm.A04 = C273518x.A00(65554);
        c35055Gjm.A05 = C273518x.A00(16469);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C1FJ(c35055Gjm);
    }
}
