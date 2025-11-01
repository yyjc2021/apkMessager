package p000X;

import android.graphics.Canvas;

/* renamed from: X.Hz8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37862Hz8 extends HU0 {
    @Override // p000X.HU0, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (C2B6.A04()) {
            C2B6.A03("RoundedNinePatchDrawable#draw");
        }
        if (A02()) {
            A01();
            A00();
            canvas.clipPath(this.A0R);
            super.draw(canvas);
            if (!C2B6.A04()) {
                return;
            }
        } else {
            super.draw(canvas);
            if (!C2B6.A04()) {
                return;
            }
        }
        C2B6.A02();
    }
}
