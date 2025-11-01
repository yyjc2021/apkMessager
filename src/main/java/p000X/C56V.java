package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.56V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C56V extends AbstractC89694Gi {
    public ListenableFuture A00;
    public ScheduledFuture A01;

    @Override // p000X.AbstractC62992t9
    public void afterDone() {
        maybePropagateCancellationTo(this.A00);
        ScheduledFuture scheduledFuture = this.A01;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.A00 = null;
        this.A01 = null;
    }

    @Override // p000X.AbstractC62992t9
    public String pendingToString() {
        ListenableFuture listenableFuture = this.A00;
        ScheduledFuture scheduledFuture = this.A01;
        if (listenableFuture == null) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(C18M.A00(1419));
        sbA0k.append(listenableFuture);
        String strA0e = AnonymousClass001.A0e("]", sbA0k);
        if (scheduledFuture == null) {
            return strA0e;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        return delay > 0 ? AbstractC10760Rg.A0v(strA0e, ", remaining delay=[", " ms]", delay) : strA0e;
    }
}
