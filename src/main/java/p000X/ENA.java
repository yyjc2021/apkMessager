package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.navigation.plugins.armadillothreadview.threadviewlauncher.ArmadilloThreadViewLauncher;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.SingletonImmutableSet;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class ENA implements InterfaceC75793dd {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34041dG A02;
    public final /* synthetic */ ThreadViewParams A03;

    @NeverInline
    public ENA(Context context, FbUserSession fbUserSession, C34041dG c34041dG, ThreadViewParams threadViewParams) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = c34041dG;
        this.A03 = threadViewParams;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        Object c0ak;
        ThreadSummary threadSummaryA07;
        if (user != null) {
            if (C18N.A1X(AbstractC93744aC.A0L(ArmadilloThreadViewLauncher.A01), 36315739495016627L)) {
                Context context = this.A00;
                C112695Px c112695Px = (C112695Px) C273318u.A05(context, 82912);
                FbUserSession fbUserSession = this.A01;
                C1E6.A0E(new C30430EMt(9, context, fbUserSession, this.A02, this.A03, user), c112695Px.A04(fbUserSession, user, false), AbstractC93734aB.A1F(16421));
                return;
            }
            Context context2 = this.A00;
            FbUserSession fbUserSession2 = this.A01;
            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession2, 68027);
            C112705Py c112705Py = (C112705Py) C1C7.A02(null, fbUserSession2, 82990);
            C51S c51s = (C51S) C28231Dh.A01(context2, 65901);
            UserKey userKey = user.A0n;
            C24750yX.A0C(userKey);
            ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
            try {
                try {
                    c0ak = c112705Py.A00(user, false).get();
                } catch (Exception e) {
                    c0ak = new C0AK(e);
                }
            } catch (Throwable th) {
                c0ak = new C0AK(th);
            }
            try {
                C0AX.A01(c0ak);
                C7JK c7jk = (C7JK) c0ak;
                if (c7jk != null && c7jk.A00 == 4096 && C24750yX.areEqual(c7jk.A01, "AdvancedCrypto") && (threadSummaryA07 = ((C5Q4) c29931LmA0L.get()).A07(new SingletonImmutableSet(user))) != null) {
                    threadKeyA00 = threadSummaryA07.A0i;
                }
            } catch (IllegalArgumentException e2) {
                C18960nH.A0R("ThreadCutoverHelperImpl", e2, AnonymousClass001.A0Z(e2, AbstractC93724aA.A00(1554), AnonymousClass001.A0k()));
            }
            if (threadKeyA00 != null) {
                ((C34234GDz) AbstractC165627oS.A12(context2, 100213)).A04(null, fbUserSession2, null, user);
                return;
            }
        }
        C34011dC.A05(this.A02.A00, this.A03);
    }
}
