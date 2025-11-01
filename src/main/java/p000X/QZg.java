package p000X;

import android.opengl.GLES20;
import java.nio.Buffer;

/* loaded from: classes10.dex */
public final class QZg {
    public int A00;
    public int A01;
    public int A02;
    public QPw A03;
    public boolean A04;
    public int[] A05;

    public QZg(int i, int i2) {
        this(i, i2, false);
    }

    public void A00() {
        GLES20.glBindFramebuffer(36160, this.A00);
        int[] iArr = new int[1];
        this.A05 = iArr;
        GLES20.glGenRenderbuffers(1, iArr, 0);
        GLES20.glBindRenderbuffer(36161, this.A05[0]);
        GLES20.glRenderbufferStorage(36161, 33189, this.A02, this.A01);
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, this.A05[0]);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus != 36053) {
            throw AbstractC50864Ofz.A11("Depth buffer attachment to FrameBufferTexture failed with ", iGlCheckFramebufferStatus);
        }
        GLES20.glBindRenderbuffer(36161, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void A01() {
        QPw qPw = this.A03;
        this.A03 = null;
        if (qPw != null) {
            GLES20.glDeleteFramebuffers(1, new int[]{this.A00}, 0);
            int[] iArr = this.A05;
            this.A05 = null;
            if (iArr != null) {
                GLES20.glDeleteRenderbuffers(1, iArr, 0);
            }
            qPw.A01();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QZg(int i, int i2, boolean z) {
        int i3;
        Buffer buffer;
        int i4;
        int i5;
        int i6;
        boolean z2;
        String str;
        C53901QiH c53901QiH = new C53901QiH();
        c53901QiH.A09 = z;
        c53901QiH.A03 = 3553;
        c53901QiH.A04 = i;
        c53901QiH.A02 = i2;
        C53901QiH.A01(c53901QiH);
        QPw qPw = new QPw(c53901QiH);
        this.A02 = i;
        this.A01 = i2;
        this.A03 = qPw;
        this.A04 = z;
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i7 = iArr[0];
        this.A00 = i7;
        GLES20.glBindFramebuffer(36160, i7);
        int i8 = qPw.A00;
        GLES20.glBindTexture(3553, i8);
        if (z) {
            i3 = 33640;
            buffer = null;
            i4 = 32857;
            i6 = 6408;
            i5 = 0;
        } else {
            i3 = 5121;
            buffer = null;
            i4 = 6408;
            i5 = 0;
            i6 = 6408;
        }
        GLES20.glTexImage2D(3553, 0, i4, i, i2, i5, i6, i3, buffer);
        AbstractC50863Ofy.A1Q("FrameBufferTexture glTexImage2D");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i8, 0);
        AbstractC50863Ofy.A1Q("FrameBufferTexture glFramebufferTexture2D");
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus != 36053) {
            if (i != 0) {
                z2 = i2 == 0;
            }
            if (z2) {
                str = "true";
            } else {
                str = "false";
            }
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0F(iGlCheckFramebufferStatus, "Frame buffer creation failed with ", " isWidthOrHeightZero=", str));
        }
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        qPw.A00(i, i2);
    }
}
