package p000X;

import androidx.work.impl.WorkerWrapper;

/* loaded from: classes9.dex */
public final class O9s implements Runnable {
    public static final String __redex_internal_original_name = "SystemForegroundDispatcher$1";
    public final /* synthetic */ C48922NdO A00;
    public final /* synthetic */ String A01;

    public O9s(final C48922NdO this$0, final String val$workSpecId) {
        this.A00 = this$0;
        this.A01 = val$workSpecId;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48922NdO c48922NdO = this.A00;
        C102684qn c102684qn = c48922NdO.A01.A03;
        String str = this.A01;
        synchronized (c102684qn.A09) {
            WorkerWrapper workerWrapper = (WorkerWrapper) c102684qn.A05.get(str);
            if (workerWrapper == null && (workerWrapper = (WorkerWrapper) c102684qn.A04.get(str)) == null) {
                return;
            }
            C101824pG c101824pG = workerWrapper.A04;
            if (!C24750yX.areEqual(C101884pM.A09, c101824pG.A0B)) {
                synchronized (c48922NdO.A06) {
                    c48922NdO.A09.put(AbstractC103664t0.A00(c101824pG), c101824pG);
                    c48922NdO.A08.put(AbstractC103664t0.A00(c101824pG), C5KO.A00(c48922NdO, c48922NdO.A02, c101824pG, ((C102044pc) c48922NdO.A05).A03));
                }
            }
        }
    }
}
