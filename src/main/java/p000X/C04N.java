package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;

/* renamed from: X.04N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04N implements InterfaceC21340rU, InterfaceC09170Jg {
    public static C04N A02;
    public static InterfaceC24090wu A03;
    public final C19740oc A00;
    public final C04O[] A01 = new C04O[3];

    private void A00() {
        C19700oY c19700oY = new C19700oY(null);
        C04O[] c04oArr = this.A01;
        if (c04oArr[0] != null) {
            C19700oY.A02(AbstractC19630oQ.A0m, c19700oY, r0.ordinal());
        }
        if (c04oArr[1] != null) {
            C19700oY.A02(AbstractC19630oQ.A1w, c19700oY, r0.ordinal());
        }
        if (c04oArr[2] != null) {
            C19700oY.A02(AbstractC19630oQ.A3J, c19700oY, r0.ordinal());
        }
        C19740oc c19740oc = this.A00;
        c19740oc.A09(c19700oY, EnumC20320pd.CRITICAL_REPORT, this);
        c19740oc.A09(c19700oY, EnumC20320pd.LARGE_REPORT, this);
    }

    @Override // p000X.InterfaceC09840My
    public void BoP(C04O c04o) {
        this.A01[0] = c04o;
        A00();
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        this.A01[1] = c04o;
        A00();
    }

    @Override // p000X.C0KZ
    public void CZ6(C04O c04o) {
        this.A01[2] = c04o;
        A00();
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0J;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        synchronized (C04N.class) {
            InterfaceC24090wu interfaceC24090wu = A03;
            if (interfaceC24090wu != null) {
                interfaceC24090wu.A6J(this);
            } else {
                A02 = this;
            }
        }
    }

    public C04N(C19740oc c19740oc) {
        this.A00 = c19740oc;
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
