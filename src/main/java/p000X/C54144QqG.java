package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.facebook.browser.iabcontext.IABUIConfig;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.viewmode.IABViewModeLaunchConfig;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.crossposting.contentcompatibility.model.CrossPostingMetadata;
import com.facebook.crossposting.ipc.CxpDownstreamUseXpostMetadata;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.growth.model.FullName;
import com.facebook.guidedaction.GuidedActionItem;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.iabadscontext.Availability;
import com.facebook.iabadscontext.CheckoutSetupPayload;
import com.facebook.iabadscontext.DisclaimerBodyUrlRanges;
import com.facebook.iabadscontext.DisclaimerText;
import com.facebook.iabadscontext.IABAdsBwIntegrationExtension;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.IABAdsMetaCheckoutDataExtension;
import com.facebook.iabadscontext.IABAdsMetaCheckoutPaymentsSDKDataExtension;
import com.facebook.iabadscontext.IABAdsStateRestorationDataExtension;
import com.facebook.iabadscontext.IABAgenticSheetEntrypointPostClickDataExtension;
import com.facebook.iabadscontext.IABBookmarkDataExtension;
import com.facebook.iabadscontext.IABBwPayPalExtension;
import com.facebook.iabadscontext.IABDynamicAdsExtension;
import com.facebook.iabadscontext.IABPostClickPersonalizationDataExtension;
import com.facebook.iabadscontext.IABWatchAndBrowseWebToWAExtension;
import com.facebook.iabadscontext.IabAdCreativeOptimizationConfigByType;
import com.facebook.iabadscontext.IgPromoAdsExtension;
import com.facebook.iabadscontext.IgPromoAdsPromoCode;
import com.facebook.iabadscontext.MessagingExtensionType;
import com.facebook.iabadscontext.MetaCheckoutExperienceType;
import com.facebook.iabadscontext.PaymentConfig;
import com.facebook.iabadscontext.PaypalData;
import com.facebook.iabadscontext.ReceiverInfo;
import com.facebook.iabadscontext.ShopsExtensionData;
import com.facebook.iabbwpextension.IABBwPContext;
import com.facebook.iabbwpextension.IABBwPExtension;
import com.facebook.iabeventlogging.model.IABAPMDetectedEvent;
import com.facebook.iabeventlogging.model.IABAPMSelectedEvent;
import com.facebook.iabeventlogging.model.IABBookmarkCensoredEvent;
import com.facebook.iabeventlogging.model.IABChangeViewModeEvent;
import com.facebook.iabeventlogging.model.IABCheckoutStartEvent;
import com.facebook.iabeventlogging.model.IABCopyLinkEvent;
import com.facebook.iabeventlogging.model.IABDropPixelsEvent;
import com.facebook.iabeventlogging.model.IABEmptyEvent;
import com.facebook.iabeventlogging.model.IABEnterBackgroundEvent;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABFirstContentfulPaintEvent;
import com.facebook.iabeventlogging.model.IABFirstPauseEvent;
import com.facebook.iabeventlogging.model.IABHistoryDataWriterEvent;
import com.facebook.iabeventlogging.model.IABHistoryEvent;
import com.facebook.iabeventlogging.model.IABHistoryInteractionEvent;
import com.facebook.iabeventlogging.model.IABLandingPageFinishedEvent;
import com.facebook.iabeventlogging.model.IABLandingPageInteractiveEvent;
import com.facebook.iabeventlogging.model.IABLandingPageStartedEvent;
import com.facebook.iabeventlogging.model.IABLandingPageViewEndedEvent;
import com.facebook.iabeventlogging.model.IABLaunchEvent;
import com.facebook.iabeventlogging.model.IABLoginFormEvent;
import com.facebook.iabeventlogging.model.IABNonViewableEvent;
import com.facebook.iabeventlogging.model.IABOnPauseEvent;
import com.facebook.iabeventlogging.model.IABOpenExternalEvent;
import com.facebook.iabeventlogging.model.IABOpenMenuEvent;
import com.facebook.iabeventlogging.model.IABOpenSecureInfoPopupEvent;
import com.facebook.iabeventlogging.model.IABPaymentRequestEvent;
import com.facebook.iabeventlogging.model.IABPerformanceNavigationEvent;
import com.facebook.iabeventlogging.model.IABPixelEvent;
import com.facebook.iabeventlogging.model.IABReactivatePixelsEvent;
import com.facebook.iabeventlogging.model.IABRefreshEvent;
import com.facebook.iabeventlogging.model.IABReportStartEvent;
import com.facebook.iabeventlogging.model.IABScreenshotImpressionEvent;
import com.facebook.iabeventlogging.model.IABShareEvent;
import com.facebook.iabeventlogging.model.IABUnifiedEvent;
import com.facebook.iabeventlogging.model.IABViewableEvent;
import com.facebook.iabeventlogging.model.IABWebviewEndEvent;
import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyGLRenderer;
import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyMediaSegment;
import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyMediaTranscodeParams;
import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyMediaTranscodeParamsMismatchDetail;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionParam;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import com.facebook.inspiration.bottomtray.model.BottomTrayInspirationActionReason;
import com.facebook.inspiration.capture.layout.model.InspirationLayoutModeState;
import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixData;
import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixableVideoAssetMetaData;
import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureData;
import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureInfo;
import com.facebook.inspiration.contextualmetadata.model.InspirationIdScoreFeatureValue;
import com.facebook.inspiration.emp.model.EMPMediaGradientBackground;
import com.facebook.inspiration.emp.model.EMPMediaModel;
import com.facebook.inspiration.emp.model.EMPModel;
import com.facebook.inspiration.emp.model.EMPOverlayModel;
import com.facebook.inspiration.emp.model.EMPPreviewOverlay;
import com.facebook.inspiration.genai.aibackdrop.model.AIBackdropImage;
import com.facebook.inspiration.genai.aiexpander.model.AIExpanderImage;
import com.facebook.inspiration.imagetovideo.model.VideoConversionConfiguration;
import com.facebook.inspiration.magicmontage.model.InspirationMagicMontageData;
import com.facebook.inspiration.model.CameraState;
import com.facebook.inspiration.model.ClipZoomCropParamsBackup;
import com.facebook.inspiration.model.DownloadRemoteMediaInUEGModel;
import com.facebook.inspiration.model.FbShortsAudioAggregationConfig;
import com.facebook.inspiration.model.InspirationAIBackdropData;
import com.facebook.inspiration.model.InspirationAIExpanderData;
import com.facebook.inspiration.model.InspirationAiImagineData;
import com.facebook.inspiration.model.InspirationAvatarStickerModel;
import com.facebook.inspiration.model.InspirationBackgroundStyleModel;
import com.facebook.inspiration.model.InspirationBottomTrayState;
import com.facebook.inspiration.model.InspirationEffect;
import com.facebook.inspiration.model.InspirationEffectCapabilityConfig;
import com.facebook.inspiration.model.InspirationEffectManifest;
import com.facebook.inspiration.model.InspirationEffectWithSource;
import com.facebook.inspiration.model.InspirationEffectsModel;
import com.facebook.inspiration.model.InspirationFbShortsGallerySelectedMediasModel;
import com.facebook.inspiration.model.InspirationFontModel;
import com.facebook.inspiration.model.InspirationFormChooserState;
import com.facebook.inspiration.model.InspirationFormModel;
import com.facebook.inspiration.model.InspirationGenAIMediaUploadInfo;
import com.facebook.inspiration.model.InspirationInlineEffectsTrayState;
import com.facebook.inspiration.model.InspirationMultiCaptureState;
import com.facebook.inspiration.model.InspirationMusicStickerStyleModel;
import com.facebook.inspiration.model.InspirationNavigationState;
import com.facebook.inspiration.model.InspirationPostAction;
import com.facebook.inspiration.model.InspirationPreviewBounds;
import com.facebook.inspiration.model.InspirationPublishState;
import com.facebook.inspiration.model.InspirationState;
import com.facebook.inspiration.model.InspirationStaticStickerModel;
import com.facebook.inspiration.model.InspirationStickerAssetModel;
import com.facebook.inspiration.model.InspirationStickerInventory;
import com.facebook.inspiration.model.InspirationTTSParams;
import com.facebook.inspiration.model.InspirationTTSVoiceType;
import com.facebook.inspiration.model.InspirationTimelineEditorBackupData;
import com.facebook.inspiration.model.InspirationVideoCropParams;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.InspirationVideoPlaybackState;
import com.facebook.inspiration.model.InspirationVideoSegment;
import com.facebook.inspiration.model.InspirationVideoTemplate;
import com.facebook.inspiration.model.InspirationVideoTemplateAudioTrack;
import com.facebook.inspiration.model.InspirationVideoTemplateMusicAudioClip;
import com.facebook.inspiration.model.InspirationVideoTemplateOriginalAudioClip;
import com.facebook.inspiration.model.InspirationVideoTemplateTransitionContext;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoAREffect;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoClip;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoIGLUEffect;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoIGLUEffectProperty;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe;
import com.facebook.inspiration.model.PendingStoryShortcutAudience;
import com.facebook.inspiration.model.SoundSyncState;
import com.facebook.inspiration.model.SubscribeStickerModel;
import com.facebook.inspiration.model.VideoSegmentContext;
import com.facebook.inspiration.model.attribution.InspirationEffectAttribution;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.facebook.inspiration.mvabigrocks.model.TextAudioMVAFileRefs;
import com.facebook.ipc.composer.model.ComposerTaggedUser;
import com.facebook.ipc.inspiration.config.platform.PlatformCameraShareConfiguration;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.metaverse.MetaGalleryMetadata;
import com.facebook.ipc.stories.model.reactionsticker.ReactionStickerModel;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.photos.creativeediting.model.AiImagineParams;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.videocodec.effects.model.MsqrdGLConfig;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import redex.C$StoreFenceHelper;

/* renamed from: X.QqG */
/* loaded from: classes10.dex */
public final class C54144QqG implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f3137$t;

    public C54144QqG(int i) {
        this.f3137$t = i;
    }

    public static IabCommonTrait A00(Parcel parcel) {
        return (IabCommonTrait) parcel.readParcelable(IabCommonTrait.class.getClassLoader());
    }

    public static ZonedValue A01(Parcel parcel) {
        ZonedValue zonedValue = (ZonedValue) parcel.readParcelable(ZonedValue.class.getClassLoader());
        return zonedValue == null ? new ZonedValue(ZonePolicy.A03, "") : zonedValue;
    }

    public static C54144QqG A02(int i) {
        return new C54144QqG(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A03(Parcel parcel, int i) {
        VideoConversionConfiguration videoConversionConfiguration;
        switch (i) {
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                VideoConversionConfiguration videoConversionConfiguration2 = new VideoConversionConfiguration();
                videoConversionConfiguration2.A00 = ECI.A03(parcel, videoConversionConfiguration2);
                videoConversionConfiguration2.A01 = parcel.readInt();
                videoConversionConfiguration2.A02 = parcel.readInt();
                videoConversionConfiguration2.A03 = parcel.readInt();
                videoConversionConfiguration2.A04 = ECJ.A0h(parcel);
                videoConversionConfiguration = videoConversionConfiguration2;
                break;
            case 51:
                InspirationMagicMontageData inspirationMagicMontageData = new InspirationMagicMontageData();
                if (ECI.A03(parcel, inspirationMagicMontageData) == 0) {
                    inspirationMagicMontageData.A02 = null;
                } else {
                    inspirationMagicMontageData.A02 = (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                }
                inspirationMagicMontageData.A01 = parcel.readInt() != 0 ? EnumC52158Pdi.values()[parcel.readInt()] : null;
                inspirationMagicMontageData.A00 = parcel.readInt();
                inspirationMagicMontageData.A03 = parcel.readString();
                videoConversionConfiguration = inspirationMagicMontageData;
                break;
            case 52:
                CameraState cameraState = new CameraState();
                if (ECI.A03(parcel, cameraState) == 0) {
                    cameraState.A02 = null;
                } else {
                    cameraState.A02 = AbstractC22359AkK.A0u(parcel, 3);
                }
                if (parcel.readInt() == 0) {
                    cameraState.A03 = null;
                } else {
                    cameraState.A03 = AbstractC22359AkK.A0u(parcel, 7);
                }
                cameraState.A07 = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    cameraState.A05 = null;
                } else {
                    cameraState.A05 = parcel.readString();
                }
                cameraState.A08 = C18P.A1T(parcel);
                cameraState.A09 = C18P.A1T(parcel);
                cameraState.A0A = C18P.A1T(parcel);
                cameraState.A0B = C18P.A1T(parcel);
                cameraState.A0C = C18P.A1T(parcel);
                cameraState.A0D = ECI.A1Y(parcel);
                cameraState.A01 = parcel.readInt();
                cameraState.A04 = parcel.readInt() != 0 ? AbstractC22359AkK.A0u(parcel, 4) : null;
                cameraState.A00 = parcel.readFloat();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i2 = parcel.readInt();
                for (int i3 = 0; i3 < i2; i3++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                cameraState.A06 = Collections.unmodifiableSet(hashSetA0x);
                videoConversionConfiguration = cameraState;
                break;
            case 53:
                ClipZoomCropParamsBackup clipZoomCropParamsBackup = new ClipZoomCropParamsBackup();
                ClassLoader classLoaderA0Q = C18O.A0Q(clipZoomCropParamsBackup);
                int i4 = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i4);
                int iA01 = 0;
                while (iA01 < i4) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
                }
                clipZoomCropParamsBackup.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
                clipZoomCropParamsBackup.A00 = parcel.readInt() == 0 ? null : AbstractC50863Ofy.A0T(parcel);
                videoConversionConfiguration = clipZoomCropParamsBackup;
                break;
            case 54:
                DownloadRemoteMediaInUEGModel downloadRemoteMediaInUEGModel = new DownloadRemoteMediaInUEGModel();
                downloadRemoteMediaInUEGModel.A00 = ECI.A03(parcel, downloadRemoteMediaInUEGModel) == 0 ? null : AbstractC50866Og1.A0N(parcel);
                downloadRemoteMediaInUEGModel.A03 = AbstractC93754aD.A1R(parcel.readInt());
                downloadRemoteMediaInUEGModel.A01 = parcel.readString();
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i5 = parcel.readInt();
                for (int i6 = 0; i6 < i5; i6++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                downloadRemoteMediaInUEGModel.A02 = Collections.unmodifiableSet(hashSetA0x2);
                videoConversionConfiguration = downloadRemoteMediaInUEGModel;
                break;
            case 55:
                FbShortsAudioAggregationConfig fbShortsAudioAggregationConfig = new FbShortsAudioAggregationConfig();
                fbShortsAudioAggregationConfig.A00 = ECI.A03(parcel, fbShortsAudioAggregationConfig);
                fbShortsAudioAggregationConfig.A01 = AnonymousClass001.A1P(parcel.readInt(), 1);
                fbShortsAudioAggregationConfig.A02 = ECI.A1Z(parcel);
                videoConversionConfiguration = fbShortsAudioAggregationConfig;
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                InspirationAIBackdropData inspirationAIBackdropData = new InspirationAIBackdropData();
                int iA03 = ECI.A03(parcel, inspirationAIBackdropData);
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(iA03);
                int iA02 = 0;
                while (iA02 < iA03) {
                    iA02 = ECI.A02(parcel, AIBackdropImage.CREATOR, arrayListA0u2, iA02);
                }
                inspirationAIBackdropData.A06 = ImmutableList.copyOf((Collection) arrayListA0u2);
                if (parcel.readInt() == 0) {
                    inspirationAIBackdropData.A04 = null;
                } else {
                    inspirationAIBackdropData.A04 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationAIBackdropData.A02 = null;
                } else {
                    inspirationAIBackdropData.A02 = AbstractC50866Og1.A0N(parcel);
                }
                inspirationAIBackdropData.A0E = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    inspirationAIBackdropData.A01 = null;
                } else {
                    inspirationAIBackdropData.A01 = EnumC52235Pgy.values()[parcel.readInt()];
                }
                int i7 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i7);
                int iA022 = 0;
                while (iA022 < i7) {
                    iA022 = ECI.A02(parcel, AIBackdropImage.CREATOR, arrayListA0u3, iA022);
                }
                inspirationAIBackdropData.A07 = ImmutableList.copyOf((Collection) arrayListA0u3);
                inspirationAIBackdropData.A00 = parcel.readInt();
                inspirationAIBackdropData.A0F = C18P.A1T(parcel);
                inspirationAIBackdropData.A0G = C18P.A1T(parcel);
                inspirationAIBackdropData.A0H = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationAIBackdropData.A05 = null;
                } else {
                    inspirationAIBackdropData.A05 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationAIBackdropData.A0B = null;
                } else {
                    inspirationAIBackdropData.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationAIBackdropData.A0C = null;
                } else {
                    inspirationAIBackdropData.A0C = parcel.readString();
                }
                inspirationAIBackdropData.A03 = parcel.readInt() != 0 ? AbstractC50866Og1.A0N(parcel) : null;
                int i8 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i8);
                for (int i9 = 0; i9 < i8; i9++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u4);
                }
                inspirationAIBackdropData.A08 = ImmutableList.copyOf((Collection) arrayListA0u4);
                inspirationAIBackdropData.A0D = C18P.A0j(parcel);
                int i10 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u5);
                }
                inspirationAIBackdropData.A09 = ImmutableList.copyOf((Collection) arrayListA0u5);
                int i12 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i12);
                for (int i13 = 0; i13 < i12; i13++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u6);
                }
                inspirationAIBackdropData.A0A = ImmutableList.copyOf((Collection) arrayListA0u6);
                videoConversionConfiguration = inspirationAIBackdropData;
                break;
            case 57:
                InspirationAIExpanderData inspirationAIExpanderData = new InspirationAIExpanderData();
                if (ECI.A03(parcel, inspirationAIExpanderData) == 0) {
                    inspirationAIExpanderData.A01 = null;
                } else {
                    inspirationAIExpanderData.A01 = (AIExpanderImage) AIExpanderImage.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationAIExpanderData.A04 = null;
                } else {
                    inspirationAIExpanderData.A04 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationAIExpanderData.A02 = null;
                } else {
                    inspirationAIExpanderData.A02 = AbstractC50866Og1.A0N(parcel);
                }
                inspirationAIExpanderData.A0B = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationAIExpanderData.A0C = C18P.A1T(parcel);
                int i14 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i14);
                int iA023 = 0;
                while (iA023 < i14) {
                    iA023 = ECI.A02(parcel, AIExpanderImage.CREATOR, arrayListA0u7, iA023);
                }
                inspirationAIExpanderData.A06 = ImmutableList.copyOf((Collection) arrayListA0u7);
                if (parcel.readInt() == 0) {
                    inspirationAIExpanderData.A00 = null;
                } else {
                    inspirationAIExpanderData.A00 = EnumC52235Pgy.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationAIExpanderData.A08 = null;
                } else {
                    inspirationAIExpanderData.A08 = parcel.readString();
                }
                inspirationAIExpanderData.A0D = C18P.A1T(parcel);
                inspirationAIExpanderData.A0E = C18P.A1T(parcel);
                inspirationAIExpanderData.A0F = C18P.A1T(parcel);
                inspirationAIExpanderData.A0G = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationAIExpanderData.A07 = null;
                } else {
                    inspirationAIExpanderData.A07 = Boolean.valueOf(ECI.A1Z(parcel));
                }
                if (parcel.readInt() == 0) {
                    inspirationAIExpanderData.A05 = null;
                } else {
                    inspirationAIExpanderData.A05 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationAIExpanderData.A09 = null;
                } else {
                    inspirationAIExpanderData.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationAIExpanderData.A0A = null;
                } else {
                    inspirationAIExpanderData.A0A = parcel.readString();
                }
                inspirationAIExpanderData.A03 = parcel.readInt() != 0 ? AbstractC50866Og1.A0N(parcel) : null;
                videoConversionConfiguration = inspirationAIExpanderData;
                break;
            case 58:
                InspirationAiImagineData inspirationAiImagineData = new InspirationAiImagineData();
                inspirationAiImagineData.A05 = ECI.A0x(parcel, inspirationAiImagineData);
                if (parcel.readInt() == 0) {
                    inspirationAiImagineData.A01 = null;
                } else {
                    inspirationAiImagineData.A01 = EnumC46553MFe.values()[parcel.readInt()];
                }
                inspirationAiImagineData.A06 = parcel.readString();
                inspirationAiImagineData.A07 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationAiImagineData.A04 = null;
                } else {
                    inspirationAiImagineData.A04 = EnumC40013Iyc.values()[parcel.readInt()];
                }
                inspirationAiImagineData.A0D = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationAiImagineData.A0E = ECI.A1Z(parcel);
                if (parcel.readInt() == 0) {
                    inspirationAiImagineData.A02 = null;
                } else {
                    inspirationAiImagineData.A02 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationAiImagineData.A03 = null;
                } else {
                    inspirationAiImagineData.A03 = (AiImagineParams) AiImagineParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationAiImagineData.A00 = null;
                } else {
                    inspirationAiImagineData.A00 = SXC.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationAiImagineData.A08 = null;
                } else {
                    inspirationAiImagineData.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationAiImagineData.A09 = null;
                } else {
                    inspirationAiImagineData.A09 = parcel.readString();
                }
                inspirationAiImagineData.A0A = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationAiImagineData.A0B = C18P.A0j(parcel);
                inspirationAiImagineData.A0C = parcel.readString();
                videoConversionConfiguration = inspirationAiImagineData;
                break;
            case 59:
                InspirationAvatarStickerModel inspirationAvatarStickerModel = new InspirationAvatarStickerModel();
                if (ECI.A03(parcel, inspirationAvatarStickerModel) == 0) {
                    inspirationAvatarStickerModel.A00 = null;
                } else {
                    inspirationAvatarStickerModel.A00 = parcel.readString();
                }
                inspirationAvatarStickerModel.A01 = parcel.readString();
                inspirationAvatarStickerModel.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationAvatarStickerModel.A03 = parcel.readString();
                inspirationAvatarStickerModel.A04 = parcel.readString();
                inspirationAvatarStickerModel.A05 = parcel.readString();
                inspirationAvatarStickerModel.A06 = C18P.A0j(parcel);
                videoConversionConfiguration = inspirationAvatarStickerModel;
                break;
            case 60:
                InspirationBackgroundStyleModel inspirationBackgroundStyleModel = new InspirationBackgroundStyleModel();
                inspirationBackgroundStyleModel.A06 = AnonymousClass001.A1P(ECI.A03(parcel, inspirationBackgroundStyleModel), 1);
                inspirationBackgroundStyleModel.A07 = ECI.A1Z(parcel);
                inspirationBackgroundStyleModel.A00 = parcel.readInt();
                inspirationBackgroundStyleModel.A01 = parcel.readInt();
                inspirationBackgroundStyleModel.A02 = parcel.readInt();
                inspirationBackgroundStyleModel.A03 = parcel.readInt();
                inspirationBackgroundStyleModel.A04 = parcel.readInt();
                inspirationBackgroundStyleModel.A05 = parcel.readInt() == 0 ? null : AbstractC50866Og1.A0T(parcel);
                videoConversionConfiguration = inspirationBackgroundStyleModel;
                break;
            case 61:
                InspirationBottomTrayState inspirationBottomTrayState = new InspirationBottomTrayState();
                inspirationBottomTrayState.A00 = ECI.A03(parcel, inspirationBottomTrayState);
                if (parcel.readInt() == 0) {
                    inspirationBottomTrayState.A05 = null;
                } else {
                    inspirationBottomTrayState.A05 = Pg7.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationBottomTrayState.A01 = null;
                } else {
                    inspirationBottomTrayState.A01 = EnumC52254Piz.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationBottomTrayState.A08 = null;
                } else {
                    inspirationBottomTrayState.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationBottomTrayState.A06 = null;
                } else {
                    inspirationBottomTrayState.A06 = Pg7.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationBottomTrayState.A07 = null;
                } else {
                    inspirationBottomTrayState.A07 = Pg7.values()[parcel.readInt()];
                }
                inspirationBottomTrayState.A09 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationBottomTrayState.A02 = null;
                } else {
                    inspirationBottomTrayState.A02 = EnumC52257PjC.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationBottomTrayState.A03 = null;
                } else {
                    inspirationBottomTrayState.A03 = (BottomTrayInspirationActionReason) BottomTrayInspirationActionReason.CREATOR.createFromParcel(parcel);
                }
                inspirationBottomTrayState.A04 = parcel.readInt() != 0 ? EnumC52258PjD.values()[parcel.readInt()] : null;
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i15 = parcel.readInt();
                for (int i16 = 0; i16 < i15; i16++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                inspirationBottomTrayState.A0A = Collections.unmodifiableSet(hashSetA0x3);
                videoConversionConfiguration = inspirationBottomTrayState;
                break;
            case 62:
                InspirationEffect inspirationEffect = new InspirationEffect();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(inspirationEffect);
                if (parcel.readInt() == 0) {
                    inspirationEffect.A0B = null;
                } else {
                    inspirationEffect.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationEffect.A0C = null;
                } else {
                    inspirationEffect.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationEffect.A0D = null;
                } else {
                    inspirationEffect.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationEffect.A0E = null;
                } else {
                    inspirationEffect.A0E = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationEffect.A05 = null;
                } else {
                    inspirationEffect.A05 = (InspirationEffectAttribution) InspirationEffectAttribution.CREATOR.createFromParcel(parcel);
                }
                inspirationEffect.A0F = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationEffect.A04 = null;
                } else {
                    inspirationEffect.A04 = (InspirationEffectManifest) parcel.readParcelable(classLoaderA0Q2);
                }
                inspirationEffect.A0G = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationEffect.A07 = null;
                } else {
                    inspirationEffect.A07 = (C23861BOo) NQ3.A01(parcel);
                }
                int i17 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i17);
                for (int i18 = 0; i18 < i17; i18++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u8);
                }
                inspirationEffect.A09 = ImmutableList.copyOf((Collection) arrayListA0u8);
                if (parcel.readInt() == 0) {
                    inspirationEffect.A02 = null;
                } else {
                    inspirationEffect.A02 = EnumC32473FLp.values()[parcel.readInt()];
                }
                inspirationEffect.A0P = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationEffect.A0Q = C18P.A1T(parcel);
                inspirationEffect.A0H = parcel.readString();
                inspirationEffect.A0R = C18P.A1T(parcel);
                inspirationEffect.A0S = C18P.A1T(parcel);
                inspirationEffect.A0T = C18P.A1T(parcel);
                inspirationEffect.A0U = C18P.A1T(parcel);
                inspirationEffect.A0V = C18P.A1T(parcel);
                inspirationEffect.A0W = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationEffect.A08 = null;
                } else {
                    inspirationEffect.A08 = (MsqrdGLConfig) MsqrdGLConfig.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEffect.A01 = null;
                } else {
                    inspirationEffect.A01 = PgH.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationEffect.A0I = null;
                } else {
                    inspirationEffect.A0I = parcel.readString();
                }
                inspirationEffect.A0J = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationEffect.A0K = null;
                } else {
                    inspirationEffect.A0K = parcel.readString();
                }
                inspirationEffect.A00 = parcel.readDouble();
                if (parcel.readInt() == 0) {
                    inspirationEffect.A03 = null;
                } else {
                    inspirationEffect.A03 = PgT.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationEffect.A06 = null;
                } else {
                    inspirationEffect.A06 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationEffect.A0L = null;
                } else {
                    inspirationEffect.A0L = parcel.readString();
                }
                inspirationEffect.A0X = C18P.A1T(parcel);
                inspirationEffect.A0M = parcel.readInt() != 0 ? parcel.readString() : null;
                int i19 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i19);
                for (int i20 = 0; i20 < i19; i20++) {
                    arrayListA0u9.add(PhE.values()[parcel.readInt()]);
                }
                inspirationEffect.A0A = ImmutableList.copyOf((Collection) arrayListA0u9);
                inspirationEffect.A0N = C18P.A0j(parcel);
                inspirationEffect.A0O = parcel.readString();
                inspirationEffect.A0Y = ECI.A1Z(parcel);
                videoConversionConfiguration = inspirationEffect;
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                InspirationEffectCapabilityConfig inspirationEffectCapabilityConfig = new InspirationEffectCapabilityConfig();
                inspirationEffectCapabilityConfig.A00 = ECI.A03(parcel, inspirationEffectCapabilityConfig) == 0 ? null : Pik.values()[parcel.readInt()];
                inspirationEffectCapabilityConfig.A02 = AbstractC93754aD.A1R(parcel.readInt());
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i21 = parcel.readInt();
                for (int i22 = 0; i22 < i21; i22++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                inspirationEffectCapabilityConfig.A01 = Collections.unmodifiableSet(hashSetA0x4);
                videoConversionConfiguration = inspirationEffectCapabilityConfig;
                break;
            case 64:
                InspirationEffectManifest inspirationEffectManifest = new InspirationEffectManifest();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(inspirationEffectManifest);
                if (parcel.readInt() == 0) {
                    inspirationEffectManifest.A00 = null;
                } else {
                    inspirationEffectManifest.A00 = (InspirationEffectCapabilityConfig) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    inspirationEffectManifest.A01 = null;
                } else {
                    inspirationEffectManifest.A01 = (InspirationEffectCapabilityConfig) parcel.readParcelable(classLoaderA0Q3);
                }
                inspirationEffectManifest.A02 = parcel.readInt() != 0 ? (InspirationEffectCapabilityConfig) parcel.readParcelable(classLoaderA0Q3) : null;
                videoConversionConfiguration = inspirationEffectManifest;
                break;
            case 65:
                InspirationEffectWithSource inspirationEffectWithSource = new InspirationEffectWithSource();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(inspirationEffectWithSource);
                inspirationEffectWithSource.A02 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationEffectWithSource.A00 = null;
                } else {
                    inspirationEffectWithSource.A00 = EnumC52254Piz.values()[parcel.readInt()];
                }
                inspirationEffectWithSource.A01 = parcel.readInt() != 0 ? (InspirationEffect) parcel.readParcelable(classLoaderA0Q4) : null;
                inspirationEffectWithSource.A04 = AbstractC93754aD.A1R(parcel.readInt());
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i23 = parcel.readInt();
                for (int i24 = 0; i24 < i23; i24++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                inspirationEffectWithSource.A03 = Collections.unmodifiableSet(hashSetA0x5);
                videoConversionConfiguration = inspirationEffectWithSource;
                break;
            case 66:
                InspirationEffectsModel inspirationEffectsModel = new InspirationEffectsModel();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(inspirationEffectsModel);
                inspirationEffectsModel.A0D = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationEffectsModel.A02 = null;
                } else {
                    inspirationEffectsModel.A02 = (InspirationEffectWithSource) parcel.readParcelable(classLoaderA0Q5);
                }
                inspirationEffectsModel.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationEffectsModel.A01 = null;
                } else {
                    inspirationEffectsModel.A01 = EnumC40006IyV.values()[parcel.readInt()];
                }
                int i25 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i25);
                for (int i26 = 0; i26 < i25; i26++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u10);
                }
                inspirationEffectsModel.A07 = ImmutableList.copyOf((Collection) arrayListA0u10);
                if (parcel.readInt() == 0) {
                    inspirationEffectsModel.A05 = null;
                } else {
                    inspirationEffectsModel.A05 = (InspirationInlineEffectsTrayState) parcel.readParcelable(classLoaderA0Q5);
                }
                inspirationEffectsModel.A0F = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    inspirationEffectsModel.A06 = null;
                } else {
                    inspirationEffectsModel.A06 = (PlatformCameraShareConfiguration) PlatformCameraShareConfiguration.CREATOR.createFromParcel(parcel);
                }
                int i27 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i27);
                for (int i28 = 0; i28 < i27; i28++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u11);
                }
                inspirationEffectsModel.A08 = ImmutableList.copyOf((Collection) arrayListA0u11);
                int i29 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i29);
                int iA012 = 0;
                while (iA012 < i29) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u12, iA012);
                }
                inspirationEffectsModel.A09 = ImmutableList.copyOf((Collection) arrayListA0u12);
                int i30 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i30);
                for (int i31 = 0; i31 < i30; i31++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u13);
                }
                inspirationEffectsModel.A0A = ImmutableList.copyOf((Collection) arrayListA0u13);
                int i32 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i32);
                for (int i33 = 0; i33 < i32; i33++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u14);
                }
                inspirationEffectsModel.A0B = ImmutableList.copyOf((Collection) arrayListA0u14);
                if (parcel.readInt() == 0) {
                    inspirationEffectsModel.A03 = null;
                } else {
                    inspirationEffectsModel.A03 = (InspirationEffectWithSource) parcel.readParcelable(classLoaderA0Q5);
                }
                inspirationEffectsModel.A04 = parcel.readInt() != 0 ? (InspirationEffectWithSource) parcel.readParcelable(classLoaderA0Q5) : null;
                int i34 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i34);
                for (int i35 = 0; i35 < i34; i35++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u15);
                }
                inspirationEffectsModel.A0C = ImmutableList.copyOf((Collection) arrayListA0u15);
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i36 = parcel.readInt();
                for (int i37 = 0; i37 < i36; i37++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x6);
                }
                inspirationEffectsModel.A0E = Collections.unmodifiableSet(hashSetA0x6);
                videoConversionConfiguration = inspirationEffectsModel;
                break;
            case 67:
                InspirationFbShortsGallerySelectedMediasModel inspirationFbShortsGallerySelectedMediasModel = new InspirationFbShortsGallerySelectedMediasModel();
                int iA032 = ECI.A03(parcel, inspirationFbShortsGallerySelectedMediasModel);
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(iA032);
                for (int i38 = 0; i38 < iA032; i38++) {
                    AnonymousClass001.A1J(arrayListA0u16, parcel.readInt());
                }
                inspirationFbShortsGallerySelectedMediasModel.A03 = ImmutableList.copyOf((Collection) arrayListA0u16);
                inspirationFbShortsGallerySelectedMediasModel.A07 = ECI.A1X(parcel);
                inspirationFbShortsGallerySelectedMediasModel.A00 = parcel.readInt();
                inspirationFbShortsGallerySelectedMediasModel.A01 = parcel.readInt();
                inspirationFbShortsGallerySelectedMediasModel.A02 = parcel.readInt();
                int i39 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i39);
                int iA024 = 0;
                while (iA024 < i39) {
                    iA024 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u17, iA024);
                }
                inspirationFbShortsGallerySelectedMediasModel.A04 = ImmutableList.copyOf((Collection) arrayListA0u17);
                int i40 = parcel.readInt();
                ArrayList arrayListA0u18 = AnonymousClass001.A0u(i40);
                for (int i41 = 0; i41 < i40; i41++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u18);
                }
                inspirationFbShortsGallerySelectedMediasModel.A05 = ImmutableList.copyOf((Collection) arrayListA0u18);
                HashMap mapA0w = AnonymousClass001.A0w();
                int i42 = parcel.readInt();
                for (int i43 = 0; i43 < i42; i43++) {
                    AnonymousClass001.A1E(parcel.readString(), mapA0w, parcel.readInt());
                }
                inspirationFbShortsGallerySelectedMediasModel.A06 = ImmutableMap.copyOf((Map) mapA0w);
                videoConversionConfiguration = inspirationFbShortsGallerySelectedMediasModel;
                break;
            case 68:
                InspirationFontModel inspirationFontModel = new InspirationFontModel();
                int iA033 = ECI.A03(parcel, inspirationFontModel);
                ArrayList arrayListA0u19 = AnonymousClass001.A0u(iA033);
                int iA025 = 0;
                while (iA025 < iA033) {
                    iA025 = ECI.A02(parcel, InspirationFont.CREATOR, arrayListA0u19, iA025);
                }
                inspirationFontModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u19);
                inspirationFontModel.A00 = parcel.readInt() == 0 ? null : (InspirationFont) InspirationFont.CREATOR.createFromParcel(parcel);
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i44 = parcel.readInt();
                for (int i45 = 0; i45 < i44; i45++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x7);
                }
                inspirationFontModel.A02 = Collections.unmodifiableSet(hashSetA0x7);
                videoConversionConfiguration = inspirationFontModel;
                break;
            case 69:
                InspirationFormChooserState inspirationFormChooserState = new InspirationFormChooserState();
                inspirationFormChooserState.A00 = AbstractC50865Og0.A1Y(parcel, inspirationFormChooserState);
                videoConversionConfiguration = inspirationFormChooserState;
                break;
            case 70:
                InspirationFormModel inspirationFormModel = new InspirationFormModel();
                ImmutableMap immutableMapCopyOf = null;
                if (ECI.A03(parcel, inspirationFormModel) == 0) {
                    inspirationFormModel.A01 = null;
                } else {
                    inspirationFormModel.A01 = EnumC52187Pes.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationFormModel.A00 = null;
                } else {
                    inspirationFormModel.A00 = (InspirationLayoutModeState) InspirationLayoutModeState.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() != 0) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int i46 = parcel.readInt();
                    for (int i47 = 0; i47 < i46; i47++) {
                        AbstractC50866Og1.A16(parcel, mapA0w2);
                    }
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w2);
                }
                inspirationFormModel.A03 = immutableMapCopyOf;
                int i48 = parcel.readInt();
                ArrayList arrayListA0u20 = AnonymousClass001.A0u(i48);
                for (int i49 = 0; i49 < i48; i49++) {
                    arrayListA0u20.add(EnumC52187Pes.values()[parcel.readInt()]);
                }
                inspirationFormModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u20);
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i50 = parcel.readInt();
                for (int i51 = 0; i51 < i50; i51++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x8);
                }
                inspirationFormModel.A04 = Collections.unmodifiableSet(hashSetA0x8);
                videoConversionConfiguration = inspirationFormModel;
                break;
            case 71:
                InspirationGenAIMediaUploadInfo inspirationGenAIMediaUploadInfo = new InspirationGenAIMediaUploadInfo();
                if (ECI.A03(parcel, inspirationGenAIMediaUploadInfo) == 0) {
                    inspirationGenAIMediaUploadInfo.A02 = null;
                } else {
                    inspirationGenAIMediaUploadInfo.A02 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationGenAIMediaUploadInfo.A03 = null;
                } else {
                    inspirationGenAIMediaUploadInfo.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationGenAIMediaUploadInfo.A01 = null;
                } else {
                    inspirationGenAIMediaUploadInfo.A01 = AbstractC50866Og1.A0N(parcel);
                }
                inspirationGenAIMediaUploadInfo.A00 = parcel.readInt() != 0 ? PeN.values()[parcel.readInt()] : null;
                videoConversionConfiguration = inspirationGenAIMediaUploadInfo;
                break;
            case 72:
                InspirationInlineEffectsTrayState inspirationInlineEffectsTrayState = new InspirationInlineEffectsTrayState();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(inspirationInlineEffectsTrayState);
                int i52 = parcel.readInt();
                ArrayList arrayListA0u21 = AnonymousClass001.A0u(i52);
                int iA013 = 0;
                while (iA013 < i52) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u21, iA013);
                }
                inspirationInlineEffectsTrayState.A02 = ImmutableList.copyOf((Collection) arrayListA0u21);
                inspirationInlineEffectsTrayState.A00 = parcel.readInt();
                inspirationInlineEffectsTrayState.A03 = AbstractC165627oS.A1V(parcel.readInt());
                inspirationInlineEffectsTrayState.A01 = parcel.readInt() == 0 ? null : (InspirationEffectWithSource) parcel.readParcelable(classLoaderA0Q6);
                videoConversionConfiguration = inspirationInlineEffectsTrayState;
                break;
            case 73:
                InspirationMultiCaptureState inspirationMultiCaptureState = new InspirationMultiCaptureState();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(inspirationMultiCaptureState);
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A0G = null;
                } else {
                    int i53 = parcel.readInt();
                    ArrayList arrayListA0u22 = AnonymousClass001.A0u(i53);
                    int iA026 = 0;
                    while (iA026 < i53) {
                        iA026 = ECI.A02(parcel, InspirationRemixableVideoAssetMetaData.CREATOR, arrayListA0u22, iA026);
                    }
                    inspirationMultiCaptureState.A0G = ImmutableList.copyOf((Collection) arrayListA0u22);
                }
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A0B = null;
                } else {
                    inspirationMultiCaptureState.A0B = (InspirationVideoSegment) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A09 = null;
                } else {
                    inspirationMultiCaptureState.A09 = EnumC52171Peb.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A08 = null;
                } else {
                    inspirationMultiCaptureState.A08 = (ClipZoomCropParamsBackup) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A0F = null;
                } else {
                    inspirationMultiCaptureState.A0F = (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A0C = null;
                } else {
                    inspirationMultiCaptureState.A0C = (InspirationVideoTemplate) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A0A = null;
                } else {
                    inspirationMultiCaptureState.A0A = (InspirationFbShortsGallerySelectedMediasModel) parcel.readParcelable(classLoaderA0Q7);
                }
                inspirationMultiCaptureState.A0M = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationMultiCaptureState.A00 = parcel.readInt();
                inspirationMultiCaptureState.A0N = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0O = C18P.A1T(parcel);
                int i54 = parcel.readInt();
                ArrayList arrayListA0u23 = AnonymousClass001.A0u(i54);
                int iA014 = 0;
                while (iA014 < i54) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u23, iA014);
                }
                inspirationMultiCaptureState.A0H = ImmutableList.copyOf((Collection) arrayListA0u23);
                inspirationMultiCaptureState.A0P = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0Q = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0R = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0S = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0T = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0U = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0V = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0W = C18P.A1T(parcel);
                inspirationMultiCaptureState.A0X = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A0K = null;
                } else {
                    inspirationMultiCaptureState.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A07 = null;
                } else {
                    inspirationMultiCaptureState.A07 = (InspirationRemixData) InspirationRemixData.CREATOR.createFromParcel(parcel);
                }
                inspirationMultiCaptureState.A01 = parcel.readInt();
                inspirationMultiCaptureState.A02 = parcel.readInt();
                inspirationMultiCaptureState.A03 = parcel.readInt();
                inspirationMultiCaptureState.A0Y = ECI.A1Y(parcel);
                inspirationMultiCaptureState.A04 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A0D = null;
                } else {
                    inspirationMultiCaptureState.A0D = (SoundSyncState) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    inspirationMultiCaptureState.A0E = null;
                } else {
                    inspirationMultiCaptureState.A0E = AbstractC50866Og1.A0T(parcel);
                }
                inspirationMultiCaptureState.A05 = parcel.readInt();
                inspirationMultiCaptureState.A06 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    int i55 = parcel.readInt();
                    ArrayList arrayListA0u24 = AnonymousClass001.A0u(i55);
                    int iA015 = 0;
                    while (iA015 < i55) {
                        iA015 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u24, iA015);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u24);
                }
                inspirationMultiCaptureState.A0I = immutableListCopyOf;
                int i56 = parcel.readInt();
                ArrayList arrayListA0u25 = AnonymousClass001.A0u(i56);
                int iA016 = 0;
                while (iA016 < i56) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u25, iA016);
                }
                inspirationMultiCaptureState.A0J = ImmutableList.copyOf((Collection) arrayListA0u25);
                HashSet hashSetA0x9 = AnonymousClass001.A0x();
                int i57 = parcel.readInt();
                for (int i58 = 0; i58 < i57; i58++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x9);
                }
                inspirationMultiCaptureState.A0L = Collections.unmodifiableSet(hashSetA0x9);
                videoConversionConfiguration = inspirationMultiCaptureState;
                break;
            case 74:
                InspirationMusicStickerStyleModel inspirationMusicStickerStyleModel = new InspirationMusicStickerStyleModel();
                inspirationMusicStickerStyleModel.A03 = AbstractC50865Og0.A1Y(parcel, inspirationMusicStickerStyleModel);
                inspirationMusicStickerStyleModel.A00 = parcel.readInt();
                inspirationMusicStickerStyleModel.A01 = parcel.readInt();
                inspirationMusicStickerStyleModel.A02 = parcel.readInt();
                videoConversionConfiguration = inspirationMusicStickerStyleModel;
                break;
            case 75:
                InspirationNavigationState inspirationNavigationState = new InspirationNavigationState();
                int iA034 = ECI.A03(parcel, inspirationNavigationState);
                ArrayList arrayListA0u26 = AnonymousClass001.A0u(iA034);
                for (int i59 = 0; i59 < iA034; i59++) {
                    arrayListA0u26.add(PhW.values()[parcel.readInt()]);
                }
                inspirationNavigationState.A00 = ImmutableList.copyOf((Collection) arrayListA0u26);
                inspirationNavigationState.A01 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationNavigationState.A02 = C18P.A1T(parcel);
                inspirationNavigationState.A03 = C18P.A1T(parcel);
                inspirationNavigationState.A04 = C18P.A1T(parcel);
                inspirationNavigationState.A05 = C18P.A1T(parcel);
                inspirationNavigationState.A06 = C18P.A1T(parcel);
                inspirationNavigationState.A07 = ECI.A1Z(parcel);
                videoConversionConfiguration = inspirationNavigationState;
                break;
            case 76:
                InspirationPostAction inspirationPostAction = new InspirationPostAction();
                if (ECI.A03(parcel, inspirationPostAction) == 0) {
                    inspirationPostAction.A01 = null;
                } else {
                    inspirationPostAction.A01 = Pfm.values()[parcel.readInt()];
                }
                inspirationPostAction.A00 = parcel.readInt() != 0 ? EnumC52256PjB.values()[parcel.readInt()] : null;
                inspirationPostAction.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationPostAction.A04 = C18P.A1T(parcel);
                inspirationPostAction.A05 = C18P.A1T(parcel);
                inspirationPostAction.A06 = C18P.A1T(parcel);
                inspirationPostAction.A07 = C18P.A1T(parcel);
                inspirationPostAction.A08 = ECI.A1Y(parcel);
                HashSet hashSetA0x10 = AnonymousClass001.A0x();
                int i60 = parcel.readInt();
                for (int i61 = 0; i61 < i60; i61++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x10);
                }
                inspirationPostAction.A02 = Collections.unmodifiableSet(hashSetA0x10);
                videoConversionConfiguration = inspirationPostAction;
                break;
            case 77:
                InspirationPreviewBounds inspirationPreviewBounds = new InspirationPreviewBounds();
                if (ECI.A03(parcel, inspirationPreviewBounds) == 0) {
                    inspirationPreviewBounds.A00 = null;
                } else {
                    inspirationPreviewBounds.A00 = AbstractC50864Ofz.A0b(parcel);
                }
                inspirationPreviewBounds.A01 = parcel.readInt() != 0 ? AbstractC50864Ofz.A0b(parcel) : null;
                HashSet hashSetA0x11 = AnonymousClass001.A0x();
                int i62 = parcel.readInt();
                for (int i63 = 0; i63 < i62; i63++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x11);
                }
                inspirationPreviewBounds.A02 = Collections.unmodifiableSet(hashSetA0x11);
                videoConversionConfiguration = inspirationPreviewBounds;
                break;
            case 78:
                InspirationPublishState inspirationPublishState = new InspirationPublishState();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(inspirationPublishState);
                inspirationPublishState.A04 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationPublishState.A05 = C18P.A1T(parcel);
                inspirationPublishState.A06 = C18P.A1T(parcel);
                inspirationPublishState.A07 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationPublishState.A01 = null;
                } else {
                    inspirationPublishState.A01 = (PendingStoryShortcutAudience) parcel.readParcelable(classLoaderA0Q8);
                }
                inspirationPublishState.A00 = parcel.readInt() != 0 ? (InspirationPostAction) parcel.readParcelable(classLoaderA0Q8) : null;
                inspirationPublishState.A02 = parcel.readString();
                inspirationPublishState.A08 = ECI.A1Y(parcel);
                HashSet hashSetA0x12 = AnonymousClass001.A0x();
                int i64 = parcel.readInt();
                for (int i65 = 0; i65 < i64; i65++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x12);
                }
                inspirationPublishState.A03 = Collections.unmodifiableSet(hashSetA0x12);
                videoConversionConfiguration = inspirationPublishState;
                break;
            case 79:
                InspirationState inspirationState = new InspirationState();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(inspirationState);
                if (parcel.readInt() == 0) {
                    inspirationState.A0S = null;
                } else {
                    inspirationState.A0S = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0M = null;
                } else {
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    int i66 = parcel.readInt();
                    for (int i67 = 0; i67 < i66; i67++) {
                        mapA0w3.put(parcel.readString(), parcel.readParcelable(classLoaderA0Q9));
                    }
                    inspirationState.A0M = ImmutableMap.copyOf((Map) mapA0w3);
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0H = null;
                } else {
                    inspirationState.A0H = (AudioTrackParams) AudioTrackParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0G = null;
                } else {
                    inspirationState.A0G = (VideoTrimParams) VideoTrimParams.CREATOR.createFromParcel(parcel);
                }
                int i68 = parcel.readInt();
                ArrayList arrayListA0u27 = AnonymousClass001.A0u(i68);
                int iA027 = 0;
                while (iA027 < i68) {
                    iA027 = ECI.A02(parcel, InspirationOverlayParamsHolder.CREATOR, arrayListA0u27, iA027);
                }
                inspirationState.A0I = ImmutableList.copyOf((Collection) arrayListA0u27);
                int i69 = parcel.readInt();
                ArrayList arrayListA0u28 = AnonymousClass001.A0u(i69);
                int iA028 = 0;
                while (iA028 < i69) {
                    iA028 = ECI.A02(parcel, InspirationOverlayParamsHolder.CREATOR, arrayListA0u28, iA028);
                }
                inspirationState.A0J = ImmutableList.copyOf((Collection) arrayListA0u28);
                inspirationState.A01 = parcel.readInt();
                inspirationState.A02 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationState.A09 = null;
                } else {
                    inspirationState.A09 = Pdj.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0T = null;
                } else {
                    inspirationState.A0T = parcel.readString();
                }
                inspirationState.A0U = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationState.A08 = null;
                } else {
                    inspirationState.A08 = PhY.values()[parcel.readInt()];
                }
                inspirationState.A0e = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationState.A0f = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationState.A0Q = null;
                } else {
                    inspirationState.A0Q = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0R = null;
                } else {
                    inspirationState.A0R = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0N = null;
                } else {
                    HashMap mapA0w4 = AnonymousClass001.A0w();
                    int i70 = parcel.readInt();
                    for (int i71 = 0; i71 < i70; i71++) {
                        mapA0w4.put(parcel.readString(), parcel.readParcelable(classLoaderA0Q9));
                    }
                    inspirationState.A0N = ImmutableMap.copyOf((Map) mapA0w4);
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0O = null;
                } else {
                    HashMap mapA0w5 = AnonymousClass001.A0w();
                    int i72 = parcel.readInt();
                    for (int i73 = 0; i73 < i72; i73++) {
                        mapA0w5.put(parcel.readString(), InspirationTimedElementParams.CREATOR.createFromParcel(parcel));
                    }
                    inspirationState.A0O = ImmutableMap.copyOf((Map) mapA0w5);
                }
                inspirationState.A0g = C18P.A1T(parcel);
                inspirationState.A0h = C18P.A1T(parcel);
                inspirationState.A0i = C18P.A1T(parcel);
                inspirationState.A0j = C18P.A1T(parcel);
                inspirationState.A0k = C18P.A1T(parcel);
                inspirationState.A0l = C18P.A1T(parcel);
                inspirationState.A0m = C18P.A1T(parcel);
                inspirationState.A0n = C18P.A1T(parcel);
                inspirationState.A0o = C18P.A1T(parcel);
                inspirationState.A0p = C18P.A1T(parcel);
                inspirationState.A0q = C18P.A1T(parcel);
                inspirationState.A0r = C18P.A1T(parcel);
                inspirationState.A0s = C18P.A1T(parcel);
                inspirationState.A0t = C18P.A1T(parcel);
                inspirationState.A0u = C18P.A1T(parcel);
                inspirationState.A0v = C18P.A1T(parcel);
                inspirationState.A0w = C18P.A1T(parcel);
                inspirationState.A0x = C18P.A1T(parcel);
                inspirationState.A0y = C18P.A1T(parcel);
                inspirationState.A0z = C18P.A1T(parcel);
                inspirationState.A10 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationState.A0P = null;
                } else {
                    inspirationState.A0P = Boolean.valueOf(C18P.A1T(parcel));
                }
                inspirationState.A0V = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationState.A0A = null;
                } else {
                    inspirationState.A0A = EnumC52189Peu.values()[parcel.readInt()];
                }
                inspirationState.A03 = parcel.readInt();
                int i74 = parcel.readInt();
                ArrayList arrayListA0u29 = AnonymousClass001.A0u(i74);
                int iA029 = 0;
                while (iA029 < i74) {
                    iA029 = ECI.A02(parcel, MusicTrackParams.CREATOR, arrayListA0u29, iA029);
                }
                inspirationState.A0K = ImmutableList.copyOf((Collection) arrayListA0u29);
                inspirationState.A00 = parcel.readFloat();
                inspirationState.A04 = parcel.readInt();
                inspirationState.A11 = C18P.A1T(parcel);
                inspirationState.A12 = C18P.A1T(parcel);
                inspirationState.A13 = C18P.A1T(parcel);
                inspirationState.A14 = ECI.A1Y(parcel);
                inspirationState.A05 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationState.A0W = null;
                } else {
                    inspirationState.A0W = parcel.readString();
                }
                int i75 = parcel.readInt();
                ArrayList arrayListA0u30 = AnonymousClass001.A0u(i75);
                int iA0210 = 0;
                while (iA0210 < i75) {
                    iA0210 = ECI.A02(parcel, ComposerTaggedUser.CREATOR, arrayListA0u30, iA0210);
                }
                inspirationState.A0L = ImmutableList.copyOf((Collection) arrayListA0u30);
                if (parcel.readInt() == 0) {
                    inspirationState.A0X = null;
                } else {
                    inspirationState.A0X = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0F = null;
                } else {
                    inspirationState.A0F = EnumC52160Pdn.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0Y = null;
                } else {
                    inspirationState.A0Y = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0Z = null;
                } else {
                    inspirationState.A0Z = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0a = null;
                } else {
                    inspirationState.A0a = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0D = null;
                } else {
                    inspirationState.A0D = (InspirationTimelineEditorBackupData) parcel.readParcelable(classLoaderA0Q9);
                }
                inspirationState.A06 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationState.A0C = null;
                } else {
                    inspirationState.A0C = (InspirationTTSVoiceType) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0b = null;
                } else {
                    inspirationState.A0b = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0c = null;
                } else {
                    inspirationState.A0c = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0E = null;
                } else {
                    inspirationState.A0E = (InspirationVideoEditingData) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    inspirationState.A0B = null;
                } else {
                    inspirationState.A0B = PfA.values()[parcel.readInt()];
                }
                inspirationState.A07 = parcel.readInt() != 0 ? (CrossPostingMetadata) CrossPostingMetadata.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x13 = AnonymousClass001.A0x();
                int i76 = parcel.readInt();
                for (int i77 = 0; i77 < i76; i77++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x13);
                }
                inspirationState.A0d = Collections.unmodifiableSet(hashSetA0x13);
                videoConversionConfiguration = inspirationState;
                break;
            case 80:
                InspirationStaticStickerModel inspirationStaticStickerModel = new InspirationStaticStickerModel();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(inspirationStaticStickerModel);
                inspirationStaticStickerModel.A02 = parcel.readString();
                inspirationStaticStickerModel.A03 = parcel.readString();
                int i78 = parcel.readInt();
                ArrayList arrayListA0u31 = AnonymousClass001.A0u(i78);
                int iA017 = 0;
                while (iA017 < i78) {
                    iA017 = C18O.A01(parcel, classLoaderA0Q10, arrayListA0u31, iA017);
                }
                inspirationStaticStickerModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u31);
                inspirationStaticStickerModel.A04 = ECJ.A0h(parcel);
                int i79 = parcel.readInt();
                ArrayList arrayListA0u32 = AnonymousClass001.A0u(i79);
                for (int i80 = 0; i80 < i79; i80++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u32);
                }
                inspirationStaticStickerModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u32);
                videoConversionConfiguration = inspirationStaticStickerModel;
                break;
            case 81:
                InspirationStickerAssetModel inspirationStickerAssetModel = new InspirationStickerAssetModel();
                inspirationStickerAssetModel.A02 = ECI.A0x(parcel, inspirationStickerAssetModel);
                inspirationStickerAssetModel.A00 = parcel.readDouble();
                inspirationStickerAssetModel.A01 = parcel.readDouble();
                inspirationStickerAssetModel.A03 = ECJ.A0h(parcel);
                inspirationStickerAssetModel.A04 = parcel.readString();
                videoConversionConfiguration = inspirationStickerAssetModel;
                break;
            case 82:
                InspirationStickerInventory inspirationStickerInventory = new InspirationStickerInventory();
                ClassLoader classLoaderA0Q11 = C18O.A0Q(inspirationStickerInventory);
                int iA018 = 0;
                if (parcel.readInt() == 0) {
                    inspirationStickerInventory.A01 = null;
                } else {
                    int i81 = parcel.readInt();
                    ArrayList arrayListA0u33 = AnonymousClass001.A0u(i81);
                    int iA019 = 0;
                    while (iA019 < i81) {
                        iA019 = C18O.A01(parcel, classLoaderA0Q11, arrayListA0u33, iA019);
                    }
                    inspirationStickerInventory.A01 = ImmutableList.copyOf((Collection) arrayListA0u33);
                }
                int i82 = parcel.readInt();
                ArrayList arrayListA0u34 = AnonymousClass001.A0u(i82);
                int iA0211 = 0;
                while (iA0211 < i82) {
                    iA0211 = ECI.A02(parcel, ReactionStickerModel.CREATOR, arrayListA0u34, iA0211);
                }
                inspirationStickerInventory.A02 = ImmutableList.copyOf((Collection) arrayListA0u34);
                int i83 = parcel.readInt();
                ArrayList arrayListA0u35 = AnonymousClass001.A0u(i83);
                int iA0110 = 0;
                while (iA0110 < i83) {
                    iA0110 = C18O.A01(parcel, classLoaderA0Q11, arrayListA0u35, iA0110);
                }
                inspirationStickerInventory.A03 = ImmutableList.copyOf((Collection) arrayListA0u35);
                inspirationStickerInventory.A00 = parcel.readInt() != 0 ? (SubscribeStickerModel) parcel.readParcelable(classLoaderA0Q11) : null;
                int i84 = parcel.readInt();
                ArrayList arrayListA0u36 = AnonymousClass001.A0u(i84);
                int iA0111 = 0;
                while (iA0111 < i84) {
                    iA0111 = C18O.A01(parcel, classLoaderA0Q11, arrayListA0u36, iA0111);
                }
                inspirationStickerInventory.A04 = ImmutableList.copyOf((Collection) arrayListA0u36);
                int i85 = parcel.readInt();
                ArrayList arrayListA0u37 = AnonymousClass001.A0u(i85);
                while (iA018 < i85) {
                    iA018 = C18O.A01(parcel, classLoaderA0Q11, arrayListA0u37, iA018);
                }
                inspirationStickerInventory.A05 = ImmutableList.copyOf((Collection) arrayListA0u37);
                videoConversionConfiguration = inspirationStickerInventory;
                break;
            case 83:
                InspirationTTSParams inspirationTTSParams = new InspirationTTSParams();
                ClassLoader classLoaderA0Q12 = C18O.A0Q(inspirationTTSParams);
                inspirationTTSParams.A02 = parcel.readString();
                inspirationTTSParams.A00 = parcel.readInt();
                inspirationTTSParams.A01 = parcel.readInt() == 0 ? null : (InspirationTTSVoiceType) parcel.readParcelable(classLoaderA0Q12);
                inspirationTTSParams.A03 = parcel.readString();
                HashSet hashSetA0x14 = AnonymousClass001.A0x();
                int i86 = parcel.readInt();
                for (int i87 = 0; i87 < i86; i87++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x14);
                }
                inspirationTTSParams.A04 = Collections.unmodifiableSet(hashSetA0x14);
                videoConversionConfiguration = inspirationTTSParams;
                break;
            case 84:
                InspirationTTSVoiceType inspirationTTSVoiceType = new InspirationTTSVoiceType();
                if (ECI.A03(parcel, inspirationTTSVoiceType) == 0) {
                    inspirationTTSVoiceType.A00 = null;
                } else {
                    inspirationTTSVoiceType.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationTTSVoiceType.A01 = null;
                } else {
                    inspirationTTSVoiceType.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationTTSVoiceType.A02 = null;
                } else {
                    inspirationTTSVoiceType.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationTTSVoiceType.A03 = null;
                } else {
                    inspirationTTSVoiceType.A03 = parcel.readString();
                }
                inspirationTTSVoiceType.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationTTSVoiceType.A05 = parcel.readString();
                inspirationTTSVoiceType.A06 = C18P.A0j(parcel);
                videoConversionConfiguration = inspirationTTSVoiceType;
                break;
            case 85:
                InspirationTimelineEditorBackupData inspirationTimelineEditorBackupData = new InspirationTimelineEditorBackupData();
                ClassLoader classLoaderA0Q13 = C18O.A0Q(inspirationTimelineEditorBackupData);
                if (parcel.readInt() == 0) {
                    inspirationTimelineEditorBackupData.A02 = null;
                } else {
                    int i88 = parcel.readInt();
                    ArrayList arrayListA0u38 = AnonymousClass001.A0u(i88);
                    int iA0212 = 0;
                    while (iA0212 < i88) {
                        iA0212 = ECI.A02(parcel, InspirationOverlayParamsHolder.CREATOR, arrayListA0u38, iA0212);
                    }
                    inspirationTimelineEditorBackupData.A02 = ImmutableList.copyOf((Collection) arrayListA0u38);
                }
                if (parcel.readInt() == 0) {
                    inspirationTimelineEditorBackupData.A00 = null;
                } else {
                    inspirationTimelineEditorBackupData.A00 = (InspirationMultiCaptureState) parcel.readParcelable(classLoaderA0Q13);
                }
                inspirationTimelineEditorBackupData.A01 = parcel.readInt() != 0 ? (InspirationVideoEditingData) parcel.readParcelable(classLoaderA0Q13) : null;
                videoConversionConfiguration = inspirationTimelineEditorBackupData;
                break;
            case 86:
                InspirationVideoCropParams inspirationVideoCropParams = new InspirationVideoCropParams();
                AbstractC22353AkE.A1T(inspirationVideoCropParams);
                inspirationVideoCropParams.A01 = parcel.readFloat();
                inspirationVideoCropParams.A02 = parcel.readFloat();
                inspirationVideoCropParams.A03 = parcel.readFloat();
                inspirationVideoCropParams.A04 = parcel.readFloat();
                inspirationVideoCropParams.A05 = parcel.readFloat();
                inspirationVideoCropParams.A06 = parcel.readFloat();
                inspirationVideoCropParams.A00 = parcel.readDouble();
                inspirationVideoCropParams.A07 = parcel.readFloat();
                videoConversionConfiguration = inspirationVideoCropParams;
                break;
            case 87:
                InspirationVideoEditingData inspirationVideoEditingData = new InspirationVideoEditingData();
                if (ECI.A03(parcel, inspirationVideoEditingData) == 0) {
                    inspirationVideoEditingData.A00 = null;
                } else {
                    inspirationVideoEditingData.A00 = (InspirationCaptionStickerInfo) InspirationCaptionStickerInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A04 = null;
                } else {
                    inspirationVideoEditingData.A04 = (AudioTrackParams) AudioTrackParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A07 = null;
                } else {
                    HashMap mapA0w6 = AnonymousClass001.A0w();
                    int i89 = parcel.readInt();
                    for (int i90 = 0; i90 < i89; i90++) {
                        mapA0w6.put(parcel.readString(), TextAudioMVAFileRefs.CREATOR.createFromParcel(parcel));
                    }
                    inspirationVideoEditingData.A07 = ImmutableMap.copyOf((Map) mapA0w6);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A0A = null;
                } else {
                    inspirationVideoEditingData.A0A = AbstractC44811L6q.A0R(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A0C = null;
                } else {
                    inspirationVideoEditingData.A0C = parcel.readString();
                }
                HashMap mapA0w7 = AnonymousClass001.A0w();
                int i91 = parcel.readInt();
                for (int i92 = 0; i92 < i91; i92++) {
                    mapA0w7.put(parcel.readString(), AudioTranscriptionParam.CREATOR.createFromParcel(parcel));
                }
                inspirationVideoEditingData.A08 = ImmutableMap.copyOf((Map) mapA0w7);
                inspirationVideoEditingData.A0D = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationVideoEditingData.A0E = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A01 = null;
                } else {
                    inspirationVideoEditingData.A01 = (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                }
                inspirationVideoEditingData.A0F = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A02 = null;
                } else {
                    inspirationVideoEditingData.A02 = (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A09 = null;
                } else {
                    HashMap mapA0w8 = AnonymousClass001.A0w();
                    int i93 = parcel.readInt();
                    for (int i94 = 0; i94 < i93; i94++) {
                        mapA0w8.put(parcel.readString(), TextAudioMVAFileRefs.CREATOR.createFromParcel(parcel));
                    }
                    inspirationVideoEditingData.A09 = ImmutableMap.copyOf((Map) mapA0w8);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A05 = null;
                } else {
                    inspirationVideoEditingData.A05 = (AudioTrackParams) AudioTrackParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A03 = null;
                } else {
                    inspirationVideoEditingData.A03 = (VideoTrimParams) VideoTrimParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoEditingData.A0B = null;
                } else {
                    inspirationVideoEditingData.A0B = AbstractC44811L6q.A0R(parcel);
                }
                inspirationVideoEditingData.A06 = parcel.readInt() != 0 ? (AudioTrackParams) AudioTrackParams.CREATOR.createFromParcel(parcel) : null;
                videoConversionConfiguration = inspirationVideoEditingData;
                break;
            case 88:
                InspirationVideoPlaybackState inspirationVideoPlaybackState = new InspirationVideoPlaybackState();
                inspirationVideoPlaybackState.A01 = AnonymousClass001.A1P(ECI.A03(parcel, inspirationVideoPlaybackState), 1);
                inspirationVideoPlaybackState.A00 = parcel.readInt();
                inspirationVideoPlaybackState.A02 = C18P.A1T(parcel);
                inspirationVideoPlaybackState.A03 = ECI.A1Z(parcel);
                videoConversionConfiguration = inspirationVideoPlaybackState;
                break;
            case 89:
                InspirationVideoSegment inspirationVideoSegment = new InspirationVideoSegment();
                ClassLoader classLoaderA0Q14 = C18O.A0Q(inspirationVideoSegment);
                HashMap mapA0w9 = AnonymousClass001.A0w();
                int i95 = parcel.readInt();
                for (int i96 = 0; i96 < i95; i96++) {
                    mapA0w9.put(parcel.readString(), AudioTranscriptionParam.CREATOR.createFromParcel(parcel));
                }
                inspirationVideoSegment.A0H = ImmutableMap.copyOf((Map) mapA0w9);
                inspirationVideoSegment.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A07 = null;
                } else {
                    inspirationVideoSegment.A07 = AbstractC50863Ofy.A0T(parcel);
                }
                inspirationVideoSegment.A00 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0A = null;
                } else {
                    inspirationVideoSegment.A0A = AbstractC50866Og1.A0T(parcel);
                }
                inspirationVideoSegment.A0P = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0L = null;
                } else {
                    inspirationVideoSegment.A0L = parcel.readString();
                }
                inspirationVideoSegment.A0Q = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A05 = null;
                } else {
                    inspirationVideoSegment.A05 = AbstractC50866Og1.A0N(parcel);
                }
                inspirationVideoSegment.A0R = C18P.A1T(parcel);
                inspirationVideoSegment.A0S = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0I = null;
                } else {
                    inspirationVideoSegment.A0I = Boolean.valueOf(C18P.A1T(parcel));
                }
                inspirationVideoSegment.A0T = C18P.A1T(parcel);
                inspirationVideoSegment.A0U = C18P.A1T(parcel);
                inspirationVideoSegment.A0V = C18P.A1T(parcel);
                inspirationVideoSegment.A0W = C18P.A1T(parcel);
                inspirationVideoSegment.A0X = C18P.A1T(parcel);
                inspirationVideoSegment.A0Y = C18P.A1T(parcel);
                inspirationVideoSegment.A0Z = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0B = null;
                } else {
                    inspirationVideoSegment.A0B = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0C = null;
                } else {
                    inspirationVideoSegment.A0C = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A08 = null;
                } else {
                    inspirationVideoSegment.A08 = AbstractC50863Ofy.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A04 = null;
                } else {
                    inspirationVideoSegment.A04 = (InspirationEffectWithSource) parcel.readParcelable(classLoaderA0Q14);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0E = null;
                } else {
                    inspirationVideoSegment.A0E = (VideoTrimParams) VideoTrimParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0J = null;
                } else {
                    inspirationVideoSegment.A0J = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0K = null;
                } else {
                    inspirationVideoSegment.A0K = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0M = null;
                } else {
                    inspirationVideoSegment.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0N = null;
                } else {
                    inspirationVideoSegment.A0N = parcel.readString();
                }
                inspirationVideoSegment.A02 = parcel.readInt();
                inspirationVideoSegment.A03 = parcel.readInt();
                int i97 = parcel.readInt();
                ArrayList arrayListA0u39 = AnonymousClass001.A0u(i97);
                int iA0112 = 0;
                while (iA0112 < i97) {
                    iA0112 = C18O.A01(parcel, classLoaderA0Q14, arrayListA0u39, iA0112);
                }
                inspirationVideoSegment.A0G = ImmutableList.copyOf((Collection) arrayListA0u39);
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0D = null;
                } else {
                    inspirationVideoSegment.A0D = (MetaGalleryMetadata) MetaGalleryMetadata.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A06 = null;
                } else {
                    inspirationVideoSegment.A06 = (VideoSegmentContext) parcel.readParcelable(classLoaderA0Q14);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoSegment.A0F = null;
                } else {
                    inspirationVideoSegment.A0F = (VideoTrimParams) VideoTrimParams.CREATOR.createFromParcel(parcel);
                }
                inspirationVideoSegment.A09 = parcel.readInt() != 0 ? AbstractC50863Ofy.A0T(parcel) : null;
                HashSet hashSetA0x15 = AnonymousClass001.A0x();
                int i98 = parcel.readInt();
                for (int i99 = 0; i99 < i98; i99++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x15);
                }
                inspirationVideoSegment.A0O = Collections.unmodifiableSet(hashSetA0x15);
                videoConversionConfiguration = inspirationVideoSegment;
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                InspirationVideoTemplate inspirationVideoTemplate = new InspirationVideoTemplate();
                ClassLoader classLoaderA0Q15 = C18O.A0Q(inspirationVideoTemplate);
                int iA0113 = 0;
                ImmutableList immutableListCopyOf2 = null;
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A02 = null;
                } else {
                    int i100 = parcel.readInt();
                    ArrayList arrayListA0u40 = AnonymousClass001.A0u(i100);
                    int iA0114 = 0;
                    while (iA0114 < i100) {
                        iA0114 = C18O.A01(parcel, classLoaderA0Q15, arrayListA0u40, iA0114);
                    }
                    inspirationVideoTemplate.A02 = ImmutableList.copyOf((Collection) arrayListA0u40);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A04 = null;
                } else {
                    inspirationVideoTemplate.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A00 = null;
                } else {
                    inspirationVideoTemplate.A00 = (CxpDownstreamUseXpostMetadata) parcel.readParcelable(classLoaderA0Q15);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A05 = null;
                } else {
                    inspirationVideoTemplate.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A06 = null;
                } else {
                    inspirationVideoTemplate.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A07 = null;
                } else {
                    inspirationVideoTemplate.A07 = parcel.readString();
                }
                inspirationVideoTemplate.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A09 = null;
                } else {
                    inspirationVideoTemplate.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A0A = null;
                } else {
                    inspirationVideoTemplate.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A0B = null;
                } else {
                    inspirationVideoTemplate.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplate.A01 = null;
                } else {
                    inspirationVideoTemplate.A01 = (Ll7) NQ3.A01(parcel);
                }
                if (parcel.readInt() != 0) {
                    int i101 = parcel.readInt();
                    ArrayList arrayListA0u41 = AnonymousClass001.A0u(i101);
                    while (iA0113 < i101) {
                        iA0113 = C18O.A01(parcel, classLoaderA0Q15, arrayListA0u41, iA0113);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u41);
                }
                inspirationVideoTemplate.A03 = immutableListCopyOf2;
                videoConversionConfiguration = inspirationVideoTemplate;
                break;
            case 91:
                InspirationVideoTemplateAudioTrack inspirationVideoTemplateAudioTrack = new InspirationVideoTemplateAudioTrack();
                ClassLoader classLoaderA0Q16 = C18O.A0Q(inspirationVideoTemplateAudioTrack);
                int i102 = parcel.readInt();
                ArrayList arrayListA0u42 = AnonymousClass001.A0u(i102);
                int iA0115 = 0;
                int iA0116 = 0;
                while (iA0116 < i102) {
                    iA0116 = C18O.A01(parcel, classLoaderA0Q16, arrayListA0u42, iA0116);
                }
                inspirationVideoTemplateAudioTrack.A00 = ImmutableList.copyOf((Collection) arrayListA0u42);
                int i103 = parcel.readInt();
                ArrayList arrayListA0u43 = AnonymousClass001.A0u(i103);
                while (iA0115 < i103) {
                    iA0115 = C18O.A01(parcel, classLoaderA0Q16, arrayListA0u43, iA0115);
                }
                inspirationVideoTemplateAudioTrack.A01 = ImmutableList.copyOf((Collection) arrayListA0u43);
                videoConversionConfiguration = inspirationVideoTemplateAudioTrack;
                break;
            case 92:
                InspirationVideoTemplateMusicAudioClip inspirationVideoTemplateMusicAudioClip = new InspirationVideoTemplateMusicAudioClip();
                inspirationVideoTemplateMusicAudioClip.A00 = ECI.A03(parcel, inspirationVideoTemplateMusicAudioClip);
                inspirationVideoTemplateMusicAudioClip.A02 = parcel.readString();
                inspirationVideoTemplateMusicAudioClip.A03 = parcel.readString();
                inspirationVideoTemplateMusicAudioClip.A01 = parcel.readInt();
                videoConversionConfiguration = inspirationVideoTemplateMusicAudioClip;
                break;
            case 93:
                InspirationVideoTemplateOriginalAudioClip inspirationVideoTemplateOriginalAudioClip = new InspirationVideoTemplateOriginalAudioClip();
                inspirationVideoTemplateOriginalAudioClip.A00 = ECI.A03(parcel, inspirationVideoTemplateOriginalAudioClip);
                inspirationVideoTemplateOriginalAudioClip.A02 = parcel.readString();
                inspirationVideoTemplateOriginalAudioClip.A03 = parcel.readString();
                inspirationVideoTemplateOriginalAudioClip.A01 = parcel.readInt();
                videoConversionConfiguration = inspirationVideoTemplateOriginalAudioClip;
                break;
            case 94:
                InspirationVideoTemplateTransitionContext inspirationVideoTemplateTransitionContext = new InspirationVideoTemplateTransitionContext();
                if (ECI.A03(parcel, inspirationVideoTemplateTransitionContext) == 0) {
                    inspirationVideoTemplateTransitionContext.A01 = null;
                } else {
                    inspirationVideoTemplateTransitionContext.A01 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplateTransitionContext.A02 = null;
                } else {
                    inspirationVideoTemplateTransitionContext.A02 = AbstractC93744aC.A0W(parcel);
                }
                inspirationVideoTemplateTransitionContext.A00 = parcel.readInt() != 0 ? PhA.values()[parcel.readInt()] : null;
                HashSet hashSetA0x16 = AnonymousClass001.A0x();
                int i104 = parcel.readInt();
                for (int i105 = 0; i105 < i104; i105++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x16);
                }
                inspirationVideoTemplateTransitionContext.A03 = Collections.unmodifiableSet(hashSetA0x16);
                videoConversionConfiguration = inspirationVideoTemplateTransitionContext;
                break;
            case 95:
                InspirationVideoTemplateVideoAREffect inspirationVideoTemplateVideoAREffect = new InspirationVideoTemplateVideoAREffect();
                if (ECI.A03(parcel, inspirationVideoTemplateVideoAREffect) == 0) {
                    inspirationVideoTemplateVideoAREffect.A00 = null;
                } else {
                    inspirationVideoTemplateVideoAREffect.A00 = parcel.readString();
                }
                inspirationVideoTemplateVideoAREffect.A01 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplateVideoAREffect.A02 = null;
                } else {
                    inspirationVideoTemplateVideoAREffect.A02 = parcel.readString();
                }
                inspirationVideoTemplateVideoAREffect.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationVideoTemplateVideoAREffect.A04 = C18P.A0j(parcel);
                videoConversionConfiguration = inspirationVideoTemplateVideoAREffect;
                break;
            case 96:
                InspirationVideoTemplateVideoClip inspirationVideoTemplateVideoClip = new InspirationVideoTemplateVideoClip();
                ClassLoader classLoaderA0Q17 = C18O.A0Q(inspirationVideoTemplateVideoClip);
                int i106 = parcel.readInt();
                ArrayList arrayListA0u44 = AnonymousClass001.A0u(i106);
                int iA0117 = 0;
                int iA0118 = 0;
                while (iA0118 < i106) {
                    iA0118 = C18O.A01(parcel, classLoaderA0Q17, arrayListA0u44, iA0118);
                }
                inspirationVideoTemplateVideoClip.A01 = ImmutableList.copyOf((Collection) arrayListA0u44);
                inspirationVideoTemplateVideoClip.A00 = parcel.readInt();
                int i107 = parcel.readInt();
                ArrayList arrayListA0u45 = AnonymousClass001.A0u(i107);
                while (iA0117 < i107) {
                    iA0117 = C18O.A01(parcel, classLoaderA0Q17, arrayListA0u45, iA0117);
                }
                inspirationVideoTemplateVideoClip.A02 = ImmutableList.copyOf((Collection) arrayListA0u45);
                videoConversionConfiguration = inspirationVideoTemplateVideoClip;
                break;
            case 97:
                InspirationVideoTemplateVideoIGLUEffect inspirationVideoTemplateVideoIGLUEffect = new InspirationVideoTemplateVideoIGLUEffect();
                ClassLoader classLoaderA0Q18 = C18O.A0Q(inspirationVideoTemplateVideoIGLUEffect);
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplateVideoIGLUEffect.A05 = null;
                } else {
                    inspirationVideoTemplateVideoIGLUEffect.A05 = AbstractC93744aC.A0W(parcel);
                }
                inspirationVideoTemplateVideoIGLUEffect.A06 = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplateVideoIGLUEffect.A03 = null;
                } else {
                    inspirationVideoTemplateVideoIGLUEffect.A03 = Pe3.values()[parcel.readInt()];
                }
                inspirationVideoTemplateVideoIGLUEffect.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplateVideoIGLUEffect.A07 = null;
                } else {
                    inspirationVideoTemplateVideoIGLUEffect.A07 = parcel.readString();
                }
                int i108 = parcel.readInt();
                ArrayList arrayListA0u46 = AnonymousClass001.A0u(i108);
                int iA0119 = 0;
                while (iA0119 < i108) {
                    iA0119 = C18O.A01(parcel, classLoaderA0Q18, arrayListA0u46, iA0119);
                }
                inspirationVideoTemplateVideoIGLUEffect.A04 = ImmutableList.copyOf((Collection) arrayListA0u46);
                if (parcel.readInt() == 0) {
                    inspirationVideoTemplateVideoIGLUEffect.A08 = null;
                } else {
                    inspirationVideoTemplateVideoIGLUEffect.A08 = parcel.readString();
                }
                inspirationVideoTemplateVideoIGLUEffect.A01 = parcel.readInt();
                inspirationVideoTemplateVideoIGLUEffect.A02 = parcel.readInt() != 0 ? (InspirationVideoTemplateTransitionContext) parcel.readParcelable(classLoaderA0Q18) : null;
                HashSet hashSetA0x17 = AnonymousClass001.A0x();
                int i109 = parcel.readInt();
                for (int i110 = 0; i110 < i109; i110++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x17);
                }
                inspirationVideoTemplateVideoIGLUEffect.A09 = Collections.unmodifiableSet(hashSetA0x17);
                videoConversionConfiguration = inspirationVideoTemplateVideoIGLUEffect;
                break;
            case 98:
                InspirationVideoTemplateVideoIGLUEffectProperty inspirationVideoTemplateVideoIGLUEffectProperty = new InspirationVideoTemplateVideoIGLUEffectProperty();
                ClassLoader classLoaderA0Q19 = C18O.A0Q(inspirationVideoTemplateVideoIGLUEffectProperty);
                inspirationVideoTemplateVideoIGLUEffectProperty.A01 = parcel.readInt() == 0 ? null : AbstractC44811L6q.A0R(parcel);
                int i111 = parcel.readInt();
                ArrayList arrayListA0u47 = AnonymousClass001.A0u(i111);
                int iA0120 = 0;
                while (iA0120 < i111) {
                    iA0120 = C18O.A01(parcel, classLoaderA0Q19, arrayListA0u47, iA0120);
                }
                inspirationVideoTemplateVideoIGLUEffectProperty.A00 = ImmutableList.copyOf((Collection) arrayListA0u47);
                inspirationVideoTemplateVideoIGLUEffectProperty.A02 = parcel.readString();
                videoConversionConfiguration = inspirationVideoTemplateVideoIGLUEffectProperty;
                break;
            case 99:
                InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe = new InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe();
                if (ECI.A03(parcel, inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe) == 0) {
                    inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A01 = null;
                } else {
                    inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A01 = EnumC52226Pgp.values()[parcel.readInt()];
                }
                inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A00 = parcel.readFloat();
                inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A02 = parcel.readInt() != 0 ? AbstractC44811L6q.A0R(parcel) : null;
                HashSet hashSetA0x18 = AnonymousClass001.A0x();
                int i112 = parcel.readInt();
                for (int i113 = 0; i113 < i112; i113++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x18);
                }
                inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe.A03 = Collections.unmodifiableSet(hashSetA0x18);
                videoConversionConfiguration = inspirationVideoTemplateVideoIGLUEffectPropertyKeyframe;
                break;
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AnonymousClass085.A00) {
        }
        return videoConversionConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1638:0x1aea A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable parcelable;
        ArrayList arrayListA0u;
        Integer num;
        Integer num2;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Integer num3;
        Integer num4;
        Integer num5;
        MJe mJe;
        Integer num6;
        String string;
        String string2;
        MJR mjr;
        Integer num7;
        MKE mkeValueOf;
        Pid pidValueOf;
        MKE mkeValueOf2;
        int i;
        int i2;
        IABHistoryInteractionEvent iABHistoryInteractionEvent;
        Parcelable apiErrorResult;
        Availability availability;
        int i3 = this.f3137$t;
        switch (i3) {
            case 0:
                FullName fullName = new FullName();
                fullName.A01 = parcel.readString();
                fullName.A03 = parcel.readString();
                fullName.A02 = parcel.readString();
                fullName.A00 = parcel.readString();
                parcelable = fullName;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                return apiErrorResult;
            case 1:
                GuidedActionItem guidedActionItem = new GuidedActionItem();
                guidedActionItem.A01 = C0RG.A00;
                guidedActionItem.A08 = parcel.readString();
                guidedActionItem.A05 = parcel.readString();
                guidedActionItem.A04 = parcel.readString();
                guidedActionItem.A03 = parcel.readString();
                guidedActionItem.A02 = parcel.readString();
                guidedActionItem.A0A = parcel.readString();
                guidedActionItem.A09 = parcel.readString();
                guidedActionItem.A00 = SXZ.values()[parcel.readInt()];
                guidedActionItem.A0B = AnonymousClass001.A1U(AbstractC93744aC.A0d(parcel, Boolean.class));
                guidedActionItem.A0C = AnonymousClass001.A1U(AbstractC93744aC.A0d(parcel, Boolean.class));
                guidedActionItem.A01 = AbstractC22359AkK.A0u(parcel, 6);
                guidedActionItem.A0E = AnonymousClass001.A1U(AbstractC93744aC.A0d(parcel, Boolean.class));
                guidedActionItem.A0D = AnonymousClass001.A1U(AbstractC93744aC.A0d(parcel, Boolean.class));
                guidedActionItem.A06 = parcel.readString();
                guidedActionItem.A07 = parcel.readString();
                apiErrorResult = guidedActionItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                apiErrorResult = new ApiErrorResult(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                C24750yX.A0G(parcel, 0);
                boolean zA1S = C18P.A1S(parcel);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                C24750yX.A0G(arrayListCreateStringArrayList, 2);
                Availability availability2 = new Availability();
                availability2.A01 = zA1S;
                availability2.A00 = arrayListCreateStringArrayList;
                availability = availability2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                C24750yX.A0G(parcel, 0);
                PaymentConfig paymentConfig = (PaymentConfig) PaymentConfig.CREATOR.createFromParcel(parcel);
                Availability availability3 = (Availability) Availability.CREATOR.createFromParcel(parcel);
                Object objCreateFromParcel = parcel.readInt() == 0 ? null : ReceiverInfo.CREATOR.createFromParcel(parcel);
                C18P.A1I(paymentConfig, availability3);
                CheckoutSetupPayload checkoutSetupPayload = new CheckoutSetupPayload();
                checkoutSetupPayload.A01 = paymentConfig;
                checkoutSetupPayload.A00 = availability3;
                checkoutSetupPayload.A02 = (ReceiverInfo) objCreateFromParcel;
                availability = checkoutSetupPayload;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                int iA01 = ECI.A01(parcel);
                int i4 = parcel.readInt();
                String string3 = parcel.readString();
                DisclaimerBodyUrlRanges disclaimerBodyUrlRanges = new DisclaimerBodyUrlRanges();
                disclaimerBodyUrlRanges.A01 = iA01;
                disclaimerBodyUrlRanges.A00 = i4;
                disclaimerBodyUrlRanges.A02 = string3;
                availability = disclaimerBodyUrlRanges;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                String strA15 = AbstractC165627oS.A15(parcel);
                if (parcel.readInt() == 0) {
                    arrayListA0u = null;
                } else {
                    int i5 = parcel.readInt();
                    arrayListA0u = AnonymousClass001.A0u(i5);
                    int iA02 = 0;
                    while (iA02 != i5) {
                        iA02 = ECI.A02(parcel, DisclaimerBodyUrlRanges.CREATOR, arrayListA0u, iA02);
                    }
                }
                DisclaimerText disclaimerText = new DisclaimerText();
                disclaimerText.A00 = strA15;
                disclaimerText.A01 = arrayListA0u;
                availability = disclaimerText;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                String strA152 = AbstractC165627oS.A15(parcel);
                if (strA152.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
                    num = C0RG.A00;
                } else if (strA152.equals("CUSTOM_IAB_FOR_1P_BWP")) {
                    num = C0RG.A01;
                } else if (strA152.equals("STANDARD_IAB")) {
                    num = C0RG.A0C;
                } else if (strA152.equals("BWI_STANDARD_IAB")) {
                    num = C0RG.A0N;
                } else {
                    if (!strA152.equals("SWX_NATIVE_PDP")) {
                        throw AnonymousClass001.A0L(strA152);
                    }
                    num = C0RG.A0Y;
                }
                String string4 = parcel.readString();
                if (string4.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
                    num2 = C0RG.A00;
                } else if (string4.equals("AMAZON")) {
                    num2 = C0RG.A01;
                } else if (string4.equals("JEST_E2E_AMAZON")) {
                    num2 = C0RG.A0C;
                } else if (string4.equals("LOWES")) {
                    num2 = C0RG.A0N;
                } else if (string4.equals("MELI")) {
                    num2 = C0RG.A0Y;
                } else if (string4.equals("NONE")) {
                    num2 = C0RG.A0j;
                } else if (string4.equals("SHEIN")) {
                    num2 = C0RG.A0u;
                } else if (string4.equals("SHOPEE_ID")) {
                    num2 = C0RG.A15;
                } else if (string4.equals("SHOPEE_MY")) {
                    num2 = C0RG.A1G;
                } else if (string4.equals("SHOPEE_PH")) {
                    num2 = C0RG.A1O;
                } else if (string4.equals("SHOPEE_SG")) {
                    num2 = C0RG.A02;
                } else if (string4.equals("SHOPEE_TH")) {
                    num2 = C0RG.A03;
                } else if (string4.equals("SHOPEE_TW")) {
                    num2 = C0RG.A04;
                } else if (string4.equals("SHOPEE_VN")) {
                    num2 = C0RG.A05;
                } else if (string4.equals("WALMART")) {
                    num2 = C0RG.A06;
                } else {
                    if (!string4.equals("ZALANDO")) {
                        throw AnonymousClass001.A0L(string4);
                    }
                    num2 = C0RG.A07;
                }
                String string5 = parcel.readString();
                Long lA0a = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                Integer numA0W = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                int i6 = parcel.readInt();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    AbstractC50866Og1.A16(parcel, linkedHashMap3);
                }
                C18P.A1I(num, num2);
                IABAdsBwIntegrationExtension iABAdsBwIntegrationExtension = new IABAdsBwIntegrationExtension();
                iABAdsBwIntegrationExtension.A01 = num;
                iABAdsBwIntegrationExtension.A02 = num2;
                iABAdsBwIntegrationExtension.A08 = string5;
                iABAdsBwIntegrationExtension.A03 = lA0a;
                iABAdsBwIntegrationExtension.A05 = string6;
                iABAdsBwIntegrationExtension.A04 = string7;
                iABAdsBwIntegrationExtension.A00 = numA0W;
                iABAdsBwIntegrationExtension.A06 = string8;
                iABAdsBwIntegrationExtension.A09 = string9;
                iABAdsBwIntegrationExtension.A07 = string10;
                iABAdsBwIntegrationExtension.A0A = linkedHashMap3;
                availability = iABAdsBwIntegrationExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                Integer numA0W2 = ECI.A01(parcel) == 0 ? null : AbstractC93744aC.A0W(parcel);
                int i8 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    arrayListA0u2.add(MJC.valueOf(parcel.readString()));
                }
                String string11 = parcel.readString();
                Integer numA0W3 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W4 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W5 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W6 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                String string12 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    linkedHashMap4.put(MJC.valueOf(parcel.readString()), DisclaimerText.CREATOR.createFromParcel(parcel));
                }
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IABAdsMetaCheckoutDataExtension iABAdsMetaCheckoutDataExtension = (IABAdsMetaCheckoutDataExtension) IABAdsMetaCheckoutDataExtension.CREATOR.createFromParcel(parcel);
                IABBwPExtension iABBwPExtension = (IABBwPExtension) C18O.A07(parcel, IABAdsContext.class);
                IgPromoAdsExtension igPromoAdsExtension = (IgPromoAdsExtension) (parcel.readInt() == 0 ? null : IgPromoAdsExtension.CREATOR.createFromParcel(parcel));
                ShopsExtensionData shopsExtensionData = (ShopsExtensionData) (parcel.readInt() == 0 ? null : ShopsExtensionData.CREATOR.createFromParcel(parcel));
                IABAdsMetaCheckoutPaymentsSDKDataExtension iABAdsMetaCheckoutPaymentsSDKDataExtension = (IABAdsMetaCheckoutPaymentsSDKDataExtension) (parcel.readInt() == 0 ? null : IABAdsMetaCheckoutPaymentsSDKDataExtension.CREATOR.createFromParcel(parcel));
                IABWatchAndBrowseWebToWAExtension iABWatchAndBrowseWebToWAExtension = (IABWatchAndBrowseWebToWAExtension) (parcel.readInt() == 0 ? null : IABWatchAndBrowseWebToWAExtension.CREATOR.createFromParcel(parcel));
                IABAdsBwIntegrationExtension iABAdsBwIntegrationExtension2 = (IABAdsBwIntegrationExtension) (parcel.readInt() == 0 ? null : IABAdsBwIntegrationExtension.CREATOR.createFromParcel(parcel));
                IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension = (IABPostClickPersonalizationDataExtension) (parcel.readInt() == 0 ? null : IABPostClickPersonalizationDataExtension.CREATOR.createFromParcel(parcel));
                IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension2 = (IABPostClickPersonalizationDataExtension) (parcel.readInt() == 0 ? null : IABPostClickPersonalizationDataExtension.CREATOR.createFromParcel(parcel));
                IABBwPayPalExtension iABBwPayPalExtension = (IABBwPayPalExtension) (parcel.readInt() == 0 ? null : IABBwPayPalExtension.CREATOR.createFromParcel(parcel));
                IABDynamicAdsExtension iABDynamicAdsExtension = (IABDynamicAdsExtension) (parcel.readInt() == 0 ? null : IABDynamicAdsExtension.CREATOR.createFromParcel(parcel));
                if (parcel.readInt() == 0) {
                    linkedHashMap = null;
                } else {
                    int i12 = parcel.readInt();
                    linkedHashMap = new LinkedHashMap(i12);
                    for (int i13 = 0; i13 != i12; i13++) {
                        AbstractC50866Og1.A16(parcel, linkedHashMap);
                    }
                }
                if (parcel.readInt() == 0) {
                    linkedHashMap2 = null;
                } else {
                    int i14 = parcel.readInt();
                    linkedHashMap2 = new LinkedHashMap(i14);
                    for (int i15 = 0; i15 != i14; i15++) {
                        linkedHashMap2.put(C18O.A07(parcel, IABAdsContext.class), C18O.A07(parcel, IABAdsContext.class));
                    }
                }
                apiErrorResult = new IABAdsContext((IABUIConfig) C18O.A07(parcel, IABAdsContext.class), iABAdsBwIntegrationExtension2, iABAdsMetaCheckoutDataExtension, iABAdsMetaCheckoutPaymentsSDKDataExtension, (IABAdsStateRestorationDataExtension) (parcel.readInt() == 0 ? null : IABAdsStateRestorationDataExtension.CREATOR.createFromParcel(parcel)), (IABAgenticSheetEntrypointPostClickDataExtension) (parcel.readInt() == 0 ? null : IABAgenticSheetEntrypointPostClickDataExtension.CREATOR.createFromParcel(parcel)), (IABBookmarkDataExtension) (parcel.readInt() == 0 ? null : IABBookmarkDataExtension.CREATOR.createFromParcel(parcel)), iABBwPayPalExtension, iABDynamicAdsExtension, iABPostClickPersonalizationDataExtension, iABPostClickPersonalizationDataExtension2, iABWatchAndBrowseWebToWAExtension, igPromoAdsExtension, shopsExtensionData, iABBwPExtension, numA0W2, numA0W3, numA0W4, numA0W5, numA0W6, string11, string12, string13, string14, parcel.readString(), parcel.readString(), arrayListA0u2, arrayListCreateStringArrayList2, linkedHashMap4, linkedHashMap, linkedHashMap2);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                C24750yX.A0G(parcel, 0);
                MetaCheckoutExperienceType metaCheckoutExperienceType = (MetaCheckoutExperienceType) MetaCheckoutExperienceType.CREATOR.createFromParcel(parcel);
                C24750yX.A0G(metaCheckoutExperienceType, 1);
                IABAdsMetaCheckoutDataExtension iABAdsMetaCheckoutDataExtension2 = new IABAdsMetaCheckoutDataExtension();
                iABAdsMetaCheckoutDataExtension2.A00 = metaCheckoutExperienceType;
                availability = iABAdsMetaCheckoutDataExtension2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                C24750yX.A0G(parcel, 0);
                CheckoutSetupPayload checkoutSetupPayload2 = (CheckoutSetupPayload) CheckoutSetupPayload.CREATOR.createFromParcel(parcel);
                String string15 = parcel.readString();
                C24750yX.A0G(checkoutSetupPayload2, 1);
                IABAdsMetaCheckoutPaymentsSDKDataExtension iABAdsMetaCheckoutPaymentsSDKDataExtension2 = new IABAdsMetaCheckoutPaymentsSDKDataExtension();
                iABAdsMetaCheckoutPaymentsSDKDataExtension2.A00 = checkoutSetupPayload2;
                iABAdsMetaCheckoutPaymentsSDKDataExtension2.A01 = string15;
                availability = iABAdsMetaCheckoutPaymentsSDKDataExtension2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                String strA153 = AbstractC165627oS.A15(parcel);
                C066307b c066307b = parcel.readInt() == 0 ? null : new C066307b(parcel.readInt(), parcel.readInt());
                ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
                Integer numA0W7 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                IABAdsStateRestorationDataExtension iABAdsStateRestorationDataExtension = new IABAdsStateRestorationDataExtension();
                iABAdsStateRestorationDataExtension.A01 = strA153;
                iABAdsStateRestorationDataExtension.A04 = c066307b;
                iABAdsStateRestorationDataExtension.A02 = arrayListCreateStringArrayList3;
                iABAdsStateRestorationDataExtension.A03 = arrayListCreateStringArrayList4;
                iABAdsStateRestorationDataExtension.A00 = numA0W7;
                availability = iABAdsStateRestorationDataExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                String strA154 = AbstractC165627oS.A15(parcel);
                IABAgenticSheetEntrypointPostClickDataExtension iABAgenticSheetEntrypointPostClickDataExtension = new IABAgenticSheetEntrypointPostClickDataExtension();
                iABAgenticSheetEntrypointPostClickDataExtension.A00 = strA154;
                availability = iABAgenticSheetEntrypointPostClickDataExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                String strA155 = AbstractC165627oS.A15(parcel);
                if (strA155.equals("ELEMENT_ID")) {
                    num3 = C0RG.A00;
                } else if (strA155.equals("TEXT")) {
                    num3 = C0RG.A01;
                } else if (strA155.equals("CSS_SELECTOR")) {
                    num3 = C0RG.A0C;
                } else if (strA155.equals("XPATH")) {
                    num3 = C0RG.A0N;
                } else {
                    if (!strA155.equals("UNRECOGNIZED")) {
                        throw AnonymousClass001.A0L(strA155);
                    }
                    num3 = C0RG.A0Y;
                }
                String string16 = parcel.readString();
                boolean zA1S2 = C18P.A1S(parcel);
                Integer num8 = null;
                Integer numA0W8 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                if (parcel.readInt() == 0) {
                    num4 = null;
                } else {
                    String string17 = parcel.readString();
                    if (string17.equals("START")) {
                        num4 = C0RG.A00;
                    } else if (string17.equals("CENTER")) {
                        num4 = C0RG.A01;
                    } else if (string17.equals("END")) {
                        num4 = C0RG.A0C;
                    } else {
                        if (!string17.equals("UNRECOGNIZED")) {
                            throw AnonymousClass001.A0L(string17);
                        }
                        num4 = C0RG.A0N;
                    }
                }
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                if (parcel.readInt() != 0) {
                    String string20 = parcel.readString();
                    if (string20.equals("UNRECOGNIZED")) {
                        num8 = C0RG.A00;
                    } else if (string20.equals("AUTO_SCROLL")) {
                        num8 = C0RG.A01;
                    } else {
                        if (!string20.equals("FOOTER_TAP_SCROLL")) {
                            throw AnonymousClass001.A0L(string20);
                        }
                        num8 = C0RG.A0C;
                    }
                }
                C18P.A1I(num3, string16);
                IABBookmarkDataExtension iABBookmarkDataExtension = new IABBookmarkDataExtension();
                iABBookmarkDataExtension.A00 = num3;
                iABBookmarkDataExtension.A06 = string16;
                iABBookmarkDataExtension.A07 = zA1S2;
                iABBookmarkDataExtension.A02 = numA0W8;
                iABBookmarkDataExtension.A03 = num4;
                iABBookmarkDataExtension.A04 = string18;
                iABBookmarkDataExtension.A05 = string19;
                iABBookmarkDataExtension.A01 = num8;
                availability = iABBookmarkDataExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                boolean zA1N = AnonymousClass001.A1N(ECI.A01(parcel));
                boolean z = parcel.readInt() != 0;
                String string21 = parcel.readString();
                String string22 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList5 = parcel.createStringArrayList();
                Object objCreateFromParcel2 = parcel.readInt() == 0 ? null : PaypalData.CREATOR.createFromParcel(parcel);
                C24750yX.A0G(string21, 3);
                IABBwPayPalExtension iABBwPayPalExtension2 = new IABBwPayPalExtension();
                iABBwPayPalExtension2.A04 = zA1N;
                iABBwPayPalExtension2.A05 = z;
                iABBwPayPalExtension2.A02 = string21;
                iABBwPayPalExtension2.A01 = string22;
                iABBwPayPalExtension2.A03 = arrayListCreateStringArrayList5;
                iABBwPayPalExtension2.A00 = (PaypalData) objCreateFromParcel2;
                availability = iABBwPayPalExtension2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                String strA156 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA156, 1);
                IABDynamicAdsExtension iABDynamicAdsExtension2 = new IABDynamicAdsExtension();
                iABDynamicAdsExtension2.A00 = strA156;
                availability = iABDynamicAdsExtension2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                int iA012 = ECI.A01(parcel);
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(iA012);
                for (int i16 = 0; i16 != iA012; i16++) {
                    arrayListA0u3.add(parcel.readInt() == 0 ? null : IabAdCreativeOptimizationConfigByType.CREATOR.createFromParcel(parcel));
                }
                IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension3 = new IABPostClickPersonalizationDataExtension();
                iABPostClickPersonalizationDataExtension3.A00 = arrayListA0u3;
                availability = iABPostClickPersonalizationDataExtension3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                C24750yX.A0G(parcel, 0);
                MessagingExtensionType messagingExtensionType = (MessagingExtensionType) MessagingExtensionType.CREATOR.createFromParcel(parcel);
                C24750yX.A0G(messagingExtensionType, 1);
                IABWatchAndBrowseWebToWAExtension iABWatchAndBrowseWebToWAExtension2 = new IABWatchAndBrowseWebToWAExtension();
                iABWatchAndBrowseWebToWAExtension2.A00 = messagingExtensionType;
                availability = iABWatchAndBrowseWebToWAExtension2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                String strA157 = AbstractC165627oS.A15(parcel);
                String string23 = parcel.readString();
                C18P.A1I(strA157, string23);
                IabAdCreativeOptimizationConfigByType iabAdCreativeOptimizationConfigByType = new IabAdCreativeOptimizationConfigByType();
                iabAdCreativeOptimizationConfigByType.A00 = strA157;
                iabAdCreativeOptimizationConfigByType.A01 = string23;
                availability = iabAdCreativeOptimizationConfigByType;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                String strA158 = AbstractC165627oS.A15(parcel);
                int i17 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i17);
                int iA022 = 0;
                while (iA022 != i17) {
                    iA022 = ECI.A02(parcel, IgPromoAdsPromoCode.CREATOR, arrayListA0u4, iA022);
                }
                boolean z2 = parcel.readInt() != 0;
                String string24 = parcel.readString();
                IgPromoAdsExtension igPromoAdsExtension2 = new IgPromoAdsExtension();
                igPromoAdsExtension2.A00 = strA158;
                igPromoAdsExtension2.A02 = arrayListA0u4;
                igPromoAdsExtension2.A03 = z2;
                igPromoAdsExtension2.A01 = string24;
                availability = igPromoAdsExtension2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                String strA159 = AbstractC165627oS.A15(parcel);
                String string25 = parcel.readString();
                C24750yX.A0G(strA159, 1);
                IgPromoAdsPromoCode igPromoAdsPromoCode = new IgPromoAdsPromoCode();
                igPromoAdsPromoCode.A01 = strA159;
                igPromoAdsPromoCode.A00 = string25;
                availability = igPromoAdsPromoCode;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                apiErrorResult = MessagingExtensionType.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                apiErrorResult = MetaCheckoutExperienceType.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                C24750yX.A0G(parcel, 0);
                ArrayList<String> arrayListCreateStringArrayList6 = parcel.createStringArrayList();
                String string26 = parcel.readString();
                C18P.A1I(arrayListCreateStringArrayList6, string26);
                PaymentConfig paymentConfig2 = new PaymentConfig();
                paymentConfig2.A01 = arrayListCreateStringArrayList6;
                paymentConfig2.A00 = string26;
                availability = paymentConfig2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                C24750yX.A0G(parcel, 0);
                ArrayList<String> arrayListCreateStringArrayList7 = parcel.createStringArrayList();
                String string27 = parcel.readString();
                PaypalData paypalData = new PaypalData();
                paypalData.A01 = arrayListCreateStringArrayList7;
                paypalData.A00 = string27;
                availability = paypalData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                String strA1510 = AbstractC165627oS.A15(parcel);
                String string28 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList8 = parcel.createStringArrayList();
                C18Q.A0W(strA1510, string28, arrayListCreateStringArrayList8);
                ReceiverInfo receiverInfo = new ReceiverInfo();
                receiverInfo.A00 = strA1510;
                receiverInfo.A01 = string28;
                receiverInfo.A02 = arrayListCreateStringArrayList8;
                availability = receiverInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                String strA1511 = AbstractC165627oS.A15(parcel);
                String string29 = parcel.readString();
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                String string32 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList9 = parcel.createStringArrayList();
                String string33 = parcel.readString();
                String string34 = parcel.readString();
                Integer numA0W9 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                String string35 = parcel.readString();
                Integer numA0W10 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                String string36 = parcel.readString();
                ResultReceiver resultReceiver = (ResultReceiver) C18O.A07(parcel, ShopsExtensionData.class);
                ShopsExtensionData shopsExtensionData2 = new ShopsExtensionData();
                shopsExtensionData2.A06 = strA1511;
                shopsExtensionData2.A08 = string29;
                shopsExtensionData2.A07 = string30;
                shopsExtensionData2.A05 = string31;
                shopsExtensionData2.A03 = string32;
                shopsExtensionData2.A0C = arrayListCreateStringArrayList9;
                shopsExtensionData2.A0B = string33;
                shopsExtensionData2.A04 = string34;
                shopsExtensionData2.A01 = numA0W9;
                shopsExtensionData2.A09 = string35;
                shopsExtensionData2.A02 = numA0W10;
                shopsExtensionData2.A0A = string36;
                shopsExtensionData2.A00 = resultReceiver;
                availability = shopsExtensionData2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                C24750yX.A0G(parcel, 0);
                ArrayList<String> arrayListCreateStringArrayList10 = parcel.createStringArrayList();
                ImmutableList immutableList = (ImmutableList) parcel.readSerializable();
                Object objCreateFromParcel3 = parcel.readInt() == 0 ? null : IABBwPExtension.CREATOR.createFromParcel(parcel);
                String string37 = parcel.readString();
                C18P.A1I(arrayListCreateStringArrayList10, immutableList);
                IABBwPContext iABBwPContext = new IABBwPContext();
                iABBwPContext.A04 = arrayListCreateStringArrayList10;
                iABBwPContext.A01 = immutableList;
                iABBwPContext.A00 = (IABBwPExtension) objCreateFromParcel3;
                iABBwPContext.A03 = string37;
                iABBwPContext.A02 = C0RG.A0N;
                availability = iABBwPContext;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                String strA1512 = AbstractC165627oS.A15(parcel);
                if (strA1512.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
                    num5 = C0RG.A00;
                } else if (strA1512.equals("CUSTOM_IAB_FOR_1P")) {
                    num5 = C0RG.A01;
                } else if (strA1512.equals("CUSTOM_IAB_FOR_DTC")) {
                    num5 = C0RG.A0C;
                } else {
                    if (!strA1512.equals("STANDARD_IAB")) {
                        throw AnonymousClass001.A0L(strA1512);
                    }
                    num5 = C0RG.A0N;
                }
                String string38 = parcel.readString();
                String string39 = parcel.readString();
                String string40 = parcel.readString();
                int i18 = parcel.readInt();
                String string41 = parcel.readString();
                String string42 = parcel.readString();
                C24750yX.A0G(num5, 1);
                IABBwPExtension iABBwPExtension2 = new IABBwPExtension();
                iABBwPExtension2.A01 = num5;
                iABBwPExtension2.A05 = string38;
                iABBwPExtension2.A03 = string39;
                iABBwPExtension2.A02 = string40;
                iABBwPExtension2.A00 = i18;
                iABBwPExtension2.A04 = string41;
                iABBwPExtension2.A06 = string42;
                availability = iABBwPExtension2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                String string43 = parcel.readString();
                if (string43 == null || (mJe = (MJe) MJe.A00.get(string43)) == null) {
                    mJe = MJe.A02;
                }
                String string44 = parcel.readString();
                if (string44 == null) {
                    string44 = "";
                }
                long j = parcel.readLong();
                long j2 = parcel.readLong();
                switch (mJe.ordinal()) {
                    case 0:
                        IABEmptyEvent iABEmptyEvent = IABEvent.A04;
                        String string45 = parcel.readString();
                        try {
                            string2 = parcel.readString();
                        } catch (IllegalArgumentException e) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Received invalid IabNavigationTypes enums ");
                            sbA0k.append(e);
                            C18960nH.A0G("IABPerformanceNavigationEvent", AnonymousClass001.A0e(". Applying default value null", sbA0k));
                        }
                        Pia piaValueOf = string2 != null ? Pia.valueOf(string2) : null;
                        Class cls = Boolean.TYPE;
                        Boolean bool = (Boolean) AbstractC93744aC.A0d(parcel, cls);
                        Boolean bool2 = (Boolean) AbstractC93744aC.A0d(parcel, cls);
                        Class cls2 = Long.TYPE;
                        Long l = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        String string46 = parcel.readString();
                        String string47 = parcel.readString();
                        String strValueOf = String.valueOf(parcel.readString());
                        String string48 = parcel.readString();
                        Long l2 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l3 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l4 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l5 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l6 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l7 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l8 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l9 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l10 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l11 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l12 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l13 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l14 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        String string49 = parcel.readString();
                        Boolean bool3 = (Boolean) AbstractC93744aC.A0d(parcel, cls);
                        Long l15 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l16 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Long l17 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        try {
                            string = parcel.readString();
                        } catch (IllegalArgumentException e2) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Received invalid IABNavigationFunnelDepth enums ");
                            sbA0k2.append(e2);
                            C18960nH.A0G("IABPerformanceNavigationEvent", AnonymousClass001.A0e(". Applying default value null", sbA0k2));
                        }
                        PiY piYValueOf = string != null ? PiY.valueOf(string) : null;
                        Long l18 = (Long) AbstractC93744aC.A0d(parcel, cls2);
                        Class cls3 = Double.TYPE;
                        Double d = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d2 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d3 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d4 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d5 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d6 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d7 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d8 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d9 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d10 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d11 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        Double d12 = (Double) AbstractC93744aC.A0d(parcel, cls3);
                        String string50 = parcel.readString();
                        String string51 = parcel.readString();
                        Boolean bool4 = (Boolean) AbstractC93744aC.A0d(parcel, cls);
                        ArrayList<String> arrayListCreateStringArrayList11 = parcel.createStringArrayList();
                        ArrayList<String> arrayListCreateStringArrayList12 = parcel.createStringArrayList();
                        ArrayList<String> arrayListCreateStringArrayList13 = parcel.createStringArrayList();
                        int[] iArrCreateIntArray = parcel.createIntArray();
                        List listA0B = iArrCreateIntArray != null ? AbstractC061004r.A0B(iArrCreateIntArray) : null;
                        String string52 = parcel.readString();
                        String string53 = parcel.readString();
                        String string54 = parcel.readString();
                        C24750yX.A0G(strValueOf, 9);
                        IABPerformanceNavigationEvent iABPerformanceNavigationEvent = new IABPerformanceNavigationEvent(MJe.A0S, string44, j, j2);
                        iABPerformanceNavigationEvent.A0c = string45;
                        iABPerformanceNavigationEvent.A01 = piaValueOf;
                        iABPerformanceNavigationEvent.A05 = bool;
                        iABPerformanceNavigationEvent.A04 = bool2;
                        iABPerformanceNavigationEvent.A0I = l;
                        iABPerformanceNavigationEvent.A0h = string46;
                        iABPerformanceNavigationEvent.A0a = string47;
                        iABPerformanceNavigationEvent.A0k = strValueOf;
                        iABPerformanceNavigationEvent.A0g = string48;
                        iABPerformanceNavigationEvent.A0W = l2;
                        iABPerformanceNavigationEvent.A0V = l3;
                        iABPerformanceNavigationEvent.A0N = l4;
                        iABPerformanceNavigationEvent.A0Q = l5;
                        iABPerformanceNavigationEvent.A0R = l6;
                        iABPerformanceNavigationEvent.A0T = l7;
                        iABPerformanceNavigationEvent.A0S = l8;
                        iABPerformanceNavigationEvent.A0Y = l9;
                        iABPerformanceNavigationEvent.A0K = l10;
                        iABPerformanceNavigationEvent.A0M = l11;
                        iABPerformanceNavigationEvent.A0U = l12;
                        iABPerformanceNavigationEvent.A0Z = l13;
                        iABPerformanceNavigationEvent.A0P = l14;
                        iABPerformanceNavigationEvent.A0d = string49;
                        iABPerformanceNavigationEvent.A03 = bool3;
                        iABPerformanceNavigationEvent.A0J = l15;
                        iABPerformanceNavigationEvent.A0L = l16;
                        iABPerformanceNavigationEvent.A0O = l17;
                        iABPerformanceNavigationEvent.A00 = piYValueOf;
                        iABPerformanceNavigationEvent.A0X = l18;
                        iABPerformanceNavigationEvent.A08 = d;
                        iABPerformanceNavigationEvent.A09 = d2;
                        iABPerformanceNavigationEvent.A06 = d3;
                        iABPerformanceNavigationEvent.A07 = d4;
                        iABPerformanceNavigationEvent.A0C = d5;
                        iABPerformanceNavigationEvent.A0B = d6;
                        iABPerformanceNavigationEvent.A0F = d7;
                        iABPerformanceNavigationEvent.A0D = d8;
                        iABPerformanceNavigationEvent.A0G = d9;
                        iABPerformanceNavigationEvent.A0E = d10;
                        iABPerformanceNavigationEvent.A0A = d11;
                        iABPerformanceNavigationEvent.A0H = d12;
                        iABPerformanceNavigationEvent.A0b = string50;
                        iABPerformanceNavigationEvent.A0e = string51;
                        iABPerformanceNavigationEvent.A02 = bool4;
                        iABPerformanceNavigationEvent.A0n = arrayListCreateStringArrayList11;
                        iABPerformanceNavigationEvent.A0l = arrayListCreateStringArrayList12;
                        iABPerformanceNavigationEvent.A0m = arrayListCreateStringArrayList13;
                        iABPerformanceNavigationEvent.A0o = listA0B;
                        iABPerformanceNavigationEvent.A0j = string52;
                        iABPerformanceNavigationEvent.A0f = string53;
                        iABPerformanceNavigationEvent.A0i = string54;
                        iABHistoryInteractionEvent = iABPerformanceNavigationEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 1:
                        apiErrorResult = IABWebviewEndEvent.A00(parcel, string44, j, j2);
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 2:
                        IABEmptyEvent iABEmptyEvent2 = IABEvent.A04;
                        ZonedValue zonedValue = (ZonedValue) C18O.A07(parcel, ZonedValue.class);
                        if (zonedValue == null) {
                            zonedValue = new ZonedValue(ZonePolicy.A03, "");
                        }
                        long j3 = parcel.readLong();
                        String string55 = parcel.readString();
                        long j4 = parcel.readLong();
                        ArrayList arrayListA00 = NN9.A00(parcel.createStringArray());
                        parcel.readParcelable(IABViewModeLaunchConfig.class.getClassLoader());
                        IabCommonTrait iabCommonTraitA00 = A00(parcel);
                        String string56 = parcel.readString();
                        String string57 = parcel.readString();
                        IABLaunchEvent iABLaunchEvent = new IABLaunchEvent(MJe.A0K, string44, j, j2);
                        iABLaunchEvent.A03 = zonedValue;
                        iABLaunchEvent.A01 = j3;
                        iABLaunchEvent.A04 = string55;
                        iABLaunchEvent.A00 = j4;
                        iABLaunchEvent.A07 = arrayListA00;
                        iABLaunchEvent.A02 = iabCommonTraitA00;
                        iABLaunchEvent.A05 = string56;
                        iABLaunchEvent.A06 = string57;
                        iABHistoryInteractionEvent = iABLaunchEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 3:
                        IABEmptyEvent iABEmptyEvent3 = IABEvent.A04;
                        ZonedValue zonedValueA01 = A01(parcel);
                        boolean zA1P = AnonymousClass001.A1P(parcel.readByte(), 1);
                        IabCommonTrait iabCommonTraitA002 = A00(parcel);
                        ArrayList arrayListA0p = C18O.A0p(parcel, MJC.class);
                        if (arrayListA0p == null) {
                            arrayListA0p = null;
                        }
                        IABLandingPageStartedEvent iABLandingPageStartedEvent = new IABLandingPageStartedEvent(MJe.A0I, string44, j, j2);
                        iABLandingPageStartedEvent.A00 = j2;
                        iABLandingPageStartedEvent.A02 = zonedValueA01;
                        iABLandingPageStartedEvent.A04 = zA1P;
                        iABLandingPageStartedEvent.A01 = iabCommonTraitA002;
                        iABLandingPageStartedEvent.A03 = arrayListA0p;
                        iABHistoryInteractionEvent = iABLandingPageStartedEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 4:
                        IABEmptyEvent iABEmptyEvent4 = IABEvent.A04;
                        ZonedValue zonedValueA012 = A01(parcel);
                        String string58 = parcel.readString();
                        int i19 = parcel.readInt();
                        int i20 = parcel.readInt();
                        boolean zA1P2 = AnonymousClass001.A1P(parcel.readByte(), 1);
                        String string59 = parcel.readString();
                        long j5 = parcel.readLong();
                        IabCommonTrait iabCommonTraitA003 = A00(parcel);
                        String[] strArrCreateStringArray = parcel.createStringArray();
                        if (strArrCreateStringArray == null) {
                            strArrCreateStringArray = new String[0];
                        }
                        ArrayList arrayListA002 = NN9.A00(strArrCreateStringArray);
                        String string60 = parcel.readString();
                        C24750yX.A0G(arrayListA002, 12);
                        IABLandingPageInteractiveEvent iABLandingPageInteractiveEvent = new IABLandingPageInteractiveEvent(MJe.A0H, string44, j, j2);
                        iABLandingPageInteractiveEvent.A02 = j2;
                        iABLandingPageInteractiveEvent.A05 = zonedValueA012;
                        iABLandingPageInteractiveEvent.A07 = string58;
                        iABLandingPageInteractiveEvent.A01 = i19;
                        iABLandingPageInteractiveEvent.A00 = i20;
                        iABLandingPageInteractiveEvent.A0A = zA1P2;
                        iABLandingPageInteractiveEvent.A06 = string59;
                        iABLandingPageInteractiveEvent.A03 = j5;
                        iABLandingPageInteractiveEvent.A04 = iabCommonTraitA003;
                        iABLandingPageInteractiveEvent.A09 = arrayListA002;
                        iABLandingPageInteractiveEvent.A08 = string60;
                        iABHistoryInteractionEvent = iABLandingPageInteractiveEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 5:
                        IABEmptyEvent iABEmptyEvent5 = IABEvent.A04;
                        ZonedValue zonedValueA013 = A01(parcel);
                        String string61 = parcel.readString();
                        IabCommonTrait iabCommonTraitA004 = A00(parcel);
                        ArrayList arrayListA0p2 = C18O.A0p(parcel, MJC.class);
                        if (arrayListA0p2 == null) {
                            arrayListA0p2 = null;
                        }
                        IABLandingPageFinishedEvent iABLandingPageFinishedEvent = new IABLandingPageFinishedEvent(MJe.A0G, string44, j, j2);
                        iABLandingPageFinishedEvent.A00 = j2;
                        iABLandingPageFinishedEvent.A02 = zonedValueA013;
                        iABLandingPageFinishedEvent.A03 = string61;
                        iABLandingPageFinishedEvent.A01 = iabCommonTraitA004;
                        iABLandingPageFinishedEvent.A04 = arrayListA0p2;
                        iABHistoryInteractionEvent = iABLandingPageFinishedEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 6:
                        IABEmptyEvent iABEmptyEvent6 = IABEvent.A04;
                        ZonedValue zonedValueA014 = A01(parcel);
                        IabCommonTrait iabCommonTraitA005 = A00(parcel);
                        ArrayList arrayListA0p3 = C18O.A0p(parcel, MJC.class);
                        if (arrayListA0p3 == null) {
                            arrayListA0p3 = null;
                        }
                        Long l19 = (Long) AbstractC93744aC.A0d(parcel, Long.TYPE);
                        Double d13 = (Double) AbstractC93744aC.A0d(parcel, Double.TYPE);
                        IABLandingPageViewEndedEvent iABLandingPageViewEndedEvent = new IABLandingPageViewEndedEvent(MJe.A0J, string44, j, j2);
                        iABLandingPageViewEndedEvent.A00 = j2;
                        iABLandingPageViewEndedEvent.A02 = zonedValueA014;
                        iABLandingPageViewEndedEvent.A01 = iabCommonTraitA005;
                        iABLandingPageViewEndedEvent.A05 = arrayListA0p3;
                        iABLandingPageViewEndedEvent.A04 = l19;
                        iABLandingPageViewEndedEvent.A03 = d13;
                        iABHistoryInteractionEvent = iABLandingPageViewEndedEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 7:
                        IABEmptyEvent iABEmptyEvent7 = IABEvent.A04;
                        String string62 = parcel.readString();
                        String string63 = parcel.readString();
                        IabCommonTrait iabCommonTraitA006 = A00(parcel);
                        ArrayList arrayListA003 = NN9.A00(parcel.createStringArray());
                        IABOpenExternalEvent iABOpenExternalEvent = new IABOpenExternalEvent(MJe.A0N, string44, j, j2);
                        iABOpenExternalEvent.A01 = string62;
                        iABOpenExternalEvent.A02 = string63;
                        iABOpenExternalEvent.A00 = iabCommonTraitA006;
                        iABOpenExternalEvent.A03 = arrayListA003;
                        iABHistoryInteractionEvent = iABOpenExternalEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 8:
                        IABEmptyEvent iABEmptyEvent8 = IABEvent.A04;
                        String string64 = parcel.readString();
                        IabCommonTrait iabCommonTraitA007 = A00(parcel);
                        ArrayList arrayListA004 = NN9.A00(parcel.createStringArray());
                        IABCopyLinkEvent iABCopyLinkEvent = new IABCopyLinkEvent(MJe.A08, string44, j, j2);
                        iABCopyLinkEvent.A01 = string64;
                        iABCopyLinkEvent.A00 = iabCommonTraitA007;
                        iABCopyLinkEvent.A02 = arrayListA004;
                        iABHistoryInteractionEvent = iABCopyLinkEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 9:
                        apiErrorResult = new IABOpenMenuEvent(MJe.A0O, string44, j, j2);
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 10:
                        IABEmptyEvent iABEmptyEvent9 = IABEvent.A04;
                        String string65 = parcel.readString();
                        String string66 = parcel.readString();
                        if (string66 == null) {
                            string66 = "NONE";
                        }
                        PiZ piZValueOf = PiZ.valueOf(string66);
                        String string67 = parcel.readString();
                        if (string67 == null) {
                            string67 = "";
                        }
                        C24750yX.A0G(piZValueOf, 4);
                        IABScreenshotImpressionEvent iABScreenshotImpressionEvent = new IABScreenshotImpressionEvent(MJe.A0X, string44, j, j);
                        iABScreenshotImpressionEvent.A02 = string65;
                        iABScreenshotImpressionEvent.A00 = piZValueOf;
                        iABScreenshotImpressionEvent.A01 = string67;
                        iABHistoryInteractionEvent = iABScreenshotImpressionEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 11:
                        IABEmptyEvent iABEmptyEvent10 = IABEvent.A04;
                        String string68 = parcel.readString();
                        String string69 = parcel.readString();
                        IabCommonTrait iabCommonTraitA008 = A00(parcel);
                        ArrayList arrayListA005 = NN9.A00(parcel.createStringArray());
                        IABShareEvent iABShareEvent = new IABShareEvent(MJe.A0Y, string44, j, j2);
                        iABShareEvent.A02 = string68;
                        iABShareEvent.A01 = string69;
                        iABShareEvent.A00 = iabCommonTraitA008;
                        iABShareEvent.A03 = arrayListA005;
                        iABHistoryInteractionEvent = iABShareEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 12:
                        IABEmptyEvent iABEmptyEvent11 = IABEvent.A04;
                        String string70 = parcel.readString();
                        ZonedValue zonedValue2 = (ZonedValue) C18O.A07(parcel, ZonedValue.class);
                        String string71 = parcel.readString();
                        String str = string70 != null ? string70 : "";
                        if (zonedValue2 == null) {
                            zonedValue2 = new ZonedValue(ZonePolicy.A03, "");
                        }
                        String str2 = string71 != null ? string71 : "";
                        IABReportStartEvent iABReportStartEvent = new IABReportStartEvent(MJe.A0W, string44, j, j2);
                        iABReportStartEvent.A01 = str;
                        iABReportStartEvent.A00 = zonedValue2;
                        iABReportStartEvent.A02 = str2;
                        iABHistoryInteractionEvent = iABReportStartEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 13:
                        IABEmptyEvent iABEmptyEvent12 = IABEvent.A04;
                        String string72 = parcel.readString();
                        IABRefreshEvent iABRefreshEvent = new IABRefreshEvent(MJe.A0V, string44, j, j2);
                        iABRefreshEvent.A00 = string72;
                        iABHistoryInteractionEvent = iABRefreshEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 14:
                        IABEmptyEvent iABEmptyEvent13 = IABEvent.A04;
                        apiErrorResult = new IABFirstPauseEvent(A00(parcel), (ZonedValue) C18O.A07(parcel, ZonedValue.class), string44, parcel.readString(), parcel.readString(), parcel.readString(), C18O.A0p(parcel, ArrayList.class), C18O.A0p(parcel, MJC.class), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), j, j2, parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), AnonymousClass001.A1P(parcel.readByte(), 1), AnonymousClass001.A1P(parcel.readByte(), 1));
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 15:
                        IABEmptyEvent iABEmptyEvent14 = IABEvent.A04;
                        apiErrorResult = new IABOnPauseEvent(A00(parcel), (ZonedValue) C18O.A07(parcel, ZonedValue.class), (Long) AbstractC93744aC.A0d(parcel, Long.class), string44, parcel.readString(), C18O.A0p(parcel, ArrayList.class), parcel.readInt(), parcel.readInt(), parcel.readInt(), j, j2, parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), AnonymousClass001.A1P(parcel.readByte(), 1));
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 16:
                        IABEmptyEvent iABEmptyEvent15 = IABEvent.A04;
                        apiErrorResult = new IABEnterBackgroundEvent(A00(parcel), (ZonedValue) C18O.A07(parcel, ZonedValue.class), (Long) AbstractC93744aC.A0d(parcel, Long.class), string44, parcel.readString(), C18O.A0p(parcel, ArrayList.class), parcel.readInt(), parcel.readInt(), parcel.readInt(), j, j2, parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), AnonymousClass001.A1P(parcel.readByte(), 1));
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 17:
                        IABEmptyEvent iABEmptyEvent16 = IABEvent.A04;
                        String string73 = parcel.readString();
                        String string74 = parcel.readString();
                        if (string73 == null) {
                            string73 = "";
                        }
                        if (string74 == null) {
                            string74 = "";
                        }
                        IABDropPixelsEvent iABDropPixelsEvent = new IABDropPixelsEvent(MJe.A09, string44, j, j2);
                        iABDropPixelsEvent.A00 = string73;
                        iABDropPixelsEvent.A01 = string74;
                        iABHistoryInteractionEvent = iABDropPixelsEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 18:
                        IABEmptyEvent iABEmptyEvent17 = IABEvent.A04;
                        String string75 = parcel.readString();
                        String string76 = parcel.readString();
                        if (string75 == null) {
                            string75 = "";
                        }
                        if (string76 == null) {
                            string76 = "";
                        }
                        IABReactivatePixelsEvent iABReactivatePixelsEvent = new IABReactivatePixelsEvent(MJe.A0U, string44, j, j2);
                        iABReactivatePixelsEvent.A00 = string75;
                        iABReactivatePixelsEvent.A01 = string76;
                        iABHistoryInteractionEvent = iABReactivatePixelsEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 19:
                        IABEmptyEvent iABEmptyEvent18 = IABEvent.A04;
                        boolean zA1P3 = AnonymousClass001.A1P(parcel.readByte(), 1);
                        IABOpenSecureInfoPopupEvent iABOpenSecureInfoPopupEvent = new IABOpenSecureInfoPopupEvent(MJe.A0P, string44, j, j2);
                        iABOpenSecureInfoPopupEvent.A00 = zA1P3;
                        iABHistoryInteractionEvent = iABOpenSecureInfoPopupEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 20:
                        IABEmptyEvent iABEmptyEvent19 = IABEvent.A04;
                        String[] strArrCreateStringArray2 = parcel.createStringArray();
                        if (strArrCreateStringArray2 == null) {
                            strArrCreateStringArray2 = new String[0];
                        }
                        long j6 = parcel.readLong();
                        long j7 = parcel.readLong();
                        long j8 = parcel.readLong();
                        boolean zA1S3 = C18P.A1S(parcel);
                        String string77 = parcel.readString();
                        Long lValueOf = j6 == -1 ? null : Long.valueOf(j6);
                        Long lValueOf2 = j7 == -1 ? null : Long.valueOf(j7);
                        Long lValueOf3 = j8 != -1 ? Long.valueOf(j8) : null;
                        IABHistoryEvent iABHistoryEvent = new IABHistoryEvent(MJe.A0D, string44, j, j2);
                        iABHistoryEvent.A05 = strArrCreateStringArray2;
                        iABHistoryEvent.A02 = lValueOf;
                        iABHistoryEvent.A01 = lValueOf2;
                        iABHistoryEvent.A00 = lValueOf3;
                        iABHistoryEvent.A04 = zA1S3;
                        iABHistoryEvent.A03 = string77;
                        iABHistoryInteractionEvent = iABHistoryEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 21:
                        IABEmptyEvent iABEmptyEvent20 = IABEvent.A04;
                        String string78 = parcel.readString();
                        long j9 = parcel.readLong();
                        long j10 = parcel.readLong();
                        String string79 = parcel.readString();
                        String string80 = parcel.readString();
                        if (string78 == null) {
                            string78 = "";
                        }
                        IABHistoryDataWriterEvent iABHistoryDataWriterEvent = new IABHistoryDataWriterEvent(MJe.A0E, string44, j, j2);
                        iABHistoryDataWriterEvent.A04 = string78;
                        iABHistoryDataWriterEvent.A01 = j9;
                        iABHistoryDataWriterEvent.A00 = j10;
                        iABHistoryDataWriterEvent.A03 = string79;
                        iABHistoryDataWriterEvent.A02 = string80;
                        iABHistoryInteractionEvent = iABHistoryDataWriterEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 22:
                        IABEmptyEvent iABEmptyEvent21 = IABEvent.A04;
                        String string81 = parcel.readString();
                        String strA13 = AbstractC50864Ofz.A13(parcel);
                        if (string81 == null) {
                            num6 = C0RG.A0B;
                            IABHistoryInteractionEvent iABHistoryInteractionEvent2 = new IABHistoryInteractionEvent(MJe.A0F, string44, j, j2);
                            iABHistoryInteractionEvent2.A00 = num6;
                            iABHistoryInteractionEvent2.A01 = strA13;
                            iABHistoryInteractionEvent = iABHistoryInteractionEvent2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            apiErrorResult = iABHistoryInteractionEvent;
                        } else {
                            if (string81.equals("SETTINGS_CLEAR_ERROR")) {
                                num6 = C0RG.A00;
                            } else if (string81.equals("SETTINGS_CLEAR_CANCEL_CLICKED")) {
                                num6 = C0RG.A01;
                            } else if (string81.equals("SETTINGS_CLEAR_CLICKED")) {
                                num6 = C0RG.A0C;
                            } else if (string81.equals("SETTINGS_CLEAR_CONFIRM_CLICKED")) {
                                num6 = C0RG.A0N;
                            } else if (string81.equals("SETTINGS_DATA_POLICY_CLICKED")) {
                                num6 = C0RG.A0Y;
                            } else if (string81.equals("SETTINGS_LINK_HISTORY_SWITCH_TOGGLED_OFF_CLICKED")) {
                                num6 = C0RG.A0j;
                            } else if (string81.equals("SETTINGS_LINK_HISTORY_SWITCH_TOGGLED_ON_CLICKED")) {
                                num6 = C0RG.A0u;
                            } else if (string81.equals("VIEW_LINK_HISTORY_OVERFLOW_ITEM_CLICKED")) {
                                num6 = C0RG.A15;
                            } else if (string81.equals("VIEW_LINK_HISTORY_FOOTER_ICON_CLICKED")) {
                                num6 = C0RG.A1G;
                            } else if (string81.equals("OPT_IN_UI_SHOW")) {
                                num6 = C0RG.A1O;
                            } else if (string81.equals("OPT_IN_NUX_UI_SKIP")) {
                                num6 = C0RG.A02;
                            } else if (string81.equals("TOOLTIP_SHOWN")) {
                                num6 = C0RG.A03;
                            } else if (string81.equals("TOOLTIP_DISMISSED")) {
                                num6 = C0RG.A04;
                            } else if (string81.equals("OPT_IN_UI_STATUS_READ_STARTED")) {
                                num6 = C0RG.A05;
                            } else if (string81.equals("OPT_IN_UI_STATUS_READ_FINISHED")) {
                                num6 = C0RG.A06;
                            } else if (string81.equals("OPT_IN_UI_STATUS_READ_ERROR")) {
                                num6 = C0RG.A07;
                            } else if (string81.equals("HISTORY_WRITE_STARTED")) {
                                num6 = C0RG.A08;
                            } else if (string81.equals("HISTORY_WRITE_FINISHED")) {
                                num6 = C0RG.A09;
                            } else if (string81.equals("HISTORY_WRITE_ERROR")) {
                                num6 = C0RG.A0A;
                            } else {
                                if (!string81.equals("INCORRECT_TYPE")) {
                                    throw AnonymousClass001.A0L(string81);
                                }
                                num6 = C0RG.A0B;
                            }
                            IABHistoryInteractionEvent iABHistoryInteractionEvent22 = new IABHistoryInteractionEvent(MJe.A0F, string44, j, j2);
                            iABHistoryInteractionEvent22.A00 = num6;
                            iABHistoryInteractionEvent22.A01 = strA13;
                            iABHistoryInteractionEvent = iABHistoryInteractionEvent22;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            apiErrorResult = iABHistoryInteractionEvent;
                        }
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 23:
                        IABEmptyEvent iABEmptyEvent22 = IABEvent.A04;
                        ZonedValue zonedValueA015 = A01(parcel);
                        long j11 = parcel.readLong();
                        String string82 = parcel.readString();
                        long j12 = parcel.readLong();
                        try {
                        } catch (NoSuchElementException unused) {
                            C18960nH.A0G("IABViewableEvent", "IABNVSource enums read from parcel are not valid, this should never happen!");
                            mkt = null;
                        }
                        for (MKT mkt : MKT.values()) {
                            Long lValueOf4 = Long.valueOf(mkt.mValue);
                            if (lValueOf4 != null && lValueOf4.longValue() == j12) {
                                IABViewableEvent iABViewableEvent = new IABViewableEvent(MJe.A0a, string44, j, j2);
                                iABViewableEvent.A01 = j;
                                iABViewableEvent.A00 = j2;
                                iABViewableEvent.A04 = zonedValueA015;
                                iABViewableEvent.A02 = j11;
                                iABViewableEvent.A05 = string82;
                                iABViewableEvent.A03 = mkt;
                                iABHistoryInteractionEvent = iABViewableEvent;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                apiErrorResult = iABHistoryInteractionEvent;
                                synchronized (AnonymousClass085.A00) {
                                }
                            }
                        }
                        throw new NoSuchElementException(AbstractC22351AkC.A00(1));
                    case 24:
                        IABEmptyEvent iABEmptyEvent23 = IABEvent.A04;
                        ZonedValue zonedValueA016 = A01(parcel);
                        long j13 = parcel.readLong();
                        long j14 = parcel.readLong();
                        try {
                        } catch (NoSuchElementException unused2) {
                            C18960nH.A0G("IABNonViewableEvent", "IABNVSource enums read from parcel are not valid, this should never happen!");
                            mkt = null;
                        }
                        for (MKT mkt2 : MKT.values()) {
                            Long lValueOf5 = Long.valueOf(mkt2.mValue);
                            if (lValueOf5 != null && lValueOf5.longValue() == j14) {
                                IABNonViewableEvent iABNonViewableEvent = new IABNonViewableEvent(MJe.A0M, string44, j, j2);
                                iABNonViewableEvent.A01 = j;
                                iABNonViewableEvent.A00 = j2;
                                iABNonViewableEvent.A04 = zonedValueA016;
                                iABNonViewableEvent.A02 = j13;
                                iABNonViewableEvent.A03 = mkt2;
                                iABHistoryInteractionEvent = iABNonViewableEvent;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                apiErrorResult = iABHistoryInteractionEvent;
                                synchronized (AnonymousClass085.A00) {
                                }
                            }
                        }
                        throw new NoSuchElementException(AbstractC22351AkC.A00(1));
                    case 25:
                        IABEmptyEvent iABEmptyEvent24 = IABEvent.A04;
                        try {
                            String string83 = parcel.readString();
                            if (string83 == null) {
                                string83 = "";
                            }
                            String string84 = parcel.readString();
                            if (string84 == null) {
                                string84 = "";
                            }
                            String string85 = parcel.readString();
                            String str3 = string85 != null ? string85 : "";
                            mkeValueOf2 = MKE.valueOf(string83);
                            mkeValueOf = MKE.valueOf(string84);
                            pidValueOf = Pid.valueOf(str3);
                        } catch (IllegalArgumentException unused3) {
                            C18960nH.A0G("IABChangeViewModeEvent", "View mode enums read from parcel are not valid, this should never happen");
                            mkeValueOf = MKE.FULL_SCREEN;
                            pidValueOf = Pid.AUTO;
                            mkeValueOf2 = mkeValueOf;
                        }
                        String string86 = parcel.readString();
                        Double dA0j = AbstractC50866Og1.A0j(parcel);
                        Long lA0a2 = C18O.A0a(parcel);
                        boolean zA1P4 = AnonymousClass001.A1P(parcel.readByte(), 1);
                        C24750yX.A0G(mkeValueOf2, 4);
                        AbstractC93754aD.A1M(mkeValueOf, pidValueOf);
                        IABChangeViewModeEvent iABChangeViewModeEvent = new IABChangeViewModeEvent(MJe.A06, string44, j, j2);
                        iABChangeViewModeEvent.A01 = j;
                        iABChangeViewModeEvent.A00 = j2;
                        iABChangeViewModeEvent.A03 = mkeValueOf2;
                        iABChangeViewModeEvent.A04 = mkeValueOf;
                        iABChangeViewModeEvent.A02 = pidValueOf;
                        iABChangeViewModeEvent.A07 = string86;
                        iABChangeViewModeEvent.A05 = dA0j;
                        iABChangeViewModeEvent.A06 = lA0a2;
                        iABChangeViewModeEvent.A08 = zA1P4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABChangeViewModeEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 26:
                        IABFirstContentfulPaintEvent iABFirstContentfulPaintEvent = new IABFirstContentfulPaintEvent(MJe.A0B, string44, j, j2);
                        iABFirstContentfulPaintEvent.A00 = j2;
                        iABHistoryInteractionEvent = iABFirstContentfulPaintEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 27:
                        IABEmptyEvent iABEmptyEvent25 = IABEvent.A04;
                        String string87 = parcel.readString();
                        String string88 = parcel.readString();
                        String string89 = parcel.readString();
                        String string90 = parcel.readString();
                        IabCommonTrait iabCommonTraitA009 = A00(parcel);
                        ArrayList arrayListA0p4 = C18O.A0p(parcel, MJC.class);
                        if (arrayListA0p4 == null) {
                            arrayListA0p4 = null;
                        }
                        MJR[] mjrArrValues = MJR.values();
                        int length = mjrArrValues.length;
                        int i21 = 0;
                        int i22 = 0;
                        while (true) {
                            if (i22 < length) {
                                mjr = mjrArrValues[i22];
                                if (!C24750yX.areEqual(mjr.name(), string87)) {
                                    i22++;
                                }
                            } else {
                                mjr = MJR.A2m;
                            }
                        }
                        Integer[] numArrA00 = C0RG.A00(5);
                        int length2 = numArrA00.length;
                        while (true) {
                            if (i21 < length2) {
                                num7 = numArrA00[i21];
                                if (!C24750yX.areEqual(AbstractC47163MdS.A00(num7), string88)) {
                                    i21++;
                                }
                            } else {
                                num7 = C0RG.A0Y;
                            }
                        }
                        apiErrorResult = new IABUnifiedEvent(iabCommonTraitA009, mjr, num7, string44, string89, string90, arrayListA0p4, j, j2);
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 28:
                        IABEmptyEvent iABEmptyEvent26 = IABEvent.A04;
                        String string91 = parcel.readString();
                        if (string91 == null) {
                            string91 = "";
                        }
                        String string92 = parcel.readString();
                        if (string92 == null) {
                            string92 = "";
                        }
                        int i23 = parcel.readInt();
                        String string93 = parcel.readString();
                        if (string93 == null) {
                            string93 = "";
                        }
                        String string94 = parcel.readString();
                        String string95 = parcel.readString();
                        String string96 = parcel.readString();
                        String string97 = parcel.readString();
                        String string98 = parcel.readString();
                        Integer num9 = (Integer) AbstractC93744aC.A0d(parcel, Integer.TYPE);
                        Class cls4 = Boolean.TYPE;
                        Boolean bool5 = (Boolean) AbstractC93744aC.A0d(parcel, cls4);
                        Boolean bool6 = (Boolean) AbstractC93744aC.A0d(parcel, cls4);
                        Boolean bool7 = (Boolean) AbstractC93744aC.A0d(parcel, cls4);
                        Boolean bool8 = (Boolean) AbstractC93744aC.A0d(parcel, cls4);
                        String string99 = parcel.readString();
                        String string100 = parcel.readString();
                        String string101 = parcel.readString();
                        Boolean bool9 = (Boolean) AbstractC93744aC.A0d(parcel, cls4);
                        Integer num10 = (Integer) AbstractC93744aC.A0d(parcel, Integer.TYPE);
                        Class cls5 = Boolean.TYPE;
                        Boolean bool10 = (Boolean) AbstractC93744aC.A0d(parcel, cls5);
                        Boolean bool11 = (Boolean) AbstractC93744aC.A0d(parcel, cls5);
                        IABBookmarkCensoredEvent iABBookmarkCensoredEvent = new IABBookmarkCensoredEvent(MJe.A05, "", j, j2);
                        iABBookmarkCensoredEvent.A02 = j;
                        iABBookmarkCensoredEvent.A01 = j2;
                        iABBookmarkCensoredEvent.A0M = string91;
                        iABBookmarkCensoredEvent.A0G = string92;
                        iABBookmarkCensoredEvent.A00 = i23;
                        iABBookmarkCensoredEvent.A0K = string93;
                        iABBookmarkCensoredEvent.A0C = string94;
                        iABBookmarkCensoredEvent.A0I = string95;
                        iABBookmarkCensoredEvent.A0H = string96;
                        iABBookmarkCensoredEvent.A0J = string97;
                        iABBookmarkCensoredEvent.A0L = string98;
                        iABBookmarkCensoredEvent.A0A = num9;
                        iABBookmarkCensoredEvent.A06 = bool5;
                        iABBookmarkCensoredEvent.A07 = bool6;
                        iABBookmarkCensoredEvent.A04 = bool7;
                        iABBookmarkCensoredEvent.A03 = bool8;
                        iABBookmarkCensoredEvent.A0D = string99;
                        iABBookmarkCensoredEvent.A0F = string100;
                        iABBookmarkCensoredEvent.A0E = string101;
                        iABBookmarkCensoredEvent.A05 = bool9;
                        iABBookmarkCensoredEvent.A0B = num10;
                        iABBookmarkCensoredEvent.A08 = bool10;
                        iABBookmarkCensoredEvent.A09 = bool11;
                        iABHistoryInteractionEvent = iABBookmarkCensoredEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 29:
                        IABEmptyEvent iABEmptyEvent27 = IABEvent.A04;
                        long j15 = parcel.readLong();
                        String string102 = parcel.readString();
                        IabCommonTrait iabCommonTraitA0010 = A00(parcel);
                        String string103 = parcel.readString();
                        String string104 = parcel.readString();
                        IABCheckoutStartEvent iABCheckoutStartEvent = new IABCheckoutStartEvent(MJe.A07, string44, j, j2);
                        iABCheckoutStartEvent.A00 = j;
                        iABCheckoutStartEvent.A01 = j15;
                        iABCheckoutStartEvent.A05 = string102;
                        iABCheckoutStartEvent.A02 = iabCommonTraitA0010;
                        iABCheckoutStartEvent.A03 = string103;
                        iABCheckoutStartEvent.A04 = string104;
                        iABHistoryInteractionEvent = iABCheckoutStartEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 30:
                        IABEmptyEvent iABEmptyEvent28 = IABEvent.A04;
                        String string105 = parcel.readString();
                        String string106 = parcel.readString();
                        String string107 = parcel.readString();
                        String str4 = string44;
                        IABAPMDetectedEvent iABAPMDetectedEvent = new IABAPMDetectedEvent(MJe.A03, str4, j, j);
                        iABAPMDetectedEvent.A05 = str4;
                        iABAPMDetectedEvent.A01 = j;
                        iABAPMDetectedEvent.A00 = j2;
                        iABAPMDetectedEvent.A03 = string105;
                        iABAPMDetectedEvent.A04 = string106;
                        iABAPMDetectedEvent.A02 = string107;
                        iABHistoryInteractionEvent = iABAPMDetectedEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 31:
                        IABEmptyEvent iABEmptyEvent29 = IABEvent.A04;
                        long j16 = parcel.readLong();
                        String string108 = parcel.readString();
                        String string109 = parcel.readString();
                        String string110 = parcel.readString();
                        String string111 = parcel.readString();
                        String string112 = parcel.readString();
                        IABAPMSelectedEvent iABAPMSelectedEvent = new IABAPMSelectedEvent(MJe.A04, string44, j, j2);
                        iABAPMSelectedEvent.A00 = j;
                        iABAPMSelectedEvent.A01 = j16;
                        iABAPMSelectedEvent.A05 = string108;
                        iABAPMSelectedEvent.A06 = string109;
                        iABAPMSelectedEvent.A04 = string110;
                        iABAPMSelectedEvent.A03 = string111;
                        iABAPMSelectedEvent.A02 = string112;
                        iABHistoryInteractionEvent = iABAPMSelectedEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 32:
                        IABEmptyEvent iABEmptyEvent30 = IABEvent.A04;
                        String string113 = parcel.readString();
                        String string114 = parcel.readString();
                        String string115 = parcel.readString();
                        String str5 = string44;
                        IABLoginFormEvent iABLoginFormEvent = new IABLoginFormEvent(MJe.A0L, str5, j, j2);
                        iABLoginFormEvent.A04 = str5;
                        iABLoginFormEvent.A00 = j;
                        iABLoginFormEvent.A02 = string113;
                        iABLoginFormEvent.A03 = string114;
                        iABLoginFormEvent.A01 = string115;
                        iABHistoryInteractionEvent = iABLoginFormEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        IABEmptyEvent iABEmptyEvent31 = IABEvent.A04;
                        long j17 = parcel.readLong();
                        String string116 = parcel.readString();
                        IabCommonTrait iabCommonTraitA0011 = A00(parcel);
                        String string117 = parcel.readString();
                        String string118 = parcel.readString();
                        Double dA0j2 = string118 != null ? AbstractC18190lo.A0j(string118) : null;
                        String string119 = parcel.readString();
                        String string120 = parcel.readString();
                        String string121 = parcel.readString();
                        IABPixelEvent iABPixelEvent = new IABPixelEvent(MJe.A0T, string44, j, j2);
                        iABPixelEvent.A00 = j;
                        iABPixelEvent.A01 = j17;
                        iABPixelEvent.A08 = string116;
                        iABPixelEvent.A02 = iabCommonTraitA0011;
                        iABPixelEvent.A07 = string117;
                        iABPixelEvent.A03 = dA0j2;
                        iABPixelEvent.A06 = string119;
                        iABPixelEvent.A04 = string120;
                        iABPixelEvent.A05 = string121;
                        iABHistoryInteractionEvent = iABPixelEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    case 34:
                        IABEmptyEvent iABEmptyEvent32 = IABEvent.A04;
                        String string122 = parcel.readString();
                        String string123 = parcel.readString();
                        String string124 = parcel.readString();
                        String string125 = parcel.readString();
                        ArrayList<String> arrayListCreateStringArrayList14 = parcel.createStringArrayList();
                        C24750yX.A0K(arrayListCreateStringArrayList14, AbstractC44809L6o.A00(3));
                        String string126 = parcel.readString();
                        Double dA0j3 = string126 != null ? AbstractC18190lo.A0j(string126) : null;
                        String string127 = parcel.readString();
                        C24750yX.A0G(arrayListCreateStringArrayList14, 8);
                        IABPaymentRequestEvent iABPaymentRequestEvent = new IABPaymentRequestEvent(MJe.A0R, string44, j, j);
                        iABPaymentRequestEvent.A08 = string44;
                        iABPaymentRequestEvent.A01 = j;
                        iABPaymentRequestEvent.A00 = j2;
                        iABPaymentRequestEvent.A05 = string122;
                        iABPaymentRequestEvent.A03 = string123;
                        iABPaymentRequestEvent.A06 = string124;
                        iABPaymentRequestEvent.A07 = string125;
                        iABPaymentRequestEvent.A09 = arrayListCreateStringArrayList14;
                        iABPaymentRequestEvent.A02 = dA0j3;
                        iABPaymentRequestEvent.A04 = string127;
                        iABHistoryInteractionEvent = iABPaymentRequestEvent;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        apiErrorResult = iABHistoryInteractionEvent;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                    default:
                        apiErrorResult = IABEvent.A04;
                        synchronized (AnonymousClass085.A00) {
                        }
                        break;
                }
            case 30:
                MediaAccuracyGLRenderer mediaAccuracyGLRenderer = new MediaAccuracyGLRenderer();
                mediaAccuracyGLRenderer.A00 = ECI.A03(parcel, mediaAccuracyGLRenderer) == 0 ? null : (RelativeImageOverlayParams) RelativeImageOverlayParams.CREATOR.createFromParcel(parcel);
                mediaAccuracyGLRenderer.A01 = parcel.readString();
                parcelable = mediaAccuracyGLRenderer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                MediaAccuracyMediaSegment mediaAccuracyMediaSegment = new MediaAccuracyMediaSegment();
                mediaAccuracyMediaSegment.A04 = ECI.A03(parcel, mediaAccuracyMediaSegment) != 0 ? parcel.readString() : null;
                mediaAccuracyMediaSegment.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                mediaAccuracyMediaSegment.A07 = ECI.A1Z(parcel);
                mediaAccuracyMediaSegment.A01 = parcel.readInt();
                mediaAccuracyMediaSegment.A00 = parcel.readFloat();
                mediaAccuracyMediaSegment.A02 = parcel.readInt();
                mediaAccuracyMediaSegment.A03 = parcel.readInt();
                mediaAccuracyMediaSegment.A05 = C18P.A0j(parcel);
                parcelable = mediaAccuracyMediaSegment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams = new MediaAccuracyMediaTranscodeParams();
                ClassLoader classLoaderA0Q = C18O.A0Q(mediaAccuracyMediaTranscodeParams);
                mediaAccuracyMediaTranscodeParams.A00 = parcel.readInt();
                mediaAccuracyMediaTranscodeParams.A01 = parcel.readInt();
                mediaAccuracyMediaTranscodeParams.A02 = parcel.readInt();
                int i24 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i24);
                int iA013 = 0;
                int iA014 = 0;
                while (iA014 < i24) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u5, iA014);
                }
                mediaAccuracyMediaTranscodeParams.A05 = ImmutableList.copyOf((Collection) arrayListA0u5);
                mediaAccuracyMediaTranscodeParams.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                mediaAccuracyMediaTranscodeParams.A09 = C18P.A1T(parcel);
                mediaAccuracyMediaTranscodeParams.A0A = ECI.A1Y(parcel);
                mediaAccuracyMediaTranscodeParams.A03 = parcel.readInt();
                int i25 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i25);
                while (iA013 < i25) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u6, iA013);
                }
                mediaAccuracyMediaTranscodeParams.A06 = ImmutableList.copyOf((Collection) arrayListA0u6);
                mediaAccuracyMediaTranscodeParams.A04 = parcel.readInt();
                mediaAccuracyMediaTranscodeParams.A07 = parcel.readString();
                parcelable = mediaAccuracyMediaTranscodeParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MediaAccuracyMediaTranscodeParamsMismatchDetail mediaAccuracyMediaTranscodeParamsMismatchDetail = new MediaAccuracyMediaTranscodeParamsMismatchDetail();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(mediaAccuracyMediaTranscodeParamsMismatchDetail);
                if (parcel.readInt() == 0) {
                    mediaAccuracyMediaTranscodeParamsMismatchDetail.A00 = null;
                } else {
                    mediaAccuracyMediaTranscodeParamsMismatchDetail.A00 = (MediaAccuracyMediaTranscodeParams) parcel.readParcelable(classLoaderA0Q2);
                }
                mediaAccuracyMediaTranscodeParamsMismatchDetail.A01 = parcel.readInt() != 0 ? (MediaAccuracyMediaTranscodeParams) parcel.readParcelable(classLoaderA0Q2) : null;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i26 = parcel.readInt();
                for (int i27 = 0; i27 < i26; i27++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                mediaAccuracyMediaTranscodeParamsMismatchDetail.A02 = Collections.unmodifiableSet(hashSetA0x);
                parcelable = mediaAccuracyMediaTranscodeParamsMismatchDetail;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                AudioTranscriptionParam audioTranscriptionParam = new AudioTranscriptionParam();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(audioTranscriptionParam);
                int iA015 = 0;
                audioTranscriptionParam.A03 = AbstractC93754aD.A1R(parcel.readInt());
                int i28 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i28);
                int iA016 = 0;
                while (iA016 < i28) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u7, iA016);
                }
                audioTranscriptionParam.A00 = ImmutableList.copyOf((Collection) arrayListA0u7);
                int i29 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i29);
                while (iA015 < i29) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u8, iA015);
                }
                audioTranscriptionParam.A01 = ImmutableList.copyOf((Collection) arrayListA0u8);
                audioTranscriptionParam.A02 = parcel.readString();
                parcelable = audioTranscriptionParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AudioTranscriptionTokenParam audioTranscriptionTokenParam = new AudioTranscriptionTokenParam();
                audioTranscriptionTokenParam.A00 = ECI.A03(parcel, audioTranscriptionTokenParam);
                audioTranscriptionTokenParam.A03 = ECI.A1X(parcel);
                audioTranscriptionTokenParam.A01 = parcel.readInt();
                audioTranscriptionTokenParam.A02 = parcel.readString();
                parcelable = audioTranscriptionTokenParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                BottomTrayInspirationActionReason bottomTrayInspirationActionReason = new BottomTrayInspirationActionReason();
                String string128 = parcel.readString();
                if (string128 == null) {
                    throw AnonymousClass001.A0O();
                }
                bottomTrayInspirationActionReason.A00 = string128;
                availability = bottomTrayInspirationActionReason;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = availability;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InspirationLayoutModeState inspirationLayoutModeState = new InspirationLayoutModeState();
                int iA03 = ECI.A03(parcel, inspirationLayoutModeState);
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(iA03);
                int iA023 = 0;
                while (iA023 < iA03) {
                    iA023 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u9, iA023);
                }
                inspirationLayoutModeState.A01 = ImmutableList.copyOf((Collection) arrayListA0u9);
                inspirationLayoutModeState.A00 = parcel.readInt() == 0 ? null : Pg8.values()[parcel.readInt()];
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i30 = parcel.readInt();
                for (int i31 = 0; i31 < i30; i31++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                inspirationLayoutModeState.A02 = Collections.unmodifiableSet(hashSetA0x2);
                parcelable = inspirationLayoutModeState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InspirationRemixData inspirationRemixData = new InspirationRemixData();
                if (ECI.A03(parcel, inspirationRemixData) == 0) {
                    inspirationRemixData.A08 = null;
                } else {
                    inspirationRemixData.A08 = parcel.readString();
                }
                inspirationRemixData.A0F = AnonymousClass001.A1P(parcel.readInt(), 1);
                inspirationRemixData.A0G = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    inspirationRemixData.A09 = null;
                } else {
                    inspirationRemixData.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationRemixData.A04 = null;
                } else {
                    inspirationRemixData.A04 = AbstractC50864Ofz.A0b(parcel);
                }
                inspirationRemixData.A0A = parcel.readString();
                inspirationRemixData.A00 = parcel.readInt();
                inspirationRemixData.A0B = parcel.readString();
                if (parcel.readInt() == 0) {
                    inspirationRemixData.A03 = null;
                } else {
                    inspirationRemixData.A03 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationRemixData.A0C = null;
                } else {
                    inspirationRemixData.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationRemixData.A05 = null;
                } else {
                    inspirationRemixData.A05 = AbstractC50864Ofz.A0b(parcel);
                }
                inspirationRemixData.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationRemixData.A06 = null;
                } else {
                    inspirationRemixData.A06 = AbstractC50864Ofz.A0b(parcel);
                }
                if (parcel.readInt() == 0) {
                    inspirationRemixData.A07 = null;
                } else {
                    inspirationRemixData.A07 = AbstractC50864Ofz.A0b(parcel);
                }
                inspirationRemixData.A0D = parcel.readString();
                inspirationRemixData.A02 = parcel.readInt() != 0 ? Pg8.values()[parcel.readInt()] : null;
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i32 = parcel.readInt();
                for (int i33 = 0; i33 < i32; i33++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                inspirationRemixData.A0E = Collections.unmodifiableSet(hashSetA0x3);
                parcelable = inspirationRemixData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                InspirationRemixableVideoAssetMetaData inspirationRemixableVideoAssetMetaData = new InspirationRemixableVideoAssetMetaData();
                inspirationRemixableVideoAssetMetaData.A08 = AbstractC50865Og0.A1Y(parcel, inspirationRemixableVideoAssetMetaData);
                inspirationRemixableVideoAssetMetaData.A00 = parcel.readInt();
                inspirationRemixableVideoAssetMetaData.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    inspirationRemixableVideoAssetMetaData.A02 = null;
                } else {
                    inspirationRemixableVideoAssetMetaData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    inspirationRemixableVideoAssetMetaData.A03 = null;
                } else {
                    inspirationRemixableVideoAssetMetaData.A03 = parcel.readString();
                }
                inspirationRemixableVideoAssetMetaData.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                inspirationRemixableVideoAssetMetaData.A05 = parcel.readString();
                inspirationRemixableVideoAssetMetaData.A06 = parcel.readString();
                inspirationRemixableVideoAssetMetaData.A07 = C18P.A0j(parcel);
                parcelable = inspirationRemixableVideoAssetMetaData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                InspirationContextualFeatureData inspirationContextualFeatureData = new InspirationContextualFeatureData();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(inspirationContextualFeatureData);
                if (parcel.readInt() == 0) {
                    inspirationContextualFeatureData.A04 = null;
                } else {
                    inspirationContextualFeatureData.A04 = AbstractC50866Og1.A0j(parcel);
                }
                int iA017 = 0;
                if (parcel.readInt() == 0) {
                    inspirationContextualFeatureData.A01 = null;
                } else {
                    int i34 = parcel.readInt();
                    ArrayList arrayListA0u10 = AnonymousClass001.A0u(i34);
                    for (int i35 = 0; i35 < i34; i35++) {
                        AbstractC50866Og1.A15(parcel, arrayListA0u10);
                    }
                    inspirationContextualFeatureData.A01 = ImmutableList.copyOf((Collection) arrayListA0u10);
                }
                if (parcel.readInt() == 0) {
                    inspirationContextualFeatureData.A02 = null;
                } else {
                    int i36 = parcel.readInt();
                    ArrayList arrayListA0u11 = AnonymousClass001.A0u(i36);
                    for (int i37 = 0; i37 < i36; i37++) {
                        AnonymousClass001.A1J(arrayListA0u11, parcel.readInt());
                    }
                    inspirationContextualFeatureData.A02 = ImmutableList.copyOf((Collection) arrayListA0u11);
                }
                if (parcel.readInt() == 0) {
                    inspirationContextualFeatureData.A03 = null;
                } else {
                    int i38 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i38);
                    while (iA017 < i38) {
                        iA017 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u12, iA017);
                    }
                    inspirationContextualFeatureData.A03 = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                inspirationContextualFeatureData.A00 = parcel.readInt() != 0 ? AbstractC50863Ofy.A0T(parcel) : null;
                inspirationContextualFeatureData.A05 = C18P.A0j(parcel);
                parcelable = inspirationContextualFeatureData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                InspirationContextualFeatureInfo inspirationContextualFeatureInfo = new InspirationContextualFeatureInfo();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(inspirationContextualFeatureInfo);
                if (parcel.readInt() == 0) {
                    inspirationContextualFeatureInfo.A02 = null;
                } else {
                    inspirationContextualFeatureInfo.A02 = (InspirationContextualFeatureData) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    inspirationContextualFeatureInfo.A00 = null;
                } else {
                    inspirationContextualFeatureInfo.A00 = EnumC52210Pfz.values()[parcel.readInt()];
                }
                inspirationContextualFeatureInfo.A01 = parcel.readInt() != 0 ? EnumC52170Pea.values()[parcel.readInt()] : null;
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i39 = parcel.readInt();
                for (int i40 = 0; i40 < i39; i40++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                inspirationContextualFeatureInfo.A03 = Collections.unmodifiableSet(hashSetA0x4);
                parcelable = inspirationContextualFeatureInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                InspirationIdScoreFeatureValue inspirationIdScoreFeatureValue = new InspirationIdScoreFeatureValue();
                inspirationIdScoreFeatureValue.A01 = ECI.A03(parcel, inspirationIdScoreFeatureValue);
                inspirationIdScoreFeatureValue.A02 = parcel.readString();
                inspirationIdScoreFeatureValue.A00 = parcel.readDouble();
                parcelable = inspirationIdScoreFeatureValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                EMPMediaGradientBackground eMPMediaGradientBackground = new EMPMediaGradientBackground();
                eMPMediaGradientBackground.A00 = ECI.A03(parcel, eMPMediaGradientBackground);
                eMPMediaGradientBackground.A01 = parcel.readInt();
                parcelable = eMPMediaGradientBackground;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                EMPMediaModel eMPMediaModel = new EMPMediaModel();
                if (ECI.A03(parcel, eMPMediaModel) == 0) {
                    eMPMediaModel.A00 = null;
                } else {
                    eMPMediaModel.A00 = (ComposerMedia) ComposerMedia.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    eMPMediaModel.A03 = null;
                } else {
                    eMPMediaModel.A03 = Boolean.valueOf(ECI.A1X(parcel));
                }
                if (parcel.readInt() == 0) {
                    eMPMediaModel.A02 = null;
                } else {
                    eMPMediaModel.A02 = AbstractC50866Og1.A0T(parcel);
                }
                eMPMediaModel.A01 = parcel.readInt() != 0 ? AbstractC50866Og1.A0N(parcel) : null;
                eMPMediaModel.A04 = C18P.A0j(parcel);
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i41 = parcel.readInt();
                for (int i42 = 0; i42 < i41; i42++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                eMPMediaModel.A05 = Collections.unmodifiableSet(hashSetA0x5);
                parcelable = eMPMediaModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                EMPModel eMPModel = new EMPModel();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(eMPModel);
                if (parcel.readInt() == 0) {
                    eMPModel.A02 = null;
                } else {
                    eMPModel.A02 = (InspirationEffect) InspirationEffect.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    eMPModel.A04 = null;
                } else {
                    int i43 = parcel.readInt();
                    ArrayList arrayListA0u13 = AnonymousClass001.A0u(i43);
                    int iA024 = 0;
                    while (iA024 < i43) {
                        iA024 = ECI.A02(parcel, InspirationFont.CREATOR, arrayListA0u13, iA024);
                    }
                    eMPModel.A04 = ImmutableList.copyOf((Collection) arrayListA0u13);
                }
                if (parcel.readInt() == 0) {
                    eMPModel.A00 = null;
                } else {
                    eMPModel.A00 = (EMPMediaModel) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    eMPModel.A03 = null;
                } else {
                    eMPModel.A03 = (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                }
                eMPModel.A01 = parcel.readInt() != 0 ? (EMPOverlayModel) parcel.readParcelable(classLoaderA0Q6) : null;
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i44 = parcel.readInt();
                for (int i45 = 0; i45 < i44; i45++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x6);
                }
                eMPModel.A05 = Collections.unmodifiableSet(hashSetA0x6);
                parcelable = eMPModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                EMPOverlayModel eMPOverlayModel = new EMPOverlayModel();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(eMPOverlayModel);
                int i46 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i46);
                int iA018 = 0;
                while (iA018 < i46) {
                    iA018 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u14, iA018);
                }
                eMPOverlayModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u14);
                parcelable = eMPOverlayModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                EMPPreviewOverlay eMPPreviewOverlay = new EMPPreviewOverlay();
                eMPPreviewOverlay.A00 = ECI.A03(parcel, eMPPreviewOverlay) == 0 ? null : (InspirationOverlayParamsHolder) InspirationOverlayParamsHolder.CREATOR.createFromParcel(parcel);
                parcelable = eMPPreviewOverlay;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AIBackdropImage aIBackdropImage = new AIBackdropImage();
                aIBackdropImage.A02 = ECI.A0x(parcel, aIBackdropImage);
                aIBackdropImage.A07 = AnonymousClass001.A1P(parcel.readInt(), 1);
                aIBackdropImage.A08 = C18P.A1T(parcel);
                aIBackdropImage.A09 = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    aIBackdropImage.A03 = null;
                } else {
                    aIBackdropImage.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    aIBackdropImage.A01 = null;
                } else {
                    aIBackdropImage.A01 = AbstractC50866Og1.A0T(parcel);
                }
                aIBackdropImage.A04 = parcel.readString();
                aIBackdropImage.A05 = parcel.readString();
                aIBackdropImage.A00 = parcel.readInt() != 0 ? (InspirationStickerParams) InspirationStickerParams.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i47 = parcel.readInt();
                for (int i48 = 0; i48 < i47; i48++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x7);
                }
                aIBackdropImage.A06 = Collections.unmodifiableSet(hashSetA0x7);
                parcelable = aIBackdropImage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                AIExpanderImage aIExpanderImage = new AIExpanderImage();
                aIExpanderImage.A01 = ECI.A0x(parcel, aIExpanderImage);
                aIExpanderImage.A00 = parcel.readInt() == 0 ? null : AbstractC50866Og1.A0T(parcel);
                aIExpanderImage.A02 = parcel.readString();
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i49 = parcel.readInt();
                for (int i50 = 0; i50 < i49; i50++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x8);
                }
                aIExpanderImage.A03 = Collections.unmodifiableSet(hashSetA0x8);
                parcelable = aIExpanderImage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                apiErrorResult = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return A03(parcel, i3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f3137$t) {
            case 0:
                return new FullName[i];
            case 1:
                return new GuidedActionItem[i];
            case 2:
                return new ApiErrorResult[i];
            case 3:
                return new Availability[i];
            case 4:
                return new CheckoutSetupPayload[i];
            case 5:
                return new DisclaimerBodyUrlRanges[i];
            case 6:
                return new DisclaimerText[i];
            case 7:
                return new IABAdsBwIntegrationExtension[i];
            case 8:
                return new IABAdsContext[i];
            case 9:
                return new IABAdsMetaCheckoutDataExtension[i];
            case 10:
                return new IABAdsMetaCheckoutPaymentsSDKDataExtension[i];
            case 11:
                return new IABAdsStateRestorationDataExtension[i];
            case 12:
                return new IABAgenticSheetEntrypointPostClickDataExtension[i];
            case 13:
                return new IABBookmarkDataExtension[i];
            case 14:
                return new IABBwPayPalExtension[i];
            case 15:
                return new IABDynamicAdsExtension[i];
            case 16:
                return new IABPostClickPersonalizationDataExtension[i];
            case 17:
                return new IABWatchAndBrowseWebToWAExtension[i];
            case 18:
                return new IabAdCreativeOptimizationConfigByType[i];
            case 19:
                return new IgPromoAdsExtension[i];
            case 20:
                return new IgPromoAdsPromoCode[i];
            case 21:
                return new MessagingExtensionType[i];
            case 22:
                return new MetaCheckoutExperienceType[i];
            case 23:
                return new PaymentConfig[i];
            case 24:
                return new PaypalData[i];
            case 25:
                return new ReceiverInfo[i];
            case 26:
                return new ShopsExtensionData[i];
            case 27:
                return new IABBwPContext[i];
            case 28:
                return new IABBwPExtension[i];
            case 29:
                return new IABEvent[i];
            case 30:
                return new MediaAccuracyGLRenderer[i];
            case 31:
                return new MediaAccuracyMediaSegment[i];
            case 32:
                return new MediaAccuracyMediaTranscodeParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new MediaAccuracyMediaTranscodeParamsMismatchDetail[i];
            case 34:
                return new AudioTranscriptionParam[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new AudioTranscriptionTokenParam[i];
            case 36:
                return new BottomTrayInspirationActionReason[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new InspirationLayoutModeState[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new InspirationRemixData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new InspirationRemixableVideoAssetMetaData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new InspirationContextualFeatureData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new InspirationContextualFeatureInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new InspirationIdScoreFeatureValue[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new EMPMediaGradientBackground[i];
            case 44:
                return new EMPMediaModel[i];
            case 45:
                return new EMPModel[i];
            case 46:
                return new EMPOverlayModel[i];
            case 47:
                return new EMPPreviewOverlay[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new AIBackdropImage[i];
            case 49:
                return new AIExpanderImage[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new VideoConversionConfiguration[i];
            case 51:
                return new InspirationMagicMontageData[i];
            case 52:
                return new CameraState[i];
            case 53:
                return new ClipZoomCropParamsBackup[i];
            case 54:
                return new DownloadRemoteMediaInUEGModel[i];
            case 55:
                return new FbShortsAudioAggregationConfig[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new InspirationAIBackdropData[i];
            case 57:
                return new InspirationAIExpanderData[i];
            case 58:
                return new InspirationAiImagineData[i];
            case 59:
                return new InspirationAvatarStickerModel[i];
            case 60:
                return new InspirationBackgroundStyleModel[i];
            case 61:
                return new InspirationBottomTrayState[i];
            case 62:
                return new InspirationEffect[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new InspirationEffectCapabilityConfig[i];
            case 64:
                return new InspirationEffectManifest[i];
            case 65:
                return new InspirationEffectWithSource[i];
            case 66:
                return new InspirationEffectsModel[i];
            case 67:
                return new InspirationFbShortsGallerySelectedMediasModel[i];
            case 68:
                return new InspirationFontModel[i];
            case 69:
                return new InspirationFormChooserState[i];
            case 70:
                return new InspirationFormModel[i];
            case 71:
                return new InspirationGenAIMediaUploadInfo[i];
            case 72:
                return new InspirationInlineEffectsTrayState[i];
            case 73:
                return new InspirationMultiCaptureState[i];
            case 74:
                return new InspirationMusicStickerStyleModel[i];
            case 75:
                return new InspirationNavigationState[i];
            case 76:
                return new InspirationPostAction[i];
            case 77:
                return new InspirationPreviewBounds[i];
            case 78:
                return new InspirationPublishState[i];
            case 79:
                return new InspirationState[i];
            case 80:
                return new InspirationStaticStickerModel[i];
            case 81:
                return new InspirationStickerAssetModel[i];
            case 82:
                return new InspirationStickerInventory[i];
            case 83:
                return new InspirationTTSParams[i];
            case 84:
                return new InspirationTTSVoiceType[i];
            case 85:
                return new InspirationTimelineEditorBackupData[i];
            case 86:
                return new InspirationVideoCropParams[i];
            case 87:
                return new InspirationVideoEditingData[i];
            case 88:
                return new InspirationVideoPlaybackState[i];
            case 89:
                return new InspirationVideoSegment[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new InspirationVideoTemplate[i];
            case 91:
                return new InspirationVideoTemplateAudioTrack[i];
            case 92:
                return new InspirationVideoTemplateMusicAudioClip[i];
            case 93:
                return new InspirationVideoTemplateOriginalAudioClip[i];
            case 94:
                return new InspirationVideoTemplateTransitionContext[i];
            case 95:
                return new InspirationVideoTemplateVideoAREffect[i];
            case 96:
                return new InspirationVideoTemplateVideoClip[i];
            case 97:
                return new InspirationVideoTemplateVideoIGLUEffect[i];
            case 98:
                return new InspirationVideoTemplateVideoIGLUEffectProperty[i];
            case 99:
                return new InspirationVideoTemplateVideoIGLUEffectPropertyKeyframe[i];
            default:
                return C18N.A1Z();
        }
    }
}
