package p000X;

import com.facebook.cameracore.audio.fbaaudiopostprocessing.AudioPostProcessor;
import java.nio.ByteBuffer;

/* renamed from: X.QQx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53599QQx {
    public InterfaceC55787Rpd A00;
    public final int A01;
    public final long A02;
    public final AudioPostProcessor A03;
    public volatile boolean A04 = false;

    public C53599QQx(float f, int i, int i2, int i3) {
        this.A01 = i;
        this.A03 = new AudioPostProcessor(i, (i2 / i3) / 2, f, 3, i3);
        this.A02 = AbstractC50863Ofy.A03(r2 * 1000000, f);
    }

    public int A00() {
        if (this.A04) {
            return this.A03.processNext();
        }
        return 1003;
    }

    public int A01(long j, ByteBuffer byteBuffer, int i) {
        if (!this.A04) {
            return 1003;
        }
        if (this.A01 != 3) {
            return 1002;
        }
        int iPushToQueue = this.A03.pushToQueue(j, byteBuffer, i);
        return (iPushToQueue == 0 || iPushToQueue == 4) ? 0 : 1004;
    }

    public int A02(InterfaceC55787Rpd interfaceC55787Rpd, float[] fArr, long[] jArr, int i, int i2) {
        if (this.A01 != 3) {
            return 1002;
        }
        this.A00 = interfaceC55787Rpd;
        int iCreatePushPCMMixingGraph = this.A03.createPushPCMMixingGraph(i, 3, i2, fArr, new C54344R1r(this), jArr);
        if (iCreatePushPCMMixingGraph == 0 || iCreatePushPCMMixingGraph == 4) {
            this.A04 = true;
            return 0;
        }
        this.A04 = false;
        return 1001;
    }
}
