package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes6.dex */
public final class De9 implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapViewerFragment$onViewCreated$2$onGlobalLayout$1$5";
    public final /* synthetic */ ViewPager2 A00;

    public De9(ViewPager2 viewPager2) {
        this.A00 = viewPager2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        ViewPager2 viewPager2 = this.A00;
        viewPager2.setClipToPadding(false);
        viewPager2.setClipChildren(false);
        View childAt = viewPager2.getChildAt(0);
        if (!(childAt instanceof RecyclerView) || (viewGroup = (ViewGroup) childAt) == null) {
            return;
        }
        viewGroup.setClipToPadding(false);
        viewGroup.setClipChildren(false);
    }
}
