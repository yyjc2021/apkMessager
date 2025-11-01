package p000X;

import android.os.SystemClock;
import android.util.SparseArray;
import com.facebook.systrace.Systrace;
import java.io.IOException;

/* renamed from: X.0GD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0GD {
    public long A00 = -1;
    public final int A01;
    public final long A02;
    public final C0G9 A03;
    public final String A04;

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(C0GD c0gd) throws IOException {
        long jNanoTime;
        C0GC c0gc;
        String str = c0gd.A04;
        int i = c0gd.A01;
        Systrace.A05(32L, str, i);
        C0G9 c0g9 = c0gd.A03;
        long jNanoTime2 = System.nanoTime();
        SparseArray sparseArray = c0g9.A03;
        int iIndexOfKey = sparseArray.indexOfKey(i);
        if (iIndexOfKey < 0 || (c0gc = (C0GC) sparseArray.valueAt(iIndexOfKey)) == null) {
            jNanoTime = System.nanoTime() - c0gd.A02;
        } else {
            sparseArray.removeAt(iIndexOfKey);
            long j = c0gc.A01;
            jNanoTime = jNanoTime2 - j;
            if (jNanoTime < 3000000) {
                int i2 = c0g9.A00;
                while (true) {
                    i2--;
                    if (-1 >= i2) {
                        break;
                    }
                    C0GC[] c0gcArr = c0g9.A02;
                    if (c0gcArr[i2] == c0gc) {
                        c0gcArr[i2] = null;
                        c0g9.A01++;
                        C0GC.A08.A02(c0gc);
                        break;
                    }
                }
            } else {
                Integer num = c0gc.A05 == C0RG.A00 ? C0RG.A01 : C0RG.A0N;
                int i3 = c0gc.A00;
                String str2 = c0gc.A06;
                Object[] objArr = c0gc.A07;
                long j2 = c0gc.A03;
                Object objA01 = C0GC.A08.A01();
                C24750yX.A0C(objA01);
                C0GC c0gc2 = (C0GC) objA01;
                c0gc2.A05 = num;
                c0gc2.A00 = i3;
                c0gc2.A07 = objArr;
                c0gc2.A06 = str2;
                c0gc2.A03 = SystemClock.currentThreadTimeMillis();
                c0gc2.A01 = System.nanoTime();
                c0gc2.A02 = j;
                c0gc2.A04 = j2;
                C0G9.A00(c0g9, c0gc2);
            }
            if (jNanoTime == -1) {
            }
        }
        c0gd.A00 = jNanoTime;
        return jNanoTime;
    }

    public C0GD(C0G9 c0g9, String str, int i, long j) {
        this.A03 = c0g9;
        this.A01 = i;
        this.A02 = j;
        this.A04 = str;
    }
}
