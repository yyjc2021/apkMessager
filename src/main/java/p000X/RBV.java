package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.facebook.common.dextricks.Constants;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class RBV implements InterfaceC56024RuU {
    public EGLContext A00;
    public EGLDisplay A01;
    public EGLSurface A02;
    public Surface A03;
    public C8DN A04;
    public final InterfaceC55907Rs9 A05;
    public final QSX A06;
    public final /* synthetic */ QNM A07;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RBV(Context context, Surface surface, C53733QZw c53733QZw, C53734QZx c53734QZx, C54044Qmv c54044Qmv, InterfaceC55825RqL interfaceC55825RqL, QNM qnm, QRt qRt, QSX qsx) {
        int[] iArr;
        EGLSurface eGLSurface;
        String str;
        this.A07 = qnm;
        this.A06 = qsx;
        this.A05 = new C8D5(context.getResources());
        this.A01 = EGL14.EGL_NO_DISPLAY;
        this.A00 = EGL14.EGL_NO_CONTEXT;
        this.A02 = EGL14.EGL_NO_SURFACE;
        if (interfaceC55825RqL.BRb()) {
            this.A03 = null;
        } else {
            this.A03 = surface;
        }
        if (qnm.A00 == null) {
            if (qsx.A1g()) {
                this.A04 = new C8DN(null, 2);
                if (c53734QZx.A09 == 7) {
                    int i = this.A06.A2D() ? 4096 : 256;
                    Surface surface2 = this.A03;
                    int i2 = surface2 == null ? i | 64 : i | 128;
                    if (c53734QZx.A09 == 7) {
                        i2 |= 32;
                        if (this.A06.A0d()) {
                            i2 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                        }
                    }
                    C8DN c8dn = this.A04;
                    if (c8dn == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c8dn.A0B(EGL14.EGL_NO_CONTEXT, i2);
                    EGLDisplay eGLDisplay = c8dn.A04;
                    this.A01 = eGLDisplay;
                    int[] iArr2 = {12344};
                    if (surface2 != null) {
                        this.A02 = EGL14.eglCreateWindowSurface(eGLDisplay, c8dn.A02, surface2, iArr2, 0);
                        str = "eglCreateWindowSurface";
                    } else {
                        this.A02 = EGL14.eglCreatePbufferSurface(eGLDisplay, c8dn.A02, new int[]{12375, 8, 12374, 8, 12344}, 0);
                        str = "eglCreatePbufferSurface";
                    }
                    AbstractC56314S0i.A01(str);
                    eGLSurface = this.A02;
                    if (eGLSurface == null) {
                        throw AnonymousClass001.A0T("surface was null");
                    }
                }
            } else {
                EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                this.A01 = eGLDisplayEglGetDisplay;
                if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw AnonymousClass001.A0T("unable to get EGL14 display");
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr3, 0, iArr3, 1)) {
                    this.A01 = null;
                    throw AnonymousClass001.A0T("unable to initialize EGL14");
                }
                Surface surface3 = this.A03;
                int i3 = surface3 == null ? 1 : 4;
                if (c53734QZx.A09 == 7) {
                    QSX qsx2 = this.A06;
                    iArr = new int[]{12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12327, qsx2.A2D() ? qsx2.A1K() : 12344, 0, 0, 0};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 0, 0, 0};
                }
                iArr[14] = 12339;
                iArr[15] = i3;
                iArr[16] = 12344;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (!EGL14.eglChooseConfig(this.A01, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                    throw AnonymousClass001.A0T("unable to find RGB888+recordable ES2 EGL config");
                }
                this.A00 = EGL14.eglCreateContext(this.A01, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                AbstractC56314S0i.A01("eglCreateContext");
                if (this.A00 == null) {
                    throw AnonymousClass001.A0T("null context");
                }
                this.A02 = surface3 != null ? EGL14.eglCreateWindowSurface(this.A01, eGLConfigArr[0], surface3, new int[]{12344}, 0) : EGL14.eglCreatePbufferSurface(this.A01, eGLConfigArr[0], new int[]{12375, 8, 12374, 8, 12344}, 0);
                AbstractC56314S0i.A01("eglCreateWindowSurface");
                eGLSurface = this.A02;
                if (eGLSurface == null) {
                    throw AnonymousClass001.A0T("surface was null");
                }
            }
            C8DN c8dn2 = this.A04;
            EGLContext eGLContext = c8dn2 != null ? c8dn2.A03 : this.A00;
            if (eGLContext != null && !EGL14.eglMakeCurrent(this.A01, eGLSurface, eGLSurface, eGLContext)) {
                throw AnonymousClass001.A0T("eglMakeCurrent failed");
            }
            QNM qnm2 = this.A07;
            InterfaceC55907Rs9 interfaceC55907Rs9 = this.A05;
            Integer num = C0RG.A00;
            EGLContext eGLContext2 = this.A00;
            if (eGLContext2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C8DN c8dn3 = this.A04;
            EGLDisplay eGLDisplay2 = this.A01;
            if (eGLDisplay2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            EGLSurface eGLSurface2 = this.A02;
            if (eGLSurface2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            InterfaceC56029Rua interfaceC56029RuaAJH = interfaceC55825RqL.AJH(context, eGLContext2, eGLDisplay2, eGLSurface2, c8dn3, interfaceC55907Rs9, c53733QZw, c53734QZx, c54044Qmv, qsx, num);
            qnm2.A00 = interfaceC56029RuaAJH;
            if (qRt != null) {
                synchronized (qRt.A02) {
                    qRt.A00 = interfaceC56029RuaAJH;
                }
            }
            InterfaceC56029Rua interfaceC56029Rua = qnm2.A00;
            if (interfaceC56029Rua == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC56029Rua.init();
        }
        InterfaceC56029Rua interfaceC56029Rua2 = qnm.A00;
        if (interfaceC56029Rua2 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua2.D2Q(surface);
    }

    @Override // p000X.InterfaceC56024RuU
    public void A5m(MediaEffect mediaEffect, String str, String str2, int i) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC56029Rua.A5l(mediaEffect, str, str2, i);
    }

    @Override // p000X.InterfaceC56024RuU
    public void AOV(String str) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.AOV(str);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void AP3(long j) {
        AbstractC53794QbQ.A02("TranscodeOutputSurfaceForJBMMR2.displayFrame() ts: ", AbstractC93734aB.A07(j));
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.AP4(j);
        AbstractC53794QbQ.A00();
    }

    @Override // p000X.InterfaceC56024RuU
    public void APg(long j) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.APg(j);
    }

    @Override // p000X.InterfaceC56024RuU
    public void AQh(String str) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.AQh(str);
    }

    @Override // p000X.InterfaceC56024RuU
    public void Coa(MediaEffect mediaEffect, String str, String str2) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.CoZ(mediaEffect, str, str2);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public Bitmap Ctd() {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua != null) {
            return interfaceC56029Rua.Ctg();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56024RuU
    public void CvV(InterfaceC55820RqG interfaceC55820RqG) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua instanceof InterfaceC55822RqI) {
            C24750yX.A0K(interfaceC56029Rua, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.common.RendererEventProcessor");
            ((InterfaceC55822RqI) interfaceC56029Rua).CjM(interfaceC55820RqG);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void CvW(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua instanceof InterfaceC55822RqI) {
            C24750yX.A0K(interfaceC56029Rua, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.common.RendererEventProcessor");
            ((InterfaceC55822RqI) interfaceC56029Rua).CjN(interfaceC55820RqG, interfaceC55821RqH);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void Cya(int i) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.Cya(i);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void D1z(QGL qgl) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.D1z(qgl);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void DEk(InterfaceC55916RsK interfaceC55916RsK, File file, int i, int i2) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (!(interfaceC56029Rua instanceof RBR)) {
            interfaceC55916RsK.C3K(AnonymousClass001.A0q("FrameRenderer does not support snapshot"));
            return;
        }
        C24750yX.A0K(interfaceC56029Rua, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.common.FrameSnapshotProducer");
        RBR rbr = (RBR) interfaceC56029Rua;
        ((C51665OxI) rbr.A0A).A01.post(new RVQ(interfaceC55916RsK, rbr, file, i, i2));
    }

    @Override // p000X.InterfaceC56024RuU
    public void DI1(Surface surface) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC56029Rua.D2Q(surface);
    }

    @Override // p000X.InterfaceC56024RuU
    public void DIS(C54044Qmv c54044Qmv) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC56029Rua.DIS(c54044Qmv);
    }

    @Override // p000X.InterfaceC56024RuU
    public void DIg(int i) {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.DIh(i);
        } else {
            AbstractC53801QbX.A02("TranscodeOutputSurfaceForJBMR2", "updateOutputColorTransfer mFrameRenderer is null", Arrays.copyOf(new Object[0], 0));
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void DLQ() {
        if (this.A07.A00 == null) {
            throw AnonymousClass001.A0O();
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void cancel() {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.cancel();
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void flush() {
        InterfaceC56029Rua interfaceC56029Rua = this.A07.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.flush();
    }

    @Override // p000X.InterfaceC56024RuU
    public void release() {
        EGLSurface eGLSurface;
        boolean zA0Y = this.A06.A0Y();
        QNM qnm = this.A07;
        InterfaceC56029Rua interfaceC56029Rua = qnm.A00;
        if (interfaceC56029Rua != null && zA0Y) {
            interfaceC56029Rua.release();
        }
        C8DN c8dn = this.A04;
        if (c8dn != null) {
            c8dn.A0A();
        }
        if (this.A00 != null) {
            if (C24750yX.areEqual(EGL14.eglGetCurrentContext(), this.A00)) {
                AbstractC50863Ofy.A1G(this.A01);
            }
            EGL14.eglDestroyContext(this.A01, this.A00);
        }
        EGLDisplay eGLDisplay = this.A01;
        if (eGLDisplay != null && (eGLSurface = this.A02) != null) {
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
        }
        if (interfaceC56029Rua != null && !zA0Y) {
            interfaceC56029Rua.release();
        }
        this.A01 = null;
        this.A04 = null;
        this.A00 = null;
        this.A02 = null;
        qnm.A00 = null;
    }
}
