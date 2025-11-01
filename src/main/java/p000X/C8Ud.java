package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.8Ud, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8Ud {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(ThreadKey threadKey, QuickPerformanceLogger quickPerformanceLogger, int i, int i2) {
        long jMax;
        String strA00;
        long j;
        C24750yX.A0G(quickPerformanceLogger, 1);
        if (threadKey != null) {
            if (i == 5505032 || i == 5505076) {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (i != 5505032) {
                    j = i == 5505076 ? 36318196210808371L : 36318196210742834L;
                    jMax = threadKey.A04;
                    if (jMax == -1) {
                        strA00 = C18M.A00(247);
                    } else {
                        long j2 = threadKey.A05;
                        long j3 = threadKey.A02;
                        quickPerformanceLogger.markerAnnotate(i, i2, "fbid1", Math.min(j2, j3));
                        jMax = Math.max(j2, j3);
                        strA00 = "fbid2";
                    }
                    quickPerformanceLogger.markerAnnotate(i, i2, strA00, jMax);
                }
                if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                    return;
                }
                jMax = threadKey.A04;
                if (jMax == -1) {
                }
                quickPerformanceLogger.markerAnnotate(i, i2, strA00, jMax);
            }
        }
    }
}
