package p000X;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.Path;

/* renamed from: X.HeG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36846HeG {
    public final Paint A00;
    public final Path A01;
    public final C36864HeZ A02;
    public final C36864HeZ A03;
    public final C36864HeZ A04;
    public final C36864HeZ A05;
    public final C36864HeZ A06;

    public C36846HeG(int i, int i2) {
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A00 = paintA0U;
        this.A01 = AbstractC36435HSq.A0W();
        this.A05 = C36864HeZ.A00();
        this.A06 = C36864HeZ.A00();
        this.A04 = C36864HeZ.A00();
        this.A02 = C36864HeZ.A00();
        this.A03 = C36864HeZ.A00();
        AbstractC36437HSs.A1D(paintA0U);
        paintA0U.setDither(true);
        paintA0U.setColor(i);
        paintA0U.setMaskFilter(new BlurMaskFilter(i2, BlurMaskFilter.Blur.NORMAL));
    }

    public final void A00() {
        Path path = this.A01;
        path.reset();
        C36864HeZ c36864HeZ = this.A06;
        path.moveTo(c36864HeZ.A00, c36864HeZ.A01);
        C36864HeZ c36864HeZ2 = this.A02;
        float f = c36864HeZ2.A00;
        float f2 = c36864HeZ2.A01;
        C36864HeZ c36864HeZ3 = this.A03;
        float f3 = c36864HeZ3.A00;
        float f4 = c36864HeZ3.A01;
        C36864HeZ c36864HeZ4 = this.A04;
        path.cubicTo(f, f2, f3, f4, c36864HeZ4.A00, c36864HeZ4.A01);
        C36864HeZ c36864HeZ5 = this.A05;
        path.lineTo(c36864HeZ5.A00, c36864HeZ5.A01);
        path.close();
    }
}
