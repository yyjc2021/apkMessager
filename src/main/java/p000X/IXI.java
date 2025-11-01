package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.GradientDrawable;

/* loaded from: classes8.dex */
public final class IXI extends C62O {
    public float A00;
    public Paint A01;
    public boolean A02;
    public final Path A03;

    public IXI() {
        super(GradientDrawable.Orientation.TOP_BOTTOM, null);
        this.A02 = true;
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36435HSq.A1R(paintA0U);
        paintA0U.setAntiAlias(true);
        this.A01 = paintA0U;
        this.A03 = AbstractC36435HSq.A0W();
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.draw(canvas);
        if (this.A02) {
            this.A02 = false;
            Path path = this.A03;
            path.reset();
            float fMax = Math.max(AbstractC22355AkG.A01(this) * this.A00, super.A00 * 2.0f);
            float fA0C = AbstractC36437HSs.A0C(this);
            float f = super.A00;
            path.addRoundRect(0.0f, 0.0f, fMax, fA0C, f, f, Path.Direction.CW);
        }
        int iSave = canvas.save();
        canvas.clipPath(this.A03);
        try {
            float fA01 = AbstractC22355AkG.A01(this) * this.A00;
            float fA0C2 = AbstractC36437HSs.A0C(this);
            float f2 = super.A00;
            canvas.drawRoundRect(0.0f, 0.0f, fA01, fA0C2, f2, f2, this.A01);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // p000X.C62O
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof IXI)) {
            return false;
        }
        IXI ixi = (IXI) obj;
        return ixi.A00 == this.A00 && ixi.A01.getColor() == this.A01.getColor();
    }

    @Override // p000X.C62O
    public int hashCode() {
        return AbstractC36435HSq.A0B(super.hashCode(), this.A00) + this.A01.getColor();
    }
}
