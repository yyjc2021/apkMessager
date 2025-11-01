package p000X;

import com.facebook.locationsharing.core.models.Location;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.KWi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43060KWi implements Runnable {
    public static final String __redex_internal_original_name = "ShareLocationRequestHandler$8";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C38823Iad A01;
    public final /* synthetic */ SettableFuture A02;

    public RunnableC43060KWi(C38823Iad c38823Iad, SettableFuture settableFuture, long j) {
        this.A01 = c38823Iad;
        this.A02 = settableFuture;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        SettableFuture settableFuture = this.A02;
        if (settableFuture.isDone()) {
            return;
        }
        C38823Iad c38823Iad = this.A01;
        InterfaceC17960lN interfaceC17960lN = c38823Iad.A00;
        long jNow = interfaceC17960lN.now() - this.A00;
        Location locationA00 = c38823Iad.A03.A00("ShareLocationRequestHandler");
        if (locationA00 == null) {
            if (jNow < 10000) {
                ((ScheduledExecutorService) c38823Iad.A02.get()).schedule(this, 1000L, TimeUnit.MILLISECONDS);
                return;
            }
            locationA00 = new Location(AnonymousClass001.A0x(), 37.48412d, -122.14824d, 100, interfaceC17960lN.now() - 604800000);
        }
        settableFuture.set(locationA00);
    }
}
