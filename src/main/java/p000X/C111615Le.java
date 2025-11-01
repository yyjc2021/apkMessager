package p000X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* renamed from: X.5Le */
/* loaded from: classes4.dex */
public final class C111615Le {
    public int A00 = -1;
    public int A01 = -1;
    public int A02 = -1;
    public ColorFilter A03;
    public boolean A04;

    public final void A00(ColorFilter colorFilter) {
        this.A03 = colorFilter;
        this.A04 = colorFilter != null;
    }

    public final void A01(Drawable drawable) {
        int i = this.A00;
        if (i != -1) {
            drawable.setAlpha(i);
        }
        if (this.A04) {
            drawable.mutate();
            drawable.setColorFilter(this.A03);
        }
        int i2 = this.A01;
        if (i2 != -1) {
            drawable.setDither(AnonymousClass001.A1N(i2));
        }
        int i3 = this.A02;
        if (i3 != -1) {
            drawable.setFilterBitmap(i3 != 0);
        }
    }
}
