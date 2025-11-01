package p000X;

import android.util.Log;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10340Pf {
    public static final Random A01 = new Random();
    public static List A00 = new ArrayList();

    public static void A00(String str, String str2, Throwable th) {
        A02(str, str2, th, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
    }

    public static synchronized void A01(String str, String str2, Throwable th) {
        List list = A00;
        if (list == null) {
            AbstractC16560id.A01("DexTricksErrorReporter", "Attempting to add a pending soft error after processing is complete.");
        } else if (list.size() >= 50) {
            AbstractC16560id.A01("DexTricksErrorReporter", "Attempting to add a pending soft error after the list is full.");
        } else {
            List list2 = A00;
            C16540iY c16540iY = new C16540iY();
            c16540iY.A00 = str;
            c16540iY.A01 = str2;
            c16540iY.A02 = th;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list2.add(c16540iY);
        }
    }

    public static void A02(final String str, final String str2, Throwable th, final int i) {
        Object[] objArr = {str, str2};
        if (th == null) {
            AbstractC16560id.A02("DexTricksErrorReporter", "SOFT ERROR %s: %s", objArr);
        } else {
            Log.e("DexTricksErrorReporter", AbstractC16560id.A00("SOFT ERROR %s: %s", objArr), th);
        }
        if (A01.nextInt(i) == 0) {
            final C16890jI c16890jI = new C16890jI(AbstractC10760Rg.A0k(str, " | ", str2), th);
            new Thread(new Runnable() { // from class: X.0iX
                public static final String __redex_internal_original_name = "DexTricksErrorReporter$1";

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AbstractC13400bm.A00(10, 695654329);
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("stack_trace", C0EL.A01(c16890jI));
                        DirectReports.A03(null, null, null, null, AbstractC10760Rg.A0G(i, str, " [freq=", "]"), str2, mapA0w);
                    } catch (Throwable th2) {
                        Log.w("DexTricksErrorReporter", AbstractC16560id.A00("Unable to report soft error", new Object[0]), th2);
                    }
                }
            }, "dexTrickError").start();
        }
    }
}
