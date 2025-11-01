package p000X;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes8.dex */
public final class K39 implements E73 {
    public int A00;

    @Override // p000X.E73
    public void DFm(View view, float f) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if (!(parent instanceof RecyclerView) || !(parent2 instanceof ViewPager2)) {
            throw AnonymousClass001.A0P("Expected the page view to be managed by a ViewPager2 instance.");
        }
        float f2 = this.A00 * f;
        LinearLayoutManager linearLayoutManager = ((ViewPager2) parent2).A02;
        if (linearLayoutManager.A01 == 1) {
            view.setTranslationY(f2);
            return;
        }
        if (((AbstractC882949k) linearLayoutManager).A07.getLayoutDirection() == 1) {
            f2 = -f2;
        }
        view.setTranslationX(f2);
    }
}
