package p000X;

import android.content.Context;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.4BM */
/* loaded from: classes3.dex */
public final class C4BM extends RecyclerView implements C0KX {
    public static final int[] A08 = {0, 0};
    public C0U5 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public C26088CRg A04;
    public ArrayList A05;
    public boolean A06;
    public final C0B7 A07;

    public C4BM(Context context) {
        super(context, null);
        this.A04 = null;
        this.A03 = true;
        this.A01 = false;
        this.A02 = true;
        this.A07 = new C0B7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C26088CRg A00(ViewParent viewParent) {
        if (viewParent instanceof View) {
            Object tag = ((View) viewParent).getTag();
            if (tag instanceof C26088CRg) {
                return (C26088CRg) tag;
            }
        }
        if (viewParent != 0) {
            return A00(viewParent.getParent());
        }
        return null;
    }

    private void A01(int[] iArr, int i, int i2, int i3) {
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        RecyclerView.A0K(null, this, i, i2);
        this.A06 = true;
        ArrayList arrayList = this.A05;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC89334Eq) it.next()).A06(this, 1);
            }
        }
        int scrollY2 = getScrollY() - scrollY;
        int scrollX2 = getScrollX() - scrollX;
        if (iArr != null) {
            iArr[0] = iArr[0] + scrollX2;
            iArr[1] = iArr[1] + scrollY2;
        }
        C07510Be.A02(RecyclerView.A07(this), A08, iArr, 0, scrollX2, 0, scrollY2, i3);
    }

    public static boolean A02(ViewParent viewParent) {
        if (viewParent instanceof InterfaceC30056E6t) {
            return ((View) ((InterfaceC30056E6t) viewParent)).isEnabled();
        }
        if (viewParent != null) {
            return A02(viewParent.getParent());
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int A0g() {
        if (this.A06) {
            return 1;
        }
        return super.A05;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A1J(AbstractC89334Eq abstractC89334Eq) {
        ArrayList arrayList = this.A05;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A05 = arrayList;
        }
        arrayList.add(abstractC89334Eq);
        super.A1J(abstractC89334Eq);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A1K(AbstractC89334Eq abstractC89334Eq) {
        ArrayList arrayList = this.A05;
        if (arrayList != null) {
            arrayList.remove(abstractC89334Eq);
        }
        super.A1K(abstractC89334Eq);
    }

    public void A1R(boolean z) {
        boolean z2 = this.A02;
        if (z2 != z) {
            this.A02 = z;
            if (z2) {
                this.A00 = C0AH.A01(this);
            }
            if (!this.A02) {
                C0AH.A0B(this, new C36969HgJ(this, this));
            } else {
                C0AH.A0B(this, this.A00);
                this.A00 = null;
            }
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public void CGz(View view, int[] iArr, int i, int i2, int i3) {
        RecyclerView.A07(this).A08(iArr, A08, i, i2, i3);
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH0(View view, int i, int i2, int i3, int i4, int i5) {
        A01(null, i3, i4, i5);
    }

    @Override // p000X.C0KX
    public void CH1(View view, int[] iArr, int i, int i2, int i3, int i4, int i5) {
        A01(iArr, i3, i4, i5);
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH2(View view, View view2, int i, int i2) {
        C0B7 c0b7 = this.A07;
        if (i2 == 1) {
            c0b7.A00 = i;
        } else {
            c0b7.A01 = i;
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public boolean CW0(View view, View view2, int i, int i2) {
        if (!(view2 instanceof InterfaceC60075U6m)) {
            return false;
        }
        A1R(false);
        return true;
    }

    @Override // p000X.InterfaceC09240Jp
    public void CX3(View view, int i) {
        A1R(true);
        C0B7 c0b7 = this.A07;
        if (i == 1) {
            c0b7.A00 = 0;
        } else {
            c0b7.A01 = 0;
        }
        if (A0g() == 1) {
            this.A06 = false;
            ArrayList arrayList = this.A05;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC89334Eq) it.next()).A06(this, 0);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00f1 A[ADDED_TO_REGION] */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        View viewFindFocus;
        View viewFindNextFocus;
        LinearLayoutManager linearLayoutManager;
        AbstractC882949k abstractC882949k;
        boolean z;
        boolean z2;
        int i2;
        int iA1t;
        int i3;
        if (!super.dispatchKeyEvent(keyEvent)) {
            AbstractC882949k abstractC882949k2 = this.A0K;
            int i4 = 0;
            if (abstractC882949k2 != null && keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (abstractC882949k2.A1o()) {
                    if (keyCode == 92 || keyCode == 93) {
                        int measuredHeight = getMeasuredHeight();
                        if (keyCode != 93) {
                            measuredHeight = -measuredHeight;
                        }
                        A14(0, measuredHeight, Integer.MIN_VALUE);
                        return true;
                    }
                } else if (abstractC882949k2.A1n() && (keyCode == 92 || keyCode == 93)) {
                    int measuredWidth = getMeasuredWidth();
                    if (keyCode != 93) {
                        measuredWidth = -measuredWidth;
                    }
                    A14(measuredWidth, 0, Integer.MIN_VALUE);
                    return true;
                }
                C4K7 c4k7 = this.A0H;
                if (c4k7 != null && (abstractC882949k2.A1o() || abstractC882949k2.A1n())) {
                    AbstractC882949k abstractC882949k3 = this.A0K;
                    boolean z3 = false;
                    if (abstractC882949k3 != null) {
                        if (abstractC882949k3 instanceof LinearLayoutManager) {
                            z3 = ((LinearLayoutManager) abstractC882949k3).A07;
                        } else if (abstractC882949k3 instanceof StaggeredGridLayoutManager) {
                            z3 = ((StaggeredGridLayoutManager) abstractC882949k3).A0D;
                        }
                    }
                    int itemCount = c4k7.getItemCount();
                    if (keyCode == 122) {
                        if (z3) {
                        }
                        A0z(i4);
                    } else if (keyCode == 123) {
                        if (!z3) {
                            i4 = itemCount;
                        }
                        A0z(i4);
                    }
                }
                switch (keyCode) {
                    case 19:
                        i = 33;
                        viewFindFocus = findFocus();
                        if (viewFindFocus == this) {
                            viewFindFocus = null;
                        }
                        viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
                        if (viewFindNextFocus != null && viewFindNextFocus != this) {
                        }
                        if (c4k7 != null && (abstractC882949k2 instanceof LinearLayoutManager)) {
                            linearLayoutManager = (LinearLayoutManager) abstractC882949k2;
                            abstractC882949k = this.A0K;
                            z = false;
                            if (abstractC882949k != null) {
                                if (abstractC882949k instanceof LinearLayoutManager) {
                                    z = ((LinearLayoutManager) abstractC882949k).A07;
                                } else if (abstractC882949k instanceof StaggeredGridLayoutManager) {
                                    z = ((StaggeredGridLayoutManager) abstractC882949k).A0D;
                                }
                            }
                            z2 = !linearLayoutManager.A1o() && (keyCode == 20 || keyCode == 19);
                            boolean z4 = !linearLayoutManager.A1n() && (keyCode == 21 || keyCode == 22);
                            if (!z2 || z4) {
                                if (keyCode != 20 || keyCode == 22) {
                                    i2 = z ? -1 : 1;
                                    iA1t = linearLayoutManager.A1t();
                                } else {
                                    i2 = z ? 1 : -1;
                                    iA1t = linearLayoutManager.A1r();
                                }
                                i3 = iA1t + i2;
                                if (i3 >= 0 && i3 < c4k7.getItemCount()) {
                                    A0z(i3);
                                    break;
                                }
                            }
                        }
                        break;
                    case 20:
                        i = 130;
                        viewFindFocus = findFocus();
                        if (viewFindFocus == this) {
                        }
                        viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
                        if (viewFindNextFocus != null) {
                        }
                        if (c4k7 != null) {
                            linearLayoutManager = (LinearLayoutManager) abstractC882949k2;
                            abstractC882949k = this.A0K;
                            z = false;
                            if (abstractC882949k != null) {
                            }
                            if (linearLayoutManager.A1o()) {
                                if (linearLayoutManager.A1n()) {
                                    if (!z2) {
                                        if (keyCode != 20) {
                                            if (z) {
                                            }
                                            iA1t = linearLayoutManager.A1t();
                                            i3 = iA1t + i2;
                                            if (i3 >= 0) {
                                                A0z(i3);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            break;
                        }
                        break;
                    case 21:
                        i = 17;
                        viewFindFocus = findFocus();
                        if (viewFindFocus == this) {
                        }
                        viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
                        if (viewFindNextFocus != null) {
                        }
                        if (c4k7 != null) {
                        }
                        break;
                    case 22:
                        i = 66;
                        viewFindFocus = findFocus();
                        if (viewFindFocus == this) {
                        }
                        viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
                        if (viewFindNextFocus != null) {
                        }
                        if (c4k7 != null) {
                        }
                        break;
                    default:
                        if (c4k7 != null) {
                        }
                        break;
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A07;
        return c0b7.A01 | c0b7.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001c  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isNestedScrollingEnabled() {
        C26088CRg c26088CRg = this.A04;
        if (c26088CRg != null) {
            AbstractC882949k abstractC882949k = this.A0K;
            if (abstractC882949k instanceof LinearLayoutManager) {
                if (c26088CRg.A00 != ((LinearLayoutManager) abstractC882949k).A01 || !this.A02 || !this.A03) {
                    return false;
                }
            } else if (c26088CRg != null) {
            }
            AbstractC882949k abstractC882949k2 = this.A0K;
            if ((abstractC882949k2 instanceof StaggeredGridLayoutManager) && c26088CRg.A00 != ((StaggeredGridLayoutManager) abstractC882949k2).A02) {
                return false;
            }
        }
        return RecyclerView.A07(this).A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.A03) {
            if (motionEvent.getAction() == 2) {
                z = this.A01;
            }
            return !super.onInterceptTouchEvent(motionEvent);
        }
        z = this.A02;
        if (!z) {
            return false;
        }
        if (!super.onInterceptTouchEvent(motionEvent)) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A04 = A00(getParent());
        this.A01 = A02(getParent());
        boolean z2 = true;
        if (!canScrollVertically(1) && !canScrollVertically(-1) && !canScrollHorizontally(1) && !canScrollHorizontally(-1)) {
            z2 = false;
        }
        this.A03 = z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        dispatchNestedFling(f, f2, z);
        if (!A1Q((int) (-f), (int) (-f2))) {
            return false;
        }
        this.A06 = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0012  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int iA05 = C0DX.A05(2042593405);
        if (this.A02) {
            z = super.onTouchEvent(motionEvent);
        }
        C0DX.A0B(235934794, iA05);
        return z;
    }
}
