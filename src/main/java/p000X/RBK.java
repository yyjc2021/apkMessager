package p000X;

import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RBK implements InterfaceC55996Rty {
    public int A00;
    public int A01;
    public MediaMuxer A02;
    public boolean A03;

    @Override // p000X.InterfaceC55996Rty
    public void AHW(String str) {
        this.A02 = new MediaMuxer(str, 0);
        this.A03 = false;
    }

    @Override // p000X.InterfaceC55996Rty
    public String B1T() {
        return "Platform";
    }

    @Override // p000X.InterfaceC55996Rty
    public boolean BbR() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55996Rty
    public void CwS(MediaFormat mediaFormat) {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = mediaMuxer.addTrack(mediaFormat);
    }

    @Override // p000X.InterfaceC55996Rty
    public void D2I(int i) {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        mediaMuxer.setOrientationHint(i);
    }

    @Override // p000X.InterfaceC55996Rty
    public void D6N(MediaFormat mediaFormat) {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = mediaMuxer.addTrack(mediaFormat);
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMC(InterfaceC55876RrV interfaceC55876RrV) {
        if (interfaceC55876RrV.getByteBuffer() == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i = this.A00;
        ByteBuffer byteBuffer = interfaceC55876RrV.getByteBuffer();
        if (byteBuffer == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        mediaMuxer.writeSampleData(i, byteBuffer, interfaceC55876RrV.AcZ());
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMh(InterfaceC55876RrV interfaceC55876RrV) {
        C24750yX.A0G(interfaceC55876RrV, 0);
        if (interfaceC55876RrV.getByteBuffer() == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i = this.A01;
        ByteBuffer byteBuffer = interfaceC55876RrV.getByteBuffer();
        if (byteBuffer == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        mediaMuxer.writeSampleData(i, byteBuffer, interfaceC55876RrV.AcZ());
    }

    @Override // p000X.InterfaceC55996Rty
    public void start() {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        mediaMuxer.start();
        this.A03 = true;
    }

    @Override // p000X.InterfaceC55996Rty
    public void stop() {
        MediaMuxer mediaMuxer = this.A02;
        if (mediaMuxer == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        mediaMuxer.stop();
        this.A03 = false;
        MediaMuxer mediaMuxer2 = this.A02;
        if (mediaMuxer2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        mediaMuxer2.release();
    }
}
