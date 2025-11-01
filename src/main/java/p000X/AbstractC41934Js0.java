package p000X;

import android.os.SystemClock;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.HashMap;

/* renamed from: X.Js0 */
/* loaded from: classes8.dex */
public abstract class AbstractC41934Js0 {
    public static void A00(C118825ig c118825ig, Exception exc) {
        C36600HaB.A00(c118825ig).BQM(exc, AbstractC42032JuC.A08(c118825ig));
    }

    public static void A01(C118825ig c118825ig, Exception exc) {
        KER.A00(C36600HaB.A00(c118825ig), exc, AbstractC42032JuC.A08(c118825ig), true);
    }

    public static void A02(C118825ig c118825ig, String str) {
        A00(c118825ig, new IllegalArgumentException(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C118825ig c118825ig, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        long j2;
        boolean z4;
        int i;
        KER kerA00 = C36600HaB.A00(c118825ig);
        String strA08 = AbstractC42032JuC.A08(c118825ig);
        if (strA08 == null) {
            strA08 = "UnknownCallsite";
        }
        RunnableC43194Kac runnableC43194Kac = (RunnableC43194Kac) kerA00.A03.get();
        C40788JSi c40788JSi = runnableC43194Kac.A05;
        if (c40788JSi != null) {
            long jA00 = C19510oB.A00();
            if (jA00 >= 0) {
                jA00 = SystemClock.uptimeMillis() - jA00;
            }
            if (jA00 >= 0) {
                synchronized (c40788JSi) {
                    HashMap map = c40788JSi.A02;
                    z = true;
                    if (map.isEmpty()) {
                        c40788JSi.A00 = jA00;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    J4R j4r = (J4R) map.get(strA08);
                    if (j4r == null) {
                        j4r = new J4R();
                        j4r.A01 = strA08;
                        map.put(strA08, j4r);
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    j4r.A02 = str;
                    j = jA00 - j4r.A00;
                    j4r.A00 = jA00;
                    c40788JSi.A01 = j4r;
                    j2 = c40788JSi.A00;
                }
                if (!z2) {
                    long j3 = jA00 - j2;
                    if (j3 >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                        z4 = false;
                    } else if (!z3 || j3 < 1000) {
                        z4 = j3 >= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                        z = false;
                    }
                }
                if (z3 || j >= 1000) {
                    String strA01 = C19510oB.A01();
                    synchronized (c40788JSi) {
                        if (strA08.equals(runnableC43194Kac.A01) && strA01.equals(runnableC43194Kac.A02)) {
                            i = 0;
                        } else {
                            runnableC43194Kac.A01 = strA08;
                            runnableC43194Kac.A02 = strA01;
                            i = runnableC43194Kac.A00;
                            runnableC43194Kac.A00 = i + 1;
                        }
                    }
                    if (i != 0) {
                        C0M4 c0m4 = runnableC43194Kac.A03;
                        C18N.A0V(c0m4).markerStart(12845112, i);
                        if (C18N.A0V(c0m4).isMarkerOn(12845112, i)) {
                            C18N.A0V(c0m4).markerAnnotate(12845112, i, "callsite", strA08);
                            C18N.A0V(c0m4).markerAnnotate(12845112, i, "endpoint", strA01);
                            C18N.A0V(c0m4).markerAnnotate(12845112, i, "activity", str);
                            C18N.A0V(c0m4).markerEnd(12845112, i, (short) 2);
                        }
                    }
                }
                if (!z4 && !z) {
                    RunnableC43194Kac.A01(runnableC43194Kac, j2 + LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, false);
                    return;
                }
                synchronized (c40788JSi) {
                    if (j2 != c40788JSi.A00) {
                        return;
                    }
                    long jA002 = C19510oB.A00();
                    if (jA002 >= 0) {
                        jA002 = SystemClock.uptimeMillis() - jA002;
                    }
                    c40788JSi.A00 = jA002;
                    c40788JSi.A03 |= z;
                    if (z && ((MobileConfigUnsafeContext) runnableC43194Kac.A04).Ac5(36310770218829158L, false)) {
                        RunnableC43194Kac.A00(runnableC43194Kac);
                    } else {
                        RunnableC43194Kac.A01(runnableC43194Kac, jA00, z);
                    }
                }
            }
        }
    }
}
