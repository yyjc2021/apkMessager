package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Executor;

/* renamed from: X.2iK */
/* loaded from: classes2.dex */
public final class C57772iK implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageHiddenUserHelper";
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C57792iM A05;
    public final C57802iN A06;

    public C57772iK(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = C273518x.A00(16422);
        this.A05 = (C57792iM) C1C7.A01(null, null, fbUserSession, 98343);
        this.A04 = C273518x.A00(65663);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        AbstractC29061Hl.A00(contextA00, fbUserSession, 16671);
        this.A03 = C273518x.A00(67668);
        this.A01 = fbUserSession;
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A06 = (C57802iN) C272118f.A01(68015);
    }

    public final void A00(UserKey userKey) {
        C57792iM c57792iM = this.A05;
        String str = userKey.f3830id;
        C24750yX.A0C(str);
        c57792iM.A02(str);
        FbUserSession fbUserSession = this.A01;
        if (!C18N.A1X(C1CO.A03(), 72341693239926258L)) {
            C273418w.A0E(this.A02).execute(new HC6(this, userKey));
            return;
        }
        EZI ezi = new EZI(58);
        ezi.A0B("participants", ImmutableList.m411of((Object) userKey.f3830id));
        ezi.A0A("mute_duration", "PERMANENT");
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A01(ezi, "input");
        C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSet, new C84803wu(C670531x.class, "MontageMuteOrSnoozeMutation", null, "input", "fbandroid", 743949054, 192, 2623423700L, 2623423700L, false, true));
        Executor executor = (Executor) C272118f.A01(16421);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        c99824lLA00.A07 = new C53582a8(1567251216773138L);
        C1E6.A0E(new C63772uk(this, userKey, 2), c1obA02.A05(c99824lLA00, C1081055s.A01), executor);
    }

    public final boolean A01(UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        C57792iM c57792iM = this.A05;
        String str = userKey.f3830id;
        C24750yX.A0C(str);
        return c57792iM.A04(str);
    }
}
