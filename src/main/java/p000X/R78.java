package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class R78 implements InterfaceC22244AiO {
    public int A00;
    public int A01;
    public MediaMuxer A02;
    public volatile boolean A03;
    public volatile boolean A04;
    public volatile boolean A05;
    public volatile boolean A06;
    public volatile boolean A07;
    public volatile boolean A08;
    public volatile boolean A09;
    public volatile boolean A0A;

    @Override // p000X.InterfaceC22244AiO
    public void AHW(String str) {
        AHX(str, C0RG.A00);
    }

    @Override // p000X.InterfaceC22244AiO
    public void AHX(String str, Integer num) {
        int i;
        switch (num.intValue()) {
            case 1:
                i = 1;
                break;
            case 2:
                i = -1;
                break;
            default:
                i = 0;
                break;
        }
        this.A02 = new MediaMuxer(str, i);
        this.A04 = false;
        this.A07 = false;
        this.A03 = false;
        this.A06 = false;
        this.A0A = false;
        this.A09 = false;
    }

    @Override // p000X.InterfaceC22244AiO
    public void ARa() {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                this.A02.release();
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // p000X.InterfaceC22244AiO
    public void CwS(MediaFormat mediaFormat) {
        this.A00 = this.A02.addTrack(mediaFormat);
        this.A05 = true;
    }

    @Override // p000X.InterfaceC22244AiO
    public void D2J() {
        this.A02.setOrientationHint(0);
    }

    @Override // p000X.InterfaceC22244AiO
    public void D6N(MediaFormat mediaFormat) {
        this.A01 = this.A02.addTrack(mediaFormat);
        this.A08 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004b A[Catch: all -> 0x006c, PHI: r1
      0x004b: PHI (r1v1 int) = (r1v0 int), (r1v6 int) binds: [B:4:0x0005, B:26:0x0049] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x006c, blocks: (B:3:0x0002, B:5:0x0007, B:7:0x000b, B:9:0x000f, B:12:0x0016, B:14:0x001a, B:16:0x001e, B:19:0x0024, B:22:0x0033, B:23:0x0036, B:27:0x004b, B:29:0x004f, B:33:0x0057, B:32:0x0054), top: B:42:0x0002 }] */
    @Override // p000X.InterfaceC22244AiO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int DD7(int[] iArr) {
        int i;
        try {
            int i2 = 1;
            if (this.A02 != null) {
                if (this.A05 && !this.A04) {
                    i = 2;
                    if (this.A03) {
                        i = 3;
                    }
                } else if (!this.A08 || this.A07) {
                    i = 0;
                    iArr[0] = 1;
                    if (EnumC198159Xu.A00.A00(C9YJ.MUXER_STOP_TIMEOUT)) {
                        try {
                            Thread.sleep(10000L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    this.A02.stop();
                    iArr[0] = 2;
                    this.A02.release();
                    iArr[0] = 3;
                } else {
                    i = 4;
                    if (this.A06) {
                        i = 5;
                    }
                }
                i2 = i;
                if (i != 0) {
                }
            } else if (!this.A09) {
                i2 = this.A0A ? i2 + 20 : i2 + 10;
            }
            return i2;
        } finally {
            this.A04 = false;
            this.A07 = false;
            this.A03 = false;
            this.A06 = false;
            this.A0A = false;
            this.A09 = false;
            this.A02 = null;
            this.A00 = 0;
            this.A01 = 0;
        }
    }

    @Override // p000X.InterfaceC22244AiO
    public void DMD(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int length = "nativeWriteAudio".length();
        if (length != 0) {
            AbstractC53794QbQ.A01("nativeWriteAudio");
        }
        try {
            this.A03 = true;
            this.A02.writeSampleData(this.A00, byteBuffer, bufferInfo);
            this.A04 = true;
            if (length != 0) {
                AbstractC53794QbQ.A00();
            }
        } catch (Throwable th) {
            if (length != 0) {
                try {
                    AbstractC53794QbQ.A00();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC22244AiO
    public void DMi(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int length = "nativeWriteVideo".length();
        if (length != 0) {
            AbstractC53794QbQ.A01("nativeWriteVideo");
        }
        try {
            this.A06 = true;
            if ((bufferInfo.flags & 2) == 0) {
                this.A02.writeSampleData(this.A01, byteBuffer, bufferInfo);
                this.A07 = true;
            }
            if (length != 0) {
                AbstractC53794QbQ.A00();
            }
        } catch (Throwable th) {
            if (length != 0) {
                try {
                    AbstractC53794QbQ.A00();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC22244AiO
    public void start() throws InterruptedException {
        this.A0A = true;
        if (EnumC198159Xu.A00.A00(C9YJ.MUXER_START_TIMEOUT)) {
            try {
                Thread.sleep(10000L);
            } catch (InterruptedException unused) {
            }
        }
        this.A02.start();
        this.A09 = true;
    }
}
