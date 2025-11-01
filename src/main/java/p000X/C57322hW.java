package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2hW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57322hW {
    public final C57332hX A00;

    public C57322hW(C57332hX c57332hX) {
        this.A00 = c57332hX;
    }

    public static C57322hW A00(Context context, FbUserSession fbUserSession) {
        return new C57322hW((C57332hX) C1Y5.A00("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_pushnotificationhandler_SecureMessageOverWAPushNotificationHandlerInterfaceSpec", "All", new Object[]{context, fbUserSession}));
    }

    public void A01(Integer num, String str, HashMap map) {
        C57342hY c57342hY = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c57342hY.A02;
        c1ye.A05("messaging.tincan.tincanoverwamsys.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerInterfaceSpec", "handlePushNotificationWithWorkManager");
        try {
            if (C57342hY.A00(c57342hY)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.tincan.tincanoverwamsys.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation", "handlePushNotificationWithWorkManager");
                try {
                    try {
                        SecureMessageOverWAPushNotificationHandlerImplementation secureMessageOverWAPushNotificationHandlerImplementation = c57342hY.A00;
                        C24750yX.A0G(str, 1);
                        SecureMessageOverWAPushNotificationHandlerImplementation.A01(secureMessageOverWAPushNotificationHandlerImplementation, map);
                        long jA0B = C18N.A0B(C1CO.A03(), 72623898361005559L) * 1000;
                        L9D l9d = new L9D(map, secureMessageOverWAPushNotificationHandlerImplementation, num, str, 10);
                        if (jA0B <= 0) {
                            l9d.invoke();
                        } else {
                            AnonymousClass001.A09().postDelayed(new RunnableC72903Wq(l9d), jA0B);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A02(HashMap map) {
        String str;
        C57342hY c57342hY = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c57342hY.A02;
        c1ye.A05("messaging.tincan.tincanoverwamsys.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerInterfaceSpec", "handlePushNotificationWithConfigs");
        try {
            if (C57342hY.A00(c57342hY)) {
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.tincan.tincanoverwamsys.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation", "handlePushNotificationWithConfigs");
                    try {
                        SecureMessageOverWAPushNotificationHandlerImplementation secureMessageOverWAPushNotificationHandlerImplementation = c57342hY.A00;
                        FbUserSession fbUserSession = secureMessageOverWAPushNotificationHandlerImplementation.A01;
                        ((C1X1) AbstractC29061Hl.A06(fbUserSession, 66711)).A00();
                        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65548);
                        if (map == null || (str = (String) map.get("wa_push_id")) == null) {
                            str = "";
                        }
                        SecureMessageOverWAPushNotificationHandlerImplementation.A01(secureMessageOverWAPushNotificationHandlerImplementation, map);
                        long jA0B = C18N.A0B(C1CO.A03(), 72623898361005559L) * 1000;
                        L9D l9d = new L9D(map, secureMessageOverWAPushNotificationHandlerImplementation, c273418wA02, str, 9);
                        if (jA0B <= 0) {
                            l9d.invoke();
                        } else {
                            AnonymousClass001.A09().postDelayed(new RunnableC72903Wq(l9d), jA0B);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
