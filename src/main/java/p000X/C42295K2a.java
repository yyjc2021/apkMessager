package p000X;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.K2a, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42295K2a implements InterfaceC11810Vv {
    public final /* synthetic */ AppBarLayout.BaseBehavior A00;
    public final /* synthetic */ AppBarLayout A01;
    public final /* synthetic */ boolean A02;

    @NeverInline
    public C42295K2a(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, boolean z) {
        this.A00 = baseBehavior;
        this.A01 = appBarLayout;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC11810Vv
    public boolean Cgv(View view) {
        AppBarLayout appBarLayout = this.A01;
        appBarLayout.A03 = AbstractC165627oS.A00(this.A02 ? 1 : 0) | AbstractC36437HSs.A03(appBarLayout.isLaidOut() ? 1 : 0) | 8;
        appBarLayout.requestLayout();
        return true;
    }
}
