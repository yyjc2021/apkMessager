package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* renamed from: X.Npz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49526Npz implements C4ZN {
    @Override // p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        return null;
    }

    @Override // p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        boolean zA0U = C24750yX.A0U(bitmap, c4ku);
        int iMin = (int) Math.min(bitmap.getWidth(), bitmap.getHeight());
        float f = 224.0f / iMin;
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        return C4KU.A00(bitmap, matrix, c4ku, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin, zA0U);
    }

    @Override // p000X.C4ZN
    public String getName() {
        return "xray_mobile_postprocessor";
    }
}
