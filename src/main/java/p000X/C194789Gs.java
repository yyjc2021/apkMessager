package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* renamed from: X.9Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194789Gs extends AbstractC36457HTv {
    public final int A00;
    public final InterfaceC90034Hy A01;

    public C194789Gs(int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("rotate:degrees=");
        sbA0k.append(this);
        this.A01 = new L7M(AnonymousClass001.A0e(".rotationDegrees", sbA0k));
        this.A00 = i % 90 != 0 ? 0 : i;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        return this.A01;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        boolean zA0Q = C24750yX.A0Q(0, bitmap, c4ku);
        Matrix matrix = new Matrix();
        matrix.setRotate(this.A00);
        C2D2 c2d2A00 = C4KU.A00(bitmap, matrix, c4ku, 0, 0, bitmap.getWidth(), bitmap.getHeight(), zA0Q);
        try {
            C2D2 c2d2A07 = c2d2A00.A07();
            C24750yX.A0F(c2d2A07);
            c2d2A00.close();
            return c2d2A07;
        } catch (Throwable th) {
            C2D2.A04(c2d2A00);
            throw th;
        }
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public String getName() {
        return "RotatePostprocessor";
    }

    public C194789Gs() {
        this(90);
    }
}
