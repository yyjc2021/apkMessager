package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2Cr */
/* loaded from: classes2.dex */
public final class C2Cr implements Runnable {
    public static final String __redex_internal_original_name = "GapWorker";
    public long A00;
    public long A01;
    public ArrayList A02 = new ArrayList();
    public final ArrayList A03 = new ArrayList();
    public static final ThreadLocal A05 = new ThreadLocal();
    public static Comparator A04 = new C62812sp(0);

    public static C44C A00(RecyclerView recyclerView, int i, long j) {
        C1w5 c1w5 = recyclerView.A0E;
        int iA04 = c1w5.A04();
        for (int i2 = 0; i2 < iA04; i2++) {
            C44C c44cA08 = RecyclerView.A08(c1w5.A07(i2));
            if (c44cA08.A04 == i && (c44cA08.A00 & 4) == 0) {
                return null;
            }
        }
        C43591vq c43591vq = recyclerView.A10;
        if (j == Long.MAX_VALUE) {
            try {
                if (AbstractC11350Tz.A00()) {
                    C0T6.A01("RV Prefetch forced - needed next frame", -419607748);
                }
            } catch (Throwable th) {
                recyclerView.A1N(false);
                C0T6.A00(-1064992939);
                throw th;
            }
        }
        recyclerView.A04++;
        C44C c44cA07 = c43591vq.A07(i, j);
        if (c44cA07 != null) {
            int i3 = c44cA07.A00;
            if ((i3 & 1) == 0 || (i3 & 4) != 0) {
                c43591vq.A0D(c44cA07, false);
            } else {
                c43591vq.A09(c44cA07.A0I);
            }
        }
        recyclerView.A1N(false);
        C0T6.A00(-62012053);
        return c44cA07;
    }

    public void A01(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.A0Z && this.A01 == 0) {
            this.A01 = System.nanoTime();
            recyclerView.post(this);
        }
        C43641vv c43641vv = recyclerView.A0F;
        c43641vv.A01 = i;
        c43641vv.A02 = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        WeakReference weakReference;
        RecyclerView recyclerView;
        C3II c3ii;
        try {
            C0T6.A01("RV Prefetch", -1913379989);
            ArrayList arrayList = this.A02;
            if (arrayList.isEmpty()) {
                this.A01 = 0L;
                i = -1400138083;
            } else {
                int size = arrayList.size();
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView2 = (RecyclerView) arrayList.get(i2);
                    if (recyclerView2.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView2.getDrawingTime(), jMax);
                    }
                }
                if (jMax == 0) {
                    this.A01 = 0L;
                    i = 1292975935;
                } else {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(jMax) + this.A00;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    for (int i4 = 0; i4 < size2; i4++) {
                        RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i4);
                        if (recyclerView3.getWindowVisibility() == 0) {
                            C43641vv c43641vv = recyclerView3.A0F;
                            c43641vv.A00(recyclerView3, false);
                            i3 += c43641vv.A00;
                        }
                    }
                    ArrayList arrayList2 = this.A03;
                    arrayList2.ensureCapacity(i3);
                    int i5 = 0;
                    for (int i6 = 0; i6 < size2; i6++) {
                        RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i6);
                        if (recyclerView4.getWindowVisibility() == 0) {
                            C43641vv c43641vv2 = recyclerView4.A0F;
                            int iAbs = Math.abs(c43641vv2.A01) + Math.abs(c43641vv2.A02);
                            for (int i7 = 0; i7 < c43641vv2.A00 * 2; i7 += 2) {
                                if (i5 >= arrayList2.size()) {
                                    c3ii = new C3II();
                                    arrayList2.add(c3ii);
                                } else {
                                    c3ii = (C3II) arrayList2.get(i5);
                                }
                                int[] iArr = c43641vv2.A03;
                                int i8 = iArr[i7 + 1];
                                boolean z = false;
                                if (i8 <= iAbs) {
                                    z = true;
                                }
                                c3ii.A04 = z;
                                c3ii.A02 = iAbs;
                                c3ii.A00 = i8;
                                c3ii.A03 = recyclerView4;
                                c3ii.A01 = iArr[i7];
                                i5++;
                            }
                        }
                    }
                    Collections.sort(arrayList2, A04);
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        C3II c3ii2 = (C3II) arrayList2.get(i9);
                        if (c3ii2.A03 == null) {
                            break;
                        }
                        C44C c44cA00 = A00(c3ii2.A03, c3ii2.A01, c3ii2.A04 ? Long.MAX_VALUE : nanos);
                        if (c44cA00 != null && (weakReference = c44cA00.A0D) != null) {
                            int i10 = c44cA00.A00;
                            if ((i10 & 1) != 0 && (i10 & 4) == 0 && (recyclerView = (RecyclerView) weakReference.get()) != null) {
                                if (recyclerView.A0V && recyclerView.A0E.A04() != 0) {
                                    recyclerView.A0s();
                                }
                                C43641vv c43641vv3 = recyclerView.A0F;
                                c43641vv3.A00(recyclerView, true);
                                if (c43641vv3.A00 == 0) {
                                    continue;
                                } else {
                                    try {
                                        C0T6.A01(nanos == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame", -1582611957);
                                        C43651vw c43651vw = recyclerView.mState;
                                        C4K7 c4k7 = recyclerView.A0H;
                                        c43651vw.A04 = 1;
                                        c43651vw.A03 = c4k7.getItemCount();
                                        c43651vw.A08 = false;
                                        c43651vw.A0D = false;
                                        c43651vw.A09 = false;
                                        for (int i11 = 0; i11 < c43641vv3.A00 * 2; i11 += 2) {
                                            A00(recyclerView, c43641vv3.A03[i11], nanos);
                                        }
                                        C0T6.A00(-1785126731);
                                    } finally {
                                    }
                                }
                            }
                        }
                        c3ii2.A04 = false;
                        c3ii2.A02 = 0;
                        c3ii2.A00 = 0;
                        c3ii2.A03 = null;
                        c3ii2.A01 = 0;
                    }
                    this.A01 = 0L;
                    i = -2129988981;
                }
            }
            C0T6.A00(i);
        } catch (Throwable th) {
            this.A01 = 0L;
            C0T6.A00(1473596404);
            throw th;
        }
    }
}
