package p000X;

import com.facebook.acra.criticaldata.CriticalAppData;
import com.facebook.acra.criticaldata.UserChangeListener;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;

/* renamed from: X.032, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass032 implements InterfaceC21340rU, UserChangeListener {
    public final C19740oc A00;

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0X;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        CriticalAppData.userChangeListener = this;
    }

    public AnonymousClass032(C19740oc c19740oc) {
        this.A00 = c19740oc;
    }

    @Override // com.facebook.acra.criticaldata.UserChangeListener
    public void userHasChanged() {
        C19700oY c19700oYA00 = C19700oY.A00();
        C19740oc c19740oc = this.A00;
        c19740oc.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, this);
        c19740oc.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
