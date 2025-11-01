package p000X;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public class RBE implements InterfaceC56002Ru5 {
    public MediaExtractor A00;

    @Override // p000X.InterfaceC56002Ru5
    public boolean A80() {
        return this.A00.advance();
    }

    @Override // p000X.InterfaceC56002Ru5
    public int BBZ() {
        return this.A00.getSampleFlags();
    }

    @Override // p000X.InterfaceC56002Ru5
    public long BBb() {
        return this.A00.getSampleTime();
    }

    @Override // p000X.InterfaceC56002Ru5
    public int BBc() {
        return this.A00.getSampleTrackIndex();
    }

    @Override // p000X.InterfaceC56002Ru5
    public int BKb() {
        return this.A00.getTrackCount();
    }

    @Override // p000X.InterfaceC56002Ru5
    public MediaFormat BKc(int i) {
        MediaFormat trackFormat = this.A00.getTrackFormat(i);
        C24750yX.A0C(trackFormat);
        return trackFormat;
    }

    @Override // p000X.InterfaceC56002Ru5
    public int Cl3(ByteBuffer byteBuffer) {
        return this.A00.readSampleData(byteBuffer, 0);
    }

    @Override // p000X.InterfaceC56002Ru5
    public void CuZ(long j, int i) {
        this.A00.seekTo(j, i);
    }

    @Override // p000X.InterfaceC56002Ru5
    public void Cuj(int i) {
        this.A00.selectTrack(i);
    }

    @Override // p000X.InterfaceC56002Ru5
    public void CyG(String str) throws IOException {
        C24750yX.A0G(str, 0);
        this.A00.setDataSource(str);
    }

    @Override // p000X.InterfaceC56002Ru5
    public void release() {
        this.A00.release();
    }
}
