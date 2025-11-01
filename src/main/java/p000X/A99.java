package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioPlatformComponentHostImpl;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes5.dex */
public final class A99 implements InterfaceC22194AhS {
    public long A00;
    public long A01;
    public final Handler A02;
    public final A54 A03;
    public final AudioRenderCallback A04 = new AudioRenderCallback() { // from class: X.9CG
        @Override // com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback
        public void onSamplesReady(byte[] bArr, int i, int i2, int i3, int i4) {
            A99 a99 = this.A00;
            if (a99.A05 || !C24750yX.areEqual(Looper.myLooper(), a99.A02.getLooper())) {
                return;
            }
            C8EE c8ee = a99.A06;
            C209519xh c209519xh = c8ee.A0C;
            if (c209519xh != null) {
                c209519xh.A0K = true;
            }
            C209319xM c209319xM = c8ee.A0D;
            if (c209319xM != null) {
                c209319xM.A01(bArr, i4);
            }
            a99.A00();
            int length = c8ee.A02.length;
            if (i4 <= length) {
                a99.A01(c8ee.A00, bArr, i, i4);
                return;
            }
            Buffer bufferLimit = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder()).limit(i4);
            C24750yX.A0K(bufferLimit, "null cannot be cast to non-null type java.nio.ByteBuffer");
            ByteBuffer byteBuffer = (ByteBuffer) bufferLimit;
            while (byteBuffer.position() < i4) {
                int iMin = (int) Math.min(i4 - byteBuffer.position(), length);
                byteBuffer.get(c8ee.A02, 0, iMin);
                a99.A01(c8ee.A00, c8ee.A02, i, iMin);
            }
        }
    };
    public volatile boolean A05;
    public final /* synthetic */ C8EE A06;

    public A99(Handler handler, A54 a54, C8EE c8ee) {
        this.A06 = c8ee;
        this.A03 = a54;
        this.A02 = handler;
    }

    public final void A00() {
        C209519xh c209519xh = this.A06.A0C;
        if (c209519xh == null || this.A01 <= 0) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() - this.A01;
        c209519xh.A0F += jElapsedRealtimeNanos;
        if (jElapsedRealtimeNanos > c209519xh.A0N) {
            c209519xh.A05++;
        }
    }

    public final void A01(long j, byte[] bArr, int i, int i2) {
        if (this.A05) {
            return;
        }
        C8EK c8ek = this.A06.A0E;
        if (c8ek != null) {
            c8ek.A03(bArr, i2, this.A00, j);
        }
        if (i2 > 0) {
            this.A00 += (((i2 / A5R.A00(r1.A02)) / Integer.bitCount(this.A03.A01)) * 1000000) / i;
        }
    }

    public final void A02(RJS rjs, int i, long j) {
        if (this.A05) {
            return;
        }
        C8EK c8ek = this.A06.A0E;
        if (c8ek != null) {
            c8ek.A02(rjs, i, this.A00, j);
        }
        if (i > 0) {
            A54 a54 = this.A03;
            int iBitCount = Integer.bitCount(a54.A01);
            long j2 = this.A00;
            int i2 = a54.A02;
            this.A00 = j2 + ((((i / A5R.A00(i2)) / iBitCount) * 1000000) / a54.A05);
        }
    }

    @Override // p000X.InterfaceC22194AhS
    public void BzB(final RJS rjs, int i, long j) {
        AudioPlatformComponentHost audioPlatformComponentHostAa6;
        Boolean bool;
        if (this.A05) {
            return;
        }
        long jA07 = AbstractC93734aB.A07(j);
        C8EE c8ee = this.A06;
        c8ee.A00 = jA07;
        C209519xh c209519xh = c8ee.A0C;
        if (c209519xh != null) {
            c209519xh.A0E++;
        }
        this.A01 = SystemClock.elapsedRealtimeNanos();
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.A02;
        if (!C24750yX.areEqual(looperMyLooper, handler.getLooper())) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("onDataAvailable() must be invoked on the same thread as the other methods. Looper: ");
            sbA0k.append(Looper.myLooper());
            sbA0k.append(" Expected: ");
            throw AnonymousClass001.A0P(AnonymousClass001.A0b(handler.getLooper(), sbA0k));
        }
        InterfaceC55641Rm4 interfaceC55641Rm4 = (InterfaceC55641Rm4) c8ee.A06.get();
        if (interfaceC55641Rm4 != null && (audioPlatformComponentHostAa6 = interfaceC55641Rm4.Aa6()) != null && (((bool = (Boolean) c8ee.A07.get(audioPlatformComponentHostAa6)) != null && bool.booleanValue()) || C8EE.A00(c8ee))) {
            ByteBuffer byteBuffer = rjs.A02;
            if (c8ee.A03.length != byteBuffer.capacity()) {
                c8ee.A03 = new byte[byteBuffer.capacity()];
            }
            byteBuffer.get(c8ee.A03);
            ((AudioPlatformComponentHostImpl) audioPlatformComponentHostAa6).mRenderCallback = new AudioRenderCallback(rjs, this) { // from class: X.9CH
                public final RJS A00;
                public final /* synthetic */ A99 A01;

                {
                    this.A01 = this;
                    this.A00 = rjs;
                }

                @Override // com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback
                public void onSamplesReady(byte[] bArr, int i2, int i3, int i4, int i5) {
                    A99 a99 = this.A01;
                    if (a99.A05 || !C24750yX.areEqual(Looper.myLooper(), a99.A02.getLooper())) {
                        return;
                    }
                    C8EE c8ee2 = a99.A06;
                    C209519xh c209519xh2 = c8ee2.A0C;
                    if (c209519xh2 != null) {
                        c209519xh2.A0K = true;
                    }
                    C209319xM c209319xM = c8ee2.A0D;
                    if (c209319xM != null) {
                        c209319xM.A01(bArr, i5);
                    }
                    a99.A00();
                    RJS rjs2 = this.A00;
                    ByteBuffer byteBuffer2 = rjs2.A02;
                    byteBuffer2.clear();
                    int iMin = (int) Math.min(byteBuffer2.capacity(), i5);
                    if (i5 > iMin) {
                        c8ee2.A05.Bgo(new C51782P2n(AbstractC10760Rg.A0i("Received too many bytes from AR Engine; dropped ", "bytes", i5 - iMin)), "inprogress_recording_audio_failure", "LegacyAudioPipeline", "", "high", "onSamplesReady", AbstractC165607oQ.A06(c8ee2));
                    }
                    byteBuffer2.put(bArr, 0, iMin);
                    byteBuffer2.flip();
                    a99.A02(rjs2, i5, c8ee2.A00);
                }
            };
            byte[] bArr = c8ee.A03;
            A54 a54 = this.A03;
            if (audioPlatformComponentHostAa6.onInputDataAvailable(bArr, a54.A05, a54.A02, Integer.bitCount(a54.A01), i)) {
                return;
            }
        }
        A00();
        A02(rjs, i, jA07);
    }

    @Override // p000X.InterfaceC22194AhS
    public void BzD(long j, int i, byte[] bArr) {
        AudioPlatformComponentHost audioPlatformComponentHostAa6;
        Boolean bool;
        if (this.A05) {
            return;
        }
        long jA07 = AbstractC93734aB.A07(j);
        C8EE c8ee = this.A06;
        c8ee.A00 = jA07;
        C209519xh c209519xh = c8ee.A0C;
        if (c209519xh != null) {
            c209519xh.A0E++;
        }
        this.A01 = SystemClock.elapsedRealtimeNanos();
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.A02;
        if (!C24750yX.areEqual(looperMyLooper, handler.getLooper())) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("onDataAvailable() must be invoked on the same thread as the other methods. Looper: ");
            sbA0k.append(Looper.myLooper());
            sbA0k.append(" Expected: ");
            throw AnonymousClass001.A0P(AnonymousClass001.A0b(handler.getLooper(), sbA0k));
        }
        InterfaceC55641Rm4 interfaceC55641Rm4 = (InterfaceC55641Rm4) c8ee.A06.get();
        if (interfaceC55641Rm4 != null && (audioPlatformComponentHostAa6 = interfaceC55641Rm4.Aa6()) != null && (((bool = (Boolean) c8ee.A07.get(audioPlatformComponentHostAa6)) != null && bool.booleanValue()) || C8EE.A00(c8ee))) {
            ((AudioPlatformComponentHostImpl) audioPlatformComponentHostAa6).mRenderCallback = this.A04;
            A54 a54 = this.A03;
            if (audioPlatformComponentHostAa6.onInputDataAvailable(bArr, a54.A05, a54.A02, Integer.bitCount(a54.A01), i)) {
                return;
            }
        }
        C209319xM c209319xM = c8ee.A0D;
        if (c209319xM != null) {
            c209319xM.A01(bArr, i);
        }
        A00();
        A01(jA07, bArr, this.A03.A05, i);
    }

    @Override // p000X.InterfaceC22194AhS
    public void C3F(C51782P2n c51782P2n) {
        C8EK c8ek = this.A06.A0E;
        if (c8ek != null) {
            c8ek.A01(c51782P2n);
        }
    }

    @Override // p000X.InterfaceC22194AhS
    public void C66() {
        this.A06.A05.Bgh("recording_start_audio_first_received");
    }
}
