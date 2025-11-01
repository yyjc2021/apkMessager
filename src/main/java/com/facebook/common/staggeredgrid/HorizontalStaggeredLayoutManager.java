package com.facebook.common.staggeredgrid;

import android.content.Context;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC51015OiZ;
import p000X.AbstractC882949k;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C23065AwW;
import p000X.C24750yX;
import p000X.C26947CmB;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C44C;
import p000X.C46R;
import p000X.C4K7;
import p000X.C51033Oir;
import p000X.C51286OpT;
import p000X.RTF;

/* loaded from: classes10.dex */
public final class HorizontalStaggeredLayoutManager extends AbstractC882949k {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public RecyclerView A08;
    public C26947CmB A09;
    public final int A0A;
    public final C51286OpT A0C;
    public final boolean A0E;
    public final boolean A0F;
    public final Context A0G;
    public final SparseArray A0B = AbstractC36435HSq.A0f();
    public final LruCache A0H = new LruCache(100);
    public final ConcurrentMap A0D = AbstractC50863Ofy.A15();

    public HorizontalStaggeredLayoutManager(Context context, C51286OpT c51286OpT, int i, boolean z, boolean z2) {
        this.A0G = context;
        this.A0A = i;
        this.A0C = c51286OpT;
        this.A0F = z;
        this.A0E = z2;
        this.A06 = i;
        this.A02 = i;
    }

    private final C51033Oir A00(int i) {
        Object obj;
        if (this.A05 == 0) {
            return null;
        }
        SparseArray sparseArray = this.A0B;
        if (i < sparseArray.size()) {
            obj = sparseArray.get(i);
        } else {
            LruCache lruCache = this.A0H;
            Integer numValueOf = Integer.valueOf(i);
            if (lruCache.get(numValueOf) == null) {
                C51033Oir c51033Oir = (C51033Oir) sparseArray.get(i % this.A05);
                C51033Oir c51033OirA00 = A00(i - this.A06);
                if (c51033OirA00 == null) {
                    return null;
                }
                int i2 = c51033OirA00.A02 + this.A0C.A00;
                C51033Oir c51033Oir2 = new C51033Oir(i2, c51033Oir.A03, (c51033Oir.A02 - c51033Oir.A01) + i2, c51033Oir.A00);
                lruCache.put(numValueOf, c51033Oir2);
                return c51033Oir2;
            }
            obj = lruCache.get(numValueOf);
        }
        return (C51033Oir) obj;
    }

    private final void A05(C43591vq c43591vq, C43651vw c43651vw) {
        int i;
        C51033Oir c51033OirA00;
        View viewA00;
        int measuredWidth;
        int measuredHeight;
        AbstractC51015OiZ abstractC51015OiZ;
        AbstractC51015OiZ abstractC51015OiZ2;
        if (A0W() == 0 || (i = this.A06) == 0) {
            return;
        }
        A0w(c43591vq);
        RecyclerView recyclerView = this.A08;
        C4K7 c4k7 = recyclerView != null ? recyclerView.A0H : null;
        int iA00 = (!(c4k7 instanceof AbstractC51015OiZ) || (abstractC51015OiZ2 = (AbstractC51015OiZ) c4k7) == null) ? c43651vw != null ? c43651vw.A00() : A0W() : abstractC51015OiZ2.A0J();
        RecyclerView recyclerView2 = this.A08;
        C4K7 c4k72 = recyclerView2 != null ? recyclerView2.A0H : null;
        if ((c4k72 instanceof AbstractC51015OiZ) && c4k72 != null && A0W() == Integer.MAX_VALUE) {
            iA00 *= i;
        }
        if (this.A05 != iA00) {
            this.A05 = iA00;
            Integer[] numArr = new Integer[i];
            for (int i2 = 0; i2 < i; i2++) {
                numArr[i2] = 0;
            }
            C51286OpT c51286OpT = this.A0C;
            int i3 = 0;
            for (Object obj : AbstractC12100Xa.A0p((Iterable) c51286OpT.A02, i)) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                numArr[i3] = Integer.valueOf(AnonymousClass001.A01(obj));
                i3 = i4;
            }
            for (int i5 = 0; i5 < iA00; i5++) {
                RecyclerView recyclerView3 = this.A08;
                C4K7 c4k73 = recyclerView3 != null ? recyclerView3.A0H : null;
                int iA002 = (!(c4k73 instanceof AbstractC51015OiZ) || (abstractC51015OiZ = (AbstractC51015OiZ) c4k73) == null) ? c43651vw != null ? c43651vw.A00() : A0W() : abstractC51015OiZ.A0J();
                if (i5 < iA002) {
                    try {
                        viewA00 = C43591vq.A00(c43591vq, i5);
                    } catch (IndexOutOfBoundsException unused) {
                    }
                    if (viewA00 != null) {
                        viewA00.measure(0, 0);
                        measuredWidth = viewA00.getMeasuredWidth();
                        measuredHeight = viewA00.getMeasuredHeight();
                        if (this.A0E) {
                            c43591vq.A09(viewA00);
                        }
                    }
                } else {
                    C51033Oir c51033Oir = (C51033Oir) this.A0B.get(i5 % iA002);
                    measuredWidth = c51033Oir.A02 - c51033Oir.A01;
                    measuredHeight = c51033Oir.A00 - c51033Oir.A03;
                }
                int i6 = i5 % i;
                int i7 = (i6 + 1) * c51286OpT.A01;
                int iIntValue = numArr[i6].intValue() + c51286OpT.A00;
                int i8 = measuredWidth + iIntValue;
                int i9 = (i6 * measuredHeight) + i7;
                numArr[i6] = Integer.valueOf(i8);
                this.A0B.put(i5, new C51033Oir(iIntValue, i9, i8, i9 + measuredHeight));
                int iMax = Math.max(this.A01, i8);
                this.A01 = iMax;
                if (iA00 - i5 <= i) {
                    iMax = Math.min(this.A03, iIntValue);
                }
                this.A03 = iMax;
                this.A07 = measuredHeight;
            }
            if (this.A0F && (c51033OirA00 = A00(iA00 / 2)) != null) {
                int i10 = c51033OirA00.A01;
                if (i10 < this.A00) {
                    this.A04 = 0;
                }
                this.A00 = i10;
            }
        }
        int i11 = this.A03 - super.A03;
        int i12 = this.A00;
        int i13 = (i12 < i11 || i11 <= 0) ? 0 : i12 / i11;
        int i14 = this.A04;
        SparseArray sparseArray = this.A0B;
        int size = (i13 * sparseArray.size()) + sparseArray.size();
        while (true) {
            if (i14 >= size) {
                i14 = 0;
                break;
            }
            C51033Oir c51033OirA002 = A00(i14);
            if (c51033OirA002 != null && c51033OirA002.A02 >= this.A00) {
                break;
            } else {
                i14++;
            }
        }
        this.A04 = i14;
        int i15 = size - 1;
        int i16 = i15;
        if (i14 <= i15) {
            while (true) {
                C51033Oir c51033OirA003 = A00(i16);
                if (c51033OirA003 != null && c51033OirA003.A01 <= this.A00 + super.A03) {
                    i15 = i16;
                    break;
                }
                int i17 = i16;
                i16--;
                if (i17 == i14) {
                    break;
                }
            }
        }
        int iA0W = i + i15;
        if (iA0W >= A0W()) {
            iA0W = A0W();
        }
        Integer numValueOf = Integer.valueOf(i14);
        Integer numValueOf2 = Integer.valueOf(iA0W);
        int iIntValue2 = numValueOf2.intValue();
        for (int iIntValue3 = numValueOf.intValue(); iIntValue3 < iIntValue2; iIntValue3++) {
            View viewA002 = C43591vq.A00(c43591vq, iIntValue3);
            C24750yX.A0C(viewA002);
            A0n(viewA002);
            C51033Oir c51033OirA004 = A00(iIntValue3);
            if (c51033OirA004 != null) {
                int i18 = c51033OirA004.A01;
                int i19 = i18 - this.A00;
                int i20 = c51033OirA004.A02 - i18;
                int i21 = i19 + i20;
                int i22 = c51033OirA004.A03;
                int i23 = c51033OirA004.A00 - i22;
                int i24 = i23 + i22;
                boolean z = false;
                float f = 0.0f;
                if (iIntValue3 % i < this.A02) {
                    z = true;
                    f = 1.0f;
                }
                if (viewA002.getAlpha() != f) {
                    ConcurrentMap concurrentMap = this.A0D;
                    if (!C24750yX.A0R((Float) concurrentMap.get(viewA002), f)) {
                        concurrentMap.put(viewA002, Float.valueOf(f));
                        viewA002.animate().cancel();
                        viewA002.animate().alpha(f).setDuration(80L).withEndAction(new RTF(viewA002, this, z)).start();
                    }
                }
                A0r(viewA002, i20, i23);
                AbstractC882949k.A06(viewA002, i19, i22, i21, i24);
            }
        }
        List list = c43591vq.A06;
        C24750yX.A0C(list);
        Iterator it = AbstractC12100Xa.A0m(list).iterator();
        while (it.hasNext()) {
            c43591vq.A09(((C44C) it.next()).A0I);
        }
    }

    @Override // p000X.AbstractC882949k
    public void A0h() {
        this.A0H.evictAll();
    }

    @Override // p000X.AbstractC882949k
    public void A10(C43591vq c43591vq, C43651vw c43651vw, int i, int i2) {
        int size;
        int iMin;
        int i3;
        int size2 = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            size = View.MeasureSpec.getSize(i2);
        } else {
            SparseArray sparseArray = this.A0B;
            int i4 = this.A06 - 1;
            size = sparseArray.indexOfKey(i4) >= 0 ? ((C51033Oir) sparseArray.get(i4)).A00 + this.A0C.A01 : 0;
        }
        int i5 = this.A0C.A01;
        if (size <= 0 || (i3 = this.A07) <= 0) {
            iMin = this.A06;
        } else {
            iMin = Math.min(size / i3, this.A0A);
            if (size < (i3 * iMin) + (i5 * iMin)) {
                iMin--;
            }
        }
        C26947CmB c26947CmB = this.A09;
        if (c26947CmB != null) {
            C23065AwW c23065AwW = c26947CmB.A00;
            float f = NestedScrollView.A0T;
            if (iMin != c23065AwW.A02 && c23065AwW.A0R) {
                c23065AwW.A02 = iMin;
                C23065AwW.A01(c23065AwW);
            }
        }
        super.A07.setMeasuredDimension(size2, size);
    }

    @Override // p000X.AbstractC882949k
    public void A18(RecyclerView recyclerView) {
        this.A08 = recyclerView;
    }

    @Override // p000X.AbstractC882949k
    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        int i2;
        C24750yX.A0G(c43591vq, 1);
        RecyclerView recyclerView = this.A08;
        C4K7 c4k7 = recyclerView != null ? recyclerView.A0H : null;
        if ((c4k7 instanceof AbstractC51015OiZ) && c4k7 != null && A0W() == Integer.MAX_VALUE) {
            i2 = Integer.MAX_VALUE;
        } else {
            i2 = (this.A01 + this.A0C.A00) - super.A03;
            if (i2 <= 0) {
                return 0;
            }
        }
        int i3 = this.A00;
        int i4 = i3 + i;
        if (i4 < i3) {
            this.A04 = 0;
        }
        this.A00 = i4;
        if (i4 < 0) {
            i2 = 0;
        } else {
            if (i4 <= i2) {
                i2 = i4;
            }
            if (i2 < i4) {
                this.A04 = 0;
            }
        }
        this.A00 = i2;
        A05(c43591vq, c43651vw);
        return i;
    }

    @Override // p000X.AbstractC882949k
    public C46R A1M() {
        return new C46R(-2, -2);
    }

    @Override // p000X.AbstractC882949k
    public void A1T(int i) {
        float f = RecyclerView.A1F;
        if (i < this.A00) {
            this.A04 = 0;
        }
        this.A00 = i;
    }

    @Override // p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        C24750yX.A0I(c43591vq, c43651vw);
        A05(c43591vq, c43651vw);
    }

    @Override // p000X.AbstractC882949k
    public void A1d(C43591vq c43591vq, RecyclerView recyclerView) {
        A0h();
        this.A08 = null;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1n() {
        return true;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1o() {
        return false;
    }
}
