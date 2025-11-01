package p000X;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes8.dex */
public abstract class HWD extends ViewPager {
    public float A00;
    public int A01;

    @Override // androidx.viewpager.widget.ViewPager
    public void A0Q(int i, float f, int i2) {
        super.A0Q(i, f, i2);
        this.A01 = i;
        this.A00 = f;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void A0R(int i, int i2, boolean z, boolean z2) throws Resources.NotFoundException {
        super.A0R(i, i2, z, z2);
        C0Qf c0QfA0K = A0K(i);
        if (c0QfA0K != null) {
            this.A01 = c0QfA0K.A02;
        }
    }
}
