package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider;
import com.facebook.messaging.metab.plugins.unseencount.MeTabSettingUnseenCountProvider;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124275tB {
    public SecurityAlertsUnseenCountProvider A00;
    public MeTabSettingUnseenCountProvider A01;
    public Object A02;
    public Object A03;
    public final Context A05;
    public final FbUserSession A06;
    public final InterfaceC162487io A08;
    public final C4H2 A07 = C1Y9.A02;
    public final C1YE A04 = C1YE.A01;

    public C124275tB(Context context, FbUserSession fbUserSession, InterfaceC162487io interfaceC162487io) {
        this.A05 = context;
        this.A08 = interfaceC162487io;
        this.A06 = fbUserSession;
    }

    public static boolean A00(C124275tB c124275tB) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c124275tB.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c124275tB.A04;
            c1ye.A02("messaging.advancedcrypto.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider");
            try {
                try {
                    Boolean boolBZU = c124275tB.A07.BZU("com.facebook.messaging.advancedcrypto.plugins.core.AdvancedcryptoCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC124295tE.A00 != i || (bool = AbstractC124295tE.A01) == null) ? AbstractC124295tE.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c124275tB.A00 = new SecurityAlertsUnseenCountProvider(c124275tB.A06, c124275tB.A08);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c124275tB.A02 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c124275tB.A02 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c124275tB.A02 != C1Y5.A03;
    }

    public static boolean A01(C124275tB c124275tB) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c124275tB.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c124275tB.A04;
            c1ye.A02("messaging.metab.unseencount.MeTabSettingUnseenCountProvider");
            try {
                try {
                    Boolean boolBZU = c124275tB.A07.BZU("com.facebook.messaging.metab.plugins.MetabKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC124285tC.A00;
                        if (i2 != i || (bool = AbstractC124285tC.A01) == null) {
                            if (AbstractC124285tC.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.metab.MetabKillSwitch");
                                try {
                                    try {
                                        AbstractC124285tC.A01 = true;
                                        AbstractC124285tC.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC124285tC.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c124275tB.A01 = new MeTabSettingUnseenCountProvider(c124275tB.A05, c124275tB.A06, c124275tB.A08);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c124275tB.A03 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c124275tB.A03 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c124275tB.A03 != C1Y5.A03;
    }
}
