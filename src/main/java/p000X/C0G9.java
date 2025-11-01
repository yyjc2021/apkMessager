package p000X;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0G9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0G9 {
    public static final ThreadLocal A04 = new ThreadLocal() { // from class: X.0GA
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new C0G9();
        }
    };
    public static final Comparator A05 = new Comparator() { // from class: X.0GB
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            C0GC c0gc = (C0GC) obj;
            C0GC c0gc2 = (C0GC) obj2;
            long j = c0gc.A01 - c0gc.A02;
            long j2 = c0gc2.A01 - c0gc2.A02;
            if (j < j2) {
                return -1;
            }
            return j > j2 ? 1 : 0;
        }
    };
    public static final AtomicInteger A06 = new AtomicInteger(1);
    public int A00;
    public int A01;
    public final SparseArray A03 = new SparseArray();
    public C0GC[] A02 = new C0GC[100];

    public static final void A00(C0G9 c0g9, C0GC c0gc) {
        int i = c0g9.A01 * 8;
        int i2 = c0g9.A00;
        if (i > i2) {
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                C0GC[] c0gcArr = c0g9.A02;
                C0GC c0gc2 = c0gcArr[i4];
                if (c0gc2 != null) {
                    c0gcArr[i3] = c0gc2;
                    i3++;
                }
            }
            c0g9.A00 = i3;
            i2 = i3;
            c0g9.A01 = 0;
        }
        C0GC[] c0gcArr2 = c0g9.A02;
        int length = c0gcArr2.length;
        if (i2 >= length) {
            c0gcArr2 = (C0GC[]) Arrays.copyOf(c0gcArr2, (length * 2) + 1);
            c0g9.A02 = c0gcArr2;
        }
        int i5 = c0g9.A00;
        c0g9.A00 = i5 + 1;
        c0gcArr2[i5] = c0gc;
    }
}
