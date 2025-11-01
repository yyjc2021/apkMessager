package p000X;

import com.facebook.device.resourcemonitor.ResourceMonitor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Gdh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34689Gdh implements InterfaceC162027i4 {

    /* renamed from: $t */
    public final int f1824$t;
    public final Object A00;

    public C34689Gdh(Object obj, int i) {
        this.f1824$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162027i4
    public final void CRj(boolean z) {
        ScheduledFuture<?> scheduledFutureSchedule;
        switch (this.f1824$t) {
            case 0:
                C97064gc c97064gc = (C97064gc) this.A00;
                String str = C97064gc.A07;
                if (!z) {
                    c97064gc.A05 = C18P.A0D(c97064gc.A04);
                }
                c97064gc.A01.Cus(z ? C97064gc.A06 : C97064gc.A07);
                return;
            case 1:
                ResourceMonitor resourceMonitor = (ResourceMonitor) this.A00;
                resourceMonitor.A02 = z;
                if (z) {
                    ResourceMonitor.A00(resourceMonitor);
                    return;
                }
                C1BN.A0B();
                synchronized (resourceMonitor) {
                    ScheduledFuture scheduledFuture = resourceMonitor.A00;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        resourceMonitor.A00 = null;
                    }
                }
                return;
            default:
                C97014gX c97014gX = (C97014gX) this.A00;
                if (z) {
                    ScheduledFuture scheduledFuture2 = c97014gX.A01;
                    if (scheduledFuture2 == null) {
                        return;
                    }
                    scheduledFuture2.cancel(false);
                    scheduledFutureSchedule = null;
                } else if (c97014gX.A01 != null) {
                    return;
                } else {
                    scheduledFutureSchedule = c97014gX.A0E.schedule(c97014gX.A0D, 15000L, TimeUnit.MILLISECONDS);
                }
                c97014gX.A01 = scheduledFutureSchedule;
                return;
        }
    }
}
