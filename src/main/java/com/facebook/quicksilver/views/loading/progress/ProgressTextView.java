package com.facebook.quicksilver.views.loading.progress;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import com.facebook.widget.text.BetterTextView;
import p000X.AnonymousClass001;
import p000X.C0ID;
import p000X.C22808As2;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class ProgressTextView extends BetterTextView {
    public int A00;
    public int A01;
    public ValueAnimator A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressTextView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    public final void A00() {
        this.A00 = 0;
        this.A01 = 0;
        setText(getContext().getResources().getString(2132023019, AnonymousClass001.A1Z(this.A00)));
    }

    public final void setProgress(int i, int i2) {
        int i3;
        if (i <= this.A01 || i <= (i3 = this.A00)) {
            return;
        }
        int i4 = (i - i3) * i2;
        this.A01 = i;
        ValueAnimator valueAnimator = this.A02;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.A00, this.A01);
        this.A02 = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(i4);
        }
        ValueAnimator valueAnimator2 = this.A02;
        if (valueAnimator2 != null) {
            valueAnimator2.setInterpolator(new DecelerateInterpolator());
        }
        ValueAnimator valueAnimator3 = this.A02;
        if (valueAnimator3 != null) {
            C22808As2.A01(valueAnimator3, this, 21);
        }
        ValueAnimator valueAnimator4 = this.A02;
        if (valueAnimator4 != null) {
            C0ID.A00(valueAnimator4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }
}
