package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.Oqz */
/* loaded from: classes10.dex */
public final class C51335Oqz extends Drawable {
    public Paint A00;
    public Path A01;
    public boolean A02;
    public static final int A04 = AbstractC43351vP.A06(Color.parseColor("#000000"), 64);
    public static final int A06 = AbstractC43351vP.A06(Color.parseColor("#0D75DE"), 31);
    public static final int A03 = AbstractC43351vP.A06(Color.parseColor("#00213A"), 255);
    public static final int A05 = AbstractC43351vP.A06(Color.parseColor("#ECF5FF"), 255);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A02) {
            float fA01 = AbstractC36435HSq.A01(getBounds().height());
            Path path = this.A01;
            path.reset();
            path.addRoundRect(0.0f, 0.0f, getBounds().right, getBounds().bottom, fA01, fA01, Path.Direction.CW);
            this.A02 = false;
        }
        canvas.drawPath(this.A01, this.A00);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.A02 = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
