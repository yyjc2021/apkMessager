package com.facebook.java2js;

import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C41431rY;
import p000X.J50;
import p000X.J51;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JSMemoryArena {
    public static final AtomicInteger sArenaCounter;
    public static final ConcurrentMap sArenas;
    public static final AtomicInteger sGlobalArenaCounter;
    public int mArenaId;
    public J51 mTable;

    static {
        C41431rY c41431rY = new C41431rY();
        c41431rY.A02(MapMakerInternalMap.Strength.A01);
        sArenas = c41431rY.A00();
        sGlobalArenaCounter = new AtomicInteger(-1);
        sArenaCounter = new AtomicInteger(1);
    }

    public static void unprotect(int i, int i2) {
        boolean z;
        boolean z2;
        JSMemoryArena jSMemoryArena = (JSMemoryArena) AbstractC93744aC.A0h(sArenas, i);
        if (jSMemoryArena != null) {
            synchronized (jSMemoryArena) {
                J51 j51 = jSMemoryArena.mTable;
                J50[] j50Arr = j51.A02;
                int length = j50Arr.length;
                J50 j50 = j50Arr[(length - 1) & i2];
                if (j50 == null) {
                    throw AbstractC10760Rg.A03("handle not found: ", i2);
                }
                int i3 = length - 1;
                int i4 = j50.A01 & i3;
                int i5 = i3 & j50.A00;
                J50[] j50Arr2 = j51.A03;
                J50 j502 = j50Arr2[i4];
                J50 j503 = null;
                while (true) {
                    z = false;
                    if (j502 == null) {
                        z2 = false;
                        break;
                    } else if (j502 == j50) {
                        if (j503 == null) {
                            j50Arr2[i4] = j502.A02;
                        } else {
                            j503.A02 = j502.A02;
                        }
                        z2 = true;
                    } else {
                        j503 = j502;
                        j502 = j502.A02;
                    }
                }
                if (j50Arr[i5] != null) {
                    j50Arr[i5] = null;
                    z = true;
                }
                if (!z2 || !z) {
                    throw AnonymousClass001.A0P("hash tables are inconsistent");
                }
                j51.A01--;
            }
        }
    }

    public synchronized Object lookup(int i, int i2) {
        J50 j50;
        int i3 = this.mArenaId;
        if (i != i3) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i3, i, "Retrieving object from incorrect arena. Expected ID: ", ", Actual ID: "));
        }
        j50 = this.mTable.A02[(r1.length - 1) & i2];
        if (j50 == null) {
            throw AbstractC10760Rg.A03("handle not found: ", i2);
        }
        return j50.A03;
    }

    public synchronized int protect(Object obj) {
        int i;
        J50[] j50Arr;
        if (obj == null) {
            return -1;
        }
        J51 j51 = this.mTable;
        J50[] j50Arr2 = j51.A03;
        J50[] j50Arr3 = j50Arr2;
        int length = j50Arr2.length;
        int i2 = j51.A01;
        if (i2 >= (length / 4) * 3) {
            J50[] j50Arr4 = j51.A02;
            int i3 = length * 2;
            int i4 = i3 - 1;
            j50Arr3 = new J50[i3];
            j51.A03 = j50Arr3;
            J50[] j50Arr5 = new J50[i3];
            j51.A02 = j50Arr5;
            for (J50 j50 : j50Arr2) {
                while (j50 != null) {
                    J50 j502 = j50.A02;
                    int i5 = j50.A01 & i4;
                    j50.A02 = j50Arr3[i5];
                    j50Arr3[i5] = j50;
                    j50 = j502;
                }
            }
            for (J50 j503 : j50Arr4) {
                if (j503 != null) {
                    int i6 = j503.A00 & i4;
                    if (j50Arr5[i6] != null) {
                        throw AnonymousClass001.A0P("handle collision");
                    }
                    j50Arr5[i6] = j503;
                }
            }
        }
        int iIdentityHashCode = System.identityHashCode(obj);
        int length2 = j50Arr3.length - 1;
        int i7 = iIdentityHashCode & length2;
        J50 j504 = j50Arr3[i7];
        J50 j505 = j504;
        while (true) {
            if (j505 == null) {
                int i8 = iIdentityHashCode;
                int i9 = j51.A00;
                if (i2 >= i9 + 1) {
                    throw AnonymousClass001.A0P("table is at max size");
                }
                while (true) {
                    int i10 = i8 + 1;
                    i = i8 & i9;
                    j50Arr = j51.A02;
                    if (j50Arr[(j50Arr.length - 1) & i] == null) {
                        break;
                    }
                    i8 = i10;
                }
                J50 j506 = new J50();
                j506.A03 = obj;
                j506.A01 = iIdentityHashCode;
                j506.A00 = i;
                j506.A02 = j504;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                j50Arr3[i7] = j506;
                j50Arr[length2 & i] = j506;
                j51.A01 = i2 + 1;
            } else {
                if (j505.A03 == obj) {
                    i = j505.A00;
                    break;
                }
                j505 = j505.A02;
            }
        }
        return i;
    }
}
