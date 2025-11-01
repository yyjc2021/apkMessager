package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.pushnotifications.plugins.armadilloprefetch.impl.ArmadilloPrefetchMediaPreviewImplementation;
import com.facebook.messaging.msys.pushnotifications.plugins.defaultarmadillonotification.client.DefaultArmadilloNotificationClientImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.47f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C878447f {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public ArmadilloPrefetchMediaPreviewImplementation A03;
    public DefaultArmadilloNotificationClientImplementation A04;
    public C1YE A05;
    public Object A06;
    public Object A07;

    public static boolean A00(C878447f c878447f) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c878447f.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c878447f.A05;
            c1ye.A02("messaging.msys.pushnotifications.armadilloprefetch.impl.ArmadilloPrefetchMediaPreviewImplementation");
            try {
                try {
                    C4H2 c4h2 = c878447f.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.msys.pushnotifications.plugins.armadilloprefetch.MsysPushnotificationsArmadilloprefetchKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = C4IZ.A00;
                        if (i2 != i || (bool = C4IZ.A01) == null) {
                            if (C4IZ.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.msys.pushnotifications.armadilloprefetch.MsysPushnotificationsArmadilloprefetchKillSwitch");
                                try {
                                    try {
                                        C4IZ.A01 = true;
                                        C4IZ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C4IZ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c878447f.A00;
                        C24750yX.A0G(context, 1);
                        ArmadilloPrefetchMediaPreviewImplementation armadilloPrefetchMediaPreviewImplementation = new ArmadilloPrefetchMediaPreviewImplementation();
                        armadilloPrefetchMediaPreviewImplementation.A00 = C273318u.A01(context, 99702);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c878447f.A03 = armadilloPrefetchMediaPreviewImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c878447f.A06 = obj;
                } catch (Exception e2) {
                    c878447f.A06 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c878447f.A06 != C1Y5.A03;
    }

    public static boolean A01(C878447f c878447f) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c878447f.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c878447f.A05;
            c1ye.A02("messaging.msys.pushnotifications.defaultarmadillonotification.client.DefaultArmadilloNotificationClientImplementation");
            try {
                try {
                    C4H2 c4h2 = c878447f.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.msys.pushnotifications.plugins.defaultarmadillonotification.MsysPushnotificationsDefaultarmadillonotificationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC89064Dh.A00;
                        if (i2 != i || (bool = AbstractC89064Dh.A01) == null) {
                            if (AbstractC89064Dh.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.msys.pushnotifications.defaultarmadillonotification.MsysPushnotificationsDefaultarmadillonotificationKillSwitch");
                                try {
                                    try {
                                        AbstractC89064Dh.A01 = true;
                                        AbstractC89064Dh.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC89064Dh.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c878447f.A01;
                        Context context = c878447f.A00;
                        C24750yX.A0H(fbUserSession, 1, context);
                        DefaultArmadilloNotificationClientImplementation defaultArmadilloNotificationClientImplementation = new DefaultArmadilloNotificationClientImplementation();
                        defaultArmadilloNotificationClientImplementation.A00 = fbUserSession;
                        defaultArmadilloNotificationClientImplementation.A01 = C273318u.A01(context, 66317);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c878447f.A04 = defaultArmadilloNotificationClientImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c878447f.A07 = obj;
                } catch (Exception e2) {
                    c878447f.A07 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c878447f.A07 != C1Y5.A03;
    }
}
