package p000X;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.videocodec.policy.VideoTranscodeProfileLevelParams;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RAY implements InterfaceC56013RuJ {
    public C52710Ps2 A00;
    public InterfaceC56000Ru3 A01;
    public InterfaceC56000Ru3 A02;
    public C50932OhE A03;
    public boolean A04;
    public final C53968Qk4 A06 = (C53968Qk4) C272118f.A01(148400);
    public final InterfaceC55907Rs9 A05 = (InterfaceC55907Rs9) AbstractC272018e.A05(68624);

    @Override // p000X.InterfaceC56013RuJ
    public C54538R9z ANl(long j) {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A01;
        if (interfaceC56000Ru3 != null) {
            return interfaceC56000Ru3.ANl(j);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public C54538R9z ANn(long j) {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A02;
        if (interfaceC56000Ru3 != null) {
            return interfaceC56000Ru3.ANn(j);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void AUb() {
        release();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Aiu() {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A01;
        if (interfaceC56000Ru3 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56000Ru3.Af1();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Am5() {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A02;
        if (interfaceC56000Ru3 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56000Ru3.Af1();
    }

    @Override // p000X.InterfaceC56013RuJ
    public MediaFormat B3l() {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A02;
        if (interfaceC56000Ru3 != null) {
            return interfaceC56000Ru3.B3l();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public int B3s() {
        C50932OhE c50932OhE = this.A03;
        if (c50932OhE != null) {
            return (c50932OhE.A0C + c50932OhE.A07) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public boolean Bc7() {
        return this.A04;
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Cii(MediaFormat mediaFormat) throws FFN, IOException {
        InterfaceC56000Ru3 interfaceC56000Ru3A00;
        String strA0q = AbstractC50863Ofy.A0q(mediaFormat);
        C52710Ps2 c52710Ps2 = this.A00;
        if (c52710Ps2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Surface surface = c52710Ps2.A06;
        if (strA0q == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (strA0q.equals(Q8A.A00(C0RG.A03))) {
            interfaceC56000Ru3A00 = new RA1();
        } else {
            if (!C53968Qk4.A01(strA0q)) {
                throw new FFN(AbstractC50864Ofz.A16("Unsupported codec for ", strA0q));
            }
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(strA0q);
            C24750yX.A0C(mediaCodecCreateDecoderByType);
            interfaceC56000Ru3A00 = C53968Qk4.A00(mediaCodecCreateDecoderByType, mediaFormat, surface);
        }
        this.A01 = interfaceC56000Ru3A00;
        interfaceC56000Ru3A00.start();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Cij(MediaFormat mediaFormat, List list) throws IOException {
        C52710Ps2 c52710Ps2 = this.A00;
        if (c52710Ps2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Surface surface = c52710Ps2.A06;
        String string = mediaFormat.getString("mime");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                if (AbstractC50864Ofz.A1H(supportedTypes, supportedTypes.length).contains(string)) {
                    String name = codecInfoAt.getName();
                    C24750yX.A0C(name);
                    if (!C53968Qk4.A00.contains(name) && (list.isEmpty() || !list.contains(name))) {
                        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(name);
                        C24750yX.A0C(mediaCodecCreateByCodecName);
                        mediaFormat.setInteger("max-input-size", 0);
                        RA0 ra0A00 = C53968Qk4.A00(mediaCodecCreateByCodecName, mediaFormat, surface);
                        this.A01 = ra0A00;
                        ra0A00.start();
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
        if (mediaFormat.getString("mime") == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        throw C18N.A0k();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Cil(C50932OhE c50932OhE) throws FFN, IOException {
        int i;
        int i2;
        int i3;
        Integer num = C0RG.A0C;
        int i4 = c50932OhE.A0D;
        int i5 = c50932OhE.A0B;
        boolean z = false;
        C24750yX.A0G(num, 1);
        int i6 = 1;
        int i7 = 256;
        int iA00 = c50932OhE.A00();
        int i8 = c50932OhE.A06;
        int i9 = c50932OhE.A05;
        VideoTranscodeProfileLevelParams videoTranscodeProfileLevelParams = c50932OhE.A01;
        if (videoTranscodeProfileLevelParams != null) {
            i6 = videoTranscodeProfileLevelParams.A01;
            i7 = videoTranscodeProfileLevelParams.A00;
            z = true;
        }
        int i10 = c50932OhE.A0E;
        int i11 = i10 != -1 ? i10 : -1;
        String strA00 = Q8A.A00(num);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(strA00, i4, i5);
        C24750yX.A0C(mediaFormatCreateVideoFormat);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        if (iA00 > 0) {
            mediaFormatCreateVideoFormat.setInteger(TraceFieldType.Bitrate, iA00);
        }
        if (i9 > 0) {
            mediaFormatCreateVideoFormat.setInteger("frame-rate", i9);
        }
        if (i8 > 0) {
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i8);
        }
        if (z) {
            mediaFormatCreateVideoFormat.setInteger("profile", i6);
            mediaFormatCreateVideoFormat.setInteger("level", i7);
        }
        if (i11 > -1) {
            mediaFormatCreateVideoFormat.setInteger("bitrate-mode", i11);
        }
        Integer num2 = C0RG.A01;
        C24750yX.A0G(num2, 2);
        if (!strA00.equals(Q8A.A00(num))) {
            String strA0Z = AbstractC10760Rg.A0Z("Unsupported codec for ", strA00);
            C24750yX.A0G(strA0Z, 1);
            throw new FFN(strA0Z);
        }
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(strA00);
        C24750yX.A0C(mediaCodecCreateEncoderByType);
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        Surface surfaceCreateInputSurface = mediaCodecCreateEncoderByType.createInputSurface();
        RA0 ra0 = new RA0();
        ra0.A02 = num2;
        ra0.A00 = mediaCodecCreateEncoderByType;
        ra0.A01 = surfaceCreateInputSurface;
        ra0.A03 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = ra0;
        ra0.start();
        InterfaceC55907Rs9 interfaceC55907Rs9 = this.A05;
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A02;
        if (interfaceC56000Ru3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Surface surfaceAtJ = interfaceC56000Ru3.AtJ();
        C24750yX.A0G(interfaceC55907Rs9, 1);
        C52710Ps2 c52710Ps2 = new C52710Ps2();
        c52710Ps2.A07 = interfaceC55907Rs9;
        c52710Ps2.A05 = surfaceAtJ;
        c52710Ps2.A03 = EGL14.EGL_NO_DISPLAY;
        c52710Ps2.A02 = EGL14.EGL_NO_CONTEXT;
        c52710Ps2.A04 = EGL14.EGL_NO_SURFACE;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        c52710Ps2.A03 = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw AnonymousClass001.A0T("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw AnonymousClass001.A0T("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(c52710Ps2.A03, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw AnonymousClass001.A0T("unable to find RGB888+recordable ES2 EGL config");
        }
        c52710Ps2.A02 = EGL14.eglCreateContext(c52710Ps2.A03, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        AbstractC56314S0i.A01("eglCreateContext");
        if (c52710Ps2.A02 == null) {
            throw AnonymousClass001.A0T("null context");
        }
        c52710Ps2.A04 = EGL14.eglCreateWindowSurface(c52710Ps2.A03, eGLConfigArr[0], c52710Ps2.A05, new int[]{12344}, 0);
        AbstractC56314S0i.A01("eglCreateWindowSurface");
        EGLSurface eGLSurface = c52710Ps2.A04;
        if (eGLSurface == null) {
            throw AnonymousClass001.A0T("surface was null");
        }
        if (!EGL14.eglMakeCurrent(c52710Ps2.A03, eGLSurface, eGLSurface, c52710Ps2.A02)) {
            throw AnonymousClass001.A0T("eglMakeCurrent failed");
        }
        InterfaceC55907Rs9 interfaceC55907Rs92 = c52710Ps2.A07;
        Integer num3 = C0RG.A00;
        C52721PsE c52721PsE = new C52721PsE();
        C8DB c8dbA0S = AbstractC50865Og0.A0S();
        c8dbA0S.A00(new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}), "aPosition");
        c52721PsE.A01 = AbstractC50865Og0.A0T(c8dbA0S, new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        float[] fArr = new float[16];
        c52721PsE.A0B = fArr;
        float[] fArr2 = new float[16];
        c52721PsE.A09 = fArr2;
        float[] fArr3 = new float[16];
        c52721PsE.A0C = fArr3;
        float[] fArr4 = new float[16];
        c52721PsE.A0A = fArr4;
        c52721PsE.A05 = new C8DF();
        c52721PsE.A00 = -12345;
        c52721PsE.A07 = num3;
        c52721PsE.A03 = interfaceC55907Rs92;
        c52721PsE.A08 = c50932OhE.A02;
        c52721PsE.A06 = c50932OhE;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        Matrix.setIdentityM(fArr4, 0);
        RectF rectF = c50932OhE.A0G;
        Matrix.translateM(fArr2, 0, rectF.left, rectF.top, 0.0f);
        Matrix.scaleM(fArr2, 0, rectF.width(), rectF.height(), 1.0f);
        if (c50932OhE.A0J) {
            if (c50932OhE.A09 % 180 != 0) {
                i2 = c50932OhE.A08;
                i3 = c50932OhE.A0A;
            } else {
                i2 = c50932OhE.A0A;
                i3 = c50932OhE.A08;
            }
            float fWidth = (i2 * rectF.width()) / (i3 * rectF.height());
            if (c50932OhE.A0C % 180 != 0) {
                fWidth = 1.0f / fWidth;
            }
            float f = i5;
            float f2 = i4 / f;
            if (fWidth >= f2) {
                float f3 = fWidth / f2;
                Matrix.scaleM(fArr2, 0, 1.0f, f3, 1.0f);
                Matrix.translateM(fArr2, 0, 0.0f, -(((f - (f / f3)) / 2.0f) / f), 0.0f);
            }
        }
        Matrix.translateM(fArr2, 0, 0.5f, 0.5f, 0.0f);
        if (c50932OhE.A0H == Op0.A02) {
            Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
        }
        Matrix.rotateM(fArr2, 0, c50932OhE.A0C, 0.0f, 0.0f, -1.0f);
        Matrix.translateM(fArr2, 0, -0.5f, -0.5f, 0.0f);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c52710Ps2.A09 = c52721PsE;
        GLES20.glClearColor(0.0f, 1.0f, 0.0f, 1.0f);
        Integer num4 = c52721PsE.A07;
        InterfaceC55907Rs9 interfaceC55907Rs93 = c52721PsE.A03;
        int i12 = R.raw.video_transcode_fs_bgra;
        if (num4 == num3) {
            i12 = R.raw.video_transcode_fs_rgba;
        }
        c52721PsE.A02 = interfaceC55907Rs93.AIw(R.raw.video_transcode_vs, i12);
        if (c52721PsE.A08.isEmpty()) {
            Preconditions.checkState(AnonymousClass001.A1T(c52721PsE.A06.A0F));
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr2, 0);
            int i13 = iArr2[0];
            c52721PsE.A00 = i13;
            GLES20.glBindTexture(36197, i13);
            AbstractC50863Ofy.A1Q("glBindTexture mTextureID");
            AbstractC50865Og0.A1C();
            AbstractC50863Ofy.A1Q("glTexParameter");
        } else {
            C53901QiH c53901QiH = new C53901QiH();
            C53901QiH.A01(c53901QiH);
            C50932OhE c50932OhE2 = c52721PsE.A06;
            Bitmap bitmap = c50932OhE2.A0F;
            if (bitmap == null) {
                c53901QiH.A03 = 36197;
            } else {
                c53901QiH.A03 = 3553;
                c53901QiH.A05 = bitmap;
                c53901QiH.A06 = false;
            }
            c52721PsE.A04 = new QPw(c53901QiH);
            for (InterfaceC22245AiP interfaceC22245AiP : c52721PsE.A08) {
                interfaceC22245AiP.CYc(c52721PsE.A03);
                interfaceC22245AiP.CYY(c50932OhE2.A0D, c50932OhE2.A0B);
            }
            AbstractC56314S0i.A02("video texture", new Object[0]);
        }
        if (c52721PsE.A08.isEmpty()) {
            i = c52721PsE.A00;
        } else {
            Preconditions.checkNotNull(c52721PsE.A04);
            i = c52721PsE.A04.A00;
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(i);
        c52710Ps2.A01 = surfaceTexture;
        C54107QpQ c54107QpQ = new C54107QpQ();
        c54107QpQ.A04 = AnonymousClass001.A0S();
        c54107QpQ.A02 = surfaceTexture;
        c54107QpQ.A03 = c52721PsE;
        c54107QpQ.A00 = 5000;
        c54107QpQ.A06 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c52710Ps2.A08 = c54107QpQ;
        surfaceTexture.setOnFrameAvailableListener(c54107QpQ);
        c52710Ps2.A06 = new Surface(c52710Ps2.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c52710Ps2;
        this.A03 = c50932OhE;
    }

    @Override // p000X.InterfaceC56013RuJ
    public void CkU(C54538R9z c54538R9z) {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A01;
        if (interfaceC56000Ru3 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56000Ru3.CkU(c54538R9z);
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Cmv(C54538R9z c54538R9z) {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A02;
        if (interfaceC56000Ru3 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56000Ru3.Cmv(c54538R9z);
    }

    @Override // p000X.InterfaceC56013RuJ
    public void DFV(FbUserSession fbUserSession, long j) {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A01;
        if (interfaceC56000Ru3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C54538R9z c54538R9zANn = interfaceC56000Ru3.ANn(j);
        if (c54538R9zANn == null || c54538R9zANn.A02 < 0) {
            return;
        }
        MediaCodec.BufferInfo bufferInfoAcZ = c54538R9zANn.AcZ();
        InterfaceC56000Ru3 interfaceC56000Ru32 = this.A01;
        if (interfaceC56000Ru32 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        interfaceC56000Ru32.Cmw(c54538R9zANn, C18O.A1S((bufferInfoAcZ.presentationTimeUs > 0L ? 1 : (bufferInfoAcZ.presentationTimeUs == 0L ? 0 : -1))));
        if ((bufferInfoAcZ.flags & 4) != 0) {
            this.A04 = true;
            InterfaceC56000Ru3 interfaceC56000Ru33 = this.A02;
            if (interfaceC56000Ru33 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC56000Ru33.DAs();
            return;
        }
        if (bufferInfoAcZ.presentationTimeUs >= 0) {
            C50932OhE c50932OhE = this.A03;
            if (c50932OhE == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c50932OhE.A0F == null) {
                C52710Ps2 c52710Ps2 = this.A00;
                if (c52710Ps2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c52710Ps2.A00++;
                C54107QpQ c54107QpQ = c52710Ps2.A08;
                if (c54107QpQ == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long jNanoTime = System.nanoTime();
                long j2 = c54107QpQ.A00;
                long j3 = (j2 * 1000000) + jNanoTime;
                Object obj = c54107QpQ.A04;
                synchronized (obj) {
                    while (!c54107QpQ.A05) {
                        if (jNanoTime >= j3) {
                            throw AnonymousClass001.A0T("Surface frame wait timed out");
                        }
                        try {
                            if (c54107QpQ.A06) {
                                obj.wait(0L);
                            } else {
                                obj.wait(j2);
                            }
                            jNanoTime = System.nanoTime();
                        } catch (InterruptedException e) {
                            AnonymousClass001.A16();
                            throw AnonymousClass001.A0U(e);
                        }
                    }
                    c54107QpQ.A05 = false;
                }
                AbstractC50863Ofy.A1Q("before updateTexImage");
                c54107QpQ.A02.updateTexImage();
            }
            C52710Ps2 c52710Ps22 = this.A00;
            if (c52710Ps22 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long micros = bufferInfoAcZ.presentationTimeUs;
            C54107QpQ c54107QpQ2 = c52710Ps22.A08;
            if (c54107QpQ2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C52721PsE c52721PsE = c54107QpQ2.A03;
            SurfaceTexture surfaceTexture = c54107QpQ2.A02;
            if (c52721PsE.A08.isEmpty()) {
                AbstractC56314S0i.A02("onDrawFrame start", C18N.A1Z());
                float[] fArr = c52721PsE.A0B;
                surfaceTexture.getTransformMatrix(fArr);
                GLES20.glClear(16640);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, c52721PsE.A00);
                C51046Oj8 c51046Oj8A01 = c52721PsE.A02.A01();
                c51046Oj8A01.A04("uSTMatrix", fArr);
                c51046Oj8A01.A04("uConstMatrix", c52721PsE.A09);
                c51046Oj8A01.A04("uSceneMatrix", c52721PsE.A0C);
                c51046Oj8A01.A04("uContentTransform", c52721PsE.A0A);
                c51046Oj8A01.A01(c52721PsE.A01);
                GLES20.glFinish();
            } else {
                Preconditions.checkNotNull(c52721PsE.A04);
                float[] fArr2 = c52721PsE.A0B;
                surfaceTexture.getTransformMatrix(fArr2);
                C8DF c8df = c52721PsE.A05;
                if (c8df == null) {
                    c8df = new C8DF();
                    c52721PsE.A05 = c8df;
                }
                if (c8df.A04()) {
                    micros = TimeUnit.NANOSECONDS.toMicros(surfaceTexture.getTimestamp());
                }
                for (InterfaceC22245AiP interfaceC22245AiP : c52721PsE.A08) {
                    C8DF c8df2 = c52721PsE.A05;
                    c8df2.A01(c52721PsE.A04, fArr2, c52721PsE.A09, c52721PsE.A0C, surfaceTexture.getTimestamp());
                    interfaceC22245AiP.C24(c8df2, micros);
                }
            }
            C52710Ps2 c52710Ps23 = this.A00;
            if (c52710Ps23 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            EGLExt.eglPresentationTimeANDROID(c52710Ps23.A03, c52710Ps23.A04, TimeUnit.MICROSECONDS.toNanos(bufferInfoAcZ.presentationTimeUs));
            C52710Ps2 c52710Ps24 = this.A00;
            if (c52710Ps24 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            EGL14.eglSwapBuffers(c52710Ps24.A03, c52710Ps24.A04);
        }
    }

    @Override // p000X.InterfaceC56013RuJ
    public void release() {
        InterfaceC56000Ru3 interfaceC56000Ru3 = this.A01;
        if (interfaceC56000Ru3 != null) {
            interfaceC56000Ru3.stop();
        }
        this.A01 = null;
        InterfaceC56000Ru3 interfaceC56000Ru32 = this.A02;
        if (interfaceC56000Ru32 != null) {
            interfaceC56000Ru32.stop();
        }
        this.A02 = null;
        C52710Ps2 c52710Ps2 = this.A00;
        if (c52710Ps2 != null) {
            if (c52710Ps2.A08 == null) {
                throw AnonymousClass001.A0O();
            }
            if (C24750yX.areEqual(EGL14.eglGetCurrentContext(), c52710Ps2.A02)) {
                AbstractC50863Ofy.A1G(c52710Ps2.A03);
            }
            EGL14.eglDestroySurface(c52710Ps2.A03, c52710Ps2.A04);
            EGL14.eglDestroyContext(c52710Ps2.A03, c52710Ps2.A02);
            Surface surface = c52710Ps2.A06;
            if (surface == null) {
                throw AnonymousClass001.A0O();
            }
            surface.release();
            c52710Ps2.A03 = null;
            c52710Ps2.A02 = null;
            c52710Ps2.A04 = null;
            c52710Ps2.A09 = null;
            c52710Ps2.A06 = null;
            c52710Ps2.A01 = null;
            c52710Ps2.A08 = null;
            this.A00 = null;
        }
    }
}
