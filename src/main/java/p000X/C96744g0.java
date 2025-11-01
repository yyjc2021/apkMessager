package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.ColdStartAwareClassLoader;

/* renamed from: X.4g0 */
/* loaded from: classes4.dex */
public final class C96744g0 {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(final FbUserSession fbUserSession, final InterfaceC163497kY interfaceC163497kY, final C96744g0 c96744g0, final boolean z) {
        Context context = c96744g0.A00;
        C24750yX.A0B(context);
        C16390h0 c16390h0A01 = C16320gt.A01(context);
        ((InterfaceC88614Az) C273418w.A0D(c96744g0.A02)).DDo(c16390h0A01.A5W ? C0RG.A01 : C0RG.A00, C0RG.A01, new Runnable() { // from class: X.4g2
            public static final String __redex_internal_original_name = "FbAppLowPriorityInitializerInternal$scheduleLowPriorityInitOnWorkerThread$1";

            /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() throws Throwable {
                int iBj3;
                int i;
                int i2;
                if (!z) {
                    C96744g0 c96744g02 = c96744g0;
                    FbUserSession fbUserSession2 = fbUserSession;
                    InterfaceC163497kY interfaceC163497kY2 = interfaceC163497kY;
                    long jA01 = C273418w.A01(c96744g02.A04);
                    iBj3 = interfaceC163497kY2.Bj3();
                    while (i < iBj3) {
                    }
                    return;
                }
                C96744g0 c96744g03 = c96744g0;
                C02M.A05("onColdStartDone", 108919103);
                try {
                    ((InterfaceC17260k2) C273418w.A0D(c96744g03.A03)).Bw6(c96744g03.A00);
                    for (ClassLoader classLoader = C96744g0.class.getClassLoader(); classLoader != null; classLoader = classLoader.getParent()) {
                        if (classLoader instanceof ColdStartAwareClassLoader) {
                            ((ColdStartAwareClassLoader) classLoader).onColdstartDone();
                        }
                    }
                    C02M.A00(718438842);
                    C96744g0 c96744g022 = c96744g0;
                    FbUserSession fbUserSession22 = fbUserSession;
                    InterfaceC163497kY interfaceC163497kY22 = interfaceC163497kY;
                    long jA012 = C273418w.A01(c96744g022.A04);
                    iBj3 = interfaceC163497kY22.Bj3();
                    for (i = 0; i < iBj3; i++) {
                        C45X c45xBlS = interfaceC163497kY22.BlS();
                        if (c45xBlS != null) {
                            String strBEC = c45xBlS.BEC();
                            C02M.A07("LowPriINeedInit_%s", strBEC, 475060929);
                            try {
                                c45xBlS.init();
                                C02M.A00(1460806040);
                                if (C273418w.A01(c96744g022.A04) - jA012 > 5) {
                                    C96744g0.A00(fbUserSession22, interfaceC163497kY22, c96744g022, false);
                                    return;
                                }
                            } catch (Throwable th) {
                                try {
                                    C18960nH.A0K("FbAppLowPriorityInitializerInternal", "Exception in LowPriINeedInit %s", th, strBEC);
                                    C96744g0.A00(fbUserSession22, interfaceC163497kY22, c96744g022, false);
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i2 = -759313864;
                                }
                            }
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    i2 = 100302026;
                }
                C02M.A00(i2);
                throw th;
            }
        }, "FbAppInitializer-LowPriWorkerThread:");
    }
}
