package p000X;

import java.util.concurrent.RejectedExecutionException;

/* renamed from: X.1RC */
/* loaded from: classes2.dex */
public final class C1RC extends AbstractC63222tY {
    public AbstractC63312ti A00;

    @Override // p000X.AbstractC63222tY
    public void A04() {
        AbstractC63312ti abstractC63312ti = this.A00;
        if (abstractC63312ti != null) {
            try {
                abstractC63312ti.listenerExecutor.execute(abstractC63312ti);
            } catch (RejectedExecutionException e) {
                abstractC63312ti.this$0.setException(e);
            }
        }
    }

    @Override // p000X.AbstractC63222tY
    public void A05(Integer reason) {
        super.A00 = null;
        if (reason == C0RG.A00) {
            this.A00 = null;
        }
    }

    @Override // p000X.AbstractC62992t9
    public void interruptTask() {
        AbstractC63312ti abstractC63312ti = this.A00;
        if (abstractC63312ti != null) {
            abstractC63312ti.A03();
        }
    }
}
