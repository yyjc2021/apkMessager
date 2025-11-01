package p000X;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;

/* loaded from: classes8.dex */
public final class K2Z implements InterfaceC11810Vv {

    /* renamed from: $t */
    public final int f2345$t;
    public final Object A00;

    public K2Z(Object obj, int i) {
        this.f2345$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    @Override // p000X.InterfaceC11810Vv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Cgv(View view) {
        C40888JWr c40888JWr;
        boolean z;
        int i;
        ViewPager2 viewPager2;
        switch (this.f2345$t) {
            case 0:
                c40888JWr = (C40888JWr) this.A00;
                z = true;
                i = ((ViewPager2) view).A00 + 1;
                viewPager2 = c40888JWr.A04;
                if (viewPager2.A0B) {
                    viewPager2.A05(i, z);
                }
                return z;
            case 1:
                c40888JWr = (C40888JWr) this.A00;
                z = true;
                i = ((ViewPager2) view).A00 - 1;
                viewPager2 = c40888JWr.A04;
                if (viewPager2.A0B) {
                }
                return z;
            default:
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.A00;
                if (swipeDismissBehavior instanceof BaseTransientBottomBar$Behavior ? view instanceof AbstractC37304Hmt : true) {
                    view.offsetLeftAndRight((swipeDismissBehavior.A02 == 0 && (view.getLayoutDirection() == 1)) ? -view.getWidth() : view.getWidth());
                    view.setAlpha(0.0f);
                    InterfaceC44362KvQ interfaceC44362KvQ = swipeDismissBehavior.A04;
                    if (interfaceC44362KvQ != null) {
                        interfaceC44362KvQ.C0z(view);
                    }
                    return true;
                }
                return z;
        }
    }
}
