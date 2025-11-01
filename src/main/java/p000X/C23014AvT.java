package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: X.AvT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23014AvT extends Drawable {
    public final /* synthetic */ int A00;

    public C23014AvT(int i) {
        this.A00 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Paint paint = new Paint();
        paint.setColor(this.A00);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        canvas.drawPath(JFU.A00(AbstractC22355AkG.A01(this)), paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
