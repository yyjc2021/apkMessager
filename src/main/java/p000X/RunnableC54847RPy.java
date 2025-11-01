package p000X;

import android.os.SystemClock;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import java.nio.ByteBuffer;

/* renamed from: X.RPy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54847RPy implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineImpl$5";
    public final /* synthetic */ AbstractC52362Pm0 A00;
    public final /* synthetic */ AudioPipelineImpl A01;

    public RunnableC54847RPy(AbstractC52362Pm0 abstractC52362Pm0, AudioPipelineImpl audioPipelineImpl) {
        this.A01 = audioPipelineImpl;
        this.A00 = abstractC52362Pm0;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        QMK qmk;
        C51782P2n c51782P2n;
        int iWrite;
        AbstractC52362Pm0 abstractC52362Pm0;
        int iProcessAndPullSpeaker;
        String str;
        AudioPipelineImpl audioPipelineImpl = this.A01;
        if (audioPipelineImpl.mDestructed.get()) {
            audioPipelineImpl.mPlatformOutputErrorCallback.A00(new C51782P2n("Executing player on dead JNI"));
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            abstractC52362Pm0 = this.A00;
        } catch (RuntimeException e) {
            audioPipelineImpl.mPlatformOutputErrorCallback.A00(new C51782P2n(e.getMessage(), e, 40000));
        }
        if (abstractC52362Pm0 instanceof C51654Ox6) {
            C51654Ox6 c51654Ox6 = (C51654Ox6) abstractC52362Pm0;
            ByteBuffer byteBuffer = c51654Ox6.A00;
            byteBuffer.clear();
            try {
                if (AudioPipelineImpl.IS_UNIT_TEST) {
                    iProcessAndPullSpeaker = 0;
                } else {
                    iProcessAndPullSpeaker = c51654Ox6.A01.processAndPullSpeakerWithByteBuffer(byteBuffer, ((AbstractC52362Pm0) c51654Ox6).A00);
                    if (iProcessAndPullSpeaker == 0) {
                    }
                    byteBuffer.flip();
                }
                byteBuffer.position(((AbstractC52362Pm0) c51654Ox6).A00);
                byteBuffer.flip();
            } catch (Throwable th) {
                byteBuffer.flip();
                throw th;
            }
        } else {
            Ox5 ox5 = (Ox5) abstractC52362Pm0;
            if (!AudioPipelineImpl.IS_UNIT_TEST) {
                iProcessAndPullSpeaker = ox5.A01.processAndPullSpeaker(ox5.A00, ((AbstractC52362Pm0) ox5).A00);
            }
            if (audioPipelineImpl.mAudioTrack == null) {
                long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                C209519xh c209519xh = audioPipelineImpl.mAudioRenderPerfStats;
                c209519xh.A0F += jElapsedRealtimeNanos2;
                c209519xh.A0E++;
                AbstractC52362Pm0 abstractC52362Pm02 = this.A00;
                if (abstractC52362Pm02 instanceof C51654Ox6) {
                    C51654Ox6 c51654Ox62 = (C51654Ox6) abstractC52362Pm02;
                    AudioPipelineImpl audioPipelineImpl2 = c51654Ox62.A01;
                    AnonymousClass066.A00(audioPipelineImpl2.mAudioTrack);
                    iWrite = audioPipelineImpl2.mAudioTrack.write(c51654Ox62.A00, ((AbstractC52362Pm0) c51654Ox62).A00, 0);
                } else {
                    Ox5 ox52 = (Ox5) abstractC52362Pm02;
                    AudioPipelineImpl audioPipelineImpl3 = ox52.A01;
                    AnonymousClass066.A00(audioPipelineImpl3.mAudioTrack);
                    iWrite = audioPipelineImpl3.mAudioTrack.write(ox52.A00, 0, ((AbstractC52362Pm0) ox52).A00);
                }
                if (iWrite < 0) {
                    QMK qmk2 = audioPipelineImpl.mPlatformOutputErrorCallback;
                    String strValueOf = String.valueOf(iWrite);
                    C51782P2n c51782P2n2 = new C51782P2n("Audio Track write failed");
                    c51782P2n2.A04("audio_track_error_code", strValueOf);
                    qmk2.A00(c51782P2n2);
                }
                z = true;
                if (audioPipelineImpl.mAudioPlayerThread != null) {
                    audioPipelineImpl.mAudioPlayerThread.postDelayed(this, z ? 0L : 10L);
                    return;
                }
                return;
            }
            qmk = audioPipelineImpl.mPlatformOutputErrorCallback;
            c51782P2n = new C51782P2n("Audio Track is null");
            qmk.A00(c51782P2n);
            if (audioPipelineImpl.mAudioPlayerThread != null) {
            }
        }
        if (iProcessAndPullSpeaker != 0) {
            if (iProcessAndPullSpeaker == 14) {
                return;
            }
            if (iProcessAndPullSpeaker == 20) {
                str = "Empty data in Speaker Node";
            } else if (iProcessAndPullSpeaker == 4) {
                str = "Stop Output in progress, dropping audio";
            } else {
                qmk = audioPipelineImpl.mPlatformOutputErrorCallback;
                String strA00 = AbstractC52931Pvt.A00(iProcessAndPullSpeaker);
                c51782P2n = new C51782P2n("FBA error while requesting speaker data");
                c51782P2n.A04("fba_error_code", strA00);
                qmk.A00(c51782P2n);
            }
            C18960nH.A0F("AudioPipeline", str);
        } else if (audioPipelineImpl.mAudioTrack == null) {
        }
        if (audioPipelineImpl.mAudioPlayerThread != null) {
        }
    }
}
