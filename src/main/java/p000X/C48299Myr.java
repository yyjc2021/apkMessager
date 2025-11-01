package p000X;

import android.view.animation.Interpolator;
import android.widget.Scroller;

/* renamed from: X.Myr */
/* loaded from: classes9.dex */
public final class C48299Myr {
    public final /* synthetic */ LEK A00;
    public final /* synthetic */ MZS A01;

    public C48299Myr(LEK lek, MZS mzs) {
        this.A01 = mzs;
        this.A00 = lek;
    }

    public Scroller A00() {
        Interpolator interpolator = this.A01.A00;
        if (interpolator == null) {
            return null;
        }
        return new Scroller(this.A00.getContext(), interpolator);
    }
}
