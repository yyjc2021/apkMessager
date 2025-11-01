package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3vQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC84063vQ {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.nativepagereply.accountswitchhalfsheet.BusinessInboxAccountSwitchHalfSheetKillSwitch");
            try {
                try {
                    A01 = Boolean.valueOf(!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) ((C2AO) C272118f.A01(66068)).A00.get())).Ac4(18298927208537103L));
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
