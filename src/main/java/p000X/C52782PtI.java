package p000X;

import android.opengl.GLES20;

/* renamed from: X.PtI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52782PtI {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    public void A00() {
        GLES20.glDeleteTextures(1, new int[]{this.A03}, 0);
        this.A03 = 0;
        GLES20.glDeleteFramebuffers(1, new int[]{this.A00}, 0);
        this.A00 = 0;
        this.A04 = 0;
        this.A01 = 0;
    }
}
