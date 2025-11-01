package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC179268bl {
    public static int A00 = -1;
    public static Boolean A01;

    public static void A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        boolean z;
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.aibot.remindersandsubscriptions.RemindersAndSubscriptionsKillSwitch");
            try {
                try {
                    C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    if (!c34781ei.A0x()) {
                        C272118f.A01(67830);
                        C24750yX.A0G(fbUserSessionA06, 0);
                        z = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36321636479157999L);
                    }
                    A01 = Boolean.valueOf(z);
                    A00 = i;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A01();
            }
        }
    }
}
