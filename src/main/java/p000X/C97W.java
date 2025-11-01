package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.97W, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C97W {
    public static int A00 = -1;
    public static Boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.nativepagereply.adscontextprovider.AdsContextProviderKillSwitch");
            try {
                try {
                    C2AO c2ao = (C2AO) C272118f.A01(66068);
                    C1BN.A09();
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    if (c2ao.A09()) {
                        boolean z = C18N.A1X(interfaceC90164IoA08, 36325746762930929L);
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
