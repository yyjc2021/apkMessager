package com.facebook.messaging.business.vstacked;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.facebook.orca.R$color.C01872;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;

/* loaded from: classes8.dex */
public class VStackedCoverItemImageView extends ImageView {
    public final Paint A00;

    public VStackedCoverItemImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = AbstractC36435HSq.A0U();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.A00;
        AbstractC36436HSr.A0w(getContext(), paint, C01872._name_removed__res_0x7f180007);
        canvas.drawPaint(paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, (int) (size / 1.9d));
    }

    public VStackedCoverItemImageView(Context context) {
        super(context);
        this.A00 = AbstractC36435HSq.A0U();
    }

    public VStackedCoverItemImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = AbstractC36435HSq.A0U();
    }
}
