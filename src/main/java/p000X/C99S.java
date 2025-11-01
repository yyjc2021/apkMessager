package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.99S */
/* loaded from: classes5.dex */
public final class C99S extends Drawable {
    public int A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final Paint A04;
    public final Drawable A05;
    public final FbUserSession A06;

    public C99S(Context context, FbUserSession fbUserSession, int i, int i2, int i3, int i4, int i5) {
        C24750yX.A0H(fbUserSession, 1, context);
        this.A06 = fbUserSession;
        Paint paint = new Paint();
        this.A04 = paint;
        paint.setColor(context.getColor(i3));
        paint.setAntiAlias(true);
        this.A05 = ((C45801zo) C272118f.A01(67699)).A01(i, context.getColor(i2));
        this.A03 = C0CS.A00(context, i4);
        this.A02 = C0CS.A00(context, i5);
    }

    public static void A00(Context context, FbUserSession fbUserSession, C9AT c9at, int i, int i2) {
        C5M2 c5m2 = new C5M2(new C99S(context, fbUserSession, i, i2, C01872._name_removed__res_0x7f180225, 52, 10));
        AbstractC1286864n.A05(c9at.A07, c9at.A0C, c5m2, c9at.A0A);
        c9at.A02.setVisibility(8);
        c9at.A06.setVisibility(8);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Drawable drawable = this.A05;
        if (drawable != null) {
            int i = this.A03;
            canvas.drawCircle(this.A00 + r1, this.A01 + r1, i / 2, this.A04);
            int i2 = this.A00;
            int i3 = this.A02;
            int i4 = this.A01;
            drawable.setBounds(i2 + i3, i4 + i3, (i2 + i) - i3, (i4 + i) - i3);
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        this.A00 = rect.left;
        this.A01 = rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A04.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A04.setColorFilter(colorFilter);
    }
}
