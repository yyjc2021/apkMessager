package p000X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.AutoMeasureLinearLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.common.dextricks.Constants;
import com.facebook.media.attachment.Kaleidoscope;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.49k */
/* loaded from: classes3.dex */
public abstract class AbstractC882949k {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C1w5 A05;
    public C4O7 A06;
    public RecyclerView A07;
    public C44181ws A08;
    public C44181ws A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final InterfaceC88794Bz A0G;
    public final InterfaceC88794Bz A0H;

    public AbstractC882949k() {
        C44161wq c44161wq = new InterfaceC88794Bz() { // from class: X.1wq
            public C44161wq() {
            }

            @Override // p000X.InterfaceC88794Bz
            public View AeR(int i) {
                return this.A00.A0g(i);
            }

            @Override // p000X.InterfaceC88794Bz
            public int AeT(View view) {
                return this.A00.A0d(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
            }

            @Override // p000X.InterfaceC88794Bz
            public int AeW(View view) {
                return this.A00.A0c(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // p000X.InterfaceC88794Bz
            public int B4R() {
                AbstractC882949k abstractC882949k = this.A00;
                return abstractC882949k.A03 - abstractC882949k.A0Z();
            }

            @Override // p000X.InterfaceC88794Bz
            public int B4W() {
                return this.A00.A0Y();
            }
        };
        this.A0G = c44161wq;
        C44171wr c44171wr = new InterfaceC88794Bz() { // from class: X.1wr
            public C44171wr() {
            }

            @Override // p000X.InterfaceC88794Bz
            public View AeR(int i) {
                return this.A00.A0g(i);
            }

            @Override // p000X.InterfaceC88794Bz
            public int AeT(View view) {
                return this.A00.A0b(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
            }

            @Override // p000X.InterfaceC88794Bz
            public int AeW(View view) {
                return this.A00.A0e(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // p000X.InterfaceC88794Bz
            public int B4R() {
                AbstractC882949k abstractC882949k = this.A00;
                return abstractC882949k.A00 - abstractC882949k.A0X();
            }

            @Override // p000X.InterfaceC88794Bz
            public int B4W() {
                return this.A00.A0a();
            }
        };
        this.A0H = c44171wr;
        this.A08 = new C44181ws(c44161wq);
        this.A09 = new C44181ws(c44171wr);
        this.A0F = false;
        this.A0B = false;
        this.A0A = false;
        this.A0D = true;
        this.A0C = true;
    }

    public static int A01(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A02(int i, int i2, int i3, int i4, boolean z) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 < 0) {
                if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            }
            i2 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        } else {
            if (i4 < 0) {
                if (i4 != -1) {
                    if (i4 == -2) {
                        if (i2 != Integer.MIN_VALUE) {
                            i2 = 0;
                            if (i2 == 1073741824) {
                                i2 = Integer.MIN_VALUE;
                            }
                        }
                    }
                    i2 = 0;
                    i4 = 0;
                }
                i4 = iMax;
            }
            i2 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    @NeverInline
    public static int A03(View view) {
        Rect rect = ((C46R) view.getLayoutParams()).A03;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int A04(View view) {
        return ((C46R) view.getLayoutParams()).A00();
    }

    private void A05(int i) {
        if (A0g(i) != null) {
            C1w5 c1w5 = this.A05;
            int i2 = c1w5.A00;
            if (i2 == 1) {
                throw AnonymousClass001.A0P("Cannot call removeView(At) within removeView(At)");
            }
            if (i2 == 2) {
                throw AnonymousClass001.A0P("Cannot call removeView(At) within removeViewIfHidden");
            }
            try {
                int iA00 = C1w5.A00(c1w5, i);
                RecyclerView recyclerView = ((C43731w4) c1w5.A03).A00;
                View childAt = recyclerView.getChildAt(iA00);
                if (childAt != null) {
                    c1w5.A00 = 1;
                    c1w5.A01 = childAt;
                    if (c1w5.A02.A07(iA00)) {
                        C1w5.A02(childAt, c1w5);
                    }
                    View childAt2 = recyclerView.getChildAt(iA00);
                    if (childAt2 != null) {
                        recyclerView.A18(childAt2);
                        childAt2.clearAnimation();
                    }
                    recyclerView.removeViewAt(iA00);
                }
            } finally {
                c1w5.A00 = 0;
                c1w5.A01 = null;
            }
        }
    }

    public static void A06(View view, int i, int i2, int i3, int i4) {
        Rect rect = ((C46R) view.getLayoutParams()).A03;
        view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
    }

    public static void A07(View view, int i, int i2, int i3, int i4) {
        C46R c46r = (C46R) view.getLayoutParams();
        Rect rect = c46r.A03;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c46r).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) c46r).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) c46r).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c46r).bottomMargin);
    }

    @NeverInline
    public static void A08(View view, AbstractC882949k abstractC882949k, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C44C c44cA08 = RecyclerView.A08(view);
        boolean zA08 = c44cA08.A08();
        C43601vr c43601vr = abstractC882949k.A07.A13;
        if (zA08) {
            c43601vr.A03(c44cA08);
        } else {
            c43601vr.A04(c44cA08);
        }
        abstractC882949k.A05.A0A(view, layoutParams, i, c44cA08.A08());
    }

    public static void A09(View view, AbstractC882949k abstractC882949k, int i, boolean z) {
        C44C c44cA08 = RecyclerView.A08(view);
        if (z || c44cA08.A08()) {
            abstractC882949k.A07.A13.A03(c44cA08);
        } else {
            abstractC882949k.A07.A13.A04(c44cA08);
        }
        C46R c46r = (C46R) view.getLayoutParams();
        int i2 = c44cA08.A00;
        if (((i2 & 32) != 0) || c44cA08.A09 != null) {
            C43591vq c43591vq = c44cA08.A09;
            if (c43591vq != null) {
                c43591vq.A0C(c44cA08);
            } else {
                c44cA08.A00 = i2 & (-33);
            }
            abstractC882949k.A05.A0A(view, view.getLayoutParams(), i, false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = abstractC882949k.A07;
            C1w5 c1w5 = abstractC882949k.A05;
            if (parent == recyclerView) {
                int iA05 = c1w5.A05(view);
                if (i == -1) {
                    i = abstractC882949k.A05.A03();
                }
                if (iA05 == -1) {
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:", abstractC882949k.A07.A0o(), abstractC882949k.A07.indexOfChild(view)));
                }
                if (iA05 != i) {
                    AbstractC882949k abstractC882949k2 = abstractC882949k.A07.A0K;
                    View viewA0g = abstractC882949k2.A0g(iA05);
                    if (viewA0g == null) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0i("Cannot move a child from non-existing index:", abstractC882949k2.A07.toString(), iA05));
                    }
                    abstractC882949k2.A0g(iA05);
                    abstractC882949k2.A05.A08(iA05);
                    A08(viewA0g, abstractC882949k2, i);
                }
            } else {
                c1w5.A09(view, i, false);
                c46r.A01 = true;
                C4O7 c4o7 = abstractC882949k.A06;
                if (c4o7 != null && c4o7.A05 && RecyclerView.A05(view) == c4o7.A00) {
                    c4o7.A01 = view;
                }
            }
        }
        if (c46r.A02) {
            c44cA08.A0I.invalidate();
            c46r.A02 = false;
        }
    }

    public static boolean A0A(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 <= 0 || i == i3) {
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0 || (mode == 1073741824 && size == i)) {
                    return true;
                }
            } else if (size >= i) {
                return true;
            }
        }
        return false;
    }

    public int A0V() {
        C1w5 c1w5 = this.A05;
        if (c1w5 != null) {
            return c1w5.A03();
        }
        return 0;
    }

    public int A0W() {
        C4K7 c4k7;
        RecyclerView recyclerView = this.A07;
        if (recyclerView == null || (c4k7 = recyclerView.A0H) == null) {
            return 0;
        }
        return c4k7.getItemCount();
    }

    public int A0X() {
        RecyclerView recyclerView = this.A07;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public int A0Y() {
        RecyclerView recyclerView = this.A07;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public int A0Z() {
        RecyclerView recyclerView = this.A07;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public int A0a() {
        RecyclerView recyclerView = this.A07;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int A0b(View view) {
        return view.getBottom() + ((C46R) view.getLayoutParams()).A03.bottom;
    }

    public int A0c(View view) {
        return view.getLeft() - ((C46R) view.getLayoutParams()).A03.left;
    }

    public int A0d(View view) {
        return view.getRight() + ((C46R) view.getLayoutParams()).A03.right;
    }

    public int A0e(View view) {
        return view.getTop() - ((C46R) view.getLayoutParams()).A03.top;
    }

    public View A0f() {
        View focusedChild;
        RecyclerView recyclerView = this.A07;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.A05.A04.contains(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    public View A0g(int i) {
        C1w5 c1w5 = this.A05;
        if (c1w5 != null) {
            return c1w5.A06(i);
        }
        return null;
    }

    @Deprecated
    public void A0h() {
    }

    public void A0i() {
        RecyclerView recyclerView = this.A07;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    @Deprecated
    public void A0j() {
        if (this instanceof AutoMeasureLinearLayoutManager) {
            ((AutoMeasureLinearLayoutManager) this).A00 = true;
        } else {
            this.A0A = true;
        }
    }

    public void A0k(int i, int i2) {
        this.A03 = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.A04 = mode;
        if (mode == 0) {
            float f = RecyclerView.A1F;
        }
        this.A00 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.A01 = mode2;
        if (mode2 == 0) {
            float f2 = RecyclerView.A1F;
        }
    }

    public void A0l(int i, int i2) {
        int iA0V = A0V();
        if (iA0V == 0) {
            this.A07.A11(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iA0V; i7++) {
            View viewA0g = A0g(i7);
            Rect rect = this.A07.A0w;
            RecyclerView.A0L(viewA0g, rect);
            int i8 = rect.left;
            if (i8 < i5) {
                i5 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i6) {
                i6 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i4) {
                i4 = i11;
            }
        }
        this.A07.A0w.set(i5, i6, i3, i4);
        A1V(this.A07.A0w, i, i2);
    }

    public void A0m(Rect rect, View view) {
        Matrix matrix;
        Rect rect2 = ((C46R) view.getLayoutParams()).A03;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.A07 != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.A07.A0y;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public void A0n(View view) {
        A0q(view, -1);
    }

    public void A0o(View view) {
        C46R c46r = (C46R) view.getLayoutParams();
        Rect rectA0i = this.A07.A0i(view);
        int i = 0 + rectA0i.left + rectA0i.right;
        int i2 = 0 + rectA0i.top + rectA0i.bottom;
        int iA02 = A02(this.A03, this.A04, A0Y() + A0Z() + ((ViewGroup.MarginLayoutParams) c46r).leftMargin + ((ViewGroup.MarginLayoutParams) c46r).rightMargin + i, ((ViewGroup.LayoutParams) c46r).width, A1n());
        int iA022 = A02(this.A00, this.A01, A0a() + A0X() + ((ViewGroup.MarginLayoutParams) c46r).topMargin + ((ViewGroup.MarginLayoutParams) c46r).bottomMargin + i2, ((ViewGroup.LayoutParams) c46r).height, A1o());
        if (A16(view, c46r, iA02, iA022)) {
            view.measure(iA02, iA022);
        }
    }

    public void A0p(View view) {
        C1w5 c1w5 = this.A05;
        int i = c1w5.A00;
        if (i == 1) {
            throw AnonymousClass001.A0P("Cannot call removeView(At) within removeView(At)");
        }
        if (i == 2) {
            throw AnonymousClass001.A0P("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            c1w5.A00 = 1;
            c1w5.A01 = view;
            RecyclerView recyclerView = ((C43731w4) c1w5.A03).A00;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (c1w5.A02.A07(iIndexOfChild)) {
                    C1w5.A02(view, c1w5);
                }
                View childAt = recyclerView.getChildAt(iIndexOfChild);
                if (childAt != null) {
                    recyclerView.A18(childAt);
                    childAt.clearAnimation();
                }
                recyclerView.removeViewAt(iIndexOfChild);
            }
        } finally {
            c1w5.A00 = 0;
            c1w5.A01 = null;
        }
    }

    public void A0q(View view, int i) {
        A09(view, this, i, false);
    }

    public void A0r(View view, int i, int i2) {
        C46R c46r = (C46R) view.getLayoutParams();
        Rect rectA0i = this.A07.A0i(view);
        int i3 = i + rectA0i.left + rectA0i.right;
        int i4 = i2 + rectA0i.top + rectA0i.bottom;
        int iA02 = A02(this.A03, this.A04, A0Y() + A0Z() + i3, ((ViewGroup.LayoutParams) c46r).width, A1n());
        int iA022 = A02(this.A00, this.A01, A0a() + A0X() + i4, ((ViewGroup.LayoutParams) c46r).height, A1o());
        if (A16(view, c46r, iA02, iA022)) {
            view.measure(iA02, iA022);
        }
    }

    public void A0s(View view, Rect rect) {
        RecyclerView recyclerView = this.A07;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.A0i(view));
        }
    }

    public void A0t(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        C44C c44cA08 = RecyclerView.A08(view);
        if (c44cA08 == null || c44cA08.A08()) {
            return;
        }
        C1w5 c1w5 = this.A05;
        if (c1w5.A04.contains(c44cA08.A0I)) {
            return;
        }
        RecyclerView recyclerView = this.A07;
        A1X(view, accessibilityNodeInfoCompat, recyclerView.A10, recyclerView.mState);
    }

    public void A0u(View view, C43591vq c43591vq) {
        A0p(view);
        c43591vq.A09(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0034 A[PHI: r2
      0x0034: PHI (r2v3 int) = (r2v1 int), (r2v7 int) binds: [B:77:0x002f, B:67:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0v(C49J c49j, int i) {
        boolean z;
        int i2;
        int i3;
        if (this instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this;
            LinearLayoutManager.SavedState savedState = linearLayoutManager.A05;
            int i4 = -1;
            if (savedState == null || (i2 = savedState.A01) < 0) {
                LinearLayoutManager.A0K(linearLayoutManager);
                z = linearLayoutManager.A08;
                i2 = linearLayoutManager.A02;
                if (i2 == -1) {
                    i2 = 0;
                    if (z) {
                        i2 = i - 1;
                    } else {
                        i4 = 1;
                    }
                }
                for (i3 = 0; i3 < linearLayoutManager.A00 && i2 >= 0 && i2 < i; i3++) {
                    c49j.A7K(i2, 0);
                    i2 += i4;
                }
                return;
            }
            z = savedState.A02;
            if (!z) {
            }
            while (i3 < linearLayoutManager.A00) {
                c49j.A7K(i2, 0);
                i2 += i4;
            }
        }
    }

    public void A0w(C43591vq c43591vq) {
        int iA0V = A0V();
        while (true) {
            iA0V--;
            if (iA0V < 0) {
                return;
            }
            View viewA0g = A0g(iA0V);
            C44C c44cA08 = RecyclerView.A08(viewA0g);
            if (!c44cA08.A09()) {
                if ((c44cA08.A00 & 4) == 0 || c44cA08.A08() || this.A07.A0H.A00) {
                    A0g(iA0V);
                    this.A05.A08(iA0V);
                    c43591vq.A0A(viewA0g);
                    this.A07.A13.A04(c44cA08);
                } else {
                    A05(iA0V);
                    c43591vq.A0B(c44cA08);
                }
            }
        }
    }

    public void A0x(C43591vq c43591vq) {
        int iA0V = A0V();
        while (true) {
            iA0V--;
            if (iA0V < 0) {
                return;
            }
            if (!RecyclerView.A08(A0g(iA0V)).A09()) {
                A0z(c43591vq, iA0V);
            }
        }
    }

    public void A0y(C43591vq c43591vq) {
        ArrayList arrayList = c43591vq.A04;
        int size = arrayList.size();
        for (int i = size - 1; i >= 0; i--) {
            View view = ((C44C) arrayList.get(i)).A0I;
            C44C c44cA08 = RecyclerView.A08(view);
            if (!c44cA08.A09()) {
                c44cA08.A07(false);
                if ((c44cA08.A00 & 256) != 0) {
                    this.A07.removeDetachedView(view, false);
                }
                C4FK c4fk = this.A07.A0J;
                if (c4fk != null) {
                    c4fk.A0A(c44cA08);
                }
                c44cA08.A07(true);
                C44C c44cA082 = RecyclerView.A08(view);
                c44cA082.A09 = null;
                c44cA082.A0G = false;
                c44cA082.A00 &= -33;
                c43591vq.A0B(c44cA082);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = c43591vq.A03;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.A07.invalidate();
        }
    }

    public void A0z(C43591vq c43591vq, int i) {
        View viewA0g = A0g(i);
        A05(i);
        c43591vq.A09(viewA0g);
    }

    public void A10(C43591vq c43591vq, C43651vw c43651vw, int i, int i2) {
        this.A07.A11(i, i2);
    }

    public void A11(C4O7 c4o7) {
        C4O7 c4o72 = this.A06;
        if (c4o72 != null && c4o7 != c4o72 && c4o72.A05) {
            c4o72.A02();
        }
        this.A06 = c4o7;
        RecyclerView recyclerView = this.A07;
        RunnableC43631vu runnableC43631vu = recyclerView.mViewFlinger;
        runnableC43631vu.A06.removeCallbacks(runnableC43631vu);
        runnableC43631vu.A01.abortAnimation();
        if (c4o7.A06) {
            String strA0X = AnonymousClass001.A0X(c4o7);
            Log.w("RecyclerView", AbstractC10760Rg.A12("An instance of ", strA0X, " was started more than once. Each instance of", strA0X, " is intended to only be used once. You should create a new instance for each use."));
        }
        c4o7.A03 = recyclerView;
        c4o7.A02 = this;
        int i = c4o7.A00;
        if (i == -1) {
            throw AnonymousClass001.A0L("Invalid target position");
        }
        recyclerView.mState.A06 = i;
        c4o7.A05 = true;
        c4o7.A04 = true;
        c4o7.A01 = recyclerView.A0K.A17(i);
        c4o7.A01();
        c4o7.A03.mViewFlinger.A00();
        c4o7.A06 = true;
    }

    public final void A12(boolean z) {
        if (z != this.A0C) {
            this.A0C = z;
            this.A02 = 0;
            RecyclerView recyclerView = this.A07;
            if (recyclerView != null) {
                recyclerView.A10.A08();
            }
        }
    }

    public boolean A13(Rect rect, View view, RecyclerView recyclerView, boolean z) {
        return A14(rect, view, recyclerView, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A14(Rect rect, View view, RecyclerView recyclerView, boolean z, boolean z2) {
        if (this instanceof C48H) {
            return false;
        }
        int iA0Y = A0Y();
        int iA0a = A0a();
        int iA0Z = this.A03 - A0Z();
        int iA0X = this.A00 - A0X();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iA0Y;
        int iMin = Math.min(0, i);
        int i2 = top - iA0a;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - iA0Z;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - iA0X);
        if (this.A07.getLayoutDirection() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        int i4 = new int[]{iMax, iMin2}[0];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iA0Y2 = A0Y();
                int iA0a2 = A0a();
                int iA0Z2 = this.A03 - A0Z();
                int iA0X2 = this.A00 - A0X();
                Rect rect2 = this.A07.A0w;
                RecyclerView.A0L(focusedChild, rect2);
                if (rect2.left - i4 < iA0Z2 && rect2.right - i4 > iA0Y2 && rect2.top - iMin2 < iA0X2 && rect2.bottom - iMin2 > iA0a2) {
                }
            }
        } else if (i4 != 0 || iMin2 != 0) {
            if (z) {
                recyclerView.scrollBy(i4, iMin2);
                return true;
            }
            recyclerView.A13(i4, iMin2);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00af A[PHI: r5
      0x00af: PHI (r5v6 int) = (r5v3 int), (r5v11 int) binds: [B:148:0x00a0, B:124:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A15(Bundle bundle, C43591vq c43591vq, C43651vw c43651vw, int i) {
        int iA0a;
        int iA0Y;
        float f;
        int itemCount = 0;
        if (this.A07 != null) {
            int iHeight = this.A00;
            int iWidth = this.A03;
            Rect rect = new Rect();
            if (this.A07.getMatrix().isIdentity() && this.A07.getGlobalVisibleRect(rect)) {
                iHeight = rect.height();
                iWidth = rect.width();
            }
            if (i == 4096) {
                iA0a = this.A07.canScrollVertically(1) ? (iHeight - A0a()) - A0X() : 0;
                if (this.A07.canScrollHorizontally(1)) {
                    iA0Y = (iWidth - A0Y()) - A0Z();
                }
                if (iA0a == 0) {
                    if (bundle == null) {
                    }
                    if (Float.compare(f, Float.POSITIVE_INFINITY) == 0) {
                    }
                }
            } else if (i == 8192) {
                iA0a = this.A07.canScrollVertically(-1) ? -((iHeight - A0a()) - A0X()) : 0;
                iA0Y = this.A07.canScrollHorizontally(-1) ? -((iWidth - A0Y()) - A0Z()) : 0;
                if (iA0a == 0 || iA0Y != 0) {
                    if (bundle == null) {
                        f = bundle.getFloat("androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT", 1.0f);
                        if (f < 0.0f) {
                            float f2 = RecyclerView.A1F;
                            return false;
                        }
                    } else {
                        f = 1.0f;
                    }
                    if (Float.compare(f, Float.POSITIVE_INFINITY) == 0) {
                        if (Float.compare(1.0f, f) != 0 && Float.compare(0.0f, f) != 0) {
                            iA0Y = (int) (iA0Y * f);
                            iA0a = (int) (iA0a * f);
                        }
                        this.A07.A15(iA0Y, iA0a, Integer.MIN_VALUE, true);
                        return true;
                    }
                    RecyclerView recyclerView = this.A07;
                    C4K7 c4k7 = recyclerView.A0H;
                    if (c4k7 != null) {
                        if (i == 4096) {
                            itemCount = c4k7.getItemCount() - 1;
                        } else if (i != 8192) {
                            return true;
                        }
                        recyclerView.A0z(itemCount);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean A16(View view, C46R c46r, int i, int i2) {
        return (!view.isLayoutRequested() && this.A0D && A0A(view.getWidth(), i, ((ViewGroup.LayoutParams) c46r).width) && A0A(view.getHeight(), i2, ((ViewGroup.LayoutParams) c46r).height)) ? false : true;
    }

    public View A17(int i) {
        int iA0V = A0V();
        for (int i2 = 0; i2 < iA0V; i2++) {
            View viewA0g = A0g(i2);
            C44C c44cA08 = RecyclerView.A08(viewA0g);
            if (c44cA08 != null) {
                int i3 = c44cA08.A05;
                if (i3 == -1) {
                    i3 = c44cA08.A04;
                }
                if (i3 == i && !c44cA08.A09() && (this.A07.mState.A08 || !c44cA08.A08())) {
                    return viewA0g;
                }
            }
        }
        return null;
    }

    public void A18(RecyclerView recyclerView) {
    }

    public boolean A19(int i, Bundle bundle) {
        RecyclerView recyclerView = this.A07;
        return A15(bundle, recyclerView.A10, recyclerView.mState, i);
    }

    public int A1A(C43591vq c43591vq, C43651vw c43651vw) {
        if (!(this instanceof GridLayoutManager)) {
            RecyclerView recyclerView = this.A07;
            if (recyclerView == null || recyclerView.A0H == null || !A1n()) {
                return 1;
            }
            return this.A07.A0H.getItemCount();
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this;
        if (((LinearLayoutManager) gridLayoutManager).A01 == 1) {
            return Math.min(gridLayoutManager.A02, gridLayoutManager.A0W());
        }
        int iA00 = c43651vw.A00();
        if (iA00 < 1) {
            return 0;
        }
        return GridLayoutManager.A0E(gridLayoutManager, c43591vq, c43651vw, iA00 - 1) + 1;
    }

    public int A1B(C43591vq c43591vq, C43651vw c43651vw) {
        if (!(this instanceof GridLayoutManager)) {
            RecyclerView recyclerView = this.A07;
            if (recyclerView == null || recyclerView.A0H == null || !A1o()) {
                return 1;
            }
            return this.A07.A0H.getItemCount();
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this;
        if (((LinearLayoutManager) gridLayoutManager).A01 == 0) {
            return Math.min(gridLayoutManager.A02, gridLayoutManager.A0W());
        }
        int iA00 = c43651vw.A00();
        if (iA00 < 1) {
            return 0;
        }
        return GridLayoutManager.A0E(gridLayoutManager, c43591vq, c43651vw, iA00 - 1) + 1;
    }

    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        return 0;
    }

    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        return 0;
    }

    public int A1E(C43651vw c43651vw) {
        if (this instanceof LinearLayoutManager) {
            return LinearLayoutManager.A0B((LinearLayoutManager) this, c43651vw);
        }
        return 0;
    }

    public int A1F(C43651vw c43651vw) {
        if (this instanceof LinearLayoutManager) {
            return LinearLayoutManager.A0C((LinearLayoutManager) this, c43651vw);
        }
        return 0;
    }

    public int A1G(C43651vw c43651vw) {
        if (this instanceof LinearLayoutManager) {
            return LinearLayoutManager.A0D((LinearLayoutManager) this, c43651vw);
        }
        return 0;
    }

    public int A1H(C43651vw c43651vw) {
        return 0;
    }

    public int A1I(C43651vw c43651vw) {
        return 0;
    }

    public int A1J(C43651vw c43651vw) {
        return 0;
    }

    public Parcelable A1K() {
        return null;
    }

    public View A1L(View view, C43591vq c43591vq, C43651vw c43651vw, int i) {
        return null;
    }

    public C46R A1M() {
        int i;
        C64K c64k;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this;
        if (!(linearLayoutManager instanceof GridLayoutManager)) {
            return new C46R(-2, -2);
        }
        if (linearLayoutManager.A01 == 0) {
            i = -1;
            c64k = new C64K(-2, -1);
        } else {
            i = -1;
            c64k = new C64K(-1, -2);
        }
        c64k.A00 = i;
        c64k.A01 = 0;
        return c64k;
    }

    public C46R A1N(Context context, AttributeSet attributeSet) {
        if (!(this instanceof GridLayoutManager)) {
            return new C46R(context, attributeSet);
        }
        C64K c64k = new C64K(context, attributeSet);
        c64k.A00 = -1;
        c64k.A01 = 0;
        return c64k;
    }

    public C46R A1O(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C46R ? new C46R((C46R) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C46R((ViewGroup.MarginLayoutParams) layoutParams) : new C46R(layoutParams);
    }

    public void A1P() {
        if (this instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) this;
            gridLayoutManager.A03.A01.clear();
            gridLayoutManager.A03.A00.clear();
        }
    }

    public void A1Q(int i) {
        RecyclerView recyclerView = this.A07;
        if (recyclerView != null) {
            int iA03 = recyclerView.A0E.A03();
            for (int i2 = 0; i2 < iA03; i2++) {
                recyclerView.A0E.A06(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void A1R(int i) {
        RecyclerView recyclerView = this.A07;
        if (recyclerView != null) {
            recyclerView.A0v(i);
        }
    }

    public void A1S(int i) {
    }

    public void A1T(int i) {
        float f = RecyclerView.A1F;
    }

    public void A1U(int i, int i2) {
        if (this instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) this;
            gridLayoutManager.A03.A01.clear();
            gridLayoutManager.A03.A00.clear();
        }
    }

    public void A1V(Rect rect, int i, int i2) {
        int iWidth = rect.width() + A0Y() + A0Z();
        int iHeight = rect.height() + A0a() + A0X();
        this.A07.setMeasuredDimension(A01(i, iWidth, this.A07.getMinimumWidth()), A01(i2, iHeight, this.A07.getMinimumHeight()));
    }

    public void A1W(Parcelable parcelable) {
    }

    public void A1X(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, C43591vq c43591vq, C43651vw c43651vw) {
        C11760Vo c11760VoA00;
        if (this instanceof C48H) {
            ViewPager2 viewPager2 = ((C48H) this).A00.A09.A04;
            c11760VoA00 = C11760Vo.A00(viewPager2.A02.A01 == 1 ? A04(view) : 0, 1, viewPager2.A02.A01 == 1 ? 0 : A04(view), 1, false, false);
        } else {
            c11760VoA00 = C11760Vo.A00(A1o() ? A04(view) : 0, 1, A1n() ? A04(view) : 0, 1, false, false);
        }
        accessibilityNodeInfoCompat.A0H(c11760VoA00);
    }

    public void A1Y(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.A07;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.A07.canScrollVertically(-1) && !this.A07.canScrollHorizontally(-1) && !this.A07.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        C4K7 c4k7 = this.A07.A0H;
        if (c4k7 != null) {
            accessibilityEvent.setItemCount(c4k7.getItemCount());
        }
    }

    public void A1Z(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, C43591vq c43591vq, C43651vw c43651vw) {
        if (this.A07.canScrollVertically(-1) || this.A07.canScrollHorizontally(-1)) {
            accessibilityNodeInfoCompat.A08(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
            accessibilityNodeInfoCompat.A02.setScrollable(true);
            AccessibilityNodeInfoCompat.A02(accessibilityNodeInfoCompat, 67108864, true);
        }
        if (this.A07.canScrollVertically(1) || this.A07.canScrollHorizontally(1)) {
            accessibilityNodeInfoCompat.A08(4096);
            accessibilityNodeInfoCompat.A02.setScrollable(true);
            AccessibilityNodeInfoCompat.A02(accessibilityNodeInfoCompat, 67108864, true);
        }
        accessibilityNodeInfoCompat.A02.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(A1B(c43591vq, c43651vw), A1A(c43591vq, c43651vw), false, 0));
    }

    public void A1a(C4K7 c4k7) {
    }

    public void A1b(C49J c49j, C43651vw c43651vw, int i, int i2) {
        int i3;
        if (this instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this;
            if (linearLayoutManager.A01 != 0) {
                i = i2;
            }
            if (linearLayoutManager.A0V() == 0 || i == 0) {
                return;
            }
            linearLayoutManager.A1x();
            LinearLayoutManager.A0L(linearLayoutManager, c43651vw, i > 0 ? 1 : -1, Math.abs(i), true);
            C44441xN c44441xN = linearLayoutManager.A04;
            if (!(linearLayoutManager instanceof GridLayoutManager)) {
                int i4 = c44441xN.A01;
                if (i4 < 0 || i4 >= c43651vw.A00()) {
                    return;
                }
                c49j.A7K(i4, Math.max(0, c44441xN.A08));
                return;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) linearLayoutManager;
            int iA00 = gridLayoutManager.A02;
            for (int i5 = 0; i5 < gridLayoutManager.A02 && (i3 = c44441xN.A01) >= 0 && i3 < c43651vw.A00() && iA00 > 0; i5++) {
                c49j.A7K(i3, Math.max(0, c44441xN.A08));
                iA00 -= gridLayoutManager.A03.A00(i3);
                c44441xN.A01 += c44441xN.A03;
            }
        }
    }

    public abstract void A1c(C43591vq c43591vq, C43651vw c43651vw);

    public void A1d(C43591vq c43591vq, RecyclerView recyclerView) {
        A0h();
    }

    public void A1e(C43651vw c43651vw) {
    }

    public void A1f(C43651vw c43651vw, RecyclerView recyclerView, int i) {
        Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
    }

    public void A1g(RecyclerView recyclerView, int i, int i2) {
    }

    public void A1h(RecyclerView recyclerView, int i, int i2) {
    }

    public void A1i(RecyclerView recyclerView, int i, int i2) {
    }

    public void A1j(String str) {
        RecyclerView recyclerView = this.A07;
        if (recyclerView != null) {
            if (recyclerView.A04 > 0 || recyclerView.A02 > 0) {
                recyclerView.A1M(str);
            }
        }
    }

    public boolean A1k() {
        return this.A0A;
    }

    public boolean A1l() {
        if (this instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) this).A07;
        }
        return false;
    }

    public boolean A1m() {
        return false;
    }

    public abstract boolean A1n();

    public abstract boolean A1o();

    public boolean A1p(C46R c46r) {
        return c46r != null;
    }
}
