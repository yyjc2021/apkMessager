package p000X;

import android.media.MediaFormat;
import com.facebook.ffmpeg.FFMpegAVStream;
import com.facebook.ffmpeg.FFMpegBadDataException;
import com.facebook.ffmpeg.FFMpegBufferInfo;
import com.facebook.ffmpeg.FFMpegMediaFormat;
import com.facebook.ffmpeg.FFMpegMediaMuxer;

/* loaded from: classes10.dex */
public final class RAX implements InterfaceC55978Rte {
    public FFMpegAVStream A00;
    public FFMpegAVStream A01;
    public FFMpegMediaMuxer A02;
    public final FFMpegBufferInfo A03;
    public final QEY A04;

    public RAX(QEY qey) {
        C24750yX.A0G(qey, 1);
        this.A04 = qey;
        this.A03 = new FFMpegBufferInfo();
    }

    @Override // p000X.InterfaceC55978Rte
    public void AHW(String str) {
        FFMpegMediaMuxer fFMpegMediaMuxer = new FFMpegMediaMuxer(this.A04.A00, str, false, null, -1, false, null);
        fFMpegMediaMuxer.initialize();
        this.A02 = fFMpegMediaMuxer;
    }

    @Override // p000X.InterfaceC55978Rte
    public void CwS(MediaFormat mediaFormat) {
        C24750yX.A0G(mediaFormat, 0);
        FFMpegMediaMuxer fFMpegMediaMuxer = this.A02;
        if (fFMpegMediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = fFMpegMediaMuxer.A00(FFMpegMediaFormat.toFFMpegMediaFormat(mediaFormat), -1);
    }

    @Override // p000X.InterfaceC55978Rte
    public void D2I(int i) {
        FFMpegAVStream fFMpegAVStream = this.A01;
        if (fFMpegAVStream == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegAVStream.setOrientationHint(i);
    }

    @Override // p000X.InterfaceC55978Rte
    public void D6N(MediaFormat mediaFormat) {
        FFMpegMediaMuxer fFMpegMediaMuxer = this.A02;
        if (fFMpegMediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = fFMpegMediaMuxer.A00(FFMpegMediaFormat.toFFMpegMediaFormat(mediaFormat), -1);
    }

    @Override // p000X.InterfaceC55978Rte
    public void DMB(InterfaceC55817RqD interfaceC55817RqD) throws C52298PkC {
        try {
            FFMpegBufferInfo fFMpegBufferInfo = this.A03;
            fFMpegBufferInfo.A00(interfaceC55817RqD.AcZ());
            FFMpegAVStream fFMpegAVStream = this.A00;
            if (fFMpegAVStream == null) {
                throw AnonymousClass001.A0O();
            }
            fFMpegAVStream.writeFrame(fFMpegBufferInfo, interfaceC55817RqD.getByteBuffer());
        } catch (FFMpegBadDataException e) {
            throw new C52298PkC(e);
        }
    }

    @Override // p000X.InterfaceC55978Rte
    public void DMg(InterfaceC55817RqD interfaceC55817RqD) throws C52298PkC {
        try {
            FFMpegBufferInfo fFMpegBufferInfo = this.A03;
            fFMpegBufferInfo.A00(interfaceC55817RqD.AcZ());
            FFMpegAVStream fFMpegAVStream = this.A01;
            if (fFMpegAVStream == null) {
                throw AnonymousClass001.A0O();
            }
            fFMpegAVStream.writeFrame(fFMpegBufferInfo, interfaceC55817RqD.getByteBuffer());
        } catch (FFMpegBadDataException e) {
            throw new C52298PkC(e);
        }
    }

    @Override // p000X.InterfaceC55978Rte
    public void start() {
        FFMpegMediaMuxer fFMpegMediaMuxer = this.A02;
        if (fFMpegMediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegMediaMuxer.A01();
    }

    @Override // p000X.InterfaceC55978Rte
    public void stop() {
        FFMpegMediaMuxer fFMpegMediaMuxer = this.A02;
        if (fFMpegMediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegMediaMuxer.A02();
    }

    public RAX() {
        this.A04 = (QEY) AbstractC272018e.A05(148401);
        this.A03 = new FFMpegBufferInfo();
    }
}
