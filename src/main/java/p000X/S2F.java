package p000X;

import android.graphics.Matrix;
import android.graphics.Paint;

/* loaded from: classes11.dex */
public final class S2F extends AbstractC56265RzH {
    public float A00;
    public float A01;
    public final Matrix A02;
    public final Paint A03;

    public S2F(AbstractC56263RzF abstractC56263RzF, C6QR c6qr) {
        super(abstractC56263RzF, c6qr);
        C58364TBq c58364TBqA02 = c6qr.A02(abstractC56263RzF.A0L);
        this.A00 = c58364TBqA02.A01.A01 / c58364TBqA02.A00.getWidth();
        this.A01 = c58364TBqA02.A01.A00 / c58364TBqA02.A00.getHeight();
        Matrix matrix = new Matrix();
        this.A02 = matrix;
        matrix.preScale(this.A00, this.A01);
        this.A03 = new Paint(1);
    }

    @Override // p000X.AbstractC56265RzH
    public void A07() {
        super.A07();
        Matrix matrix = this.A02;
        matrix.reset();
        float f = this.A00;
        float f2 = this.A0B.A00;
        matrix.preScale(f * f2, this.A01 * f2);
    }
}
