package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC180288do {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.magicwords.consumption.MagicWordsConsumptionKillSwitch");
            try {
                try {
                    C272118f.A01(67916);
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315099539449271L)) {
                        boolean z = ((C1YA) C272118f.A01(67656)).A00() ? false : true;
                        A01 = Boolean.valueOf(z);
                        A00 = i;
                    } else {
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
