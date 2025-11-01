package p000X;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inspiration.imagetovideo.model.VideoConversionConfiguration;
import com.facebook.inspiration.model.InspirationVideoCropParams;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoIGLUEffect;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.p116ui.emoji.model.DrawableBackedEmoji;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.p116ui.media.attachments.model.AnimatedImageTranscodingData;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaSourceAttributionData;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.p116ui.media.attachments.model.ProgressiveJpegResult;
import com.facebook.p116ui.media.attachments.model.VideoTranscodeParams;
import com.facebook.p116ui.media.attachments.model.music.MusicMetaData;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;
import com.facebook.photos.creativeediting.model.DoodleParams;
import com.facebook.photos.creativeediting.model.MusicSaveParams;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.RemixParams;
import com.facebook.photos.creativeediting.model.StoryBackgroundGradientColor;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.spherical.model.PanoBounds;
import com.facebook.spherical.photo.metadata.SphericalPhotoMetadata;
import com.facebook.spherical.video.hotspot.model.HotspotParams;
import com.facebook.spherical.video.model.GuidedTourParams;
import com.facebook.spherical.video.model.KeyframeParams;
import com.facebook.spherical.video.model.SphericalVideoParams;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.model.StickerSuggestionRule;
import com.facebook.stickers.model.StickerSuggestionsRuleModel;
import com.facebook.stickers.model.StickerTag;
import com.facebook.stickers.selfiestickers.model.SelfieStickerItem;
import com.facebook.stickers.service.models.DownloadStickerSuggestionsRuleModelParams;
import com.facebook.stickers.service.models.FetchRecentStickersResult;
import com.facebook.stickers.service.models.FetchSelfieStickersParams;
import com.facebook.stickers.service.models.FetchSelfieStickersResult;
import com.facebook.stickers.service.models.FetchStickerPackIdsParams;
import com.facebook.stickers.service.models.FetchStickerPackIdsResult;
import com.facebook.stickers.service.models.FetchStickerPacksAndStickersParams;
import com.facebook.stickers.service.models.FetchStickerPacksAndStickersResult;
import com.facebook.stickers.service.models.FetchStickerPacksApiParams;
import com.facebook.stickers.service.models.FetchStickerPacksByIdParams;
import com.facebook.stickers.service.models.FetchStickerPacksParams;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.facebook.stickers.service.models.FetchStickerSuggestionsParams;
import com.facebook.stickers.service.models.FetchStickerSuggestionsRuleModelResult;
import com.facebook.stickers.service.models.FetchStickerTagsParams;
import com.facebook.stickers.service.models.FetchStickerTagsResult;
import com.facebook.stickers.service.models.FetchStickersByPackIdParams;
import com.facebook.stickers.service.models.FetchStickersByPackIdResult;
import com.facebook.stickers.service.models.FetchStickersByPackIdsParams;
import com.facebook.stickers.service.models.FetchStickersByPackIdsResult;
import com.facebook.stickers.service.models.FetchTrendingStickersMessengerResult;
import com.facebook.stickers.service.models.GenerateText2StickerParams;
import com.facebook.stickers.service.models.RemoveExpiredPackRecentStickersParams;
import com.facebook.stickers.service.models.SaveStickerAssetParams;
import com.facebook.stickers.service.models.StickerSearchParams;
import com.facebook.stickers.service.models.StickerSearchResult;
import com.facebook.stickers.service.models.StickerSuggestionsResult;
import com.facebook.stories.model.AudienceControlData;
import com.facebook.stories.model.AvailablePageVoice;
import com.facebook.stories.model.InlineActivityInfo;
import com.facebook.stories.model.LightWeightReactionModel;
import com.facebook.stories.model.StickerReactionModel;
import com.facebook.stories.model.StoryBackgroundInfo;
import com.facebook.structuredsurvey.api.ParcelableStringArrayList;
import com.facebook.structuredsurvey.api.PostSurveyAnswersParams;
import com.facebook.structuredsurvey.api.PostSurveyImpressionsParams;
import com.facebook.surveyplatform.remix.integration.SurveyEventLoggingParam;
import com.facebook.surveyplatform.remix.integration.SurveyResponsePostingParam;
import com.facebook.sync.analytics.FullRefreshReason;
import com.facebook.sync.service.SyncOperationParamsUtil$FullRefreshParams;
import com.facebook.tagging.model.TaggingProfile;
import com.facebook.threadview.adminmessage.AdminMessageReactionsConfig;
import com.facebook.timeline.dashboard.tab.TimelineTab;
import com.facebook.timeline.majorlifeevent.creation.media.model.DefaultContent;
import com.facebook.timeline.majorlifeevent.creation.model.ComposerDateInfo;
import com.facebook.uicontrib.datepicker.Date;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.AlohaUser;
import com.facebook.user.model.InstagramUser;
import com.facebook.user.model.ManagingParent;
import com.facebook.user.model.Name;
import com.facebook.user.model.NeoUserStatusSetting;
import com.facebook.user.model.NeoUserStatusTag;
import com.facebook.user.model.UserLightWeightStatus;
import com.facebook.user.model.UserSmsIdentifier;
import com.facebook.user.model.WorkUserInfo;
import com.facebook.video.creativeediting.model.ClipEffectMeta;
import com.facebook.video.creativeediting.model.ClipMetaData;
import com.facebook.video.creativeediting.model.FBCropKeyframe;
import com.facebook.video.creativeediting.model.FBLayoutTransform;
import com.facebook.video.creativeediting.model.FBMask;
import com.facebook.video.creativeediting.model.FBMaskKeyframe;
import com.facebook.video.creativeediting.model.FBOpacityKeyframe;
import com.facebook.video.creativeediting.model.FBPhotoSegment;
import com.facebook.video.creativeediting.model.FBSubjectCutout;
import com.facebook.video.creativeediting.model.FBSubjectEffectData;
import com.facebook.video.creativeediting.model.FBTransformKeyframe;
import com.facebook.video.creativeediting.model.FBVideoSegment;
import com.facebook.video.creativeediting.model.VideoCreativeEditingData;
import com.facebook.video.creativeediting.model.VideoSegmentHolder;
import com.facebook.video.heroplayer.ipc.FirstDataSegmentCacheCheckEndEvent;
import com.facebook.video.heroplayer.ipc.FirstDataSegmentCacheCheckStartEvent;
import com.facebook.video.heroplayer.ipc.HttpTransferRequestedEvent;
import com.facebook.video.heroplayer.ipc.PrefetchTaskDataFetchCompletedEvent;
import com.facebook.video.heroplayer.ipc.PrefetchTaskDataFetchIssuedEvent;
import com.facebook.video.heroplayer.ipc.SpatialAudioFocusParams;
import com.facebook.video.heroplayer.ipc.SubtitleConfiguration;
import com.facebook.video.heroplayer.ipc.VideoProtocolProps;
import com.facebook.videocodec.base.SphericalMetadata;
import com.facebook.videocodec.effects.model.CameraParameters;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.instagram.common.clips.model.VoiceEnhanceParams;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import redex.C$StoreFenceHelper;

/* renamed from: X.OoS */
/* loaded from: classes10.dex */
public final class C51248OoS implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f3087$t;

    public C51248OoS(int i) {
        this.f3087$t = i;
    }

    public static C51248OoS A00(int i) {
        return new C51248OoS(i);
    }

    public static ImmutableMap A01(Parcel parcel) {
        HashMap map = new HashMap();
        parcel.readMap(map, Map.class.getClassLoader());
        return ImmutableMap.copyOf((Map) map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1760:0x1c4a A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.facebook.ui.media.externalmedia.ExternalMediaGraphQLResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.facebook.ui.media.attachments.model.VideoTranscodeParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.facebook.stickers.service.models.StickerSearchResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v102, types: [com.facebook.spherical.photo.metadata.SphericalPhotoMetadata, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.facebook.stickers.service.models.StickerSearchParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.facebook.stickers.service.models.SaveStickerAssetParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.facebook.stickers.service.models.RemoveExpiredPackRecentStickersParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.facebook.stickers.service.models.GenerateText2StickerParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [com.facebook.stickers.service.models.FetchStickersByPackIdResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [com.facebook.stickers.service.models.FetchStickersByPackIdParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19, types: [com.facebook.stickers.service.models.FetchStickerTagsResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.facebook.ui.media.attachments.model.ProgressiveJpegResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20, types: [com.facebook.stickers.service.models.FetchStickerTagsParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21, types: [com.facebook.stickers.service.models.FetchStickerSuggestionsRuleModelResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22, types: [com.facebook.stickers.service.models.FetchStickerSuggestionsParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23, types: [com.facebook.stickers.service.models.FetchStickerPacksResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24, types: [com.facebook.stickers.service.models.FetchStickerPacksParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v25, types: [com.facebook.stickers.service.models.FetchStickerPacksByIdParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.facebook.stickers.service.models.FetchStickerPacksApiParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v27, types: [com.facebook.stickers.service.models.FetchStickerPacksAndStickersResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v28, types: [com.facebook.stickers.service.models.FetchStickerPacksAndStickersParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29, types: [com.facebook.stickers.service.models.FetchStickerPackIdsResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.facebook.ui.media.attachments.model.MediaUploadResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v30, types: [com.facebook.stickers.service.models.FetchStickerPackIdsParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v31, types: [com.facebook.stickers.service.models.FetchRecentStickersResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v32, types: [com.facebook.stickers.service.models.DownloadStickerSuggestionsRuleModelParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v33, types: [com.facebook.stickers.model.StickerTag, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v37, types: [com.facebook.stickers.model.StickerPack, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v39, types: [com.facebook.videocodec.base.SphericalMetadata, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.facebook.ui.media.attachments.model.MediaSourceAttributionData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v40, types: [com.facebook.video.heroplayer.ipc.VideoProtocolProps, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v41, types: [com.facebook.video.heroplayer.ipc.SubtitleConfiguration, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v42, types: [com.facebook.video.heroplayer.ipc.SpatialAudioFocusParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v43, types: [X.Oh5, com.facebook.video.heroplayer.ipc.PrefetchTaskDataFetchIssuedEvent] */
    /* JADX WARN: Type inference failed for: r3v44, types: [X.Oh5, com.facebook.video.heroplayer.ipc.PrefetchTaskDataFetchCompletedEvent] */
    /* JADX WARN: Type inference failed for: r3v45, types: [X.Oh5, com.facebook.video.heroplayer.ipc.HttpTransferRequestedEvent] */
    /* JADX WARN: Type inference failed for: r3v46, types: [X.Oh5, com.facebook.video.heroplayer.ipc.FirstDataSegmentCacheCheckStartEvent] */
    /* JADX WARN: Type inference failed for: r3v47, types: [X.Oh5, com.facebook.video.heroplayer.ipc.FirstDataSegmentCacheCheckEndEvent] */
    /* JADX WARN: Type inference failed for: r3v48, types: [com.facebook.video.creativeediting.model.VideoSegmentHolder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v49, types: [com.facebook.video.creativeediting.model.VideoCreativeEditingData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.facebook.ui.emoji.model.EmojiSet$Metadata, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v50, types: [com.facebook.video.creativeediting.model.FBVideoSegment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v51, types: [com.facebook.video.creativeediting.model.FBTransformKeyframe, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v52, types: [com.facebook.video.creativeediting.model.FBSubjectEffectData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v53, types: [com.facebook.video.creativeediting.model.FBSubjectCutout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v54, types: [com.facebook.video.creativeediting.model.FBPhotoSegment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v55, types: [com.facebook.video.creativeediting.model.FBOpacityKeyframe, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v56, types: [com.facebook.video.creativeediting.model.FBMaskKeyframe, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v57, types: [com.facebook.video.creativeediting.model.FBMask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v58, types: [com.facebook.video.creativeediting.model.FBLayoutTransform, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v59, types: [com.facebook.video.creativeediting.model.FBCropKeyframe, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.facebook.ui.emoji.model.EmojiSet, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v60, types: [com.facebook.video.creativeediting.model.ClipMetaData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v61, types: [com.facebook.video.creativeediting.model.ClipEffectMeta, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v63, types: [com.facebook.user.model.UserSmsIdentifier, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v64, types: [com.facebook.user.model.UserLightWeightStatus, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v65, types: [com.facebook.user.model.NeoUserStatusTag, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v66, types: [com.facebook.user.model.NeoUserStatusSetting, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v67, types: [com.facebook.user.model.ManagingParent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v68, types: [com.facebook.user.model.InstagramUser, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v69, types: [com.facebook.user.model.AlohaUser, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.facebook.ui.emoji.model.DrawableBackedEmoji, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v70, types: [com.facebook.user.model.AlohaProxyUser, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v71, types: [com.facebook.uicontrib.datepicker.Date, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v72, types: [com.facebook.ui.media.attachments.model.music.MusicMetaData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v73, types: [com.facebook.ui.media.attachments.model.AnimatedMediaPreprocessData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v74, types: [com.facebook.ui.media.attachments.model.AnimatedImageTranscodingData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v75, types: [com.facebook.timeline.majorlifeevent.creation.media.model.DefaultContent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v77, types: [com.facebook.threadview.adminmessage.AdminMessageReactionsConfig, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v78, types: [com.facebook.tagging.model.TaggingProfile, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v79, types: [com.facebook.sync.service.SyncOperationParamsUtil$FullRefreshParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.facebook.timeline.majorlifeevent.creation.model.ComposerDateInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v80, types: [com.facebook.sync.analytics.FullRefreshReason, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v86, types: [com.facebook.stories.model.StoryBackgroundInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v87, types: [com.facebook.stories.model.StickerReactionModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v88, types: [com.facebook.stories.model.LightWeightReactionModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v89, types: [com.facebook.stories.model.InlineActivityInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.facebook.stickers.service.models.StickerSuggestionsResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v90, types: [com.facebook.stories.model.AvailablePageVoice, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v91, types: [com.facebook.stories.model.AudienceControlData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v92, types: [com.facebook.stickers.service.models.FetchTrendingStickersMessengerResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v93, types: [com.facebook.stickers.service.models.FetchSelfieStickersResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v94, types: [com.facebook.stickers.service.models.FetchSelfieStickersParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v95, types: [com.facebook.stickers.selfiestickers.model.SelfieStickerItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v96, types: [com.facebook.spherical.video.model.SphericalVideoParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v97, types: [com.facebook.spherical.video.model.KeyframeParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v98, types: [com.facebook.spherical.video.model.GuidedTourParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v99, types: [com.facebook.spherical.video.hotspot.model.HotspotParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        Optional optionalM407of;
        Integer num2;
        ?? A0t;
        FetchStickersByPackIdsParams fetchStickersByPackIdsParams;
        Parcelable fetchStickersByPackIdsResult;
        CameraParameters cameraParameters;
        switch (this.f3087$t) {
            case 0:
                ?? sphericalPhotoMetadata = new SphericalPhotoMetadata();
                sphericalPhotoMetadata.A08 = ECI.A03(parcel, sphericalPhotoMetadata);
                sphericalPhotoMetadata.A09 = parcel.readInt();
                sphericalPhotoMetadata.A0A = parcel.readInt();
                sphericalPhotoMetadata.A0B = parcel.readInt();
                sphericalPhotoMetadata.A0J = ECI.A1X(parcel);
                sphericalPhotoMetadata.A0C = parcel.readInt();
                sphericalPhotoMetadata.A0D = parcel.readInt();
                sphericalPhotoMetadata.A00 = parcel.readDouble();
                sphericalPhotoMetadata.A01 = parcel.readDouble();
                sphericalPhotoMetadata.A02 = parcel.readDouble();
                sphericalPhotoMetadata.A03 = parcel.readDouble();
                sphericalPhotoMetadata.A04 = parcel.readDouble();
                sphericalPhotoMetadata.A05 = parcel.readDouble();
                sphericalPhotoMetadata.A06 = parcel.readDouble();
                sphericalPhotoMetadata.A07 = parcel.readDouble();
                sphericalPhotoMetadata.A0E = parcel.readInt();
                sphericalPhotoMetadata.A0F = parcel.readInt();
                sphericalPhotoMetadata.A0H = parcel.readInt() != 0 ? parcel.readString() : null;
                sphericalPhotoMetadata.A0I = C18P.A0j(parcel);
                sphericalPhotoMetadata.A0G = parcel.readInt();
                cameraParameters = sphericalPhotoMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                return fetchStickersByPackIdsResult;
            case 1:
                ?? hotspotParams = new HotspotParams();
                hotspotParams.A00 = ECI.A0x(parcel, hotspotParams);
                hotspotParams.A01 = parcel.readString();
                hotspotParams.A02 = parcel.readString();
                cameraParameters = hotspotParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                ?? guidedTourParams = new GuidedTourParams();
                ClassLoader classLoaderA0Q = C18O.A0Q(guidedTourParams);
                int i = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                int iA01 = 0;
                while (iA01 < i) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
                }
                guidedTourParams.A00 = ImmutableList.copyOf((Collection) arrayListA0u);
                cameraParameters = guidedTourParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                ?? keyframeParams = new KeyframeParams();
                AbstractC22353AkE.A1T(keyframeParams);
                keyframeParams.A00 = parcel.readFloat();
                keyframeParams.A01 = parcel.readInt();
                keyframeParams.A03 = parcel.readLong();
                keyframeParams.A02 = parcel.readInt();
                cameraParameters = keyframeParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                ?? sphericalVideoParams = new SphericalVideoParams();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(sphericalVideoParams);
                if (parcel.readInt() == 0) {
                    sphericalVideoParams.A09 = null;
                } else {
                    sphericalVideoParams.A09 = EnumC51013OiX.values()[parcel.readInt()];
                }
                sphericalVideoParams.A0C = AbstractC93754aD.A1R(parcel.readInt());
                sphericalVideoParams.A00 = parcel.readDouble();
                if (parcel.readInt() == 0) {
                    sphericalVideoParams.A08 = null;
                } else {
                    sphericalVideoParams.A08 = (GuidedTourParams) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    sphericalVideoParams.A07 = null;
                } else {
                    sphericalVideoParams.A07 = (HotspotParams) HotspotParams.CREATOR.createFromParcel(parcel);
                }
                sphericalVideoParams.A02 = parcel.readFloat();
                sphericalVideoParams.A03 = parcel.readFloat();
                sphericalVideoParams.A04 = parcel.readFloat();
                sphericalVideoParams.A01 = parcel.readDouble();
                if (parcel.readInt() == 0) {
                    sphericalVideoParams.A05 = null;
                } else {
                    sphericalVideoParams.A05 = (PanoBounds) PanoBounds.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    sphericalVideoParams.A06 = null;
                } else {
                    sphericalVideoParams.A06 = PhL.values()[parcel.readInt()];
                }
                sphericalVideoParams.A0A = parcel.readInt() != 0 ? AbstractC22359AkK.A0u(parcel, 3) : null;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i2 = parcel.readInt();
                for (int i3 = 0; i3 < i2; i3++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                sphericalVideoParams.A0B = Collections.unmodifiableSet(hashSetA0x);
                cameraParameters = sphericalVideoParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                ?? stickerPack = new StickerPack();
                String string = parcel.readString();
                if (string == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                stickerPack.A0B = string;
                stickerPack.A0C = parcel.readString();
                stickerPack.A09 = parcel.readString();
                stickerPack.A0A = parcel.readString();
                String string2 = parcel.readString();
                Uri uriA04 = null;
                stickerPack.A05 = (string2 == null || string2.length() == 0) ? null : C0C4.A04(string2);
                String string3 = parcel.readString();
                stickerPack.A04 = (string3 == null || string3.length() == 0) ? null : C0C4.A04(string3);
                String string4 = parcel.readString();
                stickerPack.A02 = (string4 == null || string4.length() == 0) ? null : C0C4.A04(string4);
                String string5 = parcel.readString();
                if (string5 != null && string5.length() != 0) {
                    uriA04 = C0C4.A04(string5);
                }
                stickerPack.A03 = uriA04;
                stickerPack.A00 = parcel.readInt();
                stickerPack.A01 = parcel.readLong();
                stickerPack.A0E = AnonymousClass001.A1P(parcel.readInt(), 1);
                stickerPack.A0F = C18P.A1T(parcel);
                stickerPack.A0G = C18P.A1T(parcel);
                stickerPack.A0H = C18P.A1T(parcel);
                stickerPack.A0J = C18P.A1T(parcel);
                stickerPack.A0D = C18P.A1T(parcel);
                stickerPack.A0K = C18P.A1T(parcel);
                stickerPack.A0I = ECI.A1Z(parcel);
                stickerPack.A07 = ImmutableList.copyOf((Collection) parcel.createStringArrayList());
                stickerPack.A08 = ImmutableList.copyOf((Collection) parcel.createStringArrayList());
                Parcelable parcelableA07 = C18O.A07(parcel, StickerCapabilities.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                stickerPack.A06 = (StickerCapabilities) parcelableA07;
                fetchStickersByPackIdsParams = stickerPack;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                C24750yX.A0G(parcel, 0);
                StickerSuggestionRule stickerSuggestionRule = new StickerSuggestionRule();
                String str = (String) AbstractC93744aC.A0d(parcel, String.class);
                stickerSuggestionRule.A01 = str;
                stickerSuggestionRule.A00 = (String) AbstractC93744aC.A0d(parcel, String.class);
                Pattern patternCompile = null;
                if (str != null) {
                    try {
                        patternCompile = Pattern.compile(str, 2);
                    } catch (PatternSyntaxException unused) {
                    }
                }
                stickerSuggestionRule.A02 = patternCompile;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = stickerSuggestionRule;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                C24750yX.A0G(parcel, 0);
                StickerSuggestionsRuleModel stickerSuggestionsRuleModel = new StickerSuggestionsRuleModel();
                stickerSuggestionsRuleModel.A02 = (String) AbstractC93744aC.A0d(parcel, String.class);
                ArrayList arrayListA0p = C18O.A0p(parcel, StickerSuggestionRule.class);
                C24750yX.A0K(arrayListA0p, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.stickers.model.StickerSuggestionRule>");
                stickerSuggestionsRuleModel.A01 = ImmutableList.copyOf((Collection) arrayListA0p);
                ArrayList arrayListA0p2 = C18O.A0p(parcel, StickerSuggestionRule.class);
                C24750yX.A0K(arrayListA0p2, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.stickers.model.StickerSuggestionRule>");
                stickerSuggestionsRuleModel.A00 = ImmutableList.copyOf((Collection) arrayListA0p2);
                fetchStickersByPackIdsResult = stickerSuggestionsRuleModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                C24750yX.A0G(parcel, 0);
                ?? stickerTag = new StickerTag();
                String string6 = parcel.readString();
                if (string6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                stickerTag.A02 = string6;
                String string7 = parcel.readString();
                if (string7 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                stickerTag.A03 = string7;
                String string8 = parcel.readString();
                if (string8 == null) {
                    string8 = "";
                }
                stickerTag.A01 = string8;
                stickerTag.A05 = C18O.A1T(parcel.readInt());
                stickerTag.A00 = parcel.readInt();
                String string9 = parcel.readString();
                stickerTag.A04 = string9 != null ? string9 : "";
                fetchStickersByPackIdsParams = stickerTag;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                ?? selfieStickerItem = new SelfieStickerItem();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(selfieStickerItem);
                selfieStickerItem.A01 = parcel.readString();
                selfieStickerItem.A00 = parcel.readInt() == 0 ? null : (Uri) parcel.readParcelable(classLoaderA0Q3);
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i4 = parcel.readInt();
                for (int i5 = 0; i5 < i4; i5++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                selfieStickerItem.A02 = Collections.unmodifiableSet(hashSetA0x2);
                cameraParameters = selfieStickerItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                C24750yX.A0G(parcel, 0);
                ?? downloadStickerSuggestionsRuleModelParams = new DownloadStickerSuggestionsRuleModelParams();
                String string10 = parcel.readString();
                downloadStickerSuggestionsRuleModelParams.A00 = string10 != null ? EnumC28211Dd.valueOf(string10) : EnumC28211Dd.A04;
                downloadStickerSuggestionsRuleModelParams.A01 = parcel.readString();
                fetchStickersByPackIdsParams = downloadStickerSuggestionsRuleModelParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                C24750yX.A0G(parcel, 0);
                ?? fetchRecentStickersResult = new FetchRecentStickersResult();
                ArrayList arrayListA0p3 = C18O.A0p(parcel, Sticker.class);
                if (arrayListA0p3 != null) {
                    A0t = AnonymousClass001.A0t();
                    Iterator it = arrayListA0p3.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof Sticker) {
                            A0t.add(next);
                        }
                    }
                } else {
                    A0t = C17700kr.A00;
                }
                fetchRecentStickersResult.A00 = ImmutableList.copyOf((Collection) A0t);
                fetchStickersByPackIdsParams = fetchRecentStickersResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                ?? fetchSelfieStickersParams = new FetchSelfieStickersParams();
                fetchSelfieStickersParams.A00 = AbstractC50865Og0.A1Y(parcel, fetchSelfieStickersParams);
                cameraParameters = fetchSelfieStickersParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                ?? fetchSelfieStickersResult = new FetchSelfieStickersResult();
                int iA03 = ECI.A03(parcel, fetchSelfieStickersResult);
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(iA03);
                int iA02 = 0;
                while (iA02 < iA03) {
                    iA02 = ECI.A02(parcel, SelfieStickerItem.CREATOR, arrayListA0u2, iA02);
                }
                fetchSelfieStickersResult.A00 = ImmutableList.copyOf((Collection) arrayListA0u2);
                cameraParameters = fetchSelfieStickersResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerPackIdsParams = new FetchStickerPackIdsParams();
                String string11 = parcel.readString();
                if (string11 == null) {
                    throw AnonymousClass001.A0O();
                }
                fetchStickerPackIdsParams.A01 = EnumC142416lP.valueOf(string11);
                fetchStickerPackIdsParams.A00 = parcel.readLong();
                fetchStickerPackIdsParams.A02 = C18P.A1S(parcel);
                fetchStickersByPackIdsParams = fetchStickerPackIdsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerPackIdsResult = new FetchStickerPackIdsResult();
                ArrayList arrayListA0p4 = C18O.A0p(parcel, String.class);
                C24750yX.A0K(arrayListA0p4, AbstractC44809L6o.A00(3));
                fetchStickerPackIdsResult.A00 = ImmutableList.copyOf((Collection) arrayListA0p4);
                fetchStickersByPackIdsParams = fetchStickerPackIdsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerPacksAndStickersParams = new FetchStickerPacksAndStickersParams();
                String string12 = parcel.readString();
                if (string12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                fetchStickerPacksAndStickersParams.A01 = EnumC142416lP.valueOf(string12);
                String string13 = parcel.readString();
                if (string13 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                fetchStickerPacksAndStickersParams.A00 = EnumC28211Dd.valueOf(string13);
                fetchStickersByPackIdsParams = fetchStickerPacksAndStickersParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerPacksAndStickersResult = new FetchStickerPacksAndStickersResult();
                ArrayList arrayListA0p5 = C18O.A0p(parcel, StickerPack.class);
                C24750yX.A0K(arrayListA0p5, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.stickers.model.StickerPack>");
                fetchStickerPacksAndStickersResult.A00 = ImmutableList.copyOf((Collection) arrayListA0p5);
                HashMap hashMap = parcel.readHashMap(Sticker.class.getClassLoader());
                C24750yX.A0K(hashMap, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.collections.List<com.facebook.stickers.model.Sticker>>");
                ImmutableMap.Builder builderA15 = ECF.A15();
                Iterator itA10 = AnonymousClass001.A10(hashMap);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    builderA15.put(entryA13.getKey(), ImmutableList.copyOf((Collection) entryA13.getValue()));
                }
                fetchStickerPacksAndStickersResult.A01 = builderA15.build();
                fetchStickersByPackIdsParams = fetchStickerPacksAndStickersResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerPacksApiParams = new FetchStickerPacksApiParams();
                Parcelable parcelableA072 = C18O.A07(parcel, FetchStickerPacksParams.class);
                if (parcelableA072 == null) {
                    throw AnonymousClass001.A0O();
                }
                fetchStickerPacksApiParams.A02 = (FetchStickerPacksParams) parcelableA072;
                fetchStickerPacksApiParams.A00 = parcel.readInt();
                fetchStickerPacksApiParams.A03 = parcel.readString();
                fetchStickerPacksApiParams.A01 = parcel.readLong();
                fetchStickersByPackIdsParams = fetchStickerPacksApiParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerPacksByIdParams = new FetchStickerPacksByIdParams();
                ArrayList arrayListA0p6 = C18O.A0p(parcel, StickerPack.class);
                C24750yX.A0K(arrayListA0p6, AbstractC44809L6o.A00(3));
                fetchStickerPacksByIdParams.A00 = ImmutableList.copyOf((Collection) arrayListA0p6);
                fetchStickersByPackIdsParams = fetchStickerPacksByIdParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerPacksParams = new FetchStickerPacksParams();
                String string14 = parcel.readString();
                if (string14 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                fetchStickerPacksParams.A01 = EnumC142416lP.valueOf(string14);
                String string15 = parcel.readString();
                if (string15 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                fetchStickerPacksParams.A00 = EnumC28211Dd.valueOf(string15);
                fetchStickerPacksParams.A03 = parcel.readString();
                fetchStickerPacksParams.A04 = AnonymousClass001.A1P(parcel.readInt(), 1);
                fetchStickerPacksParams.A07 = C18P.A1T(parcel);
                fetchStickerPacksParams.A05 = C18P.A1T(parcel);
                fetchStickerPacksParams.A06 = ECI.A1Z(parcel);
                String string16 = parcel.readString();
                if (string16 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (string16.equals("APPEND_TO_DB")) {
                    num2 = C0RG.A00;
                } else if (string16.equals("REPLACE_FROM_NETWORK")) {
                    num2 = C0RG.A01;
                } else {
                    if (!string16.equals("DO_NOT_UPDATE")) {
                        throw AnonymousClass001.A0L(string16);
                    }
                    num2 = C0RG.A0C;
                }
                fetchStickerPacksParams.A02 = num2;
                fetchStickersByPackIdsParams = fetchStickerPacksParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerPacksResult = new FetchStickerPacksResult();
                ArrayList arrayListA0p7 = C18O.A0p(parcel, StickerPack.class);
                fetchStickerPacksResult.A01 = arrayListA0p7 != null ? Optional.m407of(ImmutableList.copyOf((Collection) arrayListA0p7)) : Absent.INSTANCE;
                HashMap hashMap2 = parcel.readHashMap(FKn.class.getClassLoader());
                if (hashMap2 != null) {
                    ImmutableMap.Builder builderA152 = ECF.A15();
                    builderA152.putAll(hashMap2);
                    optionalM407of = Optional.m407of(builderA152.build());
                } else {
                    optionalM407of = Absent.INSTANCE;
                }
                fetchStickerPacksResult.A00 = optionalM407of;
                fetchStickersByPackIdsParams = fetchStickerPacksResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerSuggestionsParams = new FetchStickerSuggestionsParams();
                fetchStickerSuggestionsParams.A00 = parcel.readString();
                fetchStickerSuggestionsParams.A01 = parcel.readString();
                fetchStickersByPackIdsParams = fetchStickerSuggestionsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerSuggestionsRuleModelResult = new FetchStickerSuggestionsRuleModelResult();
                fetchStickerSuggestionsRuleModelResult.A01 = AbstractC50865Og0.A0W(parcel, StickerSuggestionRule.class);
                fetchStickerSuggestionsRuleModelResult.A00 = AbstractC50865Og0.A0W(parcel, StickerSuggestionRule.class);
                fetchStickersByPackIdsParams = fetchStickerSuggestionsRuleModelResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerTagsParams = new FetchStickerTagsParams();
                String string17 = parcel.readString();
                if (string17 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                fetchStickerTagsParams.A00 = EnumC28211Dd.valueOf(string17);
                String string18 = parcel.readString();
                if (string18 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (string18.equals("ALL")) {
                    num = C0RG.A00;
                } else if (string18.equals("FEATURED")) {
                    num = C0RG.A01;
                } else {
                    if (!string18.equals("NON_FEATURED")) {
                        throw AnonymousClass001.A0L(string18);
                    }
                    num = C0RG.A0C;
                }
                fetchStickerTagsParams.A01 = num;
                fetchStickersByPackIdsParams = fetchStickerTagsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickerTagsResult = new FetchStickerTagsResult();
                ArrayList arrayListA0p8 = C18O.A0p(parcel, StickerTag.class);
                C24750yX.A0K(arrayListA0p8, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.stickers.model.StickerTag>");
                fetchStickerTagsResult.A00 = ImmutableList.copyOf((Collection) arrayListA0p8);
                String string19 = parcel.readString();
                if (string19 == null || string19.length() == 0) {
                    string19 = "";
                }
                fetchStickerTagsResult.A01 = string19;
                fetchStickersByPackIdsParams = fetchStickerTagsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickersByPackIdParams = new FetchStickersByPackIdParams();
                String string20 = parcel.readString();
                if (string20 == null) {
                    throw AnonymousClass001.A0O();
                }
                fetchStickersByPackIdParams.A00 = string20;
                fetchStickersByPackIdsParams = fetchStickersByPackIdParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                C24750yX.A0G(parcel, 0);
                ?? fetchStickersByPackIdResult = new FetchStickersByPackIdResult();
                ArrayList arrayListA0p9 = C18O.A0p(parcel, Sticker.class);
                C24750yX.A0K(arrayListA0p9, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.stickers.model.Sticker>");
                fetchStickersByPackIdResult.A00 = ImmutableList.copyOf((Collection) arrayListA0p9);
                fetchStickersByPackIdsParams = fetchStickersByPackIdResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                C24750yX.A0G(parcel, 0);
                ImmutableList immutableList = (ImmutableList) parcel.readSerializable();
                C24750yX.A0G(immutableList, 1);
                FetchStickersByPackIdsParams fetchStickersByPackIdsParams2 = new FetchStickersByPackIdsParams();
                fetchStickersByPackIdsParams2.A00 = immutableList;
                fetchStickersByPackIdsParams = fetchStickersByPackIdsParams2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = FetchStickersByPackIdsResult.CREATOR;
                fetchStickersByPackIdsResult = new FetchStickersByPackIdsResult((ImmutableList) parcel.readSerializable(), (ImmutableMap) parcel.readSerializable());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                ?? fetchTrendingStickersMessengerResult = new FetchTrendingStickersMessengerResult();
                fetchTrendingStickersMessengerResult.A01 = ECI.A0x(parcel, fetchTrendingStickersMessengerResult);
                int i6 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i6);
                int iA022 = 0;
                while (iA022 < i6) {
                    iA022 = ECI.A02(parcel, Sticker.CREATOR, arrayListA0u3, iA022);
                }
                fetchTrendingStickersMessengerResult.A00 = ImmutableList.copyOf((Collection) arrayListA0u3);
                cameraParameters = fetchTrendingStickersMessengerResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                C24750yX.A0G(parcel, 0);
                ?? generateText2StickerParams = new GenerateText2StickerParams();
                String string21 = parcel.readString();
                if (string21 == null) {
                    throw AnonymousClass001.A0O();
                }
                generateText2StickerParams.A02 = string21;
                generateText2StickerParams.A05 = C51T.A0L(parcel);
                long j = parcel.readLong();
                generateText2StickerParams.A01 = j == 0 ? null : Long.valueOf(j);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                parcel.readStringList(arrayListA0t);
                generateText2StickerParams.A00 = ImmutableList.copyOf((Collection) arrayListA0t);
                generateText2StickerParams.A03 = parcel.readString();
                generateText2StickerParams.A04 = parcel.readString();
                fetchStickersByPackIdsParams = generateText2StickerParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                C24750yX.A0G(parcel, 0);
                ?? removeExpiredPackRecentStickersParams = new RemoveExpiredPackRecentStickersParams();
                removeExpiredPackRecentStickersParams.A00 = AbstractC50865Og0.A0W(parcel, String.class);
                fetchStickersByPackIdsParams = removeExpiredPackRecentStickersParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(parcel, 0);
                ?? saveStickerAssetParams = new SaveStickerAssetParams();
                String string22 = parcel.readString();
                if (string22 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                saveStickerAssetParams.A02 = string22;
                String string23 = parcel.readString();
                if (string23 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                saveStickerAssetParams.A01 = string23;
                saveStickerAssetParams.A00 = (Uri) C18O.A07(parcel, Uri.class);
                fetchStickersByPackIdsParams = saveStickerAssetParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                C24750yX.A0G(parcel, 0);
                ?? stickerSearchParams = new StickerSearchParams();
                String string24 = parcel.readString();
                if (string24 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                stickerSearchParams.A01 = string24;
                String string25 = parcel.readString();
                if (string25 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                stickerSearchParams.A00 = string25;
                fetchStickersByPackIdsParams = stickerSearchParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(parcel, 0);
                ?? stickerSearchResult = new StickerSearchResult();
                ArrayList arrayListA0p10 = C18O.A0p(parcel, Sticker.class);
                C24750yX.A0K(arrayListA0p10, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.stickers.model.Sticker>");
                stickerSearchResult.A00 = ImmutableList.copyOf((Collection) arrayListA0p10);
                fetchStickersByPackIdsParams = stickerSearchResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                ?? stickerSuggestionsResult = new StickerSuggestionsResult();
                stickerSuggestionsResult.A01 = parcel.readString();
                stickerSuggestionsResult.A02 = parcel.readString();
                stickerSuggestionsResult.A00 = AbstractC50865Og0.A0W(parcel, Sticker.class);
                fetchStickersByPackIdsParams = stickerSuggestionsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ?? audienceControlData = new AudienceControlData();
                if (ECI.A03(parcel, audienceControlData) == 0) {
                    audienceControlData.A04 = null;
                } else {
                    audienceControlData.A04 = AbstractC93744aC.A0W(parcel);
                }
                audienceControlData.A00 = parcel.readInt();
                audienceControlData.A0G = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    audienceControlData.A06 = null;
                } else {
                    audienceControlData.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    audienceControlData.A07 = null;
                } else {
                    audienceControlData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    audienceControlData.A03 = null;
                } else {
                    audienceControlData.A03 = EnumC121675o9.values()[parcel.readInt()];
                }
                audienceControlData.A01 = parcel.readInt();
                audienceControlData.A08 = parcel.readString();
                audienceControlData.A0H = C18P.A1T(parcel);
                audienceControlData.A0I = C18P.A1T(parcel);
                audienceControlData.A0J = C18P.A1T(parcel);
                audienceControlData.A0K = C18P.A1T(parcel);
                audienceControlData.A0L = C18P.A1T(parcel);
                audienceControlData.A0M = C18P.A1T(parcel);
                audienceControlData.A0N = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    audienceControlData.A09 = null;
                } else {
                    audienceControlData.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    audienceControlData.A0A = null;
                } else {
                    audienceControlData.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    audienceControlData.A0B = null;
                } else {
                    audienceControlData.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    audienceControlData.A05 = null;
                } else {
                    audienceControlData.A05 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    audienceControlData.A0C = null;
                } else {
                    audienceControlData.A0C = parcel.readString();
                }
                audienceControlData.A0D = parcel.readInt() != 0 ? parcel.readString() : null;
                audienceControlData.A02 = parcel.readInt();
                audienceControlData.A0E = C18P.A0j(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i7 = parcel.readInt();
                for (int i8 = 0; i8 < i7; i8++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                audienceControlData.A0F = Collections.unmodifiableSet(hashSetA0x3);
                cameraParameters = audienceControlData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ?? availablePageVoice = new AvailablePageVoice();
                availablePageVoice.A04 = AbstractC50865Og0.A1Y(parcel, availablePageVoice);
                availablePageVoice.A00 = parcel.readString();
                availablePageVoice.A01 = parcel.readString();
                availablePageVoice.A02 = parcel.readString();
                availablePageVoice.A03 = parcel.readString();
                cameraParameters = availablePageVoice;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ?? inlineActivityInfo = new InlineActivityInfo();
                inlineActivityInfo.A00 = ECI.A0x(parcel, inlineActivityInfo);
                if (parcel.readInt() == 0) {
                    inlineActivityInfo.A01 = null;
                } else {
                    inlineActivityInfo.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inlineActivityInfo.A02 = null;
                } else {
                    inlineActivityInfo.A02 = parcel.readString();
                }
                inlineActivityInfo.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                inlineActivityInfo.A04 = C18P.A0j(parcel);
                inlineActivityInfo.A05 = parcel.readString();
                cameraParameters = inlineActivityInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ?? lightWeightReactionModel = new LightWeightReactionModel();
                lightWeightReactionModel.A00 = ECI.A03(parcel, lightWeightReactionModel);
                lightWeightReactionModel.A02 = parcel.readString();
                lightWeightReactionModel.A01 = parcel.readLong();
                cameraParameters = lightWeightReactionModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ?? stickerReactionModel = new StickerReactionModel();
                AbstractC22353AkE.A1T(stickerReactionModel);
                stickerReactionModel.A00 = ECJ.A0h(parcel);
                stickerReactionModel.A01 = parcel.readString();
                cameraParameters = stickerReactionModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ?? storyBackgroundInfo = new StoryBackgroundInfo();
                int iA032 = ECI.A03(parcel, storyBackgroundInfo);
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(iA032);
                for (int i9 = 0; i9 < iA032; i9++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u4);
                }
                storyBackgroundInfo.A00 = ImmutableList.copyOf((Collection) arrayListA0u4);
                storyBackgroundInfo.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                storyBackgroundInfo.A02 = C18P.A0j(parcel);
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i10 = parcel.readInt();
                for (int i11 = 0; i11 < i10; i11++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                storyBackgroundInfo.A03 = Collections.unmodifiableSet(hashSetA0x4);
                cameraParameters = storyBackgroundInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ParcelableStringArrayList parcelableStringArrayList = new ParcelableStringArrayList();
                parcel.readList(parcelableStringArrayList, String.class.getClassLoader());
                fetchStickersByPackIdsResult = parcelableStringArrayList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                PostSurveyAnswersParams postSurveyAnswersParams = new PostSurveyAnswersParams();
                postSurveyAnswersParams.A05 = parcel.readString();
                postSurveyAnswersParams.A04 = parcel.readString();
                postSurveyAnswersParams.A06 = AbstractC93754aD.A1V(parcel);
                HashMap mapA0w = AnonymousClass001.A0w();
                parcel.readMap(mapA0w, ParcelableStringArrayList.class.getClassLoader());
                postSurveyAnswersParams.A02 = ImmutableMap.copyOf((Map) mapA0w);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                parcel.readTypedList(arrayListA0t2, ParcelableStringArrayList.CREATOR);
                postSurveyAnswersParams.A01 = ImmutableList.copyOf((Collection) arrayListA0t2);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                parcel.readList(arrayListA0t3, List.class.getClassLoader());
                postSurveyAnswersParams.A00 = ImmutableList.copyOf((Collection) arrayListA0t3);
                postSurveyAnswersParams.A03 = A01(parcel);
                fetchStickersByPackIdsResult = postSurveyAnswersParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                PostSurveyImpressionsParams postSurveyImpressionsParams = new PostSurveyImpressionsParams();
                postSurveyImpressionsParams.A05 = parcel.readString();
                postSurveyImpressionsParams.A04 = parcel.readString();
                postSurveyImpressionsParams.A01 = parcel.readString();
                postSurveyImpressionsParams.A03 = parcel.readString();
                postSurveyImpressionsParams.A06 = parcel.readString();
                postSurveyImpressionsParams.A02 = parcel.readString();
                postSurveyImpressionsParams.A00 = A01(parcel);
                fetchStickersByPackIdsResult = postSurveyImpressionsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                SurveyEventLoggingParam surveyEventLoggingParam = new SurveyEventLoggingParam();
                surveyEventLoggingParam.A05 = parcel.readString();
                surveyEventLoggingParam.A04 = parcel.readString();
                surveyEventLoggingParam.A01 = parcel.readString();
                surveyEventLoggingParam.A06 = parcel.readString();
                surveyEventLoggingParam.A03 = parcel.readString();
                surveyEventLoggingParam.A07 = parcel.readString();
                surveyEventLoggingParam.A02 = parcel.readString();
                surveyEventLoggingParam.A00 = A01(parcel);
                fetchStickersByPackIdsResult = surveyEventLoggingParam;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                SurveyResponsePostingParam surveyResponsePostingParam = new SurveyResponsePostingParam();
                surveyResponsePostingParam.A04 = parcel.readString();
                surveyResponsePostingParam.A03 = parcel.readString();
                surveyResponsePostingParam.A05 = C18P.A1S(parcel);
                surveyResponsePostingParam.A01 = parcel.readString();
                surveyResponsePostingParam.A02 = parcel.readString();
                surveyResponsePostingParam.A00 = A01(parcel);
                fetchStickersByPackIdsResult = surveyResponsePostingParam;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ?? fullRefreshReason = new FullRefreshReason();
                fullRefreshReason.A00 = (FLA) parcel.readSerializable();
                fullRefreshReason.A01 = parcel.readString();
                cameraParameters = fullRefreshReason;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                ?? syncOperationParamsUtil$FullRefreshParams = new SyncOperationParamsUtil$FullRefreshParams();
                syncOperationParamsUtil$FullRefreshParams.A00 = (FullRefreshReason) C18O.A07(parcel, FullRefreshReason.class);
                syncOperationParamsUtil$FullRefreshParams.A01 = parcel.readString();
                cameraParameters = syncOperationParamsUtil$FullRefreshParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                ?? taggingProfile = new TaggingProfile();
                taggingProfile.A06 = ImmutableList.m410of();
                taggingProfile.A05 = (Name) C18O.A07(parcel, Name.class);
                taggingProfile.A01 = parcel.readLong();
                taggingProfile.A0A = parcel.readString();
                taggingProfile.A08 = parcel.readString();
                taggingProfile.A0E = parcel.readString();
                taggingProfile.A0I = parcel.readString();
                taggingProfile.A07 = parcel.readString();
                int i12 = parcel.readInt();
                taggingProfile.A04 = i12 >= 0 ? TaggingProfile.Type.values()[i12] : null;
                taggingProfile.A0J = AnonymousClass001.A1P(parcel.readInt(), 1);
                taggingProfile.A0C = parcel.readString();
                taggingProfile.A0D = parcel.readString();
                taggingProfile.A09 = parcel.readString();
                taggingProfile.A0H = parcel.readString();
                taggingProfile.A0P = C18P.A1T(parcel);
                taggingProfile.A0F = parcel.readString();
                taggingProfile.A02 = (EnumC56758SUs) C51T.A06(parcel, EnumC56758SUs.class);
                taggingProfile.A0O = C18P.A1T(parcel);
                taggingProfile.A0K = C18P.A1T(parcel);
                taggingProfile.A0L = C18P.A1T(parcel);
                taggingProfile.A0M = C18P.A1T(parcel);
                taggingProfile.A03 = (EnumC28091Ch) C51T.A06(parcel, EnumC28091Ch.class);
                taggingProfile.A00 = parcel.readDouble();
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                parcel.readStringList(arrayListA0t4);
                taggingProfile.A06 = ImmutableList.copyOf((Collection) arrayListA0t4);
                taggingProfile.A0B = parcel.readString();
                taggingProfile.A0N = ECI.A1Z(parcel);
                taggingProfile.A0G = parcel.readString();
                cameraParameters = taggingProfile;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                ?? adminMessageReactionsConfig = new AdminMessageReactionsConfig();
                adminMessageReactionsConfig.A00 = (MenuDialogParams) C18O.A07(parcel, MenuDialogParams.class);
                adminMessageReactionsConfig.A01 = ECI.A1X(parcel);
                parcel.readParcelable(AdminMessageReactionsConfig.MenuDialogListener.class.getClassLoader());
                cameraParameters = adminMessageReactionsConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                fetchStickersByPackIdsResult = TimelineTab.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                ?? defaultContent = new DefaultContent();
                defaultContent.A00 = ECI.A03(parcel, defaultContent);
                if (parcel.readInt() == 0) {
                    defaultContent.A01 = null;
                } else {
                    defaultContent.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    defaultContent.A02 = null;
                } else {
                    defaultContent.A02 = parcel.readString();
                }
                defaultContent.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                defaultContent.A04 = C18P.A0j(parcel);
                cameraParameters = defaultContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                C24750yX.A0G(parcel, 0);
                ?? composerDateInfo = new ComposerDateInfo();
                composerDateInfo.startDate = (Date) C18O.A07(parcel, Date.class);
                composerDateInfo.isCurrent = C51T.A0L(parcel);
                fetchStickersByPackIdsParams = composerDateInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                C24750yX.A0G(parcel, 0);
                ?? drawableBackedEmoji = new DrawableBackedEmoji();
                drawableBackedEmoji.A00 = parcel.readInt();
                String string26 = parcel.readString();
                if (string26 == null) {
                    throw AnonymousClass001.A0O();
                }
                drawableBackedEmoji.A01 = string26;
                fetchStickersByPackIdsParams = drawableBackedEmoji;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C24750yX.A0G(parcel, 0);
                ?? emojiSet = new EmojiSet();
                Parcelable parcelableA073 = C18O.A07(parcel, EmojiSet.Metadata.class);
                if (parcelableA073 == null) {
                    throw AnonymousClass001.A0O();
                }
                emojiSet.A03 = (EmojiSet.Metadata) parcelableA073;
                emojiSet.A01 = parcel.readInt();
                emojiSet.A00 = parcel.readInt();
                emojiSet.A02 = parcel.readInt();
                fetchStickersByPackIdsParams = emojiSet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                C24750yX.A0G(parcel, 0);
                ?? metadata = new EmojiSet.Metadata();
                String string27 = parcel.readString();
                metadata.A00 = string27 != null ? EnumC681738u.valueOf(string27) : EnumC681738u.A08;
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                metadata.A01 = arrayListA0t5;
                parcel.readList(arrayListA0t5, Emoji.class.getClassLoader());
                fetchStickersByPackIdsParams = metadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                ?? animatedImageTranscodingData = new AnimatedImageTranscodingData();
                animatedImageTranscodingData.A04 = ECI.A0x(parcel, animatedImageTranscodingData);
                int i13 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i13);
                for (int i14 = 0; i14 < i13; i14++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u5);
                }
                animatedImageTranscodingData.A03 = ImmutableList.copyOf((Collection) arrayListA0u5);
                animatedImageTranscodingData.A00 = parcel.readFloat();
                animatedImageTranscodingData.A01 = parcel.readFloat();
                animatedImageTranscodingData.A02 = parcel.readFloat();
                cameraParameters = animatedImageTranscodingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                ?? animatedMediaPreprocessData = new AnimatedMediaPreprocessData();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(animatedMediaPreprocessData);
                if (parcel.readInt() == 0) {
                    animatedMediaPreprocessData.A03 = null;
                } else {
                    int i15 = parcel.readInt();
                    ArrayList arrayListA0u6 = AnonymousClass001.A0u(i15);
                    int iA012 = 0;
                    while (iA012 < i15) {
                        iA012 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u6, iA012);
                    }
                    animatedMediaPreprocessData.A03 = ImmutableList.copyOf((Collection) arrayListA0u6);
                }
                if (parcel.readInt() == 0) {
                    animatedMediaPreprocessData.A04 = null;
                } else {
                    animatedMediaPreprocessData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    animatedMediaPreprocessData.A02 = null;
                } else {
                    animatedMediaPreprocessData.A02 = (EffectItem) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    animatedMediaPreprocessData.A05 = null;
                } else {
                    animatedMediaPreprocessData.A05 = parcel.readString();
                }
                animatedMediaPreprocessData.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                animatedMediaPreprocessData.A00 = parcel.readInt();
                animatedMediaPreprocessData.A01 = parcel.readInt();
                animatedMediaPreprocessData.A07 = C18P.A0j(parcel);
                animatedMediaPreprocessData.A08 = AbstractC165627oS.A1V(parcel.readInt());
                cameraParameters = animatedMediaPreprocessData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string28 = parcel.readString();
                Uri uri = (Uri) C18O.A07(parcel, MediaSourceAttributionData.class);
                Uri uri2 = (Uri) C18O.A07(parcel, MediaSourceAttributionData.class);
                C18P.A1J(strA15, uri);
                ?? mediaSourceAttributionData = new MediaSourceAttributionData();
                mediaSourceAttributionData.A03 = strA15;
                mediaSourceAttributionData.A02 = string28;
                mediaSourceAttributionData.A01 = uri;
                mediaSourceAttributionData.A00 = uri2;
                fetchStickersByPackIdsParams = mediaSourceAttributionData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                C24750yX.A0G(parcel, 0);
                ?? mediaUploadResult = new MediaUploadResult();
                mediaUploadResult.A00 = -1.0d;
                mediaUploadResult.A08 = parcel.readString();
                mediaUploadResult.A0H = (byte[]) parcel.readValue(null);
                mediaUploadResult.A07 = parcel.readString();
                mediaUploadResult.A05 = parcel.readLong();
                mediaUploadResult.A01 = parcel.readInt();
                mediaUploadResult.A02 = parcel.readInt();
                mediaUploadResult.A04 = parcel.readInt();
                mediaUploadResult.A0B = C18P.A1S(parcel);
                mediaUploadResult.A00 = parcel.readDouble();
                mediaUploadResult.A0F = Boolean.parseBoolean(parcel.readString());
                mediaUploadResult.A0G = Boolean.parseBoolean(parcel.readString());
                String string29 = parcel.readString();
                if (string29 != null && string29.length() != 0) {
                    mediaUploadResult.A03 = Integer.parseInt(string29);
                }
                mediaUploadResult.A06 = parcel.readString();
                mediaUploadResult.A0E = Boolean.parseBoolean(parcel.readString());
                mediaUploadResult.A0D = Boolean.parseBoolean(parcel.readString());
                mediaUploadResult.A0A = parcel.readString();
                mediaUploadResult.A09 = parcel.readString();
                mediaUploadResult.A0C = Boolean.parseBoolean(parcel.readString());
                fetchStickersByPackIdsParams = mediaUploadResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                C24750yX.A0G(parcel, 0);
                ?? progressiveJpegResult = new ProgressiveJpegResult();
                Parcelable parcelableA074 = C18O.A07(parcel, Uri.class);
                if (parcelableA074 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                progressiveJpegResult.A03 = (Uri) parcelableA074;
                Parcelable parcelableA075 = C18O.A07(parcel, Uri.class);
                if (parcelableA075 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                progressiveJpegResult.A02 = (Uri) parcelableA075;
                progressiveJpegResult.A01 = parcel.readInt();
                progressiveJpegResult.A00 = parcel.readInt();
                fetchStickersByPackIdsParams = progressiveJpegResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C24750yX.A0G(parcel, 0);
                int[] iArrCreateIntArray = parcel.createIntArray();
                float f = parcel.readFloat();
                float f2 = parcel.readFloat();
                float f3 = parcel.readFloat();
                float f4 = parcel.readFloat();
                MessengerIgluFilter messengerIgluFilterValueOf = MessengerIgluFilter.valueOf(parcel.readString());
                C18O.A1O(iArrCreateIntArray, 1, messengerIgluFilterValueOf);
                ?? videoTranscodeParams = new VideoTranscodeParams();
                videoTranscodeParams.A05 = iArrCreateIntArray;
                videoTranscodeParams.A02 = f;
                videoTranscodeParams.A01 = f2;
                videoTranscodeParams.A00 = f3;
                videoTranscodeParams.A03 = f4;
                videoTranscodeParams.A04 = messengerIgluFilterValueOf;
                fetchStickersByPackIdsParams = videoTranscodeParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                ?? musicMetaData = new MusicMetaData();
                musicMetaData.A01 = ECI.A0x(parcel, musicMetaData);
                musicMetaData.A02 = parcel.readString();
                musicMetaData.A03 = parcel.readString();
                musicMetaData.A00 = parcel.readInt();
                cameraParameters = musicMetaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                C24750yX.A0G(parcel, 0);
                ?? externalMediaGraphQLResult = new ExternalMediaGraphQLResult();
                externalMediaGraphQLResult.A02 = (EnumC39774Iuh) parcel.readSerializable();
                externalMediaGraphQLResult.A04 = parcel.readString();
                externalMediaGraphQLResult.A05 = parcel.readString();
                externalMediaGraphQLResult.A00 = (Sticker) C18O.A07(parcel, Sticker.class);
                externalMediaGraphQLResult.A01 = (MediaResource) C18O.A07(parcel, MediaResource.class);
                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                parcel.readList(arrayListA0t6, MediaResource.class.getClassLoader());
                externalMediaGraphQLResult.A03 = ImmutableList.copyOf((Collection) arrayListA0t6);
                fetchStickersByPackIdsParams = externalMediaGraphQLResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = fetchStickersByPackIdsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                ?? date = new Date();
                date.year = parcel.readInt();
                int i16 = parcel.readInt();
                date.month = i16 == 0 ? null : Integer.valueOf(i16);
                int i17 = parcel.readInt();
                date.dayOfMonth = i17 != 0 ? Integer.valueOf(i17) : null;
                cameraParameters = date;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                ?? alohaProxyUser = new AlohaProxyUser();
                alohaProxyUser.fbId = parcel.readString();
                alohaProxyUser.alohaUserName = parcel.readString();
                cameraParameters = alohaProxyUser;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                ?? alohaUser = new AlohaUser();
                alohaUser.fbId = parcel.readString();
                alohaUser.name = (Name) C18O.A07(parcel, Name.class);
                cameraParameters = alohaUser;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                ?? instagramUser = new InstagramUser();
                instagramUser.instagramUserId = parcel.readString();
                instagramUser.userName = parcel.readString();
                instagramUser.profilePictureUrl = parcel.readString();
                cameraParameters = instagramUser;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                ?? managingParent = new ManagingParent();
                managingParent.mId = parcel.readString();
                cameraParameters = managingParent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                ?? neoUserStatusSetting = new NeoUserStatusSetting();
                neoUserStatusSetting.neoUserStatusTag = (NeoUserStatusTag) C18O.A07(parcel, NeoUserStatusTag.class);
                neoUserStatusSetting.expirationTime = parcel.readInt();
                neoUserStatusSetting.updateTime = parcel.readInt();
                cameraParameters = neoUserStatusSetting;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                ?? neoUserStatusTag = new NeoUserStatusTag();
                neoUserStatusTag.f3829id = parcel.readString();
                neoUserStatusTag.emoji = parcel.readString();
                cameraParameters = neoUserStatusTag;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                ?? userLightWeightStatus = new UserLightWeightStatus();
                userLightWeightStatus.A01 = ECI.A0x(parcel, userLightWeightStatus);
                userLightWeightStatus.A02 = parcel.readString();
                userLightWeightStatus.A00 = C18O.A0a(parcel);
                userLightWeightStatus.A03 = parcel.readString();
                cameraParameters = userLightWeightStatus;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                ?? userSmsIdentifier = new UserSmsIdentifier();
                userSmsIdentifier.A00 = parcel.readString();
                userSmsIdentifier.A01 = parcel.readString();
                cameraParameters = userSmsIdentifier;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                fetchStickersByPackIdsResult = new WorkUserInfo(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                ?? clipEffectMeta = new ClipEffectMeta();
                if (ECI.A03(parcel, clipEffectMeta) == 0) {
                    clipEffectMeta.A00 = null;
                } else {
                    clipEffectMeta.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    clipEffectMeta.A01 = null;
                } else {
                    clipEffectMeta.A01 = parcel.readString();
                }
                clipEffectMeta.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                clipEffectMeta.A03 = C18P.A0j(parcel);
                cameraParameters = clipEffectMeta;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                ?? clipMetaData = new ClipMetaData();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(clipMetaData);
                if (parcel.readInt() == 0) {
                    clipMetaData.A03 = null;
                } else {
                    clipMetaData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    clipMetaData.A02 = null;
                } else {
                    int i18 = parcel.readInt();
                    ArrayList arrayListA0u7 = AnonymousClass001.A0u(i18);
                    int iA013 = 0;
                    while (iA013 < i18) {
                        iA013 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u7, iA013);
                    }
                    clipMetaData.A02 = ImmutableList.copyOf((Collection) arrayListA0u7);
                }
                clipMetaData.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                clipMetaData.A09 = ECI.A1Z(parcel);
                if (parcel.readInt() == 0) {
                    clipMetaData.A04 = null;
                } else {
                    clipMetaData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    clipMetaData.A05 = null;
                } else {
                    clipMetaData.A05 = parcel.readString();
                }
                clipMetaData.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                clipMetaData.A01 = parcel.readFloat();
                clipMetaData.A07 = C18P.A0j(parcel);
                clipMetaData.A00 = parcel.readDouble();
                cameraParameters = clipMetaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                ?? fBCropKeyframe = new FBCropKeyframe();
                AbstractC22353AkE.A1T(fBCropKeyframe);
                fBCropKeyframe.A00 = parcel.readFloat();
                fBCropKeyframe.A01 = parcel.readFloat();
                fBCropKeyframe.A02 = parcel.readFloat();
                fBCropKeyframe.A03 = parcel.readFloat();
                fBCropKeyframe.A04 = parcel.readInt();
                cameraParameters = fBCropKeyframe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                ?? fBLayoutTransform = new FBLayoutTransform();
                AbstractC22353AkE.A1T(fBLayoutTransform);
                fBLayoutTransform.A00 = parcel.readFloat();
                fBLayoutTransform.A07 = parcel.readInt() == 0 ? null : PeL.values()[parcel.readInt()];
                fBLayoutTransform.A09 = AbstractC93754aD.A1R(parcel.readInt());
                fBLayoutTransform.A01 = parcel.readFloat();
                fBLayoutTransform.A02 = parcel.readFloat();
                fBLayoutTransform.A03 = parcel.readFloat();
                fBLayoutTransform.A04 = parcel.readFloat();
                fBLayoutTransform.A05 = parcel.readInt();
                fBLayoutTransform.A06 = parcel.readInt();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i19 = parcel.readInt();
                for (int i20 = 0; i20 < i19; i20++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                fBLayoutTransform.A08 = Collections.unmodifiableSet(hashSetA0x5);
                cameraParameters = fBLayoutTransform;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                ?? fBMask = new FBMask();
                AbstractC22353AkE.A1T(fBMask);
                fBMask.A00 = parcel.readFloat();
                fBMask.A01 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    fBMask.A04 = null;
                } else {
                    fBMask.A04 = AbstractC44811L6q.A0R(parcel);
                }
                fBMask.A02 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    fBMask.A05 = null;
                } else {
                    fBMask.A05 = AbstractC44811L6q.A0R(parcel);
                }
                fBMask.A08 = ECI.A1X(parcel);
                fBMask.A03 = parcel.readFloat();
                fBMask.A07 = parcel.readString();
                fBMask.A06 = parcel.readInt() != 0 ? AbstractC44811L6q.A0R(parcel) : null;
                cameraParameters = fBMask;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                ?? fBMaskKeyframe = new FBMaskKeyframe();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(fBMaskKeyframe);
                if (parcel.readInt() == 0) {
                    fBMaskKeyframe.A01 = null;
                } else {
                    fBMaskKeyframe.A01 = PgC.values()[parcel.readInt()];
                }
                fBMaskKeyframe.A02 = parcel.readInt() != 0 ? (FBMask) parcel.readParcelable(classLoaderA0Q6) : null;
                fBMaskKeyframe.A00 = parcel.readInt();
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i21 = parcel.readInt();
                for (int i22 = 0; i22 < i21; i22++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x6);
                }
                fBMaskKeyframe.A03 = Collections.unmodifiableSet(hashSetA0x6);
                cameraParameters = fBMaskKeyframe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                ?? fBOpacityKeyframe = new FBOpacityKeyframe();
                fBOpacityKeyframe.A02 = ECI.A03(parcel, fBOpacityKeyframe) == 0 ? null : PgC.values()[parcel.readInt()];
                fBOpacityKeyframe.A00 = parcel.readFloat();
                fBOpacityKeyframe.A01 = parcel.readInt();
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i23 = parcel.readInt();
                for (int i24 = 0; i24 < i23; i24++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x7);
                }
                fBOpacityKeyframe.A03 = Collections.unmodifiableSet(hashSetA0x7);
                cameraParameters = fBOpacityKeyframe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                ?? fBPhotoSegment = new FBPhotoSegment();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(fBPhotoSegment);
                fBPhotoSegment.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0E = null;
                } else {
                    fBPhotoSegment.A0E = AbstractC93744aC.A0W(parcel);
                }
                int iA014 = 0;
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A08 = null;
                } else {
                    int i25 = parcel.readInt();
                    ArrayList arrayListA0u8 = AnonymousClass001.A0u(i25);
                    int iA015 = 0;
                    while (iA015 < i25) {
                        iA015 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u8, iA015);
                    }
                    fBPhotoSegment.A08 = ImmutableList.copyOf((Collection) arrayListA0u8);
                }
                fBPhotoSegment.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A05 = null;
                } else {
                    fBPhotoSegment.A05 = (FBLayoutTransform) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A06 = null;
                } else {
                    fBPhotoSegment.A06 = (FBLayoutTransform) parcel.readParcelable(classLoaderA0Q7);
                }
                fBPhotoSegment.A0K = parcel.readString();
                fBPhotoSegment.A02 = parcel.readInt();
                fBPhotoSegment.A0O = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0C = null;
                } else {
                    fBPhotoSegment.A0C = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0D = null;
                } else {
                    fBPhotoSegment.A0D = Boolean.valueOf(C18P.A1T(parcel));
                }
                fBPhotoSegment.A0P = C18P.A1T(parcel);
                fBPhotoSegment.A0Q = C18P.A1T(parcel);
                fBPhotoSegment.A0R = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A07 = null;
                } else {
                    fBPhotoSegment.A07 = (FBMask) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A09 = null;
                } else {
                    int i26 = parcel.readInt();
                    ArrayList arrayListA0u9 = AnonymousClass001.A0u(i26);
                    int iA016 = 0;
                    while (iA016 < i26) {
                        iA016 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u9, iA016);
                    }
                    fBPhotoSegment.A09 = ImmutableList.copyOf((Collection) arrayListA0u9);
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0A = null;
                } else {
                    int i27 = parcel.readInt();
                    ArrayList arrayListA0u10 = AnonymousClass001.A0u(i27);
                    int iA017 = 0;
                    while (iA017 < i27) {
                        iA017 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u10, iA017);
                    }
                    fBPhotoSegment.A0A = ImmutableList.copyOf((Collection) arrayListA0u10);
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0F = null;
                } else {
                    fBPhotoSegment.A0F = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0G = null;
                } else {
                    fBPhotoSegment.A0G = AbstractC93744aC.A0W(parcel);
                }
                fBPhotoSegment.A03 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0B = null;
                } else {
                    int i28 = parcel.readInt();
                    ArrayList arrayListA0u11 = AnonymousClass001.A0u(i28);
                    while (iA014 < i28) {
                        iA014 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u11, iA014);
                    }
                    fBPhotoSegment.A0B = ImmutableList.copyOf((Collection) arrayListA0u11);
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0H = null;
                } else {
                    fBPhotoSegment.A0H = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0L = null;
                } else {
                    fBPhotoSegment.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0I = null;
                } else {
                    fBPhotoSegment.A0I = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0M = null;
                } else {
                    fBPhotoSegment.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPhotoSegment.A0N = null;
                } else {
                    fBPhotoSegment.A0N = parcel.readString();
                }
                fBPhotoSegment.A0J = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                fBPhotoSegment.A04 = parcel.readInt();
                cameraParameters = fBPhotoSegment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                ?? fBSubjectCutout = new FBSubjectCutout();
                int iA033 = ECI.A03(parcel, fBSubjectCutout);
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(iA033);
                for (int i29 = 0; i29 < iA033; i29++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u12);
                }
                fBSubjectCutout.A01 = ImmutableList.copyOf((Collection) arrayListA0u12);
                int i30 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i30);
                for (int i31 = 0; i31 < i30; i31++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u13);
                }
                fBSubjectCutout.A02 = ImmutableList.copyOf((Collection) arrayListA0u13);
                fBSubjectCutout.A03 = parcel.readString();
                fBSubjectCutout.A00 = parcel.readInt();
                fBSubjectCutout.A05 = AbstractC165627oS.A1V(parcel.readInt());
                fBSubjectCutout.A04 = ECJ.A0h(parcel);
                cameraParameters = fBSubjectCutout;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                ?? fBSubjectEffectData = new FBSubjectEffectData();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(fBSubjectEffectData);
                if (parcel.readInt() == 0) {
                    fBSubjectEffectData.A02 = null;
                } else {
                    fBSubjectEffectData.A02 = AbstractC93744aC.A0W(parcel);
                }
                HashMap mapA0w2 = AnonymousClass001.A0w();
                int i32 = parcel.readInt();
                int iA018 = 0;
                for (int i33 = 0; i33 < i32; i33++) {
                    mapA0w2.put(parcel.readString(), AbstractC44811L6q.A0R(parcel));
                }
                fBSubjectEffectData.A01 = ImmutableMap.copyOf((Map) mapA0w2);
                fBSubjectEffectData.A03 = parcel.readString();
                fBSubjectEffectData.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                int i34 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i34);
                while (iA018 < i34) {
                    iA018 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u14, iA018);
                }
                fBSubjectEffectData.A00 = ImmutableList.copyOf((Collection) arrayListA0u14);
                fBSubjectEffectData.A05 = C18P.A0j(parcel);
                cameraParameters = fBSubjectEffectData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                ?? fBTransformKeyframe = new FBTransformKeyframe();
                fBTransformKeyframe.A05 = ECI.A03(parcel, fBTransformKeyframe) == 0 ? null : PgC.values()[parcel.readInt()];
                fBTransformKeyframe.A00 = parcel.readFloat();
                fBTransformKeyframe.A01 = parcel.readFloat();
                fBTransformKeyframe.A02 = parcel.readFloat();
                fBTransformKeyframe.A04 = parcel.readInt();
                fBTransformKeyframe.A03 = parcel.readFloat();
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i35 = parcel.readInt();
                for (int i36 = 0; i36 < i35; i36++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x8);
                }
                fBTransformKeyframe.A06 = Collections.unmodifiableSet(hashSetA0x8);
                cameraParameters = fBTransformKeyframe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                ?? fBVideoSegment = new FBVideoSegment();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(fBVideoSegment);
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0R = null;
                } else {
                    fBVideoSegment.A0R = parcel.readString();
                }
                fBVideoSegment.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0L = null;
                } else {
                    fBVideoSegment.A0L = AbstractC93744aC.A0W(parcel);
                }
                int iA023 = 0;
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0D = null;
                } else {
                    int i37 = parcel.readInt();
                    ArrayList arrayListA0u15 = AnonymousClass001.A0u(i37);
                    int iA019 = 0;
                    while (iA019 < i37) {
                        iA019 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u15, iA019);
                    }
                    fBVideoSegment.A0D = ImmutableList.copyOf((Collection) arrayListA0u15);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A09 = null;
                } else {
                    fBVideoSegment.A09 = (FBLayoutTransform) parcel.readParcelable(classLoaderA0Q9);
                }
                fBVideoSegment.A08 = parcel.readLong();
                fBVideoSegment.A0S = parcel.readString();
                fBVideoSegment.A0b = AnonymousClass001.A1P(parcel.readInt(), 1);
                fBVideoSegment.A02 = parcel.readInt();
                fBVideoSegment.A0c = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0J = null;
                } else {
                    fBVideoSegment.A0J = Boolean.valueOf(C18P.A1T(parcel));
                }
                fBVideoSegment.A0d = C18P.A1T(parcel);
                fBVideoSegment.A0e = C18P.A1T(parcel);
                fBVideoSegment.A0f = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0A = null;
                } else {
                    fBVideoSegment.A0A = (FBLayoutTransform) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0B = null;
                } else {
                    fBVideoSegment.A0B = (FBMask) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0T = null;
                } else {
                    fBVideoSegment.A0T = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0E = null;
                } else {
                    int i38 = parcel.readInt();
                    ArrayList arrayListA0u16 = AnonymousClass001.A0u(i38);
                    int iA0110 = 0;
                    while (iA0110 < i38) {
                        iA0110 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u16, iA0110);
                    }
                    fBVideoSegment.A0E = ImmutableList.copyOf((Collection) arrayListA0u16);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0F = null;
                } else {
                    int i39 = parcel.readInt();
                    ArrayList arrayListA0u17 = AnonymousClass001.A0u(i39);
                    int iA0111 = 0;
                    while (iA0111 < i39) {
                        iA0111 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u17, iA0111);
                    }
                    fBVideoSegment.A0F = ImmutableList.copyOf((Collection) arrayListA0u17);
                }
                fBVideoSegment.A03 = parcel.readInt();
                fBVideoSegment.A00 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0M = null;
                } else {
                    fBVideoSegment.A0M = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0N = null;
                } else {
                    fBVideoSegment.A0N = AbstractC93744aC.A0W(parcel);
                }
                fBVideoSegment.A04 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0C = null;
                } else {
                    fBVideoSegment.A0C = (FBSubjectEffectData) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0U = null;
                } else {
                    fBVideoSegment.A0U = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0G = null;
                } else {
                    int i40 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i40);
                    int iA0112 = 0;
                    while (iA0112 < i40) {
                        iA0112 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u18, iA0112);
                    }
                    fBVideoSegment.A0G = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0O = null;
                } else {
                    fBVideoSegment.A0O = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0V = null;
                } else {
                    fBVideoSegment.A0V = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0P = null;
                } else {
                    fBVideoSegment.A0P = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0W = null;
                } else {
                    fBVideoSegment.A0W = parcel.readString();
                }
                fBVideoSegment.A05 = parcel.readInt();
                fBVideoSegment.A06 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0X = null;
                } else {
                    fBVideoSegment.A0X = parcel.readString();
                }
                int i41 = parcel.readInt();
                ArrayList arrayListA0u19 = AnonymousClass001.A0u(i41);
                while (iA023 < i41) {
                    iA023 = ECI.A02(parcel, InspirationVideoCropParams.CREATOR, arrayListA0u19, iA023);
                }
                fBVideoSegment.A0H = ImmutableList.copyOf((Collection) arrayListA0u19);
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0Q = null;
                } else {
                    fBVideoSegment.A0Q = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0Y = null;
                } else {
                    fBVideoSegment.A0Y = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0Z = null;
                } else {
                    fBVideoSegment.A0Z = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0I = null;
                } else {
                    fBVideoSegment.A0I = (VoiceEnhanceParams) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    fBVideoSegment.A0a = null;
                } else {
                    fBVideoSegment.A0a = parcel.readString();
                }
                fBVideoSegment.A0K = parcel.readInt() != 0 ? AbstractC44811L6q.A0R(parcel) : null;
                fBVideoSegment.A07 = parcel.readInt();
                cameraParameters = fBVideoSegment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                ?? videoCreativeEditingData = new VideoCreativeEditingData();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(videoCreativeEditingData);
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0J = null;
                } else {
                    videoCreativeEditingData.A0J = AbstractC44811L6q.A0R(parcel);
                }
                int i42 = parcel.readInt();
                ArrayList arrayListA0u20 = AnonymousClass001.A0u(i42);
                int iA0113 = 0;
                int iA024 = 0;
                while (iA024 < i42) {
                    iA024 = ECI.A02(parcel, AudioTrackParams.CREATOR, arrayListA0u20, iA024);
                }
                videoCreativeEditingData.A0C = ImmutableList.copyOf((Collection) arrayListA0u20);
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0M = null;
                } else {
                    videoCreativeEditingData.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0B = null;
                } else {
                    videoCreativeEditingData.A0B = AbstractC50864Ofz.A0b(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0N = null;
                } else {
                    videoCreativeEditingData.A0N = parcel.readString();
                }
                int i43 = parcel.readInt();
                ArrayList arrayListA0u21 = AnonymousClass001.A0u(i43);
                int iA025 = 0;
                while (iA025 < i43) {
                    iA025 = ECI.A02(parcel, DoodleParams.CREATOR, arrayListA0u21, iA025);
                }
                videoCreativeEditingData.A0D = ImmutableList.copyOf((Collection) arrayListA0u21);
                videoCreativeEditingData.A0R = AnonymousClass001.A1P(parcel.readInt(), 1);
                int i44 = parcel.readInt();
                ArrayList arrayListA0u22 = AnonymousClass001.A0u(i44);
                int iA026 = 0;
                while (iA026 < i44) {
                    iA026 = ECI.A02(parcel, InspirationVideoTemplateVideoIGLUEffect.CREATOR, arrayListA0u22, iA026);
                }
                videoCreativeEditingData.A0E = ImmutableList.copyOf((Collection) arrayListA0u22);
                videoCreativeEditingData.A0S = C18P.A1T(parcel);
                videoCreativeEditingData.A0T = C18P.A1T(parcel);
                videoCreativeEditingData.A0U = C18P.A1T(parcel);
                int i45 = parcel.readInt();
                ArrayList arrayListA0u23 = AnonymousClass001.A0u(i45);
                int iA027 = 0;
                while (iA027 < i45) {
                    iA027 = ECI.A02(parcel, KeyframeParams.CREATOR, arrayListA0u23, iA027);
                }
                videoCreativeEditingData.A0F = ImmutableList.copyOf((Collection) arrayListA0u23);
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0O = null;
                } else {
                    videoCreativeEditingData.A0O = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A06 = null;
                } else {
                    videoCreativeEditingData.A06 = (MusicSaveParams) MusicSaveParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A07 = null;
                } else {
                    videoCreativeEditingData.A07 = (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                }
                videoCreativeEditingData.A00 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0P = null;
                } else {
                    videoCreativeEditingData.A0P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0Q = null;
                } else {
                    videoCreativeEditingData.A0Q = parcel.readString();
                }
                int i46 = parcel.readInt();
                ArrayList arrayListA0u24 = AnonymousClass001.A0u(i46);
                int iA028 = 0;
                while (iA028 < i46) {
                    iA028 = ECI.A02(parcel, PersistedGLRenderer.CREATOR, arrayListA0u24, iA028);
                }
                videoCreativeEditingData.A0G = ImmutableList.copyOf((Collection) arrayListA0u24);
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A08 = null;
                } else {
                    videoCreativeEditingData.A08 = (RemixParams) RemixParams.CREATOR.createFromParcel(parcel);
                }
                videoCreativeEditingData.A01 = parcel.readInt();
                videoCreativeEditingData.A0V = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A09 = null;
                } else {
                    videoCreativeEditingData.A09 = (StoryBackgroundGradientColor) StoryBackgroundGradientColor.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0L = null;
                } else {
                    videoCreativeEditingData.A0L = AbstractC93744aC.A0W(parcel);
                }
                videoCreativeEditingData.A02 = parcel.readInt();
                videoCreativeEditingData.A03 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A04 = null;
                } else {
                    videoCreativeEditingData.A04 = (VideoConversionConfiguration) VideoConversionConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0H = null;
                } else {
                    int i47 = parcel.readInt();
                    ArrayList arrayListA0u25 = AnonymousClass001.A0u(i47);
                    int iA0114 = 0;
                    while (iA0114 < i47) {
                        iA0114 = C18O.A01(parcel, classLoaderA0Q10, arrayListA0u25, iA0114);
                    }
                    videoCreativeEditingData.A0H = ImmutableList.copyOf((Collection) arrayListA0u25);
                }
                int i48 = parcel.readInt();
                ArrayList arrayListA0u26 = AnonymousClass001.A0u(i48);
                while (iA0113 < i48) {
                    iA0113 = C18O.A01(parcel, classLoaderA0Q10, arrayListA0u26, iA0113);
                }
                videoCreativeEditingData.A0I = ImmutableList.copyOf((Collection) arrayListA0u26);
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0A = null;
                } else {
                    videoCreativeEditingData.A0A = (VideoTrimParams) VideoTrimParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoCreativeEditingData.A0K = null;
                } else {
                    videoCreativeEditingData.A0K = AbstractC44811L6q.A0R(parcel);
                }
                videoCreativeEditingData.A05 = parcel.readInt() != 0 ? AbstractC50863Ofy.A0T(parcel) : null;
                cameraParameters = videoCreativeEditingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                ?? videoSegmentHolder = new VideoSegmentHolder();
                ClassLoader classLoaderA0Q11 = C18O.A0Q(videoSegmentHolder);
                if (parcel.readInt() == 0) {
                    videoSegmentHolder.A00 = null;
                } else {
                    videoSegmentHolder.A00 = (FBPhotoSegment) parcel.readParcelable(classLoaderA0Q11);
                }
                videoSegmentHolder.A01 = parcel.readInt() != 0 ? (FBVideoSegment) parcel.readParcelable(classLoaderA0Q11) : null;
                cameraParameters = videoSegmentHolder;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                ?? firstDataSegmentCacheCheckEndEvent = new FirstDataSegmentCacheCheckEndEvent(EnumC132206Jy.A0B);
                firstDataSegmentCacheCheckEndEvent.videoId = AbstractC50864Ofz.A13(parcel);
                firstDataSegmentCacheCheckEndEvent.playerId = parcel.readLong();
                firstDataSegmentCacheCheckEndEvent.streamType = parcel.readInt();
                EnumC139586g8 enumC139586g8 = (EnumC139586g8) AbstractC93744aC.A0d(parcel, EnumC139586g8.class);
                if (enumC139586g8 == null) {
                    enumC139586g8 = EnumC139586g8.NOT_APPLY;
                }
                firstDataSegmentCacheCheckEndEvent.cacheType = enumC139586g8;
                firstDataSegmentCacheCheckEndEvent.startPos = parcel.readLong();
                firstDataSegmentCacheCheckEndEvent.requestLength = parcel.readLong();
                firstDataSegmentCacheCheckEndEvent.readByteLength = parcel.readLong();
                cameraParameters = firstDataSegmentCacheCheckEndEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                ?? firstDataSegmentCacheCheckStartEvent = new FirstDataSegmentCacheCheckStartEvent(EnumC132206Jy.A0C);
                firstDataSegmentCacheCheckStartEvent.videoId = AbstractC50864Ofz.A13(parcel);
                firstDataSegmentCacheCheckStartEvent.playerId = parcel.readLong();
                firstDataSegmentCacheCheckStartEvent.streamType = parcel.readInt();
                firstDataSegmentCacheCheckStartEvent.startPos = parcel.readLong();
                firstDataSegmentCacheCheckStartEvent.requestLength = parcel.readLong();
                cameraParameters = firstDataSegmentCacheCheckStartEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                ?? httpTransferRequestedEvent = new HttpTransferRequestedEvent(EnumC132206Jy.A0G);
                httpTransferRequestedEvent.timeMs = parcel.readLong();
                httpTransferRequestedEvent.videoId = AbstractC50864Ofz.A13(parcel);
                httpTransferRequestedEvent.playerId = parcel.readLong();
                httpTransferRequestedEvent.url = parcel.readString();
                httpTransferRequestedEvent.exceptionMessage = parcel.readString();
                httpTransferRequestedEvent.isPrefetch = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.prefetchSource = AbstractC50864Ofz.A13(parcel);
                httpTransferRequestedEvent.transferSeqNum = parcel.readInt();
                EnumC139586g8 enumC139586g82 = (EnumC139586g8) AbstractC93744aC.A0d(parcel, EnumC139586g8.class);
                if (enumC139586g82 == null) {
                    enumC139586g82 = EnumC139586g8.NOT_APPLY;
                }
                httpTransferRequestedEvent.cacheType = enumC139586g82;
                httpTransferRequestedEvent.isFirstTimePlay = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.isInWarmup = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.playOrigin = AbstractC50864Ofz.A13(parcel);
                httpTransferRequestedEvent.playSubOrigin = parcel.readString();
                httpTransferRequestedEvent.startingByteOffset = parcel.readLong();
                httpTransferRequestedEvent.requestedLength = parcel.readLong();
                httpTransferRequestedEvent.streamType = parcel.readInt();
                httpTransferRequestedEvent.segmentStartMs = parcel.readLong();
                httpTransferRequestedEvent.segmentDurationMs = parcel.readInt();
                httpTransferRequestedEvent.dataSourceFactory = AbstractC50864Ofz.A13(parcel);
                httpTransferRequestedEvent.qualityLabel = AbstractC50864Ofz.A13(parcel);
                httpTransferRequestedEvent.networkPriority = parcel.readInt();
                httpTransferRequestedEvent.avgBitrate = parcel.readLong();
                httpTransferRequestedEvent.isLowestBitrate = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.bufferedDurationMs = parcel.readInt();
                httpTransferRequestedEvent.startVideoBandwidth = parcel.readLong();
                httpTransferRequestedEvent.startVideoTTFB = parcel.readLong();
                httpTransferRequestedEvent.isSpherical = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.isSponsored = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.isTemplatedManifest = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.videoBandwidthEstimateStr = AbstractC50864Ofz.A13(parcel);
                httpTransferRequestedEvent.upstreamTTFB = parcel.readLong();
                httpTransferRequestedEvent.manifestFirstSegmentStartTs = parcel.readLong();
                httpTransferRequestedEvent.manifestLastSegmentEndTs = parcel.readLong();
                httpTransferRequestedEvent.manifestNumSegments = parcel.readLong();
                httpTransferRequestedEvent.bufferedDurationMsAtDataSpecCreation = parcel.readInt();
                httpTransferRequestedEvent.dataSpecCreationTimeMs = parcel.readLong();
                httpTransferRequestedEvent.isFBMS = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.isFbPredictiveDASH = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.isSkipAheadChunk = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.inRewoundState = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.isManifestDynamic = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.isChunkedTransfer = AnonymousClass001.A1P(parcel.readByte(), 1);
                httpTransferRequestedEvent.isPredictedURL = parcel.readByte() == 1;
                httpTransferRequestedEvent.expectedPredictedNumber = parcel.readInt();
                httpTransferRequestedEvent.predictedNumberMapping = parcel.readInt();
                httpTransferRequestedEvent.numSegmentsToEndOfManifest = parcel.readLong();
                httpTransferRequestedEvent.codec = parcel.readString();
                httpTransferRequestedEvent.cdnResponseTime = parcel.readLong();
                httpTransferRequestedEvent.contentType = AbstractC50864Ofz.A13(parcel);
                httpTransferRequestedEvent.latestSegmentId = parcel.readInt();
                httpTransferRequestedEvent.confidenceBasedBitrateEstimate = parcel.readLong();
                httpTransferRequestedEvent.confidencePctForBitrateEstimate = parcel.readInt();
                httpTransferRequestedEvent.minimumLoadPositionMs = parcel.readInt();
                httpTransferRequestedEvent.oneReqWave = parcel.readString();
                httpTransferRequestedEvent.oneResWave = parcel.readString();
                httpTransferRequestedEvent.oneObserved = parcel.readString();
                httpTransferRequestedEvent.oneVariant = parcel.readString();
                httpTransferRequestedEvent.playerType = parcel.readString();
                httpTransferRequestedEvent.positionInUnit = parcel.readInt();
                httpTransferRequestedEvent.vpSessionId = parcel.readString();
                httpTransferRequestedEvent.firstChunkSize = parcel.readInt();
                cameraParameters = httpTransferRequestedEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                ?? prefetchTaskDataFetchCompletedEvent = new PrefetchTaskDataFetchCompletedEvent(EnumC132206Jy.A0W);
                prefetchTaskDataFetchCompletedEvent.mVideoId = parcel.readString();
                prefetchTaskDataFetchCompletedEvent.mIsFollowupPrefetch = parcel.readString();
                prefetchTaskDataFetchCompletedEvent.mStreamType = parcel.readString();
                prefetchTaskDataFetchCompletedEvent.mTotalBytesPrefetched = parcel.readLong();
                prefetchTaskDataFetchCompletedEvent.mNetworkBytesPrefetched = parcel.readLong();
                prefetchTaskDataFetchCompletedEvent.mDurationPrefetchedMs = parcel.readLong();
                prefetchTaskDataFetchCompletedEvent.mBytesCalculationOrigin = parcel.readString();
                cameraParameters = prefetchTaskDataFetchCompletedEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                ?? prefetchTaskDataFetchIssuedEvent = new PrefetchTaskDataFetchIssuedEvent(EnumC132206Jy.A0X);
                prefetchTaskDataFetchIssuedEvent.mVideoId = parcel.readString();
                prefetchTaskDataFetchIssuedEvent.mIsFollowupPrefetch = parcel.readString();
                prefetchTaskDataFetchIssuedEvent.mStreamType = parcel.readString();
                cameraParameters = prefetchTaskDataFetchIssuedEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                ?? spatialAudioFocusParams = new SpatialAudioFocusParams();
                spatialAudioFocusParams.A02 = AbstractC93754aD.A1R(parcel.readByte());
                spatialAudioFocusParams.A01 = parcel.readDouble();
                spatialAudioFocusParams.A00 = parcel.readDouble();
                cameraParameters = spatialAudioFocusParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                ?? subtitleConfiguration = new SubtitleConfiguration();
                subtitleConfiguration.A00 = (Uri) C18O.A07(parcel, Uri.class);
                subtitleConfiguration.A01 = parcel.readString();
                subtitleConfiguration.A02 = AbstractC93754aD.A1R(parcel.readByte());
                cameraParameters = subtitleConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                ?? videoProtocolProps = new VideoProtocolProps();
                videoProtocolProps.A00 = parcel.readString();
                videoProtocolProps.A01 = AnonymousClass001.A1P(parcel.readInt(), 1);
                videoProtocolProps.A02 = ECI.A1Z(parcel);
                cameraParameters = videoProtocolProps;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                ?? sphericalMetadata = new SphericalMetadata();
                sphericalMetadata.A00 = ECI.A0x(parcel, sphericalMetadata);
                sphericalMetadata.A01 = parcel.readString();
                cameraParameters = sphericalMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                CameraParameters cameraParameters2 = new CameraParameters();
                cameraParameters2.A00 = ECI.A03(parcel, cameraParameters2) == 0 ? null : AbstractC93744aC.A0W(parcel);
                cameraParameters = cameraParameters2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fetchStickersByPackIdsResult = cameraParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f3087$t) {
            case 0:
                return new SphericalPhotoMetadata[i];
            case 1:
                return new HotspotParams[i];
            case 2:
                return new GuidedTourParams[i];
            case 3:
                return new KeyframeParams[i];
            case 4:
                return new SphericalVideoParams[i];
            case 5:
                return new StickerPack[i];
            case 6:
                return new StickerSuggestionRule[i];
            case 7:
                return new StickerSuggestionsRuleModel[i];
            case 8:
                return new StickerTag[i];
            case 9:
                return new SelfieStickerItem[i];
            case 10:
                return new DownloadStickerSuggestionsRuleModelParams[i];
            case 11:
                return new FetchRecentStickersResult[i];
            case 12:
                return new FetchSelfieStickersParams[i];
            case 13:
                return new FetchSelfieStickersResult[i];
            case 14:
                return new FetchStickerPackIdsParams[i];
            case 15:
                return new FetchStickerPackIdsResult[i];
            case 16:
                return new FetchStickerPacksAndStickersParams[i];
            case 17:
                return new FetchStickerPacksAndStickersResult[i];
            case 18:
                return new FetchStickerPacksApiParams[i];
            case 19:
                return new FetchStickerPacksByIdParams[i];
            case 20:
                return new FetchStickerPacksParams[i];
            case 21:
                return new FetchStickerPacksResult[i];
            case 22:
                return new FetchStickerSuggestionsParams[i];
            case 23:
                return new FetchStickerSuggestionsRuleModelResult[i];
            case 24:
                return new FetchStickerTagsParams[i];
            case 25:
                return new FetchStickerTagsResult[i];
            case 26:
                return new FetchStickersByPackIdParams[i];
            case 27:
                return new FetchStickersByPackIdResult[i];
            case 28:
                return new FetchStickersByPackIdsParams[i];
            case 29:
                return new FetchStickersByPackIdsResult[i];
            case 30:
                return new FetchTrendingStickersMessengerResult[i];
            case 31:
                return new GenerateText2StickerParams[i];
            case 32:
                return new RemoveExpiredPackRecentStickersParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new SaveStickerAssetParams[i];
            case 34:
                return new StickerSearchParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new StickerSearchResult[i];
            case 36:
                return new StickerSuggestionsResult[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new AudienceControlData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new AvailablePageVoice[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new InlineActivityInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new LightWeightReactionModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new StickerReactionModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new StoryBackgroundInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new ParcelableStringArrayList[i];
            case 44:
                return new PostSurveyAnswersParams[i];
            case 45:
                return new PostSurveyImpressionsParams[i];
            case 46:
                return new SurveyEventLoggingParam[i];
            case 47:
                return new SurveyResponsePostingParam[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new FullRefreshReason[i];
            case 49:
                return new SyncOperationParamsUtil$FullRefreshParams[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new TaggingProfile[i];
            case 51:
                return new AdminMessageReactionsConfig[i];
            case 52:
                return new TimelineTab[i];
            case 53:
                return new DefaultContent[i];
            case 54:
                return new ComposerDateInfo[i];
            case 55:
                return new Emoji[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new EmojiSet[i];
            case 57:
                return new EmojiSet.Metadata[i];
            case 58:
                return new AnimatedImageTranscodingData[i];
            case 59:
                return new AnimatedMediaPreprocessData[i];
            case 60:
                return new MediaSourceAttributionData[i];
            case 61:
                return new MediaUploadResult[i];
            case 62:
                return new ProgressiveJpegResult[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new VideoTranscodeParams[i];
            case 64:
                return new MusicMetaData[i];
            case 65:
                return new ExternalMediaGraphQLResult[i];
            case 66:
                return new Date[i];
            case 67:
                return new AlohaProxyUser[i];
            case 68:
                return new AlohaUser[i];
            case 69:
                return new InstagramUser[i];
            case 70:
                return new ManagingParent[i];
            case 71:
                return new NeoUserStatusSetting[i];
            case 72:
                return new NeoUserStatusTag[i];
            case 73:
                return new UserLightWeightStatus[i];
            case 74:
                return new UserSmsIdentifier[i];
            case 75:
                return new WorkUserInfo[i];
            case 76:
                return new ClipEffectMeta[i];
            case 77:
                return new ClipMetaData[i];
            case 78:
                return new FBCropKeyframe[i];
            case 79:
                return new FBLayoutTransform[i];
            case 80:
                return new FBMask[i];
            case 81:
                return new FBMaskKeyframe[i];
            case 82:
                return new FBOpacityKeyframe[i];
            case 83:
                return new FBPhotoSegment[i];
            case 84:
                return new FBSubjectCutout[i];
            case 85:
                return new FBSubjectEffectData[i];
            case 86:
                return new FBTransformKeyframe[i];
            case 87:
                return new FBVideoSegment[i];
            case 88:
                return new VideoCreativeEditingData[i];
            case 89:
                return new VideoSegmentHolder[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new FirstDataSegmentCacheCheckEndEvent[i];
            case 91:
                return new FirstDataSegmentCacheCheckStartEvent[i];
            case 92:
                return new HttpTransferRequestedEvent[i];
            case 93:
                return new PrefetchTaskDataFetchCompletedEvent[i];
            case 94:
                return new PrefetchTaskDataFetchIssuedEvent[i];
            case 95:
                return new SpatialAudioFocusParams[i];
            case 96:
                return new SubtitleConfiguration[i];
            case 97:
                return new VideoProtocolProps[i];
            case 98:
                return new SphericalMetadata[i];
            case 99:
                return new CameraParameters[i];
            default:
                return C18N.A1Z();
        }
    }
}
