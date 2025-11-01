package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* renamed from: X.Hi5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37072Hi5 extends Drawable {
    public int A00;
    public int A01;
    public int A02;
    public Paint A03;
    public Path A04;
    public Rect A05;
    public J49 A06;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        int iSave = canvas.save();
        canvas.clipPath(this.A04, Region.Op.DIFFERENCE);
        float f = this.A06.A00;
        canvas.drawCircle(f, f, f, this.A03);
        canvas.restoreToCount(iSave);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C37072Hi5) {
                C37072Hi5 c37072Hi5 = (C37072Hi5) obj;
                if (this.A02 != c37072Hi5.A02 || this.A00 != c37072Hi5.A00 || this.A01 != c37072Hi5.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    public int hashCode() {
        return (((this.A02 * 31) + this.A00) * 31) + this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        Rect rect2 = this.A05;
        if (C24750yX.areEqual(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        Path path = this.A04;
        path.reset();
        J49 j49 = this.A06;
        path.addCircle(j49.A01, j49.A02, j49.A00, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A03.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A03.setColorFilter(colorFilter);
    }
}
