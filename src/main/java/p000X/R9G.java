package p000X;

import android.net.Uri;
import java.util.List;

/* loaded from: classes10.dex */
public final class R9G implements InterfaceC163877lC {
    public List A00;

    @Override // p000X.InterfaceC163877lC
    public void AQ8(Object obj) {
        String str;
        String strValueOf;
        String str2;
        String str3;
        C24750yX.A0G(obj, 0);
        if (obj instanceof C132016Je) {
            C132016Je c132016Je = (C132016Je) obj;
            str = "VideoPlayRequest";
            AQ9("VideoPlayRequest", "mClientPlayerType", c132016Je.A0X);
            AQ9("VideoPlayRequest", "mRenderMode", String.valueOf(c132016Je.A0E));
            AQ9("VideoPlayRequest", "mIsApiBroadcast", String.valueOf(c132016Je.A0q));
            AQ9("VideoPlayRequest", "mPlayLowestQuality", String.valueOf(c132016Je.A12));
            AQ9("VideoPlayRequest", "mPrepareExoplayerUponPrepare", String.valueOf(c132016Je.A13));
            switch (c132016Je.A0V.intValue()) {
                case 1:
                    str3 = "MODERATE";
                    break;
                case 2:
                    str3 = "AGGRESSIVE";
                    break;
                default:
                    str3 = "DEFAULT";
                    break;
            }
            AQ9("VideoPlayRequest", "mReadAheadBufferPolicy", str3);
            AQ9("VideoPlayRequest", "mStartPositionMs", String.valueOf(c132016Je.A0F));
            AQ9("VideoPlayRequest", "mCanRaisePriority", String.valueOf(false));
            AQ9("VideoPlayRequest", "mWatermarkInPauseMs", String.valueOf(c132016Je.A0H));
            AQ9("VideoPlayRequest", "mOverridingPlayerWatermarkBeforePlayedMs", String.valueOf(c132016Je.A0B));
            AQ9("VideoPlayRequest", "mOverridingPlayerWarmUpWatermarkMs", String.valueOf(c132016Je.A0A));
            AQ9("VideoPlayRequest", "mLoadDataBeforePlayed", String.valueOf(c132016Je.A0y));
            AQ9("VideoPlayRequest", "mSeekToPreviousKeyFrame", String.valueOf(c132016Je.A15));
            AQ9("VideoPlayRequest", "mEnableLazyAudioLoading", String.valueOf(c132016Je.A0j));
            AQ9("VideoPlayRequest", "mBufferForUnpausePlaybackFactor", String.valueOf(c132016Je.A00));
            AQ9("VideoPlayRequest", "mAudioFocusType", String.valueOf(c132016Je.A02));
            if (c132016Je.A0R == null) {
                AQ9("VideoPlayRequest", "ERROR", "mVideoSourceNotExist");
            }
            AQ9("VideoPlayRequest", "mShouldCropToFit", String.valueOf(c132016Je.A16));
            strValueOf = String.valueOf(c132016Je.A0z);
            str2 = "mNeedCentering";
        } else if (obj instanceof C131986Jb) {
            C131986Jb c131986Jb = (C131986Jb) obj;
            Uri uri = c131986Jb.A06;
            str = "VideoSource";
            AQ9("VideoSource", "mUri", uri != null ? String.valueOf(uri) : "");
            Uri uri2 = c131986Jb.A05;
            AQ9("VideoSource", "mSubtitleUri", uri2 != null ? String.valueOf(uri2) : "");
            AQ9("VideoSource", "mVideoId", c131986Jb.A0K);
            AQ9("VideoSource", "mManifestContent", c131986Jb.A0B);
            AQ9("VideoSource", "mVideoCodec", c131986Jb.A0I);
            AQ9("VideoSource", "mPlayOrigin", c131986Jb.A0C);
            AQ9("VideoSource", "mPlaySubOrigin", c131986Jb.A0D);
            AQ9("VideoSource", "mVideoType", c131986Jb.A08.toString());
            AQ9("VideoSource", "mTrackerId", c131986Jb.A0H);
            AQ9("VideoSource", "mIsSpherical", String.valueOf(c131986Jb.A0T));
            AQ9("VideoSource", "mIsSponsored", String.valueOf(c131986Jb.A0U));
            AQ9("VideoSource", "mIsLiveTraceEnabled", String.valueOf(c131986Jb.A0S));
            AQ9("VideoSource", "mIsAudioDataListenerEnabled", String.valueOf(c131986Jb.A0P));
            AQ9("VideoSource", "mRenderMode", c131986Jb.A0G);
            AQ9("VideoSource", "mIsBroadcast", String.valueOf(c131986Jb.A0Q));
            AQ9("VideoSource", "mContentType", c131986Jb.A07.toString());
            strValueOf = c131986Jb.A03().toString();
            str2 = "isValid()";
        } else if (obj instanceof C6JP) {
            C6JP c6jp = (C6JP) obj;
            str = "ServicePlayerState";
            AQ9("ServicePlayerState", "mTimeMs", String.valueOf(c6jp.A0P));
            AQ9("ServicePlayerState", "mIsPlaying", String.valueOf(c6jp.A0k));
            AQ9("ServicePlayerState", "mIsVisuallyPlaying", String.valueOf(c6jp.A0m));
            AQ9("ServicePlayerState", "mIsBuffering", String.valueOf(c6jp.A0h));
            AQ9("ServicePlayerState", "mDuration", String.valueOf(c6jp.A0p));
            AQ9("ServicePlayerState", "mAudioDuration", String.valueOf(c6jp.A0C));
            AQ9("ServicePlayerState", "mAbsoluteCurrentPosition", String.valueOf(c6jp.A0B));
            AQ9("ServicePlayerState", "mRelativeCurrentPosition", String.valueOf(c6jp.A0L));
            AQ9("ServicePlayerState", "mBufferedPosition", String.valueOf(c6jp.A0F));
            AQ9("ServicePlayerState", "mStreamingFormat", c6jp.A0e);
            AQ9("ServicePlayerState", "mStallStart", String.valueOf(c6jp.A0N));
            AQ9("ServicePlayerState", "mStallStop", String.valueOf(c6jp.A0O));
            AQ9("ServicePlayerState", "mNumDashStreams", String.valueOf(c6jp.A07));
            AQ9("ServicePlayerState", "mNumDashAudioStreams", String.valueOf(c6jp.A06));
            AQ9("ServicePlayerState", "mDashManifestAvailabilityStartEpochTimeMs", String.valueOf(c6jp.A0I));
            AQ9("ServicePlayerState", "mExecutedSeekRequestSeqNum", String.valueOf(c6jp.A0J));
            AQ9("ServicePlayerState", "mLiveWindowStartEpochTimeMs", String.valueOf(c6jp.A0K));
            AQ9("ServicePlayerState", "mCurrentEpochTimePositionMs", String.valueOf(c6jp.A0G));
            strValueOf = String.valueOf(c6jp.A0H);
            str2 = "mCurrentLiveOffsetMs";
        } else {
            if (!(obj instanceof C6JQ)) {
                return;
            }
            C6JQ c6jq = (C6JQ) obj;
            str = "LiveState";
            AQ9("LiveState", "mTimeMs", String.valueOf(c6jq.A09));
            AQ9("LiveState", "mLiveManifestFirstAvTimeMs", String.valueOf(c6jq.A03));
            AQ9("LiveState", "mStaleManifestCount", String.valueOf(c6jq.A00));
            AQ9("LiveState", "mLiveManifestServerTimeMs", String.valueOf(c6jq.A07));
            AQ9("LiveState", "mLiveManifestLastVideoFrameTimeMs", String.valueOf(c6jq.A06));
            AQ9("LiveState", "mPublishFrameTime", String.valueOf(c6jq.A08));
            strValueOf = String.valueOf(c6jq.A02);
            str2 = "mLiveEdgePositionMs";
        }
        AQ9(str, str2, strValueOf);
    }

    @Override // p000X.InterfaceC163877lC
    public void AQ9(String str, String str2, String str3) {
        this.A00.add(new C53539QNe(str, str2, str3));
    }
}
