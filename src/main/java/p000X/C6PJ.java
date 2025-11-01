package p000X;

import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.HashMap;

/* renamed from: X.6PJ */
/* loaded from: classes4.dex */
public abstract class C6PJ {
    /* JADX WARN: Removed duplicated region for block: B:86:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(Boolean bool, String str, String str2, C132756Mc[] c132756McArr, long j, long j2, long j3, boolean z, boolean z2) {
        boolean zBooleanValue;
        boolean z3;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else if (str != null) {
            zBooleanValue = true;
            if ("inline".equals(str)) {
                zBooleanValue = false;
            }
        }
        boolean zA03 = A03(str2, j3, zBooleanValue);
        if (!zA03) {
            j2 = j;
        }
        int iMax = 0;
        for (int length = c132756McArr.length - 1; length >= 0; length--) {
            C132756Mc c132756Mc = c132756McArr[length];
            int i = (!z2 || C6PB.A00(c132756Mc).A01 <= 0 || c132756Mc.A05 <= C6PB.A00(c132756Mc).A01) ? c132756Mc.A05 : C6PB.A00(c132756Mc).A01;
            if (j2 <= 0 || i <= j2) {
                if (z) {
                    C6PB c6pbA00 = C6PB.A00(c132756Mc);
                    if (zA03) {
                        if (c6pbA00.A0D) {
                        }
                    } else if (c6pbA00.A0E) {
                    }
                } else {
                    z3 = zA03 ? C6PB.A00(c132756Mc).A0F : C6PB.A00(c132756Mc).A0G;
                }
                if (!z3) {
                    iMax = Math.max(iMax, c132756McArr[length].A05);
                }
            }
        }
        return iMax;
    }

    public static C7QU A01(InterfaceC164157lg interfaceC164157lg, InterfaceC56114RwE interfaceC56114RwE, AbrContextAwareConfiguration abrContextAwareConfiguration, String str, int i, long j) {
        int iA00;
        if (interfaceC164157lg == null) {
            interfaceC164157lg = interfaceC56114RwE.getBandwidthEstimate();
            AnonymousClass066.A00(interfaceC164157lg);
        }
        if (i != -1 && (i <= 0 || i >= 100)) {
            i = 80;
        }
        if (abrContextAwareConfiguration.abrSetting.enableAndroidAPIBitrate && abrContextAwareConfiguration.getConnectivityManager() != null && (iA00 = AbstractC156017Tn.A00(abrContextAwareConfiguration.getConnectivityManager())) != -1 && (interfaceC164157lg instanceof VideoBandwidthEstimate) && interfaceC56114RwE.getAvailableSamples() <= abrContextAwareConfiguration.abrSetting.androidBandwidthFallbackNumberOfSamples) {
            ((VideoBandwidthEstimate) interfaceC164157lg).bandwidthBps = iA00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        }
        long estimatedBitrate = interfaceC164157lg.getEstimatedBitrate(j, -1, str);
        long estimatedBitrate2 = interfaceC164157lg.getEstimatedBitrate(j, i, str);
        C7QU c7qu = new C7QU();
        c7qu.A02 = estimatedBitrate;
        c7qu.A01 = estimatedBitrate2;
        c7qu.A00 = i;
        return c7qu;
    }

    public static boolean A02(C132756Mc c132756Mc) {
        String str = c132756Mc.A0X;
        return str != null && str.startsWith("audio");
    }

    public static boolean A03(String str, long j, boolean z) {
        long jA08;
        if (z || str == null) {
            return z;
        }
        if (j <= 0) {
            return z;
        }
        synchronized (C157707aU.class) {
            HashMap map = C157707aU.A01;
            jA08 = map.containsKey(str) ? AbstractC93734aB.A08(map.get(str)) : 0L;
        }
        if (jA08 >= j) {
            return true;
        }
        return z;
    }
}
