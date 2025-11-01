package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.3IP */
/* loaded from: classes2.dex */
public final class C3IP {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;

    public static final void A00(C3IP c3ip, short s) {
        String str;
        int i;
        int i2;
        int i3;
        String str2 = c3ip.A04;
        if (str2 == null || str2.length() == 0) {
            c3ip.A04 = "undefined";
        }
        C273418w.A0C(c3ip.A02).markerAnnotate(21430273, "share_type", c3ip.A04);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c3ip.A02);
        int iA00 = ((StartupStateMachine) C273418w.A0D(c3ip.A03)).A00();
        if (iA00 == 1 || iA00 == 3) {
            str = "cold_start";
        } else {
            StartupStateMachine startupStateMachine = (StartupStateMachine) C273418w.A0D(c3ip.A03);
            synchronized (startupStateMachine) {
                i = startupStateMachine.A02;
            }
            if (i == 1 || i == 3) {
                str = "lukewarm_start";
            } else {
                StartupStateMachine startupStateMachine2 = (StartupStateMachine) C273418w.A0D(c3ip.A03);
                synchronized (startupStateMachine2) {
                    i2 = startupStateMachine2.A03;
                }
                if (i2 == 1 || i2 == 3) {
                    str = "warm_start";
                } else {
                    StartupStateMachine startupStateMachine3 = (StartupStateMachine) C273418w.A0D(c3ip.A03);
                    synchronized (startupStateMachine3) {
                        i3 = startupStateMachine3.A01;
                    }
                    str = (i3 == 1 || i3 == 3) ? "hot_start" : XplatRemoteAsset.UNKNOWN;
                }
            }
        }
        quickPerformanceLoggerA0C.markerAnnotate(21430273, "startup_type", str);
        C273418w.A0C(c3ip.A02).markerEnd(21430273, s);
    }
}
