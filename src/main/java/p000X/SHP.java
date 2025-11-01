package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;

/* loaded from: classes11.dex */
public final class SHP extends AbstractC56265RzH {
    public int A00;
    public final float A01;
    public final float A02;
    public final Matrix A03;
    public final Paint A04;
    public final C58926Tf8 A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHP(AbstractC56263RzF abstractC56263RzF, C6QR c6qr) {
        C6QR c6qr2;
        int[] iArr;
        super(abstractC56263RzF, c6qr);
        C24750yX.A0G(c6qr, 1);
        C58926Tf8 c58926Tf8 = abstractC56263RzF.A0Q;
        if (c58926Tf8 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A05 = c58926Tf8;
        this.A04 = AbstractC36435HSq.A0V(1);
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        this.A03 = matrixA0T;
        try {
            c6qr2 = this.A0B;
            iArr = this.A05.A01;
        } catch (C79373mT unused) {
        }
        if (iArr == null) {
            C24750yX.A0O("bitmapIndices");
            throw C0RU.createAndThrow();
        }
        C58364TBq c58364TBqA02 = c6qr2.A02(iArr[this.A00]);
        if (c58364TBqA02 != null) {
            C24750yX.A0C(c58364TBqA02.A00);
            float width = c58364TBqA02.A01.A01 / r3.getWidth();
            this.A01 = width;
            float height = c58364TBqA02.A01.A00 / r3.getHeight();
            this.A02 = height;
            matrixA0T.preScale(width, height);
            return;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    public static final Bitmap A00(SHP shp) {
        C58364TBq c58364TBqA02;
        C6QR c6qr;
        int[] iArr;
        try {
            c6qr = shp.A0B;
            iArr = shp.A05.A01;
        } catch (C79373mT unused) {
            c58364TBqA02 = null;
        }
        if (iArr == null) {
            C24750yX.A0O("bitmapIndices");
            throw C0RU.createAndThrow();
        }
        c58364TBqA02 = c6qr.A02(iArr[shp.A00]);
        if (c58364TBqA02 != null) {
            Bitmap bitmap = c58364TBqA02.A00;
            C24750yX.A0C(bitmap);
            if (!bitmap.isRecycled()) {
                return bitmap;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC56265RzH
    public void A07() {
        super.A07();
        Matrix matrix = this.A03;
        matrix.reset();
        float f = this.A01;
        float f2 = this.A0B.A00;
        matrix.preScale(f * f2, this.A02 * f2);
    }
}
