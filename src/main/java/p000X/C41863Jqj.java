package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.Jqj */
/* loaded from: classes8.dex */
public final class C41863Jqj {
    public Context A00;
    public C4EB A01;
    public C4AW A02;
    public C0M4 A03;
    public ThreadKey A04;
    public ScheduledFuture A06;
    public final C0M4 A07 = C271818c.A00(16469);
    public final C0M4 A0A = C271818c.A00(16427);
    public final C0M4 A0B = ECK.A0N();
    public final C0M4 A09 = C271918d.A00(115325);
    public final C0M4 A08 = C271818c.A00(101350);
    public ImmutableList A05 = ImmutableList.m410of();

    public static C41863Jqj A00(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz) {
        C24750yX.A0G(abstractC90674Kz, 1);
        C41863Jqj c41863Jqj = (C41863Jqj) abstractC90674Kz.A00(115342);
        c41863Jqj.A00 = context;
        c41863Jqj.A03 = AbstractC22352AkD.A0J(context, 66697);
        c41863Jqj.A01 = AbstractC93734aB.A0N(C1Dq.A00(C28231Dh.A01(context, 65619)), new C42664KGi(fbUserSession, c41863Jqj, 3), "saved_replies_cache_updated");
        return c41863Jqj;
    }

    public static void A01(FbUserSession fbUserSession, C41863Jqj c41863Jqj) {
        C4AW c4aw = c41863Jqj.A02;
        if (c4aw != null) {
            c4aw.dispose();
        }
        ThreadKey threadKey = c41863Jqj.A04;
        if (threadKey != null) {
            UserKey userKeyA00 = UserKey.A00(AbstractC165617oR.A0j(threadKey));
            c41863Jqj.A02 = new C37820Hy2(C1C7.A04(fbUserSession, 83014), c41863Jqj, 4);
            ListenableFuture listenableFutureA01 = ((C30299EHe) c41863Jqj.A03.get()).A01(userKeyA00);
            C1E6.A0C(c41863Jqj.A0A, c41863Jqj.A02, listenableFutureA01);
        }
    }
}
