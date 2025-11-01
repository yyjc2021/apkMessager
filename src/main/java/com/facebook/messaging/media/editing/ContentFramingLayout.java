package com.facebook.messaging.media.editing;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C0DX;

/* loaded from: classes8.dex */
public class ContentFramingLayout extends CustomFrameLayout {
    public float A00;
    public int A01;
    public final Paint A02;
    public final Path A03;
    public final RectF A04;

    public ContentFramingLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Path pathA0W = AbstractC36435HSq.A0W();
        this.A03 = pathA0W;
        this.A04 = AbstractC36435HSq.A0a();
        this.A01 = 0;
        this.A00 = 1.0f;
        Paint paintA0T = AbstractC36437HSs.A0T();
        this.A02 = paintA0T;
        AbstractC36435HSq.A1R(paintA0T);
        paintA0T.setColor(-16777216);
        pathA0W.setFillType(Path.FillType.EVEN_ODD);
        Resources resources = context.getResources();
        resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190131);
        resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190130);
        resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19012f);
        resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
    }

    public static void A00(ContentFramingLayout contentFramingLayout, int i, int i2) {
        int height = contentFramingLayout.getHeight();
        int width = contentFramingLayout.getWidth();
        if (height > 0) {
            RectF rectF = contentFramingLayout.A04;
            float f = i;
            float f2 = i2;
            rectF.set(0.0f, 0.0f, f, f2);
            float f3 = width;
            float f4 = height;
            float f5 = f3 / f4;
            float f6 = contentFramingLayout.A00;
            if (f5 < f6) {
                rectF.inset(0.0f, (f4 - (f3 / f6)) / 2.0f);
            } else {
                rectF.inset((f3 - (f4 * f6)) / 2.0f, 0.0f);
            }
            Path path = contentFramingLayout.A03;
            path.reset();
            path.addRect(0.0f, 0.0f, f, f2, Path.Direction.CW);
            path.addRoundRect(rectF, 0.0f, 0.0f, Path.Direction.CCW);
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.A01 != 0) {
            canvas.drawPath(this.A03, this.A02);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-356770798);
        super.onSizeChanged(i, i2, i3, i4);
        A00(this, i, i2);
        C0DX.A0C(-14983448, iA06);
    }

    public ContentFramingLayout(Context context) {
        this(context, null);
    }

    public ContentFramingLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
