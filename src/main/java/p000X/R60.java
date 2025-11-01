package p000X;

import android.opengl.GLES20;

/* loaded from: classes10.dex */
public final class R60 implements InterfaceC55974Rta {
    public int A00;
    public int A01;
    public int A02;
    public QZg A03;
    public QPw A04;
    public boolean A05;

    @Override // p000X.InterfaceC55974Rta
    public void bind() {
        GLES20.glBindFramebuffer(36160, this.A03.A00);
    }

    @Override // p000X.InterfaceC55974Rta
    public int getFrameBufferId() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55974Rta
    public int getHeight() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55974Rta
    public QPw getTexture() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55974Rta
    public int getWidth() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55974Rta
    public boolean is10Bit() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55974Rta
    public void release() {
        this.A03.A01();
    }

    @Override // p000X.InterfaceC55974Rta
    public void unbind() {
        GLES20.glBindFramebuffer(36160, 0);
    }
}
