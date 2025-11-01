package com.facebook.messaging.media.editing;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$color.C01872;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;

/* loaded from: classes8.dex */
public class MultimediaEditorScrimOverlayView extends View {
    public RectF A00;
    public Integer A01;
    public int A02;

    public MultimediaEditorScrimOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = null;
        A00();
    }

    private void A00() {
        this.A02 = getContext().getColor(C01872._name_removed__res_0x7f180055);
        this.A00 = AbstractC36435HSq.A0a();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        canvas.save();
        if (this.A01 != null) {
            Path pathA0W = AbstractC36435HSq.A0W();
            float dimensionPixelSize = AbstractC36437HSs.A0S(this).getDimensionPixelSize(this.A01.intValue());
            pathA0W.addRoundRect(this.A00, dimensionPixelSize, dimensionPixelSize, Path.Direction.CW);
            canvas.clipPath(pathA0W, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.A00, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.A02);
        canvas.restore();
    }

    public MultimediaEditorScrimOverlayView(Context context) {
        super(context);
        this.A01 = null;
        A00();
    }

    public MultimediaEditorScrimOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = null;
        A00();
    }
}
