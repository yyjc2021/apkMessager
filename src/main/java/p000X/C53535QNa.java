package p000X;

import android.opengl.Matrix;

/* renamed from: X.QNa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53535QNa {
    public final C51788P2t A00 = new C51788P2t();
    public final float[] A02 = new float[16];
    public final float[] A01 = new float[16];

    public void A00(C53554QNu c53554QNu, C53554QNu c53554QNu2) {
        float[] fArr = this.A02;
        Matrix.setIdentityM(fArr, 0);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
        Matrix.multiplyMM(fArr, 0, fArr, 0, c53554QNu.A03, 0);
        Matrix.multiplyMM(fArr, 0, fArr, 0, c53554QNu2.A03, 0);
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.multiplyMM(this.A01, 0, c53554QNu.A02, 0, this.A00.A09().A02, 0);
    }
}
