package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.lang.Thread;

/* renamed from: X.03r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C059503r implements InterfaceC21340rU {
    public static C059503r A07;
    public final C19740oc A01;
    public final C059403q A02;
    public final C22020se A03;
    public final C0v3 A04;
    public final C24300xX A05;
    public final Object A06 = new Object();
    public int A00 = 1;

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0D;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        AbstractC23000uN.A00().CaA("JavascriptCrashDetector");
        A07 = this;
        if (C17000jT.A01() != null) {
            C17000jT.A03(new C271317w(this, 1), 100);
        } else {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: X.0to
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    C24750yX.A0G(th, 0);
                    C24750yX.A0G(thread, 0);
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
        }
    }

    public C059503r(C19740oc c19740oc, C059403q c059403q, C22020se c22020se, C0v3 c0v3, C24300xX c24300xX) {
        this.A04 = c0v3;
        this.A01 = c19740oc;
        this.A02 = c059403q;
        this.A05 = c24300xX;
        this.A03 = c22020se;
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
