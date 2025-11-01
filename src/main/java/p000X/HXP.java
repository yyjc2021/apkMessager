package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.Gallery;
import android.widget.HorizontalScrollView;
import android.widget.ViewAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class HXP {
    public static final HXP A00 = new HXP();

    /* JADX WARN: Removed duplicated region for block: B:23:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(View view, int i, int i2, boolean z) {
        boolean z2;
        int i3 = i + i2;
        if (i3 >= view.getTop()) {
            z2 = i3 < view.getBottom();
        }
        if (!z) {
            return z2;
        }
        if (!z2) {
            float f = i3;
            if (f < view.getY() || f >= view.getY() + AbstractC36435HSq.A05(view)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0157 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(View view, HXP hxp, Integer num, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        Integer num2;
        ViewGroup viewGroup;
        boolean zCanScrollHorizontally;
        int selectedItemPosition;
        int count;
        boolean z5;
        int i3;
        ?? r2 = view;
        if (r2 instanceof ViewGroup) {
            int scrollX = r2.getScrollX();
            int scrollY = r2.getScrollY();
            ViewGroup viewGroup2 = (ViewGroup) r2;
            for (int childCount = viewGroup2.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup2.getChildAt(childCount);
                if (childAt.getVisibility() == 0 && (i3 = i + scrollX) >= childAt.getLeft() && i3 < childAt.getRight() && A00(childAt, i2, scrollY, z2) && A01(childAt, hxp, num, i3 - childAt.getLeft(), (i2 + scrollY) - childAt.getTop(), true, z2, z3, z4)) {
                    break;
                }
            }
            if (z) {
                return false;
            }
            C24750yX.A0G(num, 1);
            if (z3 && (r2 instanceof RecyclerView)) {
                RecyclerView recyclerView = (RecyclerView) r2;
                AbstractC882949k abstractC882949k = recyclerView.A0K;
                if (abstractC882949k == null) {
                    return false;
                }
                Context context = recyclerView.getContext();
                AbstractC165637oT.A12(context);
                if ((abstractC882949k instanceof LinearLayoutManager) && C18N.A1X(C1CO.A03(), 72343316737304415L)) {
                    z5 = false;
                    if (((LinearLayoutManager) abstractC882949k).A1q() == 0) {
                    }
                    if (!z4) {
                    }
                    zCanScrollHorizontally = abstractC882949k.A1n();
                } else {
                    z5 = true;
                    if (!z4 && z5) {
                        return abstractC882949k.A1n() && num == (AbstractC49292Ff.A00(context) ? C0RG.A0N : C0RG.A0C);
                    }
                    zCanScrollHorizontally = abstractC882949k.A1n();
                }
            } else {
                Boolean bool = true;
                if (!bool.equals(r2.getTag(R.id._name_removed__res_0x7f0b09f9))) {
                    if (!(r2 instanceof InterfaceC44224Kt6)) {
                        if (r2 instanceof ViewPager) {
                            ViewPager viewPager = (ViewPager) r2;
                            C0X5 c0x5A0J = viewPager.A0J();
                            if (c0x5A0J == null) {
                                return false;
                            }
                            selectedItemPosition = viewPager.A0I();
                            count = c0x5A0J.A0D();
                        } else if (r2 instanceof Gallery) {
                            AdapterView adapterView = (AdapterView) r2;
                            selectedItemPosition = adapterView.getSelectedItemPosition();
                            count = adapterView.getCount();
                        } else {
                            if (r2 instanceof HorizontalScrollView) {
                                ViewGroup viewGroup3 = (ViewGroup) r2;
                                if (viewGroup3.getChildCount() < 1) {
                                    return false;
                                }
                                if (viewGroup3.getChildAt(0).getWidth() <= AbstractC36438HSt.A0J(viewGroup3, viewGroup3.getWidth())) {
                                    return false;
                                }
                                num2 = C0RG.A0C;
                                viewGroup = viewGroup3;
                            } else if (!(r2 instanceof WebView)) {
                                if (r2 instanceof ViewAnimator) {
                                    if (A00.A02(((ViewAnimator) r2).getCurrentView(), num, i, i2, r2.getScrollX(), r2.getScrollY(), z2, z3, z4)) {
                                        return true;
                                    }
                                }
                                num2 = C0RG.A0N;
                                viewGroup = r2;
                            }
                            zCanScrollHorizontally = viewGroup.canScrollHorizontally(num == num2 ? -1 : 1);
                        }
                        return num == C0RG.A0N ? selectedItemPosition > 0 : selectedItemPosition < count - 1;
                    }
                    zCanScrollHorizontally = ((InterfaceC44224Kt6) r2).ADd(num);
                }
            }
            return zCanScrollHorizontally;
        }
        if (z) {
        }
        return true;
    }

    private final boolean A02(View view, Integer num, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        int i5;
        return view != null && (i5 = i + i3) >= view.getLeft() && i5 < view.getRight() && A00(view, i2, i4, z) && A01(view, this, num, i5 - view.getLeft(), AbstractC36435HSq.A0N(view, i2 + i4), true, z, z2, z3);
    }
}
