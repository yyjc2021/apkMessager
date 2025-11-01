package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;

/* loaded from: classes10.dex */
public final class RBU implements InterfaceC56024RuU {
    public final StringBuilder A00;
    public final QSX A01;
    public final /* synthetic */ QNM A02;

    public RBU(Context context, Surface surface, C53733QZw c53733QZw, C53734QZx c53734QZx, C54044Qmv c54044Qmv, InterfaceC55825RqL interfaceC55825RqL, QNM qnm, QRt qRt, QSX qsx) {
        this.A02 = qnm;
        this.A01 = qsx;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        this.A00 = sbA0k;
        if (qnm.A00 == null) {
            sbA0k.append("setupFrameRendererB, ");
            Integer num = C0RG.A00;
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            C24750yX.A0D(eGLContext);
            EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
            C24750yX.A0D(eGLDisplay);
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            C24750yX.A0D(eGLSurface);
            InterfaceC56029Rua interfaceC56029RuaAJH = interfaceC55825RqL.AJH(context, eGLContext, eGLDisplay, eGLSurface, null, null, c53733QZw, c53734QZx, c54044Qmv, qsx, num);
            qnm.A00 = interfaceC56029RuaAJH;
            if (qRt != null) {
                synchronized (qRt.A02) {
                    qRt.A00 = interfaceC56029RuaAJH;
                }
            }
            StringBuilder sb = this.A00;
            sb.append("frameRendererInitB, ");
            InterfaceC56029Rua interfaceC56029Rua = qnm.A00;
            if (interfaceC56029Rua == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC56029Rua.init();
            sb.append("frameRendererInitE, ");
            sbA0k.append("setupFrameRendererE, ");
        }
        sbA0k.append("setOutputSurfacesB, ");
        InterfaceC56029Rua interfaceC56029Rua2 = qnm.A00;
        if (interfaceC56029Rua2 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua2.D2Q(surface);
        sbA0k.append("setOutputSurfacesE, ");
    }

    @Override // p000X.InterfaceC56024RuU
    public void A5m(MediaEffect mediaEffect, String str, String str2, int i) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC56029Rua.A5l(mediaEffect, str, str2, i);
    }

    @Override // p000X.InterfaceC56024RuU
    public void AOV(String str) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.AOV(str);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void AP3(long j) {
        AbstractC53794QbQ.A02("TranscodeOutputSurfaceForJBMMR2.displayFrame() ts: ", AbstractC93734aB.A07(j));
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.AP4(j);
        AbstractC53794QbQ.A00();
    }

    @Override // p000X.InterfaceC56024RuU
    public void APg(long j) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.APg(j);
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Frame renderer is null, methodInvocationList: ");
            throw AnonymousClass001.A0R(AnonymousClass001.A0b(this.A00, sbA0k));
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void AQh(String str) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.AQh(str);
    }

    @Override // p000X.InterfaceC56024RuU
    public void Coa(MediaEffect mediaEffect, String str, String str2) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.CoZ(mediaEffect, str, str2);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public Bitmap Ctd() {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua != null) {
            return interfaceC56029Rua.Ctg();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56024RuU
    public void CvV(InterfaceC55820RqG interfaceC55820RqG) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua instanceof InterfaceC55822RqI) {
            C24750yX.A0K(interfaceC56029Rua, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.common.RendererEventProcessor");
            ((InterfaceC55822RqI) interfaceC56029Rua).CjM(interfaceC55820RqG);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void CvW(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua instanceof InterfaceC55822RqI) {
            C24750yX.A0K(interfaceC56029Rua, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.common.RendererEventProcessor");
            ((InterfaceC55822RqI) interfaceC56029Rua).CjN(interfaceC55820RqG, interfaceC55821RqH);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void Cya(int i) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.Cya(i);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void D1z(QGL qgl) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua != null) {
            interfaceC56029Rua.D1z(qgl);
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void DEk(InterfaceC55916RsK interfaceC55916RsK, File file, int i, int i2) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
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
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC56029Rua.D2Q(surface);
    }

    @Override // p000X.InterfaceC56024RuU
    public void DIS(C54044Qmv c54044Qmv) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC56029Rua.DIS(c54044Qmv);
    }

    @Override // p000X.InterfaceC56024RuU
    public void DIg(int i) {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.DIh(i);
    }

    @Override // p000X.InterfaceC56024RuU
    public void DLQ() {
        if (this.A02.A00 == null) {
            throw AnonymousClass001.A0O();
        }
    }

    @Override // p000X.InterfaceC56024RuU
    public void cancel() {
        StringBuilder sb = this.A00;
        sb.append("cancelB,");
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua != null) {
            sb.append("frameRendererCancelB,");
            interfaceC56029Rua.cancel();
            sb.append("frameRendererCancelE,");
        }
        sb.append("cancelE,");
    }

    @Override // p000X.InterfaceC56024RuU
    public void flush() {
        InterfaceC56029Rua interfaceC56029Rua = this.A02.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.flush();
    }

    @Override // p000X.InterfaceC56024RuU
    public void release() {
        StringBuilder sb = this.A00;
        sb.append("releaseB,");
        QNM qnm = this.A02;
        InterfaceC56029Rua interfaceC56029Rua = qnm.A00;
        if (interfaceC56029Rua != null) {
            sb.append("frameRendererReleaseB,");
            interfaceC56029Rua.release();
            sb.append("frameRendererReleaseE,");
        }
        qnm.A00 = null;
        sb.append("releaseE,");
    }
}
