package p000X;

import com.facebook.rsys.state.gen.State;

/* renamed from: X.KTx */
/* loaded from: classes8.dex */
public final class RunnableC42997KTx implements Runnable {
    public static final String __redex_internal_original_name = "MetaAiScreenshotContextManager$captureRunnable$1";
    public final /* synthetic */ C41889JrA A00;

    public RunnableC42997KTx(C41889JrA c41889JrA) {
        this.A00 = c41889JrA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        State state;
        C41889JrA c41889JrA = this.A00;
        C41889JrA c41889JrA2 = C41889JrA.A0C;
        AbstractC186988qx abstractC186988qx = HTN.A00(AbstractC79973nY.A02(c41889JrA.A04)).A00;
        if (abstractC186988qx != null && (state = (State) AbstractC186988qx.A04(State.CONVERTER, abstractC186988qx)) != null) {
            int i = state.callState;
            if (Integer.valueOf(i) != null && (i == 3 || i == 4)) {
                c41889JrA.A01();
                return;
            }
        }
        c41889JrA.A07.postDelayed(c41889JrA.A09, 1000L);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        C43334Kdb.A04(c41889JrA, AbstractC42831uN.A02(AbstractC42631u1.A00), 20);
    }
}
