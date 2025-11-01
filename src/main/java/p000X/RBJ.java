package p000X;

import android.media.MediaFormat;
import com.facebook.ffmpeg.FFMpegAVStream;
import com.facebook.ffmpeg.FFMpegBadDataException;
import com.facebook.ffmpeg.FFMpegBufferInfo;
import com.facebook.ffmpeg.FFMpegMediaFormat;
import com.facebook.ffmpeg.FFMpegMediaMuxer;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RBJ implements InterfaceC55996Rty {
    public int A00;
    public int A01;
    public FFMpegBufferInfo A02;
    public C117345fP A03;
    public String A04;
    public String A05;
    public Map A06;
    public boolean A07;
    public boolean A08;
    public FFMpegAVStream A09;
    public FFMpegAVStream A0A;
    public FFMpegMediaMuxer A0B;
    public boolean A0C;

    @Override // p000X.InterfaceC55996Rty
    public void AHW(String str) {
        FFMpegMediaMuxer fFMpegMediaMuxer = new FFMpegMediaMuxer(this.A03, str, this.A07, this.A04, this.A01, this.A08, this.A06, null, true);
        fFMpegMediaMuxer.initialize();
        this.A0B = fFMpegMediaMuxer;
    }

    @Override // p000X.InterfaceC55996Rty
    public String B1T() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55996Rty
    public boolean BbR() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC55996Rty
    public void CwS(MediaFormat mediaFormat) {
        FFMpegMediaMuxer fFMpegMediaMuxer = this.A0B;
        if (fFMpegMediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        this.A09 = fFMpegMediaMuxer.A00(FFMpegMediaFormat.toFFMpegMediaFormat(mediaFormat), -1);
    }

    @Override // p000X.InterfaceC55996Rty
    public void D2I(int i) {
        FFMpegAVStream fFMpegAVStream = this.A0A;
        if (fFMpegAVStream == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegAVStream.setOrientationHint(i);
    }

    @Override // p000X.InterfaceC55996Rty
    public void D6N(MediaFormat mediaFormat) {
        FFMpegMediaMuxer fFMpegMediaMuxer = this.A0B;
        if (fFMpegMediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        this.A0A = fFMpegMediaMuxer.A00(FFMpegMediaFormat.toFFMpegMediaFormat(mediaFormat), this.A00);
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMC(InterfaceC55876RrV interfaceC55876RrV) throws C52300PkE {
        try {
            FFMpegBufferInfo fFMpegBufferInfo = this.A02;
            fFMpegBufferInfo.A00(interfaceC55876RrV.AcZ());
            FFMpegAVStream fFMpegAVStream = this.A09;
            if (fFMpegAVStream == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ByteBuffer byteBuffer = interfaceC55876RrV.getByteBuffer();
            if (byteBuffer == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            fFMpegAVStream.writeFrame(fFMpegBufferInfo, byteBuffer);
        } catch (FFMpegBadDataException e) {
            throw new C52300PkE(e);
        }
    }

    @Override // p000X.InterfaceC55996Rty
    public void DMh(InterfaceC55876RrV interfaceC55876RrV) throws C52300PkE {
        C24750yX.A0G(interfaceC55876RrV, 0);
        try {
            FFMpegBufferInfo fFMpegBufferInfo = this.A02;
            fFMpegBufferInfo.A00(interfaceC55876RrV.AcZ());
            FFMpegAVStream fFMpegAVStream = this.A0A;
            if (fFMpegAVStream == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ByteBuffer byteBuffer = interfaceC55876RrV.getByteBuffer();
            if (byteBuffer == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            fFMpegAVStream.writeFrame(fFMpegBufferInfo, byteBuffer);
        } catch (FFMpegBadDataException e) {
            throw new C52300PkE(e);
        }
    }

    @Override // p000X.InterfaceC55996Rty
    public void start() {
        FFMpegMediaMuxer fFMpegMediaMuxer = this.A0B;
        if (fFMpegMediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegMediaMuxer.A01();
        this.A0C = true;
    }

    @Override // p000X.InterfaceC55996Rty
    public void stop() {
        FFMpegMediaMuxer fFMpegMediaMuxer = this.A0B;
        if (fFMpegMediaMuxer == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegMediaMuxer.A02();
        this.A0C = false;
    }
}
