package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.92e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1918792e {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public C1YE A04;
    public HeraMessengerPluginImplementation A05;
    public Object A06;

    public static boolean A00(C1918792e c1918792e) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c1918792e.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918792e.A04;
            c1ye.A02("messaging.wearable.hera.impl.HeraMessengerPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = c1918792e.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wearable.plugins.hera.WearableHeraKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199239b9.A00;
                        if (i2 != i || (bool = AbstractC199239b9.A01) == null) {
                            if (AbstractC199239b9.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.wearable.hera.WearableHeraKillSwitch");
                                try {
                                    try {
                                        AbstractC199239b9.A01 = true;
                                        AbstractC199239b9.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC199239b9.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        c1918792e.A05 = new HeraMessengerPluginImplementation(c1918792e.A02, c1918792e.A01);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918792e.A06 = obj;
                } catch (Exception e2) {
                    c1918792e.A06 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918792e.A06 != C1Y5.A03;
    }
}
