package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hj1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37130Hj1 extends Drawable implements C4E4 {
    public final Paint A00;
    public final int[] A01;
    public final Path[] A02;

    public C37130Hj1(int[] iArr, int i) {
        Paint paintA0V = AbstractC36435HSq.A0V(5);
        this.A00 = paintA0V;
        this.A02 = new Path[]{AbstractC36435HSq.A0W(), AbstractC36435HSq.A0W(), AbstractC36435HSq.A0W(), AbstractC36435HSq.A0W()};
        paintA0V.setColor(i);
        this.A01 = iArr;
    }

    @Override // p000X.C4BZ
    /* renamed from: BX4 */
    public boolean isEquivalentTo(C4E4 c4e4) {
        C24750yX.A0G(c4e4, 0);
        if (!equals(c4e4)) {
            if (c4e4 instanceof C37130Hj1) {
                int[] iArr = this.A01;
                int i = iArr[0];
                C37130Hj1 c37130Hj1 = (C37130Hj1) c4e4;
                int[] iArr2 = c37130Hj1.A01;
                if (i != iArr2[0] || iArr[1] != iArr2[1] || iArr[2] != iArr2[2] || iArr[3] != iArr2[3] || this.A00.getColor() != c37130Hj1.A00.getColor()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        canvas.save();
        AbstractC36438HSt.A14(canvas, rectA0J);
        Path[] pathArr = this.A02;
        AbstractC36439HSu.A12(canvas, this.A00, pathArr[0], rectA0J, pathArr);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        Path[] pathArr = this.A02;
        int length = pathArr.length;
        for (int i = 0; i < length; i++) {
            Path path = pathArr[i];
            int i2 = this.A01[i];
            path.reset();
            if (i2 > 0) {
                float fMin = Math.min(Math.min(rect.height(), rect.width()) / 2.0f, i2) + 0.5f;
                float f = 2.0f * fMin;
                RectF rectF = new RectF(0.0f, 0.0f, f, f);
                path.lineTo(0.0f, fMin);
                path.arcTo(rectF, 180.0f, 90.0f);
                path.close();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.setColorFilter(colorFilter);
    }
}
