package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* renamed from: X.KHl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42693KHl implements InterfaceC44540KyM {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public Bitmap A04;
    public Rect A05;

    @Override // p000X.InterfaceC44540KyM
    public void APW(Canvas canvas, Paint paint, Rect rect, int i) {
        C24750yX.A0G(paint, 3);
        int i2 = this.A02;
        Rect rect2 = this.A05;
        Bitmap bitmap = this.A04;
        rect2.offsetTo((bitmap.getWidth() * (i % i2)) / i2, (bitmap.getHeight() * (i / i2)) / this.A03);
        canvas.drawBitmap(bitmap, rect2, rect, paint);
    }

    @Override // p000X.InterfaceC44540KyM
    public float AuL() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44540KyM
    public float AuM() {
        return this.A01;
    }
}
