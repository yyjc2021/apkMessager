package com.facebook.browser.lite.chrome.widgets.progressbar;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;

/* loaded from: classes8.dex */
public class BrowserLiteProgressBar extends ProgressBar {
    public ObjectAnimator A00;
    public int A01;
    public Paint A02;
    public Rect A03;

    public BrowserLiteProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A02 = paintA0U;
        AbstractC36435HSq.A1R(paintA0U);
        AbstractC36436HSr.A0w(getContext(), this.A02, C01872._name_removed__res_0x7f180008);
        this.A01 = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19007f);
        this.A00 = new ObjectAnimator();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        Paint paint;
        Rect rect = this.A03;
        if (rect != null && (paint = this.A02) != null) {
            canvas.drawRect(rect, paint);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Rect rectA0Y = this.A03;
        if (rectA0Y == null) {
            rectA0Y = AbstractC36435HSq.A0Y();
            this.A03 = rectA0Y;
        }
        rectA0Y.set(0, 0, getMeasuredWidth(), this.A01);
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        super.setProgress(i == 100 ? 0 : Math.max(i, 5));
    }

    public BrowserLiteProgressBar(Context context) {
        super(context);
        A00();
    }

    public BrowserLiteProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
