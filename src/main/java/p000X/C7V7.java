package p000X;

import android.os.SystemClock;
import android.util.Pair;
import java.util.Deque;
import java.util.Iterator;

/* renamed from: X.7V7 */
/* loaded from: classes4.dex */
public abstract class C7V7 {
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ac A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C56332fO c56332fO, long j, boolean z, boolean z2) {
        boolean z3;
        long jA07;
        String string;
        Pair pair;
        c56332fO.A0B("stall_time", Long.valueOf(j));
        c56332fO.A0A("is_abandoned", Boolean.valueOf(z2));
        C115815cZ c115815cZ = C115805cY.A02;
        synchronized (c115815cZ.A00()) {
            z3 = C115805cY.A01;
        }
        if (z3) {
            C115805cY c115805cYA00 = c115815cZ.A00();
            synchronized (c115805cYA00) {
                jA07 = -1;
                if (C115805cY.A01) {
                    Deque deque = c115805cYA00.A00;
                    if (!deque.isEmpty() && (pair = (Pair) deque.peekLast()) != null) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Object obj = pair.second;
                        C24750yX.A0B(obj);
                        jA07 = jElapsedRealtime - AnonymousClass001.A07(obj);
                    }
                }
            }
            c56332fO.A0B("time_since_last_network_change_ms", Long.valueOf(jA07));
            C115805cY c115805cYA002 = c115815cZ.A00();
            synchronized (c115805cYA002) {
                if (C115805cY.A01) {
                    Deque deque2 = c115805cYA002.A00;
                    if (deque2.isEmpty()) {
                        string = null;
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        Iterator it = deque2.iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            Pair pair2 = (Pair) it.next();
                            sbA0k.append((String) pair2.first);
                            sbA0k.append(":");
                            Object obj2 = pair2.second;
                            C24750yX.A0B(obj2);
                            sbA0k.append(AnonymousClass001.A07(obj2));
                            if (it.hasNext()) {
                                sbA0k.append(";");
                            }
                        }
                        string = sbA0k.toString();
                    }
                }
            }
            c56332fO.A0C("network_change_history", string);
        }
        if (z) {
            c56332fO.A0A("suspected_microstall_from_setting_surface", C18N.A0g());
        }
        c56332fO.Beo();
    }
}
