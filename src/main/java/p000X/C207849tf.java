package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.9tf */
/* loaded from: classes5.dex */
public final class C207849tf {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C1YE A03;
    public Object A04;

    /* JADX WARN: Removed duplicated region for block: B:73:0x0052 A[Catch: Exception -> 0x0075, all -> 0x007b, TryCatch #3 {Exception -> 0x0075, blocks: (B:54:0x0012, B:56:0x0016, B:58:0x001c, B:74:0x0055, B:76:0x0069, B:77:0x006b, B:73:0x0052, B:59:0x0021, B:61:0x0027, B:63:0x002b, B:64:0x0030, B:70:0x0049, B:67:0x0036, B:69:0x0046, B:81:0x0071, B:82:0x0074), top: B:96:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C207849tf c207849tf) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c207849tf.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c207849tf.A03;
            c1ye.A02("messaging.rtc.incall.notification.content.videocalls.VideocallsNotificationContentPlugin");
            try {
                try {
                    C4H2 c4h2 = c207849tf.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.rtc.incall.plugins.notification.content.RtcIncallNotificationContentKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199189b4.A00;
                        if (i2 != i || (bool = AbstractC199189b4.A01) == null) {
                            if (AbstractC199189b4.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.rtc.incall.notification.content.RtcIncallNotificationContentKillSwitch");
                                try {
                                    try {
                                        AbstractC199189b4.A01 = true;
                                        AbstractC199189b4.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC199189b4.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c207849tf.A01;
                        C24750yX.A0G(fbUserSession, 1);
                        Object obj = ((C40611px) C1C7.A05(fbUserSession, 66479)).A0I() ? C1Y5.A02 : C1Y5.A03;
                        c207849tf.A04 = obj;
                    }
                } catch (Exception e2) {
                    c207849tf.A04 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c207849tf.A04 != C1Y5.A03;
    }
}
