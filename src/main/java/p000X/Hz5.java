package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class Hz5 extends C111655Li {
    public final Matrix A00;
    public final int A01;
    public final int A02;
    public final Matrix A03;
    public final RectF A04;

    @NeverInline
    public Hz5(Drawable drawable, int i, int i2) {
        super(drawable);
        this.A00 = AbstractC36435HSq.A0T();
        this.A02 = i - (i % 90);
        this.A01 = (i2 < 0 || i2 > 8) ? 0 : i2;
        this.A03 = AbstractC36435HSq.A0T();
        this.A04 = AbstractC36435HSq.A0a();
    }

    @Override // p000X.C111655Li, p000X.InterfaceC44418KwM
    public void BKq(Matrix matrix) {
        C24750yX.A0G(matrix, 0);
        A02(matrix);
        Matrix matrix2 = this.A00;
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        C24750yX.A0G(canvas, 0);
        if (this.A02 <= 0 && ((i = this.A01) == 0 || i == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.A00);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = this.A01;
        return (i == 5 || i == 7 || this.A02 % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = this.A01;
        return (i == 5 || i == 7 || this.A02 % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Matrix matrix;
        int i;
        C24750yX.A0G(rect, 0);
        Drawable drawable = super.A00;
        if (drawable != null) {
            int i2 = this.A02;
            if (i2 <= 0 && ((i = this.A01) == 0 || i == 1)) {
                drawable.setBounds(rect);
                return;
            }
            int i3 = this.A01;
            if (i3 == 2) {
                matrix = this.A00;
                matrix.setScale(-1.0f, 1.0f);
            } else if (i3 == 7) {
                matrix = this.A00;
                matrix.setRotate(270.0f, rect.centerX(), rect.centerY());
                matrix.postScale(-1.0f, 1.0f);
            } else if (i3 != 4) {
                matrix = this.A00;
                if (i3 != 5) {
                    matrix.setRotate(i2, rect.centerX(), rect.centerY());
                } else {
                    matrix.setRotate(270.0f, rect.centerX(), rect.centerY());
                    matrix.postScale(1.0f, -1.0f);
                }
            } else {
                matrix = this.A00;
                matrix.setScale(1.0f, -1.0f);
            }
            Matrix matrix2 = this.A03;
            matrix2.reset();
            matrix.invert(matrix2);
            RectF rectF = this.A04;
            rectF.set(rect);
            matrix2.mapRect(rectF);
            AbstractC36440HSv.A0q(rectF, drawable);
        }
    }
}
