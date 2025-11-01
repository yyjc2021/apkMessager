package p000X;

import android.media.AudioRecord;
import java.nio.ByteBuffer;
import org.webrtc.Logging;
import org.webrtc.voiceengine.WebRtcAudioRecord;
import org.webrtc.voiceengine.WebRtcAudioUtils;

/* renamed from: X.AWc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21680AWc extends Thread {
    public static final String __redex_internal_original_name = "WebRtcAudioRecord$AudioRecordThread";
    public volatile boolean A00;
    public final /* synthetic */ WebRtcAudioRecord A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21680AWc(WebRtcAudioRecord webRtcAudioRecord) {
        super("AudioRecordJavaThread");
        this.A01 = webRtcAudioRecord;
        this.A00 = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IllegalStateException {
        AbstractC13400bm.A00(-19, -1358886515);
        Logging.m493d(WebRtcAudioRecord.TAG, AbstractC10760Rg.A0Z("AudioRecordThread", WebRtcAudioUtils.getThreadInfo()));
        WebRtcAudioRecord webRtcAudioRecord = this.A01;
        WebRtcAudioRecord.assertTrue(AnonymousClass001.A1P(webRtcAudioRecord.audioRecord.getRecordingState(), 3));
        System.nanoTime();
        while (this.A00) {
            AudioRecord audioRecord = webRtcAudioRecord.audioRecord;
            ByteBuffer byteBuffer = webRtcAudioRecord.byteBuffer;
            int i = audioRecord.read(byteBuffer, byteBuffer.capacity());
            if (i == webRtcAudioRecord.byteBuffer.capacity()) {
                if (WebRtcAudioRecord.microphoneMute) {
                    webRtcAudioRecord.byteBuffer.clear();
                    webRtcAudioRecord.byteBuffer.put(webRtcAudioRecord.emptyBytes);
                }
                if (this.A00) {
                    webRtcAudioRecord.nativeDataIsRecorded(i, webRtcAudioRecord.nativeAudioRecord);
                }
            } else {
                String strA0V = AbstractC10760Rg.A0V("AudioRecord.read failed: ", i);
                Logging.m494e(WebRtcAudioRecord.TAG, strA0V);
                if (i == -3) {
                    this.A00 = false;
                    webRtcAudioRecord.reportWebRtcAudioRecordError(strA0V);
                }
            }
        }
        try {
            AudioRecord audioRecord2 = webRtcAudioRecord.audioRecord;
            if (audioRecord2 != null) {
                audioRecord2.stop();
            }
        } catch (IllegalStateException e) {
            Logging.m494e(WebRtcAudioRecord.TAG, AbstractC10760Rg.A1C("AudioRecord.stop failed: ", e));
        }
    }
}
