package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2hY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57342hY {
    public SecureMessageOverWAPushNotificationHandlerImplementation A00;
    public Object A01;
    public final Context A03;
    public final FbUserSession A04;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C57342hY(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A04 = fbUserSession;
    }

    public static boolean A00(C57342hY c57342hY) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c57342hY.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c57342hY.A02;
            c1ye.A02("messaging.tincan.tincanoverwamsys.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation");
            try {
                try {
                    Boolean boolBZU = c57342hY.A05.BZU("com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57352hZ.A00;
                        if (i2 != i || (bool = AbstractC57352hZ.A01) == null) {
                            if (AbstractC57352hZ.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.tincan.tincanoverwamsys.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerKillSwitch");
                                try {
                                    try {
                                        AbstractC57352hZ.A01 = Boolean.valueOf(((C30341Nf) AbstractC272018e.A05(67523)).A0E());
                                        AbstractC57352hZ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57352hZ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c57342hY.A00 = new SecureMessageOverWAPushNotificationHandlerImplementation(c57342hY.A04, c57342hY.A03);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c57342hY.A01 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c57342hY.A01 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c57342hY.A01 != C1Y5.A03;
    }
}
