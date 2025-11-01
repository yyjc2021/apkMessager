package p000X;

import com.facebook.cameracore.mediapipeline.services.video.implementation.VideoPlaybackItem;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class RM0 implements Runnable {
    public static final String __redex_internal_original_name = "VideoPlaybackItem$1";
    public final /* synthetic */ VideoPlaybackItem A00;

    public RM0(VideoPlaybackItem videoPlaybackItem) {
        this.A00 = videoPlaybackItem;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            VideoPlaybackItem videoPlaybackItem = this.A00;
            String str = videoPlaybackItem.mVideoUri;
            if (str.startsWith("/")) {
                videoPlaybackItem.mMediaPlayer.setDataSource(str);
            } else {
                HashMap mapA0w = AnonymousClass001.A0w();
                if (!videoPlaybackItem.mRedirectAllowed) {
                    mapA0w.put("android-allow-cross-domain-redirect", ConstantsKt.CAMERA_ID_FRONT);
                }
                videoPlaybackItem.mMediaPlayer.setDataSource(videoPlaybackItem.mContext, C0C4.A04(videoPlaybackItem.mVideoUri), mapA0w);
            }
            videoPlaybackItem.mMediaPlayer.setOnPreparedListener(videoPlaybackItem);
            videoPlaybackItem.mMediaPlayer.setOnCompletionListener(videoPlaybackItem);
            videoPlaybackItem.mMediaPlayer.setVolume(0.0f, 0.0f);
            videoPlaybackItem.mMediaPlayer.prepareAsync();
        } catch (IOException | IllegalArgumentException | IllegalStateException | SecurityException unused) {
            this.A00.mHasError.set(true);
        }
    }
}
