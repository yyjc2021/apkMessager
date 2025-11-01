package p000X;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.HandlerThread;
import android.view.Surface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.p116ui.media.attachments.model.AnimatedImageTranscodingData;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.KCx */
/* loaded from: classes8.dex */
public final class C42577KCx implements InterfaceC44444Kwm {
    public FbUserSession A00;
    public C0M4 A01;
    public C273418w A02;
    public C42041JuR A03;
    public InterfaceC44104KrA A04;
    public InterfaceC44621Kzf A05;

    private final C174378Ce A00(Bitmap bitmap) {
        int iA08 = C18N.A08(C81463qK.A00((C81463qK) C273418w.A0D(this.A02)), 36593529385125454L);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < height) {
            int i = (width * iA08) / height;
            if (i % 2 != 0) {
                i++;
            }
            return new C174378Ce(i, iA08);
        }
        int i2 = (height * iA08) / width;
        if (i2 % 2 != 0) {
            i2++;
        }
        return new C174378Ce(iA08, i2);
    }

    private final C2D2 A01(boolean z) {
        InterfaceC44621Kzf interfaceC44621Kzf = this.A05;
        MontageBackgroundColor montageBackgroundColorAaq = interfaceC44621Kzf.Aaq();
        if (montageBackgroundColorAaq != null) {
            this.A03.A0r(montageBackgroundColorAaq);
        }
        CanvasEditorView canvasEditorViewBNr = interfaceC44621Kzf.BNr();
        if (canvasEditorViewBNr == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorViewBNr.A0V();
        C42041JuR c42041JuR = this.A03;
        c42041JuR.A0w(z);
        if (interfaceC44619KzdA0V == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C2D2 c2d2A0P = c42041JuR.A0P(interfaceC44619KzdA0V.BNo());
        c42041JuR.A0w(true);
        C24750yX.A0F(c2d2A0P);
        return c2d2A0P;
    }

    private final ImmutableList A02() {
        int width;
        int height;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        InterfaceC44621Kzf interfaceC44621Kzf = this.A05;
        if (interfaceC44621Kzf.BYn()) {
            C40310J9f c40310J9fA00 = AbstractC40417JDm.A00(interfaceC44621Kzf.BNr(), interfaceC44621Kzf.AyL(), interfaceC44621Kzf.BNn(), interfaceC44621Kzf.BNH(), interfaceC44621Kzf.BNe(), interfaceC44621Kzf.Ayf());
            width = c40310J9fA00.A02;
            height = c40310J9fA00.A00;
        } else {
            CanvasEditorView canvasEditorView = this.A03.A0a;
            width = canvasEditorView.getWidth();
            height = canvasEditorView.getHeight();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C42041JuR c42041JuR = this.A03;
        C4GG c4ggA0e = C18N.A0e(c42041JuR.A0U());
        while (c4ggA0e.hasNext()) {
            ImageLayer imageLayer = (ImageLayer) c4ggA0e.next();
            CanvasEditorView canvasEditorView2 = c42041JuR.A0a;
            int width2 = canvasEditorView2.getWidth();
            int height2 = canvasEditorView2.getHeight();
            C40823JTz c40823JTz = imageLayer.A08;
            C24750yX.A0F(c40823JTz);
            float fA04 = c40823JTz.A03 * ((Layer) imageLayer).A00 * AbstractC36435HSq.A04(canvasEditorView2);
            float f8 = ((Layer) imageLayer).A03;
            float f9 = fA04 / 2.0f;
            float f10 = f8 - f9;
            float f11 = f8 + f9;
            C40823JTz c40823JTz2 = imageLayer.A09;
            C24750yX.A0F(c40823JTz2);
            float fA05 = c40823JTz2.A00 * ((Layer) imageLayer).A00 * AbstractC36435HSq.A05(canvasEditorView2);
            float f12 = -imageLayer.A04;
            float f13 = fA05 / 2.0f;
            float f14 = f12 - f13;
            float f15 = f12 + f13;
            if (height <= 0) {
                throw AnonymousClass001.A0P("invalid mediaHeight");
            }
            if (width <= 0) {
                throw AnonymousClass001.A0P("invalid mediaWidth");
            }
            if (height2 <= 0) {
                throw AnonymousClass001.A0P("invalid viewportHeight");
            }
            if (width2 <= 0) {
                throw AnonymousClass001.A0P("invalid viewportWidth");
            }
            float f16 = (height * 1.0f) / width;
            float f17 = height2;
            float f18 = width2;
            float f19 = (f17 * 1.0f) / f18;
            float[] fArr = new float[2];
            float f20 = f10 * 2.0f;
            if (f16 < f19) {
                fArr[0] = f20 / f18;
                f = f14 * 2.0f;
                f2 = (f / f18) / f16;
            } else {
                fArr[0] = (f20 * f16) / f17;
                f = f14 * 2.0f;
                f2 = f / f17;
            }
            fArr[1] = f2;
            if (f16 > 1.0f) {
                fArr = new float[]{-f2, fArr[0]};
            }
            float[] fArr2 = new float[2];
            float f21 = f11 * 2.0f;
            if (f16 < f19) {
                fArr2[0] = f21 / f18;
                f3 = (f / f18) / f16;
            } else {
                fArr2[0] = (f21 * f16) / f17;
                f3 = f / f17;
            }
            fArr2[1] = f3;
            if (f16 > 1.0f) {
                fArr2 = new float[]{-f3, fArr2[0]};
            }
            float[] fArr3 = new float[2];
            if (f16 < f19) {
                fArr3[0] = f20 / f18;
                f4 = f15 * 2.0f;
                f5 = (f4 / f18) / f16;
            } else {
                fArr3[0] = (f20 * f16) / f17;
                f4 = f15 * 2.0f;
                f5 = f4 / f17;
            }
            fArr3[1] = f5;
            if (f16 > 1.0f) {
                fArr3 = new float[]{-f5, fArr3[0]};
            }
            float[] fArr4 = new float[2];
            if (f16 < f19) {
                fArr4[0] = f21 / f18;
                f6 = (f4 / f18) / f16;
            } else {
                fArr4[0] = (f21 * f16) / f17;
                f6 = f4 / f17;
            }
            fArr4[1] = f6;
            if (f16 > 1.0f) {
                fArr4 = new float[]{-f6, fArr4[0]};
            }
            float f22 = (f14 + f15) / 2.0f;
            float[] fArr5 = new float[2];
            float f23 = ((f10 + f11) / 2.0f) * 2.0f;
            if (f16 < f19) {
                fArr5[0] = f23 / f18;
                f7 = ((f22 * 2.0f) / f18) / f16;
            } else {
                fArr5[0] = (f23 * f16) / f17;
                f7 = (f22 * 2.0f) / f17;
            }
            fArr5[1] = f7;
            if (f16 > 1.0f) {
                fArr5 = new float[]{-f7, fArr5[0]};
            }
            ImmutableList immutableListM418of = ImmutableList.m418of((Object) Float.valueOf(fArr[0]), (Object) Float.valueOf(fArr[1]), (Object) Float.valueOf(fArr2[0]), (Object) Float.valueOf(fArr2[1]), (Object) Float.valueOf(fArr3[0]), (Object) Float.valueOf(fArr3[1]), (Object) Float.valueOf(fArr4[0]), (Object) Float.valueOf(fArr4[1]));
            ImmutableList.m410of();
            String string = imageLayer.A00.toString();
            C2N6.A07(string, AbstractC44809L6o.A00(325));
            C2N6.A07(immutableListM418of, "positionData");
            builder.add((Object) new AnimatedImageTranscodingData(immutableListM418of, string, fArr5[0], fArr5[1], ((Layer) imageLayer).A02));
        }
        return C1C4.A01(builder);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0015  */
    @Override // p000X.InterfaceC44444Kwm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnimatedMediaPreprocessData AL1() {
        boolean z;
        try {
            if (!this.A05.BYn()) {
                C2D2 c2d2A01 = A01(false);
                C174378Ce c174378CeA00 = A00(AbstractC22357AkI.A0C(c2d2A01));
                try {
                    File fileA01 = ((N22) this.A01.get()).A01("MSGR_LOCAL_ORIGINAL_PHOTO_", ".jpg");
                    BitmapUtil.A05.A02(Bitmap.CompressFormat.JPEG, c2d2A01, fileA01);
                    Uri uriFromFile = Uri.fromFile(fileA01);
                    C24750yX.A0C(uriFromFile);
                    c2d2A01.close();
                    return new AnimatedMediaPreprocessData(A02(), "animated_sticker", null, uriFromFile.toString(), null, c174378CeA00.A00, c174378CeA00.A01, true);
                } catch (Throwable th) {
                    c2d2A01.close();
                    throw th;
                }
            }
            C42041JuR c42041JuR = this.A03;
            C39192IiH c39192IiH = c42041JuR.A0m;
            if (c39192IiH != null) {
                z = c39192IiH.A0W();
            }
            Uri uriFromFile2 = null;
            if ((z || C42041JuR.A00(c42041JuR) != c42041JuR.A0U().size()) && c42041JuR.A10()) {
                InterfaceC44621Kzf interfaceC44621Kzf = this.A05;
                C40310J9f c40310J9fA00 = AbstractC40417JDm.A00(interfaceC44621Kzf.BNr(), interfaceC44621Kzf.AyL(), interfaceC44621Kzf.BNn(), interfaceC44621Kzf.BNH(), interfaceC44621Kzf.BNe(), interfaceC44621Kzf.Ayf());
                c42041JuR.A0w(false);
                C2D2 c2d2A0O = c42041JuR.A0O(c40310J9fA00.A02, c40310J9fA00.A00, c40310J9fA00.A01);
                c42041JuR.A0w(true);
                File fileA012 = ((N22) this.A01.get()).A01("orca-overlay-", ".png");
                try {
                    BitmapUtil.A05.A02(Bitmap.CompressFormat.PNG, c2d2A0O, fileA012);
                    C2D2.A04(c2d2A0O);
                    uriFromFile2 = Uri.fromFile(fileA012);
                } catch (Throwable th2) {
                    C2D2.A04(c2d2A0O);
                    throw th2;
                }
            }
            InterfaceC44621Kzf interfaceC44621Kzf2 = this.A05;
            Uri uriBNj = interfaceC44621Kzf2.BNj();
            if (uriBNj != null) {
                return new AnimatedMediaPreprocessData(A02(), "animated_sticker", null, uriBNj.toString(), String.valueOf(uriFromFile2), interfaceC44621Kzf2.BNH(), interfaceC44621Kzf2.BNn(), false);
            }
            throw AnonymousClass001.A0O();
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
        throw AnonymousClass001.A0U(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44444Kwm
    public Uri AMA() {
        C2D2 c2d2A01 = A01(true);
        try {
            File fileA01 = ((N22) this.A01.get()).A01("MSGR_LOCAL_ORIGINAL_VIDEO_", ".mp4");
            C174378Ce c174378CeA00 = A00(AbstractC22357AkI.A0C(c2d2A01));
            final C18760mm c18760mm = new C18760mm();
            ImmutableList immutableListA0y = AbstractC93734aB.A0y(c2d2A01.A09());
            String path = fileA01.getPath();
            C24750yX.A0C(path);
            int i = c174378CeA00.A01;
            int i2 = c174378CeA00.A00;
            c18760mm.A02 = i;
            c18760mm.A00 = i2;
            try {
                int iA0A = AbstractC36435HSq.A0A(i * i2 * 2, 0.07f);
                c18760mm.A03 = new MediaCodec.BufferInfo();
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", c18760mm.A02, c18760mm.A00);
                C24750yX.A0C(mediaFormatCreateVideoFormat);
                mediaFormatCreateVideoFormat.setInteger(AbstractC50862Ofx.A00(206), 2130708361);
                mediaFormatCreateVideoFormat.setInteger(TraceFieldType.Bitrate, iA0A);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", 1);
                mediaFormatCreateVideoFormat.setInteger(AbstractC50862Ofx.A00(240), 10);
                mediaFormatCreateVideoFormat.toString();
                try {
                    c18760mm.A04 = MediaCodec.createEncoderByType("video/avc");
                } catch (IOException e) {
                    C18960nH.A05(C18760mm.class, "createEncoderByType", e);
                }
                MediaCodec mediaCodec = c18760mm.A04;
                if (mediaCodec != null) {
                    mediaCodec.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                }
                MediaCodec mediaCodec2 = c18760mm.A04;
                Surface surfaceCreateInputSurface = mediaCodec2 != null ? mediaCodec2.createInputSurface() : null;
                C18690mf c18690mf = new C18690mf();
                if (surfaceCreateInputSurface == null) {
                    throw new NullPointerException();
                }
                c18690mf.A03 = surfaceCreateInputSurface;
                c18690mf.A02 = EGL14.eglCreateWindowSurface(c18690mf.A01, c18690mf.A04[0], surfaceCreateInputSurface, new int[]{12344}, 0);
                C18690mf.A00("eglCreateWindowSurface");
                if (c18690mf.A02 == null) {
                    throw AnonymousClass001.A0T(AbstractC50862Ofx.A00(45));
                }
                c18760mm.A06 = c18690mf;
                try {
                    MediaMuxer mediaMuxer = new MediaMuxer(path, 0);
                    c18760mm.A05 = mediaMuxer;
                    mediaMuxer.setOrientationHint(0);
                    c18760mm.A01 = -1;
                    c18760mm.A08 = false;
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final AtomicReference atomicReference = new AtomicReference();
                    HandlerThread handlerThread = c18760mm.A09;
                    handlerThread.start();
                    MediaCodec.Callback callback = new MediaCodec.Callback() { // from class: X.0ml
                        @Override // android.media.MediaCodec.Callback
                        public void onError(MediaCodec mediaCodec3, MediaCodec.CodecException codecException) {
                            C24750yX.A0G(codecException, 1);
                            atomicReference.set(codecException);
                            countDownLatch.countDown();
                        }

                        @Override // android.media.MediaCodec.Callback
                        public void onOutputBufferAvailable(MediaCodec mediaCodec3, int i3, MediaCodec.BufferInfo bufferInfo) {
                            C24750yX.A0H(mediaCodec3, 0, bufferInfo);
                            CountDownLatch countDownLatch2 = countDownLatch;
                            C18760mm c18760mm2 = c18760mm;
                            AtomicReference atomicReference2 = atomicReference;
                            if (atomicReference2.get() == null) {
                                try {
                                    if ((bufferInfo.flags & 4) != 0) {
                                        countDownLatch2.countDown();
                                        return;
                                    }
                                    ByteBuffer outputBuffer = mediaCodec3.getOutputBuffer(i3);
                                    if (outputBuffer == null) {
                                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0i("encoderOutputBuffer ", " was null", i3));
                                    }
                                    if ((bufferInfo.flags & 2) != 0) {
                                        bufferInfo.size = 0;
                                    }
                                    if (bufferInfo.size != 0) {
                                        if (!c18760mm2.A08) {
                                            throw AnonymousClass001.A0T("muxer hasn't started");
                                        }
                                        outputBuffer.position(bufferInfo.offset);
                                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                        MediaMuxer mediaMuxer2 = c18760mm2.A05;
                                        if (mediaMuxer2 != null) {
                                            mediaMuxer2.writeSampleData(c18760mm2.A01, outputBuffer, bufferInfo);
                                        }
                                    }
                                    MediaCodec mediaCodec4 = c18760mm2.A04;
                                    if (mediaCodec4 != null) {
                                        mediaCodec4.releaseOutputBuffer(i3, false);
                                    }
                                } catch (Exception e2) {
                                    atomicReference2.set(e2);
                                    countDownLatch2.countDown();
                                }
                            }
                        }

                        @Override // android.media.MediaCodec.Callback
                        public void onOutputFormatChanged(MediaCodec mediaCodec3, MediaFormat mediaFormat) {
                            C24750yX.A0G(mediaFormat, 1);
                            C18760mm c18760mm2 = c18760mm;
                            AtomicReference atomicReference2 = atomicReference;
                            CountDownLatch countDownLatch2 = countDownLatch;
                            if (atomicReference2.get() == null) {
                                try {
                                    if (c18760mm2.A08) {
                                        throw AnonymousClass001.A0T("format changed twice");
                                    }
                                    mediaFormat.toString();
                                    MediaMuxer mediaMuxer2 = c18760mm2.A05;
                                    if (mediaMuxer2 == null) {
                                        throw AnonymousClass001.A0T("StaticImageVideoHelper::startMuxer::trackIndex is null");
                                    }
                                    c18760mm2.A01 = mediaMuxer2.addTrack(mediaFormat);
                                    MediaMuxer mediaMuxer3 = c18760mm2.A05;
                                    if (mediaMuxer3 != null) {
                                        mediaMuxer3.start();
                                    }
                                    c18760mm2.A08 = true;
                                } catch (Exception e2) {
                                    atomicReference2.set(e2);
                                    countDownLatch2.countDown();
                                }
                            }
                        }

                        @Override // android.media.MediaCodec.Callback
                        public void onInputBufferAvailable(MediaCodec mediaCodec3, int i3) {
                        }
                    };
                    MediaCodec mediaCodec3 = c18760mm.A04;
                    if (mediaCodec3 != null) {
                        mediaCodec3.setCallback(callback, AbstractC36437HSs.A0W(handlerThread));
                    }
                    MediaCodec mediaCodec4 = c18760mm.A04;
                    if (mediaCodec4 != null) {
                        mediaCodec4.start();
                    }
                    C18690mf c18690mf2 = c18760mm.A06;
                    if (c18690mf2 != null) {
                        C18690mf.A00("before makeCurrent");
                        EGLDisplay eGLDisplay = c18690mf2.A01;
                        EGLSurface eGLSurface = c18690mf2.A02;
                        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, c18690mf2.A00)) {
                            throw AnonymousClass001.A0T(AbstractC165597oP.A00(510));
                        }
                    }
                    c18760mm.A07 = new C18720mi(c18760mm.A02, c18760mm.A00);
                    int size = immutableListA0y.size();
                    int i3 = 0;
                    for (int i4 = 0; i4 < size; i4++) {
                        Bitmap bitmap = (Bitmap) immutableListA0y.get(i4);
                        if (bitmap != null && c18760mm.A07 != null) {
                            GLUtils.texImage2D(3553, 0, bitmap, 0);
                        }
                        int i5 = (int) (1.0f * 3.0f);
                        for (int i6 = 0; i6 < i5; i6++) {
                            C18720mi c18720mi = c18760mm.A07;
                            if (c18720mi != null) {
                                GLES20.glClear(16640);
                                int iGlGetAttribLocation = GLES20.glGetAttribLocation(c18720mi.A00, "vPosition");
                                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                                GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 0, (Buffer) c18720mi.A02);
                                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(c18720mi.A00, "a_texCoord");
                                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                                GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) c18720mi.A01);
                                GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(c18720mi.A00, "uMVPMatrix"), 1, false, c18720mi.A07, 0);
                                GLES20.glUniform1i(GLES20.glGetUniformLocation(c18720mi.A00, "s_texture"), 0);
                                GLES20.glDrawElements(4, 6, 5123, c18720mi.A03);
                                GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
                                GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
                            }
                            C18690mf c18690mf3 = c18760mm.A06;
                            if (c18690mf3 != null) {
                                EGLExt.eglPresentationTimeANDROID(c18690mf3.A01, c18690mf3.A02, ((i3 + i6) * 1000000000) / 1);
                            }
                            C18690mf c18690mf4 = c18760mm.A06;
                            if (c18690mf4 != null) {
                                EGL14.eglSwapBuffers(c18690mf4.A01, c18690mf4.A02);
                            }
                        }
                        i3 += i5;
                    }
                    MediaCodec mediaCodec5 = c18760mm.A04;
                    if (mediaCodec5 != null) {
                        mediaCodec5.signalEndOfInputStream();
                    }
                    try {
                        countDownLatch.await();
                    } catch (InterruptedException e2) {
                        atomicReference.set(e2);
                    }
                    if (atomicReference.get() != null) {
                        throw AnonymousClass001.A0U((Throwable) atomicReference.get());
                    }
                    handlerThread.quitSafely();
                    C18760mm.A00(c18760mm);
                    Uri uriFromFile = Uri.fromFile(fileA01);
                    C24750yX.A0C(uriFromFile);
                    c2d2A01.close();
                    return uriFromFile;
                } catch (IOException e3) {
                    throw C18N.A0r("MediaMuxer creation failed", e3);
                }
            } catch (Throwable th) {
                c18760mm.A09.quitSafely();
                C18760mm.A00(c18760mm);
                throw th;
            }
        } catch (Exception unused) {
            C2D2.A04(c2d2A01);
            return null;
        } catch (Throwable th2) {
            C2D2.A04(c2d2A01);
            throw th2;
        }
    }
}
