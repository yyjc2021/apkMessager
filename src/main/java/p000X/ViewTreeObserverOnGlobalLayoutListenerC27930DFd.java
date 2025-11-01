package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* renamed from: X.DFd */
/* loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC27930DFd implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f1195$t;
    public final Object A00;

    public ViewTreeObserverOnGlobalLayoutListenerC27930DFd(Object obj, int i) {
        this.f1195$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        LithoView lithoView;
        View view;
        switch (this.f1195$t) {
            case 0:
                C28367DWm c28367DWm = (C28367DWm) this.A00;
                WeakReference weakReference = c28367DWm.A03;
                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                    if (view.getMeasuredHeight() != c28367DWm.A00) {
                        view.requestLayout();
                    }
                    c28367DWm.A00 = view.getMeasuredHeight();
                    break;
                }
                break;
            case 1:
                DHY dhy = (DHY) this.A00;
                CallerContext callerContext = DHY.A0e;
                ViewGroup viewGroup = dhy.A03;
                if (viewGroup != null) {
                    ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.removeOnGlobalLayoutListener(dhy.A04);
                    }
                    dhy.A0Z = false;
                    int measuredHeight = viewGroup.getMeasuredHeight();
                    BottomSheetBehavior bottomSheetBehavior = dhy.A0S;
                    if (bottomSheetBehavior != null) {
                        if (dhy.A0I == CJ3.A02 && (lithoView = dhy.A0C) != null) {
                            bottomSheetBehavior.A0D(measuredHeight - lithoView.getMeasuredHeight(), true);
                        }
                        BottomSheetBehavior bottomSheetBehavior2 = dhy.A0S;
                        if (bottomSheetBehavior2 != null) {
                            bottomSheetBehavior2.A0B(4);
                            break;
                        }
                    }
                }
                break;
            case 2:
                AbstractC22352AkD.A1R(this.A00);
                break;
            default:
                D8V d8v = (D8V) this.A00;
                D8V.A00(d8v);
                d8v.A01.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
        }
    }
}
