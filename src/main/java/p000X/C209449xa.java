package p000X;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.9xa */
/* loaded from: classes5.dex */
public final class C209449xa {
    public boolean A04;
    public boolean A05;
    public final A1H A06;
    public long A00 = -1;
    public long A02 = -1;
    public long A01 = -1;
    public long A03 = -1;

    public C209449xa(C52667PrK c52667PrK, A1H a1h) {
        this.A06 = a1h;
        this.A05 = c52667PrK != null ? c52667PrK.A05 : false;
        this.A04 = c52667PrK != null ? c52667PrK.A04 : false;
    }

    public int A00(int[] iArr) {
        int iDD7;
        A1H a1h = this.A06;
        synchronized (a1h) {
            try {
                if (a1h.A0A) {
                    iDD7 = a1h.A04.DD7(iArr);
                } else {
                    iDD7 = a1h.A09 ? 190 : 90;
                    if (a1h.A0C) {
                        iDD7 += 200;
                    }
                    if (a1h.A0D) {
                        iDD7 += 400;
                    }
                }
            } finally {
                a1h.A0A = false;
                a1h.A0B = true;
                a1h.A09 = false;
                a1h.A0C = false;
                a1h.A0D = false;
            }
        }
        return iDD7;
    }

    public boolean A01(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        if ((bufferInfo.flags & 2) == 0) {
            long j = bufferInfo.presentationTimeUs;
            long j2 = this.A03;
            if (j <= j2 && j > 0) {
                return false;
            }
            if (this.A01 == -1) {
                this.A01 = j;
            }
            if (j < 0) {
                C18960nH.A0F("MuxerWrapperManager", String.format(null, "Video PTS negative - current pts %d last pts %d ", AbstractC93754aD.A1a(j, j2)));
                j = this.A03 + 1;
            }
            this.A03 = j;
            if (!this.A05) {
                long j3 = -1;
                if (j != -1) {
                    long j4 = this.A01;
                    if (j4 != -1) {
                        j3 = j - j4;
                    }
                }
                bufferInfo.set(bufferInfo.offset, bufferInfo.size, j3, bufferInfo.flags);
            }
        }
        A1H a1h = this.A06;
        if (a1h.A08) {
            return false;
        }
        if (!a1h.A0A) {
            a1h.A0C = true;
            CountDownLatch countDownLatch = a1h.A07;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                a1h.A03.A8h("muxer_sync_barrier_timed_out", String.valueOf(!countDownLatch.await(2L, TimeUnit.SECONDS)));
            }
            A1H.A00(a1h);
            if (!a1h.A0A) {
                return false;
            }
        }
        a1h.A04.DMi(bufferInfo, byteBuffer);
        return true;
    }
}
