package p000X;

import android.os.SystemClock;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0tZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22550tZ implements InterfaceC21340rU {
    public long A00;
    public C19740oc A01;
    public volatile Runnable A02;
    public volatile ScheduledFuture A03;
    public volatile boolean A04;

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A09;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        final ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.A02 = new Runnable() { // from class: X.0tX
            public static final String __redex_internal_original_name = "CustomDataDetector$start$1";

            @Override // java.lang.Runnable
            public final void run() {
                C22550tZ c22550tZ = this.A00;
                c22550tZ.A00 = SystemClock.uptimeMillis();
                c22550tZ.A04 = false;
                c22550tZ.A01.A09(new C19700oY(null), EnumC20320pd.LARGE_REPORT, c22550tZ);
                c22550tZ.A03 = null;
                if (c22550tZ.A04) {
                    c22550tZ.A03 = scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(c22550tZ.A02, 2000L, TimeUnit.MILLISECONDS);
                }
            }
        };
        C20100pG.A00().A00 = new C22540tY(this, scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        this.A00 = SystemClock.uptimeMillis();
        this.A04 = false;
        this.A01.A09(C19700oY.A00(), EnumC20320pd.LARGE_REPORT, this);
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
