package p000X;

import android.os.Looper;
import android.os.Process;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.endtoend.EndToEnd;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0bm */
/* loaded from: classes.dex */
public abstract class AbstractC13400bm extends AbstractC14490dg {
    public static final C10850Rs A00 = C10850Rs.A02;

    public static void A01(int i, int i2, int i3) {
        String name;
        if (i == Looper.getMainLooper().getThread().getId() && i2 > -14) {
            C10850Rs.A00.invoke(Integer.valueOf(i2));
        }
        if (!C10850Rs.A01) {
            Process.setThreadPriority(i, i2);
            return;
        }
        QuickPerformanceLogger qPLInstance = null;
        if (!EndToEnd.isRunningEndToEndTest() && !EndToEnd.A05() && QuickPerformanceLoggerProvider.A00 != null) {
            qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        }
        if (Process.myTid() == i) {
            name = Thread.currentThread().getName();
        } else {
            C17340kF c17340kF = AbstractC14490dg.A01;
            Integer numValueOf = Integer.valueOf(i);
            name = (String) c17340kF.A03(numValueOf);
            if (name == null) {
                name = XplatRemoteAsset.UNKNOWN;
                try {
                    File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0i("/proc/self/task/", "/comm", i));
                    if (fileA0G.exists()) {
                        String str = new String(C0O9.A00(fileA0G));
                        if (!str.isEmpty()) {
                            c17340kF.A05(numValueOf, str);
                            name = str;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
        AbstractC14490dg.A02(qPLInstance, "setThreadPriority(int, int)", name, i, i2, i3);
    }

    public static void A00(int i, int i2) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && looperMyLooper.equals(Looper.getMainLooper()) && i > -14) {
            C10850Rs.A00.invoke(Integer.valueOf(i));
        }
        if (!C10850Rs.A01) {
            Process.setThreadPriority(i);
            return;
        }
        QuickPerformanceLogger qPLInstance = null;
        if (!EndToEnd.isRunningEndToEndTest() && !EndToEnd.A05() && QuickPerformanceLoggerProvider.A00 != null) {
            qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        }
        String name = Thread.currentThread().getName();
        int iMyTid = Process.myTid();
        C17340kF c17340kF = AbstractC14490dg.A01;
        Integer numValueOf = Integer.valueOf(iMyTid);
        if (c17340kF.A03(numValueOf) == null) {
            c17340kF.A05(numValueOf, name);
        }
        AbstractC14490dg.A02(qPLInstance, "setThreadPriority(int)", name, iMyTid, i, i2);
    }
}
