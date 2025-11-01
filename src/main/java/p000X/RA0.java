package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RA0 implements InterfaceC56000Ru3 {
    public MediaCodec A00;
    public Surface A01;
    public Integer A02;
    public boolean A03;
    public MediaFormat A04;
    public boolean A05;
    public ByteBuffer[] A06;
    public ByteBuffer[] A07;

    @Override // p000X.InterfaceC56000Ru3
    public C54538R9z ANl(long j) {
        if (this.A01 != null) {
            throw C18N.A0k();
        }
        int iDequeueInputBuffer = this.A00.dequeueInputBuffer(j);
        if (iDequeueInputBuffer < 0) {
            return null;
        }
        ByteBuffer[] byteBufferArr = this.A06;
        if (byteBufferArr != null) {
            return new C54538R9z(iDequeueInputBuffer, byteBufferArr[iDequeueInputBuffer], null);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56000Ru3
    public C54538R9z ANn(long j) {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        MediaCodec mediaCodec = this.A00;
        int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j);
        if (iDequeueOutputBuffer >= 0) {
            ByteBuffer[] byteBufferArr = this.A07;
            if (byteBufferArr != null) {
                return new C54538R9z(iDequeueOutputBuffer, byteBufferArr[iDequeueOutputBuffer], bufferInfo);
            }
            throw AnonymousClass001.A0O();
        }
        if (iDequeueOutputBuffer == -3) {
            this.A07 = mediaCodec.getOutputBuffers();
            return null;
        }
        if (iDequeueOutputBuffer != -2) {
            return null;
        }
        this.A04 = mediaCodec.getOutputFormat();
        C54538R9z c54538R9z = new C54538R9z(-1, null, null);
        c54538R9z.A00 = true;
        return c54538R9z;
    }

    @Override // p000X.InterfaceC56000Ru3
    public void Af1() {
        MediaCodec mediaCodec = this.A00;
        if (mediaCodec != null) {
            try {
                mediaCodec.getName();
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // p000X.InterfaceC56000Ru3
    public Surface AtJ() {
        if (this.A02 != C0RG.A01) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        Surface surface = this.A01;
        if (surface != null) {
            return surface;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56000Ru3
    public MediaFormat B3l() {
        MediaFormat mediaFormat = this.A04;
        if (mediaFormat != null) {
            return mediaFormat;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56000Ru3
    public void CkU(C54538R9z c54538R9z) throws MediaCodec.CryptoException {
        MediaCodec.BufferInfo bufferInfoAcZ = c54538R9z.AcZ();
        this.A00.queueInputBuffer(c54538R9z.A02, bufferInfoAcZ.offset, bufferInfoAcZ.size, bufferInfoAcZ.presentationTimeUs, bufferInfoAcZ.flags);
    }

    @Override // p000X.InterfaceC56000Ru3
    public void Cmv(C54538R9z c54538R9z) {
        Cmw(c54538R9z, this.A03);
    }

    @Override // p000X.InterfaceC56000Ru3
    public void Cmw(C54538R9z c54538R9z, boolean z) {
        int i = c54538R9z.A02;
        if (i >= 0) {
            this.A00.releaseOutputBuffer(i, z);
        }
    }

    @Override // p000X.InterfaceC56000Ru3
    public void DAs() {
        if (this.A02 != C0RG.A01) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        this.A00.signalEndOfInputStream();
    }

    @Override // p000X.InterfaceC56000Ru3
    public void start() {
        MediaCodec mediaCodec = this.A00;
        mediaCodec.start();
        this.A05 = true;
        if (this.A01 == null) {
            this.A06 = mediaCodec.getInputBuffers();
        }
        this.A07 = mediaCodec.getOutputBuffers();
    }

    @Override // p000X.InterfaceC56000Ru3
    public void stop() {
        MediaCodec mediaCodec = this.A00;
        if (mediaCodec != null) {
            if (this.A05) {
                this.A05 = false;
                try {
                    mediaCodec.stop();
                } catch (IllegalStateException e) {
                    C18960nH.A0Q("DefaultMediaCodecWrap", e, "mediaCodecWrapper.stop(): Ignoring IllegalStateException from redundant call");
                }
            }
            try {
                mediaCodec.release();
            } catch (IllegalStateException e2) {
                C18960nH.A0Q("DefaultMediaCodecWrap", e2, "mediaCodecWrapper.release(): Ignoring IllegalStateException from redundant call");
            }
            this.A06 = null;
            this.A07 = null;
            this.A04 = null;
        }
        Surface surface = this.A01;
        if (surface != null) {
            surface.release();
        }
    }
}
