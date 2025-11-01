package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class R77 implements InterfaceC22244AiO {
    public int A00;
    public MediaMuxer A01;
    public volatile boolean A02;
    public volatile boolean A03;
    public volatile boolean A04;
    public volatile boolean A05;
    public volatile boolean A06;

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
        this.A01 = new MediaMuxer(str, i);
        this.A03 = false;
        this.A04 = false;
        this.A02 = false;
        this.A06 = false;
        this.A05 = false;
    }

    @Override // p000X.InterfaceC22244AiO
    public void ARa() {
        MediaMuxer mediaMuxer = this.A01;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                this.A01.release();
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // p000X.InterfaceC22244AiO
    public void CwS(MediaFormat mediaFormat) {
        throw AnonymousClass001.A0T("VideoOnlyMuxer does not accept an audio format.");
    }

    @Override // p000X.InterfaceC22244AiO
    public void D2J() {
        MediaMuxer mediaMuxer = this.A01;
        if (mediaMuxer != null) {
            mediaMuxer.setOrientationHint(0);
        }
    }

    @Override // p000X.InterfaceC22244AiO
    public void D6N(MediaFormat mediaFormat) {
        MediaMuxer mediaMuxer = this.A01;
        if (mediaMuxer != null) {
            this.A00 = mediaMuxer.addTrack(mediaFormat);
            this.A04 = true;
        }
    }

    @Override // p000X.InterfaceC22244AiO
    public int DD7(int[] iArr) {
        int i;
        if (this.A01 != null) {
            if (!this.A04 || this.A03) {
                i = 0;
            } else {
                i = 4;
                if (this.A02) {
                    i = 5;
                }
            }
            if (i == 0) {
                this.A01.stop();
                this.A01.release();
            }
        } else {
            i = 1;
        }
        this.A03 = false;
        this.A01 = null;
        this.A00 = 0;
        return (i == 0 || this.A05) ? i : this.A06 ? i + 20 : i + 10;
    }

    @Override // p000X.InterfaceC22244AiO
    public void DMD(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        throw AnonymousClass001.A0T("VideoOnlyMuxer does not have audio to write.");
    }

    @Override // p000X.InterfaceC22244AiO
    public void DMi(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        MediaMuxer mediaMuxer;
        this.A02 = true;
        if ((bufferInfo.flags & 2) != 0 || (mediaMuxer = this.A01) == null) {
            return;
        }
        mediaMuxer.writeSampleData(this.A00, byteBuffer, bufferInfo);
        this.A03 = true;
    }

    @Override // p000X.InterfaceC22244AiO
    public void start() {
        this.A06 = true;
        MediaMuxer mediaMuxer = this.A01;
        if (mediaMuxer != null) {
            mediaMuxer.start();
            this.A05 = true;
        }
    }
}
