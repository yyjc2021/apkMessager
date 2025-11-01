package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.util.TriState;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.SuggestionModel;
import com.facebook.composer.stories.camerarollinspiration.tryit.models.TryItSurfaceContext;
import com.facebook.crossposting.ipc.CxpDownstreamUseXpostMetadata;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.events.story.ipc.EventsInspirationConfiguration;
import com.facebook.fbshorts.sharesheet.coverphotoselector.model.CoverPhotoSelectionResultDataModel;
import com.facebook.fbshorts.sharesheet.tagtopics.model.FbShareSheetSubTopicModel;
import com.facebook.goodwill.ipc.GoodwillInspirationComposerLoggingParams;
import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.graphql.model.GraphQLObjectWithAsset3D;
import com.facebook.graphql.model.GraphQLStoryAttachment;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixData;
import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixableVideoAssetMetaData;
import com.facebook.inspiration.magicmontage.model.InspirationMagicMontageData;
import com.facebook.inspiration.model.DownloadRemoteMediaInUEGModel;
import com.facebook.inspiration.model.InspirationAIBackdropData;
import com.facebook.inspiration.model.InspirationAIExpanderData;
import com.facebook.inspiration.model.InspirationAiImagineData;
import com.facebook.inspiration.model.InspirationBackgroundStyleModel;
import com.facebook.inspiration.model.InspirationEffect;
import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.inspiration.model.InspirationEffectsModel;
import com.facebook.inspiration.model.InspirationMultiCaptureState;
import com.facebook.inspiration.model.InspirationPostAction;
import com.facebook.inspiration.model.InspirationTTSParams;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.InspirationVideoSegment;
import com.facebook.inspiration.model.InspirationVideoTemplate;
import com.facebook.inspiration.model.RemoteAutoCreatedReelMediaItem;
import com.facebook.inspiration.model.SuggestionComponentModel;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.facebook.inspiration.model.movableoverlay.InspirationDoodleParams;
import com.facebook.inspiration.model.movableoverlay.InspirationInitialTextToolTextParams;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.InspirationPollInfo;
import com.facebook.inspiration.model.movableoverlay.InspirationTextState;
import com.facebook.inspiration.model.pagescta.InspirationPagesCtaParams;
import com.facebook.inspiration.reshare.ipc.ReshareToStoryMetadata;
import com.facebook.ipc.composer.model.ComposerBackgroundGradientColor;
import com.facebook.ipc.composer.model.ComposerBrandedContentData;
import com.facebook.ipc.composer.model.ComposerLookingForPlayersModel;
import com.facebook.ipc.composer.model.ComposerReshareContext;
import com.facebook.ipc.composer.model.ComposerSchedulingOptionsData;
import com.facebook.ipc.composer.model.ComposerShareParams;
import com.facebook.ipc.composer.model.ComposerShareToChannelsData;
import com.facebook.ipc.composer.model.ComposerShareToStoryData;
import com.facebook.ipc.composer.model.ComposerShareableData;
import com.facebook.ipc.composer.model.ComposerStoryAbTestData;
import com.facebook.ipc.composer.model.ComposerTaggedUser;
import com.facebook.ipc.composer.model.ComposerTargetData;
import com.facebook.ipc.composer.model.ComposerTextData;
import com.facebook.ipc.composer.model.ComposerThreedInfo;
import com.facebook.ipc.composer.model.ComposerUnifiedTagAndCollaborateData;
import com.facebook.ipc.composer.model.ComposerVideoLinkingData;
import com.facebook.ipc.composer.model.ComposerVideoListData;
import com.facebook.ipc.composer.model.ComposerVideoMeetupPostData;
import com.facebook.ipc.composer.model.ComposerVideoPollData;
import com.facebook.ipc.composer.model.CrossUniverseSingleInstagramData;
import com.facebook.ipc.composer.model.DateStickerOverlay;
import com.facebook.ipc.composer.model.DefaultPrivacySurveyData;
import com.facebook.ipc.composer.model.EventsCrossPostData;
import com.facebook.ipc.composer.model.EventsShareMetadataParam;
import com.facebook.ipc.composer.model.EventsTagData;
import com.facebook.ipc.composer.model.ExternalSongOverlayInfo;
import com.facebook.ipc.composer.model.FbShortsGroupModel;
import com.facebook.ipc.composer.model.FbShortsPublishPostData;
import com.facebook.ipc.composer.model.GoodwillProductSystem;
import com.facebook.ipc.composer.model.GoodwillVideo;
import com.facebook.ipc.composer.model.InlineMediaPickerState;
import com.facebook.ipc.composer.model.InlineSproutsMetadata;
import com.facebook.ipc.composer.model.InlineSproutsSurfaceInfo;
import com.facebook.ipc.composer.model.InteractiveOverlayStickerData;
import com.facebook.ipc.composer.model.LifeEventAttachmentData;
import com.facebook.ipc.composer.model.MarketingMessagesTopic;
import com.facebook.ipc.composer.model.MediaPickerSurveyData;
import com.facebook.ipc.composer.model.MetaGalleryMediaPublishingData;
import com.facebook.ipc.composer.model.MinutiaeTag;
import com.facebook.ipc.composer.model.MusicStickerEligibility;
import com.facebook.ipc.composer.model.NewsFeedShareAnalyticsData;
import com.facebook.ipc.composer.model.PagesComposerMigrationConfig;
import com.facebook.ipc.composer.model.PlatformConfiguration;
import com.facebook.ipc.composer.model.RMSFeaturesModel;
import com.facebook.ipc.composer.model.RMSRecommendationLoggingData;
import com.facebook.ipc.composer.model.ReshareGroupData;
import com.facebook.ipc.composer.model.StoryCrossPostSetting;
import com.facebook.ipc.composer.model.StoryCrossPostingToInstagramModel;
import com.facebook.ipc.composer.model.ThrowbackCameraRollMediaInfo;
import com.facebook.ipc.composer.model.ThrowbackCard;
import com.facebook.ipc.composer.model.WorkDraftForData;
import com.facebook.ipc.composer.model.composedtext.ComposedEntityRange;
import com.facebook.ipc.composer.model.composedtext.ComposedTextBlock;
import com.facebook.ipc.composer.model.composedtext.InlineStyleRange;
import com.facebook.ipc.composer.model.editprefilled.EditComposerPreFilledData;
import com.facebook.ipc.composer.model.richtext.ComposerRichTextStyle;
import com.facebook.ipc.composer.model.richtext.OverlayAnimationStyle;
import com.facebook.ipc.facecast.config.FacecastConfiguration;
import com.facebook.ipc.freddie.messenger.logging.MibAttributionLoggerParams;
import com.facebook.ipc.inspiration.config.DisplayConfig;
import com.facebook.ipc.inspiration.config.EditorConfig;
import com.facebook.ipc.inspiration.config.EntrySurfaceConfig;
import com.facebook.ipc.inspiration.config.FeedAttachmentConfig;
import com.facebook.ipc.inspiration.config.InitialContentConfig;
import com.facebook.ipc.inspiration.config.InspirationArAdsConfiguration;
import com.facebook.ipc.inspiration.config.InspirationCameraConfiguration;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.ipc.inspiration.config.InspirationDraftTrackingInfo;
import com.facebook.ipc.inspiration.config.InspirationMultiCaptureReshootConfiguration;
import com.facebook.ipc.inspiration.config.InspirationNUXConfiguration;
import com.facebook.ipc.inspiration.config.InspirationPerfConfiguration;
import com.facebook.ipc.inspiration.config.InspirationReelsComposerLandingConfiguration;
import com.facebook.ipc.inspiration.config.InspirationStartReason;
import com.facebook.ipc.inspiration.config.InspirationStorySourceMetadata;
import com.facebook.ipc.inspiration.config.NavigationConfig;
import com.facebook.ipc.inspiration.config.PublishingConfig;
import com.facebook.ipc.inspiration.config.TrackingConfig;
import com.facebook.ipc.inspiration.config.memories.InspirationBirthdayModel;
import com.facebook.ipc.inspiration.config.memories.InspirationThenAndNowModel;
import com.facebook.ipc.inspiration.config.platform.PlatformCameraShareConfiguration;
import com.facebook.ipc.inspiration.config.rms.MediaStickerPlaceholderModel;
import com.facebook.ipc.inspiration.model.InspirationBackupEditingData;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.inspiration.model.InspirationMediaState;
import com.facebook.ipc.inspiration.model.InspirationProcessedMediaData;
import com.facebook.ipc.inspiration.model.SmartTrimTrimmerBackupData;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.ipc.locationcomponents.locationpicker.model.LocationPickerResultLocation;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.MediaIdKey;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.ipc.media.data.OriginalMediaData;
import com.facebook.ipc.media.data.metaverse.HorizonMetadata;
import com.facebook.ipc.media.data.metaverse.MetaGalleryMetadata;
import com.facebook.ipc.model.FacebookEvent;
import com.facebook.ipc.model.FacebookGroup;
import com.facebook.ipc.model.FacebookPhonebookContact;
import com.facebook.ipc.model.FacebookProfile;
import com.facebook.ipc.model.FacebookUser;
import com.facebook.ipc.model.FacebookUserCoverPhoto;
import com.facebook.ipc.model.NuxStep;
import com.facebook.ipc.model.PageTopic;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.simplepicker.controller.data.model.Folder;
import com.facebook.privacy.audience.model.SelectablePrivacyData;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.spherical.photo.metadata.SphericalPhotoData;
import com.facebook.uicontrib.datepicker.Date;
import com.facebook.videocodec.base.SphericalMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QqF */
/* loaded from: classes10.dex */
public final class C54143QqF implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f3136$t;

    public C54143QqF(int i) {
        this.f3136$t = i;
    }

    public static C54143QqF A00(int i) {
        return new C54143QqF(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2095:0x1bb8 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:2132:0x1d12 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(Parcel parcel, int i) {
        MimeType mimeTypeA00;
        Parcelable facebookProfile;
        Parcelable parcelable;
        switch (i) {
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                InlineStyleRange inlineStyleRange = new InlineStyleRange();
                inlineStyleRange.A02 = ECI.A03(parcel, inlineStyleRange) == 0 ? null : EnumC40034Iz0.values()[parcel.readInt()];
                inlineStyleRange.A00 = parcel.readInt();
                inlineStyleRange.A01 = parcel.readInt();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i2 = parcel.readInt();
                for (int i3 = 0; i3 < i2; i3++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                inlineStyleRange.A03 = Collections.unmodifiableSet(hashSetA0x);
                parcelable = inlineStyleRange;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                return facebookProfile;
            case 51:
                EditComposerPreFilledData editComposerPreFilledData = new EditComposerPreFilledData();
                editComposerPreFilledData.A00 = ECI.A03(parcel, editComposerPreFilledData) == 0 ? null : (ComposerLookingForPlayersModel) ComposerLookingForPlayersModel.CREATOR.createFromParcel(parcel);
                parcelable = editComposerPreFilledData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                ComposerRichTextStyle composerRichTextStyle = new ComposerRichTextStyle();
                ClassLoader classLoaderA0Q = C18O.A0Q(composerRichTextStyle);
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A09 = null;
                } else {
                    composerRichTextStyle.A09 = parcel.readString();
                }
                composerRichTextStyle.A0A = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A0B = null;
                } else {
                    composerRichTextStyle.A0B = parcel.readString();
                }
                composerRichTextStyle.A0C = parcel.readString();
                composerRichTextStyle.A0D = parcel.readString();
                composerRichTextStyle.A0E = parcel.readString();
                composerRichTextStyle.A0F = parcel.readString();
                composerRichTextStyle.A0G = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A08 = null;
                } else {
                    composerRichTextStyle.A08 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                }
                composerRichTextStyle.A00 = parcel.readDouble();
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A06 = null;
                } else {
                    composerRichTextStyle.A06 = Pdp.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A02 = null;
                } else {
                    composerRichTextStyle.A02 = SY2.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A04 = null;
                } else {
                    composerRichTextStyle.A04 = (InspirationFont) InspirationFont.CREATOR.createFromParcel(parcel);
                }
                composerRichTextStyle.A0U = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A0H = null;
                } else {
                    composerRichTextStyle.A0H = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A0I = null;
                } else {
                    composerRichTextStyle.A0I = parcel.readString();
                }
                composerRichTextStyle.A0J = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A07 = null;
                } else {
                    composerRichTextStyle.A07 = (OverlayAnimationStyle) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A0K = null;
                } else {
                    composerRichTextStyle.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A0L = null;
                } else {
                    composerRichTextStyle.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A0M = null;
                } else {
                    composerRichTextStyle.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A0N = null;
                } else {
                    composerRichTextStyle.A0N = parcel.readString();
                }
                composerRichTextStyle.A0O = parcel.readString();
                composerRichTextStyle.A01 = parcel.readDouble();
                composerRichTextStyle.A0V = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A0P = null;
                } else {
                    composerRichTextStyle.A0P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerRichTextStyle.A05 = null;
                } else {
                    composerRichTextStyle.A05 = Pe7.values()[parcel.readInt()];
                }
                composerRichTextStyle.A03 = parcel.readInt() != 0 ? Pf6.values()[parcel.readInt()] : null;
                composerRichTextStyle.A0Q = parcel.readString();
                composerRichTextStyle.A0R = parcel.readString();
                composerRichTextStyle.A0S = C18P.A0j(parcel);
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i4 = parcel.readInt();
                for (int i5 = 0; i5 < i4; i5++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                composerRichTextStyle.A0T = Collections.unmodifiableSet(hashSetA0x2);
                parcelable = composerRichTextStyle;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                OverlayAnimationStyle overlayAnimationStyle = new OverlayAnimationStyle();
                AbstractC22353AkE.A1T(overlayAnimationStyle);
                overlayAnimationStyle.A00 = parcel.readDouble();
                overlayAnimationStyle.A01 = parcel.readDouble();
                overlayAnimationStyle.A02 = parcel.readDouble();
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() == 0) {
                    overlayAnimationStyle.A0L = null;
                } else {
                    int i6 = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i6);
                    for (int i7 = 0; i7 < i6; i7++) {
                        AbstractC50866Og1.A15(parcel, arrayListA0u);
                    }
                    overlayAnimationStyle.A0L = ImmutableList.copyOf((Collection) arrayListA0u);
                }
                overlayAnimationStyle.A0N = parcel.readString();
                overlayAnimationStyle.A0O = parcel.readString();
                overlayAnimationStyle.A03 = parcel.readDouble();
                overlayAnimationStyle.A04 = parcel.readDouble();
                overlayAnimationStyle.A05 = parcel.readDouble();
                overlayAnimationStyle.A06 = parcel.readDouble();
                overlayAnimationStyle.A07 = parcel.readDouble();
                overlayAnimationStyle.A08 = parcel.readDouble();
                overlayAnimationStyle.A09 = parcel.readDouble();
                overlayAnimationStyle.A0A = parcel.readDouble();
                overlayAnimationStyle.A0P = parcel.readString();
                overlayAnimationStyle.A0B = parcel.readDouble();
                overlayAnimationStyle.A0C = parcel.readDouble();
                overlayAnimationStyle.A0D = parcel.readDouble();
                overlayAnimationStyle.A0E = parcel.readDouble();
                overlayAnimationStyle.A0F = parcel.readDouble();
                overlayAnimationStyle.A0G = parcel.readDouble();
                if (parcel.readInt() != 0) {
                    int i8 = parcel.readInt();
                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(i8);
                    for (int i9 = 0; i9 < i8; i9++) {
                        AbstractC50866Og1.A15(parcel, arrayListA0u2);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u2);
                }
                overlayAnimationStyle.A0M = immutableListCopyOf;
                overlayAnimationStyle.A0H = parcel.readDouble();
                overlayAnimationStyle.A0I = parcel.readDouble();
                overlayAnimationStyle.A0J = parcel.readDouble();
                overlayAnimationStyle.A0K = parcel.readDouble();
                parcelable = overlayAnimationStyle;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                FacecastConfiguration facecastConfiguration = new FacecastConfiguration();
                if (ECI.A03(parcel, facecastConfiguration) == 0) {
                    facecastConfiguration.A02 = null;
                } else {
                    facecastConfiguration.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A03 = null;
                } else {
                    facecastConfiguration.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A04 = null;
                } else {
                    facecastConfiguration.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A05 = null;
                } else {
                    facecastConfiguration.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A06 = null;
                } else {
                    facecastConfiguration.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A07 = null;
                } else {
                    facecastConfiguration.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A08 = null;
                } else {
                    facecastConfiguration.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A09 = null;
                } else {
                    facecastConfiguration.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A0A = null;
                } else {
                    facecastConfiguration.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A0B = null;
                } else {
                    facecastConfiguration.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A0C = null;
                } else {
                    facecastConfiguration.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    facecastConfiguration.A00 = null;
                } else {
                    facecastConfiguration.A00 = (ComposerBrandedContentData) ComposerBrandedContentData.CREATOR.createFromParcel(parcel);
                }
                facecastConfiguration.A01 = parcel.readInt() != 0 ? (SelectablePrivacyData) SelectablePrivacyData.CREATOR.createFromParcel(parcel) : null;
                parcelable = facecastConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                MibAttributionLoggerParams mibAttributionLoggerParams = new MibAttributionLoggerParams();
                AbstractC22353AkE.A1T(mibAttributionLoggerParams);
                mibAttributionLoggerParams.A00 = parcel.readLong();
                mibAttributionLoggerParams.A02 = parcel.readString();
                mibAttributionLoggerParams.A08 = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    mibAttributionLoggerParams.A03 = null;
                } else {
                    mibAttributionLoggerParams.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    mibAttributionLoggerParams.A04 = null;
                } else {
                    mibAttributionLoggerParams.A04 = parcel.readString();
                }
                mibAttributionLoggerParams.A01 = parcel.readLong();
                mibAttributionLoggerParams.A05 = parcel.readString();
                mibAttributionLoggerParams.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                mibAttributionLoggerParams.A07 = C18P.A0j(parcel);
                parcelable = mibAttributionLoggerParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                DisplayConfig displayConfig = new DisplayConfig();
                displayConfig.A00 = AbstractC50865Og0.A1Y(parcel, displayConfig);
                parcelable = displayConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                EditorConfig editorConfig = new EditorConfig();
                editorConfig.A05 = AnonymousClass001.A1P(ECI.A03(parcel, editorConfig), 1);
                editorConfig.A06 = C18P.A1T(parcel);
                editorConfig.A07 = C18P.A1T(parcel);
                editorConfig.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    editorConfig.A02 = null;
                } else {
                    editorConfig.A02 = parcel.readString();
                }
                editorConfig.A08 = C18P.A1T(parcel);
                editorConfig.A09 = C18P.A1T(parcel);
                editorConfig.A0A = C18P.A1T(parcel);
                editorConfig.A0B = C18P.A1T(parcel);
                editorConfig.A0C = C18P.A1T(parcel);
                editorConfig.A0D = C18P.A1T(parcel);
                editorConfig.A0E = C18P.A1T(parcel);
                editorConfig.A0F = C18P.A1T(parcel);
                editorConfig.A0G = C18P.A1T(parcel);
                editorConfig.A0H = C18P.A1T(parcel);
                editorConfig.A0I = C18P.A1T(parcel);
                editorConfig.A0J = C18P.A1T(parcel);
                editorConfig.A0K = C18P.A1T(parcel);
                editorConfig.A0L = C18P.A1T(parcel);
                editorConfig.A0M = C18P.A1T(parcel);
                editorConfig.A0N = C18P.A1T(parcel);
                editorConfig.A0O = C18P.A1T(parcel);
                editorConfig.A0P = C18P.A1T(parcel);
                editorConfig.A0Q = C18P.A1T(parcel);
                editorConfig.A0R = C18P.A1T(parcel);
                editorConfig.A0S = C18P.A1T(parcel);
                editorConfig.A0T = C18P.A1T(parcel);
                editorConfig.A0U = C18P.A1T(parcel);
                editorConfig.A0V = C18P.A1T(parcel);
                editorConfig.A0W = C18P.A1T(parcel);
                editorConfig.A0X = C18P.A1T(parcel);
                editorConfig.A01 = parcel.readInt() != 0 ? Pe9.values()[parcel.readInt()] : null;
                editorConfig.A03 = C18P.A0j(parcel);
                editorConfig.A0Y = ECI.A1Y(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i10 = parcel.readInt();
                for (int i11 = 0; i11 < i10; i11++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                editorConfig.A04 = Collections.unmodifiableSet(hashSetA0x3);
                parcelable = editorConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                EntrySurfaceConfig entrySurfaceConfig = new EntrySurfaceConfig();
                entrySurfaceConfig.A00 = AbstractC50865Og0.A1Y(parcel, entrySurfaceConfig);
                parcelable = entrySurfaceConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                FeedAttachmentConfig feedAttachmentConfig = new FeedAttachmentConfig();
                feedAttachmentConfig.A00 = AbstractC50865Og0.A1Y(parcel, feedAttachmentConfig);
                parcelable = feedAttachmentConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                InitialContentConfig initialContentConfig = new InitialContentConfig();
                initialContentConfig.A00 = ECI.A03(parcel, initialContentConfig) == 0 ? null : (InspirationBackgroundStyleModel) InspirationBackgroundStyleModel.CREATOR.createFromParcel(parcel);
                int i12 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i12);
                int iA02 = 0;
                while (iA02 < i12) {
                    iA02 = ECI.A02(parcel, InspirationVideoSegment.CREATOR, arrayListA0u3, iA02);
                }
                initialContentConfig.A01 = ImmutableList.copyOf((Collection) arrayListA0u3);
                parcelable = initialContentConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                InspirationArAdsConfiguration inspirationArAdsConfiguration = new InspirationArAdsConfiguration();
                if (ECI.A03(parcel, inspirationArAdsConfiguration) == 0) {
                    inspirationArAdsConfiguration.A00 = null;
                } else {
                    inspirationArAdsConfiguration.A00 = parcel.readString();
                }
                inspirationArAdsConfiguration.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationArAdsConfiguration.A02 = C18P.A0j(parcel);
                parcelable = inspirationArAdsConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                InspirationCameraConfiguration inspirationCameraConfiguration = new InspirationCameraConfiguration();
                inspirationCameraConfiguration.A00 = ECI.A03(parcel, inspirationCameraConfiguration);
                if (parcel.readInt() == 0) {
                    inspirationCameraConfiguration.A02 = null;
                } else {
                    inspirationCameraConfiguration.A02 = EnumC174368Cd.values()[parcel.readInt()];
                }
                inspirationCameraConfiguration.A03 = parcel.readInt() != 0 ? Pg8.values()[parcel.readInt()] : null;
                inspirationCameraConfiguration.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationCameraConfiguration.A07 = C18P.A1T(parcel);
                inspirationCameraConfiguration.A08 = C18P.A1T(parcel);
                inspirationCameraConfiguration.A09 = C18P.A1T(parcel);
                inspirationCameraConfiguration.A0A = C18P.A1T(parcel);
                inspirationCameraConfiguration.A01 = parcel.readInt();
                inspirationCameraConfiguration.A04 = ECJ.A0c(parcel);
                inspirationCameraConfiguration.A0B = C18P.A1T(parcel);
                inspirationCameraConfiguration.A0C = C18P.A1T(parcel);
                inspirationCameraConfiguration.A0D = C18P.A1T(parcel);
                inspirationCameraConfiguration.A0E = C18P.A1T(parcel);
                inspirationCameraConfiguration.A0F = ECI.A1Y(parcel);
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i13 = parcel.readInt();
                for (int i14 = 0; i14 < i13; i14++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                inspirationCameraConfiguration.A05 = Collections.unmodifiableSet(hashSetA0x4);
                parcelable = inspirationCameraConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                InspirationConfiguration inspirationConfiguration = new InspirationConfiguration();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(inspirationConfiguration);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1E = null;
                } else {
                    inspirationConfiguration.A1E = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A09 = null;
                } else {
                    inspirationConfiguration.A09 = TriState.values()[parcel.readInt()];
                }
                inspirationConfiguration.A1v = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1F = null;
                } else {
                    inspirationConfiguration.A1F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1G = null;
                } else {
                    inspirationConfiguration.A1G = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1H = null;
                } else {
                    inspirationConfiguration.A1H = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1I = null;
                } else {
                    inspirationConfiguration.A1I = parcel.readString();
                }
                inspirationConfiguration.A1w = C18P.A1T(parcel);
                inspirationConfiguration.A1x = C18P.A1T(parcel);
                inspirationConfiguration.A1y = C18P.A1T(parcel);
                inspirationConfiguration.A1z = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1J = null;
                } else {
                    inspirationConfiguration.A1J = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1K = null;
                } else {
                    inspirationConfiguration.A1K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0s = null;
                } else {
                    inspirationConfiguration.A0s = (InspirationBirthdayModel) InspirationBirthdayModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1L = null;
                } else {
                    inspirationConfiguration.A1L = parcel.readString();
                }
                inspirationConfiguration.A1M = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0v = null;
                } else {
                    inspirationConfiguration.A0v = FLB.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1N = null;
                } else {
                    inspirationConfiguration.A1N = parcel.readString();
                }
                int i15 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i15);
                int iA022 = 0;
                while (iA022 < i15) {
                    iA022 = ECI.A02(parcel, ComposerMedia.CREATOR, arrayListA0u4, iA022);
                }
                inspirationConfiguration.A0w = ImmutableList.copyOf((Collection) arrayListA0u4);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1O = null;
                } else {
                    inspirationConfiguration.A1O = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1P = null;
                } else {
                    inspirationConfiguration.A1P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0Y = null;
                } else {
                    inspirationConfiguration.A0Y = Pe8.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0W = null;
                } else {
                    inspirationConfiguration.A0W = EnumC52241Phl.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1Q = null;
                } else {
                    inspirationConfiguration.A1Q = parcel.readString();
                }
                inspirationConfiguration.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0H = null;
                } else {
                    inspirationConfiguration.A0H = Pg7.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0I = null;
                } else {
                    inspirationConfiguration.A0I = Pg7.values()[parcel.readInt()];
                }
                inspirationConfiguration.A20 = C18P.A1T(parcel);
                inspirationConfiguration.A21 = C18P.A1T(parcel);
                inspirationConfiguration.A22 = C18P.A1T(parcel);
                inspirationConfiguration.A23 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0Z = null;
                } else {
                    inspirationConfiguration.A0Z = (DisplayConfig) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0M = null;
                } else {
                    inspirationConfiguration.A0M = (DownloadRemoteMediaInUEGModel) DownloadRemoteMediaInUEGModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0i = null;
                } else {
                    inspirationConfiguration.A0i = (InspirationDraftTrackingInfo) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0a = null;
                } else {
                    inspirationConfiguration.A0a = (EditorConfig) parcel.readParcelable(classLoaderA0Q2);
                }
                inspirationConfiguration.A24 = C18P.A1T(parcel);
                inspirationConfiguration.A25 = C18P.A1T(parcel);
                inspirationConfiguration.A1R = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0b = null;
                } else {
                    inspirationConfiguration.A0b = (EntrySurfaceConfig) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0D = null;
                } else {
                    inspirationConfiguration.A0D = (EventsInspirationConfiguration) EventsInspirationConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0X = null;
                } else {
                    inspirationConfiguration.A0X = (FacecastConfiguration) FacecastConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0c = null;
                } else {
                    inspirationConfiguration.A0c = (FeedAttachmentConfig) parcel.readParcelable(classLoaderA0Q2);
                }
                inspirationConfiguration.A26 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0E = null;
                } else {
                    inspirationConfiguration.A0E = (GoodwillInspirationComposerLoggingParams) GoodwillInspirationComposerLoggingParams.CREATOR.createFromParcel(parcel);
                }
                inspirationConfiguration.A1S = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1T = null;
                } else {
                    inspirationConfiguration.A1T = parcel.readString();
                }
                inspirationConfiguration.A27 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0C = null;
                } else {
                    inspirationConfiguration.A0C = (CxpDownstreamUseXpostMetadata) parcel.readParcelable(classLoaderA0Q2);
                }
                int i16 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i16);
                int iA023 = 0;
                while (iA023 < i16) {
                    iA023 = ECI.A02(parcel, InspirationOverlayParamsHolder.CREATOR, arrayListA0u5, iA023);
                }
                inspirationConfiguration.A0x = ImmutableList.copyOf((Collection) arrayListA0u5);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0y = null;
                } else {
                    int i17 = parcel.readInt();
                    ArrayList arrayListA0u6 = AnonymousClass001.A0u(i17);
                    int iA024 = 0;
                    while (iA024 < i17) {
                        iA024 = ECI.A02(parcel, InspirationRemixableVideoAssetMetaData.CREATOR, arrayListA0u6, iA024);
                    }
                    inspirationConfiguration.A0y = ImmutableList.copyOf((Collection) arrayListA0u6);
                }
                inspirationConfiguration.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1U = null;
                } else {
                    inspirationConfiguration.A1U = parcel.readString();
                }
                inspirationConfiguration.A1V = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0d = null;
                } else {
                    inspirationConfiguration.A0d = (InitialContentConfig) parcel.readParcelable(classLoaderA0Q2);
                }
                int i18 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i18);
                int iA025 = 0;
                while (iA025 < i18) {
                    iA025 = ECI.A02(parcel, InspirationEffect.CREATOR, arrayListA0u7, iA025);
                }
                inspirationConfiguration.A0z = ImmutableList.copyOf((Collection) arrayListA0u7);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0K = null;
                } else {
                    inspirationConfiguration.A0K = EnumC52187Pes.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0N = null;
                } else {
                    inspirationConfiguration.A0N = PhY.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1W = null;
                } else {
                    inspirationConfiguration.A1W = parcel.readString();
                }
                int i19 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i19);
                int iA026 = 0;
                while (iA026 < i19) {
                    iA026 = ECI.A02(parcel, InspirationOverlayParamsHolder.CREATOR, arrayListA0u8, iA026);
                }
                inspirationConfiguration.A10 = ImmutableList.copyOf((Collection) arrayListA0u8);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1X = null;
                } else {
                    inspirationConfiguration.A1X = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1A = null;
                } else {
                    inspirationConfiguration.A1A = AbstractC93744aC.A0W(parcel);
                }
                inspirationConfiguration.A02 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0Q = null;
                } else {
                    inspirationConfiguration.A0Q = (InspirationVideoEditingData) InspirationVideoEditingData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0J = null;
                } else {
                    inspirationConfiguration.A0J = (InspirationRemixData) InspirationRemixData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0F = null;
                } else {
                    inspirationConfiguration.A0F = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0G = null;
                } else {
                    inspirationConfiguration.A0G = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0T = null;
                } else {
                    inspirationConfiguration.A0T = (InspirationInitialTextToolTextParams) InspirationInitialTextToolTextParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0e = null;
                } else {
                    inspirationConfiguration.A0e = (InspirationArAdsConfiguration) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0f = null;
                } else {
                    inspirationConfiguration.A0f = (InspirationCameraConfiguration) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A11 = null;
                } else {
                    int i20 = parcel.readInt();
                    ArrayList arrayListA0u9 = AnonymousClass001.A0u(i20);
                    for (int i21 = 0; i21 < i20; i21++) {
                        arrayListA0u9.add(EnumC52187Pes.values()[parcel.readInt()]);
                    }
                    inspirationConfiguration.A11 = ImmutableList.copyOf((Collection) arrayListA0u9);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0j = null;
                } else {
                    inspirationConfiguration.A0j = (InspirationMultiCaptureReshootConfiguration) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0O = null;
                } else {
                    inspirationConfiguration.A0O = (InspirationMultiCaptureState) InspirationMultiCaptureState.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1B = null;
                } else {
                    inspirationConfiguration.A1B = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0l = null;
                } else {
                    inspirationConfiguration.A0l = (InspirationPerfConfiguration) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0P = null;
                } else {
                    inspirationConfiguration.A0P = (InspirationPostAction) InspirationPostAction.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A12 = null;
                } else {
                    int i22 = parcel.readInt();
                    ArrayList arrayListA0u10 = AnonymousClass001.A0u(i22);
                    for (int i23 = 0; i23 < i22; i23++) {
                        arrayListA0u10.add(EnumC52209Pfy.values()[parcel.readInt()]);
                    }
                    inspirationConfiguration.A12 = ImmutableList.copyOf((Collection) arrayListA0u10);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0o = null;
                } else {
                    inspirationConfiguration.A0o = (InspirationStorySourceMetadata) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A13 = null;
                } else {
                    int i24 = parcel.readInt();
                    ArrayList arrayListA0u11 = AnonymousClass001.A0u(i24);
                    int iA027 = 0;
                    while (iA027 < i24) {
                        iA027 = ECI.A02(parcel, InspirationVideoTemplate.CREATOR, arrayListA0u11, iA027);
                    }
                    inspirationConfiguration.A13 = ImmutableList.copyOf((Collection) arrayListA0u11);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0R = null;
                } else {
                    inspirationConfiguration.A0R = (InspirationVideoTemplate) InspirationVideoTemplate.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A19 = null;
                } else {
                    inspirationConfiguration.A19 = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0g = null;
                } else {
                    inspirationConfiguration.A0g = PeA.values()[parcel.readInt()];
                }
                inspirationConfiguration.A28 = C18P.A1T(parcel);
                inspirationConfiguration.A29 = C18P.A1T(parcel);
                inspirationConfiguration.A2A = C18P.A1T(parcel);
                inspirationConfiguration.A2B = C18P.A1T(parcel);
                inspirationConfiguration.A2C = C18P.A1T(parcel);
                inspirationConfiguration.A2D = C18P.A1T(parcel);
                inspirationConfiguration.A2E = C18P.A1T(parcel);
                inspirationConfiguration.A2F = C18P.A1T(parcel);
                inspirationConfiguration.A2G = C18P.A1T(parcel);
                inspirationConfiguration.A2H = C18P.A1T(parcel);
                inspirationConfiguration.A2I = C18P.A1T(parcel);
                inspirationConfiguration.A2J = C18P.A1T(parcel);
                inspirationConfiguration.A2K = C18P.A1T(parcel);
                inspirationConfiguration.A2L = C18P.A1T(parcel);
                inspirationConfiguration.A2M = C18P.A1T(parcel);
                inspirationConfiguration.A2N = C18P.A1T(parcel);
                inspirationConfiguration.A2O = C18P.A1T(parcel);
                inspirationConfiguration.A2P = C18P.A1T(parcel);
                inspirationConfiguration.A2Q = C18P.A1T(parcel);
                inspirationConfiguration.A2R = C18P.A1T(parcel);
                inspirationConfiguration.A2S = C18P.A1T(parcel);
                inspirationConfiguration.A2T = C18P.A1T(parcel);
                inspirationConfiguration.A2U = C18P.A1T(parcel);
                inspirationConfiguration.A2V = C18P.A1T(parcel);
                inspirationConfiguration.A2W = C18P.A1T(parcel);
                inspirationConfiguration.A2X = C18P.A1T(parcel);
                inspirationConfiguration.A2Y = C18P.A1T(parcel);
                inspirationConfiguration.A2Z = C18P.A1T(parcel);
                inspirationConfiguration.A2a = C18P.A1T(parcel);
                inspirationConfiguration.A2b = C18P.A1T(parcel);
                inspirationConfiguration.A2c = C18P.A1T(parcel);
                inspirationConfiguration.A2d = C18P.A1T(parcel);
                inspirationConfiguration.A2e = C18P.A1T(parcel);
                inspirationConfiguration.A2f = C18P.A1T(parcel);
                inspirationConfiguration.A2g = C18P.A1T(parcel);
                inspirationConfiguration.A2h = C18P.A1T(parcel);
                inspirationConfiguration.A2i = C18P.A1T(parcel);
                inspirationConfiguration.A2j = C18P.A1T(parcel);
                inspirationConfiguration.A2k = C18P.A1T(parcel);
                inspirationConfiguration.A2l = C18P.A1T(parcel);
                inspirationConfiguration.A2m = C18P.A1T(parcel);
                inspirationConfiguration.A2n = C18P.A1T(parcel);
                inspirationConfiguration.A2o = C18P.A1T(parcel);
                inspirationConfiguration.A2p = C18P.A1T(parcel);
                inspirationConfiguration.A2q = C18P.A1T(parcel);
                inspirationConfiguration.A2r = C18P.A1T(parcel);
                inspirationConfiguration.A2s = C18P.A1T(parcel);
                inspirationConfiguration.A2t = C18P.A1T(parcel);
                inspirationConfiguration.A2u = C18P.A1T(parcel);
                inspirationConfiguration.A2v = C18P.A1T(parcel);
                inspirationConfiguration.A2w = C18P.A1T(parcel);
                inspirationConfiguration.A2x = C18P.A1T(parcel);
                inspirationConfiguration.A2y = C18P.A1T(parcel);
                inspirationConfiguration.A2z = C18P.A1T(parcel);
                inspirationConfiguration.A30 = C18P.A1T(parcel);
                inspirationConfiguration.A31 = C18P.A1T(parcel);
                inspirationConfiguration.A32 = C18P.A1T(parcel);
                inspirationConfiguration.A33 = C18P.A1T(parcel);
                inspirationConfiguration.A34 = C18P.A1T(parcel);
                inspirationConfiguration.A35 = C18P.A1T(parcel);
                inspirationConfiguration.A36 = C18P.A1T(parcel);
                inspirationConfiguration.A37 = C18P.A1T(parcel);
                inspirationConfiguration.A05 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1D = null;
                } else {
                    inspirationConfiguration.A1D = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1Y = null;
                } else {
                    inspirationConfiguration.A1Y = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1Z = null;
                } else {
                    inspirationConfiguration.A1Z = parcel.readString();
                }
                inspirationConfiguration.A06 = parcel.readLong();
                inspirationConfiguration.A07 = parcel.readLong();
                inspirationConfiguration.A08 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1C = null;
                } else {
                    inspirationConfiguration.A1C = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0p = null;
                } else {
                    inspirationConfiguration.A0p = (NavigationConfig) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A14 = null;
                } else {
                    int i25 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i25);
                    for (int i26 = 0; i26 < i25; i26++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u12);
                    }
                    inspirationConfiguration.A14 = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1a = null;
                } else {
                    inspirationConfiguration.A1a = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0k = null;
                } else {
                    inspirationConfiguration.A0k = (InspirationNUXConfiguration) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0V = null;
                } else {
                    inspirationConfiguration.A0V = PeR.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1b = null;
                } else {
                    inspirationConfiguration.A1b = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1c = null;
                } else {
                    inspirationConfiguration.A1c = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0u = null;
                } else {
                    inspirationConfiguration.A0u = (PlatformCameraShareConfiguration) PlatformCameraShareConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1d = null;
                } else {
                    inspirationConfiguration.A1d = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1e = null;
                } else {
                    inspirationConfiguration.A1e = parcel.readString();
                }
                int i27 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i27);
                int iA028 = 0;
                while (iA028 < i27) {
                    iA028 = ECI.A02(parcel, InspirationEffect.CREATOR, arrayListA0u13, iA028);
                }
                inspirationConfiguration.A15 = ImmutableList.copyOf((Collection) arrayListA0u13);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1f = null;
                } else {
                    inspirationConfiguration.A1f = parcel.readString();
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                int i28 = parcel.readInt();
                for (int i29 = 0; i29 < i28; i29++) {
                    AnonymousClass001.A1E(parcel.readString(), mapA0w, parcel.readInt());
                }
                inspirationConfiguration.A18 = ImmutableMap.copyOf((Map) mapA0w);
                inspirationConfiguration.A03 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0q = null;
                } else {
                    inspirationConfiguration.A0q = (PublishingConfig) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0A = null;
                } else {
                    inspirationConfiguration.A0A = (SuggestionModel) SuggestionModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1g = null;
                } else {
                    inspirationConfiguration.A1g = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1h = null;
                } else {
                    inspirationConfiguration.A1h = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1i = null;
                } else {
                    inspirationConfiguration.A1i = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1j = null;
                } else {
                    inspirationConfiguration.A1j = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A16 = null;
                } else {
                    int i30 = parcel.readInt();
                    ArrayList arrayListA0u14 = AnonymousClass001.A0u(i30);
                    int iA029 = 0;
                    while (iA029 < i30) {
                        iA029 = ECI.A02(parcel, RemoteAutoCreatedReelMediaItem.CREATOR, arrayListA0u14, iA029);
                    }
                    inspirationConfiguration.A16 = ImmutableList.copyOf((Collection) arrayListA0u14);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A17 = null;
                } else {
                    int i31 = parcel.readInt();
                    ArrayList arrayListA0u15 = AnonymousClass001.A0u(i31);
                    for (int i32 = 0; i32 < i31; i32++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u15);
                    }
                    inspirationConfiguration.A17 = ImmutableList.copyOf((Collection) arrayListA0u15);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0U = null;
                } else {
                    inspirationConfiguration.A0U = (ReshareToStoryMetadata) ReshareToStoryMetadata.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1k = null;
                } else {
                    inspirationConfiguration.A1k = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1l = null;
                } else {
                    inspirationConfiguration.A1l = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1m = null;
                } else {
                    inspirationConfiguration.A1m = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1n = null;
                } else {
                    inspirationConfiguration.A1n = parcel.readString();
                }
                inspirationConfiguration.A04 = parcel.readInt();
                inspirationConfiguration.A38 = C18P.A1T(parcel);
                inspirationConfiguration.A39 = C18P.A1T(parcel);
                inspirationConfiguration.A3A = C18P.A1T(parcel);
                inspirationConfiguration.A3B = C18P.A1T(parcel);
                inspirationConfiguration.A3C = C18P.A1T(parcel);
                inspirationConfiguration.A3D = C18P.A1T(parcel);
                inspirationConfiguration.A3E = C18P.A1T(parcel);
                inspirationConfiguration.A3F = C18P.A1T(parcel);
                inspirationConfiguration.A3G = C18P.A1T(parcel);
                inspirationConfiguration.A3H = C18P.A1T(parcel);
                inspirationConfiguration.A3I = C18P.A1T(parcel);
                inspirationConfiguration.A3J = C18P.A1T(parcel);
                inspirationConfiguration.A3K = C18P.A1T(parcel);
                inspirationConfiguration.A3L = C18P.A1T(parcel);
                inspirationConfiguration.A3M = C18P.A1T(parcel);
                inspirationConfiguration.A3N = C18P.A1T(parcel);
                inspirationConfiguration.A3O = C18P.A1T(parcel);
                inspirationConfiguration.A3P = C18P.A1T(parcel);
                inspirationConfiguration.A3Q = C18P.A1T(parcel);
                inspirationConfiguration.A3R = C18P.A1T(parcel);
                inspirationConfiguration.A3S = C18P.A1T(parcel);
                inspirationConfiguration.A3T = C18P.A1T(parcel);
                inspirationConfiguration.A3U = C18P.A1T(parcel);
                inspirationConfiguration.A3V = C18P.A1T(parcel);
                inspirationConfiguration.A3W = C18P.A1T(parcel);
                inspirationConfiguration.A3X = C18P.A1T(parcel);
                inspirationConfiguration.A3Y = C18P.A1T(parcel);
                inspirationConfiguration.A3Z = C18P.A1T(parcel);
                inspirationConfiguration.A3a = C18P.A1T(parcel);
                inspirationConfiguration.A3b = C18P.A1T(parcel);
                inspirationConfiguration.A3c = C18P.A1T(parcel);
                inspirationConfiguration.A3d = C18P.A1T(parcel);
                inspirationConfiguration.A3e = C18P.A1T(parcel);
                inspirationConfiguration.A3f = C18P.A1T(parcel);
                inspirationConfiguration.A3g = C18P.A1T(parcel);
                inspirationConfiguration.A3h = C18P.A1T(parcel);
                inspirationConfiguration.A3i = C18P.A1T(parcel);
                inspirationConfiguration.A3j = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0L = null;
                } else {
                    inspirationConfiguration.A0L = PeO.values()[parcel.readInt()];
                }
                inspirationConfiguration.A3k = C18P.A1T(parcel);
                inspirationConfiguration.A3l = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0m = null;
                } else {
                    inspirationConfiguration.A0m = (InspirationStartReason) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0n = null;
                } else {
                    inspirationConfiguration.A0n = EnumC52178Pei.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1o = null;
                } else {
                    inspirationConfiguration.A1o = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0S = null;
                } else {
                    inspirationConfiguration.A0S = (SuggestionComponentModel) SuggestionComponentModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0h = null;
                } else {
                    inspirationConfiguration.A0h = EnumC52193Pey.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1p = null;
                } else {
                    inspirationConfiguration.A1p = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1q = null;
                } else {
                    inspirationConfiguration.A1q = parcel.readString();
                }
                inspirationConfiguration.A3m = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0t = null;
                } else {
                    inspirationConfiguration.A0t = (InspirationThenAndNowModel) InspirationThenAndNowModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0r = null;
                } else {
                    inspirationConfiguration.A0r = (TrackingConfig) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A0B = null;
                } else {
                    inspirationConfiguration.A0B = (TryItSurfaceContext) TryItSurfaceContext.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationConfiguration.A1r = null;
                } else {
                    inspirationConfiguration.A1r = parcel.readString();
                }
                inspirationConfiguration.A3n = C18P.A1T(parcel);
                inspirationConfiguration.A1s = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationConfiguration.A1t = C18P.A0j(parcel);
                inspirationConfiguration.A3o = ECI.A1Y(parcel);
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i33 = parcel.readInt();
                for (int i34 = 0; i34 < i33; i34++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                inspirationConfiguration.A1u = Collections.unmodifiableSet(hashSetA0x5);
                parcelable = inspirationConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                InspirationDraftTrackingInfo inspirationDraftTrackingInfo = new InspirationDraftTrackingInfo();
                AbstractC22353AkE.A1T(inspirationDraftTrackingInfo);
                inspirationDraftTrackingInfo.A00 = ECJ.A0h(parcel);
                inspirationDraftTrackingInfo.A01 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationDraftTrackingInfo.A02 = ECI.A1Z(parcel);
                parcelable = inspirationDraftTrackingInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                InspirationMultiCaptureReshootConfiguration inspirationMultiCaptureReshootConfiguration = new InspirationMultiCaptureReshootConfiguration();
                inspirationMultiCaptureReshootConfiguration.A01 = ECI.A03(parcel, inspirationMultiCaptureReshootConfiguration) == 0 ? null : (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                inspirationMultiCaptureReshootConfiguration.A00 = parcel.readInt();
                inspirationMultiCaptureReshootConfiguration.A02 = ECI.A1X(parcel);
                parcelable = inspirationMultiCaptureReshootConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                InspirationNUXConfiguration inspirationNUXConfiguration = new InspirationNUXConfiguration();
                inspirationNUXConfiguration.A03 = AbstractC50865Og0.A1Y(parcel, inspirationNUXConfiguration);
                if (parcel.readInt() == 0) {
                    inspirationNUXConfiguration.A00 = null;
                } else {
                    inspirationNUXConfiguration.A00 = parcel.readString();
                }
                inspirationNUXConfiguration.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationNUXConfiguration.A02 = C18P.A0j(parcel);
                parcelable = inspirationNUXConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                InspirationPerfConfiguration inspirationPerfConfiguration = new InspirationPerfConfiguration();
                ImmutableMap immutableMapCopyOf = null;
                if (ECI.A03(parcel, inspirationPerfConfiguration) == 0) {
                    inspirationPerfConfiguration.A00 = null;
                } else {
                    int i35 = parcel.readInt();
                    ArrayList arrayListA0u16 = AnonymousClass001.A0u(i35);
                    for (int i36 = 0; i36 < i35; i36++) {
                        arrayListA0u16.add(PfL.values()[parcel.readInt()]);
                    }
                    inspirationPerfConfiguration.A00 = ImmutableList.copyOf((Collection) arrayListA0u16);
                }
                if (parcel.readInt() != 0) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int i37 = parcel.readInt();
                    for (int i38 = 0; i38 < i37; i38++) {
                        AbstractC50866Og1.A16(parcel, mapA0w2);
                    }
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w2);
                }
                inspirationPerfConfiguration.A01 = immutableMapCopyOf;
                inspirationPerfConfiguration.A02 = AbstractC165627oS.A1V(parcel.readInt());
                parcelable = inspirationPerfConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                InspirationReelsComposerLandingConfiguration inspirationReelsComposerLandingConfiguration = new InspirationReelsComposerLandingConfiguration();
                if (ECI.A03(parcel, inspirationReelsComposerLandingConfiguration) == 0) {
                    inspirationReelsComposerLandingConfiguration.A00 = null;
                } else {
                    inspirationReelsComposerLandingConfiguration.A00 = (Folder) Folder.CREATOR.createFromParcel(parcel);
                }
                inspirationReelsComposerLandingConfiguration.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationReelsComposerLandingConfiguration.A02 = C18P.A0j(parcel);
                inspirationReelsComposerLandingConfiguration.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationReelsComposerLandingConfiguration.A04 = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A05 = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A06 = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A07 = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A08 = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A09 = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0A = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0B = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0C = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0D = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0E = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0F = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0G = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0H = C18P.A1T(parcel);
                inspirationReelsComposerLandingConfiguration.A0I = ECI.A1Z(parcel);
                parcelable = inspirationReelsComposerLandingConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                InspirationStartReason inspirationStartReason = new InspirationStartReason();
                inspirationStartReason.A02 = ECI.A0x(parcel, inspirationStartReason);
                if (parcel.readInt() == 0) {
                    inspirationStartReason.A01 = null;
                } else {
                    inspirationStartReason.A01 = EnumC52241Phl.values()[parcel.readInt()];
                }
                inspirationStartReason.A03 = parcel.readString();
                inspirationStartReason.A00 = parcel.readInt() != 0 ? Pj7.values()[parcel.readInt()] : null;
                inspirationStartReason.A04 = C18P.A0j(parcel);
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i39 = parcel.readInt();
                for (int i40 = 0; i40 < i39; i40++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x6);
                }
                inspirationStartReason.A05 = Collections.unmodifiableSet(hashSetA0x6);
                parcelable = inspirationStartReason;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                InspirationStorySourceMetadata inspirationStorySourceMetadata = new InspirationStorySourceMetadata();
                inspirationStorySourceMetadata.A01 = AbstractC50865Og0.A1Y(parcel, inspirationStorySourceMetadata);
                inspirationStorySourceMetadata.A00 = ECJ.A0h(parcel);
                parcelable = inspirationStorySourceMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                NavigationConfig navigationConfig = new NavigationConfig();
                navigationConfig.A00 = AbstractC50865Og0.A1Y(parcel, navigationConfig);
                parcelable = navigationConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                PublishingConfig publishingConfig = new PublishingConfig();
                publishingConfig.A00 = AbstractC50865Og0.A1Y(parcel, publishingConfig);
                parcelable = publishingConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                TrackingConfig trackingConfig = new TrackingConfig();
                trackingConfig.A00 = AbstractC50865Og0.A1Y(parcel, trackingConfig);
                parcelable = trackingConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                InspirationBirthdayModel inspirationBirthdayModel = new InspirationBirthdayModel();
                int iA03 = ECI.A03(parcel, inspirationBirthdayModel);
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(iA03);
                for (int i41 = 0; i41 < iA03; i41++) {
                    arrayListA0u17.add(EnumC52149PdZ.values()[parcel.readInt()]);
                }
                inspirationBirthdayModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u17);
                parcelable = inspirationBirthdayModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                InspirationThenAndNowModel inspirationThenAndNowModel = new InspirationThenAndNowModel();
                if (ECI.A03(parcel, inspirationThenAndNowModel) == 0) {
                    inspirationThenAndNowModel.A00 = null;
                } else {
                    int i42 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i42);
                    for (int i43 = 0; i43 < i42; i43++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u18);
                    }
                    inspirationThenAndNowModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                if (parcel.readInt() == 0) {
                    inspirationThenAndNowModel.A01 = null;
                } else {
                    int i44 = parcel.readInt();
                    ArrayList arrayListA0u19 = AnonymousClass001.A0u(i44);
                    for (int i45 = 0; i45 < i44; i45++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u19);
                    }
                    inspirationThenAndNowModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u19);
                }
                inspirationThenAndNowModel.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationThenAndNowModel.A03 = C18P.A0j(parcel);
                inspirationThenAndNowModel.A04 = parcel.readString();
                inspirationThenAndNowModel.A05 = parcel.readString();
                parcelable = inspirationThenAndNowModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                PlatformCameraShareConfiguration platformCameraShareConfiguration = new PlatformCameraShareConfiguration();
                ImmutableMap immutableMapCopyOf2 = null;
                if (ECI.A03(parcel, platformCameraShareConfiguration) == 0) {
                    platformCameraShareConfiguration.A01 = null;
                } else {
                    platformCameraShareConfiguration.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    platformCameraShareConfiguration.A02 = null;
                } else {
                    platformCameraShareConfiguration.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    platformCameraShareConfiguration.A03 = null;
                } else {
                    platformCameraShareConfiguration.A03 = parcel.readString();
                }
                if (parcel.readInt() != 0) {
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    int i46 = parcel.readInt();
                    for (int i47 = 0; i47 < i46; i47++) {
                        AbstractC50866Og1.A16(parcel, mapA0w3);
                    }
                    immutableMapCopyOf2 = ImmutableMap.copyOf((Map) mapA0w3);
                }
                platformCameraShareConfiguration.A00 = immutableMapCopyOf2;
                parcelable = platformCameraShareConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                MediaStickerPlaceholderModel mediaStickerPlaceholderModel = new MediaStickerPlaceholderModel();
                AbstractC22353AkE.A1T(mediaStickerPlaceholderModel);
                mediaStickerPlaceholderModel.A00 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    mediaStickerPlaceholderModel.A07 = null;
                } else {
                    mediaStickerPlaceholderModel.A07 = EnumC52229Pgs.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    mediaStickerPlaceholderModel.A08 = null;
                } else {
                    mediaStickerPlaceholderModel.A08 = EnumC52230Pgt.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    mediaStickerPlaceholderModel.A09 = null;
                } else {
                    mediaStickerPlaceholderModel.A09 = EnumC52231Pgu.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    mediaStickerPlaceholderModel.A05 = null;
                } else {
                    mediaStickerPlaceholderModel.A05 = EnumC52236Pgz.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    mediaStickerPlaceholderModel.A0A = null;
                } else {
                    mediaStickerPlaceholderModel.A0A = parcel.readString();
                }
                mediaStickerPlaceholderModel.A01 = parcel.readFloat();
                mediaStickerPlaceholderModel.A06 = parcel.readInt() != 0 ? EnumC52228Pgr.values()[parcel.readInt()] : null;
                mediaStickerPlaceholderModel.A02 = parcel.readFloat();
                mediaStickerPlaceholderModel.A0B = parcel.readString();
                mediaStickerPlaceholderModel.A03 = parcel.readFloat();
                mediaStickerPlaceholderModel.A04 = parcel.readFloat();
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i48 = parcel.readInt();
                for (int i49 = 0; i49 < i48; i49++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x7);
                }
                mediaStickerPlaceholderModel.A0C = Collections.unmodifiableSet(hashSetA0x7);
                parcelable = mediaStickerPlaceholderModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                InspirationBackupEditingData inspirationBackupEditingData = new InspirationBackupEditingData();
                if (ECI.A03(parcel, inspirationBackupEditingData) == 0) {
                    inspirationBackupEditingData.A00 = null;
                } else {
                    inspirationBackupEditingData.A00 = (InspirationEffectWithSource) InspirationEffectWithSource.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationBackupEditingData.A07 = null;
                } else {
                    inspirationBackupEditingData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationBackupEditingData.A03 = null;
                } else {
                    inspirationBackupEditingData.A03 = (InspirationDoodleParams) InspirationDoodleParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationBackupEditingData.A01 = null;
                } else {
                    inspirationBackupEditingData.A01 = (InspirationEffectsModel) InspirationEffectsModel.CREATOR.createFromParcel(parcel);
                }
                int i50 = parcel.readInt();
                ArrayList arrayListA0u20 = AnonymousClass001.A0u(i50);
                int iA0210 = 0;
                while (iA0210 < i50) {
                    iA0210 = ECI.A02(parcel, InspirationOverlayParamsHolder.CREATOR, arrayListA0u20, iA0210);
                }
                inspirationBackupEditingData.A05 = ImmutableList.copyOf((Collection) arrayListA0u20);
                if (parcel.readInt() == 0) {
                    inspirationBackupEditingData.A02 = null;
                } else {
                    inspirationBackupEditingData.A02 = (InspirationVideoEditingData) InspirationVideoEditingData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationBackupEditingData.A04 = null;
                } else {
                    inspirationBackupEditingData.A04 = AbstractC50863Ofy.A0T(parcel);
                }
                inspirationBackupEditingData.A06 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1X(parcel)) : null;
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i51 = parcel.readInt();
                for (int i52 = 0; i52 < i51; i52++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x8);
                }
                inspirationBackupEditingData.A08 = Collections.unmodifiableSet(hashSetA0x8);
                parcelable = inspirationBackupEditingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                InspirationEditingData inspirationEditingData = new InspirationEditingData();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(inspirationEditingData);
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0A = null;
                } else {
                    inspirationEditingData.A0A = (InspirationEffectWithSource) InspirationEffectWithSource.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0B = null;
                } else {
                    inspirationEditingData.A0B = (InspirationEffectWithSource) InspirationEffectWithSource.CREATOR.createFromParcel(parcel);
                }
                int i53 = parcel.readInt();
                ArrayList arrayListA0u21 = AnonymousClass001.A0u(i53);
                int iA0211 = 0;
                while (iA0211 < i53) {
                    iA0211 = ECI.A02(parcel, InspirationEffectWithSource.CREATOR, arrayListA0u21, iA0211);
                }
                inspirationEditingData.A0R = ImmutableList.copyOf((Collection) arrayListA0u21);
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0W = null;
                } else {
                    inspirationEditingData.A0W = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0I = null;
                } else {
                    inspirationEditingData.A0I = (InspirationBackupEditingData) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0S = null;
                } else {
                    int i54 = parcel.readInt();
                    ArrayList arrayListA0u22 = AnonymousClass001.A0u(i54);
                    int iA0212 = 0;
                    while (iA0212 < i54) {
                        iA0212 = ECI.A02(parcel, InspirationVideoSegment.CREATOR, arrayListA0u22, iA0212);
                    }
                    inspirationEditingData.A0S = ImmutableList.copyOf((Collection) arrayListA0u22);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A09 = null;
                } else {
                    inspirationEditingData.A09 = Pe2.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0J = null;
                } else {
                    inspirationEditingData.A0J = (InspirationBackupEditingData) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0X = null;
                } else {
                    inspirationEditingData.A0X = parcel.readString();
                }
                inspirationEditingData.A00 = parcel.readInt();
                inspirationEditingData.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A06 = null;
                } else {
                    inspirationEditingData.A06 = (InspirationAIBackdropData) InspirationAIBackdropData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A07 = null;
                } else {
                    inspirationEditingData.A07 = (InspirationAIExpanderData) InspirationAIExpanderData.CREATOR.createFromParcel(parcel);
                }
                int i55 = parcel.readInt();
                ArrayList arrayListA0u23 = AnonymousClass001.A0u(i55);
                int iA0213 = 0;
                while (iA0213 < i55) {
                    iA0213 = ECI.A02(parcel, InspirationOverlayParamsHolder.CREATOR, arrayListA0u23, iA0213);
                }
                inspirationEditingData.A0T = ImmutableList.copyOf((Collection) arrayListA0u23);
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A08 = null;
                } else {
                    inspirationEditingData.A08 = (InspirationAiImagineData) InspirationAiImagineData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0E = null;
                } else {
                    inspirationEditingData.A0E = (InspirationDoodleParams) InspirationDoodleParams.CREATOR.createFromParcel(parcel);
                }
                int i56 = parcel.readInt();
                ArrayList arrayListA0u24 = AnonymousClass001.A0u(i56);
                int iA0214 = 0;
                while (iA0214 < i56) {
                    iA0214 = ECI.A02(parcel, InspirationOverlayParamsHolder.CREATOR, arrayListA0u24, iA0214);
                }
                inspirationEditingData.A0U = ImmutableList.copyOf((Collection) arrayListA0u24);
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0H = null;
                } else {
                    inspirationEditingData.A0H = (InspirationPagesCtaParams) InspirationPagesCtaParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0F = null;
                } else {
                    inspirationEditingData.A0F = (InspirationPollInfo) InspirationPollInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0L = null;
                } else {
                    inspirationEditingData.A0L = (InspirationProcessedMediaData) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0V = null;
                } else {
                    HashMap mapA0w4 = AnonymousClass001.A0w();
                    int i57 = parcel.readInt();
                    for (int i58 = 0; i58 < i57; i58++) {
                        mapA0w4.put(parcel.readString(), InspirationTTSParams.CREATOR.createFromParcel(parcel));
                    }
                    inspirationEditingData.A0V = ImmutableMap.copyOf((Map) mapA0w4);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0G = null;
                } else {
                    inspirationEditingData.A0G = (InspirationTextState) InspirationTextState.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0D = null;
                } else {
                    inspirationEditingData.A0D = (InspirationVideoEditingData) InspirationVideoEditingData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0N = null;
                } else {
                    inspirationEditingData.A0N = AbstractC50863Ofy.A0T(parcel);
                }
                inspirationEditingData.A0c = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationEditingData.A0d = C18P.A1T(parcel);
                inspirationEditingData.A0e = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0M = null;
                } else {
                    inspirationEditingData.A0M = (InspirationProcessedMediaData) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0K = null;
                } else {
                    inspirationEditingData.A0K = (InspirationBackupEditingData) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A05 = null;
                } else {
                    inspirationEditingData.A05 = (InspirationMagicMontageData) InspirationMagicMontageData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0Q = null;
                } else {
                    inspirationEditingData.A0Q = AbstractC50864Ofz.A0b(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0O = null;
                } else {
                    inspirationEditingData.A0O = PeB.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0Y = null;
                } else {
                    inspirationEditingData.A0Y = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0P = null;
                } else {
                    inspirationEditingData.A0P = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0Z = null;
                } else {
                    inspirationEditingData.A0Z = parcel.readString();
                }
                inspirationEditingData.A02 = parcel.readInt();
                inspirationEditingData.A03 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationEditingData.A0a = null;
                } else {
                    inspirationEditingData.A0a = parcel.readString();
                }
                inspirationEditingData.A04 = parcel.readInt();
                inspirationEditingData.A0C = parcel.readInt() != 0 ? (InspirationEffectWithSource) InspirationEffectWithSource.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x9 = AnonymousClass001.A0x();
                int i59 = parcel.readInt();
                for (int i60 = 0; i60 < i59; i60++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x9);
                }
                inspirationEditingData.A0b = Collections.unmodifiableSet(hashSetA0x9);
                parcelable = inspirationEditingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                InspirationMediaState inspirationMediaState = new InspirationMediaState();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(inspirationMediaState);
                inspirationMediaState.A00 = parcel.readInt();
                inspirationMediaState.A01 = parcel.readInt();
                inspirationMediaState.A09 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationMediaState.A0A = C18P.A1T(parcel);
                inspirationMediaState.A0B = C18P.A1T(parcel);
                inspirationMediaState.A0C = C18P.A1T(parcel);
                inspirationMediaState.A0D = C18P.A1T(parcel);
                inspirationMediaState.A0E = ECI.A1Y(parcel);
                inspirationMediaState.A06 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationMediaState.A04 = null;
                } else {
                    inspirationMediaState.A04 = PeS.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationMediaState.A07 = null;
                } else {
                    inspirationMediaState.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationMediaState.A03 = null;
                } else {
                    inspirationMediaState.A03 = AbstractC50866Og1.A0N(parcel);
                }
                inspirationMediaState.A05 = parcel.readInt() != 0 ? (SmartTrimTrimmerBackupData) parcel.readParcelable(classLoaderA0Q4) : null;
                inspirationMediaState.A02 = parcel.readInt();
                HashSet hashSetA0x10 = AnonymousClass001.A0x();
                int i61 = parcel.readInt();
                for (int i62 = 0; i62 < i61; i62++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x10);
                }
                inspirationMediaState.A08 = Collections.unmodifiableSet(hashSetA0x10);
                parcelable = inspirationMediaState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                InspirationProcessedMediaData inspirationProcessedMediaData = new InspirationProcessedMediaData();
                if (ECI.A03(parcel, inspirationProcessedMediaData) == 0) {
                    inspirationProcessedMediaData.A02 = null;
                } else {
                    inspirationProcessedMediaData.A02 = Boolean.valueOf(ECI.A1X(parcel));
                }
                if (parcel.readInt() == 0) {
                    inspirationProcessedMediaData.A00 = null;
                } else {
                    inspirationProcessedMediaData.A00 = AbstractC50866Og1.A0T(parcel);
                }
                inspirationProcessedMediaData.A01 = parcel.readInt() != 0 ? (VideoTrimParams) VideoTrimParams.CREATOR.createFromParcel(parcel) : null;
                parcelable = inspirationProcessedMediaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                SmartTrimTrimmerBackupData smartTrimTrimmerBackupData = new SmartTrimTrimmerBackupData();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(smartTrimTrimmerBackupData);
                smartTrimTrimmerBackupData.A00 = parcel.readInt() == 0 ? null : (InspirationVideoSegment) InspirationVideoSegment.CREATOR.createFromParcel(parcel);
                int i63 = parcel.readInt();
                ArrayList arrayListA0u25 = AnonymousClass001.A0u(i63);
                int iA01 = 0;
                int iA012 = 0;
                while (iA012 < i63) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u25, iA012);
                }
                smartTrimTrimmerBackupData.A01 = ImmutableList.copyOf((Collection) arrayListA0u25);
                int i64 = parcel.readInt();
                ArrayList arrayListA0u26 = AnonymousClass001.A0u(i64);
                while (iA01 < i64) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u26, iA01);
                }
                smartTrimTrimmerBackupData.A02 = ImmutableList.copyOf((Collection) arrayListA0u26);
                parcelable = smartTrimTrimmerBackupData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                InspirationZoomCropParams inspirationZoomCropParams = new InspirationZoomCropParams();
                AbstractC22353AkE.A1T(inspirationZoomCropParams);
                inspirationZoomCropParams.A00 = parcel.readFloat();
                inspirationZoomCropParams.A01 = parcel.readFloat();
                inspirationZoomCropParams.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationZoomCropParams.A09 = C18P.A1T(parcel);
                inspirationZoomCropParams.A0A = ECI.A1Z(parcel);
                inspirationZoomCropParams.A02 = parcel.readFloat();
                inspirationZoomCropParams.A06 = parcel.readInt();
                inspirationZoomCropParams.A07 = parcel.readInt();
                inspirationZoomCropParams.A03 = parcel.readFloat();
                inspirationZoomCropParams.A04 = parcel.readFloat();
                inspirationZoomCropParams.A05 = parcel.readFloat();
                parcelable = inspirationZoomCropParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                LocationPickerResultLocation locationPickerResultLocation = new LocationPickerResultLocation();
                locationPickerResultLocation.A01 = ECI.A0x(parcel, locationPickerResultLocation);
                locationPickerResultLocation.A02 = parcel.readString();
                locationPickerResultLocation.A00 = parcel.readInt();
                locationPickerResultLocation.A03 = parcel.readString();
                parcelable = locationPickerResultLocation;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                C24750yX.A0G(parcel, 0);
                MediaItem mediaItem = new MediaItem();
                Parcelable parcelableA07 = C18O.A07(parcel, MediaData.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0O();
                }
                mediaItem.A00 = (MediaData) parcelableA07;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mimeTypeA00 = mediaItem;
                synchronized (AnonymousClass085.A00) {
                }
                return mimeTypeA00;
            case 86:
                C24750yX.A0G(parcel, 0);
                MediaData mediaData = new MediaData();
                String string = parcel.readString();
                if (string == null) {
                    throw AnonymousClass001.A0R("input id is null");
                }
                mediaData.f3526id = string;
                String string2 = parcel.readString();
                if (string2 == null) {
                    throw AnonymousClass001.A0R("input type is null");
                }
                mediaData.type = PeB.valueOf(string2);
                String string3 = parcel.readString();
                if (string3 == null) {
                    throw AnonymousClass001.A0R("input uri is null");
                }
                mediaData._uri = string3;
                mediaData._thumbnailUri = parcel.readString();
                mediaData._remoteThumbnailPath = parcel.readString();
                mediaData._videoOverlayImageUri = parcel.readString();
                MimeType mimeType = (MimeType) C18O.A07(parcel, MimeType.class);
                if (mimeType == null) {
                    throw AnonymousClass001.A0R("input mimeType is null");
                }
                mediaData.mimeType = mimeType;
                mediaData.sphericalPhotoData = (SphericalPhotoData) C18O.A07(parcel, SphericalPhotoData.class);
                mediaData.sphericalVideoMetadata = (SphericalMetadata) C18O.A07(parcel, SphericalMetadata.class);
                mediaData.orientation = parcel.readInt();
                mediaData.width = parcel.readInt();
                mediaData.height = parcel.readInt();
                mediaData.aspectRatio = parcel.readFloat();
                mediaData.latitude = parcel.readDouble();
                mediaData.longitude = parcel.readDouble();
                mediaData.unifiedStoriesMediaSource = parcel.readString();
                mediaData.creationMediaSource = parcel.readString();
                mediaData.creationMediaEntryPoint = parcel.readString();
                mediaData._hasDepthMap = parcel.readInt();
                mediaData.videoDurationMs = parcel.readLong();
                mediaData.mediaSizeBytes = parcel.readLong();
                String string4 = parcel.readString();
                if (string4 == null) {
                    string4 = "";
                }
                mediaData.displayName = string4;
                mediaData.dateTakenMs = parcel.readLong();
                mediaData.dateAddedSecond = parcel.readLong();
                mediaData.originalMediaData = (OriginalMediaData) C18O.A07(parcel, OriginalMediaData.class);
                mediaData.mediaStoreId = parcel.readLong();
                mediaData.videoDescription = parcel.readString();
                mediaData.photoMakerNote = parcel.readString();
                mediaData.isFavorite = parcel.readInt();
                mediaData.generationModified = parcel.readInt();
                mediaData.metaGalleryMetadata = (MetaGalleryMetadata) C18O.A07(parcel, MetaGalleryMetadata.class);
                mediaData.deviceSerialNumber = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return mediaData;
            case 87:
                C24750yX.A0G(parcel, 0);
                MediaIdKey mediaIdKey = new MediaIdKey();
                mediaIdKey.A01 = parcel.readString();
                mediaIdKey.A00 = parcel.readLong();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return mediaIdKey;
            case 88:
                mimeTypeA00 = AbstractC47167MdX.A00(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                OriginalMediaData originalMediaData = new OriginalMediaData();
                if (ECI.A03(parcel, originalMediaData) == 0) {
                    originalMediaData.A08 = null;
                } else {
                    originalMediaData.A08 = AbstractC50864Ofz.A0b(parcel);
                }
                originalMediaData.A00 = parcel.readInt();
                originalMediaData.A09 = parcel.readString();
                originalMediaData.A06 = parcel.readLong();
                originalMediaData.A07 = parcel.readInt() != 0 ? PeB.values()[parcel.readInt()] : null;
                originalMediaData.A01 = parcel.readInt();
                originalMediaData.A02 = parcel.readInt();
                originalMediaData.A03 = parcel.readInt();
                originalMediaData.A04 = parcel.readInt();
                originalMediaData.A05 = parcel.readInt();
                parcelable = originalMediaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                HorizonMetadata horizonMetadata = new HorizonMetadata();
                if (ECI.A03(parcel, horizonMetadata) == 0) {
                    horizonMetadata.A00 = null;
                } else {
                    horizonMetadata.A00 = parcel.readString();
                }
                horizonMetadata.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                horizonMetadata.A02 = C18P.A0j(parcel);
                parcelable = horizonMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                MetaGalleryMetadata metaGalleryMetadata = new MetaGalleryMetadata();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(metaGalleryMetadata);
                metaGalleryMetadata.A00 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    metaGalleryMetadata.A01 = null;
                } else {
                    metaGalleryMetadata.A01 = (HorizonMetadata) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    metaGalleryMetadata.A02 = null;
                } else {
                    metaGalleryMetadata.A02 = parcel.readString();
                }
                metaGalleryMetadata.A03 = parcel.readString();
                metaGalleryMetadata.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                metaGalleryMetadata.A05 = C18P.A0j(parcel);
                parcelable = metaGalleryMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                FacebookEvent facebookEvent = new FacebookEvent();
                facebookEvent.mEventId = parcel.readLong();
                facebookEvent.mName = parcel.readString();
                facebookEvent.mPicSquare = parcel.readString();
                facebookEvent.mStartTime = parcel.readLong();
                facebookEvent.mEndTime = parcel.readLong();
                facebookProfile = facebookEvent;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                facebookProfile = new FacebookGroup(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                FacebookPhonebookContact facebookPhonebookContact = new FacebookPhonebookContact();
                facebookPhonebookContact.name = parcel.readString();
                facebookPhonebookContact.recordId = parcel.readLong();
                facebookPhonebookContact.isFriend = C18P.A1S(parcel);
                facebookPhonebookContact.userId = parcel.readLong();
                facebookPhonebookContact.phone = parcel.readString();
                facebookPhonebookContact.A01 = C18O.A0p(parcel, String.class);
                facebookPhonebookContact.email = parcel.readString();
                facebookPhonebookContact.A00 = C18O.A0p(parcel, String.class);
                facebookPhonebookContact.ordinal = parcel.readLong();
                facebookPhonebookContact.nativeName = parcel.readString();
                parcelable = facebookPhonebookContact;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                facebookProfile = new FacebookProfile(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                FacebookUser facebookUser = new FacebookUser();
                facebookUser.mUserId = parcel.readLong();
                facebookUser.mFirstName = parcel.readString();
                facebookUser.mLastName = parcel.readString();
                facebookUser.mDisplayName = parcel.readString();
                facebookUser.mImageUrl = parcel.readString();
                facebookUser.mCoverPhoto = (FacebookUserCoverPhoto) C18O.A07(parcel, FacebookUserCoverPhoto.class);
                parcelable = facebookUser;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                FacebookUserCoverPhoto facebookUserCoverPhoto = new FacebookUserCoverPhoto();
                facebookUserCoverPhoto.coverID = parcel.readLong();
                facebookUserCoverPhoto.source = parcel.readString();
                facebookUserCoverPhoto.offsetX = parcel.readFloat();
                facebookUserCoverPhoto.offsetY = parcel.readFloat();
                parcelable = facebookUserCoverPhoto;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                NuxStep nuxStep = new NuxStep();
                nuxStep.name = parcel.readString();
                nuxStep.isCurrent = parcel.readInt();
                parcelable = nuxStep;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                PageTopic pageTopic = new PageTopic();
                pageTopic.f3527id = parcel.readLong();
                pageTopic.displayName = parcel.readString();
                pageTopic.pic = parcel.readString();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                pageTopic.parentIds = arrayListA0t;
                parcel.readList(arrayListA0t, List.class.getClassLoader());
                pageTopic.pageCount = parcel.readInt();
                parcelable = pageTopic;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                facebookProfile = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        ComposedTextBlock composedTextBlock;
        int i = this.f3136$t;
        switch (i) {
            case 0:
                ComposerReshareContext composerReshareContext = new ComposerReshareContext();
                composerReshareContext.A00 = ECI.A0x(parcel, composerReshareContext);
                composerReshareContext.A01 = parcel.readString();
                composerReshareContext.A02 = ECI.A1X(parcel);
                composedTextBlock = composerReshareContext;
                break;
            case 1:
                ComposerSchedulingOptionsData composerSchedulingOptionsData = new ComposerSchedulingOptionsData();
                composerSchedulingOptionsData.A04 = AbstractC93754aD.A1R(ECI.A03(parcel, composerSchedulingOptionsData));
                composerSchedulingOptionsData.A00 = parcel.readInt() != 0 ? PfC.values()[parcel.readInt()] : null;
                int i2 = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                for (int i3 = 0; i3 < i2; i3++) {
                    C18N.A1R(arrayListA0u, parcel.readLong());
                }
                composerSchedulingOptionsData.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
                composerSchedulingOptionsData.A02 = ECJ.A0c(parcel);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i4 = parcel.readInt();
                for (int i5 = 0; i5 < i4; i5++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                composerSchedulingOptionsData.A03 = Collections.unmodifiableSet(hashSetA0x);
                composedTextBlock = composerSchedulingOptionsData;
                break;
            case 2:
                C24750yX.A0G(parcel, 0);
                GraphQLStoryAttachment graphQLStoryAttachment = (GraphQLStoryAttachment) NQ3.A01(parcel);
                ComposerShareableData composerShareableData = (ComposerShareableData) C18O.A07(parcel, ComposerShareableData.class);
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ComposerReshareContext composerReshareContext2 = (ComposerReshareContext) C18O.A07(parcel, ComposerReshareContext.class);
                boolean zA0L = C51T.A0L(parcel);
                boolean zA0L2 = C51T.A0L(parcel);
                boolean zA0L3 = C51T.A0L(parcel);
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                NQ3.A01(parcel);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                ComposerBackgroundGradientColor composerBackgroundGradientColor = (ComposerBackgroundGradientColor) C18O.A07(parcel, ComposerBackgroundGradientColor.class);
                NQ3.A01(parcel);
                ComposerShareParams composerShareParams = new ComposerShareParams(graphQLStoryAttachment, composerBackgroundGradientColor, composerReshareContext2, composerShareableData, string, string2, string5, string6, string7, string4, string3, string8, string9, string10, string11, parcel.readString(), zA0L, zA0L2, zA0L3, C51T.A0L(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                return composerShareParams;
            case 3:
                ComposerShareToChannelsData composerShareToChannelsData = new ComposerShareToChannelsData();
                composerShareToChannelsData.A04 = AnonymousClass001.A1P(ECI.A03(parcel, composerShareToChannelsData), 1);
                composerShareToChannelsData.A05 = C18P.A1T(parcel);
                composerShareToChannelsData.A06 = C18P.A1T(parcel);
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() != 0) {
                    int i6 = parcel.readInt();
                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(i6);
                    for (int i7 = 0; i7 < i6; i7++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u2);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u2);
                }
                composerShareToChannelsData.A00 = immutableListCopyOf;
                composerShareToChannelsData.A02 = C18P.A0j(parcel);
                int i8 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i8);
                for (int i9 = 0; i9 < i8; i9++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u3);
                }
                composerShareToChannelsData.A01 = ImmutableList.copyOf((Collection) arrayListA0u3);
                composerShareToChannelsData.A07 = ECI.A1Z(parcel);
                composerShareToChannelsData.A03 = parcel.readString();
                composedTextBlock = composerShareToChannelsData;
                break;
            case 4:
                ComposerShareToStoryData composerShareToStoryData = new ComposerShareToStoryData();
                composerShareToStoryData.A02 = AbstractC50865Og0.A1Y(parcel, composerShareToStoryData);
                composerShareToStoryData.A00 = parcel.readString();
                composerShareToStoryData.A01 = parcel.readString();
                composedTextBlock = composerShareToStoryData;
                break;
            case 5:
                ComposerShareableData composerShareableData2 = new ComposerShareableData();
                composerShareableData2.A00 = ECI.A03(parcel, composerShareableData2) != 0 ? parcel.readString() : null;
                composerShareableData2.A01 = C18P.A0j(parcel);
                composerShareableData2.A02 = parcel.readString();
                composedTextBlock = composerShareableData2;
                break;
            case 6:
                ComposerStoryAbTestData composerStoryAbTestData = new ComposerStoryAbTestData();
                int iA03 = ECI.A03(parcel, composerStoryAbTestData);
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(iA03);
                for (int i10 = 0; i10 < iA03; i10++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u4);
                }
                composerStoryAbTestData.A00 = ImmutableList.copyOf((Collection) arrayListA0u4);
                ImmutableList immutableListCopyOf2 = null;
                if (parcel.readInt() == 0) {
                    composerStoryAbTestData.A01 = null;
                } else {
                    composerStoryAbTestData.A01 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                }
                if (parcel.readInt() != 0) {
                    int i11 = parcel.readInt();
                    ArrayList arrayListA0u5 = AnonymousClass001.A0u(i11);
                    int iA02 = 0;
                    while (iA02 < i11) {
                        iA02 = ECI.A02(parcel, CoverPhotoSelectionResultDataModel.CREATOR, arrayListA0u5, iA02);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u5);
                }
                composerStoryAbTestData.A02 = immutableListCopyOf2;
                composerStoryAbTestData.A03 = parcel.readString();
                composerStoryAbTestData.A04 = AbstractC165627oS.A1V(parcel.readInt());
                composedTextBlock = composerStoryAbTestData;
                break;
            case 7:
                ComposerTaggedUser composerTaggedUser = new ComposerTaggedUser();
                AbstractC22353AkE.A1T(composerTaggedUser);
                composerTaggedUser.A00 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    composerTaggedUser.A02 = null;
                } else {
                    composerTaggedUser.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerTaggedUser.A01 = null;
                } else {
                    composerTaggedUser.A01 = Boolean.valueOf(ECI.A1X(parcel));
                }
                composerTaggedUser.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerTaggedUser.A04 = C18P.A0j(parcel);
                composedTextBlock = composerTaggedUser;
                break;
            case 8:
                ComposerTargetData composerTargetData = new ComposerTargetData();
                composerTargetData.A08 = AnonymousClass001.A1P(ECI.A03(parcel, composerTargetData), 1);
                composerTargetData.A09 = C18P.A1T(parcel);
                composerTargetData.A00 = parcel.readLong();
                composerTargetData.A0A = ECI.A1Y(parcel);
                composerTargetData.A04 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerTargetData.A01 = null;
                } else {
                    composerTargetData.A01 = Ph6.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    composerTargetData.A02 = null;
                } else {
                    composerTargetData.A02 = (C45598Lgf) NQ3.A01(parcel);
                }
                composerTargetData.A05 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerTargetData.A06 = null;
                } else {
                    composerTargetData.A06 = parcel.readString();
                }
                composerTargetData.A03 = parcel.readInt() != 0 ? PhJ.values()[parcel.readInt()] : null;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i12 = parcel.readInt();
                for (int i13 = 0; i13 < i12; i13++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                composerTargetData.A07 = Collections.unmodifiableSet(hashSetA0x2);
                composedTextBlock = composerTargetData;
                break;
            case 9:
                ComposerTextData composerTextData = new ComposerTextData();
                int iA032 = ECI.A03(parcel, composerTextData);
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(iA032);
                int iA022 = 0;
                while (iA022 < iA032) {
                    iA022 = ECI.A02(parcel, ComposedTextBlock.CREATOR, arrayListA0u6, iA022);
                }
                composerTextData.A00 = ImmutableList.copyOf((Collection) arrayListA0u6);
                composedTextBlock = composerTextData;
                break;
            case 10:
                ComposerThreedInfo composerThreedInfo = new ComposerThreedInfo();
                if (ECI.A03(parcel, composerThreedInfo) == 0) {
                    composerThreedInfo.A00 = null;
                } else {
                    composerThreedInfo.A00 = EnumC52232Pgv.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    composerThreedInfo.A01 = null;
                } else {
                    composerThreedInfo.A01 = (GraphQLObjectWithAsset3D) NQ3.A01(parcel);
                }
                composerThreedInfo.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerThreedInfo.A0B = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerThreedInfo.A03 = null;
                } else {
                    composerThreedInfo.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerThreedInfo.A04 = null;
                } else {
                    composerThreedInfo.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerThreedInfo.A05 = null;
                } else {
                    composerThreedInfo.A05 = parcel.readString();
                }
                composerThreedInfo.A0C = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    composerThreedInfo.A06 = null;
                } else {
                    composerThreedInfo.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerThreedInfo.A07 = null;
                } else {
                    composerThreedInfo.A07 = parcel.readString();
                }
                composerThreedInfo.A02 = parcel.readInt() != 0 ? AbstractC50866Og1.A0T(parcel) : null;
                composerThreedInfo.A08 = C18P.A0j(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i14 = parcel.readInt();
                for (int i15 = 0; i15 < i14; i15++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                composerThreedInfo.A09 = Collections.unmodifiableSet(hashSetA0x3);
                composedTextBlock = composerThreedInfo;
                break;
            case 11:
                ComposerUnifiedTagAndCollaborateData composerUnifiedTagAndCollaborateData = new ComposerUnifiedTagAndCollaborateData();
                ClassLoader classLoaderA0Q = C18O.A0Q(composerUnifiedTagAndCollaborateData);
                int i16 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i16);
                int iA01 = 0;
                for (int i17 = 0; i17 < i16; i17++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u7);
                }
                composerUnifiedTagAndCollaborateData.A00 = ImmutableList.copyOf((Collection) arrayListA0u7);
                composerUnifiedTagAndCollaborateData.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerUnifiedTagAndCollaborateData.A04 = ECI.A1Y(parcel);
                composerUnifiedTagAndCollaborateData.A02 = ECJ.A0h(parcel);
                int i18 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i18);
                while (iA01 < i18) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u8, iA01);
                }
                composerUnifiedTagAndCollaborateData.A01 = ImmutableList.copyOf((Collection) arrayListA0u8);
                composedTextBlock = composerUnifiedTagAndCollaborateData;
                break;
            case 12:
                ComposerVideoLinkingData composerVideoLinkingData = new ComposerVideoLinkingData();
                composerVideoLinkingData.A00 = ECI.A0x(parcel, composerVideoLinkingData);
                composerVideoLinkingData.A03 = ECI.A1X(parcel);
                composerVideoLinkingData.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerVideoLinkingData.A02 = C18P.A0j(parcel);
                composedTextBlock = composerVideoLinkingData;
                break;
            case 13:
                ComposerVideoListData composerVideoListData = new ComposerVideoListData();
                composerVideoListData.A00 = ECI.A0x(parcel, composerVideoListData);
                composerVideoListData.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerVideoListData.A02 = C18P.A0j(parcel);
                composedTextBlock = composerVideoListData;
                break;
            case 14:
                ComposerVideoMeetupPostData composerVideoMeetupPostData = new ComposerVideoMeetupPostData();
                composerVideoMeetupPostData.A00 = ECI.A03(parcel, composerVideoMeetupPostData) != 0 ? parcel.readString() : null;
                composerVideoMeetupPostData.A01 = C18P.A0j(parcel);
                composerVideoMeetupPostData.A02 = ECI.A1X(parcel);
                composedTextBlock = composerVideoMeetupPostData;
                break;
            case 15:
                ComposerVideoPollData composerVideoPollData = new ComposerVideoPollData();
                ImmutableMap immutableMapCopyOf = null;
                if (ECI.A03(parcel, composerVideoPollData) == 0) {
                    composerVideoPollData.A01 = null;
                } else {
                    composerVideoPollData.A01 = Boolean.valueOf(ECI.A1X(parcel));
                }
                if (parcel.readInt() != 0) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    int i19 = parcel.readInt();
                    for (int i20 = 0; i20 < i19; i20++) {
                        AbstractC50866Og1.A16(parcel, mapA0w);
                    }
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
                }
                composerVideoPollData.A00 = immutableMapCopyOf;
                composerVideoPollData.A02 = C18P.A0j(parcel);
                composedTextBlock = composerVideoPollData;
                break;
            case 16:
                CrossUniverseSingleInstagramData crossUniverseSingleInstagramData = new CrossUniverseSingleInstagramData();
                crossUniverseSingleInstagramData.A01 = AbstractC50865Og0.A1Y(parcel, crossUniverseSingleInstagramData);
                crossUniverseSingleInstagramData.A00 = ECJ.A0h(parcel);
                composedTextBlock = crossUniverseSingleInstagramData;
                break;
            case 17:
                DateStickerOverlay dateStickerOverlay = new DateStickerOverlay();
                dateStickerOverlay.A06 = ECI.A0x(parcel, dateStickerOverlay);
                dateStickerOverlay.A07 = parcel.readString();
                dateStickerOverlay.A08 = parcel.readString();
                dateStickerOverlay.A00 = parcel.readDouble();
                dateStickerOverlay.A01 = parcel.readDouble();
                dateStickerOverlay.A05 = AbstractC93744aC.A0W(parcel);
                dateStickerOverlay.A02 = parcel.readDouble();
                dateStickerOverlay.A03 = parcel.readDouble();
                dateStickerOverlay.A04 = parcel.readDouble();
                composedTextBlock = dateStickerOverlay;
                break;
            case 18:
                DefaultPrivacySurveyData defaultPrivacySurveyData = new DefaultPrivacySurveyData();
                defaultPrivacySurveyData.A00 = AnonymousClass001.A1P(ECI.A03(parcel, defaultPrivacySurveyData), 1);
                defaultPrivacySurveyData.A01 = ECI.A1Z(parcel);
                composedTextBlock = defaultPrivacySurveyData;
                break;
            case 19:
                EventsCrossPostData eventsCrossPostData = new EventsCrossPostData();
                eventsCrossPostData.A00 = AbstractC50865Og0.A1Y(parcel, eventsCrossPostData);
                composedTextBlock = eventsCrossPostData;
                break;
            case 20:
                EventsShareMetadataParam eventsShareMetadataParam = new EventsShareMetadataParam();
                eventsShareMetadataParam.A00 = ECI.A0x(parcel, eventsShareMetadataParam);
                eventsShareMetadataParam.A01 = parcel.readString();
                eventsShareMetadataParam.A02 = parcel.readString();
                eventsShareMetadataParam.A03 = parcel.readString();
                eventsShareMetadataParam.A04 = parcel.readString();
                composedTextBlock = eventsShareMetadataParam;
                break;
            case 21:
                EventsTagData eventsTagData = new EventsTagData();
                if (ECI.A03(parcel, eventsTagData) == 0) {
                    eventsTagData.A02 = null;
                } else {
                    eventsTagData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsTagData.A03 = null;
                } else {
                    eventsTagData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    eventsTagData.A04 = null;
                } else {
                    eventsTagData.A04 = parcel.readString();
                }
                eventsTagData.A00 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1X(parcel)) : null;
                eventsTagData.A01 = ECJ.A0c(parcel);
                composedTextBlock = eventsTagData;
                break;
            case 22:
                ExternalSongOverlayInfo externalSongOverlayInfo = new ExternalSongOverlayInfo();
                AbstractC22353AkE.A1T(externalSongOverlayInfo);
                externalSongOverlayInfo.A05 = ECJ.A0h(parcel);
                externalSongOverlayInfo.A00 = parcel.readFloat();
                externalSongOverlayInfo.A01 = parcel.readFloat();
                externalSongOverlayInfo.A02 = parcel.readFloat();
                externalSongOverlayInfo.A03 = parcel.readFloat();
                externalSongOverlayInfo.A04 = parcel.readFloat();
                externalSongOverlayInfo.A06 = parcel.readString();
                externalSongOverlayInfo.A07 = parcel.readString();
                composedTextBlock = externalSongOverlayInfo;
                break;
            case 23:
                FbShortsGroupModel fbShortsGroupModel = new FbShortsGroupModel();
                fbShortsGroupModel.A00 = ECI.A0x(parcel, fbShortsGroupModel);
                fbShortsGroupModel.A01 = parcel.readString();
                fbShortsGroupModel.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                fbShortsGroupModel.A06 = C18P.A1T(parcel);
                fbShortsGroupModel.A07 = C18P.A1T(parcel);
                fbShortsGroupModel.A08 = ECI.A1Z(parcel);
                fbShortsGroupModel.A02 = parcel.readString();
                fbShortsGroupModel.A03 = parcel.readString();
                fbShortsGroupModel.A04 = parcel.readString();
                composedTextBlock = fbShortsGroupModel;
                break;
            case 24:
                FbShortsPublishPostData fbShortsPublishPostData = new FbShortsPublishPostData();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(fbShortsPublishPostData);
                fbShortsPublishPostData.A0V = AnonymousClass001.A1P(parcel.readInt(), 1);
                fbShortsPublishPostData.A07 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A00 = null;
                } else {
                    fbShortsPublishPostData.A00 = (CoverPhotoSelectionResultDataModel) CoverPhotoSelectionResultDataModel.CREATOR.createFromParcel(parcel);
                }
                int i21 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i21);
                int iA023 = 0;
                while (iA023 < i21) {
                    iA023 = ECI.A02(parcel, CoverPhotoSelectionResultDataModel.CREATOR, arrayListA0u9, iA023);
                }
                fbShortsPublishPostData.A08 = ImmutableList.copyOf((Collection) arrayListA0u9);
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0K = null;
                } else {
                    fbShortsPublishPostData.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0F = null;
                } else {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int i22 = parcel.readInt();
                    for (int i23 = 0; i23 < i22; i23++) {
                        AbstractC50866Og1.A16(parcel, mapA0w2);
                    }
                    fbShortsPublishPostData.A0F = ImmutableMap.copyOf((Map) mapA0w2);
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A09 = null;
                } else {
                    int i24 = parcel.readInt();
                    ArrayList arrayListA0u10 = AnonymousClass001.A0u(i24);
                    for (int i25 = 0; i25 < i24; i25++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u10);
                    }
                    fbShortsPublishPostData.A09 = ImmutableList.copyOf((Collection) arrayListA0u10);
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0G = null;
                } else {
                    fbShortsPublishPostData.A0G = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0L = null;
                } else {
                    fbShortsPublishPostData.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0M = null;
                } else {
                    fbShortsPublishPostData.A0M = parcel.readString();
                }
                fbShortsPublishPostData.A0W = C18P.A1T(parcel);
                fbShortsPublishPostData.A0X = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0H = null;
                } else {
                    fbShortsPublishPostData.A0H = Boolean.valueOf(C18P.A1T(parcel));
                }
                fbShortsPublishPostData.A0Y = C18P.A1T(parcel);
                fbShortsPublishPostData.A0Z = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0I = null;
                } else {
                    fbShortsPublishPostData.A0I = Boolean.valueOf(C18P.A1T(parcel));
                }
                fbShortsPublishPostData.A0a = C18P.A1T(parcel);
                fbShortsPublishPostData.A0b = C18P.A1T(parcel);
                fbShortsPublishPostData.A0c = C18P.A1T(parcel);
                fbShortsPublishPostData.A0d = C18P.A1T(parcel);
                fbShortsPublishPostData.A0N = parcel.readString();
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A03 = null;
                } else {
                    fbShortsPublishPostData.A03 = (MetaGalleryMediaPublishingData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0O = null;
                } else {
                    fbShortsPublishPostData.A0O = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A04 = null;
                } else {
                    fbShortsPublishPostData.A04 = Pe6.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A05 = null;
                } else {
                    fbShortsPublishPostData.A05 = EnumC52161Pdo.values()[parcel.readInt()];
                }
                int i26 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i26);
                for (int i27 = 0; i27 < i26; i27++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u11);
                }
                fbShortsPublishPostData.A0A = ImmutableList.copyOf((Collection) arrayListA0u11);
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0P = null;
                } else {
                    fbShortsPublishPostData.A0P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A06 = null;
                } else {
                    fbShortsPublishPostData.A06 = PfC.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A02 = null;
                } else {
                    fbShortsPublishPostData.A02 = Pe5.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0J = null;
                } else {
                    fbShortsPublishPostData.A0J = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A01 = null;
                } else {
                    fbShortsPublishPostData.A01 = (C45584LgO) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0Q = null;
                } else {
                    fbShortsPublishPostData.A0Q = parcel.readString();
                }
                fbShortsPublishPostData.A0e = ECI.A1Y(parcel);
                int i28 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i28);
                for (int i29 = 0; i29 < i28; i29++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u12);
                }
                fbShortsPublishPostData.A0B = ImmutableList.copyOf((Collection) arrayListA0u12);
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0R = null;
                } else {
                    fbShortsPublishPostData.A0R = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0C = null;
                } else {
                    int i30 = parcel.readInt();
                    ArrayList arrayListA0u13 = AnonymousClass001.A0u(i30);
                    int iA024 = 0;
                    while (iA024 < i30) {
                        iA024 = ECI.A02(parcel, FbShareSheetSubTopicModel.CREATOR, arrayListA0u13, iA024);
                    }
                    fbShortsPublishPostData.A0C = ImmutableList.copyOf((Collection) arrayListA0u13);
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0D = null;
                } else {
                    int i31 = parcel.readInt();
                    ArrayList arrayListA0u14 = AnonymousClass001.A0u(i31);
                    for (int i32 = 0; i32 < i31; i32++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u14);
                    }
                    fbShortsPublishPostData.A0D = ImmutableList.copyOf((Collection) arrayListA0u14);
                }
                if (parcel.readInt() == 0) {
                    fbShortsPublishPostData.A0E = null;
                } else {
                    int i33 = parcel.readInt();
                    ArrayList arrayListA0u15 = AnonymousClass001.A0u(i33);
                    for (int i34 = 0; i34 < i33; i34++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u15);
                    }
                    fbShortsPublishPostData.A0E = ImmutableList.copyOf((Collection) arrayListA0u15);
                }
                fbShortsPublishPostData.A0S = parcel.readInt() != 0 ? parcel.readString() : null;
                fbShortsPublishPostData.A0T = C18P.A0j(parcel);
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i35 = parcel.readInt();
                for (int i36 = 0; i36 < i35; i36++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                fbShortsPublishPostData.A0U = Collections.unmodifiableSet(hashSetA0x4);
                composedTextBlock = fbShortsPublishPostData;
                break;
            case 25:
                GoodwillProductSystem goodwillProductSystem = new GoodwillProductSystem();
                goodwillProductSystem.A00 = ECI.A0x(parcel, goodwillProductSystem);
                goodwillProductSystem.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                goodwillProductSystem.A02 = C18P.A0j(parcel);
                composedTextBlock = goodwillProductSystem;
                break;
            case 26:
                GoodwillVideo goodwillVideo = new GoodwillVideo();
                goodwillVideo.A01 = ECI.A0x(parcel, goodwillVideo);
                goodwillVideo.A02 = ECJ.A0h(parcel);
                int i37 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i37);
                int iA025 = 0;
                while (iA025 < i37) {
                    iA025 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u16, iA025);
                }
                goodwillVideo.A00 = ImmutableList.copyOf((Collection) arrayListA0u16);
                composedTextBlock = goodwillVideo;
                break;
            case 27:
                InlineMediaPickerState inlineMediaPickerState = new InlineMediaPickerState();
                inlineMediaPickerState.A04 = ECI.A0x(parcel, inlineMediaPickerState);
                inlineMediaPickerState.A05 = parcel.readString();
                int i38 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i38);
                int iA026 = 0;
                for (int i39 = 0; i39 < i38; i39++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u17);
                }
                inlineMediaPickerState.A02 = ImmutableList.copyOf((Collection) arrayListA0u17);
                inlineMediaPickerState.A00 = parcel.readInt();
                inlineMediaPickerState.A01 = parcel.readInt();
                int i40 = parcel.readInt();
                ArrayList arrayListA0u18 = AnonymousClass001.A0u(i40);
                while (iA026 < i40) {
                    iA026 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u18, iA026);
                }
                inlineMediaPickerState.A03 = ImmutableList.copyOf((Collection) arrayListA0u18);
                composedTextBlock = inlineMediaPickerState;
                break;
            case 28:
                InlineSproutsMetadata inlineSproutsMetadata = new InlineSproutsMetadata();
                if (ECI.A03(parcel, inlineSproutsMetadata) == 0) {
                    inlineSproutsMetadata.A02 = null;
                } else {
                    inlineSproutsMetadata.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inlineSproutsMetadata.A01 = null;
                } else {
                    inlineSproutsMetadata.A01 = AbstractC93744aC.A0W(parcel);
                }
                inlineSproutsMetadata.A00 = parcel.readInt() != 0 ? SY2.values()[parcel.readInt()] : null;
                composedTextBlock = inlineSproutsMetadata;
                break;
            case 29:
                InlineSproutsSurfaceInfo inlineSproutsSurfaceInfo = new InlineSproutsSurfaceInfo();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(inlineSproutsSurfaceInfo);
                int i41 = parcel.readInt();
                ArrayList arrayListA0u19 = AnonymousClass001.A0u(i41);
                for (int i42 = 0; i42 < i41; i42++) {
                    arrayListA0u19.add(PhU.values()[parcel.readInt()]);
                }
                inlineSproutsSurfaceInfo.A00 = ImmutableList.copyOf((Collection) arrayListA0u19);
                HashMap mapA0w3 = AnonymousClass001.A0w();
                int i43 = parcel.readInt();
                for (int i44 = 0; i44 < i43; i44++) {
                    mapA0w3.put(PhU.values()[parcel.readInt()], parcel.readParcelable(classLoaderA0Q3));
                }
                inlineSproutsSurfaceInfo.A02 = ImmutableMap.copyOf((Map) mapA0w3);
                inlineSproutsSurfaceInfo.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                HashMap mapA0w4 = AnonymousClass001.A0w();
                int i45 = parcel.readInt();
                for (int i46 = 0; i46 < i45; i46++) {
                    mapA0w4.put(PhU.values()[parcel.readInt()], parcel.readParcelable(classLoaderA0Q3));
                }
                inlineSproutsSurfaceInfo.A03 = ImmutableMap.copyOf((Map) mapA0w4);
                inlineSproutsSurfaceInfo.A05 = C18P.A0j(parcel);
                int i47 = parcel.readInt();
                ArrayList arrayListA0u20 = AnonymousClass001.A0u(i47);
                for (int i48 = 0; i48 < i47; i48++) {
                    arrayListA0u20.add(PhU.values()[parcel.readInt()]);
                }
                inlineSproutsSurfaceInfo.A01 = ImmutableList.copyOf((Collection) arrayListA0u20);
                composedTextBlock = inlineSproutsSurfaceInfo;
                break;
            case 30:
                InteractiveOverlayStickerData interactiveOverlayStickerData = new InteractiveOverlayStickerData();
                interactiveOverlayStickerData.A05 = ECI.A0x(parcel, interactiveOverlayStickerData);
                interactiveOverlayStickerData.A06 = ECI.A1X(parcel);
                interactiveOverlayStickerData.A00 = parcel.readInt();
                interactiveOverlayStickerData.A01 = parcel.readInt();
                interactiveOverlayStickerData.A02 = parcel.readInt();
                interactiveOverlayStickerData.A03 = parcel.readInt();
                interactiveOverlayStickerData.A04 = parcel.readInt();
                composedTextBlock = interactiveOverlayStickerData;
                break;
            case 31:
                LifeEventAttachmentData lifeEventAttachmentData = new LifeEventAttachmentData();
                if (ECI.A03(parcel, lifeEventAttachmentData) == 0) {
                    lifeEventAttachmentData.A05 = null;
                } else {
                    lifeEventAttachmentData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    lifeEventAttachmentData.A01 = null;
                } else {
                    lifeEventAttachmentData.A01 = (Date) Date.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    lifeEventAttachmentData.A06 = null;
                } else {
                    lifeEventAttachmentData.A06 = parcel.readString();
                }
                lifeEventAttachmentData.A0F = AnonymousClass001.A1P(parcel.readInt(), 1);
                lifeEventAttachmentData.A0G = C18P.A1T(parcel);
                lifeEventAttachmentData.A07 = parcel.readString();
                lifeEventAttachmentData.A0H = C18P.A1T(parcel);
                lifeEventAttachmentData.A0I = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    lifeEventAttachmentData.A08 = null;
                } else {
                    lifeEventAttachmentData.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    lifeEventAttachmentData.A09 = null;
                } else {
                    lifeEventAttachmentData.A09 = parcel.readString();
                }
                lifeEventAttachmentData.A0A = parcel.readString();
                if (parcel.readInt() == 0) {
                    lifeEventAttachmentData.A00 = null;
                } else {
                    lifeEventAttachmentData.A00 = EnumC52234Pgx.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    lifeEventAttachmentData.A0B = null;
                } else {
                    lifeEventAttachmentData.A0B = parcel.readString();
                }
                int i49 = parcel.readInt();
                ArrayList arrayListA0u21 = AnonymousClass001.A0u(i49);
                for (int i50 = 0; i50 < i49; i50++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u21);
                }
                lifeEventAttachmentData.A03 = ImmutableList.copyOf((Collection) arrayListA0u21);
                int i51 = parcel.readInt();
                ArrayList arrayListA0u22 = AnonymousClass001.A0u(i51);
                for (int i52 = 0; i52 < i51; i52++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u22);
                }
                lifeEventAttachmentData.A04 = ImmutableList.copyOf((Collection) arrayListA0u22);
                if (parcel.readInt() == 0) {
                    lifeEventAttachmentData.A0C = null;
                } else {
                    lifeEventAttachmentData.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    lifeEventAttachmentData.A0D = null;
                } else {
                    lifeEventAttachmentData.A0D = parcel.readString();
                }
                lifeEventAttachmentData.A0J = C18P.A1T(parcel);
                lifeEventAttachmentData.A0K = ECI.A1Y(parcel);
                lifeEventAttachmentData.A02 = parcel.readInt() != 0 ? (Date) Date.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i53 = parcel.readInt();
                for (int i54 = 0; i54 < i53; i54++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                lifeEventAttachmentData.A0E = Collections.unmodifiableSet(hashSetA0x5);
                composedTextBlock = lifeEventAttachmentData;
                break;
            case 32:
                MarketingMessagesTopic marketingMessagesTopic = new MarketingMessagesTopic();
                if (ECI.A03(parcel, marketingMessagesTopic) == 0) {
                    marketingMessagesTopic.A00 = null;
                } else {
                    marketingMessagesTopic.A00 = EnumC39958Ixf.values()[parcel.readInt()];
                }
                marketingMessagesTopic.A03 = ECI.A1X(parcel);
                marketingMessagesTopic.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                marketingMessagesTopic.A02 = C18P.A0j(parcel);
                composedTextBlock = marketingMessagesTopic;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MediaPickerSurveyData mediaPickerSurveyData = new MediaPickerSurveyData();
                mediaPickerSurveyData.A01 = AbstractC50865Og0.A1Y(parcel, mediaPickerSurveyData);
                mediaPickerSurveyData.A00 = parcel.readLong();
                composedTextBlock = mediaPickerSurveyData;
                break;
            case 34:
                MetaGalleryMediaPublishingData metaGalleryMediaPublishingData = new MetaGalleryMediaPublishingData();
                int iA033 = ECI.A03(parcel, metaGalleryMediaPublishingData);
                ArrayList arrayListA0u23 = AnonymousClass001.A0u(iA033);
                for (int i55 = 0; i55 < iA033; i55++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u23);
                }
                metaGalleryMediaPublishingData.A00 = ImmutableList.copyOf((Collection) arrayListA0u23);
                metaGalleryMediaPublishingData.A02 = parcel.readString();
                int i56 = parcel.readInt();
                ArrayList arrayListA0u24 = AnonymousClass001.A0u(i56);
                for (int i57 = 0; i57 < i56; i57++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u24);
                }
                metaGalleryMediaPublishingData.A01 = ImmutableList.copyOf((Collection) arrayListA0u24);
                metaGalleryMediaPublishingData.A03 = ECJ.A0h(parcel);
                composedTextBlock = metaGalleryMediaPublishingData;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                MinutiaeTag minutiaeTag = new MinutiaeTag();
                minutiaeTag.A06 = AbstractC50865Og0.A1Y(parcel, minutiaeTag);
                if (parcel.readInt() == 0) {
                    minutiaeTag.A00 = null;
                } else {
                    minutiaeTag.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    minutiaeTag.A01 = null;
                } else {
                    minutiaeTag.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    minutiaeTag.A02 = null;
                } else {
                    minutiaeTag.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    minutiaeTag.A03 = null;
                } else {
                    minutiaeTag.A03 = parcel.readString();
                }
                minutiaeTag.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                minutiaeTag.A05 = C18P.A0j(parcel);
                composedTextBlock = minutiaeTag;
                break;
            case 36:
                MusicStickerEligibility musicStickerEligibility = new MusicStickerEligibility();
                musicStickerEligibility.A00 = AnonymousClass001.A1P(ECI.A03(parcel, musicStickerEligibility), 1);
                musicStickerEligibility.A01 = ECI.A1Z(parcel);
                composedTextBlock = musicStickerEligibility;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                NewsFeedShareAnalyticsData newsFeedShareAnalyticsData = new NewsFeedShareAnalyticsData();
                if (ECI.A03(parcel, newsFeedShareAnalyticsData) == 0) {
                    newsFeedShareAnalyticsData.A01 = null;
                } else {
                    newsFeedShareAnalyticsData.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    newsFeedShareAnalyticsData.A02 = null;
                } else {
                    newsFeedShareAnalyticsData.A02 = parcel.readString();
                }
                newsFeedShareAnalyticsData.A00 = parcel.readInt() != 0 ? PhJ.values()[parcel.readInt()] : null;
                composedTextBlock = newsFeedShareAnalyticsData;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                PagesComposerMigrationConfig pagesComposerMigrationConfig = new PagesComposerMigrationConfig();
                pagesComposerMigrationConfig.A00 = AnonymousClass001.A1P(ECI.A03(parcel, pagesComposerMigrationConfig), 1);
                pagesComposerMigrationConfig.A01 = C18P.A1T(parcel);
                pagesComposerMigrationConfig.A02 = C18P.A1T(parcel);
                pagesComposerMigrationConfig.A03 = C18P.A1T(parcel);
                pagesComposerMigrationConfig.A04 = C18P.A1T(parcel);
                pagesComposerMigrationConfig.A05 = ECI.A1Z(parcel);
                composedTextBlock = pagesComposerMigrationConfig;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                PlatformConfiguration platformConfiguration = new PlatformConfiguration();
                if (ECI.A03(parcel, platformConfiguration) == 0) {
                    platformConfiguration.A00 = null;
                } else {
                    platformConfiguration.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    platformConfiguration.A01 = null;
                } else {
                    platformConfiguration.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    platformConfiguration.A02 = null;
                } else {
                    platformConfiguration.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    platformConfiguration.A03 = null;
                } else {
                    platformConfiguration.A03 = parcel.readString();
                }
                platformConfiguration.A06 = ECI.A1X(parcel);
                platformConfiguration.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                platformConfiguration.A05 = C18P.A0j(parcel);
                composedTextBlock = platformConfiguration;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                RMSFeaturesModel rMSFeaturesModel = new RMSFeaturesModel();
                rMSFeaturesModel.A00 = ECI.A03(parcel, rMSFeaturesModel) != 0 ? Ph8.values()[parcel.readInt()] : null;
                rMSFeaturesModel.A01 = C18P.A0j(parcel);
                composedTextBlock = rMSFeaturesModel;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                RMSRecommendationLoggingData rMSRecommendationLoggingData = new RMSRecommendationLoggingData();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(rMSRecommendationLoggingData);
                ImmutableList immutableListCopyOf3 = null;
                if (parcel.readInt() == 0) {
                    rMSRecommendationLoggingData.A01 = null;
                } else {
                    rMSRecommendationLoggingData.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    rMSRecommendationLoggingData.A02 = null;
                } else {
                    rMSRecommendationLoggingData.A02 = parcel.readString();
                }
                if (parcel.readInt() != 0) {
                    int i58 = parcel.readInt();
                    ArrayList arrayListA0u25 = AnonymousClass001.A0u(i58);
                    int iA012 = 0;
                    while (iA012 < i58) {
                        iA012 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u25, iA012);
                    }
                    immutableListCopyOf3 = ImmutableList.copyOf((Collection) arrayListA0u25);
                }
                rMSRecommendationLoggingData.A00 = immutableListCopyOf3;
                composedTextBlock = rMSRecommendationLoggingData;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ReshareGroupData reshareGroupData = new ReshareGroupData();
                if (ECI.A03(parcel, reshareGroupData) == 0) {
                    reshareGroupData.A00 = null;
                } else {
                    reshareGroupData.A00 = parcel.readString();
                }
                reshareGroupData.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                reshareGroupData.A02 = C18P.A0j(parcel);
                composedTextBlock = reshareGroupData;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                StoryCrossPostSetting storyCrossPostSetting = new StoryCrossPostSetting();
                storyCrossPostSetting.A00 = ECI.A0x(parcel, storyCrossPostSetting);
                storyCrossPostSetting.A01 = parcel.readString();
                storyCrossPostSetting.A02 = AnonymousClass001.A1P(parcel.readInt(), 1);
                storyCrossPostSetting.A03 = ECI.A1Z(parcel);
                composedTextBlock = storyCrossPostSetting;
                break;
            case 44:
                StoryCrossPostingToInstagramModel storyCrossPostingToInstagramModel = new StoryCrossPostingToInstagramModel();
                storyCrossPostingToInstagramModel.A01 = AnonymousClass001.A1P(ECI.A03(parcel, storyCrossPostingToInstagramModel), 1);
                storyCrossPostingToInstagramModel.A02 = C18P.A1T(parcel);
                storyCrossPostingToInstagramModel.A03 = C18P.A1T(parcel);
                storyCrossPostingToInstagramModel.A04 = C18P.A1T(parcel);
                storyCrossPostingToInstagramModel.A05 = ECI.A1Z(parcel);
                storyCrossPostingToInstagramModel.A00 = ECJ.A0h(parcel);
                composedTextBlock = storyCrossPostingToInstagramModel;
                break;
            case 45:
                ThrowbackCameraRollMediaInfo throwbackCameraRollMediaInfo = new ThrowbackCameraRollMediaInfo();
                throwbackCameraRollMediaInfo.A00 = ECI.A03(parcel, throwbackCameraRollMediaInfo);
                throwbackCameraRollMediaInfo.A02 = parcel.readString();
                throwbackCameraRollMediaInfo.A01 = parcel.readInt();
                throwbackCameraRollMediaInfo.A03 = parcel.readString();
                throwbackCameraRollMediaInfo.A04 = parcel.readString();
                throwbackCameraRollMediaInfo.A05 = parcel.readString();
                composedTextBlock = throwbackCameraRollMediaInfo;
                break;
            case 46:
                ThrowbackCard throwbackCard = new ThrowbackCard();
                if (ECI.A03(parcel, throwbackCard) == 0) {
                    throwbackCard.A02 = null;
                } else {
                    throwbackCard.A02 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    throwbackCard.A03 = null;
                } else {
                    throwbackCard.A03 = parcel.readString();
                }
                int i59 = parcel.readInt();
                ArrayList arrayListA0u26 = AnonymousClass001.A0u(i59);
                int iA027 = 0;
                while (iA027 < i59) {
                    iA027 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u26, iA027);
                }
                throwbackCard.A00 = ImmutableList.copyOf((Collection) arrayListA0u26);
                int i60 = parcel.readInt();
                ArrayList arrayListA0u27 = AnonymousClass001.A0u(i60);
                for (int i61 = 0; i61 < i60; i61++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u27);
                }
                throwbackCard.A01 = ImmutableList.copyOf((Collection) arrayListA0u27);
                if (parcel.readInt() == 0) {
                    throwbackCard.A04 = null;
                } else {
                    throwbackCard.A04 = parcel.readString();
                }
                throwbackCard.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                throwbackCard.A06 = parcel.readString();
                throwbackCard.A07 = C18P.A0j(parcel);
                composedTextBlock = throwbackCard;
                break;
            case 47:
                WorkDraftForData workDraftForData = new WorkDraftForData();
                AbstractC22353AkE.A1T(workDraftForData);
                workDraftForData.A00 = ECJ.A0h(parcel);
                composedTextBlock = workDraftForData;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ComposedEntityRange composedEntityRange = new ComposedEntityRange();
                if (ECI.A03(parcel, composedEntityRange) == 0) {
                    composedEntityRange.A03 = null;
                } else {
                    composedEntityRange.A03 = (GraphQLEntity) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    composedEntityRange.A04 = null;
                } else {
                    composedEntityRange.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composedEntityRange.A05 = null;
                } else {
                    composedEntityRange.A05 = parcel.readString();
                }
                composedEntityRange.A02 = parcel.readInt() != 0 ? PgL.values()[parcel.readInt()] : null;
                composedEntityRange.A00 = parcel.readInt();
                composedEntityRange.A01 = parcel.readInt();
                composedTextBlock = composedEntityRange;
                break;
            case 49:
                ComposedTextBlock composedTextBlock2 = new ComposedTextBlock();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(composedTextBlock2);
                composedTextBlock2.A01 = parcel.readInt() == 0 ? null : EnumC39987IyC.values()[parcel.readInt()];
                composedTextBlock2.A00 = parcel.readInt();
                int i62 = parcel.readInt();
                ArrayList arrayListA0u28 = AnonymousClass001.A0u(i62);
                int iA013 = 0;
                while (iA013 < i62) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u28, iA013);
                }
                composedTextBlock2.A02 = ImmutableList.copyOf((Collection) arrayListA0u28);
                int i63 = parcel.readInt();
                ArrayList arrayListA0u29 = AnonymousClass001.A0u(i63);
                int iA014 = 0;
                while (iA014 < i63) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u29, iA014);
                }
                composedTextBlock2.A03 = ImmutableList.copyOf((Collection) arrayListA0u29);
                composedTextBlock2.A04 = parcel.readString();
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i64 = parcel.readInt();
                for (int i65 = 0; i65 < i64; i65++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x6);
                }
                composedTextBlock2.A05 = Collections.unmodifiableSet(hashSetA0x6);
                composedTextBlock = composedTextBlock2;
                break;
            default:
                return A01(parcel, i);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AnonymousClass085.A00) {
        }
        return composedTextBlock;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f3136$t) {
            case 0:
                return new ComposerReshareContext[i];
            case 1:
                return new ComposerSchedulingOptionsData[i];
            case 2:
                return new ComposerShareParams[i];
            case 3:
                return new ComposerShareToChannelsData[i];
            case 4:
                return new ComposerShareToStoryData[i];
            case 5:
                return new ComposerShareableData[i];
            case 6:
                return new ComposerStoryAbTestData[i];
            case 7:
                return new ComposerTaggedUser[i];
            case 8:
                return new ComposerTargetData[i];
            case 9:
                return new ComposerTextData[i];
            case 10:
                return new ComposerThreedInfo[i];
            case 11:
                return new ComposerUnifiedTagAndCollaborateData[i];
            case 12:
                return new ComposerVideoLinkingData[i];
            case 13:
                return new ComposerVideoListData[i];
            case 14:
                return new ComposerVideoMeetupPostData[i];
            case 15:
                return new ComposerVideoPollData[i];
            case 16:
                return new CrossUniverseSingleInstagramData[i];
            case 17:
                return new DateStickerOverlay[i];
            case 18:
                return new DefaultPrivacySurveyData[i];
            case 19:
                return new EventsCrossPostData[i];
            case 20:
                return new EventsShareMetadataParam[i];
            case 21:
                return new EventsTagData[i];
            case 22:
                return new ExternalSongOverlayInfo[i];
            case 23:
                return new FbShortsGroupModel[i];
            case 24:
                return new FbShortsPublishPostData[i];
            case 25:
                return new GoodwillProductSystem[i];
            case 26:
                return new GoodwillVideo[i];
            case 27:
                return new InlineMediaPickerState[i];
            case 28:
                return new InlineSproutsMetadata[i];
            case 29:
                return new InlineSproutsSurfaceInfo[i];
            case 30:
                return new InteractiveOverlayStickerData[i];
            case 31:
                return new LifeEventAttachmentData[i];
            case 32:
                return new MarketingMessagesTopic[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new MediaPickerSurveyData[i];
            case 34:
                return new MetaGalleryMediaPublishingData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new MinutiaeTag[i];
            case 36:
                return new MusicStickerEligibility[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new NewsFeedShareAnalyticsData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new PagesComposerMigrationConfig[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new PlatformConfiguration[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new RMSFeaturesModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new RMSRecommendationLoggingData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new ReshareGroupData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new StoryCrossPostSetting[i];
            case 44:
                return new StoryCrossPostingToInstagramModel[i];
            case 45:
                return new ThrowbackCameraRollMediaInfo[i];
            case 46:
                return new ThrowbackCard[i];
            case 47:
                return new WorkDraftForData[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new ComposedEntityRange[i];
            case 49:
                return new ComposedTextBlock[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new InlineStyleRange[i];
            case 51:
                return new EditComposerPreFilledData[i];
            case 52:
                return new ComposerRichTextStyle[i];
            case 53:
                return new OverlayAnimationStyle[i];
            case 54:
                return new FacecastConfiguration[i];
            case 55:
                return new MibAttributionLoggerParams[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new DisplayConfig[i];
            case 57:
                return new EditorConfig[i];
            case 58:
                return new EntrySurfaceConfig[i];
            case 59:
                return new FeedAttachmentConfig[i];
            case 60:
                return new InitialContentConfig[i];
            case 61:
                return new InspirationArAdsConfiguration[i];
            case 62:
                return new InspirationCameraConfiguration[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new InspirationConfiguration[i];
            case 64:
                return new InspirationDraftTrackingInfo[i];
            case 65:
                return new InspirationMultiCaptureReshootConfiguration[i];
            case 66:
                return new InspirationNUXConfiguration[i];
            case 67:
                return new InspirationPerfConfiguration[i];
            case 68:
                return new InspirationReelsComposerLandingConfiguration[i];
            case 69:
                return new InspirationStartReason[i];
            case 70:
                return new InspirationStorySourceMetadata[i];
            case 71:
                return new NavigationConfig[i];
            case 72:
                return new PublishingConfig[i];
            case 73:
                return new TrackingConfig[i];
            case 74:
                return new InspirationBirthdayModel[i];
            case 75:
                return new InspirationThenAndNowModel[i];
            case 76:
                return new PlatformCameraShareConfiguration[i];
            case 77:
                return new MediaStickerPlaceholderModel[i];
            case 78:
                return new InspirationBackupEditingData[i];
            case 79:
                return new InspirationEditingData[i];
            case 80:
                return new InspirationMediaState[i];
            case 81:
                return new InspirationProcessedMediaData[i];
            case 82:
                return new SmartTrimTrimmerBackupData[i];
            case 83:
                return new InspirationZoomCropParams[i];
            case 84:
                return new LocationPickerResultLocation[i];
            case 85:
                return new MediaItem[i];
            case 86:
                return new MediaData[i];
            case 87:
                return new MediaIdKey[i];
            case 88:
                return new MimeType[i];
            case 89:
                return new OriginalMediaData[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new HorizonMetadata[i];
            case 91:
                return new MetaGalleryMetadata[i];
            case 92:
                return new FacebookEvent[i];
            case 93:
                return new FacebookGroup[i];
            case 94:
                return new FacebookPhonebookContact[i];
            case 95:
                return new FacebookProfile[i];
            case 96:
                return new FacebookUser[i];
            case 97:
                return new FacebookUserCoverPhoto[i];
            case 98:
                return new NuxStep[i];
            case 99:
                return new PageTopic[i];
            default:
                return C18N.A1Z();
        }
    }
}
