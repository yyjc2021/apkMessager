package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;

/* renamed from: X.Hj9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37138Hj9 extends ShapeDrawable {
    public final int A00;
    public final Paint A01;

    public C37138Hj9(int i, float f) {
        super(new OvalShape());
        this.A00 = i;
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36435HSq.A1Q(paintA0U);
        paintA0U.setStrokeWidth(f);
        paintA0U.setAntiAlias(true);
        this.A01 = paintA0U;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Paint paint = this.A01;
        paint.setColor(this.A00);
        canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), (Math.min(AbstractC22355AkG.A01(this), AbstractC36437HSs.A0C(this)) / 2) - (paint.getStrokeWidth() / 2.0f), paint);
    }
}
