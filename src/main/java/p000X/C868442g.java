package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import kotlin.Deprecated;

/* renamed from: X.42g */
/* loaded from: classes3.dex */
public final class C868442g {
    public final C868542h A01 = (C868542h) C272118f.A01(99624);
    public final C868742j A00 = (C868742j) C272118f.A01(32914);

    public final ThreadKey A00(FbUserSession fbUserSession) {
        ThreadKey threadKeyA00;
        C24750yX.A0G(fbUserSession, 0);
        User user = (User) AbstractC272018e.A05(66265);
        if (user != null) {
            long j = user.A0R;
            if (j != 0 && (threadKeyA00 = C868742j.A00(j)) != null) {
                return threadKeyA00;
            }
        }
        C868542h c868542h = this.A01;
        User userAwz = c868542h.A01.Awz();
        if (userAwz == null || userAwz.A0R == 0) {
            C868642i c868642i = c868542h.A05;
            if (!C868642i.A00(c868642i).Ac7(C868642i.A01(c868642i).A05(C57782iL.A0Y, "has_performed_my_montage_fbid_fetch", true), false) && !c868542h.A00) {
                FbInjector.A00();
                C84793wt c84793wtA0F = C18O.A0F(new GraphQlQueryParamSet(), new C84783ws(C91684Pt.class, null, "FetchMyMontageThreadFbidQuery", null, "fbandroid", null, 389967118, 0, 795818810L, 795818810L, false, true));
                c84793wtA0F.A04 = 0L;
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                c84793wtA0F.A07 = new C53582a8(651556545429224L);
                C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
                c868542h.A00 = true;
                C273418w.A0J(c868542h.A04, new C35960H8y(fbUserSession, c868542h, 2), C2AA.A02(H7V.A00, c85303yDA03, C273418w.A0E(c868542h.A03)));
            }
        }
        return ThreadKey.A0E(972215336239651L);
    }

    public final boolean A01(FbUserSession fbUserSession, long j) {
        return j == 972215336239651L || A00(fbUserSession).A04 == j;
    }

    @Deprecated(message = "")
    public final boolean A02(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        if (threadKey == null) {
            return false;
        }
        if (threadKey.A04 == 972215336239651L) {
            return true;
        }
        if (threadKey.A1Q()) {
            return C24750yX.areEqual(A00(fbUserSession), threadKey);
        }
        return false;
    }
}
