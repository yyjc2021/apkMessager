package p000X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JaY */
/* loaded from: classes8.dex */
public abstract class AbstractC41001JaY {
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0053, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final View A00(View view, View view2, int i) {
        View viewA01;
        int nextFocusForwardId;
        if (i == 1) {
            if (view.getId() != -1) {
                C43772Kku c43772Kku = new C43772Kku(9, view, view2);
                View view3 = view;
                View view4 = null;
                while (true) {
                    viewA01 = A01(view, view4, c43772Kku);
                    if (viewA01 != null || view == view2) {
                        break;
                    }
                    Object parent = view.getParent();
                    if (parent == null || !(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                    view4 = view3;
                    view3 = view;
                }
            }
            return null;
        }
        if (i == 2 && (nextFocusForwardId = view.getNextFocusForwardId()) != -1) {
            C22397Akx c22397Akx = new C22397Akx(nextFocusForwardId, 1);
            View view5 = view;
            View view6 = null;
            while (true) {
                viewA01 = A01(view, view6, c22397Akx);
                if (viewA01 != null || view == view2) {
                    break;
                }
                Object parent2 = view.getParent();
                if (parent2 == null || !(parent2 instanceof View)) {
                    break;
                }
                view = (View) parent2;
                view6 = view5;
                view5 = view;
            }
        }
        return null;
    }

    public static final View A01(View view, View view2, Function1 function1) {
        View viewA01;
        if (AbstractC165627oS.A1Z(view, function1)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != view2 && (viewA01 = A01(childAt, view2, function1)) != null) {
                return viewA01;
            }
        }
        return null;
    }
}
