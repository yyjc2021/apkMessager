package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.5gx */
/* loaded from: classes4.dex */
public final class C118095gx {
    public boolean A00 = false;
    public final ConcurrentLinkedQueue A01 = new ConcurrentLinkedQueue();
    public final /* synthetic */ C118085gw A02;

    public C118095gx(C118085gw c118085gw) {
        this.A02 = c118085gw;
    }

    public static InterfaceC165207nX A00(String str, boolean z) throws IOException {
        if (z && str.equals("meta.dav1d.av1.decoder")) {
            try {
                return (InterfaceC165207nX) Class.forName("exoplayer2.av1.src.Dav1dMediaCodecAdapter").getConstructor(null).newInstance(null);
            } catch (Exception e) {
                Log.w(AbstractC50862Ofx.A00(166), String.format("Exception when trying to instantiate %s: %s", "exoplayer2.av1.src.Dav1dMediaCodecAdapter", e.getMessage()));
            }
        }
        final MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        return new InterfaceC165207nX(mediaCodecCreateByCodecName) { // from class: X.6PM
            public final MediaCodec A00;

            {
                this.A00 = mediaCodecCreateByCodecName;
            }

            @Override // p000X.InterfaceC165207nX
            public void AHZ(MediaCrypto mediaCrypto, MediaFormat mediaFormat, Surface surface, Object obj) {
                this.A00.configure(mediaFormat, surface, mediaCrypto, 0);
            }

            @Override // p000X.InterfaceC56015RuL
            public int ANk() {
                return this.A00.dequeueInputBuffer(0L);
            }

            @Override // p000X.InterfaceC56015RuL
            public int ANq(MediaCodec.BufferInfo bufferInfo) {
                int iDequeueOutputBuffer;
                do {
                    iDequeueOutputBuffer = this.A00.dequeueOutputBuffer(bufferInfo, 0L);
                } while (iDequeueOutputBuffer == -3);
                return iDequeueOutputBuffer;
            }

            @Override // p000X.InterfaceC56015RuL
            public ByteBuffer AtC(int i) {
                return this.A00.getInputBuffer(i);
            }

            @Override // p000X.InterfaceC56015RuL
            public ByteBuffer B3j(int i) {
                return this.A00.getOutputBuffer(i);
            }

            @Override // p000X.InterfaceC56015RuL
            public MediaFormat B3l() {
                return this.A00.getOutputFormat();
            }

            @Override // p000X.InterfaceC165207nX
            public Pair B58() {
                return C18O.A09(C18O.A0Z(), 0);
            }

            @Override // p000X.InterfaceC165207nX
            public int BKS() {
                return 0;
            }

            @Override // p000X.InterfaceC165207nX
            public /* synthetic */ boolean Bai(int i) {
                return false;
            }

            @Override // p000X.InterfaceC56015RuL
            public boolean Bl7() {
                return false;
            }

            @Override // p000X.InterfaceC56015RuL
            public void CkX(int i, int i2, long j, int i3) throws MediaCodec.CryptoException {
                this.A00.queueInputBuffer(i, 0, i2, j, i3);
            }

            @Override // p000X.InterfaceC56015RuL
            public void CkY(C6KJ c6kj, int i, long j) throws MediaCodec.CryptoException {
                this.A00.queueSecureInputBuffer(i, 0, c6kj.A04, j, 0);
            }

            @Override // p000X.InterfaceC56015RuL
            public void Cmu(int i, long j) {
                this.A00.releaseOutputBuffer(i, j);
            }

            @Override // p000X.InterfaceC56015RuL
            public void Cmy(int i) {
                this.A00.releaseOutputBuffer(i, false);
            }

            @Override // p000X.InterfaceC56015RuL
            public void D22(Handler handler, final InterfaceC55602RlP interfaceC55602RlP) {
                this.A00.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: X.Qpl
                    @Override // android.media.MediaCodec.OnFrameRenderedListener
                    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                        interfaceC55602RlP.C71(j);
                    }
                }, handler);
            }

            @Override // p000X.InterfaceC56015RuL
            public void D2P(Surface surface) {
                this.A00.setOutputSurface(surface);
            }

            @Override // p000X.InterfaceC56015RuL
            public void D2W(Bundle bundle) {
                this.A00.setParameters(bundle);
            }

            @Override // p000X.InterfaceC56015RuL
            public void D6W(int i) {
                this.A00.setVideoScalingMode(i);
            }

            @Override // p000X.InterfaceC56015RuL
            public void flush() {
                this.A00.flush();
            }

            @Override // p000X.InterfaceC56015RuL
            public void release() {
                this.A00.release();
            }

            @Override // p000X.InterfaceC165207nX
            public void reset() {
                this.A00.reset();
            }

            @Override // p000X.InterfaceC165207nX
            public void start() {
                this.A00.start();
            }

            @Override // p000X.InterfaceC165207nX
            public void stop() {
                this.A00.stop();
            }
        };
    }

    public static void A01(InterfaceC165207nX interfaceC165207nX, C118095gx c118095gx, C6K7 c6k7, Boolean bool) {
        try {
            if (!c6k7.A0Q || (!bool.booleanValue() && !c6k7.A0P)) {
                interfaceC165207nX.stop();
            }
        } finally {
            C118085gw c118085gw = c118095gx.A02;
            C7B1 c7b1 = c118085gw.A01;
            if (c7b1 == null) {
                c7b1 = C154937Lh.A00;
            }
            c7b1.A02(interfaceC165207nX.hashCode());
            interfaceC165207nX.release();
            C7B1 c7b12 = c118085gw.A01;
            if (c7b12 == null) {
                c7b12 = C154937Lh.A00;
            }
            c7b12.A01(interfaceC165207nX.hashCode());
        }
    }

    public static void A02(InterfaceC165207nX interfaceC165207nX, C118095gx c118095gx, String str) {
        Set set;
        C118085gw c118085gw = c118095gx.A02;
        synchronized (c118085gw.A05) {
            set = (Set) c118085gw.A05.get(str);
        }
        if (set != null) {
            synchronized (set) {
                if (set.remove(interfaceC165207nX)) {
                    c118085gw.A00--;
                }
            }
        }
    }
}
