package p000X;

import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.2uk */
/* loaded from: classes2.dex */
public final class C63772uk implements C4LW {

    /* renamed from: $t */
    public final int f247$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C63772uk(Object obj, Object obj2, int i) {
        this.f247$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f247$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("FriendsInboxUnitItemListener", th, "Failed to fetch the thread key.");
                break;
            case 1:
                break;
            default:
                C24750yX.A0G(th, 0);
                C18960nH.A0H(C57772iK.__redex_internal_original_name, "GQL -  mute user failed", th);
                C57772iK c57772iK = (C57772iK) this.A01;
                UserKey userKey = (UserKey) this.A00;
                C57792iM c57792iM = c57772iK.A05;
                String str = userKey.f3830id;
                C24750yX.A0C(str);
                c57792iM.A03(str);
                C18960nH.A0N(C57772iK.__redex_internal_original_name, "Error marking %s as hidden on server", userKey);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        switch (this.f247$t) {
            case 0:
                final ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey != null) {
                    final C2QR c2qr = (C2QR) this.A01;
                    C1CI c1ciA07 = C273418w.A07(c2qr.A05);
                    final C56512ft c56512ft = (C56512ft) this.A00;
                    c1ciA07.A06(new Runnable() { // from class: X.3Z4
                        public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onCloseConnectionItemClicked$1$onSuccess$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2QR.A0A(c2qr, threadKey, c56512ft);
                        }
                    });
                    break;
                }
                break;
            case 1:
                List list = (List) obj;
                C57072h1 c57072h1 = (C57072h1) this.A01;
                if (list == null) {
                    list = C17700kr.A00;
                }
                C24750yX.A0G(list, 0);
                c57072h1.A02 = list;
                C03G c03g = (C03G) this.A00;
                ((C36051h5) c03g.element).A0C(C18N.A0d(list));
                C1ON.A00().Cjl(new PrefetchCloseConnectionStart());
                ((C36051h5) c03g.element).A0B(c57072h1.A03);
                ((AbstractC63092tJ) C273418w.A0D(c57072h1.A06)).A0I(AbstractC10760Rg.A0V("inbox_tray/fetch_cc_start/fetch_rs_end/", c57072h1.A02.size()));
                C1ON.A00().Cjl(new PrefetchCloseConnectionFetchRankingScoreEnd());
                break;
        }
    }
}
