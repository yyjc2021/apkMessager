package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import kotlin.jvm.functions.Function2;

/* renamed from: X.85w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1729785w extends C8t5 {
    public int A00;
    public Function2 A01;
    public final Paint A02;
    public final Paint A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1729785w(Context context, C113465Tw c113465Tw) {
        super(context, C8t5.A05, c113465Tw);
        C24750yX.A0G(c113465Tw, 2);
        this.A03 = new Paint(1);
        this.A02 = new Paint(1);
        this.A00 = super.A03.getResources().getDimensionPixelSize(2132344911);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Rect bounds = getBounds();
        C24750yX.A0C(bounds);
        C5Tz c5Tz = this.A04.A09;
        if (((float) c5Tz.A00) > 0.0f) {
            Paint paint = this.A02;
            paint.setColor(super.A00);
            float f = bounds.left;
            canvas.drawRect(f, bounds.bottom - this.A00, f + (bounds.width() * ((float) c5Tz.A00)), bounds.bottom, paint);
        }
    }

    public boolean equals(Object obj) {
        Function2 function2 = this.A01;
        return (function2 == null || !(obj instanceof C1729785w)) ? super.equals(obj) : AnonymousClass001.A1U(function2.invoke(this, obj));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
