package p000X;

import android.media.MediaCodec;
import com.facebook.common.dextricks.StringTreeSet;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R7B implements InterfaceC55865RrJ {
    public InterfaceC22011Ae9 A00;
    public volatile boolean A01;
    public volatile boolean A02 = false;
    public final /* synthetic */ AbstractC51170OlU A03;

    public R7B(AbstractC51170OlU abstractC51170OlU) {
        this.A03 = abstractC51170OlU;
    }

    @Override // p000X.InterfaceC55865RrJ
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
            this.A03.A0B.Bgh("recording_start_video_first_encoded");
        }
        AbstractC51170OlU abstractC51170OlU = this.A03;
        if (abstractC51170OlU.A0A.BXU(StringTreeSet.OFFSET_BASE_ENCODING)) {
            C8EP c8ep = abstractC51170OlU.A0C;
            c8ep.A03++;
            int i = c8ep.A02 + 1;
            c8ep.A02 = i;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c8ep.A04 == 0) {
                c8ep.A04 = jCurrentTimeMillis;
            }
            long j = c8ep.A06;
            if (j == 0) {
                c8ep.A07 = jCurrentTimeMillis;
                c8ep.A06 = jCurrentTimeMillis;
                j = jCurrentTimeMillis;
            }
            if (jCurrentTimeMillis > c8ep.A07 + 1000) {
                if (i < 30) {
                    c8ep.A05 += 30 - i;
                    c8ep.A01 += 30 - i;
                }
                if (jCurrentTimeMillis > j + LocationComponentOptions.STALE_STATE_DELAY_MS) {
                    C18N.A1S(c8ep.A09, c8ep.A01);
                    c8ep.A01 = 0;
                    c8ep.A06 = jCurrentTimeMillis;
                }
                c8ep.A07 = jCurrentTimeMillis;
                c8ep.A02 = 0;
            }
        }
        synchronized (abstractC51170OlU) {
            C8EC c8ec = abstractC51170OlU.A02;
            if (c8ec != null) {
                c8ec.A04(bufferInfo, C8EM.VIDEO, byteBuffer);
            }
        }
    }

    @Override // p000X.InterfaceC55865RrJ
    public void BzL() {
    }

    @Override // p000X.InterfaceC55865RrJ
    public void C3L(Exception exc, Map map) {
        if (this.A00 != null) {
            C9TU c9tu = new C9TU(23202, exc);
            c9tu.A05(map);
            AbstractC51170OlU abstractC51170OlU = this.A03;
            abstractC51170OlU.A0B.Bgm(c9tu, "inprogress_recording_video_failure", "AbstractVideoRecordingTrack", "", "VideoEncoderCallback", null, AbstractC165607oQ.A06(abstractC51170OlU));
            this.A00.C2p(c9tu);
        }
    }
}
