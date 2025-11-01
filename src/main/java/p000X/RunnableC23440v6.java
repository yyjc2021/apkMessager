package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0v6 */
/* loaded from: classes.dex */
public final class RunnableC23440v6 implements Runnable {
    public static final String __redex_internal_original_name = "ProcessImportanceProvider";
    public long A00;
    public C20600qB A01;
    public final ActivityManager.RunningAppProcessInfo A02;
    public final Context A04;
    public final Object A03 = AnonymousClass001.A0S();
    public final List A05 = new CopyOnWriteArrayList();

    public RunnableC23440v6(Context context) {
        this.A04 = context;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        this.A02 = runningAppProcessInfo;
        runningAppProcessInfo.importance = 0;
        this.A01 = null;
    }

    public static boolean A01(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        synchronized (runningAppProcessInfo) {
            try {
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
            } catch (RuntimeException e) {
                C18960nH.A0H(__redex_internal_original_name, "Could not get current importance", e);
                return false;
            }
        }
        return true;
    }

    public static void A00(ActivityManager.RunningAppProcessInfo runningAppProcessInfo, ActivityManager.RunningAppProcessInfo runningAppProcessInfo2) {
        runningAppProcessInfo2.lastTrimLevel = runningAppProcessInfo.lastTrimLevel;
    }

    public boolean A02() {
        int i;
        boolean zA01;
        int i2;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = this.A02;
        synchronized (runningAppProcessInfo) {
            i = runningAppProcessInfo.importance;
            zA01 = A01(runningAppProcessInfo);
            if (zA01) {
                this.A00 = SystemClock.uptimeMillis();
                i2 = runningAppProcessInfo.importance;
            } else {
                i2 = i;
            }
        }
        synchronized (this.A03) {
            C20600qB c20600qB = this.A01;
            if (c20600qB != null) {
                C20650qH c20650qH = c20600qB.A00;
                synchronized (c20650qH) {
                    if (c20650qH.A0G != null) {
                        if (!zA01 || c20650qH.A00 == i2) {
                            C20650qH.A00(c20650qH);
                        } else {
                            Integer num = (Integer) C20650qH.A0L.get(Integer.valueOf(i2));
                            C20650qH.A02(c20650qH, num == null ? C0RG.A15 : C0RG.A0u, num == null ? new byte[]{(byte) (i2 >>> 8), (byte) i2} : new byte[]{num.byteValue()});
                            c20650qH.A00 = i2;
                        }
                    }
                }
            }
        }
        if (zA01 && i != i2) {
            Iterator it = this.A05.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onImportanceChanged");
            }
        }
        return zA01;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        while (true) {
            A02();
            try {
                Thread.sleep(0L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
