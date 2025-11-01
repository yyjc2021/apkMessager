package p000X;

import com.facebook.mobileconfig.MobileConfigCanaryChangeListener;
import com.facebook.mobileconfig.MobileConfigCrashReportUtils;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.04Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04Z implements InterfaceC21340rU {
    public static C04Z A04;
    public String A00 = "";
    public final long A01;
    public final C19740oc A02;
    public final boolean A03;
    public static final Object A06 = new Object();
    public static final Object A05 = new Object();

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0L;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        synchronized (A06) {
            if (A04 != null) {
                return;
            }
            A04 = this;
            A00();
            if (this.A03) {
                ScheduledExecutorService scheduledExecutorService = C20570q8.A06;
                Runnable runnable = new Runnable() { // from class: X.0u6
                    public static final String __redex_internal_original_name = "MobileConfigDetector$2";

                    @Override // java.lang.Runnable
                    public void run() {
                        this.A00.A00();
                    }
                };
                long j = this.A01;
                scheduledExecutorService.scheduleWithFixedDelay(runnable, j, j, TimeUnit.MILLISECONDS);
                return;
            }
            try {
                MobileConfigCrashReportUtils.getInstance().setUpdateListener(new MobileConfigCanaryChangeListener() { // from class: X.04e
                    @Override // com.facebook.mobileconfig.MobileConfigCanaryChangeListener
                    public void onConfigChanged() {
                        this.A00.A00();
                    }
                });
            } catch (UnsatisfiedLinkError e) {
                AbstractC23000uN.A00().C3q("MobileConfigDetector", e, null);
                C18960nH.A0R("MobileConfigDetector", e, "Unable to add the MobileConfigCanaryChangeListener, Failed to create MobileConfigCrashReportUtils instance.");
            }
        }
    }

    public C04Z(C19740oc c19740oc, long j, boolean z) {
        this.A02 = c19740oc;
        this.A01 = j;
        this.A03 = z;
    }

    public void A00() {
        try {
            String serializedCanaryData = MobileConfigCrashReportUtils.getInstance().getSerializedCanaryData();
            synchronized (A05) {
                if ("[]".equals(serializedCanaryData) || serializedCanaryData.equals(this.A00)) {
                    return;
                }
                this.A00 = serializedCanaryData;
                C19700oY c19700oY = new C19700oY(null);
                c19700oY.A0A(AbstractC19630oQ.A7k, serializedCanaryData);
                C19740oc c19740oc = this.A02;
                c19740oc.A09(c19700oY, EnumC20320pd.CRITICAL_REPORT, this);
                c19740oc.A09(c19700oY, EnumC20320pd.LARGE_REPORT, this);
            }
        } catch (Throwable th) {
            AbstractC23000uN.A02("MobileConfigDetector", "Mobile config canary retrieval failed.", th).C3q("MCCanaryFetch", th, null);
        }
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
