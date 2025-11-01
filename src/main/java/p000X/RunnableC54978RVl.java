package p000X;

import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioPlatformComponentHostImpl;
import com.facebook.cameracore.mediapipeline.services.audio.implementation.MicrophoneSink;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioRenderCallback;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.HashMap;

/* renamed from: X.RVl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54978RVl implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineRecorderImpl$2$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ RJS A05;
    public final /* synthetic */ QEB A06;

    public RunnableC54978RVl(RJS rjs, QEB qeb, int i, int i2, int i3, int i4, long j) {
        this.A06 = qeb;
        this.A05 = rjs;
        this.A03 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A00 = i4;
        this.A04 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jA00;
        long j;
        Boolean bool;
        int captureSamples;
        C52373PmB c52373PmB;
        C54340R1n c54340R1n = this.A06.A00;
        C209519xh c209519xh = c54340R1n.A0H;
        if (c209519xh != null) {
            c209519xh.A0E++;
        }
        try {
            if (c54340R1n.A0C) {
                C54340R1n.A02(c54340R1n);
                long j2 = this.A04;
                C54340R1n.A03(c54340R1n, j2, c54340R1n.A00);
                RJS rjs = this.A05;
                int i = this.A00;
                long j3 = c54340R1n.A00;
                C8EK c8ek = c54340R1n.A0K;
                if (c8ek != null) {
                    c8ek.A02(rjs, i, j3, j2);
                }
                jA00 = C54340R1n.A00(this.A03, this.A02, this.A01, i);
                j = c54340R1n.A00;
            } else {
                RJS rjs2 = this.A05;
                int i2 = this.A03;
                int i3 = this.A02;
                int i4 = this.A01;
                int i5 = this.A00;
                long j4 = this.A04;
                InterfaceC55641Rm4 interfaceC55641Rm4 = (InterfaceC55641Rm4) c54340R1n.A0A.get();
                if (interfaceC55641Rm4 != null) {
                    AudioPlatformComponentHost audioPlatformComponentHostAa6 = interfaceC55641Rm4.Aa6();
                    AudioRenderCallback audioRenderCallback = c54340R1n.A0J;
                    if (audioPlatformComponentHostAa6 != null && audioRenderCallback != null && (((bool = (Boolean) c54340R1n.A0B.get(audioPlatformComponentHostAa6)) != null && bool.booleanValue()) || C54340R1n.A04(c54340R1n))) {
                        ByteBuffer byteBuffer = rjs2.A02;
                        if (c54340R1n.A0F.length != byteBuffer.capacity()) {
                            c54340R1n.A0F = new byte[byteBuffer.capacity()];
                        }
                        byteBuffer.get(c54340R1n.A0F);
                        AudioPlatformComponentHostImpl audioPlatformComponentHostImpl = (AudioPlatformComponentHostImpl) audioPlatformComponentHostAa6;
                        audioPlatformComponentHostImpl.mRenderCallback = new C51705OyY(rjs2, c54340R1n);
                        if (audioPlatformComponentHostImpl.mIsRecording) {
                            if (audioPlatformComponentHostImpl.mAudioServiceController == null) {
                                C18960nH.A03(AudioPlatformComponentHostImpl.class, "Service is already destroyed but buffers are still being pumped through");
                            } else if (i5 < 0) {
                                C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Negative buffer size for input data: %d", Integer.valueOf(i5));
                            } else {
                                if (i5 % 2 > 0) {
                                    C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Odd buffer size for input data: %d", Integer.valueOf(i5));
                                }
                                int i6 = (i5 / 2) / i4;
                                if (audioPlatformComponentHostImpl.mMicrophoneSink != null) {
                                    int i7 = i6 * i4;
                                    if (audioPlatformComponentHostImpl.mInputSamples.length < i7) {
                                        audioPlatformComponentHostImpl.mInputSamples = new short[i6 * 2];
                                    }
                                    byteBuffer.order(ByteOrder.nativeOrder());
                                    byteBuffer.position(0);
                                    byteBuffer.asShortBuffer().get(audioPlatformComponentHostImpl.mInputSamples, 0, i7);
                                    if (audioPlatformComponentHostImpl.mMicrophoneSinkSemaphore.tryAcquire()) {
                                        MicrophoneSink microphoneSink = audioPlatformComponentHostImpl.mMicrophoneSink;
                                        if (microphoneSink != null) {
                                            microphoneSink.write(audioPlatformComponentHostImpl.mInputSamples, i6, i2);
                                        }
                                        audioPlatformComponentHostImpl.mMicrophoneSinkSemaphore.release();
                                    }
                                }
                                AnonymousClass066.A02(audioPlatformComponentHostImpl.mRenderCallback, "%s > renderSamples() > mRenderCallback is null", AudioPlatformComponentHostImpl.class);
                                if (audioPlatformComponentHostImpl.mOutputSamples.length < i6 * i4) {
                                    audioPlatformComponentHostImpl.mOutputSamples = new short[i6 * 2 * i4];
                                }
                                if (audioPlatformComponentHostImpl.mAudioServiceController != null && (captureSamples = audioPlatformComponentHostImpl.mAudioServiceController.readCaptureSamples(audioPlatformComponentHostImpl.mOutputSamples, i6, i2)) != 0) {
                                    int i8 = captureSamples * 2;
                                    if (audioPlatformComponentHostImpl.mOutputBytes.length < i8) {
                                        audioPlatformComponentHostImpl.mOutputBytes = new byte[i8 * 2];
                                    }
                                    byteBuffer.clear();
                                    byteBuffer.order(ByteOrder.nativeOrder());
                                    ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
                                    int iMin = Math.min(shortBufferAsShortBuffer.capacity(), captureSamples * i4);
                                    if (iMin > shortBufferAsShortBuffer.capacity() && (c52373PmB = audioPlatformComponentHostImpl.mAudioLogger) != null) {
                                        long jA06 = AbstractC165607oQ.A06(audioPlatformComponentHostImpl);
                                        HashMap mapA0w = AnonymousClass001.A0w();
                                        String strA00 = AbstractC165597oP.A00(197);
                                        InterfaceC56158Rwx interfaceC56158Rwx = c52373PmB.A00;
                                        if (interfaceC56158Rwx != null) {
                                            interfaceC56158Rwx.BfD(strA00, "AudioPlatformComponentHostImpl", mapA0w, jA06);
                                        }
                                    }
                                    shortBufferAsShortBuffer.put(audioPlatformComponentHostImpl.mOutputSamples, 0, iMin);
                                    byteBuffer.flip();
                                    audioPlatformComponentHostImpl.mRenderCallback.onSamplesReady(null, i2, i3, i4, iMin * 2);
                                    return;
                                }
                            }
                        }
                    }
                }
                C54340R1n.A02(c54340R1n);
                C54340R1n.A03(c54340R1n, j4, c54340R1n.A00);
                long j5 = c54340R1n.A00;
                C8EK c8ek2 = c54340R1n.A0K;
                if (c8ek2 != null) {
                    c8ek2.A02(rjs2, i5, j5, j4);
                }
                j = c54340R1n.A00;
                jA00 = C54340R1n.A00(i2, i3, i4, i5);
            }
            c54340R1n.A00 = j + jA00;
        } catch (Exception e) {
            C8EK c8ek3 = c54340R1n.A0K;
            if (c8ek3 != null) {
                c8ek3.A01(new C51782P2n(40000, e));
            }
        }
    }
}
