package com.facebook.errorreporting.lacrima.detector.mobileconfig;

import com.facebook.errorreporting.lacrima.detector.mobileconfig.LightMobileConfigDetector;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.MobileConfigCanaryChangeListener;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import p000X.AbstractC19630oQ;
import p000X.AbstractC23000uN;
import p000X.C18960nH;
import p000X.C19700oY;
import p000X.C19740oc;
import p000X.C20050pB;
import p000X.C22370tF;
import p000X.EnumC20320pd;
import p000X.EnumC22360tE;
import p000X.InterfaceC21340rU;

/* loaded from: classes.dex */
public final class LightMobileConfigDetector implements InterfaceC21340rU {
    public String TAG;
    public C19740oc collectorManager;
    public String lastValue;
    public HybridData mHybridData;

    public static final /* synthetic */ void access$onUpdate(LightMobileConfigDetector lightMobileConfigDetector) {
        try {
            String allCanaryData = lightMobileConfigDetector.getAllCanaryData();
            if (allCanaryData == null) {
                AbstractC23000uN.A00().C3q("LightMCDetectorOnUpdate", null, null);
                C18960nH.A0F("MobileConfigDetector", "Unable to fetch data from getAllCanaryData().");
                return;
            }
            synchronized (lightMobileConfigDetector) {
                if (allCanaryData.length() != 0 && !allCanaryData.equals("[]") && !allCanaryData.equals(lightMobileConfigDetector.lastValue)) {
                    lightMobileConfigDetector.lastValue = allCanaryData;
                    C19700oY c19700oYA00 = C19700oY.A00();
                    c19700oYA00.A0A(AbstractC19630oQ.A7k, allCanaryData);
                    lightMobileConfigDetector.collectorManager.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, lightMobileConfigDetector);
                    lightMobileConfigDetector.collectorManager.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, lightMobileConfigDetector);
                }
            }
        } catch (Throwable th) {
            AbstractC23000uN.A02("MobileConfigDetector", "Light Mobile Config canary retrieval failed.", th).C3q("LightMCCanaryFetch", th, null);
        }
    }

    private final native String getAllCanaryData();

    private final native HybridData initHybrid();

    private final native String setUpdateListener(MobileConfigCanaryChangeListener mobileConfigCanaryChangeListener);

    @Override // p000X.InterfaceC21340rU
    public void start() {
        try {
            C20050pB.loadLibrary("lacrimamobileconfig-jni");
            this.mHybridData = initHybrid();
            String updateListener = setUpdateListener(new MobileConfigCanaryChangeListener() { // from class: X.0u4
                @Override // com.facebook.mobileconfig.MobileConfigCanaryChangeListener
                public final void onConfigChanged() {
                    LightMobileConfigDetector.access$onUpdate(this.A00);
                }
            });
            if (updateListener == null) {
                AbstractC23000uN.A00().C3q("LightMCDetectorInstallListener", null, null);
                C18960nH.A0F("MobileConfigDetector", "Unable to fetch data from setUpdateListener().");
                return;
            }
            synchronized (this) {
                if (updateListener.length() != 0 && !updateListener.equals("[]")) {
                    this.lastValue = updateListener;
                    C19700oY c19700oYA00 = C19700oY.A00();
                    c19700oYA00.A0A(AbstractC19630oQ.A7k, updateListener);
                    this.collectorManager.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, this);
                    this.collectorManager.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
                }
            }
        } catch (UnsatisfiedLinkError e) {
            AbstractC23000uN.A00().C3q("MobileConfigDetectorLoader", e, null);
            C18960nH.A0R("MobileConfigDetector", e, "Unable to load liblacrimamobileconfig-jni.");
        }
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0I;
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
