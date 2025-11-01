package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC182498iN {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.interop.core.InteropKillSwitch");
            try {
                try {
                    C272118f.A01(99183);
                    Context contextA00 = FbInjector.A00();
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    A01 = Boolean.valueOf(C182508iO.A00(C1BN.A06(interfaceC90234Iy)));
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
