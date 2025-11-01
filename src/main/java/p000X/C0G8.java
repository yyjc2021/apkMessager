package p000X;

import android.os.SystemClock;
import android.util.SparseArray;
import com.facebook.systrace.Systrace;
import java.util.Arrays;
import java.util.Iterator;
import java.util.PriorityQueue;

/* renamed from: X.0G8, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0G8 {
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0GD A00(String str) {
        int iIncrementAndGet;
        int i;
        C0G9 c0g9 = (C0G9) C0G9.A04.get();
        int i2 = c0g9.A00;
        int i3 = c0g9.A01;
        if (i2 - i3 > 2000) {
            long jNanoTime = System.nanoTime();
            try {
                long jNanoTime2 = System.nanoTime();
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < i2; i7++) {
                    C0GC c0gc = c0g9.A02[i7];
                    if (c0gc != null) {
                        Integer num = c0gc.A05;
                        if (num == C0RG.A00) {
                            i5++;
                        } else if (num == C0RG.A01) {
                            i5--;
                        }
                        if (jNanoTime2 - c0gc.A01 < 180000000000L) {
                            break;
                        }
                        if (i5 == 0) {
                            i6 = i7;
                        }
                    }
                }
                if (i6 > 0) {
                    int i8 = i6 + 1;
                    int i9 = 0;
                    while (i4 < i8) {
                        C0GC c0gc2 = c0g9.A02[i4];
                        if (c0gc2 != null) {
                            C0GC.A08.A02(c0gc2);
                            c0g9.A02[i4] = null;
                            i3 = c0g9.A01 + 1;
                            c0g9.A01 = i3;
                            i9++;
                        }
                        i4++;
                    }
                    i4 = i9;
                }
                int i10 = 0 + i4;
                int i11 = c0g9.A00;
                if (i11 - i3 > 1500) {
                    PriorityQueue priorityQueue = new PriorityQueue(i11 / 2, C0G9.A05);
                    int i12 = c0g9.A00;
                    for (int i13 = 0; i13 < i12; i13++) {
                        C0GC c0gc3 = c0g9.A02[i13];
                        if (c0gc3 != null && c0gc3.A05 == C0RG.A01) {
                            priorityQueue.add(c0gc3);
                        }
                    }
                    int i14 = (c0g9.A00 - c0g9.A01) - 1500;
                    Iterator it = priorityQueue.iterator();
                    C24750yX.A0C(it);
                    long j = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (i14 <= 0) {
                                break;
                            }
                            C0GC c0gc4 = (C0GC) it.next();
                            j = c0gc4.A01 - c0gc4.A02;
                            i14 -= 2;
                        } else if (i14 > 0) {
                            j = Long.MAX_VALUE;
                        }
                    }
                    if (j < 0) {
                        i = 0;
                    } else {
                        int[] iArrCopyOf = new int[10];
                        int i15 = c0g9.A00;
                        i = 0;
                        int i16 = 0;
                        for (int i17 = 0; i17 < i15; i17++) {
                            C0GC[] c0gcArr = c0g9.A02;
                            C0GC c0gc5 = c0gcArr[i17];
                            if (c0gc5 != null) {
                                if (c0gc5.A05 == C0RG.A00) {
                                    if (i16 >= iArrCopyOf.length) {
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, ((iArrCopyOf.length * 3) / 2) + 1);
                                    }
                                    iArrCopyOf[i16] = i17;
                                    i16++;
                                } else if (c0gc5.A05 == C0RG.A01) {
                                    i16--;
                                    int i18 = iArrCopyOf[i16];
                                    if (c0gc5.A01 - c0gc5.A02 <= j) {
                                        C0GC c0gc6 = c0gcArr[i18];
                                        C07e c07e = C0GC.A08;
                                        c07e.A02(c0gc5);
                                        if (c0gc6 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        c07e.A02(c0gc6);
                                        C0GC[] c0gcArr2 = c0g9.A02;
                                        c0gcArr2[i17] = null;
                                        c0gcArr2[i18] = null;
                                        c0g9.A01 += 2;
                                        i += 2;
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    int i19 = i10 + i;
                    int i20 = c0g9.A00;
                    int i21 = c0g9.A01;
                    int i22 = i20 - i21;
                    if (i22 > 1500) {
                        int i23 = i22 - 1500;
                        int i24 = 0;
                        for (int i25 = 0; i25 < i20 && i23 > 0; i25++) {
                            C0GC c0gc7 = c0g9.A02[i25];
                            if (c0gc7 != null && c0gc7.A05 == C0RG.A0Y) {
                                C0GC.A08.A02(c0gc7);
                                c0g9.A02[i25] = null;
                                i21 = c0g9.A01 + 1;
                                c0g9.A01 = i21;
                                i24++;
                                i23--;
                            }
                        }
                        i19 += i24;
                    }
                    int i26 = c0g9.A00 - i21;
                    if (i26 > 2000) {
                        C18960nH.A0G("ThreadTrace", "Resetting because hit couldn't get under hard limit after normal pruning");
                        int i27 = c0g9.A00;
                        for (int i28 = 0; i28 < i27; i28++) {
                            C0GC c0gc8 = c0g9.A02[i28];
                            if (c0gc8 != null) {
                                if (c0gc8.A05 == C0RG.A00) {
                                    c0g9.A03.remove(c0gc8.A00);
                                }
                                C0GC.A08.A02(c0gc8);
                            }
                        }
                        c0g9.A00 = 0;
                        c0g9.A01 = 0;
                        c0g9.A03.clear();
                    } else if (i26 > 1500) {
                        C18960nH.A0F("ThreadTrace", "Couldn't get under soft limit after normal pruning");
                    }
                    if (System.nanoTime() - jNanoTime > 1000000 || i19 > 0) {
                        Thread.currentThread().getId();
                    }
                }
            } catch (Throwable th) {
                if (System.nanoTime() - jNanoTime > 1000000 || 0 > 0) {
                    Thread.currentThread().getId();
                }
                throw th;
            }
        }
        while (true) {
            iIncrementAndGet = C0G9.A06.incrementAndGet();
            if (iIncrementAndGet != -1 && iIncrementAndGet != 0) {
                break;
            }
        }
        Integer num2 = C0RG.A0C;
        Object objA01 = C0GC.A08.A01();
        C24750yX.A0C(objA01);
        C0GC c0gc9 = (C0GC) objA01;
        c0gc9.A05 = num2;
        c0gc9.A00 = iIncrementAndGet;
        c0gc9.A07 = null;
        c0gc9.A06 = str;
        c0gc9.A03 = SystemClock.currentThreadTimeMillis();
        c0gc9.A01 = System.nanoTime();
        c0gc9.A02 = -1L;
        c0gc9.A04 = -1L;
        C0G9.A00(c0g9, c0gc9);
        SparseArray sparseArray = c0g9.A03;
        sparseArray.append(iIncrementAndGet, c0gc9);
        int i29 = c0gc9.A00;
        Object obj = sparseArray.get(i29);
        C24750yX.A0C(obj);
        C0GC c0gc10 = (C0GC) obj;
        String strA00 = c0gc10.A07 != null ? c0gc10.A00() : c0gc10.A06;
        if (strA00 == null) {
            throw AnonymousClass001.A0O();
        }
        C0GD c0gd = new C0GD(c0g9, strA00, i29, System.nanoTime());
        Systrace.A03(32L, strA00, c0gd.A01);
        return c0gd;
    }
}
