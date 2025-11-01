package p000X;

import android.content.res.Resources;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.K2b, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42296K2b implements InterfaceC11810Vv {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ CoordinatorLayout A02;
    public final /* synthetic */ AppBarLayout.BaseBehavior A03;
    public final /* synthetic */ AppBarLayout A04;

    @NeverInline
    public C42296K2b(View view, CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, int i) {
        this.A03 = baseBehavior;
        this.A02 = coordinatorLayout;
        this.A04 = appBarLayout;
        this.A01 = view;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC11810Vv
    public boolean Cgv(View view) throws Resources.NotFoundException {
        AppBarLayout.BaseBehavior baseBehavior = this.A03;
        CoordinatorLayout coordinatorLayout = this.A02;
        AppBarLayout appBarLayout = this.A04;
        View view2 = this.A01;
        int i = this.A00;
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 0;
        iArrA1Z[1] = 0;
        baseBehavior.A07(view2, coordinatorLayout, appBarLayout, iArrA1Z, i);
        return true;
    }
}
