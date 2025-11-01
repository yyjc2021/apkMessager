package p000X;

import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;

/* loaded from: classes9.dex */
public final class OAG implements Runnable {
    public static final String __redex_internal_original_name = "BrowserAutoRetryController$1";
    public final /* synthetic */ MTL A00;
    public final /* synthetic */ LVK A01;

    public OAG(MTL mtl, LVK lvk) {
        this.A00 = mtl;
        this.A01 = lvk;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A08();
        MTL mtl = this.A00;
        int i = mtl.A01;
        mtl.A00 += i == 0 ? ProcessErrorMonitorANRDetector.START_DELAY_MS : 2000;
        mtl.A01 = i + 1;
    }
}
