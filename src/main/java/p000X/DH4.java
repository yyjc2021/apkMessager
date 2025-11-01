package p000X;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes6.dex */
public final class DH4 implements E73 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ ViewPager2 A01;

    public DH4(ViewPager2 viewPager2, int i) {
        this.A00 = i;
        this.A01 = viewPager2;
    }

    @Override // p000X.E73
    public final void DFm(View view, float f) {
        float f2 = -(this.A00 * f);
        if (this.A01.A02.A01 == 1) {
            view.setTranslationY(f2);
        } else {
            view.setTranslationX(f2);
        }
        view.setTranslationZ(f == 0.0f ? 1.0f : 0.0f);
    }
}
