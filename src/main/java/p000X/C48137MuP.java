package p000X;

import android.content.Context;
import com.facebook.messaging.rtc.plugins.launcher.mobile.impl.RtcLauncherFactoryImpl;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.MuP */
/* loaded from: classes9.dex */
public final class C48137MuP {
    public Context A00;
    public C4H2 A01;
    public C1YE A02;
    public RtcLauncherFactoryImpl A03;
    public Object A04;

    public static boolean A00(C48137MuP c48137MuP) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c48137MuP.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c48137MuP.A02;
            c1ye.A02("messaging.rtc.launcher.mobile.impl.RtcLauncherFactoryImpl");
            try {
                try {
                    C4H2 c4h2 = c48137MuP.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.rtc.plugins.launcher.mobile.RtcLauncherMobileKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46742MNw.A00;
                        if (i2 != i || (bool = AbstractC46742MNw.A01) == null) {
                            if (AbstractC46742MNw.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.rtc.launcher.mobile.RtcLauncherMobileKillSwitch");
                                try {
                                    try {
                                        AbstractC46742MNw.A01 = true;
                                        AbstractC46742MNw.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC46742MNw.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c48137MuP.A00;
                        C24750yX.A0G(context, 1);
                        RtcLauncherFactoryImpl rtcLauncherFactoryImpl = new RtcLauncherFactoryImpl();
                        rtcLauncherFactoryImpl.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c48137MuP.A03 = rtcLauncherFactoryImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c48137MuP.A04 = obj;
                } catch (Exception e2) {
                    c48137MuP.A04 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c48137MuP.A04 != C1Y5.A03;
    }
}
