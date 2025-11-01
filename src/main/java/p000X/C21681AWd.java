package p000X;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import org.webrtc.Logging;
import org.webrtc.voiceengine.WebRtcAudioTrack;
import org.webrtc.voiceengine.WebRtcAudioUtils;

/* renamed from: X.AWd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21681AWd extends Thread {
    public static final String __redex_internal_original_name = "WebRtcAudioTrack$AudioTrackThread";
    public volatile boolean A00;
    public final /* synthetic */ WebRtcAudioTrack A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21681AWd(WebRtcAudioTrack webRtcAudioTrack) {
        super("AudioTrackJavaThread");
        this.A01 = webRtcAudioTrack;
        this.A00 = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IllegalStateException {
        AbstractC13400bm.A00(-19, 781364163);
        Logging.m493d(WebRtcAudioTrack.TAG, AbstractC10760Rg.A0Z("AudioTrackThread", WebRtcAudioUtils.getThreadInfo()));
        WebRtcAudioTrack webRtcAudioTrack = this.A01;
        WebRtcAudioTrack.assertTrue(AnonymousClass001.A1P(webRtcAudioTrack.audioTrack.getPlayState(), 3));
        int iCapacity = webRtcAudioTrack.byteBuffer.capacity();
        while (this.A00) {
            webRtcAudioTrack.nativeGetPlayoutData(iCapacity, webRtcAudioTrack.nativeAudioTrack);
            WebRtcAudioTrack.assertTrue(iCapacity <= webRtcAudioTrack.byteBuffer.remaining());
            if (WebRtcAudioTrack.speakerMute) {
                webRtcAudioTrack.byteBuffer.clear();
                webRtcAudioTrack.byteBuffer.put(webRtcAudioTrack.emptyBytes);
                webRtcAudioTrack.byteBuffer.position(0);
            }
            int iWrite = webRtcAudioTrack.audioTrack.write(webRtcAudioTrack.byteBuffer, iCapacity, 0);
            if (iWrite != iCapacity) {
                Logging.m494e(WebRtcAudioTrack.TAG, AbstractC10760Rg.A0V("AudioTrack.write played invalid number of bytes: ", iWrite));
                if (iWrite < 0) {
                    this.A00 = false;
                    webRtcAudioTrack.reportWebRtcAudioTrackError(AbstractC10760Rg.A0V("AudioTrack.write failed: ", iWrite));
                }
            }
            webRtcAudioTrack.byteBuffer.rewind();
            C208019u6 c208019u6 = webRtcAudioTrack.latencyUtils;
            AudioTrack audioTrack = webRtcAudioTrack.audioTrack;
            long j = iWrite;
            int i = c208019u6.A00;
            if (i != 0) {
                long j2 = c208019u6.A03 + (j / i);
                c208019u6.A03 = j2;
                if (c208019u6.A04 && j2 % c208019u6.A02 == 0) {
                    AudioTimestamp audioTimestamp = c208019u6.A05;
                    if (audioTrack.getTimestamp(audioTimestamp)) {
                        long j3 = audioTimestamp.framePosition;
                        double sampleRate = ((audioTimestamp.nanoTime + (((c208019u6.A03 - j3) * 1000000000) / audioTrack.getSampleRate())) - System.nanoTime()) / 1000000.0d;
                        if (sampleRate > 0.0d && sampleRate < 2.147483647E9d) {
                            c208019u6.A01 = (int) sampleRate;
                        }
                        int i2 = c208019u6.A01;
                        if (i2 > 0) {
                            Logging.m493d("WebRtcAudioLatencyUtils", AbstractC10760Rg.A0i("AudioTrack Latency: ", "ms, Disabling furthur measurements", i2));
                            c208019u6.A04 = false;
                        }
                    } else {
                        Logging.m493d("WebRtcAudioLatencyUtils", "Failed to get Timestamp ");
                    }
                }
                int i3 = c208019u6.A01;
                if (i3 > 0) {
                    webRtcAudioTrack.nativeReportWebRtcTrackLatencyInMs(i3, webRtcAudioTrack.nativeAudioTrack);
                }
            }
        }
        try {
            AudioTrack audioTrack2 = webRtcAudioTrack.audioTrack;
            if (audioTrack2 != null) {
                Logging.m493d(WebRtcAudioTrack.TAG, "Calling AudioTrack.stop...");
                audioTrack2.stop();
                Logging.m493d(WebRtcAudioTrack.TAG, "AudioTrack.stop is done.");
            }
        } catch (IllegalStateException e) {
            Logging.m494e(WebRtcAudioTrack.TAG, AbstractC10760Rg.A1C("AudioTrack.stop failed: ", e));
        }
    }
}
