package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.IXm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38749IXm extends C44141wo {
    public float A00;
    public int A01;
    public int A02;

    @Override // p000X.C44141wo, p000X.AnonymousClass476
    public int AeY(C4Ln c4Ln, int i) {
        C24750yX.A0G(c4Ln, 1);
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            return super.AeY(c4Ln, i);
        }
        int size = View.MeasureSpec.getSize(i);
        int i2 = this.A02;
        if (i2 > 0) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(i2, size), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        }
        float f = this.A00;
        if (f <= 0.0f) {
            return View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        }
        float f2 = size;
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (f2 - (2.0f * ((f * f2) + this.A01)))), Integer.MIN_VALUE);
    }
}
