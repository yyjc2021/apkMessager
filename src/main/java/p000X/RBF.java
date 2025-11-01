package p000X;

import android.media.MediaFormat;
import com.facebook.ffmpeg.FFMpegMediaDemuxer;
import com.facebook.ffmpeg.FFMpegMediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RBF implements InterfaceC56002Ru5 {
    public int A00;
    public C117345fP A01;
    public FFMpegMediaDemuxer A02;

    @Override // p000X.InterfaceC56002Ru5
    public boolean A80() {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer != null) {
            return fFMpegMediaDemuxer.advance();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56002Ru5
    public int BBZ() {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer != null) {
            return fFMpegMediaDemuxer.getSampleFlags();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56002Ru5
    public long BBb() {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer != null) {
            return fFMpegMediaDemuxer.getSampleTime();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56002Ru5
    public int BBc() {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer != null) {
            return fFMpegMediaDemuxer.getSampleTrackIndex();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56002Ru5
    public int BKb() {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer != null) {
            return fFMpegMediaDemuxer.getTrackCount();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56002Ru5
    public MediaFormat BKc(int i) {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer == null) {
            throw AnonymousClass001.A0P("Media Demuxer is null");
        }
        FFMpegMediaFormat trackFormat = fFMpegMediaDemuxer.getTrackFormat(i);
        if (trackFormat == null) {
            return null;
        }
        if (C24750yX.areEqual(Pfp.A03.value, AnonymousClass001.A0c("mime", trackFormat.mMap))) {
            trackFormat.setString("mime", Pfp.A02.value);
        }
        MediaFormat mediaFormat = new MediaFormat();
        Iterator itA0v = C18O.A0v(trackFormat.mMap);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            V v = FFMpegMediaFormat.ALL_KEYS.get(strA0h);
            if (v == String.class) {
                mediaFormat.setString(strA0h, AnonymousClass001.A0c(strA0h, trackFormat.mMap));
            } else if (v == Integer.class) {
                mediaFormat.setInteger(strA0h, C18P.A03(C18N.A0m(strA0h, trackFormat.mMap)));
            } else if (v == Long.class) {
                mediaFormat.setLong(strA0h, AbstractC93754aD.A0A(C18N.A0m(strA0h, trackFormat.mMap)));
            } else if (v == Float.class) {
                Number numberA0m = C18N.A0m(strA0h, trackFormat.mMap);
                mediaFormat.setFloat(strA0h, numberA0m != null ? numberA0m.floatValue() : 0.0f);
            } else if (v == ByteBuffer.class) {
                mediaFormat.setByteBuffer(strA0h, (ByteBuffer) trackFormat.mMap.get(strA0h));
            }
        }
        return mediaFormat;
    }

    @Override // p000X.InterfaceC56002Ru5
    public int Cl3(ByteBuffer byteBuffer) {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer != null) {
            return fFMpegMediaDemuxer.readSampleData(byteBuffer, 0);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56002Ru5
    public void CuZ(long j, int i) {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegMediaDemuxer.seekTo(this.A00, j, i);
    }

    @Override // p000X.InterfaceC56002Ru5
    public void Cuj(int i) {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegMediaDemuxer.selectTrack(i);
        this.A00 = i;
    }

    @Override // p000X.InterfaceC56002Ru5
    public void CyG(String str) throws IOException {
        C24750yX.A0G(str, 0);
        try {
            FFMpegMediaDemuxer fFMpegMediaDemuxer = new FFMpegMediaDemuxer(this.A01, str, new FFMpegMediaDemuxer.Options());
            this.A02 = fFMpegMediaDemuxer;
            fFMpegMediaDemuxer.initialize();
        } catch (Exception e) {
            throw new IOException("create ffmpeg concat file failed", e);
        }
    }

    @Override // p000X.InterfaceC56002Ru5
    public void release() {
        FFMpegMediaDemuxer fFMpegMediaDemuxer = this.A02;
        if (fFMpegMediaDemuxer == null) {
            throw AnonymousClass001.A0O();
        }
        fFMpegMediaDemuxer.release();
    }
}
