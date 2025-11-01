package p000X;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class DBI implements ValueAnimator.AnimatorUpdateListener {
    public RecyclerView A00;
    public C22992Av3 A01;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.A01.A00 = C18N.A00(valueAnimator.getAnimatedValue());
        this.A00.invalidate();
    }
}
