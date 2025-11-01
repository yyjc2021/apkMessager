package p000X;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.Path;

/* renamed from: X.Hea, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36865Hea {
    public final Paint A00;
    public final Path A01;
    public final C36864HeZ A02;
    public final C36864HeZ A03;
    public final C36864HeZ A04;

    public C36865Hea() {
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A00 = paintA0U;
        this.A01 = AbstractC36435HSq.A0W();
        this.A04 = C36864HeZ.A00();
        this.A02 = C36864HeZ.A00();
        this.A03 = C36864HeZ.A00();
        AbstractC36437HSs.A1D(paintA0U);
        paintA0U.setDither(true);
        paintA0U.setColor(-14298266);
        paintA0U.setMaskFilter(new BlurMaskFilter(175.0f, BlurMaskFilter.Blur.NORMAL));
    }
}
