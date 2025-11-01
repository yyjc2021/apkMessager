package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;

/* renamed from: X.0Nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10030Nx implements InterfaceC21340rU {
    public C19740oc A00;

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A01;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        C19700oY c19700oYA00 = C19700oY.A00();
        C19740oc c19740oc = this.A00;
        AnonymousClass001.A17(c19700oYA00, c19740oc, this);
        EnumC20320pd enumC20320pd = EnumC20320pd.LARGE_REPORT;
        c19740oc.A0E(enumC20320pd, this);
        c19740oc.A08(c19700oYA00, enumC20320pd, this);
        c19740oc.A0D(enumC20320pd, this);
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
