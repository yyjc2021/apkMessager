package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.Hu7 */
/* loaded from: classes8.dex */
public final class C37632Hu7 extends AbstractC37346HoO {
    public int A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final Paint A04;
    public final RectF A05;
    public final JA2 A06;

    public C37632Hu7(Context context, JA2 ja2) {
        super(context, null, 0);
        super.A00 = true;
        this.A05 = AbstractC36435HSq.A0a();
        this.A04 = AbstractC36435HSq.A0U();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC43441vY.A0U, 0, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        this.A00 = AbstractC36437HSs.A0A(context, typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f180068, 1);
        this.A01 = AbstractC36437HSs.A0A(context, typedArrayObtainStyledAttributes, C01872._name_removed__res_0x7f180008, 1);
        this.A03 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 30);
        this.A02 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 30);
        typedArrayObtainStyledAttributes.recycle();
        this.A06 = ja2;
        float f = ja2.A00;
        int i = f > 0.0f ? (int) (1.0f / f) : 100;
        setThumb(context.getDrawable(C01903.body_parametric_slider_thumb));
        getThumb().setTint(ja2.A02);
        this.A00 = ja2.A01;
        this.A01 = ja2.A03;
        setThumbOffset(0);
        setMax(i);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Drawable thumb = getThumb();
        C24750yX.A0C(getThumb().getBounds());
        float max = getMax() - getMin();
        float max2 = (getMax() - getMin()) / 2.0f;
        float f = this.A03 / 2.0f;
        int height = getHeight() / 2;
        float fA0G = AbstractC36438HSt.A0G(this) - getPaddingLeft();
        float f2 = fA0G / 2.0f;
        RectF rectF = this.A05;
        float f3 = height;
        float f4 = f3 - f;
        float f5 = f3 + f;
        rectF.set(getPaddingLeft(), f4, fA0G, f5);
        Paint paint = this.A04;
        paint.setColor(this.A01);
        float f6 = this.A02;
        canvas.drawRoundRect(rectF, f6, f6, paint);
        if (getProgress() < max2) {
            float progress = f2 - ((fA0G / max) * (max2 - getProgress()));
            rectF.set(C18N.A00(((float) thumb.getBounds().left) > progress ? Integer.valueOf(thumb.getBounds().left) : Float.valueOf(progress)), f4, f2, f5);
            paint.setColor(this.A00);
            canvas.drawRoundRect(rectF, f6, f6, paint);
        }
        if (getProgress() > max2) {
            rectF.set(f2, f4, C18N.A00(thumb.getBounds().right < getLeft() ? Integer.valueOf(thumb.getBounds().right) : Float.valueOf(((fA0G / max) * (getProgress() - max2)) + f2)), f5);
            paint.setColor(this.A00);
            canvas.drawRoundRect(rectF, f6, f6, paint);
        }
        thumb.draw(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getMode(i) != 0 ? View.MeasureSpec.getSize(i) : 0;
        int intrinsicHeight = getThumb().getIntrinsicHeight();
        if (View.MeasureSpec.getMode(i2) != 0) {
            intrinsicHeight = AbstractC36435HSq.A08(intrinsicHeight, View.MeasureSpec.getSize(i2));
        }
        setMeasuredDimension(size, intrinsicHeight);
    }
}
