package p000X;

import android.media.MediaFormat;
import android.media.MediaMuxer;

/* loaded from: classes10.dex */
public final class RAW implements InterfaceC55978Rte {
    public int A00;
    public int A01;
    public MediaMuxer A02;

    @Override // p000X.InterfaceC55978Rte
    public void AHW(String str) {
        this.A02 = new MediaMuxer(str, 0);
    }

    @Override // p000X.InterfaceC55978Rte
    public void CwS(MediaFormat mediaFormat) {
        C24750yX.A0G(mediaFormat, 0);
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = mediaMuxer.addTrack(mediaFormat);
    }

    @Override // p000X.InterfaceC55978Rte
    public void D2I(int i) {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        mediaMuxer.setOrientationHint(i);
    }

    @Override // p000X.InterfaceC55978Rte
    public void D6N(MediaFormat mediaFormat) {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = mediaMuxer.addTrack(mediaFormat);
    }

    @Override // p000X.InterfaceC55978Rte
    public void DMB(InterfaceC55817RqD interfaceC55817RqD) {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        mediaMuxer.writeSampleData(this.A00, interfaceC55817RqD.getByteBuffer(), interfaceC55817RqD.AcZ());
    }

    @Override // p000X.InterfaceC55978Rte
    public void DMg(InterfaceC55817RqD interfaceC55817RqD) {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        mediaMuxer.writeSampleData(this.A01, interfaceC55817RqD.getByteBuffer(), interfaceC55817RqD.AcZ());
    }

    @Override // p000X.InterfaceC55978Rte
    public void start() {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        mediaMuxer.start();
    }

    @Override // p000X.InterfaceC55978Rte
    public void stop() {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer != null) {
            mediaMuxer.stop();
            mediaMuxer.release();
        }
    }
}
