package p000X;

import android.content.res.Resources;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.HeaderBehavior;

/* loaded from: classes8.dex */
public final class KX9 implements Runnable {
    public static final String __redex_internal_original_name = "HeaderBehavior$FlingRunnable";
    public final View A00;
    public final CoordinatorLayout A01;
    public final /* synthetic */ HeaderBehavior A02;

    public KX9(View view, CoordinatorLayout coordinatorLayout, HeaderBehavior headerBehavior) {
        this.A02 = headerBehavior;
        this.A01 = coordinatorLayout;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        HeaderBehavior headerBehavior;
        OverScroller overScroller;
        View view = this.A00;
        if (view == null || (overScroller = (headerBehavior = this.A02).A01) == null) {
            return;
        }
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        CoordinatorLayout coordinatorLayout = this.A01;
        if (zComputeScrollOffset) {
            headerBehavior.A06(coordinatorLayout, view, headerBehavior.A01.getCurrY());
            view.postOnAnimation(this);
            return;
        }
        AppBarLayout appBarLayout = (AppBarLayout) view;
        AppBarLayout.BaseBehavior.A01(coordinatorLayout, (AppBarLayout.BaseBehavior) headerBehavior, appBarLayout);
        if (appBarLayout.A0B) {
            appBarLayout.A06(appBarLayout.A05(AppBarLayout.BaseBehavior.A00(coordinatorLayout)));
        }
    }
}
