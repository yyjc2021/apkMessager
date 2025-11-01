package p000X;

import android.opengl.GLES20;

/* renamed from: X.R5z, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54441R5z implements InterfaceC55974Rta {
    public QZg A00;
    public boolean A01;

    @Override // p000X.InterfaceC55974Rta
    public void bind() {
        GLES20.glBindFramebuffer(36160, this.A00.A00);
    }

    @Override // p000X.InterfaceC55974Rta
    public int getFrameBufferId() {
        return this.A00.A00;
    }

    @Override // p000X.InterfaceC55974Rta
    public int getHeight() {
        return this.A00.A01;
    }

    @Override // p000X.InterfaceC55974Rta
    public QPw getTexture() {
        QPw qPw = this.A00.A03;
        C24750yX.A0B(qPw);
        return qPw;
    }

    @Override // p000X.InterfaceC55974Rta
    public int getWidth() {
        return this.A00.A02;
    }

    @Override // p000X.InterfaceC55974Rta
    public boolean is10Bit() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55974Rta
    public void release() {
        this.A00.A01();
    }

    @Override // p000X.InterfaceC55974Rta
    public void unbind() {
        GLES20.glBindFramebuffer(36160, 0);
    }
}
