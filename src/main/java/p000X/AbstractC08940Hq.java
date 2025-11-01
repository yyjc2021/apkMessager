package p000X;

import android.app.Activity;
import java.util.WeakHashMap;

/* renamed from: X.0Hq */
/* loaded from: classes.dex */
public abstract class AbstractC08940Hq {
    public static void A00(Activity activity) {
        C067007p c067007p;
        int size;
        int i;
        C12430a1 c12430a1A00 = C12430a1.A00();
        synchronized (c12430a1A00) {
            c067007p = (C067007p) c12430a1A00.A0A.get(activity);
            if (c067007p != null) {
                c067007p.A03 = true;
                size = ((WeakHashMap) c12430a1A00.A09.get(6)).size();
            } else {
                size = 0;
            }
        }
        if (c067007p != null) {
            synchronized (c12430a1A00.A08) {
                C22750tt c22750tt = c12430a1A00.A02;
                if (c22750tt != null) {
                    boolean z = c067007p.A03;
                    boolean z2 = c067007p.A04;
                    if (z) {
                        i = 3;
                        if (!z2) {
                            i = 2;
                        }
                    } else {
                        i = 1;
                        if (!z2) {
                            i = 0;
                        }
                    }
                    c22750tt.A00(activity, i, size);
                }
            }
        }
    }

    public static void A01(Activity activity) {
        C067007p c067007p;
        int size;
        int i;
        C12430a1 c12430a1A00 = C12430a1.A00();
        synchronized (c12430a1A00) {
            c067007p = (C067007p) c12430a1A00.A0A.get(activity);
            if (c067007p != null) {
                c067007p.A04 = true;
                size = ((WeakHashMap) c12430a1A00.A09.get(6)).size();
            } else {
                size = 0;
            }
        }
        if (c067007p != null) {
            synchronized (c12430a1A00.A08) {
                C22750tt c22750tt = c12430a1A00.A02;
                if (c22750tt != null) {
                    boolean z = c067007p.A03;
                    boolean z2 = c067007p.A04;
                    if (z) {
                        i = 3;
                        if (!z2) {
                            i = 2;
                        }
                    } else {
                        i = 1;
                        if (!z2) {
                            i = 0;
                        }
                    }
                    c22750tt.A00(activity, i, size);
                }
            }
        }
    }

    public static void A02(Activity activity) {
        C12430a1 c12430a1A00 = C12430a1.A00();
        synchronized (c12430a1A00.A08) {
            C22760tu c22760tu = c12430a1A00.A03;
            if (c22760tu != null) {
                C22800u2 c22800u2 = c22760tu.A00;
                synchronized (c22800u2.A0N) {
                    C22800u2.A01(null, c22800u2);
                    C12430a1 c12430a1 = c22800u2.A07;
                    Integer num = C0RG.A0N;
                    c12430a1.A04(num, activity);
                    C22800u2.A02(activity, c22800u2, C0RG.A0C);
                    C20650qH c20650qH = c22800u2.A0C;
                    if (c20650qH != null) {
                        c20650qH.A04(num, activity);
                    }
                }
            }
        }
    }

    public static void A03(Activity activity) {
        C067007p c067007p;
        C12430a1 c12430a1A00 = C12430a1.A00();
        synchronized (c12430a1A00) {
            c067007p = (C067007p) c12430a1A00.A0A.get(activity);
            if (c067007p != null) {
                c067007p.A05 = true;
            }
        }
        if (c067007p != null) {
            synchronized (c12430a1A00.A08) {
                C22770tv c22770tv = c12430a1A00.A04;
                if (c22770tv != null) {
                    C22800u2 c22800u2 = c22770tv.A00;
                    C20430po c20430po = c22800u2.A00;
                    if (c20430po != null) {
                        synchronized (c20430po.A02) {
                            try {
                                c20430po.A01.A00.put(2254, (byte) 49);
                                C20430po.A02(c20430po);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    C20650qH c20650qH = c22800u2.A0C;
                    if (c20650qH != null) {
                        synchronized (c20650qH) {
                            try {
                                C12460a5 c12460a5 = c20650qH.A0D;
                                char cA00 = c12460a5 != null ? c12460a5.A00(activity.getClass().getSimpleName()) : '!';
                                Integer num = C0RG.A0I;
                                int iHashCode = activity.hashCode();
                                C20650qH.A02(c20650qH, num, (byte) cA00, (byte) ((iHashCode >>> 24) & 255), (byte) ((iHashCode >>> 16) & 255), (byte) ((iHashCode >>> 8) & 255), (byte) (iHashCode & 255));
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            }
        }
    }
}
