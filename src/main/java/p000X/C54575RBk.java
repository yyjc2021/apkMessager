package p000X;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RBk */
/* loaded from: classes10.dex */
public final class C54575RBk implements InterfaceC56003Ru7 {
    public MediaFormat A01;
    public HandlerThread A02;
    public RB6 A03;
    public C53783Qb5 A04;
    public QKZ A05;
    public QSX A06;
    public C51346OrA A07;
    public boolean A08;
    public boolean A0A;
    public final /* synthetic */ C54579RBo A0B;
    public int A09 = -1;
    public long A00 = -1;

    public C54575RBk(C54579RBo c54579RBo) {
        this.A0B = c54579RBo;
    }

    @Override // p000X.InterfaceC56003Ru7
    public long AMv(long j) {
        MediaFormat mediaFormat;
        QSX qsx;
        MediaFormat outputFormat;
        RB6 rb6 = this.A03;
        long j2 = -1;
        if (rb6 != null && rb6.A02 >= 0) {
            MediaCodec.BufferInfo bufferInfo = rb6.A00;
            long j3 = bufferInfo.presentationTimeUs;
            if (Build.VERSION.SDK_INT >= 29 && (mediaFormat = this.A01) != null && mediaFormat.containsKey("color-transfer") && mediaFormat.getInteger("color-transfer") == 6 && (qsx = this.A06) != null && qsx.A1p()) {
                if (this.A08) {
                    C53783Qb5 c53783Qb5 = this.A04;
                    if (c53783Qb5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    outputFormat = c53783Qb5.A00;
                    if (outputFormat == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                } else {
                    RB6 rb62 = this.A03;
                    if (rb62 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int i = rb62.A02;
                    C53783Qb5 c53783Qb52 = this.A04;
                    if (c53783Qb52 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    outputFormat = c53783Qb52.A05.getOutputFormat(i);
                    C24750yX.A0C(outputFormat);
                }
                C52376PmE c52376PmE = new C52376PmE();
                ByteBuffer byteBuffer = outputFormat.getByteBuffer("hdr-static-info");
                C52375PmD c52375PmD = null;
                if (byteBuffer != null) {
                    try {
                        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                        short s = byteBuffer.getShort(21);
                        C52375PmD c52375PmD2 = new C52375PmD();
                        c52375PmD2.A00 = s;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c52375PmD = c52375PmD2;
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
                c52376PmE.A00 = c52375PmD;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                QKZ qkz = this.A05;
                if (qkz == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC56029Rua interfaceC56029Rua = qkz.A06.A00;
                if (interfaceC56029Rua == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC56029Rua.DI8(c52376PmE, qkz.A00);
            }
            try {
                boolean zA1S = C18O.A1S((bufferInfo.presentationTimeUs > 0L ? 1 : (bufferInfo.presentationTimeUs == 0L ? 0 : -1)));
                C53783Qb5 c53783Qb53 = this.A04;
                if (c53783Qb53 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                RB6 rb63 = this.A03;
                if (rb63 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c53783Qb53.A07(rb63, zA1S);
                if ((bufferInfo.flags & 4) != 0) {
                    this.A0A = true;
                } else {
                    if (bufferInfo.presentationTimeUs >= 0) {
                        QKZ qkz2 = this.A05;
                        if (qkz2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        qkz2.A01++;
                        C54109QpU c54109QpU = qkz2.A05;
                        if (c54109QpU == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c54109QpU.A00();
                    }
                    j2 = j3;
                }
                this.A03 = null;
            } catch (IllegalStateException e) {
                C53783Qb5 c53783Qb54 = this.A04;
                if (c53783Qb54 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                throw AbstractC50863Ofy.A0h(AbstractC10760Rg.A0t("codec info: ", c53783Qb54.A01, " , mDecoder Presentation Time: ", j3), e);
            }
        }
        try {
            C53783Qb5 c53783Qb55 = this.A04;
            if (c53783Qb55 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            RB6 rb6A02 = c53783Qb55.A02(j);
            if (rb6A02 == null || rb6A02.A02 < 0) {
                return j2;
            }
            this.A03 = rb6A02;
            this.A00 = rb6A02.A00.presentationTimeUs;
            return j2;
        } catch (Throwable th) {
            throw AbstractC50863Ofy.A0h(AbstractC10760Rg.A0W("Previous pts: ", j2), th);
        }
    }

    @Override // p000X.InterfaceC56003Ru7
    public RB6 ANm(long j) {
        C53783Qb5 c53783Qb5 = this.A04;
        if (c53783Qb5 != null) {
            return c53783Qb5.A01(j);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56003Ru7
    public void AUb() throws Throwable {
        IllegalStateException illegalStateExceptionA00;
        long j;
        AbstractC53801QbX.A02("VideoTranscoderJBMR2", "finish", Arrays.copyOf(new Object[0], 0));
        QZR qzr = new QZR();
        C53783Qb5 c53783Qb5 = this.A04;
        if (c53783Qb5 != null) {
            try {
                c53783Qb5.A05();
            } finally {
                try {
                } catch (Throwable th) {
                }
            }
        }
        QKZ qkz = this.A05;
        if (qkz != null) {
            long j2 = qkz.A01;
            C54109QpU c54109QpU = qkz.A05;
            if (c54109QpU == null) {
                throw AnonymousClass001.A0O();
            }
            synchronized (c54109QpU) {
                j = c54109QpU.A00;
            }
            AbstractC53801QbX.A02("VideoTranscoderJBMR2", "finish: mFrameDropPercent=%s", Arrays.copyOf(new Object[]{Double.valueOf(((j2 - j) / qkz.A01) * 100.0d)}, 1));
            QNM qnm = qkz.A06;
            AbstractC53801QbX.A02("TranscodeOutputSurfaceForJBMR2", "release", Arrays.copyOf(new Object[0], 0));
            Surface surface = qkz.A04;
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture = qkz.A02;
            if (surfaceTexture != null) {
                InterfaceC56029Rua interfaceC56029Rua = qnm.A00;
                if (interfaceC56029Rua != null) {
                    interfaceC56029Rua.C9a(surfaceTexture, qkz.A00);
                }
                surfaceTexture.setOnFrameAvailableListener(null);
                surfaceTexture.release();
            }
            qkz.A04 = null;
            qkz.A02 = null;
            qkz.A05 = null;
            HandlerThread handlerThread = qkz.A03;
            if (handlerThread != null) {
                AbstractC53801QbX.A02("TranscodeOutputSurfaceForJBMR2", "release: mHandlerThread.quitSafely", Arrays.copyOf(new Object[0], 0));
                handlerThread.quitSafely();
                qkz.A03 = null;
            }
        }
        qzr.A02();
    }

    @Override // p000X.InterfaceC56003Ru7
    public long Aiq() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56003Ru7
    public String Air() {
        C53783Qb5 c53783Qb5 = this.A04;
        if (c53783Qb5 != null) {
            return c53783Qb5.A01;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56003Ru7
    public String Ait() {
        C53783Qb5 c53783Qb5 = this.A04;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        MediaCodec mediaCodec = c53783Qb5.A05;
        String name = null;
        try {
            name = mediaCodec.getName();
            return name;
        } catch (IllegalStateException unused) {
            return name;
        }
    }

    @Override // p000X.InterfaceC56003Ru7
    public boolean Bc7() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC56003Ru7
    public void Cik(MediaFormat mediaFormat, QSX qsx, List list, int i, boolean z) {
        C53783Qb5 c53783Qb5;
        C53783Qb5 c53783Qb5A00;
        C24750yX.A0G(qsx, 3);
        this.A09 = i;
        this.A01 = mediaFormat;
        this.A06 = qsx;
        C54579RBo c54579RBo = this.A0B;
        QKZ qkz = new QKZ(c54579RBo.A03, qsx, i);
        this.A05 = qkz;
        boolean zA1N = AnonymousClass001.A1N(qsx.A14() ? 1 : 0);
        this.A08 = zA1N;
        if (zA1N) {
            HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V("videolite_AsyncVideoDecoderThread");
            this.A02 = handlerThreadA0V;
            this.A07 = new C51346OrA(handlerThreadA0V);
        }
        try {
            if (!list.isEmpty() || z) {
                c53783Qb5A00 = c54579RBo.A01.A00(mediaFormat, qkz.A04, qsx, this.A07, list, z);
            } else {
                C54048Qn3 c54048Qn3 = QYO.A01;
                String strA0q = AbstractC50863Ofy.A0q(mediaFormat);
                if (strA0q == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c53783Qb5A00 = c54048Qn3.A06(mediaFormat, qkz.A04, qsx, this.A07, strA0q);
            }
            this.A04 = c53783Qb5A00;
            c53783Qb5A00.A04();
        } catch (Throwable th) {
            if (qsx.A1b() && (c53783Qb5 = this.A04) != null) {
                try {
                    c53783Qb5.A05();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC56003Ru7
    public void CkV(RB6 rb6) throws MediaCodec.CryptoException {
        C53783Qb5 c53783Qb5 = this.A04;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        c53783Qb5.A06(rb6);
    }

    @Override // p000X.InterfaceC56003Ru7
    public boolean D8v() {
        return false;
    }

    @Override // p000X.InterfaceC56003Ru7
    public void DHe(int i, Bitmap bitmap) {
        C24750yX.A0G(bitmap, 1);
        InterfaceC56029Rua interfaceC56029Rua = this.A0B.A03.A00;
        if (interfaceC56029Rua == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC56029Rua.DHe(i, bitmap);
    }

    @Override // p000X.InterfaceC56003Ru7
    public void flush() {
        AbstractC53801QbX.A02("VideoTranscoderJBMR2", "flush", Arrays.copyOf(new Object[0], 0));
        try {
            C53783Qb5 c53783Qb5 = this.A04;
            if (c53783Qb5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c53783Qb5.A03();
            this.A00 = -1L;
            this.A0A = false;
            this.A03 = null;
        } catch (Throwable th) {
            C53783Qb5 c53783Qb52 = this.A04;
            if (c53783Qb52 != null) {
                throw AbstractC50863Ofy.A0h(AbstractC10760Rg.A0Z("codec info: ", c53783Qb52.A01), th);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
    }
}
