package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.shortlink.ThirdPartyShortlinkIntentHandler;
import com.facebook.user.model.UserFbidIdentifier;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Future;

/* renamed from: X.H7y */
/* loaded from: classes7.dex */
public final class C35934H7y implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2028$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C35934H7y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f2028$t = i;
        this.A00 = obj4;
        this.A03 = obj3;
        this.A04 = obj2;
        this.A05 = str;
        this.A02 = obj5;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) throws NumberFormatException {
        HT4 ht4A0J;
        HT4 ht4;
        Future futureA0E;
        Object obj2;
        Object obj3;
        if (this.f2028$t == 0) {
            Object obj4 = ((AbstractC1519679d) obj).A03;
            Preconditions.checkNotNull(obj4);
            HT4 ht4A0J2 = C18N.A0J((HT4) obj4, C58462jc.class, 1026442562, -1076380055);
            String strA0t = (ht4A0J2 == null || (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, 1656343746, 1026970836)) == null || (ht4 = (HT4) ht4A0J.A0S(C58462jc.class, -619886357)) == null) ? null : ht4.A0t(-439748141);
            C1738689x c1738689x = (C1738689x) this.A04;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            ThreadKey threadKey = (ThreadKey) this.A03;
            C84793wt c84793wtA01 = C1738689x.A01(C1738689x.A02((Point) this.A01, threadKey, c1738689x, strA0t, this.A05), threadKey, c1738689x);
            AbstractC93734aB.A1N(c84793wtA01, 3859739090723409L);
            return ECG.A0A(fbUserSession, c84793wtA01);
        }
        C82663sU c82663sU = (C82663sU) obj;
        if (c82663sU != null && (obj2 = c82663sU.A00) != null && (obj3 = c82663sU.A01) != null) {
            String str = (String) obj2;
            boolean zA1U = AnonymousClass001.A1U(obj3);
            ThirdPartyShortlinkIntentHandler thirdPartyShortlinkIntentHandler = (ThirdPartyShortlinkIntentHandler) this.A00;
            G80 g80 = (G80) thirdPartyShortlinkIntentHandler.A04.get();
            Intent intent = (Intent) this.A04;
            g80.A00(intent.getData().getAuthority(), str, intent.getData().getQuery(), this.A05);
            ThreadKey threadKeyA04 = ((C51S) thirdPartyShortlinkIntentHandler.A0D.get()).A04(new UserFbidIdentifier(str));
            if (threadKeyA04 == null) {
                return GCX.A00(thirdPartyShortlinkIntentHandler.A0F);
            }
            if (zA1U) {
                intent.putExtra("extra_thread_deeplink_back_navigation", "discover");
            }
            intent.putExtra("hash", intent.getData().getQueryParameter("hash"));
            return ((C83493uC) this.A02).A0C((Context) this.A01, intent, threadKeyA04);
        }
        C272118f.A01(68201);
        C1BN.A09();
        if (C18N.A1X(C1CO.A08(), 36323869862351629L)) {
            ThirdPartyShortlinkIntentHandler thirdPartyShortlinkIntentHandler2 = (ThirdPartyShortlinkIntentHandler) this.A00;
            GCX gcx = (GCX) thirdPartyShortlinkIntentHandler2.A0F.get();
            FbUserSession fbUserSession2 = (FbUserSession) this.A03;
            String str2 = this.A05;
            try {
                Long.parseLong(str2);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str2, 0);
                graphQlQueryParamSetA0U.A06(AbstractC76793hO.A00(57), str2);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31054EgJ.class, null, "FetchBotIdGraphQLQuery", null, "fbandroid", null, -1845999811, 0, 2000147517L, 2000147517L, false, true));
                gcx.A00.get();
                futureA0E = C2AA.A01(ECW.A00(gcx, 22), AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F));
            } catch (NumberFormatException unused) {
                futureA0E = AbstractC76803hP.A0E(false);
            }
            if (ECI.A1b(futureA0E)) {
                return ThirdPartyShortlinkIntentHandler.A01((Context) this.A01, fbUserSession2, thirdPartyShortlinkIntentHandler2, (C83493uC) this.A02, str2);
            }
        }
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A03;
        ThirdPartyShortlinkIntentHandler thirdPartyShortlinkIntentHandler3 = (ThirdPartyShortlinkIntentHandler) this.A00;
        C2S9 c2s9 = (C2S9) C1C7.A03(thirdPartyShortlinkIntentHandler3.A0H, anonymousClass473, 65705);
        SettableFuture settableFutureA0f = C18N.A0f();
        try {
            long j = Long.parseLong(this.A05);
            c2s9.A01(new GxS(3, j, this.A01, this.A04, this, this.A02, settableFutureA0f), AbstractC22354AkF.A0s(), j);
            return settableFutureA0f;
        } catch (NumberFormatException unused2) {
            return GCX.A00(thirdPartyShortlinkIntentHandler3.A0F);
        }
    }
}
