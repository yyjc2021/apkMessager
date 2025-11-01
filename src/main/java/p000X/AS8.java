package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class AS8 implements Runnable {
    public static final String __redex_internal_original_name = "SidebarPresenter$mediaStreamSharedStateListener$2$1$onStreamStopped$1$1";
    public final /* synthetic */ C207909tq A00;
    public final /* synthetic */ C197389Rl A01;

    public AS8(C207909tq c207909tq, C197389Rl c197389Rl) {
        this.A00 = c207909tq;
        this.A01 = c197389Rl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C207909tq c207909tq = this.A00;
        List list = c207909tq.A01;
        List listA0k = AbstractC12100Xa.A0k(list);
        C197389Rl c197389Rl = this.A01;
        Iterator it = listA0k.iterator();
        while (it.hasNext()) {
            C197389Rl.A02((EffectItem) it.next(), c197389Rl);
        }
        list.clear();
        if (c207909tq.A00 != null) {
            ((A2B) C273418w.A0D(AbstractC165627oS.A0f(c197389Rl.A0D).A0G)).A03(c207909tq.A00);
            c207909tq.A00 = null;
        }
        C197389Rl.A03(c197389Rl);
    }
}
