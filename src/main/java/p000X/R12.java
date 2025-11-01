package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes10.dex */
public final class R12 implements C4Z5 {
    public final /* synthetic */ ViewPager2 A00;

    public R12(ViewPager2 viewPager2) {
        this.A00 = viewPager2;
    }

    @Override // p000X.C4Z5
    public void BuK(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width != -1 || layoutParams.height != -1) {
            throw AnonymousClass001.A0P("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    @Override // p000X.C4Z5
    public void BuL(View view) {
    }
}
