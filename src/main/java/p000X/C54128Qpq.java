package p000X;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* renamed from: X.Qpq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54128Qpq implements GLSurfaceView.EGLConfigChooser {
    public static final int[] A04 = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};
    public int A00;
    public int A01;
    public int A02;
    public int[] A03;

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[] iArr = new int[C24750yX.A0Q(0, egl10, eGLDisplay)];
        int[] iArr2 = A04;
        egl10.eglChooseConfig(eGLDisplay, iArr2, null, 0, iArr);
        int i = iArr[0];
        if (i <= 0) {
            throw AnonymousClass001.A0L("No configs match configSpec");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i];
        egl10.eglChooseConfig(eGLDisplay, iArr2, eGLConfigArr, i, iArr);
        int length = eGLConfigArr.length;
        int i2 = 0;
        do {
            EGLConfig eGLConfig = eGLConfigArr[i2];
            int[] iArr3 = this.A03;
            int i3 = egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12325, iArr3) ? iArr3[0] : 0;
            int[] iArr4 = this.A03;
            int i4 = egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12326, iArr4) ? iArr4[0] : 0;
            if (i3 >= 0 && i4 >= 0) {
                int[] iArr5 = this.A03;
                int i5 = egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12324, iArr5) ? iArr5[0] : 0;
                int[] iArr6 = this.A03;
                int i6 = egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12323, iArr6) ? iArr6[0] : 0;
                int[] iArr7 = this.A03;
                int i7 = egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12322, iArr7) ? iArr7[0] : 0;
                int[] iArr8 = this.A03;
                int i8 = egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12321, iArr8) ? iArr8[0] : 0;
                if (i5 == this.A02 && i6 == this.A01 && i7 == this.A00 && i8 == 0) {
                    return eGLConfig;
                }
            }
            i2++;
        } while (i2 < length);
        return null;
    }
}
