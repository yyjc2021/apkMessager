package p000X;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public final class A98 implements InterfaceC55786Rpb {
    public InterfaceC22011Ae9 A00;
    public final /* synthetic */ C8EH A03;
    public volatile boolean A02 = false;
    public volatile boolean A01 = false;

    public A98(C8EH c8eh) {
        this.A03 = c8eh;
    }

    @Override // p000X.InterfaceC55786Rpb
    public void BzC(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        if (this.A02) {
            return;
        }
        if ((bufferInfo.flags & 4) != 0) {
            this.A02 = true;
            return;
        }
        if (!this.A01) {
            this.A01 = true;
            this.A03.A0F.Bgh("recording_start_audio_first_encoded");
        }
        C8EH c8eh = this.A03;
        synchronized (c8eh) {
            C8EC c8ec = c8eh.A07;
            if (c8ec != null) {
                c8ec.A04(bufferInfo, C8EM.AUDIO, byteBuffer);
            }
        }
    }

    @Override // p000X.InterfaceC55786Rpb
    public void C3K(Exception exc) {
        if (this.A00 != null) {
            C9TU c9tu = new C9TU(22001, exc);
            C8EH c8eh = this.A03;
            C21272AFb c21272AFb = c8eh.A05;
            if (c21272AFb != null) {
                c9tu.A05(c21272AFb.A00());
            }
            try {
                c9tu.A04("supported_configs", A5R.A01(A5R.A02()));
            } catch (Exception unused) {
            }
            c8eh.A0F.Bgm(c9tu, "inprogress_recording_audio_failure", "AudioRecordingTrack", "", "AudioEncoderCallback", null, AbstractC165607oQ.A06(c8eh));
            this.A00.C2p(c9tu);
            this.A00 = null;
        }
    }
}
