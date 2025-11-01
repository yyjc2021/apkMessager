package p000X;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.view.Surface;
import com.facebook.orca.R;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class RBQ implements InterfaceC56029Rua {
    public int A00;
    public int A01;
    public SurfaceTexture A02;
    public EGLContext A03;
    public EGLDisplay A04;
    public EGLSurface A05;
    public C8DC A06;
    public C51047Oj9 A07;
    public InterfaceC55907Rs9 A08;
    public QPw A09;
    public C8DF A0A;
    public C53733QZw A0B;
    public C53734QZx A0C;
    public QSX A0D;
    public Integer A0E;
    public List A0F;
    public boolean A0G;
    public float[] A0H;
    public float[] A0I;
    public float[] A0J;
    public float[] A0K;

    @Override // p000X.InterfaceC56029Rua
    public void A5l(MediaEffect mediaEffect, String str, String str2, int i) {
    }

    @Override // p000X.InterfaceC56029Rua
    public void AOV(String str) {
    }

    @Override // p000X.InterfaceC56029Rua
    public void AP4(long j) {
        EGLDisplay eGLDisplay = this.A04;
        EGLSurface eGLSurface = this.A05;
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
    }

    @Override // p000X.InterfaceC56029Rua
    public void APg(long j) {
        AbstractC56314S0i.A02("onDrawFrame start", C18N.A1Z());
        if (!this.A0F.isEmpty()) {
            if (this.A09 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            SurfaceTexture surfaceTexture = this.A02;
            if (surfaceTexture == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            float[] fArr = this.A0K;
            surfaceTexture.getTransformMatrix(fArr);
            if (this.A0G) {
                AbstractC53948Qjf.A02(fArr);
            }
            for (InterfaceC22245AiP interfaceC22245AiP : this.A0F) {
                long micros = TimeUnit.NANOSECONDS.toMicros(j);
                C8DF c8df = this.A0A;
                c8df.A02(this.A09, fArr, this.A0H, this.A0J, this.A0I, j);
                interfaceC22245AiP.C24(c8df, micros);
            }
            return;
        }
        SurfaceTexture surfaceTexture2 = this.A02;
        if (surfaceTexture2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        float[] fArr2 = this.A0K;
        surfaceTexture2.getTransformMatrix(fArr2);
        GLES20.glClear(16640);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.A01);
        C51047Oj9 c51047Oj9 = this.A07;
        if (c51047Oj9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C51046Oj8 c51046Oj8A01 = c51047Oj9.A01();
        c51046Oj8A01.A04("uSTMatrix", fArr2);
        c51046Oj8A01.A04("uConstMatrix", this.A0H);
        c51046Oj8A01.A04("uSceneMatrix", this.A0J);
        c51046Oj8A01.A04("uContentTransform", this.A0I);
        c51046Oj8A01.A01(this.A06);
        GLES20.glFinish();
    }

    @Override // p000X.InterfaceC56029Rua
    public void AQh(String str) {
    }

    @Override // p000X.InterfaceC56029Rua
    public SurfaceTexture AtK(int i, boolean z) {
        SurfaceTexture surfaceTexture = this.A02;
        if (surfaceTexture != null) {
            return surfaceTexture;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56029Rua
    public /* synthetic */ void C9a(SurfaceTexture surfaceTexture, int i) {
    }

    @Override // p000X.InterfaceC56029Rua
    public void CIv() {
    }

    @Override // p000X.InterfaceC56029Rua
    public void CIw() {
    }

    @Override // p000X.InterfaceC56029Rua
    public void CoZ(MediaEffect mediaEffect, String str, String str2) {
    }

    @Override // p000X.InterfaceC56029Rua
    public Bitmap Ctg() {
        C53734QZx c53734QZx = this.A0C;
        return Q8T.A00(c53734QZx.A0C, c53734QZx.A0A);
    }

    @Override // p000X.InterfaceC56029Rua
    public /* synthetic */ void Cya(int i) {
    }

    @Override // p000X.InterfaceC56029Rua
    public /* synthetic */ void D1z(QGL qgl) {
    }

    @Override // p000X.InterfaceC56029Rua
    public void D2Q(Surface surface) {
    }

    @Override // p000X.InterfaceC56029Rua
    public void DHe(int i, Bitmap bitmap) {
        int i2;
        AbstractC53948Qjf.A03(this.A0H, this.A0C.A07);
        if (this.A0F.isEmpty()) {
            i2 = this.A01;
        } else {
            QPw qPw = this.A09;
            if (qPw == null) {
                throw AnonymousClass001.A0O();
            }
            i2 = qPw.A00;
        }
        GLES20.glBindTexture(3553, i2);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
    }

    @Override // p000X.InterfaceC56029Rua
    public void DI8(C52376PmE c52376PmE, int i) {
    }

    @Override // p000X.InterfaceC56029Rua
    public void DIS(C54044Qmv c54044Qmv) {
    }

    @Override // p000X.InterfaceC56029Rua
    public /* synthetic */ void DIh(int i) {
    }

    @Override // p000X.InterfaceC56029Rua
    public /* synthetic */ void cancel() {
    }

    @Override // p000X.InterfaceC56029Rua
    public void flush() {
    }

    @Override // p000X.InterfaceC56029Rua
    public void init() {
        C51047Oj9 c51047Oj9AIw;
        int i;
        int i2;
        QSX qsx;
        QSX qsx2;
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        if (this.A0E == C0RG.A00) {
            C53733QZw c53733QZw = this.A0B;
            if (c53733QZw != null && ((i2 = c53733QZw.A02) != 6 ? !(i2 != 7 || (qsx = this.A0D) == null || !qsx.A1k()) : !((qsx2 = this.A0D) == null || !qsx2.A1w()))) {
                this.A00 = i2;
            }
            int i3 = this.A00;
            try {
                if (i3 == 6) {
                    c51047Oj9AIw = this.A08.AIw(R.raw.video_transcode_vs_color_convert, R.raw.video_transcode_fs_rgba_color_convert);
                } else if (i3 == 7) {
                    C52872Pus c52872Pus = this.A0C.A0G;
                    c51047Oj9AIw = (c52872Pus == null || !c52872Pus.A04) ? this.A08.AIw(R.raw.video_transcode_vs_color_convert, R.raw.video_transcode_fs_hlg_rgba_color_convert) : this.A08.AIw(R.raw.video_transcode_vs_yuv_raw_to_rgba, R.raw.video_transcode_fs_yuv_raw_to_rgba);
                } else {
                    c51047Oj9AIw = this.A08.AIw(R.raw.video_transcode_vs, R.raw.video_transcode_fs_rgba);
                }
            } catch (Exception unused) {
                c51047Oj9AIw = this.A08.AIw(R.raw.video_transcode_vs, R.raw.video_transcode_fs_rgba);
            }
        } else {
            c51047Oj9AIw = this.A08.AIw(R.raw.video_transcode_vs, R.raw.video_transcode_fs_bgra);
        }
        this.A07 = c51047Oj9AIw;
        if (this.A0F.isEmpty()) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i4 = iArr[0];
            this.A01 = i4;
            GLES20.glBindTexture(36197, i4);
            AbstractC50863Ofy.A1Q("glBindTexture mTextureID");
            AbstractC50865Og0.A1C();
            AbstractC50863Ofy.A1Q("glTexParameter");
        } else {
            C53901QiH c53901QiH = new C53901QiH();
            C53901QiH.A01(c53901QiH);
            c53901QiH.A03 = this.A0G ? 3553 : 36197;
            this.A09 = new QPw(c53901QiH);
            for (InterfaceC22245AiP interfaceC22245AiP : this.A0F) {
                if (interfaceC22245AiP instanceof RA5) {
                    ((RA5) interfaceC22245AiP).A00 = this.A00;
                }
                interfaceC22245AiP.CYc(this.A08);
                C53734QZx c53734QZx = this.A0C;
                interfaceC22245AiP.CYY(c53734QZx.A0C, c53734QZx.A0A);
            }
            AbstractC56314S0i.A02("video texture", C18N.A1Z());
        }
        if (this.A0F.isEmpty()) {
            i = this.A01;
        } else {
            QPw qPw = this.A09;
            if (qPw == null) {
                throw AnonymousClass001.A0O();
            }
            i = qPw.A00;
        }
        this.A02 = new SurfaceTexture(i);
    }

    @Override // p000X.InterfaceC56029Rua
    public void release() {
        Iterator it = this.A0F.iterator();
        while (it.hasNext()) {
            ((InterfaceC22245AiP) it.next()).CYe();
        }
    }
}
