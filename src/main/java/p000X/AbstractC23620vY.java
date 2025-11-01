package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.facebook.systrace.TraceDirect;
import java.io.File;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: X.0vY */
/* loaded from: classes.dex */
public abstract class AbstractC23620vY {
    public static C20150pL A00 = new C20150pL();
    public static C03X A01;
    public static volatile long A02;

    static {
        A02(false, false);
        if (Build.VERSION.SDK_INT < 30) {
            Runnable runnable = new Runnable() { // from class: X.0xh
                public static final String __redex_internal_original_name = "TraceConfig$1";

                @Override // java.lang.Runnable
                public void run() {
                    AbstractC23620vY.A02(true, false);
                }
            };
            if (AbstractC12590aM.A06) {
                AbstractC12590aM.A01(AbstractC12590aM.A00, runnable);
            }
        }
    }

    public static void A00(Context context) {
        if (Build.VERSION.SDK_INT < 30 || A01 != null) {
            return;
        }
        A01 = new Object(context) { // from class: X.03X
            public final BroadcastReceiver A00;

            public C03X(Context context2) {
                C03Y c03y = new BroadcastReceiver() { // from class: X.03Y
                    public C03Y() {
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context3, Intent intent) {
                        int iA01 = C0DX.A01(1098763324);
                        AbstractC23620vY.A02(false, true);
                        C0DX.A0D(1861830173, iA01, intent);
                    }
                };
                this.A00 = c03y;
                C03Z.A01(c03y, context2, new IntentFilter(AbstractC10760Rg.A0Z(context2.getPackageName(), ".FBSYSTRACE_CONFIG_CHANGE")), null, "android.permission.DUMP", false);
            }
        };
    }

    public static void A01(InterfaceC16480iN interfaceC16480iN) {
        C20150pL c20150pL = A00;
        synchronized (c20150pL.A01) {
            c20150pL.A02.add(interfaceC16480iN);
            if (c20150pL.A00) {
                interfaceC16480iN.Car();
            }
        }
    }

    public static void A02(boolean z, boolean z2) {
        boolean zA00 = Build.VERSION.SDK_INT >= 30 ? AbstractC253610w.A00() : A03();
        long jA00 = AbstractC12590aM.A00("debug.fbsystrace.tags", 0L);
        long j = (!zA00 || jA00 == 0) ? 0L : jA00 | 1;
        boolean z3 = true;
        boolean z4 = (A02 == 0 && j != 0) || (j == 0 && A02 != 0);
        A02 = j;
        if (z4) {
            if (TraceDirect.checkNative()) {
                TraceDirect.nativeSetEnabledTags(j);
            }
            if (!z && !z2) {
                z3 = false;
            }
            final C20150pL c20150pL = A00;
            if (j <= 0) {
                synchronized (c20150pL.A01) {
                    c20150pL.A00 = false;
                    int i = 0;
                    while (true) {
                        List list = c20150pL.A02;
                        if (i < list.size()) {
                            ((InterfaceC16480iN) list.get(i)).Cas();
                            i++;
                        }
                    }
                }
                return;
            }
            if (!z3) {
                c20150pL.A00();
                return;
            }
            synchronized (c20150pL.A01) {
                C20150pL.A03.lastModified();
                Thread thread = new Thread(new Runnable() { // from class: X.0pg
                    public static final String __redex_internal_original_name = "TraceListenerNotifier$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        C20150pL c20150pL2 = c20150pL;
                        File file = C20150pL.A03;
                        synchronized (c20150pL2.A01) {
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException unused) {
                                AnonymousClass001.A16();
                            }
                            c20150pL2.A00();
                        }
                    }
                }, "fbsystrace notification thread");
                thread.setPriority(10);
                thread.start();
            }
        }
    }

    public static boolean A03() {
        long j = AbstractC12600aO.A00;
        if (!AbstractC12600aO.A03) {
            return false;
        }
        Method method = AbstractC12600aO.A01;
        if (method == null) {
            C0OO.A00(method);
            throw C0RU.createAndThrow();
        }
        Boolean bool = (Boolean) AbstractC12600aO.A00(method, Long.valueOf(j));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
