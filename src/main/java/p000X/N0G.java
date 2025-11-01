package p000X;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* loaded from: classes9.dex */
public final class N0G {
    public C47779Mo3 A00;
    public final LayerDrawable A01;
    public final C46253Lv3 A02;
    public final AnonymousClass438 A03;

    public N0G() {
        AnonymousClass438 anonymousClass438 = new AnonymousClass438();
        this.A03 = anonymousClass438;
        C46253Lv3 c46253Lv3 = new C46253Lv3();
        this.A02 = c46253Lv3;
        this.A01 = new LayerDrawable(new Drawable[]{anonymousClass438, c46253Lv3});
        anonymousClass438.A01(AbstractC81593qX.A02(2.5f));
        c46253Lv3.A01(AbstractC81593qX.A02(2.5f));
        c46253Lv3.A00 = new C47778Mo2(this);
    }

    public final void A00(int i) {
        C46253Lv3 c46253Lv3 = this.A02;
        Paint paint = c46253Lv3.A04;
        if (paint.getColor() != i) {
            paint.setColor(i);
            c46253Lv3.invalidateSelf();
        }
    }
}
