package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class DP8 implements U9Z {

    /* renamed from: $t */
    public final int f1265$t;
    public final Object A00;

    public DP8(Object obj, int i) {
        this.f1265$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U9Z
    public void onFailure(Throwable th) {
        Executor executorA0E;
        Runnable runnableC28746Dg7;
        switch (this.f1265$t) {
            case 0:
                return;
            case 1:
                C24750yX.A0G(th, 0);
                C27854DAh c27854DAh = (C27854DAh) this.A00;
                executorA0E = C273418w.A0E(c27854DAh.A0A);
                runnableC28746Dg7 = new RunnableC28746Dg7(c27854DAh, th);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                C27854DAh c27854DAh2 = (C27854DAh) this.A00;
                executorA0E = C273418w.A0E(c27854DAh2.A0A);
                runnableC28746Dg7 = new RunnableC28747Dg8(c27854DAh2, th);
                break;
            default:
                C24750yX.A0G(th, 0);
                C27854DAh c27854DAh3 = (C27854DAh) this.A00;
                executorA0E = C273418w.A0E(c27854DAh3.A0A);
                runnableC28746Dg7 = new RunnableC28748Dg9(c27854DAh3, th);
                break;
        }
        executorA0E.execute(runnableC28746Dg7);
    }

    @Override // p000X.U9Z
    public void onSuccess() {
        Executor executorA0E;
        Runnable de2;
        switch (this.f1265$t) {
            case 0:
                return;
            case 1:
                C27854DAh c27854DAh = (C27854DAh) this.A00;
                executorA0E = C273418w.A0E(c27854DAh.A0A);
                de2 = new De1(c27854DAh);
                break;
            case 2:
                C27854DAh c27854DAh2 = (C27854DAh) this.A00;
                executorA0E = C273418w.A0E(c27854DAh2.A0A);
                de2 = new De2(c27854DAh2);
                break;
            default:
                C27854DAh c27854DAh3 = (C27854DAh) this.A00;
                executorA0E = C273418w.A0E(c27854DAh3.A0A);
                de2 = new De3(c27854DAh3);
                break;
        }
        executorA0E.execute(de2);
    }
}
