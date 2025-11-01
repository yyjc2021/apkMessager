package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.Imq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39317Imq extends C125895wF {
    public int A00;
    public final Paint A01;
    public final RectF A02;

    public C39317Imq(C5Z5 c5z5) {
        super(c5z5 == null ? new C5Z5() : c5z5);
        Paint paintA0T = AbstractC36437HSs.A0T();
        this.A01 = paintA0T;
        paintA0T.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA0T.setColor(-1);
        AbstractC36437HSs.A1E(paintA0T, PorterDuff.Mode.DST_OUT);
        this.A02 = AbstractC36435HSq.A0a();
    }

    public static void A00(C39317Imq c39317Imq, float f, float f2, float f3, float f4) {
        RectF rectF = c39317Imq.A02;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        c39317Imq.invalidateSelf();
    }

    @Override // p000X.C125895wF, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
            }
        } else {
            this.A00 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }
        super.draw(canvas);
        canvas.drawRect(this.A02, this.A01);
        if (getCallback() instanceof View) {
            return;
        }
        canvas.restoreToCount(this.A00);
    }

    public C39317Imq() {
        this(null);
    }
}
