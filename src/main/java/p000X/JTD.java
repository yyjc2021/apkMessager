package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.plugins.fbhomebase.impl.MontageFbHomebaseLauncherImpl;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JTD {
    public FbUserSession A00;
    public C4H2 A01;
    public MontageFbHomebaseLauncherImpl A02;
    public C1YE A03;
    public Object A04;

    public static boolean A00(JTD jtd) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (jtd.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = jtd.A03;
            c1ye.A02(AbstractC93724aA.A00(175));
            try {
                try {
                    C4H2 c4h2 = jtd.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.montage.composer.plugins.fbhomebase.MontageFbHomebaseKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = J1X.A00;
                        if (i2 != i || (bool = J1X.A01) == null) {
                            if (J1X.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.montage.composer.fbhomebase.MontageFbHomebaseKillSwitch");
                                try {
                                    try {
                                        J1X.A01 = Boolean.valueOf(C18N.A1V(C1DO.A0A, C1CO.A08(), 2342157790927856440L));
                                        J1X.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = J1X.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = jtd.A00;
                        C24750yX.A0G(fbUserSession, 1);
                        MontageFbHomebaseLauncherImpl montageFbHomebaseLauncherImpl = new MontageFbHomebaseLauncherImpl();
                        montageFbHomebaseLauncherImpl.A00 = fbUserSession;
                        montageFbHomebaseLauncherImpl.A01 = C273318u.A00(114878);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        jtd.A02 = montageFbHomebaseLauncherImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    jtd.A04 = obj;
                } catch (Exception e2) {
                    jtd.A04 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return jtd.A04 != C1Y5.A03;
    }
}
