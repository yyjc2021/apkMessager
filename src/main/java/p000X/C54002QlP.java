package p000X;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
import java.util.ArrayList;

/* renamed from: X.QlP */
/* loaded from: classes10.dex */
public final class C54002QlP {
    public final int A04;
    public final /* synthetic */ StaggeredGridLayoutManager A05;
    public ArrayList A03 = AnonymousClass001.A0t();
    public int A01 = Integer.MIN_VALUE;
    public int A00 = Integer.MIN_VALUE;
    public int A02 = 0;

    public C54002QlP(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.A05 = staggeredGridLayoutManager;
        this.A04 = i;
    }

    public static int A00(C54002QlP c54002QlP, int i, int i2, boolean z, boolean z2, boolean z3) {
        AbstractC44221ww abstractC44221ww = c54002QlP.A05.A07;
        int iA06 = abstractC44221ww.A06();
        int iA03 = abstractC44221ww.A03();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) c54002QlP.A03.get(i);
            int iA0B = abstractC44221ww.A0B(view);
            int iA08 = abstractC44221ww.A08(view);
            boolean z4 = false;
            boolean z5 = !z3 ? iA0B >= iA03 : iA0B > iA03;
            if (!z3 ? iA08 > iA06 : iA08 >= iA06) {
                z4 = true;
            }
            if (z5 && z4) {
                if (!z) {
                    if (!z2) {
                        if (iA0B >= iA06) {
                        }
                    }
                    return AbstractC882949k.A04(view);
                }
                if (z2) {
                    if (iA0B >= iA06 && iA08 <= iA03) {
                        return AbstractC882949k.A04(view);
                    }
                }
                if (iA0B >= iA06 || iA08 > iA03) {
                    return AbstractC882949k.A04(view);
                }
            }
            i += i3;
        }
        return -1;
    }

    public static void A01(C54002QlP c54002QlP) {
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02;
        ArrayList arrayList = c54002QlP.A03;
        View view = (View) arrayList.get(arrayList.size() - 1);
        C51541Ov7 c51541Ov7 = (C51541Ov7) view.getLayoutParams();
        StaggeredGridLayoutManager staggeredGridLayoutManager = c54002QlP.A05;
        c54002QlP.A00 = staggeredGridLayoutManager.A07.A08(view);
        if (c51541Ov7.A01 && (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02 = staggeredGridLayoutManager.A09.A02(c51541Ov7.A00())) != null && staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02.A00 == 1) {
            int i = c54002QlP.A00;
            int i2 = c54002QlP.A04;
            int[] iArr = staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02.A03;
            c54002QlP.A00 = i + (iArr == null ? 0 : iArr[i2]);
        }
    }

    public static void A02(C54002QlP c54002QlP) {
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02;
        View view = (View) c54002QlP.A03.get(0);
        C51541Ov7 c51541Ov7 = (C51541Ov7) view.getLayoutParams();
        StaggeredGridLayoutManager staggeredGridLayoutManager = c54002QlP.A05;
        c54002QlP.A01 = staggeredGridLayoutManager.A07.A0B(view);
        if (c51541Ov7.A01 && (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02 = staggeredGridLayoutManager.A09.A02(c51541Ov7.A00())) != null && staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02.A00 == -1) {
            int i = c54002QlP.A01;
            int i2 = c54002QlP.A04;
            int[] iArr = staggeredGridLayoutManager$LazySpanLookup$FullSpanItemA02.A03;
            c54002QlP.A01 = i - (iArr == null ? 0 : iArr[i2]);
        }
    }

    public int A03() {
        boolean z = this.A05.A0D;
        int size = this.A03.size();
        return z ? A00(this, size - 1, -1, false, false, true) : A00(this, 0, size, false, false, true);
    }

    public int A04() {
        boolean z = this.A05.A0D;
        int size = this.A03.size();
        return z ? A00(this, 0, size, false, false, true) : A00(this, size - 1, -1, false, false, true);
    }

    public int A05(int i) {
        int i2 = this.A00;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.A03.size() == 0) {
            return i;
        }
        A01(this);
        return this.A00;
    }

    public int A06(int i) {
        int i2 = this.A01;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.A03.size() == 0) {
            return i;
        }
        A02(this);
        return this.A01;
    }

    public View A07(int i, int i2) {
        View view = null;
        ArrayList arrayList = this.A03;
        int size = arrayList.size();
        int i3 = size - 1;
        if (i2 != -1) {
            while (i3 >= 0) {
                View view2 = (View) arrayList.get(i3);
                StaggeredGridLayoutManager staggeredGridLayoutManager = this.A05;
                if (staggeredGridLayoutManager.A0D && AbstractC882949k.A04(view2) >= i) {
                    break;
                }
                if (!staggeredGridLayoutManager.A0D && AbstractC882949k.A04(view2) <= i) {
                    return view;
                }
                if (!view2.hasFocusable()) {
                    break;
                }
                i3--;
                view = view2;
            }
        } else {
            int i4 = 0;
            while (i4 < size) {
                View view3 = (View) arrayList.get(i4);
                StaggeredGridLayoutManager staggeredGridLayoutManager2 = this.A05;
                if ((staggeredGridLayoutManager2.A0D && AbstractC882949k.A04(view3) <= i) || ((!staggeredGridLayoutManager2.A0D && AbstractC882949k.A04(view3) >= i) || !view3.hasFocusable())) {
                    break;
                }
                i4++;
                view = view3;
            }
        }
        return view;
    }

    public void A08() {
        this.A03.clear();
        this.A01 = Integer.MIN_VALUE;
        this.A00 = Integer.MIN_VALUE;
        this.A02 = 0;
    }

    public void A09() {
        ArrayList arrayList = this.A03;
        int size = arrayList.size();
        View view = (View) arrayList.remove(size - 1);
        C51541Ov7 c51541Ov7 = (C51541Ov7) view.getLayoutParams();
        c51541Ov7.A00 = null;
        if (((C46R) c51541Ov7).A00.A08() || c51541Ov7.A01()) {
            this.A02 -= this.A05.A07.A09(view);
        }
        if (size == 1) {
            this.A01 = Integer.MIN_VALUE;
        }
        this.A00 = Integer.MIN_VALUE;
    }

    public void A0A() {
        ArrayList arrayList = this.A03;
        View view = (View) arrayList.remove(0);
        C51541Ov7 c51541Ov7 = (C51541Ov7) view.getLayoutParams();
        c51541Ov7.A00 = null;
        if (arrayList.size() == 0) {
            this.A00 = Integer.MIN_VALUE;
        }
        if (((C46R) c51541Ov7).A00.A08() || c51541Ov7.A01()) {
            this.A02 -= this.A05.A07.A09(view);
        }
        this.A01 = Integer.MIN_VALUE;
    }

    public void A0B(View view) {
        C51541Ov7 c51541Ov7 = (C51541Ov7) view.getLayoutParams();
        c51541Ov7.A00 = this;
        ArrayList arrayList = this.A03;
        arrayList.add(view);
        this.A00 = Integer.MIN_VALUE;
        if (arrayList.size() == 1) {
            this.A01 = Integer.MIN_VALUE;
        }
        if (((C46R) c51541Ov7).A00.A08() || c51541Ov7.A01()) {
            this.A02 += this.A05.A07.A09(view);
        }
    }

    public void A0C(View view) {
        C51541Ov7 c51541Ov7 = (C51541Ov7) view.getLayoutParams();
        c51541Ov7.A00 = this;
        ArrayList arrayList = this.A03;
        arrayList.add(0, view);
        this.A01 = Integer.MIN_VALUE;
        if (arrayList.size() == 1) {
            this.A00 = Integer.MIN_VALUE;
        }
        if (((C46R) c51541Ov7).A00.A08() || c51541Ov7.A01()) {
            this.A02 += this.A05.A07.A09(view);
        }
    }
}
