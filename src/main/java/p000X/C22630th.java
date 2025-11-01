package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;

/* renamed from: X.0th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22630th implements InterfaceC21340rU {
    public C19740oc A00;
    public C21660s1 A01;

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0A;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        C21660s1 c21660s1 = this.A01;
        if (c21660s1 != null) {
            C19440o4 c19440o4 = c21660s1.A02;
            this.A00.A09(C19700oY.A00(), EnumC20320pd.CRITICAL_REPORT, this);
            synchronized (c19440o4.A0A) {
                c19440o4.A07 = this;
            }
        }
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
