package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.52s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1074152s {
    public Object A00;
    public final C4H2 A02 = C1Y9.A02;
    public final C1YE A01 = C1YE.A01;

    public static boolean A00(C1074152s c1074152s) {
        boolean zBooleanValue;
        Boolean bool;
        if (c1074152s.A00 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1074152s.A01;
            c1ye.A02("messaging.stella.productionincomingmessage.stella.StellaImplementation");
            try {
                try {
                    Boolean boolBZU = c1074152s.A02.BZU("com.facebook.messaging.stella.plugins.productionincomingmessage.StellaProductionincomingmessageKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC155557Oc.A00;
                        if (i2 != i || (bool = AbstractC155557Oc.A01) == null) {
                            if (AbstractC155557Oc.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.stella.productionincomingmessage.StellaProductionincomingmessageKillSwitch");
                                try {
                                    try {
                                        AbstractC155557Oc.A01 = true;
                                        AbstractC155557Oc.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC155557Oc.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    c1074152s.A00 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e2) {
                    c1074152s.A00 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1074152s.A00 != C1Y5.A03;
    }
}
