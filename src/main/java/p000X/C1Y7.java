package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.plugins.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Y7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Y7 {
    public MsysPresenceUpdateImplementation A00;
    public Object A01;
    public final Context A03;
    public final FbUserSession A04;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C1Y7(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A04 = fbUserSession;
    }

    public static boolean A00(C1Y7 c1y7) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c1y7.A01 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1y7.A02;
            c1ye.A02("messaging.presence.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation");
            try {
                try {
                    Boolean boolBZU = c1y7.A05.BZU("com.facebook.messaging.presence.plugins.msyswritepath.MsysWritePathKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C3AE.A00;
                        if (i2 != i || (bool = C3AE.A01) == null) {
                            if (C3AE.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.presence.msyswritepath.MsysWritePathKillSwitch");
                                try {
                                    try {
                                        C272118f.A01(66959);
                                        C3AE.A01 = C18P.A0b(C1CO.A0A(C1BN.A00()), 36315262747813475L);
                                        C3AE.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C3AE.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c1y7.A03;
                        FbUserSession fbUserSession = c1y7.A04;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MsysPresenceUpdateImplementation msysPresenceUpdateImplementation = new MsysPresenceUpdateImplementation();
                        msysPresenceUpdateImplementation.A00 = context;
                        msysPresenceUpdateImplementation.A01 = fbUserSession;
                        msysPresenceUpdateImplementation.A02 = C273518x.A00(67398);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c1y7.A00 = msysPresenceUpdateImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1y7.A01 = obj;
                } catch (Exception e2) {
                    c1y7.A01 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1y7.A01 != C1Y5.A03;
    }
}
