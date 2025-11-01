package p000X;

import android.net.Uri;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;

/* loaded from: classes10.dex */
public final class R9H implements InterfaceC163877lC {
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
            AQ9("ServicePlayerState", "mExecutedSeekRequestSeqNum", String.valueOf(c6jp.A0J));
            AQ9("ServicePlayerState", "mIsMixedCodecManifest", String.valueOf(c6jp.A0j));
            AQ9("ServicePlayerState", "mVideoCodecSwitchedDuringPlayback", String.valueOf(c6jp.A0n));
            AQ9("ServicePlayerState", "mManifestFilteringLog", c6jp.A0c);
            AQ9("ServicePlayerState", "mPlayerPoolLog", c6jp.A0d);
            AQ9("ServicePlayerState", "mDroppedFrameCount", String.valueOf(c6jp.A04));
            AQ9("ServicePlayerState", "mLargeDroppedFrameCount", String.valueOf(c6jp.A05));
            AQ9("ServicePlayerState", "mVeryLargeDroppedFrameCount", String.valueOf(c6jp.A0A));
            strValueOf = String.valueOf(c6jp.A08);
            str2 = "mRenderedFrameCount";
        } else {
            if (!(obj instanceof C6JQ)) {
                if (obj instanceof C53877Qho) {
                    C53877Qho c53877Qho = (C53877Qho) obj;
                    AQ9("ExoPlaybackStats", "playbackCount", String.valueOf(c53877Qho.A0B));
                    List list = c53877Qho.A0b;
                    C24750yX.A0B(list);
                    AQ9("ExoPlaybackStats", "playbackStateHistory", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list, Rfu.A00, -1));
                    AQ9("ExoPlaybackStats", "firstReportedTimeMs", String.valueOf(c53877Qho.A0I));
                    AQ9("ExoPlaybackStats", "foregroundPlaybackCount", String.valueOf(c53877Qho.A06));
                    AQ9("ExoPlaybackStats", "abandonedBeforeReadyCount", String.valueOf(c53877Qho.A00));
                    AQ9("ExoPlaybackStats", "endedCount", String.valueOf(c53877Qho.A03));
                    AQ9("ExoPlaybackStats", "backgroundJoiningCount", String.valueOf(c53877Qho.A02));
                    AQ9("ExoPlaybackStats", "totalValidJoinTimeMs", String.valueOf(c53877Qho.A0S));
                    AQ9("ExoPlaybackStats", "validJoinTimeCount", String.valueOf(c53877Qho.A0H));
                    AQ9("ExoPlaybackStats", "totalPauseCount", String.valueOf(c53877Qho.A0E));
                    AQ9("ExoPlaybackStats", "totalPauseBufferCount", String.valueOf(c53877Qho.A0D));
                    AQ9("ExoPlaybackStats", "totalSeekCount", String.valueOf(c53877Qho.A0G));
                    AQ9("ExoPlaybackStats", "totalRebufferCount", String.valueOf(c53877Qho.A0F));
                    AQ9("ExoPlaybackStats", "maxRebufferTimeMs", String.valueOf(c53877Qho.A0J));
                    AQ9("ExoPlaybackStats", "adPlaybackCount", String.valueOf(c53877Qho.A01));
                    List list2 = c53877Qho.A0c;
                    C24750yX.A0B(list2);
                    Rft rft = Rft.A00;
                    AQ9("ExoPlaybackStats", "videoFormatHistory", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list2, rft, -1));
                    List list3 = c53877Qho.A0X;
                    C24750yX.A0B(list3);
                    AQ9("ExoPlaybackStats", "audioFormatHistory", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list3, rft, -1));
                    AQ9("ExoPlaybackStats", "totalVideoFormatHeightTimeMs", String.valueOf(c53877Qho.A0V));
                    AQ9("ExoPlaybackStats", "totalVideoFormatHeightTimeProduct", String.valueOf(c53877Qho.A0W));
                    AQ9("ExoPlaybackStats", "totalVideoFormatBitrateTimeMs", String.valueOf(c53877Qho.A0T));
                    AQ9("ExoPlaybackStats", "totalVideoFormatBitrateTimeProduct", String.valueOf(c53877Qho.A0U));
                    AQ9("ExoPlaybackStats", "totalAudioFormatTimeMs", String.valueOf(c53877Qho.A0L));
                    AQ9("ExoPlaybackStats", "totalAudioFormatBitrateTimeProduct", String.valueOf(c53877Qho.A0K));
                    AQ9("ExoPlaybackStats", "initialVideoFormatHeightCount", String.valueOf(c53877Qho.A09));
                    AQ9("ExoPlaybackStats", "initialVideoFormatBitrateCount", String.valueOf(c53877Qho.A08));
                    AQ9("ExoPlaybackStats", "totalInitialVideoFormatHeight", String.valueOf(c53877Qho.A0C));
                    AQ9("ExoPlaybackStats", "totalInitialVideoFormatBitrate", String.valueOf(c53877Qho.A0R));
                    AQ9("ExoPlaybackStats", "initialAudioFormatBitrateCount", String.valueOf(c53877Qho.A07));
                    AQ9("ExoPlaybackStats", "totalInitialAudioFormatBitrate", String.valueOf(c53877Qho.A0Q));
                    AQ9("ExoPlaybackStats", "totalBandwidthTimeMs", String.valueOf(c53877Qho.A0O));
                    AQ9("ExoPlaybackStats", "totalBandwidthBytes", String.valueOf(c53877Qho.A0N));
                    AQ9("ExoPlaybackStats", "totalDroppedFrames", String.valueOf(c53877Qho.A0P));
                    AQ9("ExoPlaybackStats", "totalAudioUnderruns", String.valueOf(c53877Qho.A0M));
                    AQ9("ExoPlaybackStats", "fatalErrorPlaybackCount", String.valueOf(c53877Qho.A05));
                    AQ9("ExoPlaybackStats", "fatalErrorCount", String.valueOf(c53877Qho.A04));
                    AQ9("ExoPlaybackStats", "nonFatalErrorCount", String.valueOf(c53877Qho.A0A));
                    List list4 = c53877Qho.A0Y;
                    C24750yX.A0B(list4);
                    Rfs rfs = Rfs.A00;
                    AQ9("ExoPlaybackStats", "fatalErrorHistory", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list4, rfs, -1));
                    List list5 = c53877Qho.A0a;
                    C24750yX.A0B(list5);
                    AQ9("ExoPlaybackStats", "nonFatalErrorHistory", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list5, rfs, -1));
                    return;
                }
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
