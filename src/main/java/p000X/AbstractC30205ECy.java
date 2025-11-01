package p000X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.ECy */
/* loaded from: classes7.dex */
public abstract class AbstractC30205ECy {
    public long A00;
    public boolean A01;

    public final void A00() {
        ExecutorService executorServiceA18;
        Runnable runnableC35972H9s;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.A00;
        boolean z = this instanceof ED0;
        if (z) {
            C273418w.A0G(((ED0) this).A03);
        } else {
            C273418w.A0G(((C36264HLp) this).A03);
        }
        AbstractC165637oT.A12(C18P.A0H());
        if (jCurrentTimeMillis > C18N.A0B(C1CO.A08(), 36605714206105322L) * 1000) {
            if (z) {
                ED0 ed0 = (ED0) this;
                executorServiceA18 = ECH.A18(ed0.A02);
                runnableC35972H9s = new ED1(ed0);
            } else {
                C36264HLp c36264HLp = (C36264HLp) this;
                executorServiceA18 = ECH.A18(c36264HLp.A02);
                runnableC35972H9s = new RunnableC35972H9s(c36264HLp);
            }
            executorServiceA18.submit(runnableC35972H9s);
        }
    }
}
