package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

/* loaded from: classes6.dex */
public final class BPB extends AbstractC36457HTv {
    public final InterfaceC90034Hy A00;
    public final boolean A01;

    public BPB(boolean z) {
        this.A01 = true;
        this.A00 = new L7M("XferRoundFilter");
    }

    @Override // p000X.AbstractC36457HTv
    public void A03(Bitmap bitmap, Bitmap bitmap2) {
        Paint paint;
        Paint paint2;
        C24750yX.A0G(bitmap, 0);
        boolean z = this.A01;
        bitmap.setHasAlpha(true);
        if (z) {
            paint = new Paint(1);
            paint2 = new Paint(1);
        } else {
            paint = new Paint();
            paint2 = new Paint();
        }
        paint.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        float width = bitmap2.getWidth() / 2.0f;
        float height = bitmap2.getHeight() / 2.0f;
        Canvas canvas = new Canvas(bitmap);
        canvas.drawCircle(width, height, Math.min(width, height), paint);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        return this.A00;
    }

    public BPB() {
        this(true);
    }
}
