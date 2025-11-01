package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1eK, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1eK {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.nativepagereply.privatereplytab.PrivateReplyTabKillSwitch");
            try {
                try {
                    if (FbInjector.A02 == null) {
                        FbInjector.A00();
                    }
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    A01 = Boolean.valueOf(((C34611eL) AbstractC272018e.A05(68103)).A00(C1BN.A06(interfaceC90234Iy)));
                    A00 = i;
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
