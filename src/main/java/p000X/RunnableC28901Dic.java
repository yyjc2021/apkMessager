package p000X;

import android.app.Activity;
import com.facebook.messaging.marketplace.banner.plugins.moreoptionscta.MarketplaceMoreOptionsCtaHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.Dic, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28901Dic implements Runnable {
    public static final String __redex_internal_original_name = "MarketplaceMoreOptionsCtaHandler$maybeCreateAndShowBottomSheet$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ MarketplaceMoreOptionsCtaHandler A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ ImmutableList A05;

    public RunnableC28901Dic(Activity activity, C0X0 c0x0, MarketplaceMoreOptionsCtaHandler marketplaceMoreOptionsCtaHandler, ThreadKey threadKey, ThreadSummary threadSummary, ImmutableList immutableList) {
        this.A02 = marketplaceMoreOptionsCtaHandler;
        this.A00 = activity;
        this.A03 = threadKey;
        this.A05 = immutableList;
        this.A04 = threadSummary;
        this.A01 = c0x0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MarketplaceMoreOptionsCtaHandler marketplaceMoreOptionsCtaHandler = this.A02;
        Activity activity = this.A00;
        ThreadKey threadKey = this.A03;
        ImmutableList immutableList = this.A05;
        ThreadSummary threadSummary = this.A04;
        C0X0 c0x0 = this.A01;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C273418w.A0G(marketplaceMoreOptionsCtaHandler.A05);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(activity);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            BSl bSl = (BSl) c4ggA0e.next();
            builderA0x.add((Object) new BTR(new C27325Csh(activity, c0x0, bSl, marketplaceMoreOptionsCtaHandler, threadKey, threadSummary), bSl.A01));
            ((A21) C273418w.A0D(marketplaceMoreOptionsCtaHandler.A04)).A01(marketplaceMoreOptionsCtaHandler.A01, AbstractC165607oQ.A12(threadKey), Long.valueOf(bSl.A00));
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        JB9 jb9A01 = null;
        if (!immutableListA01.isEmpty()) {
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            Iterator<E> it = immutableListA01.iterator();
            while (it.hasNext()) {
                BTR btr = (BTR) it.next();
                I1F i1fA00 = JCK.A00(c41681s6A0L);
                i1fA00.A0u(btr.A01);
                i1fA00.A0B = AbstractC165607oQ.A0b(new C22554AnZ(btr, 17));
                C1GB c1gbA0T = i1fA00.A0T(AbstractC26647ChG.A00);
                if (c1gbA0T != null) {
                    builderA0x2.add((Object) c1gbA0T);
                }
            }
            ImmutableList immutableListBuild = builderA0x2.build();
            if (!immutableListBuild.isEmpty()) {
                JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
                jyrA00.A01 = activity;
                C26u c26uA00 = C26D.A00(c41681s6A0L);
                Iterator<E> it2 = immutableListBuild.iterator();
                while (it2.hasNext()) {
                    c26uA00.A2P((C1GB) it2.next());
                }
                jyrA00.A0E = c26uA00.A00;
                jb9A01 = jyrA00.A01(AbstractC26647ChG.A00);
            }
        }
        marketplaceMoreOptionsCtaHandler.A02 = jb9A01;
        if (jb9A01 != null) {
            C273418w.A0E(marketplaceMoreOptionsCtaHandler.A08).execute(new RunnableC28602Ddd(jb9A01));
        }
    }
}
