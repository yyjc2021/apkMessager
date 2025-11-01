package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.facebook.orca.R;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass523;
import p000X.C37377HpA;
import p000X.C41669JlS;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class AppCompatSeekBar extends SeekBar {
    public final C37377HpA A00;

    public AppCompatSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr._name_removed__res_0x7f040bbf);
        AnonymousClass523.A03(getContext(), this);
        C37377HpA c37377HpA = new C37377HpA();
        ((C41669JlS) c37377HpA).A01 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37377HpA.A00 = null;
        c37377HpA.A01 = null;
        c37377HpA.A04 = false;
        c37377HpA.A05 = false;
        c37377HpA.A03 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c37377HpA;
        c37377HpA.A02(attributeSet, R.attr._name_removed__res_0x7f040bbf);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C37377HpA c37377HpA = this.A00;
        Drawable drawable = c37377HpA.A02;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        SeekBar seekBar = c37377HpA.A03;
        if (drawable.setState(seekBar.getDrawableState())) {
            seekBar.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.A00.A02;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C37377HpA c37377HpA = this.A00;
        if (c37377HpA.A02 != null) {
            int max = c37377HpA.A03.getMax();
            if (max > 1) {
                int intrinsicWidth = c37377HpA.A02.getIntrinsicWidth();
                int intrinsicHeight = c37377HpA.A02.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                c37377HpA.A02.setBounds(-i, -i2, i, i2);
                float fA0J = AbstractC36438HSt.A0J(r6, r6.getWidth()) / max;
                int iSave = canvas.save();
                canvas.translate(r6.getPaddingLeft(), r6.getHeight() / 2);
                int i3 = 0;
                do {
                    c37377HpA.A02.draw(canvas);
                    canvas.translate(fA0J, 0.0f);
                    i3++;
                } while (i3 <= max);
                canvas.restoreToCount(iSave);
            }
        }
    }
}
