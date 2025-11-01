package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.G1r */
/* loaded from: classes7.dex */
public final class C34046G1r {
    public C4H2 A00;
    public C1YE A01;
    public Object A02;

    public static boolean A00(C34046G1r c34046G1r) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c34046G1r.A02 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34046G1r.A01;
            c1ye.A02("messaging.highlightstab.activenow.lifecycle.observer.ActiveNowObserverImplementation");
            try {
                try {
                    C4H2 c4h2 = c34046G1r.A00;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.highlightstab.activenow.plugins.lifecycle.HighlightstabActivenowLifecycleKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FRP.A00;
                        if (i2 != i || (bool = FRP.A01) == null) {
                            if (FRP.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.highlightstab.activenow.lifecycle.HighlightstabActivenowLifecycleKillSwitch");
                                try {
                                    try {
                                        FRP.A01 = true;
                                        FRP.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = FRP.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    c34046G1r.A02 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e2) {
                    c34046G1r.A02 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34046G1r.A02 != C1Y5.A03;
    }
}
