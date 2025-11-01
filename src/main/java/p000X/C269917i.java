package p000X;

import android.os.SystemClock;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.17i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C269917i implements C0qG {

    /* renamed from: $t */
    public final int f48$t;
    public final Object A00;

    public C269917i(Object obj, int i) {
        this.f48$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0qG
    public void C6g(final boolean z) {
        boolean z2;
        switch (this.f48$t) {
            case 0:
                Iterator it = C21670s2.A00.iterator();
                while (it.hasNext()) {
                    ((C0qG) it.next()).C6g(z);
                }
                return;
            case 1:
                synchronized (C19510oB.class) {
                    if (z != C19510oB.A06) {
                        C19510oB.A06 = z;
                        final HashSet hashSet = new HashSet(C19510oB.A02);
                        C19510oB.A03.execute(new Runnable() { // from class: X.07t
                            public static final String __redex_internal_original_name = "GlobalAppState$$ExternalSyntheticLambda2";

                            @Override // java.lang.Runnable
                            public final void run() {
                                HashSet hashSet2 = hashSet;
                                boolean z3 = z;
                                boolean z4 = C19510oB.A06;
                                Iterator it2 = hashSet2.iterator();
                                while (it2.hasNext()) {
                                    InterfaceC13200bS interfaceC13200bS = (InterfaceC13200bS) it2.next();
                                    if (z3) {
                                        interfaceC13200bS.BpL();
                                    } else {
                                        interfaceC13200bS.BpQ();
                                    }
                                }
                            }
                        });
                    }
                }
                C21660s1 c21660s1 = (C21660s1) this.A00;
                c21660s1.A06 = z;
                C19440o4 c19440o4 = c21660s1.A02;
                boolean z3 = !z;
                synchronized (c19440o4) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    boolean z4 = false;
                    if (c19440o4.A09) {
                        c19440o4.A08 = z3;
                        if (z3) {
                            c19440o4.A00 = SystemClock.elapsedRealtime();
                        } else {
                            c19440o4.A01 = jUptimeMillis;
                            c19440o4.A04 = jUptimeMillis;
                            c19440o4.A02 = 1L;
                        }
                        c19440o4.A09 = false;
                        return;
                    }
                    boolean z5 = c19440o4.A08;
                    if (!z5 || z3) {
                        z2 = false;
                        if (!z5 && z3) {
                            z4 = true;
                            c19440o4.A00 = SystemClock.elapsedRealtime();
                            c19440o4.A05 += jUptimeMillis - c19440o4.A01;
                        }
                    } else {
                        z2 = true;
                        long j = c19440o4.A02;
                        if (j > 0) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime() - c19440o4.A00;
                            if (jElapsedRealtime <= 0) {
                                c19440o4.A03++;
                            }
                            c19440o4.A06 += jElapsedRealtime;
                        } else {
                            c19440o4.A04 = jUptimeMillis;
                        }
                        c19440o4.A01 = jUptimeMillis;
                        c19440o4.A02 = j + 1;
                    }
                    c19440o4.A08 = z3;
                    synchronized (c19440o4.A0A) {
                        if (z4 || z2) {
                            C22630th c22630th = c19440o4.A07;
                            if (c22630th != null) {
                                c22630th.A00.A09(C19700oY.A00(), EnumC20320pd.CRITICAL_REPORT, c22630th);
                            }
                        }
                    }
                    return;
                }
            default:
                return;
        }
    }
}
