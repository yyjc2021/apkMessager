package p000X;

import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import com.facebook.rsys.audio.frame.AudioFrameData;
import com.facebook.rsys.audio.frame.gen.AudioFrame;
import com.facebook.rsys.audio.frame.gen.AudioFrameMetadata;
import java.nio.ShortBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.ASs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21594ASs implements Runnable {
    public static final String __redex_internal_original_name = "ScreenShareAudioCapturer$startCapture$1";
    public final /* synthetic */ MediaProjection A00;
    public final /* synthetic */ C201159ga A01;

    public RunnableC21594ASs(MediaProjection mediaProjection, C201159ga c201159ga) {
        this.A01 = c201159ga;
        this.A00 = mediaProjection;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[Catch: Exception -> 0x00c5, all -> 0x00d7, TryCatch #2 {Exception -> 0x00c5, all -> 0x00d7, blocks: (B:3:0x000f, B:5:0x0013, B:6:0x002e, B:8:0x0036, B:10:0x003a, B:12:0x003e, B:14:0x0048, B:16:0x0055, B:22:0x0063, B:23:0x0076, B:19:0x005a, B:28:0x00b9, B:29:0x00c4, B:24:0x00a0, B:25:0x00a7, B:26:0x00ae, B:27:0x00b2), top: B:42:0x000f }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ShortBuffer shortBuffer;
        int length;
        C201159ga c201159ga = this.A01;
        C200439eQ c200439eQ = (C200439eQ) c201159ga.A04.invoke(this.A00);
        try {
        } catch (Exception unused) {
        } catch (Throwable th) {
            AudioRecord audioRecord = c200439eQ.A00;
            if (audioRecord != null) {
                audioRecord.release();
            }
            c200439eQ.A00 = null;
            c200439eQ.A02 = null;
            c201159ga.A03.set(false);
            throw th;
        }
        if (c200439eQ.A00 != null) {
            throw AnonymousClass001.A0P("Session already active");
        }
        c200439eQ.A02 = (ShortBuffer) c200439eQ.A03.invoke();
        MediaProjection mediaProjection = c200439eQ.A01;
        int i = AbstractC204729na.A00;
        AudioRecord audioRecordA00 = AbstractC203759lw.A00(mediaProjection, i);
        c200439eQ.A00 = audioRecordA00;
        audioRecordA00.startRecording();
        C200049d7 c200049d7 = c201159ga.A01;
        C199399bQ c199399bQ = c201159ga.A00;
        while (c201159ga.A03.get()) {
            AudioRecord audioRecord2 = c200439eQ.A00;
            if (audioRecord2 != null && (shortBuffer = c200439eQ.A02) != null) {
                int i2 = audioRecord2.read(shortBuffer.array(), 0, i);
                if (i2 < 0) {
                    C198639Zx c198639Zx = new C198639Zx();
                    c198639Zx.message = "No audio frame data available";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c198639Zx;
                }
                short[] sArrArray = shortBuffer.array();
                C24750yX.A0C(sArrArray);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                short[] sArr = c200049d7.A01;
                if (sArr != null) {
                    int length2 = sArr.length;
                    length = sArrArray.length;
                    if (length2 != length) {
                        length = sArrArray.length;
                        sArr = new short[length];
                        c200049d7.A01 = sArr;
                    }
                }
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    sArr[i4] = (short) C09670Ly.A01(sArrArray[i3] * c200049d7.A00);
                    i3++;
                    i4++;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AudioFrameData audioFrameData = new AudioFrameData();
                audioFrameData.mNativeHolder = AudioFrameData.initNativeHolder(sArr);
                audioFrameData.mAudioData = sArr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AudioFrame audioFrameCreateFrame = AudioFrame.CProxy.createFrame(audioFrameData, new AudioFrameMetadata(16000, 1, i2, false, null));
                C24750yX.A0C(audioFrameCreateFrame);
                c199399bQ.A00.handleAudioData(audioFrameCreateFrame, false);
                audioFrameData.releaseAndSyncFromNative();
            }
            throw AnonymousClass001.A0P("captureAudio() called on an uninitialized AudioRecorder.");
        }
        c200049d7.A01 = null;
        AudioRecord audioRecord3 = c200439eQ.A00;
        if (audioRecord3 != null) {
            audioRecord3.release();
        }
        c200439eQ.A00 = null;
        c200439eQ.A02 = null;
        c201159ga.A03.set(false);
    }
}
