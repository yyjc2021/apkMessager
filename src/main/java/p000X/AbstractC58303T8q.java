package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.T8q, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58303T8q {
    public static int A00 = -1;
    public static Boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.friending.threadsettings.ThreadsettingsKillSwitch");
            try {
                try {
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
                    C272118f.A01(66944);
                    FbUserSession fbUserSession = C19p.A07;
                    if (!C18N.A1X(C1CO.A0A(C1BN.A06(interfaceC90234Iy)), 36321408848119335L)) {
                        boolean z = C18N.A1X(C1CO.A03(), 72342182866067829L);
                        A01 = Boolean.valueOf(z);
                        A00 = i;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A01();
            }
        }
        return A01.booleanValue();
    }
}
