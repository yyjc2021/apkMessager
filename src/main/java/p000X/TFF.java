package p000X;

import android.graphics.Canvas;

/* loaded from: classes11.dex */
public final class TFF {
    public float A05 = 0.0f;
    public float A06 = 0.0f;
    public float A02 = 0.0f;
    public float A03 = 1.0f;
    public float A04 = 1.0f;
    public float A00 = 0.0f;
    public float A01 = 0.0f;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Canvas canvas) {
        boolean z;
        boolean z2 = false;
        if (this.A03 == 1.0f) {
            z = this.A04 != 1.0f;
        }
        boolean zA1O = AnonymousClass001.A1O((this.A02 > 0.0f ? 1 : (this.A02 == 0.0f ? 0 : -1)));
        if (this.A00 != 0.0f && this.A01 != 0.0f && (!zA1O || z)) {
            z2 = true;
        }
        float f = this.A05;
        if (f != 0.0f || this.A06 != 0.0f) {
            canvas.translate(f, this.A06);
        }
        if (z2) {
            canvas.translate(this.A00, this.A01);
        }
        if (!zA1O) {
            canvas.rotate(this.A02);
        }
        if (z) {
            canvas.scale(this.A03, this.A04);
        }
        if (z2) {
            canvas.translate(-this.A00, -this.A01);
        }
    }
}
