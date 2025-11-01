package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.facebook.user.model.UserKey;
import kotlin.Deprecated;

/* renamed from: X.Hj4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37133Hj4 extends Drawable implements InterfaceC44452Kwu {
    public int A00;
    public Context A01;
    public Paint A02;
    public C1Ae A03;
    public UserKey A04;
    public C53472Zx A05;
    public boolean A06;

    @Override // p000X.InterfaceC44452Kwu
    public void Bpd() {
        this.A05.A04();
    }

    @Override // p000X.InterfaceC44452Kwu
    public void C0D() {
        this.A05.A05();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Drawable drawable = (Drawable) this.A05.A0C;
        int i = this.A00;
        drawable.setBounds(0, 0, i, i);
        canvas.save();
        if (this.A06) {
            float strokeWidth = this.A02.getStrokeWidth();
            float f = this.A00 / 2;
            canvas.translate(strokeWidth, strokeWidth);
            canvas.drawCircle(f, f, (strokeWidth / 2.0f) + f, this.A02);
        }
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int intrinsicHeight = ((Drawable) this.A05.A0C).getIntrinsicHeight();
        return this.A06 ? (int) (intrinsicHeight + (2.0f * this.A02.getStrokeWidth())) : intrinsicHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int intrinsicWidth = ((Drawable) this.A05.A0C).getIntrinsicWidth();
        return this.A06 ? (int) (intrinsicWidth + (2.0f * this.A02.getStrokeWidth())) : intrinsicWidth;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Drawable::getOpacity() is deprecated")
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
