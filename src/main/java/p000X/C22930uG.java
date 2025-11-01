package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;

/* renamed from: X.0uG */
/* loaded from: classes.dex */
public final class C22930uG implements InterfaceC21340rU, InterfaceC19400o0 {
    public final C19740oc A00;
    public final C22800u2 A01;

    @Override // p000X.InterfaceC19400o0
    public void Bw9(int i, boolean z) {
        ReportFieldString reportFieldString = AbstractC19630oQ.A5b;
        int i2 = BackgroundStartupDetector._coldStartMode;
        String str = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "not_spec" : "pro_fg" : "def_fg" : "pro_bg" : "def_bg" : XplatRemoteAsset.UNKNOWN;
        AbstractC20710qO abstractC20710qO = C20800qY.A00;
        EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
        abstractC20710qO.A02(reportFieldString, enumC20320pd, str);
        C19700oY c19700oYA00 = C19700oY.A00();
        C19740oc c19740oc = this.A00;
        c19740oc.A09(c19700oYA00, enumC20320pd, this);
        c19740oc.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
    }

    @Override // p000X.InterfaceC19400o0
    public void CA9(Boolean bool) {
        byte b;
        C22800u2 c22800u2 = this.A01;
        if (c22800u2 != null) {
            if (bool != null && bool.booleanValue()) {
                C22800u2.A00();
            }
            C20650qH c20650qH = c22800u2.A0C;
            if (c20650qH != null) {
                synchronized (c20650qH) {
                    if (bool != null) {
                        b = 2;
                        if (bool.booleanValue()) {
                            b = 1;
                        }
                    } else {
                        b = 0;
                    }
                    C20650qH.A02(c20650qH, C0RG.A0D, b);
                }
            }
        }
        ReportFieldString reportFieldString = AbstractC19630oQ.A6d;
        String string = bool == null ? XplatRemoteAsset.UNKNOWN : bool.toString();
        AbstractC20710qO abstractC20710qO = C20800qY.A00;
        EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
        abstractC20710qO.A02(reportFieldString, enumC20320pd, string);
        C19700oY c19700oYA00 = C19700oY.A00();
        C19740oc c19740oc = this.A00;
        c19740oc.A09(c19700oYA00, enumC20320pd, this);
        c19740oc.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A07;
    }

    public C22930uG(C19740oc c19740oc, C22800u2 c22800u2) {
        this.A00 = c19740oc;
        this.A01 = c22800u2;
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        BackgroundStartupDetector.setReliabilityListener(this);
    }
}
