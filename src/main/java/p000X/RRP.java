package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RRP implements Runnable {
    public static final String __redex_internal_original_name = "CVCSubscriptionManagerWithResponse$responseListener$1$onMsgReceived$1";
    public final /* synthetic */ P5B A00;
    public final /* synthetic */ Object A01;

    public RRP(P5B p5b, Object obj) {
        this.A00 = p5b;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P5B p5b = this.A00;
        Object obj = this.A01;
        Iterator it = p5b.A03.iterator();
        while (it.hasNext()) {
            Object objA0t = AbstractC36438HSt.A0t(it);
            if (objA0t != null) {
                C200529er c200529er = (C200529er) objA0t;
                C52383PmL c52383PmL = (C52383PmL) obj;
                boolean[] zArr = new boolean[C24750yX.A0Q(0, c200529er, c52383PmL)];
                zArr[0] = false;
                ListenableFuture listenableFutureSubmit = ((AbstractC89874Hd) C273418w.A0D(((P5A) p5b).A06)).submit(zArr, new RunnableC54927RTg(c52383PmL, c200529er, zArr));
                C24750yX.A0C(listenableFutureSubmit);
                if (!((boolean[]) listenableFutureSubmit.get())[0]) {
                }
            }
            it.remove();
        }
        Iterator it2 = p5b.A03.iterator();
        int i = 0;
        while (it2.hasNext()) {
            C200529er c200529er2 = (C200529er) AbstractC36438HSt.A0t(it2);
            if (c200529er2 != null) {
                int i2 = c200529er2.A00;
                if (i == 0 || i2 < i) {
                    i = i2;
                }
            }
        }
        if (i > 0) {
            p5b.A00(i);
        }
    }
}
