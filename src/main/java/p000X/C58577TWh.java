package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.audience.model.interfaces.StoryDestinationConfiguration;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.composer.mediaeffect.model.ComposerMediaTemplate;
import com.facebook.composer.minutiae.model.MinutiaeObject;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.model.GraphQLPage;
import com.facebook.graphql.model.GraphQLPageRecommendationsTag;
import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.facebook.inspiration.reshare.ipc.ReshareToStoryPublishMetadata;
import com.facebook.inspiration.wysiwyg.texteditor.model.StyleCacheData;
import com.facebook.interstitial.api.FQLFetchInterstitialResult;
import com.facebook.interstitial.api.FQLFetchInterstitialsParams;
import com.facebook.interstitial.api.InterstitialNUXFetchResult;
import com.facebook.interstitial.logging.LogInterstitialParams;
import com.facebook.iorg.common.upsell.model.PromoDataModel;
import com.facebook.iorg.common.upsell.model.ZeroPromoParams;
import com.facebook.iorg.common.upsell.server.UpsellDialogScreenContent;
import com.facebook.iorg.common.upsell.server.UpsellPromo;
import com.facebook.iorg.common.upsell.server.ZeroPromoResult;
import com.facebook.iorg.common.upsell.server.ZeroRecommendedPromoResult;
import com.facebook.iorg.common.upsell.server.ZeroSmartUpsellButton;
import com.facebook.iorg.common.upsell.server.ZeroSmartUpsellResult;
import com.facebook.iorg.common.zero.IorgDialogDisplayContext;
import com.facebook.ipc.composer.config.ComposerConfiguration;
import com.facebook.ipc.composer.model.AdsAnimatorConfiguration;
import com.facebook.ipc.composer.model.AvatarFeatureData;
import com.facebook.ipc.composer.model.CollaborativePostContributionData;
import com.facebook.ipc.composer.model.CollaborativePromptsModel;
import com.facebook.ipc.composer.model.CommunityGivingModel;
import com.facebook.ipc.composer.model.ComposerAIGeneratedTextData;
import com.facebook.ipc.composer.model.ComposerAIRewriteState;
import com.facebook.ipc.composer.model.ComposerAchievementPostData;
import com.facebook.ipc.composer.model.ComposerActionItemData;
import com.facebook.ipc.composer.model.ComposerActionItemsData;
import com.facebook.ipc.composer.model.ComposerAffiliateLink;
import com.facebook.ipc.composer.model.ComposerAffiliateLinksData;
import com.facebook.ipc.composer.model.ComposerAutoShortFormPlaylistData;
import com.facebook.ipc.composer.model.ComposerAvatarsPostModel;
import com.facebook.ipc.composer.model.ComposerBackgroundGradientColor;
import com.facebook.ipc.composer.model.ComposerBirthdayData;
import com.facebook.ipc.composer.model.ComposerBizData;
import com.facebook.ipc.composer.model.ComposerBizReelsShareSheetDataModel;
import com.facebook.ipc.composer.model.ComposerBoostPostParams;
import com.facebook.ipc.composer.model.ComposerBouncerCopyrightCheckData;
import com.facebook.ipc.composer.model.ComposerBrandedContentData;
import com.facebook.ipc.composer.model.ComposerCallToAction;
import com.facebook.ipc.composer.model.ComposerCommentAttachedPostingData;
import com.facebook.ipc.composer.model.ComposerConvertWhatsAppLink;
import com.facebook.ipc.composer.model.ComposerCreatorStorefrontData;
import com.facebook.ipc.composer.model.ComposerCrossPostingSelectedGroup;
import com.facebook.ipc.composer.model.ComposerDestinationsBottomSheetData;
import com.facebook.ipc.composer.model.ComposerDifferentVoiceData;
import com.facebook.ipc.composer.model.ComposerDubbingData;
import com.facebook.ipc.composer.model.ComposerExternalAudio;
import com.facebook.ipc.composer.model.ComposerExternalAudioUsageData;
import com.facebook.ipc.composer.model.ComposerFanHubModel;
import com.facebook.ipc.composer.model.ComposerFanRecognitionModel;
import com.facebook.ipc.composer.model.ComposerFanWallModel;
import com.facebook.ipc.composer.model.ComposerFileData;
import com.facebook.ipc.composer.model.ComposerFundraiserForStoryData;
import com.facebook.ipc.composer.model.ComposerFxCrossPostingUpsellModel;
import com.facebook.ipc.composer.model.ComposerGetBookingsThirdPartyData;
import com.facebook.ipc.composer.model.ComposerGetGiftCardPurchasesModel;
import com.facebook.ipc.composer.model.ComposerGifFileModel;
import com.facebook.ipc.composer.model.ComposerGratitudePostModel;
import com.facebook.ipc.composer.model.ComposerGroupAnonymousPostData;
import com.facebook.ipc.composer.model.ComposerGroupConfiguration;
import com.facebook.ipc.composer.model.ComposerGroupListData;
import com.facebook.ipc.composer.model.ComposerGroupNicknameData;
import com.facebook.ipc.composer.model.ComposerGroupPostTitleModel;
import com.facebook.ipc.composer.model.ComposerGroupPostTopicModel;
import com.facebook.ipc.composer.model.ComposerGroupProfileSwitchToggleData;
import com.facebook.ipc.composer.model.ComposerGroupReshareData;
import com.facebook.ipc.composer.model.ComposerGroupsAIConversationStartersData;
import com.facebook.ipc.composer.model.ComposerGroupsChatsPostData;
import com.facebook.ipc.composer.model.ComposerGroupsWelcomePostData;
import com.facebook.ipc.composer.model.ComposerInterceptionConfig;
import com.facebook.ipc.composer.model.ComposerLaunchLoggingParams;
import com.facebook.ipc.composer.model.ComposerLocalAlertData;
import com.facebook.ipc.composer.model.ComposerLocalCommunityPostModel;
import com.facebook.ipc.composer.model.ComposerLocalDevPlatformPostDefinitionAdditionalData;
import com.facebook.ipc.composer.model.ComposerLocation;
import com.facebook.ipc.composer.model.ComposerLocationInfo;
import com.facebook.ipc.composer.model.ComposerLookingForPlayersModel;
import com.facebook.ipc.composer.model.ComposerMajorLifeEventData;
import com.facebook.ipc.composer.model.ComposerMarketplaceJobModel;
import com.facebook.ipc.composer.model.ComposerMarketplaceListingData;
import com.facebook.ipc.composer.model.ComposerMemeRemixData;
import com.facebook.ipc.composer.model.ComposerMemorialPostData;
import com.facebook.ipc.composer.model.ComposerMusicData;
import com.facebook.ipc.composer.model.ComposerNTPickerModel;
import com.facebook.ipc.composer.model.ComposerOfferData;
import com.facebook.ipc.composer.model.ComposerPageRecommendationModel;
import com.facebook.ipc.composer.model.ComposerPageRecommendationSelectedTag;
import com.facebook.ipc.composer.model.ComposerPageShareSheetConfig;
import com.facebook.ipc.composer.model.ComposerPageTargetData;
import com.facebook.ipc.composer.model.ComposerPhotoLayoutsModel;
import com.facebook.ipc.composer.model.ComposerPollData;
import com.facebook.ipc.composer.model.ComposerPollOptionData;
import com.facebook.ipc.composer.model.ComposerPostCollaboratorsData;
import com.facebook.ipc.composer.model.ComposerPostToInstagramData;
import com.facebook.ipc.composer.model.ComposerProductExclusiveModel;
import com.facebook.ipc.composer.model.ComposerProductMiniAttachment;
import com.facebook.ipc.composer.model.ComposerProfileDirectoryPostData;
import com.facebook.ipc.composer.model.ComposerProfilePlusData;
import com.facebook.ipc.composer.model.ComposerPublishJobPostCrosspostLocationData;
import com.facebook.ipc.composer.model.ComposerPublishJobPostData;
import com.facebook.ipc.composer.model.ComposerShareParams;
import com.facebook.ipc.composer.model.ComposerTaggedUser;
import com.facebook.ipc.composer.model.ComposerTargetData;
import com.facebook.ipc.composer.model.ComposerTextData;
import com.facebook.ipc.composer.model.ComposerThreedInfo;
import com.facebook.ipc.composer.model.ComposerVideoMeetupPostData;
import com.facebook.ipc.composer.model.EventsShareMetadataParam;
import com.facebook.ipc.composer.model.GoodwillProductSystem;
import com.facebook.ipc.composer.model.GoodwillVideo;
import com.facebook.ipc.composer.model.InlineSproutsSurfaceInfo;
import com.facebook.ipc.composer.model.LifeEventAttachmentData;
import com.facebook.ipc.composer.model.MarketingMessagesTopic;
import com.facebook.ipc.composer.model.MusicStickerEligibility;
import com.facebook.ipc.composer.model.NewsFeedShareAnalyticsData;
import com.facebook.ipc.composer.model.PagesComposerMigrationConfig;
import com.facebook.ipc.composer.model.PlatformConfiguration;
import com.facebook.ipc.composer.model.RMSRecommendationLoggingData;
import com.facebook.ipc.composer.model.ThrowbackCameraRollMediaInfo;
import com.facebook.ipc.composer.model.ThrowbackCard;
import com.facebook.ipc.composer.model.WorkDraftForData;
import com.facebook.ipc.composer.model.editprefilled.EditComposerPreFilledData;
import com.facebook.ipc.composer.model.richtext.ComposerRichTextStyle;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.model.NuxStep;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.pages.app.composer.activity.xytag.model.TagItem;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.simplepicker.controller.data.model.Folder;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyOption;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.timeline.majorlifeevent.creation.media.model.DefaultContent;
import com.facebook.timeline.majorlifeevent.creation.model.ComposerDateInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.TWh */
/* loaded from: classes11.dex */
public final class C58577TWh implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f3337$t;

    public C58577TWh(int i) {
        this.f3337$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A00(Parcel parcel, int i) {
        ImmutableList immutableListCopyOf;
        ComposerPublishJobPostData composerPublishJobPostData;
        switch (i) {
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                ComposerFanWallModel composerFanWallModel = new ComposerFanWallModel();
                composerFanWallModel.A00 = ECI.A0x(parcel, composerFanWallModel);
                composerPublishJobPostData = composerFanWallModel;
                break;
            case 51:
                ComposerFileData composerFileData = new ComposerFileData();
                composerFileData.A00 = ECI.A0x(parcel, composerFileData);
                composerFileData.A01 = parcel.readString();
                composerPublishJobPostData = composerFileData;
                break;
            case 52:
                ComposerFundraiserForStoryData composerFundraiserForStoryData = new ComposerFundraiserForStoryData();
                if (ECI.A03(parcel, composerFundraiserForStoryData) == 0) {
                    composerFundraiserForStoryData.A00 = null;
                } else {
                    composerFundraiserForStoryData.A00 = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                composerFundraiserForStoryData.A03 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerFundraiserForStoryData.A01 = null;
                } else {
                    composerFundraiserForStoryData.A01 = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                composerFundraiserForStoryData.A02 = parcel.readInt() != 0 ? (GraphQLTextWithEntities) NQ3.A01(parcel) : null;
                composerFundraiserForStoryData.A04 = C18P.A0j(parcel);
                composerPublishJobPostData = composerFundraiserForStoryData;
                break;
            case 53:
                ComposerFxCrossPostingUpsellModel composerFxCrossPostingUpsellModel = new ComposerFxCrossPostingUpsellModel();
                composerFxCrossPostingUpsellModel.A00 = AnonymousClass001.A1P(ECI.A03(parcel, composerFxCrossPostingUpsellModel), 1);
                composerFxCrossPostingUpsellModel.A01 = ECI.A1Z(parcel);
                composerPublishJobPostData = composerFxCrossPostingUpsellModel;
                break;
            case 54:
                ComposerGetBookingsThirdPartyData composerGetBookingsThirdPartyData = new ComposerGetBookingsThirdPartyData();
                ClassLoader classLoaderA0Q = C18O.A0Q(composerGetBookingsThirdPartyData);
                if (parcel.readInt() == 0) {
                    composerGetBookingsThirdPartyData.A00 = null;
                } else {
                    composerGetBookingsThirdPartyData.A00 = (ComposerLocalDevPlatformPostDefinitionAdditionalData) parcel.readParcelable(classLoaderA0Q);
                }
                composerGetBookingsThirdPartyData.A01 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerGetBookingsThirdPartyData.A02 = null;
                } else {
                    composerGetBookingsThirdPartyData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGetBookingsThirdPartyData.A03 = null;
                } else {
                    composerGetBookingsThirdPartyData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGetBookingsThirdPartyData.A04 = null;
                } else {
                    composerGetBookingsThirdPartyData.A04 = parcel.readString();
                }
                composerGetBookingsThirdPartyData.A05 = parcel.readString();
                composerGetBookingsThirdPartyData.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerGetBookingsThirdPartyData.A07 = C18P.A0j(parcel);
                composerPublishJobPostData = composerGetBookingsThirdPartyData;
                break;
            case 55:
                ComposerGetGiftCardPurchasesModel composerGetGiftCardPurchasesModel = new ComposerGetGiftCardPurchasesModel();
                composerGetGiftCardPurchasesModel.A00 = ECI.A0x(parcel, composerGetGiftCardPurchasesModel);
                composerGetGiftCardPurchasesModel.A01 = parcel.readString();
                composerGetGiftCardPurchasesModel.A02 = parcel.readString();
                composerGetGiftCardPurchasesModel.A03 = parcel.readString();
                composerPublishJobPostData = composerGetGiftCardPurchasesModel;
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                ComposerGifFileModel composerGifFileModel = new ComposerGifFileModel();
                composerGifFileModel.A00 = ECI.A03(parcel, composerGifFileModel) == 0 ? null : AbstractC50866Og1.A0T(parcel);
                composerPublishJobPostData = composerGifFileModel;
                break;
            case 57:
                ComposerGratitudePostModel composerGratitudePostModel = new ComposerGratitudePostModel();
                composerGratitudePostModel.A00 = ECI.A03(parcel, composerGratitudePostModel) == 0 ? null : EnumC56756SUq.values()[parcel.readInt()];
                composerGratitudePostModel.A02 = ECI.A1X(parcel);
                composerGratitudePostModel.A01 = parcel.readString();
                composerPublishJobPostData = composerGratitudePostModel;
                break;
            case 58:
                ComposerGroupAnonymousPostData composerGroupAnonymousPostData = new ComposerGroupAnonymousPostData();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(composerGroupAnonymousPostData);
                if (parcel.readInt() == 0) {
                    composerGroupAnonymousPostData.A00 = null;
                } else {
                    composerGroupAnonymousPostData.A00 = (ComposerDifferentVoiceData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    composerGroupAnonymousPostData.A03 = null;
                } else {
                    composerGroupAnonymousPostData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupAnonymousPostData.A04 = null;
                } else {
                    composerGroupAnonymousPostData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupAnonymousPostData.A01 = null;
                } else {
                    int i2 = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u);
                    }
                    composerGroupAnonymousPostData.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
                }
                if (parcel.readInt() == 0) {
                    composerGroupAnonymousPostData.A02 = null;
                } else {
                    int i4 = parcel.readInt();
                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(i4);
                    for (int i5 = 0; i5 < i4; i5++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u2);
                    }
                    composerGroupAnonymousPostData.A02 = ImmutableList.copyOf((Collection) arrayListA0u2);
                }
                if (parcel.readInt() == 0) {
                    composerGroupAnonymousPostData.A05 = null;
                } else {
                    composerGroupAnonymousPostData.A05 = parcel.readString();
                }
                composerGroupAnonymousPostData.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerGroupAnonymousPostData.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerGroupAnonymousPostData.A07 = C18P.A0j(parcel);
                composerGroupAnonymousPostData.A09 = C18P.A1T(parcel);
                composerGroupAnonymousPostData.A0A = C18P.A1T(parcel);
                composerGroupAnonymousPostData.A0B = C18P.A1T(parcel);
                composerGroupAnonymousPostData.A0C = C18P.A1T(parcel);
                composerGroupAnonymousPostData.A0D = C18P.A1T(parcel);
                composerGroupAnonymousPostData.A0E = C18P.A1T(parcel);
                composerGroupAnonymousPostData.A0F = C18P.A1T(parcel);
                composerGroupAnonymousPostData.A0G = ECI.A1Z(parcel);
                composerPublishJobPostData = composerGroupAnonymousPostData;
                break;
            case 59:
                ComposerGroupConfiguration composerGroupConfiguration = new ComposerGroupConfiguration();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(composerGroupConfiguration);
                composerGroupConfiguration.A0F = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerGroupConfiguration.A0G = C18P.A1T(parcel);
                composerGroupConfiguration.A0H = C18P.A1T(parcel);
                composerGroupConfiguration.A0I = C18P.A1T(parcel);
                composerGroupConfiguration.A0J = C18P.A1T(parcel);
                composerGroupConfiguration.A0K = C18P.A1T(parcel);
                composerGroupConfiguration.A0L = C18P.A1T(parcel);
                composerGroupConfiguration.A0M = C18P.A1T(parcel);
                composerGroupConfiguration.A0N = C18P.A1T(parcel);
                composerGroupConfiguration.A0O = C18P.A1T(parcel);
                composerGroupConfiguration.A0P = C18P.A1T(parcel);
                composerGroupConfiguration.A0Q = C18P.A1T(parcel);
                composerGroupConfiguration.A0R = C18P.A1T(parcel);
                composerGroupConfiguration.A0S = C18P.A1T(parcel);
                composerGroupConfiguration.A0T = C18P.A1T(parcel);
                composerGroupConfiguration.A0U = C18P.A1T(parcel);
                composerGroupConfiguration.A0V = C18P.A1T(parcel);
                composerGroupConfiguration.A0W = C18P.A1T(parcel);
                composerGroupConfiguration.A0X = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A03 = null;
                } else {
                    composerGroupConfiguration.A03 = (ComposerGroupAnonymousPostData) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A04 = null;
                } else {
                    composerGroupConfiguration.A04 = (ComposerGroupNicknameData) parcel.readParcelable(classLoaderA0Q3);
                }
                int i6 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i6);
                int iA01 = 0;
                while (iA01 < i6) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u3, iA01);
                }
                composerGroupConfiguration.A07 = ImmutableList.copyOf((Collection) arrayListA0u3);
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A09 = null;
                } else {
                    composerGroupConfiguration.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A0A = null;
                } else {
                    composerGroupConfiguration.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A0B = null;
                } else {
                    composerGroupConfiguration.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A06 = null;
                } else {
                    composerGroupConfiguration.A06 = (ComposerGroupReshareData) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A0C = null;
                } else {
                    composerGroupConfiguration.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A08 = null;
                } else {
                    composerGroupConfiguration.A08 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A0D = null;
                } else {
                    composerGroupConfiguration.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A01 = null;
                } else {
                    composerGroupConfiguration.A01 = (Lf3) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A02 = null;
                } else {
                    composerGroupConfiguration.A02 = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                composerGroupConfiguration.A0Y = C18P.A1T(parcel);
                composerGroupConfiguration.A0Z = C18P.A1T(parcel);
                composerGroupConfiguration.A0a = C18P.A1T(parcel);
                composerGroupConfiguration.A0b = C18P.A1T(parcel);
                composerGroupConfiguration.A0c = C18P.A1T(parcel);
                composerGroupConfiguration.A0d = C18P.A1T(parcel);
                composerGroupConfiguration.A0e = C18P.A1T(parcel);
                composerGroupConfiguration.A0f = C18P.A1T(parcel);
                composerGroupConfiguration.A0g = C18P.A1T(parcel);
                composerGroupConfiguration.A0h = C18P.A1T(parcel);
                composerGroupConfiguration.A0i = C18P.A1T(parcel);
                composerGroupConfiguration.A0j = C18P.A1T(parcel);
                composerGroupConfiguration.A0k = C18P.A1T(parcel);
                composerGroupConfiguration.A0l = C18P.A1T(parcel);
                composerGroupConfiguration.A0m = C18P.A1T(parcel);
                composerGroupConfiguration.A0n = C18P.A1T(parcel);
                composerGroupConfiguration.A0o = C18P.A1T(parcel);
                composerGroupConfiguration.A0p = C18P.A1T(parcel);
                composerGroupConfiguration.A0q = C18P.A1T(parcel);
                composerGroupConfiguration.A0r = C18P.A1T(parcel);
                composerGroupConfiguration.A0s = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerGroupConfiguration.A05 = null;
                } else {
                    composerGroupConfiguration.A05 = (ComposerGroupProfileSwitchToggleData) parcel.readParcelable(classLoaderA0Q3);
                }
                composerGroupConfiguration.A0t = ECI.A1Y(parcel);
                composerGroupConfiguration.A00 = parcel.readInt() != 0 ? EnumC32486FMe.values()[parcel.readInt()] : null;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i7 = parcel.readInt();
                for (int i8 = 0; i8 < i7; i8++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                composerGroupConfiguration.A0E = Collections.unmodifiableSet(hashSetA0x);
                composerPublishJobPostData = composerGroupConfiguration;
                break;
            case 60:
                ComposerGroupListData composerGroupListData = new ComposerGroupListData();
                if (ECI.A03(parcel, composerGroupListData) == 0) {
                    composerGroupListData.A01 = null;
                } else {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    int i9 = parcel.readInt();
                    for (int i10 = 0; i10 < i9; i10++) {
                        AbstractC50866Og1.A16(parcel, mapA0w);
                    }
                    composerGroupListData.A01 = ImmutableMap.copyOf((Map) mapA0w);
                }
                composerGroupListData.A03 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerGroupListData.A00 = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayListA0u4 = AnonymousClass001.A0u(i11);
                    for (int i12 = 0; i12 < i11; i12++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u4);
                    }
                    composerGroupListData.A00 = ImmutableList.copyOf((Collection) arrayListA0u4);
                }
                composerGroupListData.A02 = parcel.readInt() != 0 ? Boolean.valueOf(AbstractC165627oS.A1V(parcel.readInt())) : null;
                composerGroupListData.A04 = C18P.A0j(parcel);
                composerPublishJobPostData = composerGroupListData;
                break;
            case 61:
                ComposerGroupNicknameData composerGroupNicknameData = new ComposerGroupNicknameData();
                composerGroupNicknameData.A00 = AbstractC50865Og0.A1Y(parcel, composerGroupNicknameData);
                composerPublishJobPostData = composerGroupNicknameData;
                break;
            case 62:
                ComposerGroupPostTitleModel composerGroupPostTitleModel = new ComposerGroupPostTitleModel();
                if (ECI.A03(parcel, composerGroupPostTitleModel) == 0) {
                    composerGroupPostTitleModel.A01 = null;
                } else {
                    composerGroupPostTitleModel.A01 = parcel.readString();
                }
                composerGroupPostTitleModel.A00 = parcel.readInt() != 0 ? EnumC56741STy.values()[parcel.readInt()] : null;
                composerPublishJobPostData = composerGroupPostTitleModel;
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ComposerGroupPostTopicModel composerGroupPostTopicModel = new ComposerGroupPostTopicModel();
                composerGroupPostTopicModel.A00 = ECI.A03(parcel, composerGroupPostTopicModel) != 0 ? parcel.readString() : null;
                composerGroupPostTopicModel.A01 = C18P.A0j(parcel);
                composerPublishJobPostData = composerGroupPostTopicModel;
                break;
            case 64:
                ComposerGroupProfileSwitchToggleData composerGroupProfileSwitchToggleData = new ComposerGroupProfileSwitchToggleData();
                if (ECI.A03(parcel, composerGroupProfileSwitchToggleData) == 0) {
                    composerGroupProfileSwitchToggleData.A01 = null;
                } else {
                    composerGroupProfileSwitchToggleData.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupProfileSwitchToggleData.A02 = null;
                } else {
                    composerGroupProfileSwitchToggleData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupProfileSwitchToggleData.A03 = null;
                } else {
                    composerGroupProfileSwitchToggleData.A03 = parcel.readString();
                }
                composerGroupProfileSwitchToggleData.A00 = parcel.readInt() != 0 ? EnumC56755SUp.values()[parcel.readInt()] : null;
                composerPublishJobPostData = composerGroupProfileSwitchToggleData;
                break;
            case 65:
                ComposerGroupReshareData composerGroupReshareData = new ComposerGroupReshareData();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(composerGroupReshareData);
                int iA012 = 0;
                if (parcel.readInt() == 0) {
                    immutableListCopyOf = null;
                } else {
                    int i13 = parcel.readInt();
                    ArrayList arrayListA0u5 = AnonymousClass001.A0u(i13);
                    for (int i14 = 0; i14 < i13; i14++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u5);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u5);
                }
                composerGroupReshareData.A00 = immutableListCopyOf;
                int i15 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i15);
                while (iA012 < i15) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u6, iA012);
                }
                composerGroupReshareData.A01 = ImmutableList.copyOf((Collection) arrayListA0u6);
                composerPublishJobPostData = composerGroupReshareData;
                break;
            case 66:
                ComposerGroupsAIConversationStartersData composerGroupsAIConversationStartersData = new ComposerGroupsAIConversationStartersData();
                composerGroupsAIConversationStartersData.A00 = ECI.A0x(parcel, composerGroupsAIConversationStartersData);
                composerGroupsAIConversationStartersData.A01 = ECI.A1X(parcel);
                composerPublishJobPostData = composerGroupsAIConversationStartersData;
                break;
            case 67:
                ComposerGroupsChatsPostData composerGroupsChatsPostData = new ComposerGroupsChatsPostData();
                if (ECI.A03(parcel, composerGroupsChatsPostData) == 0) {
                    composerGroupsChatsPostData.A01 = null;
                } else {
                    composerGroupsChatsPostData.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerGroupsChatsPostData.A02 = null;
                } else {
                    composerGroupsChatsPostData.A02 = parcel.readString();
                }
                composerGroupsChatsPostData.A00 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1X(parcel)) : null;
                composerPublishJobPostData = composerGroupsChatsPostData;
                break;
            case 68:
                ComposerGroupsWelcomePostData composerGroupsWelcomePostData = new ComposerGroupsWelcomePostData();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(composerGroupsWelcomePostData);
                int i16 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i16);
                int iA013 = 0;
                while (iA013 < i16) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u7, iA013);
                }
                composerGroupsWelcomePostData.A00 = ImmutableList.copyOf((Collection) arrayListA0u7);
                composerPublishJobPostData = composerGroupsWelcomePostData;
                break;
            case 69:
                ComposerInterceptionConfig composerInterceptionConfig = new ComposerInterceptionConfig();
                int iA03 = ECI.A03(parcel, composerInterceptionConfig);
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(iA03);
                for (int i17 = 0; i17 < iA03; i17++) {
                    arrayListA0u8.add(Phm.values()[parcel.readInt()]);
                }
                composerInterceptionConfig.A00 = ImmutableList.copyOf((Collection) arrayListA0u8);
                int i18 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i18);
                for (int i19 = 0; i19 < i18; i19++) {
                    arrayListA0u9.add(Phm.values()[parcel.readInt()]);
                }
                composerInterceptionConfig.A01 = ImmutableList.copyOf((Collection) arrayListA0u9);
                composerInterceptionConfig.A03 = parcel.readString();
                int i20 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i20);
                for (int i21 = 0; i21 < i20; i21++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u10);
                }
                composerInterceptionConfig.A02 = ImmutableList.copyOf((Collection) arrayListA0u10);
                composerPublishJobPostData = composerInterceptionConfig;
                break;
            case 70:
                ComposerLaunchLoggingParams composerLaunchLoggingParams = new ComposerLaunchLoggingParams();
                if (ECI.A03(parcel, composerLaunchLoggingParams) == 0) {
                    composerLaunchLoggingParams.A00 = null;
                } else {
                    composerLaunchLoggingParams.A00 = EnumC56748SUh.values()[parcel.readInt()];
                }
                composerLaunchLoggingParams.A02 = parcel.readString();
                composerLaunchLoggingParams.A01 = parcel.readInt() != 0 ? EnumC52241Phl.values()[parcel.readInt()] : null;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i22 = parcel.readInt();
                for (int i23 = 0; i23 < i22; i23++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                composerLaunchLoggingParams.A03 = Collections.unmodifiableSet(hashSetA0x2);
                composerPublishJobPostData = composerLaunchLoggingParams;
                break;
            case 71:
                ComposerLocalAlertData composerLocalAlertData = new ComposerLocalAlertData();
                ImmutableList immutableListCopyOf2 = null;
                if (ECI.A03(parcel, composerLocalAlertData) == 0) {
                    composerLocalAlertData.A04 = null;
                } else {
                    composerLocalAlertData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerLocalAlertData.A05 = null;
                } else {
                    composerLocalAlertData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerLocalAlertData.A01 = null;
                } else {
                    int i24 = parcel.readInt();
                    ArrayList arrayListA0u11 = AnonymousClass001.A0u(i24);
                    for (int i25 = 0; i25 < i24; i25++) {
                        AnonymousClass001.A1J(arrayListA0u11, parcel.readInt());
                    }
                    composerLocalAlertData.A01 = ImmutableList.copyOf((Collection) arrayListA0u11);
                }
                composerLocalAlertData.A00 = parcel.readInt();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                int i26 = parcel.readInt();
                for (int i27 = 0; i27 < i26; i27++) {
                    AbstractC50866Og1.A16(parcel, mapA0w2);
                }
                composerLocalAlertData.A03 = ImmutableMap.copyOf((Map) mapA0w2);
                if (parcel.readInt() == 0) {
                    composerLocalAlertData.A06 = null;
                } else {
                    composerLocalAlertData.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerLocalAlertData.A07 = null;
                } else {
                    composerLocalAlertData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerLocalAlertData.A08 = null;
                } else {
                    composerLocalAlertData.A08 = parcel.readString();
                }
                composerLocalAlertData.A09 = ECI.A1X(parcel);
                if (parcel.readInt() != 0) {
                    int i28 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i28);
                    for (int i29 = 0; i29 < i28; i29++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u12);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                composerLocalAlertData.A02 = immutableListCopyOf2;
                composerPublishJobPostData = composerLocalAlertData;
                break;
            case 72:
                ComposerLocalCommunityPostModel composerLocalCommunityPostModel = new ComposerLocalCommunityPostModel();
                composerLocalCommunityPostModel.A00 = ECI.A03(parcel, composerLocalCommunityPostModel) != 0 ? parcel.readString() : null;
                composerLocalCommunityPostModel.A01 = C18P.A0j(parcel);
                composerPublishJobPostData = composerLocalCommunityPostModel;
                break;
            case 73:
                ComposerLocalDevPlatformPostDefinitionAdditionalData composerLocalDevPlatformPostDefinitionAdditionalData = new ComposerLocalDevPlatformPostDefinitionAdditionalData();
                composerLocalDevPlatformPostDefinitionAdditionalData.A00 = ECI.A03(parcel, composerLocalDevPlatformPostDefinitionAdditionalData) == 0 ? null : AbstractC50866Og1.A0T(parcel);
                composerPublishJobPostData = composerLocalDevPlatformPostDefinitionAdditionalData;
                break;
            case 74:
                ComposerLocation composerLocation = new ComposerLocation();
                composerLocation.getClass().getClassLoader();
                composerLocation.A02 = parcel.readFloat();
                composerLocation.A00 = parcel.readDouble();
                composerLocation.A01 = parcel.readDouble();
                composerLocation.A03 = parcel.readLong();
                composerPublishJobPostData = composerLocation;
                break;
            case 75:
                ComposerLocationInfo composerLocationInfo = new ComposerLocationInfo();
                composerLocationInfo.A03 = AnonymousClass001.A1P(ECI.A03(parcel, composerLocationInfo), 1);
                composerLocationInfo.A04 = ECI.A1Z(parcel);
                composerLocationInfo.A01 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                composerLocationInfo.A02 = parcel.readString();
                composerLocationInfo.A00 = parcel.readInt() == 0 ? null : (SDY) NQ3.A01(parcel);
                composerPublishJobPostData = composerLocationInfo;
                break;
            case 76:
                ComposerLookingForPlayersModel composerLookingForPlayersModel = new ComposerLookingForPlayersModel();
                composerLookingForPlayersModel.A00 = ECI.A03(parcel, composerLookingForPlayersModel);
                composerLookingForPlayersModel.A01 = parcel.readString();
                composerLookingForPlayersModel.A02 = ECJ.A0h(parcel);
                composerLookingForPlayersModel.A03 = parcel.readString();
                composerPublishJobPostData = composerLookingForPlayersModel;
                break;
            case 77:
                ComposerMajorLifeEventData composerMajorLifeEventData = new ComposerMajorLifeEventData();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(composerMajorLifeEventData);
                ImmutableList immutableListCopyOf3 = null;
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A08 = null;
                } else {
                    composerMajorLifeEventData.A08 = parcel.readString();
                }
                composerMajorLifeEventData.A09 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A03 = null;
                } else {
                    composerMajorLifeEventData.A03 = (ComposerDateInfo) ComposerDateInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A04 = null;
                } else {
                    int i30 = parcel.readInt();
                    ArrayList arrayListA0u13 = AnonymousClass001.A0u(i30);
                    int iA02 = 0;
                    while (iA02 < i30) {
                        iA02 = ECI.A02(parcel, DefaultContent.CREATOR, arrayListA0u13, iA02);
                    }
                    composerMajorLifeEventData.A04 = ImmutableList.copyOf((Collection) arrayListA0u13);
                }
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A0A = null;
                } else {
                    composerMajorLifeEventData.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A02 = null;
                } else {
                    composerMajorLifeEventData.A02 = (DefaultContent) DefaultContent.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A0B = null;
                } else {
                    composerMajorLifeEventData.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A0C = null;
                } else {
                    composerMajorLifeEventData.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A01 = null;
                } else {
                    composerMajorLifeEventData.A01 = (LifeEventAttachmentData) parcel.readParcelable(classLoaderA0Q6);
                }
                int i31 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i31);
                int iA022 = 0;
                while (iA022 < i31) {
                    iA022 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u14, iA022);
                }
                composerMajorLifeEventData.A05 = ImmutableList.copyOf((Collection) arrayListA0u14);
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A00 = null;
                } else {
                    composerMajorLifeEventData.A00 = EnumC56821SXj.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A0D = null;
                } else {
                    composerMajorLifeEventData.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMajorLifeEventData.A06 = null;
                } else {
                    int i32 = parcel.readInt();
                    ArrayList arrayListA0u15 = AnonymousClass001.A0u(i32);
                    int iA023 = 0;
                    while (iA023 < i32) {
                        iA023 = ECI.A02(parcel, MediaData.CREATOR, arrayListA0u15, iA023);
                    }
                    composerMajorLifeEventData.A06 = ImmutableList.copyOf((Collection) arrayListA0u15);
                }
                if (parcel.readInt() != 0) {
                    int i33 = parcel.readInt();
                    ArrayList arrayListA0u16 = AnonymousClass001.A0u(i33);
                    for (int i34 = 0; i34 < i33; i34++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u16);
                    }
                    immutableListCopyOf3 = ImmutableList.copyOf((Collection) arrayListA0u16);
                }
                composerMajorLifeEventData.A07 = immutableListCopyOf3;
                composerPublishJobPostData = composerMajorLifeEventData;
                break;
            case 78:
                ComposerMarketplaceJobModel composerMarketplaceJobModel = new ComposerMarketplaceJobModel();
                if (ECI.A03(parcel, composerMarketplaceJobModel) == 0) {
                    composerMarketplaceJobModel.A05 = null;
                } else {
                    composerMarketplaceJobModel.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A06 = null;
                } else {
                    composerMarketplaceJobModel.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A07 = null;
                } else {
                    composerMarketplaceJobModel.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A08 = null;
                } else {
                    composerMarketplaceJobModel.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A09 = null;
                } else {
                    composerMarketplaceJobModel.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A03 = null;
                } else {
                    composerMarketplaceJobModel.A03 = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A0A = null;
                } else {
                    composerMarketplaceJobModel.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A0B = null;
                } else {
                    composerMarketplaceJobModel.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A04 = null;
                } else {
                    composerMarketplaceJobModel.A04 = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A0C = null;
                } else {
                    composerMarketplaceJobModel.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A0D = null;
                } else {
                    composerMarketplaceJobModel.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A00 = null;
                } else {
                    int i35 = parcel.readInt();
                    ArrayList arrayListA0u17 = AnonymousClass001.A0u(i35);
                    for (int i36 = 0; i36 < i35; i36++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u17);
                    }
                    composerMarketplaceJobModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u17);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A01 = null;
                } else {
                    int i37 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i37);
                    for (int i38 = 0; i38 < i37; i38++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u18);
                    }
                    composerMarketplaceJobModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A0E = null;
                } else {
                    composerMarketplaceJobModel.A0E = parcel.readString();
                }
                composerMarketplaceJobModel.A0F = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A0G = null;
                } else {
                    composerMarketplaceJobModel.A0G = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A02 = null;
                } else {
                    int i39 = parcel.readInt();
                    ArrayList arrayListA0u19 = AnonymousClass001.A0u(i39);
                    for (int i40 = 0; i40 < i39; i40++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u19);
                    }
                    composerMarketplaceJobModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u19);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A0H = null;
                } else {
                    composerMarketplaceJobModel.A0H = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceJobModel.A0I = null;
                } else {
                    composerMarketplaceJobModel.A0I = parcel.readString();
                }
                composerMarketplaceJobModel.A0J = parcel.readInt() != 0 ? parcel.readString() : null;
                composerMarketplaceJobModel.A0K = C18P.A0j(parcel);
                composerPublishJobPostData = composerMarketplaceJobModel;
                break;
            case 79:
                ComposerMarketplaceListingData composerMarketplaceListingData = new ComposerMarketplaceListingData();
                ImmutableList immutableListCopyOf4 = null;
                if (ECI.A03(parcel, composerMarketplaceListingData) == 0) {
                    composerMarketplaceListingData.A0I = null;
                } else {
                    composerMarketplaceListingData.A0I = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0F = null;
                } else {
                    composerMarketplaceListingData.A0F = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0G = null;
                } else {
                    composerMarketplaceListingData.A0G = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0J = null;
                } else {
                    composerMarketplaceListingData.A0J = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0K = null;
                } else {
                    composerMarketplaceListingData.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0L = null;
                } else {
                    composerMarketplaceListingData.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A00 = null;
                } else {
                    int i41 = parcel.readInt();
                    ArrayList arrayListA0u20 = AnonymousClass001.A0u(i41);
                    for (int i42 = 0; i42 < i41; i42++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u20);
                    }
                    composerMarketplaceListingData.A00 = ImmutableList.copyOf((Collection) arrayListA0u20);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0M = null;
                } else {
                    composerMarketplaceListingData.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0N = null;
                } else {
                    composerMarketplaceListingData.A0N = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0O = null;
                } else {
                    composerMarketplaceListingData.A0O = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0P = null;
                } else {
                    composerMarketplaceListingData.A0P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0C = null;
                } else {
                    composerMarketplaceListingData.A0C = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0Q = null;
                } else {
                    composerMarketplaceListingData.A0Q = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0D = null;
                } else {
                    composerMarketplaceListingData.A0D = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A07 = null;
                } else {
                    composerMarketplaceListingData.A07 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0R = null;
                } else {
                    composerMarketplaceListingData.A0R = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A01 = null;
                } else {
                    int i43 = parcel.readInt();
                    ArrayList arrayListA0u21 = AnonymousClass001.A0u(i43);
                    for (int i44 = 0; i44 < i43; i44++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u21);
                    }
                    composerMarketplaceListingData.A01 = ImmutableList.copyOf((Collection) arrayListA0u21);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A02 = null;
                } else {
                    int i45 = parcel.readInt();
                    ArrayList arrayListA0u22 = AnonymousClass001.A0u(i45);
                    for (int i46 = 0; i46 < i45; i46++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u22);
                    }
                    composerMarketplaceListingData.A02 = ImmutableList.copyOf((Collection) arrayListA0u22);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0E = null;
                } else {
                    composerMarketplaceListingData.A0E = AbstractC50866Og1.A0j(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0S = null;
                } else {
                    composerMarketplaceListingData.A0S = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A03 = null;
                } else {
                    int i47 = parcel.readInt();
                    ArrayList arrayListA0u23 = AnonymousClass001.A0u(i47);
                    for (int i48 = 0; i48 < i47; i48++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u23);
                    }
                    composerMarketplaceListingData.A03 = ImmutableList.copyOf((Collection) arrayListA0u23);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0H = null;
                } else {
                    composerMarketplaceListingData.A0H = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0T = null;
                } else {
                    composerMarketplaceListingData.A0T = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0U = null;
                } else {
                    composerMarketplaceListingData.A0U = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0V = null;
                } else {
                    composerMarketplaceListingData.A0V = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0W = null;
                } else {
                    composerMarketplaceListingData.A0W = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0X = null;
                } else {
                    composerMarketplaceListingData.A0X = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A08 = null;
                } else {
                    composerMarketplaceListingData.A08 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0Y = null;
                } else {
                    composerMarketplaceListingData.A0Y = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A04 = null;
                } else {
                    int i49 = parcel.readInt();
                    ArrayList arrayListA0u24 = AnonymousClass001.A0u(i49);
                    for (int i50 = 0; i50 < i49; i50++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u24);
                    }
                    composerMarketplaceListingData.A04 = ImmutableList.copyOf((Collection) arrayListA0u24);
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A09 = null;
                } else {
                    composerMarketplaceListingData.A09 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0Z = null;
                } else {
                    composerMarketplaceListingData.A0Z = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0a = null;
                } else {
                    composerMarketplaceListingData.A0a = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A05 = null;
                } else {
                    int i51 = parcel.readInt();
                    ArrayList arrayListA0u25 = AnonymousClass001.A0u(i51);
                    for (int i52 = 0; i52 < i51; i52++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u25);
                    }
                    composerMarketplaceListingData.A05 = ImmutableList.copyOf((Collection) arrayListA0u25);
                }
                composerMarketplaceListingData.A0b = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0A = null;
                } else {
                    composerMarketplaceListingData.A0A = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0c = null;
                } else {
                    composerMarketplaceListingData.A0c = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMarketplaceListingData.A0B = null;
                } else {
                    composerMarketplaceListingData.A0B = Boolean.valueOf(ECI.A1Y(parcel));
                }
                if (parcel.readInt() != 0) {
                    int i53 = parcel.readInt();
                    ArrayList arrayListA0u26 = AnonymousClass001.A0u(i53);
                    for (int i54 = 0; i54 < i53; i54++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u26);
                    }
                    immutableListCopyOf4 = ImmutableList.copyOf((Collection) arrayListA0u26);
                }
                composerMarketplaceListingData.A06 = immutableListCopyOf4;
                composerMarketplaceListingData.A0d = C18P.A0j(parcel);
                composerPublishJobPostData = composerMarketplaceListingData;
                break;
            case 80:
                ComposerMemeRemixData composerMemeRemixData = new ComposerMemeRemixData();
                composerMemeRemixData.A00 = ECI.A0x(parcel, composerMemeRemixData);
                composerMemeRemixData.A01 = parcel.readString();
                composerMemeRemixData.A02 = parcel.readString();
                composerMemeRemixData.A03 = parcel.readString();
                composerPublishJobPostData = composerMemeRemixData;
                break;
            case 81:
                ComposerMemorialPostData composerMemorialPostData = new ComposerMemorialPostData();
                if (ECI.A03(parcel, composerMemorialPostData) == 0) {
                    composerMemorialPostData.A01 = null;
                } else {
                    composerMemorialPostData.A01 = parcel.readString();
                }
                composerMemorialPostData.A00 = parcel.readInt() != 0 ? EnumC56740STx.values()[parcel.readInt()] : null;
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i55 = parcel.readInt();
                for (int i56 = 0; i56 < i55; i56++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                composerMemorialPostData.A02 = Collections.unmodifiableSet(hashSetA0x3);
                composerPublishJobPostData = composerMemorialPostData;
                break;
            case 82:
                ComposerMusicData composerMusicData = new ComposerMusicData();
                composerMusicData.A04 = ECI.A0x(parcel, composerMusicData);
                if (parcel.readInt() == 0) {
                    composerMusicData.A05 = null;
                } else {
                    composerMusicData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMusicData.A06 = null;
                } else {
                    composerMusicData.A06 = parcel.readString();
                }
                composerMusicData.A00 = parcel.readInt();
                composerMusicData.A01 = parcel.readInt();
                composerMusicData.A0C = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    composerMusicData.A07 = null;
                } else {
                    composerMusicData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerMusicData.A02 = null;
                } else {
                    composerMusicData.A02 = AbstractC50866Og1.A0T(parcel);
                }
                composerMusicData.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerMusicData.A03 = null;
                } else {
                    composerMusicData.A03 = (MusicTrackParams) MusicTrackParams.CREATOR.createFromParcel(parcel);
                }
                composerMusicData.A09 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerMusicData.A0A = C18P.A0j(parcel);
                composerMusicData.A0B = parcel.readString();
                composerPublishJobPostData = composerMusicData;
                break;
            case 83:
                ComposerNTPickerModel composerNTPickerModel = new ComposerNTPickerModel();
                composerNTPickerModel.getClass().getClassLoader();
                composerNTPickerModel.A00 = ECJ.A0h(parcel);
                composerPublishJobPostData = composerNTPickerModel;
                break;
            case 84:
                ComposerOfferData composerOfferData = new ComposerOfferData();
                if (ECI.A03(parcel, composerOfferData) == 0) {
                    composerOfferData.A06 = null;
                } else {
                    composerOfferData.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A07 = null;
                } else {
                    composerOfferData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A08 = null;
                } else {
                    composerOfferData.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A09 = null;
                } else {
                    composerOfferData.A09 = parcel.readString();
                }
                int i57 = parcel.readInt();
                ArrayList arrayListA0u27 = AnonymousClass001.A0u(i57);
                for (int i58 = 0; i58 < i57; i58++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u27);
                }
                composerOfferData.A01 = ImmutableList.copyOf((Collection) arrayListA0u27);
                composerOfferData.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    composerOfferData.A0A = null;
                } else {
                    composerOfferData.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A05 = null;
                } else {
                    composerOfferData.A05 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0B = null;
                } else {
                    composerOfferData.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0C = null;
                } else {
                    composerOfferData.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0D = null;
                } else {
                    composerOfferData.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0E = null;
                } else {
                    composerOfferData.A0E = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0F = null;
                } else {
                    composerOfferData.A0F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0G = null;
                } else {
                    composerOfferData.A0G = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0H = null;
                } else {
                    composerOfferData.A0H = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0I = null;
                } else {
                    composerOfferData.A0I = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerOfferData.A0J = null;
                } else {
                    composerOfferData.A0J = parcel.readString();
                }
                int i59 = parcel.readInt();
                ArrayList arrayListA0u28 = AnonymousClass001.A0u(i59);
                for (int i60 = 0; i60 < i59; i60++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u28);
                }
                composerOfferData.A02 = ImmutableList.copyOf((Collection) arrayListA0u28);
                if (parcel.readInt() == 0) {
                    composerOfferData.A03 = null;
                } else {
                    composerOfferData.A03 = Boolean.valueOf(C18P.A1T(parcel));
                }
                composerOfferData.A04 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1Z(parcel)) : null;
                composerPublishJobPostData = composerOfferData;
                break;
            case 85:
                ComposerPageRecommendationModel composerPageRecommendationModel = new ComposerPageRecommendationModel();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(composerPageRecommendationModel);
                composerPageRecommendationModel.A01 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                int iA014 = 0;
                composerPageRecommendationModel.A04 = parcel.readInt() == 1;
                composerPageRecommendationModel.A03 = parcel.readString();
                composerPageRecommendationModel.A00 = parcel.readInt() == 0 ? null : (GraphQLPage) NQ3.A01(parcel);
                int i61 = parcel.readInt();
                ArrayList arrayListA0u29 = AnonymousClass001.A0u(i61);
                while (iA014 < i61) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u29, iA014);
                }
                composerPageRecommendationModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u29);
                composerPublishJobPostData = composerPageRecommendationModel;
                break;
            case 86:
                ComposerPageRecommendationSelectedTag composerPageRecommendationSelectedTag = new ComposerPageRecommendationSelectedTag();
                if (ECI.A03(parcel, composerPageRecommendationSelectedTag) == 0) {
                    composerPageRecommendationSelectedTag.A01 = null;
                } else {
                    composerPageRecommendationSelectedTag.A01 = parcel.readString();
                }
                composerPageRecommendationSelectedTag.A00 = parcel.readInt() != 0 ? (GraphQLPageRecommendationsTag) NQ3.A01(parcel) : null;
                composerPublishJobPostData = composerPageRecommendationSelectedTag;
                break;
            case 87:
                ComposerPageShareSheetConfig composerPageShareSheetConfig = new ComposerPageShareSheetConfig();
                composerPageShareSheetConfig.A01 = ECI.A0x(parcel, composerPageShareSheetConfig);
                composerPageShareSheetConfig.A02 = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerPageShareSheetConfig.A03 = C18P.A1T(parcel);
                composerPageShareSheetConfig.A04 = ECI.A1Z(parcel);
                composerPageShareSheetConfig.A00 = parcel.readInt();
                composerPublishJobPostData = composerPageShareSheetConfig;
                break;
            case 88:
                ComposerPageTargetData composerPageTargetData = new ComposerPageTargetData();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(composerPageTargetData);
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A02 = null;
                } else {
                    composerPageTargetData.A02 = (AdsAnimatorConfiguration) parcel.readParcelable(classLoaderA0Q8);
                }
                composerPageTargetData.A0K = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerPageTargetData.A00 = parcel.readInt();
                composerPageTargetData.A0L = C18P.A1T(parcel);
                composerPageTargetData.A0M = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A0A = null;
                } else {
                    int i62 = parcel.readInt();
                    ArrayList arrayListA0u30 = AnonymousClass001.A0u(i62);
                    for (int i63 = 0; i63 < i62; i63++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u30);
                    }
                    composerPageTargetData.A0A = ImmutableList.copyOf((Collection) arrayListA0u30);
                }
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A04 = null;
                } else {
                    composerPageTargetData.A04 = (ComposerGetBookingsThirdPartyData) parcel.readParcelable(classLoaderA0Q8);
                }
                int i64 = parcel.readInt();
                ArrayList arrayListA0u31 = AnonymousClass001.A0u(i64);
                int iA015 = 0;
                while (iA015 < i64) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u31, iA015);
                }
                composerPageTargetData.A0B = ImmutableList.copyOf((Collection) arrayListA0u31);
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A0C = null;
                } else {
                    composerPageTargetData.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A0D = null;
                } else {
                    composerPageTargetData.A0D = parcel.readString();
                }
                composerPageTargetData.A0N = C18P.A1T(parcel);
                composerPageTargetData.A0O = C18P.A1T(parcel);
                composerPageTargetData.A0E = parcel.readString();
                composerPageTargetData.A0P = C18P.A1T(parcel);
                composerPageTargetData.A0Q = C18P.A1T(parcel);
                composerPageTargetData.A0R = C18P.A1T(parcel);
                composerPageTargetData.A0S = C18P.A1T(parcel);
                composerPageTargetData.A0T = C18P.A1T(parcel);
                composerPageTargetData.A0U = C18P.A1T(parcel);
                composerPageTargetData.A0V = C18P.A1T(parcel);
                composerPageTargetData.A0W = C18P.A1T(parcel);
                composerPageTargetData.A0X = C18P.A1T(parcel);
                composerPageTargetData.A0Y = C18P.A1T(parcel);
                composerPageTargetData.A0Z = C18P.A1T(parcel);
                composerPageTargetData.A0a = C18P.A1T(parcel);
                composerPageTargetData.A0b = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A05 = null;
                } else {
                    composerPageTargetData.A05 = (ComposerLocalAlertData) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A08 = null;
                } else {
                    composerPageTargetData.A08 = (MusicStickerEligibility) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A0F = null;
                } else {
                    composerPageTargetData.A0F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A03 = null;
                } else {
                    composerPageTargetData.A03 = (ComposerCallToAction) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A06 = null;
                } else {
                    composerPageTargetData.A06 = (ComposerLocation) parcel.readParcelable(classLoaderA0Q8);
                }
                composerPageTargetData.A0G = parcel.readString();
                composerPageTargetData.A0H = parcel.readString();
                composerPageTargetData.A0I = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerPageTargetData.A09 = null;
                } else {
                    composerPageTargetData.A09 = (PagesComposerMigrationConfig) parcel.readParcelable(classLoaderA0Q8);
                }
                composerPageTargetData.A07 = parcel.readInt() != 0 ? (ComposerPostToInstagramData) parcel.readParcelable(classLoaderA0Q8) : null;
                composerPageTargetData.A01 = parcel.readInt();
                composerPageTargetData.A0c = C18P.A1T(parcel);
                composerPageTargetData.A0d = C18P.A1T(parcel);
                composerPageTargetData.A0e = C18P.A1T(parcel);
                composerPageTargetData.A0f = C18P.A1T(parcel);
                composerPageTargetData.A0g = C18P.A1T(parcel);
                composerPageTargetData.A0h = C18P.A1T(parcel);
                composerPageTargetData.A0i = C18P.A1T(parcel);
                composerPageTargetData.A0j = C18P.A1T(parcel);
                composerPageTargetData.A0k = C18P.A1T(parcel);
                composerPageTargetData.A0l = C18P.A1T(parcel);
                composerPageTargetData.A0m = C18P.A1T(parcel);
                composerPageTargetData.A0n = C18P.A1T(parcel);
                composerPageTargetData.A0o = C18P.A1T(parcel);
                composerPageTargetData.A0p = C18P.A1T(parcel);
                composerPageTargetData.A0q = C18P.A1T(parcel);
                composerPageTargetData.A0r = C18P.A1T(parcel);
                composerPageTargetData.A0s = C18P.A1T(parcel);
                composerPageTargetData.A0t = C18P.A1T(parcel);
                composerPageTargetData.A0u = C18P.A1T(parcel);
                composerPageTargetData.A0v = C18P.A1T(parcel);
                composerPageTargetData.A0w = C18P.A1T(parcel);
                composerPageTargetData.A0x = C18P.A1T(parcel);
                composerPageTargetData.A0y = C18P.A1T(parcel);
                composerPageTargetData.A0z = ECI.A1Z(parcel);
                composerPageTargetData.A0J = C18P.A0j(parcel);
                composerPublishJobPostData = composerPageTargetData;
                break;
            case 89:
                ComposerPhotoLayoutsModel composerPhotoLayoutsModel = new ComposerPhotoLayoutsModel();
                composerPhotoLayoutsModel.A00 = ECI.A0x(parcel, composerPhotoLayoutsModel);
                composerPhotoLayoutsModel.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerPhotoLayoutsModel.A04 = ECI.A1Z(parcel);
                composerPhotoLayoutsModel.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerPhotoLayoutsModel.A02 = C18P.A0j(parcel);
                composerPublishJobPostData = composerPhotoLayoutsModel;
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                ComposerPollData composerPollData = new ComposerPollData();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(composerPollData);
                composerPollData.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerPollData.A04 = C18P.A1T(parcel);
                composerPollData.A00 = parcel.readInt() != 0 ? EnumC56822SXk.values()[parcel.readInt()] : null;
                int i65 = parcel.readInt();
                ArrayList arrayListA0u32 = AnonymousClass001.A0u(i65);
                int iA016 = 0;
                while (iA016 < i65) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u32, iA016);
                }
                composerPollData.A01 = ImmutableList.copyOf((Collection) arrayListA0u32);
                composerPollData.A02 = C18P.A0j(parcel);
                composerPollData.A05 = C18P.A1T(parcel);
                composerPollData.A06 = ECI.A1Z(parcel);
                composerPublishJobPostData = composerPollData;
                break;
            case 91:
                ComposerPollOptionData composerPollOptionData = new ComposerPollOptionData();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(composerPollOptionData);
                if (parcel.readInt() == 0) {
                    composerPollOptionData.A03 = null;
                } else {
                    composerPollOptionData.A03 = AbstractC50866Og1.A0T(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerPollOptionData.A00 = null;
                } else {
                    composerPollOptionData.A00 = (ComposerMusicData) parcel.readParcelable(classLoaderA0Q10);
                }
                if (parcel.readInt() == 0) {
                    composerPollOptionData.A05 = null;
                } else {
                    composerPollOptionData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerPollOptionData.A06 = null;
                } else {
                    composerPollOptionData.A06 = parcel.readString();
                }
                composerPollOptionData.A07 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerPollOptionData.A04 = null;
                } else {
                    composerPollOptionData.A04 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerPollOptionData.A01 = null;
                } else {
                    composerPollOptionData.A01 = SUF.values()[parcel.readInt()];
                }
                composerPollOptionData.A02 = parcel.readInt() != 0 ? (ComposerRichTextStyle) ComposerRichTextStyle.CREATOR.createFromParcel(parcel) : null;
                composerPublishJobPostData = composerPollOptionData;
                break;
            case 92:
                ComposerPostCollaboratorsData composerPostCollaboratorsData = new ComposerPostCollaboratorsData();
                int iA032 = ECI.A03(parcel, composerPostCollaboratorsData);
                ArrayList arrayListA0u33 = AnonymousClass001.A0u(iA032);
                for (int i66 = 0; i66 < iA032; i66++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u33);
                }
                composerPostCollaboratorsData.A00 = ImmutableList.copyOf((Collection) arrayListA0u33);
                composerPublishJobPostData = composerPostCollaboratorsData;
                break;
            case 93:
                ComposerPostToInstagramData composerPostToInstagramData = new ComposerPostToInstagramData();
                ClassLoader classLoaderA0Q11 = C18O.A0Q(composerPostToInstagramData);
                int iA017 = 0;
                composerPostToInstagramData.A02 = parcel.readInt() == 1;
                int i67 = parcel.readInt();
                ArrayList arrayListA0u34 = AnonymousClass001.A0u(i67);
                while (iA017 < i67) {
                    iA017 = C18O.A01(parcel, classLoaderA0Q11, arrayListA0u34, iA017);
                }
                composerPostToInstagramData.A00 = ImmutableList.copyOf((Collection) arrayListA0u34);
                composerPostToInstagramData.A01 = parcel.readString();
                composerPublishJobPostData = composerPostToInstagramData;
                break;
            case 94:
                ComposerProductExclusiveModel composerProductExclusiveModel = new ComposerProductExclusiveModel();
                if (ECI.A03(parcel, composerProductExclusiveModel) == 0) {
                    composerProductExclusiveModel.A01 = null;
                } else {
                    composerProductExclusiveModel.A01 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerProductExclusiveModel.A02 = null;
                } else {
                    composerProductExclusiveModel.A02 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerProductExclusiveModel.A03 = null;
                } else {
                    composerProductExclusiveModel.A03 = parcel.readString();
                }
                composerProductExclusiveModel.A00 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1X(parcel)) : null;
                composerProductExclusiveModel.A04 = C18P.A0j(parcel);
                composerPublishJobPostData = composerProductExclusiveModel;
                break;
            case 95:
                ComposerProductMiniAttachment composerProductMiniAttachment = new ComposerProductMiniAttachment();
                composerProductMiniAttachment.getClass().getClassLoader();
                composerProductMiniAttachment.A00 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    composerProductMiniAttachment.A01 = null;
                } else {
                    composerProductMiniAttachment.A01 = parcel.readString();
                }
                composerProductMiniAttachment.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerProductMiniAttachment.A03 = C18P.A0j(parcel);
                composerPublishJobPostData = composerProductMiniAttachment;
                break;
            case 96:
                ComposerProfileDirectoryPostData composerProfileDirectoryPostData = new ComposerProfileDirectoryPostData();
                int iA033 = ECI.A03(parcel, composerProfileDirectoryPostData);
                ArrayList arrayListA0u35 = AnonymousClass001.A0u(iA033);
                for (int i68 = 0; i68 < iA033; i68++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u35);
                }
                composerProfileDirectoryPostData.A00 = ImmutableList.copyOf((Collection) arrayListA0u35);
                composerPublishJobPostData = composerProfileDirectoryPostData;
                break;
            case 97:
                ComposerProfilePlusData composerProfilePlusData = new ComposerProfilePlusData();
                if (ECI.A03(parcel, composerProfilePlusData) == 0) {
                    composerProfilePlusData.A00 = null;
                } else {
                    composerProfilePlusData.A00 = parcel.readString();
                }
                composerProfilePlusData.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerProfilePlusData.A02 = parcel.readString();
                composerProfilePlusData.A05 = ECI.A1X(parcel);
                composerProfilePlusData.A03 = parcel.readString();
                composerProfilePlusData.A04 = C18P.A0j(parcel);
                composerPublishJobPostData = composerProfilePlusData;
                break;
            case 98:
                ComposerPublishJobPostCrosspostLocationData composerPublishJobPostCrosspostLocationData = new ComposerPublishJobPostCrosspostLocationData();
                composerPublishJobPostCrosspostLocationData.A00 = ECI.A03(parcel, composerPublishJobPostCrosspostLocationData) != 0 ? parcel.readString() : null;
                composerPublishJobPostCrosspostLocationData.A01 = C18P.A0j(parcel);
                composerPublishJobPostData = composerPublishJobPostCrosspostLocationData;
                break;
            case 99:
                ComposerPublishJobPostData composerPublishJobPostData2 = new ComposerPublishJobPostData();
                ClassLoader classLoaderA0Q12 = C18O.A0Q(composerPublishJobPostData2);
                int iA018 = 0;
                composerPublishJobPostData2.A07 = parcel.readInt() == 1;
                int i69 = parcel.readInt();
                ArrayList arrayListA0u36 = AnonymousClass001.A0u(i69);
                while (iA018 < i69) {
                    iA018 = C18O.A01(parcel, classLoaderA0Q12, arrayListA0u36, iA018);
                }
                composerPublishJobPostData2.A00 = ImmutableList.copyOf((Collection) arrayListA0u36);
                if (parcel.readInt() == 0) {
                    composerPublishJobPostData2.A01 = null;
                } else {
                    composerPublishJobPostData2.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerPublishJobPostData2.A02 = null;
                } else {
                    composerPublishJobPostData2.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerPublishJobPostData2.A03 = null;
                } else {
                    composerPublishJobPostData2.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerPublishJobPostData2.A04 = null;
                } else {
                    composerPublishJobPostData2.A04 = parcel.readString();
                }
                composerPublishJobPostData2.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerPublishJobPostData2.A06 = C18P.A0j(parcel);
                composerPublishJobPostData = composerPublishJobPostData2;
                break;
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (AnonymousClass085.A00) {
        }
        return composerPublishJobPostData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1552:0x12f7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:1571:0x13c3 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        LogInterstitialParams logInterstitialParams;
        ImmutableList immutableListCopyOf;
        ImmutableList immutableListCopyOf2;
        ComposerFanRecognitionModel composerFanRecognitionModel;
        ComposerFanRecognitionModel composerFanRecognitionModel2;
        int i = this.f3337$t;
        switch (i) {
            case 0:
                ReshareToStoryPublishMetadata reshareToStoryPublishMetadata = new ReshareToStoryPublishMetadata();
                reshareToStoryPublishMetadata.A01 = AbstractC50865Og0.A1Y(parcel, reshareToStoryPublishMetadata);
                reshareToStoryPublishMetadata.A00 = ECJ.A0h(parcel);
                composerFanRecognitionModel2 = reshareToStoryPublishMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                return composerFanRecognitionModel;
            case 1:
                StyleCacheData styleCacheData = new StyleCacheData();
                styleCacheData.A01 = ECI.A0x(parcel, styleCacheData);
                if (parcel.readInt() == 0) {
                    styleCacheData.A02 = null;
                } else {
                    styleCacheData.A02 = parcel.readString();
                }
                styleCacheData.A03 = parcel.readString();
                styleCacheData.A04 = parcel.readString();
                styleCacheData.A05 = parcel.readString();
                styleCacheData.A06 = parcel.readString();
                styleCacheData.A07 = parcel.readString();
                styleCacheData.A00 = parcel.readInt() != 0 ? (InspirationFont) InspirationFont.CREATOR.createFromParcel(parcel) : null;
                styleCacheData.A08 = C18P.A0j(parcel);
                styleCacheData.A09 = parcel.readString();
                styleCacheData.A0A = parcel.readString();
                styleCacheData.A0B = parcel.readString();
                styleCacheData.A0C = parcel.readString();
                composerFanRecognitionModel2 = styleCacheData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                C24750yX.A0G(parcel, 0);
                FQLFetchInterstitialResult fQLFetchInterstitialResult = new FQLFetchInterstitialResult();
                fQLFetchInterstitialResult.rank = parcel.readInt();
                String string = parcel.readString();
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                fQLFetchInterstitialResult.nuxID = string;
                fQLFetchInterstitialResult.data = parcel.readParcelable(C18O.A0Q(fQLFetchInterstitialResult.getClass().getGenericSuperclass()));
                fQLFetchInterstitialResult.fetchTimeMs = parcel.readLong();
                logInterstitialParams = fQLFetchInterstitialResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return logInterstitialParams;
            case 3:
                C24750yX.A0G(parcel, 0);
                FQLFetchInterstitialsParams fQLFetchInterstitialsParams = new FQLFetchInterstitialsParams();
                ArrayList arrayList = parcel.readArrayList(String.class.getClassLoader());
                C24750yX.A0K(arrayList, AbstractC44809L6o.A00(3));
                fQLFetchInterstitialsParams.A00 = ImmutableList.copyOf((Collection) arrayList);
                logInterstitialParams = fQLFetchInterstitialsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                C24750yX.A0G(parcel, 0);
                InterstitialNUXFetchResult interstitialNUXFetchResult = new InterstitialNUXFetchResult();
                ArrayList arrayList2 = parcel.readArrayList(NuxStep.class.getClassLoader());
                C24750yX.A0K(arrayList2, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.ipc.model.NuxStep>");
                interstitialNUXFetchResult.steps = ImmutableList.copyOf((Collection) arrayList2);
                HashMap mapA0w = AnonymousClass001.A0w();
                parcel.readMap(mapA0w, Map.class.getClassLoader());
                interstitialNUXFetchResult.extraData = mapA0w;
                logInterstitialParams = interstitialNUXFetchResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                LogInterstitialParams logInterstitialParams2 = new LogInterstitialParams();
                String string2 = parcel.readString();
                if (string2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                logInterstitialParams2.A02 = string2;
                String string3 = parcel.readString();
                if (string3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (string3.equals("IMPRESSION")) {
                    num = C0RG.A00;
                } else if (string3.equals("ACTION")) {
                    num = C0RG.A01;
                } else if (string3.equals("DISMISSAL")) {
                    num = C0RG.A0C;
                } else {
                    if (!string3.equals("RESET_VIEW_STATE")) {
                        throw AnonymousClass001.A0L(string3);
                    }
                    num = C0RG.A0N;
                }
                logInterstitialParams2.A01 = num;
                HashMap hashMap = parcel.readHashMap(String.class.getClassLoader());
                C24750yX.A0K(hashMap, AbstractC44809L6o.A00(26));
                logInterstitialParams2.A00 = ImmutableMap.copyOf((Map) hashMap);
                logInterstitialParams = logInterstitialParams2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                PromoDataModel promoDataModel = new PromoDataModel();
                promoDataModel.A00 = null;
                promoDataModel.A05 = parcel.readString();
                promoDataModel.A08 = parcel.readString();
                promoDataModel.A09 = parcel.readString();
                promoDataModel.A03 = parcel.readString();
                promoDataModel.A07 = parcel.readString();
                promoDataModel.A06 = parcel.readString();
                promoDataModel.A02 = parcel.readString();
                promoDataModel.A04 = parcel.readString();
                String string4 = parcel.readString();
                if (string4 != null) {
                    for (Integer num2 : C0RG.A00(2)) {
                        if (string4.equalsIgnoreCase(AbstractC57475So8.A00(num2))) {
                            promoDataModel.A01 = num2;
                            composerFanRecognitionModel = promoDataModel;
                        }
                    }
                    num2 = C0RG.A00;
                    promoDataModel.A01 = num2;
                    composerFanRecognitionModel = promoDataModel;
                } else {
                    num2 = C0RG.A00;
                    promoDataModel.A01 = num2;
                    composerFanRecognitionModel = promoDataModel;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                ZeroPromoParams zeroPromoParams = new ZeroPromoParams();
                zeroPromoParams.A01 = parcel.readString();
                zeroPromoParams.A02 = parcel.readString();
                String string5 = parcel.readString();
                if (string5 != null) {
                    for (Integer num3 : C0RG.A00(2)) {
                        if (string5.equalsIgnoreCase(AbstractC57475So8.A00(num3))) {
                            zeroPromoParams.A00 = num3;
                            composerFanRecognitionModel2 = zeroPromoParams;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            composerFanRecognitionModel = composerFanRecognitionModel2;
                        }
                    }
                    num3 = C0RG.A00;
                    zeroPromoParams.A00 = num3;
                    composerFanRecognitionModel2 = zeroPromoParams;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    composerFanRecognitionModel = composerFanRecognitionModel2;
                } else {
                    num3 = C0RG.A00;
                    zeroPromoParams.A00 = num3;
                    composerFanRecognitionModel2 = zeroPromoParams;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    composerFanRecognitionModel = composerFanRecognitionModel2;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                UpsellDialogScreenContent upsellDialogScreenContent = new UpsellDialogScreenContent();
                upsellDialogScreenContent.A04 = parcel.readString();
                upsellDialogScreenContent.A00 = parcel.readString();
                upsellDialogScreenContent.A01 = parcel.readString();
                upsellDialogScreenContent.A02 = parcel.readString();
                upsellDialogScreenContent.A03 = parcel.readString();
                composerFanRecognitionModel2 = upsellDialogScreenContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                UpsellPromo upsellPromo = new UpsellPromo();
                upsellPromo.A05 = parcel.readString();
                upsellPromo.A08 = parcel.readString();
                upsellPromo.A03 = parcel.readString();
                upsellPromo.A01 = parcel.readString();
                upsellPromo.A06 = parcel.readString();
                upsellPromo.A0A = AnonymousClass001.A1N(parcel.readByte());
                upsellPromo.A09 = parcel.readByte() != 0;
                upsellPromo.A00 = parcel.readString();
                upsellPromo.A07 = parcel.readString();
                upsellPromo.A04 = parcel.readString();
                upsellPromo.A02 = parcel.readString();
                composerFanRecognitionModel2 = upsellPromo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                ZeroPromoResult zeroPromoResult = new ZeroPromoResult();
                zeroPromoResult.A04 = parcel.readString();
                zeroPromoResult.A03 = parcel.readString();
                zeroPromoResult.A01 = (ZeroPromoResult.Page) C18O.A07(parcel, ZeroPromoResult.Page.class);
                zeroPromoResult.A00 = (UpsellPromo) C18O.A07(parcel, UpsellPromo.class);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                parcel.readTypedList(arrayListA0t, UpsellDialogScreenContent.CREATOR);
                zeroPromoResult.A02 = ImmutableList.copyOf((Collection) arrayListA0t);
                composerFanRecognitionModel2 = zeroPromoResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                ZeroPromoResult.Page page = new ZeroPromoResult.Page();
                page.A03 = parcel.readString();
                page.A01 = parcel.readString();
                page.A04 = parcel.readString();
                page.A02 = parcel.readString();
                page.A00 = parcel.readString();
                composerFanRecognitionModel2 = page;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                ZeroRecommendedPromoResult zeroRecommendedPromoResult = new ZeroRecommendedPromoResult();
                zeroRecommendedPromoResult.A09 = parcel.readString();
                zeroRecommendedPromoResult.A0A = parcel.readString();
                zeroRecommendedPromoResult.A03 = parcel.readString();
                zeroRecommendedPromoResult.A07 = parcel.readString();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                parcel.readTypedList(arrayListA0t2, UpsellPromo.CREATOR);
                zeroRecommendedPromoResult.A01 = ImmutableList.copyOf((Collection) arrayListA0t2);
                zeroRecommendedPromoResult.A02 = parcel.readString();
                zeroRecommendedPromoResult.A04 = parcel.readString();
                zeroRecommendedPromoResult.A08 = parcel.readString();
                zeroRecommendedPromoResult.A06 = parcel.readString();
                zeroRecommendedPromoResult.A0C = AnonymousClass001.A1N(parcel.readByte());
                zeroRecommendedPromoResult.A05 = parcel.readString();
                zeroRecommendedPromoResult.A00 = (ZeroSmartUpsellResult) C18O.A07(parcel, ZeroSmartUpsellResult.class);
                zeroRecommendedPromoResult.A0B = parcel.readString();
                composerFanRecognitionModel2 = zeroRecommendedPromoResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                ZeroSmartUpsellButton zeroSmartUpsellButton = new ZeroSmartUpsellButton();
                zeroSmartUpsellButton.A03 = parcel.readString();
                zeroSmartUpsellButton.A01 = parcel.readString();
                zeroSmartUpsellButton.A02 = parcel.readString();
                zeroSmartUpsellButton.A00 = parcel.readString();
                composerFanRecognitionModel2 = zeroSmartUpsellButton;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                ZeroSmartUpsellResult zeroSmartUpsellResult = new ZeroSmartUpsellResult();
                zeroSmartUpsellResult.A03 = parcel.readString();
                zeroSmartUpsellResult.A01 = parcel.readString();
                zeroSmartUpsellResult.A02 = parcel.readString();
                zeroSmartUpsellResult.A04 = AnonymousClass001.A1N(parcel.readByte());
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                parcel.readTypedList(arrayListA0t3, ZeroSmartUpsellButton.CREATOR);
                zeroSmartUpsellResult.A00 = ImmutableList.copyOf((Collection) arrayListA0t3);
                composerFanRecognitionModel2 = zeroSmartUpsellResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                IorgDialogDisplayContext iorgDialogDisplayContext = IorgDialogDisplayContext.values()[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                return iorgDialogDisplayContext;
            case 16:
                ComposerConfiguration composerConfiguration = new ComposerConfiguration();
                ClassLoader classLoaderA0Q = C18O.A0Q(composerConfiguration);
                composerConfiguration.A1Y = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1E = null;
                } else {
                    composerConfiguration.A1E = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A04 = null;
                } else {
                    composerConfiguration.A04 = (GraphQLStory) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1F = null;
                } else {
                    composerConfiguration.A1F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A06 = null;
                } else {
                    composerConfiguration.A06 = (AvatarFeatureData) AvatarFeatureData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0B = null;
                } else {
                    composerConfiguration.A0B = (ComposerBirthdayData) ComposerBirthdayData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1G = null;
                } else {
                    composerConfiguration.A1G = parcel.readString();
                }
                composerConfiguration.A1Z = C18P.A1T(parcel);
                composerConfiguration.A1a = C18P.A1T(parcel);
                composerConfiguration.A1b = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0C = null;
                } else {
                    composerConfiguration.A0C = (ComposerBizData) ComposerBizData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0G = null;
                } else {
                    composerConfiguration.A0G = (ComposerFanHubModel) ComposerFanHubModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A02 = null;
                } else {
                    composerConfiguration.A02 = (ComposerMediaTemplate) ComposerMediaTemplate.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0l = null;
                } else {
                    composerConfiguration.A0l = EnumC56814SWw.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A16 = null;
                } else {
                    int i2 = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u);
                    }
                    composerConfiguration.A16 = ImmutableList.copyOf((Collection) arrayListA0u);
                }
                int i4 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u2);
                }
                composerConfiguration.A17 = ImmutableList.copyOf((Collection) arrayListA0u2);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1H = null;
                } else {
                    composerConfiguration.A1H = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0n = null;
                } else {
                    composerConfiguration.A0n = EnumC56732STp.values()[parcel.readInt()];
                }
                composerConfiguration.A1c = C18P.A1T(parcel);
                composerConfiguration.A1d = C18P.A1T(parcel);
                composerConfiguration.A1e = C18P.A1T(parcel);
                composerConfiguration.A1f = C18P.A1T(parcel);
                composerConfiguration.A1g = C18P.A1T(parcel);
                composerConfiguration.A1h = C18P.A1T(parcel);
                composerConfiguration.A1i = C18P.A1T(parcel);
                composerConfiguration.A1j = C18P.A1T(parcel);
                composerConfiguration.A1k = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0z = null;
                } else {
                    composerConfiguration.A0z = (EditComposerPreFilledData) EditComposerPreFilledData.CREATOR.createFromParcel(parcel);
                }
                int i6 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i6);
                for (int i7 = 0; i7 < i6; i7++) {
                    arrayListA0u3.add(SVI.values()[parcel.readInt()]);
                }
                composerConfiguration.A18 = ImmutableList.copyOf((Collection) arrayListA0u3);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0o = null;
                } else {
                    composerConfiguration.A0o = (EventsShareMetadataParam) EventsShareMetadataParam.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1I = null;
                } else {
                    composerConfiguration.A1I = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1J = null;
                } else {
                    composerConfiguration.A1J = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1K = null;
                } else {
                    composerConfiguration.A1K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0p = null;
                } else {
                    composerConfiguration.A0p = (GoodwillProductSystem) GoodwillProductSystem.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0q = null;
                } else {
                    composerConfiguration.A0q = (GoodwillVideo) GoodwillVideo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0N = null;
                } else {
                    composerConfiguration.A0N = (ComposerGratitudePostModel) ComposerGratitudePostModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0O = null;
                } else {
                    composerConfiguration.A0O = (ComposerGroupConfiguration) ComposerGroupConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A09 = null;
                } else {
                    composerConfiguration.A09 = (ComposerActionItemsData) ComposerActionItemsData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0A = null;
                } else {
                    composerConfiguration.A0A = (ComposerAffiliateLink) ComposerAffiliateLink.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A15 = null;
                } else {
                    composerConfiguration.A15 = (ComposerAppAttribution) ComposerAppAttribution.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A07 = null;
                } else {
                    composerConfiguration.A07 = (CollaborativePromptsModel) CollaborativePromptsModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A08 = null;
                } else {
                    composerConfiguration.A08 = (CommunityGivingModel) CommunityGivingModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0E = null;
                } else {
                    composerConfiguration.A0E = (ComposerCallToAction) ComposerCallToAction.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0H = null;
                } else {
                    composerConfiguration.A0H = (ComposerFanRecognitionModel) ComposerFanRecognitionModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0I = null;
                } else {
                    composerConfiguration.A0I = (ComposerFanWallModel) ComposerFanWallModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0M = null;
                } else {
                    composerConfiguration.A0M = (ComposerGifFileModel) ComposerGifFileModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0b = null;
                } else {
                    composerConfiguration.A0b = (ComposerMusicData) ComposerMusicData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0j = null;
                } else {
                    composerConfiguration.A0j = (ComposerTextData) ComposerTextData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0F = null;
                } else {
                    composerConfiguration.A0F = (ComposerDifferentVoiceData) ComposerDifferentVoiceData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0J = null;
                } else {
                    composerConfiguration.A0J = (ComposerFileData) ComposerFileData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A13 = null;
                } else {
                    composerConfiguration.A13 = (Folder) Folder.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1L = null;
                } else {
                    composerConfiguration.A1L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0K = null;
                } else {
                    composerConfiguration.A0K = (ComposerFundraiserForStoryData) ComposerFundraiserForStoryData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0L = null;
                } else {
                    composerConfiguration.A0L = (ComposerGetGiftCardPurchasesModel) ComposerGetGiftCardPurchasesModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0P = null;
                } else {
                    composerConfiguration.A0P = (ComposerGroupPostTopicModel) ComposerGroupPostTopicModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0Q = null;
                } else {
                    composerConfiguration.A0Q = (ComposerGroupsAIConversationStartersData) ComposerGroupsAIConversationStartersData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0R = null;
                } else {
                    composerConfiguration.A0R = (ComposerGroupsChatsPostData) ComposerGroupsChatsPostData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0S = null;
                } else {
                    composerConfiguration.A0S = (ComposerGroupsWelcomePostData) ComposerGroupsWelcomePostData.CREATOR.createFromParcel(parcel);
                }
                composerConfiguration.A1l = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0V = null;
                } else {
                    composerConfiguration.A0V = (ComposerLocationInfo) ComposerLocationInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0W = null;
                } else {
                    composerConfiguration.A0W = (ComposerLookingForPlayersModel) ComposerLookingForPlayersModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0X = null;
                } else {
                    composerConfiguration.A0X = (ComposerMajorLifeEventData) ComposerMajorLifeEventData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0s = null;
                } else {
                    composerConfiguration.A0s = (MarketingMessagesTopic) MarketingMessagesTopic.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0Y = null;
                } else {
                    composerConfiguration.A0Y = (ComposerMarketplaceJobModel) ComposerMarketplaceJobModel.CREATOR.createFromParcel(parcel);
                }
                int i8 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i8);
                int iA02 = 0;
                while (iA02 < i8) {
                    iA02 = ECI.A02(parcel, ComposerMedia.CREATOR, arrayListA0u4, iA02);
                }
                composerConfiguration.A19 = ImmutableList.copyOf((Collection) arrayListA0u4);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0c = null;
                } else {
                    composerConfiguration.A0c = (ComposerOfferData) ComposerOfferData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0d = null;
                } else {
                    composerConfiguration.A0d = (ComposerPageRecommendationModel) ComposerPageRecommendationModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0e = null;
                } else {
                    composerConfiguration.A0e = (ComposerPageTargetData) ComposerPageTargetData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0f = null;
                } else {
                    composerConfiguration.A0f = (ComposerPollData) ComposerPollData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1M = null;
                } else {
                    composerConfiguration.A1M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A14 = null;
                } else {
                    composerConfiguration.A14 = (UAFPrivacyOption) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0g = null;
                } else {
                    composerConfiguration.A0g = (ComposerProfileDirectoryPostData) ComposerProfileDirectoryPostData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1D = null;
                } else {
                    composerConfiguration.A1D = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A10 = null;
                } else {
                    composerConfiguration.A10 = (ComposerRichTextStyle) ComposerRichTextStyle.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1N = null;
                } else {
                    composerConfiguration.A1N = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0h = null;
                } else {
                    composerConfiguration.A0h = (ComposerShareParams) ComposerShareParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0D = null;
                } else {
                    composerConfiguration.A0D = (ComposerBrandedContentData) ComposerBrandedContentData.CREATOR.createFromParcel(parcel);
                }
                int i9 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i9);
                int iA022 = 0;
                while (iA022 < i9) {
                    iA022 = ECI.A02(parcel, ComposerTaggedUser.CREATOR, arrayListA0u5, iA022);
                }
                composerConfiguration.A1A = ImmutableList.copyOf((Collection) arrayListA0u5);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A12 = null;
                } else {
                    composerConfiguration.A12 = (SDW) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0i = null;
                } else {
                    composerConfiguration.A0i = (ComposerTargetData) ComposerTargetData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A05 = null;
                } else {
                    composerConfiguration.A05 = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0x = null;
                } else {
                    composerConfiguration.A0x = (ThrowbackCard) ThrowbackCard.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0m = null;
                } else {
                    composerConfiguration.A0m = (ComposerVideoMeetupPostData) ComposerVideoMeetupPostData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A11 = null;
                } else {
                    composerConfiguration.A11 = (InspirationConfiguration) InspirationConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1O = null;
                } else {
                    composerConfiguration.A1O = parcel.readString();
                }
                int i10 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i10);
                int iA023 = 0;
                while (iA023 < i10) {
                    iA023 = ECI.A02(parcel, ComposerInterceptionConfig.CREATOR, arrayListA0u6, iA023);
                }
                composerConfiguration.A1B = ImmutableList.copyOf((Collection) arrayListA0u6);
                composerConfiguration.A1m = C18P.A1T(parcel);
                composerConfiguration.A1n = C18P.A1T(parcel);
                composerConfiguration.A1o = C18P.A1T(parcel);
                composerConfiguration.A1p = C18P.A1T(parcel);
                composerConfiguration.A1q = C18P.A1T(parcel);
                composerConfiguration.A1r = C18P.A1T(parcel);
                composerConfiguration.A1s = C18P.A1T(parcel);
                composerConfiguration.A1t = C18P.A1T(parcel);
                composerConfiguration.A1u = C18P.A1T(parcel);
                composerConfiguration.A1v = C18P.A1T(parcel);
                composerConfiguration.A1w = C18P.A1T(parcel);
                composerConfiguration.A1x = C18P.A1T(parcel);
                composerConfiguration.A1y = C18P.A1T(parcel);
                composerConfiguration.A1z = C18P.A1T(parcel);
                composerConfiguration.A20 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0T = null;
                } else {
                    composerConfiguration.A0T = (ComposerLaunchLoggingParams) ComposerLaunchLoggingParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1P = null;
                } else {
                    composerConfiguration.A1P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1Q = null;
                } else {
                    composerConfiguration.A1Q = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0U = null;
                } else {
                    composerConfiguration.A0U = (ComposerLocalCommunityPostModel) ComposerLocalCommunityPostModel.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1C = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayListA0u7 = AnonymousClass001.A0u(i11);
                    int iA024 = 0;
                    while (iA024 < i11) {
                        iA024 = ECI.A02(parcel, ComposerMedia.CREATOR, arrayListA0u7, iA024);
                    }
                    composerConfiguration.A1C = ImmutableList.copyOf((Collection) arrayListA0u7);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0Z = null;
                } else {
                    composerConfiguration.A0Z = (ComposerMemeRemixData) ComposerMemeRemixData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0a = null;
                } else {
                    composerConfiguration.A0a = (ComposerMemorialPostData) ComposerMemorialPostData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1R = null;
                } else {
                    composerConfiguration.A1R = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A03 = null;
                } else {
                    composerConfiguration.A03 = (MinutiaeObject) MinutiaeObject.CREATOR.createFromParcel(parcel);
                }
                composerConfiguration.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1S = null;
                } else {
                    composerConfiguration.A1S = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0t = null;
                } else {
                    composerConfiguration.A0t = (NewsFeedShareAnalyticsData) NewsFeedShareAnalyticsData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0u = null;
                } else {
                    composerConfiguration.A0u = (PlatformConfiguration) PlatformConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1T = null;
                } else {
                    composerConfiguration.A1T = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0v = null;
                } else {
                    composerConfiguration.A0v = (RMSRecommendationLoggingData) RMSRecommendationLoggingData.CREATOR.createFromParcel(parcel);
                }
                composerConfiguration.A21 = C18P.A1T(parcel);
                composerConfiguration.A22 = C18P.A1T(parcel);
                composerConfiguration.A23 = C18P.A1T(parcel);
                composerConfiguration.A24 = C18P.A1T(parcel);
                composerConfiguration.A25 = C18P.A1T(parcel);
                composerConfiguration.A26 = C18P.A1T(parcel);
                composerConfiguration.A27 = C18P.A1T(parcel);
                composerConfiguration.A28 = C18P.A1T(parcel);
                composerConfiguration.A29 = C18P.A1T(parcel);
                composerConfiguration.A2A = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0r = null;
                } else {
                    composerConfiguration.A0r = (InlineSproutsSurfaceInfo) InlineSproutsSurfaceInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A01 = null;
                } else {
                    composerConfiguration.A01 = (StoryDestinationConfiguration) StoryDestinationConfiguration.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1U = null;
                } else {
                    composerConfiguration.A1U = parcel.readString();
                }
                composerConfiguration.A1V = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0k = null;
                } else {
                    composerConfiguration.A0k = (ComposerThreedInfo) ComposerThreedInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A0w = null;
                } else {
                    composerConfiguration.A0w = (ThrowbackCameraRollMediaInfo) ThrowbackCameraRollMediaInfo.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerConfiguration.A1W = null;
                } else {
                    composerConfiguration.A1W = parcel.readString();
                }
                composerConfiguration.A0y = parcel.readInt() != 0 ? (WorkDraftForData) WorkDraftForData.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i12 = parcel.readInt();
                for (int i13 = 0; i13 < i12; i13++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x);
                }
                composerConfiguration.A1X = Collections.unmodifiableSet(hashSetA0x);
                composerFanRecognitionModel2 = composerConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                AdsAnimatorConfiguration adsAnimatorConfiguration = new AdsAnimatorConfiguration();
                adsAnimatorConfiguration.A00 = ECI.A03(parcel, adsAnimatorConfiguration);
                adsAnimatorConfiguration.A01 = parcel.readInt();
                adsAnimatorConfiguration.A02 = parcel.readString();
                composerFanRecognitionModel2 = adsAnimatorConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                AvatarFeatureData avatarFeatureData = new AvatarFeatureData();
                avatarFeatureData.A00 = ECI.A0x(parcel, avatarFeatureData);
                avatarFeatureData.A01 = parcel.readString();
                avatarFeatureData.A02 = parcel.readString();
                composerFanRecognitionModel2 = avatarFeatureData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                CollaborativePostContributionData collaborativePostContributionData = new CollaborativePostContributionData();
                if (ECI.A03(parcel, collaborativePostContributionData) == 0) {
                    collaborativePostContributionData.A02 = null;
                } else {
                    collaborativePostContributionData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    collaborativePostContributionData.A00 = null;
                } else {
                    collaborativePostContributionData.A00 = EnumC56730STn.values()[parcel.readInt()];
                }
                collaborativePostContributionData.A01 = parcel.readInt() != 0 ? AbstractC50866Og1.A0T(parcel) : null;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i14 = parcel.readInt();
                for (int i15 = 0; i15 < i14; i15++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x2);
                }
                collaborativePostContributionData.A03 = Collections.unmodifiableSet(hashSetA0x2);
                composerFanRecognitionModel2 = collaborativePostContributionData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                CollaborativePromptsModel collaborativePromptsModel = new CollaborativePromptsModel();
                collaborativePromptsModel.A03 = ECI.A0x(parcel, collaborativePromptsModel);
                int i16 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i16);
                for (int i17 = 0; i17 < i16; i17++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u8);
                }
                collaborativePromptsModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u8);
                collaborativePromptsModel.A00 = parcel.readInt();
                collaborativePromptsModel.A04 = ECJ.A0h(parcel);
                collaborativePromptsModel.A05 = parcel.readString();
                collaborativePromptsModel.A06 = parcel.readString();
                collaborativePromptsModel.A01 = parcel.readInt();
                composerFanRecognitionModel2 = collaborativePromptsModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                CommunityGivingModel communityGivingModel = new CommunityGivingModel();
                communityGivingModel.A01 = ECI.A0x(parcel, communityGivingModel);
                int i18 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i18);
                for (int i19 = 0; i19 < i18; i19++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u9);
                }
                communityGivingModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u9);
                communityGivingModel.A02 = parcel.readString();
                communityGivingModel.A03 = parcel.readString();
                communityGivingModel.A04 = parcel.readString();
                composerFanRecognitionModel2 = communityGivingModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                ComposerAIGeneratedTextData composerAIGeneratedTextData = new ComposerAIGeneratedTextData();
                if (ECI.A03(parcel, composerAIGeneratedTextData) == 0) {
                    composerAIGeneratedTextData.A02 = null;
                } else {
                    composerAIGeneratedTextData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerAIGeneratedTextData.A03 = null;
                } else {
                    composerAIGeneratedTextData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerAIGeneratedTextData.A01 = null;
                } else {
                    composerAIGeneratedTextData.A01 = EnumC56731STo.values()[parcel.readInt()];
                }
                composerAIGeneratedTextData.A0A = parcel.readInt() == 1;
                if (parcel.readInt() == 0) {
                    composerAIGeneratedTextData.A04 = null;
                } else {
                    composerAIGeneratedTextData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerAIGeneratedTextData.A05 = null;
                } else {
                    composerAIGeneratedTextData.A05 = parcel.readString();
                }
                composerAIGeneratedTextData.A06 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerAIGeneratedTextData.A00 = null;
                } else {
                    composerAIGeneratedTextData.A00 = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                composerAIGeneratedTextData.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerAIGeneratedTextData.A08 = C18P.A0j(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i20 = parcel.readInt();
                for (int i21 = 0; i21 < i20; i21++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x3);
                }
                composerAIGeneratedTextData.A09 = Collections.unmodifiableSet(hashSetA0x3);
                composerFanRecognitionModel2 = composerAIGeneratedTextData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                ComposerAIRewriteState composerAIRewriteState = new ComposerAIRewriteState();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(composerAIRewriteState);
                if (parcel.readInt() == 0) {
                    composerAIRewriteState.A00 = null;
                } else {
                    composerAIRewriteState.A00 = (GraphQLTextWithEntities) NQ3.A01(parcel);
                }
                int iA01 = 0;
                composerAIRewriteState.A04 = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerAIRewriteState.A05 = C18P.A1T(parcel);
                composerAIRewriteState.A06 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    composerAIRewriteState.A01 = null;
                } else {
                    composerAIRewriteState.A01 = (ComposerRichTextStyle) ComposerRichTextStyle.CREATOR.createFromParcel(parcel);
                }
                composerAIRewriteState.A02 = parcel.readInt() != 0 ? (ComposerRichTextStyle) ComposerRichTextStyle.CREATOR.createFromParcel(parcel) : null;
                composerAIRewriteState.A07 = ECI.A1Y(parcel);
                int i22 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i22);
                while (iA01 < i22) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q2, arrayListA0u10, iA01);
                }
                composerAIRewriteState.A03 = ImmutableList.copyOf((Collection) arrayListA0u10);
                composerFanRecognitionModel2 = composerAIRewriteState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                ComposerAchievementPostData composerAchievementPostData = new ComposerAchievementPostData();
                composerAchievementPostData.A00 = ECI.A0x(parcel, composerAchievementPostData);
                composerAchievementPostData.A01 = ECJ.A0h(parcel);
                composerAchievementPostData.A02 = parcel.readString();
                composerFanRecognitionModel2 = composerAchievementPostData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                ComposerActionItemData composerActionItemData = new ComposerActionItemData();
                if (ECI.A03(parcel, composerActionItemData) == 0) {
                    composerActionItemData.A01 = null;
                } else {
                    composerActionItemData.A01 = parcel.readString();
                }
                composerActionItemData.A02 = ECI.A1X(parcel);
                composerActionItemData.A00 = parcel.readInt() != 0 ? (I8G) NQ3.A01(parcel) : null;
                composerFanRecognitionModel2 = composerActionItemData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                ComposerActionItemsData composerActionItemsData = new ComposerActionItemsData();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(composerActionItemsData);
                int i23 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i23);
                int iA012 = 0;
                while (iA012 < i23) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u11, iA012);
                }
                composerActionItemsData.A00 = ImmutableList.copyOf((Collection) arrayListA0u11);
                composerActionItemsData.A01 = ECJ.A0h(parcel);
                composerFanRecognitionModel2 = composerActionItemsData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                ComposerAffiliateLink composerAffiliateLink = new ComposerAffiliateLink();
                if (ECI.A03(parcel, composerAffiliateLink) == 0) {
                    composerAffiliateLink.A00 = null;
                } else {
                    composerAffiliateLink.A00 = parcel.readString();
                }
                composerAffiliateLink.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerAffiliateLink.A02 = C18P.A0j(parcel);
                composerAffiliateLink.A03 = parcel.readString();
                composerFanRecognitionModel2 = composerAffiliateLink;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                ComposerAffiliateLinksData composerAffiliateLinksData = new ComposerAffiliateLinksData();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(composerAffiliateLinksData);
                if (parcel.readInt() == 0) {
                    immutableListCopyOf2 = null;
                } else {
                    int i24 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i24);
                    int iA013 = 0;
                    while (iA013 < i24) {
                        iA013 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u12, iA013);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                composerAffiliateLinksData.A00 = immutableListCopyOf2;
                composerAffiliateLinksData.A01 = AbstractC165627oS.A1V(parcel.readInt());
                composerFanRecognitionModel2 = composerAffiliateLinksData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                ComposerAutoShortFormPlaylistData composerAutoShortFormPlaylistData = new ComposerAutoShortFormPlaylistData();
                composerAutoShortFormPlaylistData.A00 = AbstractC50865Og0.A1Y(parcel, composerAutoShortFormPlaylistData);
                composerFanRecognitionModel2 = composerAutoShortFormPlaylistData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                ComposerAvatarsPostModel composerAvatarsPostModel = new ComposerAvatarsPostModel();
                composerAvatarsPostModel.A00 = ECI.A03(parcel, composerAvatarsPostModel) != 0 ? parcel.readString() : null;
                composerAvatarsPostModel.A01 = C18P.A0j(parcel);
                composerFanRecognitionModel2 = composerAvatarsPostModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                ComposerBackgroundGradientColor composerBackgroundGradientColor = new ComposerBackgroundGradientColor();
                composerBackgroundGradientColor.A00 = ECI.A03(parcel, composerBackgroundGradientColor);
                composerBackgroundGradientColor.A01 = parcel.readInt();
                composerBackgroundGradientColor.A02 = parcel.readInt();
                composerFanRecognitionModel2 = composerBackgroundGradientColor;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                ComposerBirthdayData composerBirthdayData = new ComposerBirthdayData();
                composerBirthdayData.A00 = AbstractC50865Og0.A1Y(parcel, composerBirthdayData);
                composerFanRecognitionModel2 = composerBirthdayData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ComposerBizData composerBizData = new ComposerBizData();
                if (ECI.A03(parcel, composerBizData) == 0) {
                    composerBizData.A02 = null;
                } else {
                    composerBizData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerBizData.A03 = null;
                } else {
                    composerBizData.A03 = parcel.readString();
                }
                composerBizData.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    composerBizData.A04 = null;
                } else {
                    composerBizData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerBizData.A05 = null;
                } else {
                    composerBizData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerBizData.A06 = null;
                } else {
                    composerBizData.A06 = parcel.readString();
                }
                composerBizData.A0B = C18P.A1T(parcel);
                composerBizData.A0C = C18P.A1T(parcel);
                composerBizData.A0D = ECI.A1Z(parcel);
                composerBizData.A00 = parcel.readLong();
                composerBizData.A07 = parcel.readString();
                if (parcel.readInt() == 0) {
                    composerBizData.A08 = null;
                } else {
                    composerBizData.A08 = parcel.readString();
                }
                composerBizData.A01 = parcel.readInt() != 0 ? C18O.A0a(parcel) : null;
                composerBizData.A09 = C18P.A0j(parcel);
                composerFanRecognitionModel2 = composerBizData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                ComposerBizReelsShareSheetDataModel composerBizReelsShareSheetDataModel = new ComposerBizReelsShareSheetDataModel();
                if (ECI.A03(parcel, composerBizReelsShareSheetDataModel) == 0) {
                    composerBizReelsShareSheetDataModel.A06 = null;
                } else {
                    composerBizReelsShareSheetDataModel.A06 = parcel.readString();
                }
                int i25 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i25);
                for (int i26 = 0; i26 < i25; i26++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u13);
                }
                composerBizReelsShareSheetDataModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u13);
                int i27 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i27);
                for (int i28 = 0; i28 < i27; i28++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u14);
                }
                composerBizReelsShareSheetDataModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u14);
                composerBizReelsShareSheetDataModel.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                composerBizReelsShareSheetDataModel.A0B = C18P.A1T(parcel);
                composerBizReelsShareSheetDataModel.A0C = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    composerBizReelsShareSheetDataModel.A07 = null;
                } else {
                    composerBizReelsShareSheetDataModel.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerBizReelsShareSheetDataModel.A05 = null;
                } else {
                    composerBizReelsShareSheetDataModel.A05 = C18O.A0a(parcel);
                }
                int i29 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i29);
                for (int i30 = 0; i30 < i29; i30++) {
                    AbstractC50863Ofy.A1J(parcel, arrayListA0u15);
                }
                composerBizReelsShareSheetDataModel.A03 = ImmutableList.copyOf((Collection) arrayListA0u15);
                int i31 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i31);
                int iA025 = 0;
                while (iA025 < i31) {
                    iA025 = ECI.A02(parcel, TagItem.CREATOR, arrayListA0u16, iA025);
                }
                composerBizReelsShareSheetDataModel.A04 = ImmutableList.copyOf((Collection) arrayListA0u16);
                composerBizReelsShareSheetDataModel.A00 = parcel.readInt() != 0 ? (GraphQLTextWithEntities) NQ3.A01(parcel) : null;
                composerBizReelsShareSheetDataModel.A08 = C18P.A0j(parcel);
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i32 = parcel.readInt();
                for (int i33 = 0; i33 < i32; i33++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x4);
                }
                composerBizReelsShareSheetDataModel.A09 = Collections.unmodifiableSet(hashSetA0x4);
                composerFanRecognitionModel2 = composerBizReelsShareSheetDataModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ComposerBoostPostParams composerBoostPostParams = new ComposerBoostPostParams();
                composerBoostPostParams.A00 = AnonymousClass001.A1P(ECI.A03(parcel, composerBoostPostParams), 1);
                composerBoostPostParams.A01 = C18P.A1T(parcel);
                composerBoostPostParams.A02 = ECI.A1Z(parcel);
                composerFanRecognitionModel2 = composerBoostPostParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                ComposerBouncerCopyrightCheckData composerBouncerCopyrightCheckData = new ComposerBouncerCopyrightCheckData();
                composerBouncerCopyrightCheckData.A00 = AbstractC50865Og0.A1Y(parcel, composerBouncerCopyrightCheckData);
                composerFanRecognitionModel2 = composerBouncerCopyrightCheckData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ComposerBrandedContentData composerBrandedContentData = new ComposerBrandedContentData();
                if (ECI.A03(parcel, composerBrandedContentData) == 0) {
                    composerBrandedContentData.A07 = null;
                } else {
                    composerBrandedContentData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerBrandedContentData.A02 = null;
                } else {
                    composerBrandedContentData.A02 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerBrandedContentData.A03 = null;
                } else {
                    composerBrandedContentData.A03 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerBrandedContentData.A04 = null;
                } else {
                    composerBrandedContentData.A04 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerBrandedContentData.A06 = null;
                } else {
                    composerBrandedContentData.A06 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerBrandedContentData.A00 = null;
                } else {
                    int i34 = parcel.readInt();
                    ArrayList arrayListA0u17 = AnonymousClass001.A0u(i34);
                    for (int i35 = 0; i35 < i34; i35++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u17);
                    }
                    composerBrandedContentData.A00 = ImmutableList.copyOf((Collection) arrayListA0u17);
                }
                if (parcel.readInt() == 0) {
                    composerBrandedContentData.A01 = null;
                } else {
                    int i36 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i36);
                    for (int i37 = 0; i37 < i36; i37++) {
                        AnonymousClass001.A1J(arrayListA0u18, parcel.readInt());
                    }
                    composerBrandedContentData.A01 = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                composerBrandedContentData.A05 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1Z(parcel)) : null;
                composerBrandedContentData.A08 = parcel.readString();
                composerBrandedContentData.A09 = parcel.readString();
                composerBrandedContentData.A0A = parcel.readString();
                composerBrandedContentData.A0B = C18P.A0j(parcel);
                composerFanRecognitionModel2 = composerBrandedContentData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ComposerCallToAction composerCallToAction = new ComposerCallToAction();
                if (ECI.A03(parcel, composerCallToAction) == 0) {
                    composerCallToAction.A01 = null;
                } else {
                    composerCallToAction.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerCallToAction.A00 = null;
                } else {
                    composerCallToAction.A00 = Pi3.values()[parcel.readInt()];
                }
                composerCallToAction.A02 = parcel.readString();
                composerCallToAction.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerCallToAction.A04 = parcel.readString();
                composerCallToAction.A05 = C18P.A0j(parcel);
                composerCallToAction.A06 = parcel.readString();
                composerCallToAction.A07 = parcel.readString();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i38 = parcel.readInt();
                for (int i39 = 0; i39 < i38; i39++) {
                    AbstractC50863Ofy.A1J(parcel, hashSetA0x5);
                }
                composerCallToAction.A08 = Collections.unmodifiableSet(hashSetA0x5);
                composerFanRecognitionModel2 = composerCallToAction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ComposerCommentAttachedPostingData composerCommentAttachedPostingData = new ComposerCommentAttachedPostingData();
                composerCommentAttachedPostingData.A01 = AbstractC50865Og0.A1Y(parcel, composerCommentAttachedPostingData);
                composerCommentAttachedPostingData.A00 = ECJ.A0h(parcel);
                composerFanRecognitionModel2 = composerCommentAttachedPostingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ComposerConvertWhatsAppLink composerConvertWhatsAppLink = new ComposerConvertWhatsAppLink();
                composerConvertWhatsAppLink.A00 = AbstractC50865Og0.A1Y(parcel, composerConvertWhatsAppLink);
                composerFanRecognitionModel2 = composerConvertWhatsAppLink;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ComposerCreatorStorefrontData composerCreatorStorefrontData = new ComposerCreatorStorefrontData();
                composerCreatorStorefrontData.getClass().getClassLoader();
                composerCreatorStorefrontData.A00 = ECJ.A0h(parcel);
                composerCreatorStorefrontData.A01 = ECI.A1X(parcel);
                composerFanRecognitionModel2 = composerCreatorStorefrontData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ComposerCrossPostingSelectedGroup composerCrossPostingSelectedGroup = new ComposerCrossPostingSelectedGroup();
                if (ECI.A03(parcel, composerCrossPostingSelectedGroup) == 0) {
                    composerCrossPostingSelectedGroup.A00 = null;
                } else {
                    composerCrossPostingSelectedGroup.A00 = parcel.readString();
                }
                composerCrossPostingSelectedGroup.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerCrossPostingSelectedGroup.A02 = C18P.A0j(parcel);
                composerFanRecognitionModel2 = composerCrossPostingSelectedGroup;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ComposerDestinationsBottomSheetData composerDestinationsBottomSheetData = new ComposerDestinationsBottomSheetData();
                if (ECI.A03(parcel, composerDestinationsBottomSheetData) == 0) {
                    composerDestinationsBottomSheetData.A00 = null;
                } else {
                    composerDestinationsBottomSheetData.A00 = EnumC32486FMe.values()[parcel.readInt()];
                }
                composerDestinationsBottomSheetData.A01 = parcel.readInt() != 0 ? (SDW) NQ3.A01(parcel) : null;
                composerDestinationsBottomSheetData.A02 = C18P.A0j(parcel);
                composerFanRecognitionModel2 = composerDestinationsBottomSheetData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                ComposerDifferentVoiceData composerDifferentVoiceData = new ComposerDifferentVoiceData();
                composerDifferentVoiceData.A03 = AnonymousClass001.A1P(ECI.A03(parcel, composerDifferentVoiceData), 1);
                composerDifferentVoiceData.A04 = C18P.A1T(parcel);
                composerDifferentVoiceData.A05 = ECI.A1Z(parcel);
                if (parcel.readInt() == 0) {
                    composerDifferentVoiceData.A01 = null;
                } else {
                    composerDifferentVoiceData.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerDifferentVoiceData.A02 = null;
                } else {
                    composerDifferentVoiceData.A02 = parcel.readString();
                }
                composerDifferentVoiceData.A00 = parcel.readInt() != 0 ? (ViewerContext) ViewerContext.CREATOR.createFromParcel(parcel) : null;
                composerFanRecognitionModel2 = composerDifferentVoiceData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                ComposerDubbingData composerDubbingData = new ComposerDubbingData();
                if (ECI.A03(parcel, composerDubbingData) == 0) {
                    composerDubbingData.A02 = null;
                } else {
                    composerDubbingData.A02 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerDubbingData.A03 = null;
                } else {
                    composerDubbingData.A03 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerDubbingData.A04 = null;
                } else {
                    composerDubbingData.A04 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerDubbingData.A01 = null;
                } else {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int i40 = parcel.readInt();
                    for (int i41 = 0; i41 < i40; i41++) {
                        AbstractC50866Og1.A16(parcel, mapA0w2);
                    }
                    composerDubbingData.A01 = ImmutableMap.copyOf((Map) mapA0w2);
                }
                if (parcel.readInt() == 0) {
                    composerDubbingData.A05 = null;
                } else {
                    composerDubbingData.A05 = Boolean.valueOf(ECI.A1Y(parcel));
                }
                if (parcel.readInt() == 0) {
                    composerDubbingData.A00 = null;
                } else {
                    int i42 = parcel.readInt();
                    ArrayList arrayListA0u19 = AnonymousClass001.A0u(i42);
                    for (int i43 = 0; i43 < i42; i43++) {
                        AbstractC50863Ofy.A1J(parcel, arrayListA0u19);
                    }
                    composerDubbingData.A00 = ImmutableList.copyOf((Collection) arrayListA0u19);
                }
                composerDubbingData.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                composerDubbingData.A07 = C18P.A0j(parcel);
                composerFanRecognitionModel2 = composerDubbingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                ComposerExternalAudio composerExternalAudio = new ComposerExternalAudio();
                if (ECI.A03(parcel, composerExternalAudio) == 0) {
                    composerExternalAudio.A03 = null;
                } else {
                    composerExternalAudio.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    composerExternalAudio.A00 = null;
                } else {
                    composerExternalAudio.A00 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    composerExternalAudio.A01 = null;
                } else {
                    composerExternalAudio.A01 = AbstractC93744aC.A0W(parcel);
                }
                composerExternalAudio.A02 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                composerFanRecognitionModel2 = composerExternalAudio;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                ComposerExternalAudioUsageData composerExternalAudioUsageData = new ComposerExternalAudioUsageData();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(composerExternalAudioUsageData);
                composerExternalAudioUsageData.A01 = parcel.readString();
                composerExternalAudioUsageData.A02 = parcel.readString();
                if (parcel.readInt() == 0) {
                    immutableListCopyOf = null;
                } else {
                    int i44 = parcel.readInt();
                    ArrayList arrayListA0u20 = AnonymousClass001.A0u(i44);
                    int iA014 = 0;
                    while (iA014 < i44) {
                        iA014 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u20, iA014);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u20);
                }
                composerExternalAudioUsageData.A00 = immutableListCopyOf;
                composerFanRecognitionModel2 = composerExternalAudioUsageData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ComposerFanHubModel composerFanHubModel = new ComposerFanHubModel();
                composerFanHubModel.A00 = ECI.A03(parcel, composerFanHubModel) == 0 ? null : C18O.A0a(parcel);
                composerFanHubModel.A01 = parcel.readString();
                composerFanRecognitionModel2 = composerFanHubModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                ComposerFanRecognitionModel composerFanRecognitionModel3 = new ComposerFanRecognitionModel();
                composerFanRecognitionModel3.A00 = ECI.A0x(parcel, composerFanRecognitionModel3);
                composerFanRecognitionModel3.A01 = parcel.readString();
                composerFanRecognitionModel2 = composerFanRecognitionModel3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerFanRecognitionModel = composerFanRecognitionModel2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return A00(parcel, i);
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f3337$t) {
            case 0:
                return new ReshareToStoryPublishMetadata[i];
            case 1:
                return new StyleCacheData[i];
            case 2:
                return new FQLFetchInterstitialResult[i];
            case 3:
                return new FQLFetchInterstitialsParams[i];
            case 4:
                return new InterstitialNUXFetchResult[i];
            case 5:
                return new LogInterstitialParams[i];
            case 6:
                return new PromoDataModel[i];
            case 7:
                return new ZeroPromoParams[i];
            case 8:
                return new UpsellDialogScreenContent[i];
            case 9:
                return new UpsellPromo[i];
            case 10:
                return new ZeroPromoResult[i];
            case 11:
                return new ZeroPromoResult.Page[i];
            case 12:
                return new ZeroRecommendedPromoResult[i];
            case 13:
                return new ZeroSmartUpsellButton[i];
            case 14:
                return new ZeroSmartUpsellResult[i];
            case 15:
                return new IorgDialogDisplayContext[i];
            case 16:
                return new ComposerConfiguration[i];
            case 17:
                return new AdsAnimatorConfiguration[i];
            case 18:
                return new AvatarFeatureData[i];
            case 19:
                return new CollaborativePostContributionData[i];
            case 20:
                return new CollaborativePromptsModel[i];
            case 21:
                return new CommunityGivingModel[i];
            case 22:
                return new ComposerAIGeneratedTextData[i];
            case 23:
                return new ComposerAIRewriteState[i];
            case 24:
                return new ComposerAchievementPostData[i];
            case 25:
                return new ComposerActionItemData[i];
            case 26:
                return new ComposerActionItemsData[i];
            case 27:
                return new ComposerAffiliateLink[i];
            case 28:
                return new ComposerAffiliateLinksData[i];
            case 29:
                return new ComposerAutoShortFormPlaylistData[i];
            case 30:
                return new ComposerAvatarsPostModel[i];
            case 31:
                return new ComposerBackgroundGradientColor[i];
            case 32:
                return new ComposerBirthdayData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new ComposerBizData[i];
            case 34:
                return new ComposerBizReelsShareSheetDataModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new ComposerBoostPostParams[i];
            case 36:
                return new ComposerBouncerCopyrightCheckData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new ComposerBrandedContentData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new ComposerCallToAction[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new ComposerCommentAttachedPostingData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new ComposerConvertWhatsAppLink[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new ComposerCreatorStorefrontData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new ComposerCrossPostingSelectedGroup[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new ComposerDestinationsBottomSheetData[i];
            case 44:
                return new ComposerDifferentVoiceData[i];
            case 45:
                return new ComposerDubbingData[i];
            case 46:
                return new ComposerExternalAudio[i];
            case 47:
                return new ComposerExternalAudioUsageData[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new ComposerFanHubModel[i];
            case 49:
                return new ComposerFanRecognitionModel[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new ComposerFanWallModel[i];
            case 51:
                return new ComposerFileData[i];
            case 52:
                return new ComposerFundraiserForStoryData[i];
            case 53:
                return new ComposerFxCrossPostingUpsellModel[i];
            case 54:
                return new ComposerGetBookingsThirdPartyData[i];
            case 55:
                return new ComposerGetGiftCardPurchasesModel[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new ComposerGifFileModel[i];
            case 57:
                return new ComposerGratitudePostModel[i];
            case 58:
                return new ComposerGroupAnonymousPostData[i];
            case 59:
                return new ComposerGroupConfiguration[i];
            case 60:
                return new ComposerGroupListData[i];
            case 61:
                return new ComposerGroupNicknameData[i];
            case 62:
                return new ComposerGroupPostTitleModel[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new ComposerGroupPostTopicModel[i];
            case 64:
                return new ComposerGroupProfileSwitchToggleData[i];
            case 65:
                return new ComposerGroupReshareData[i];
            case 66:
                return new ComposerGroupsAIConversationStartersData[i];
            case 67:
                return new ComposerGroupsChatsPostData[i];
            case 68:
                return new ComposerGroupsWelcomePostData[i];
            case 69:
                return new ComposerInterceptionConfig[i];
            case 70:
                return new ComposerLaunchLoggingParams[i];
            case 71:
                return new ComposerLocalAlertData[i];
            case 72:
                return new ComposerLocalCommunityPostModel[i];
            case 73:
                return new ComposerLocalDevPlatformPostDefinitionAdditionalData[i];
            case 74:
                return new ComposerLocation[i];
            case 75:
                return new ComposerLocationInfo[i];
            case 76:
                return new ComposerLookingForPlayersModel[i];
            case 77:
                return new ComposerMajorLifeEventData[i];
            case 78:
                return new ComposerMarketplaceJobModel[i];
            case 79:
                return new ComposerMarketplaceListingData[i];
            case 80:
                return new ComposerMemeRemixData[i];
            case 81:
                return new ComposerMemorialPostData[i];
            case 82:
                return new ComposerMusicData[i];
            case 83:
                return new ComposerNTPickerModel[i];
            case 84:
                return new ComposerOfferData[i];
            case 85:
                return new ComposerPageRecommendationModel[i];
            case 86:
                return new ComposerPageRecommendationSelectedTag[i];
            case 87:
                return new ComposerPageShareSheetConfig[i];
            case 88:
                return new ComposerPageTargetData[i];
            case 89:
                return new ComposerPhotoLayoutsModel[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new ComposerPollData[i];
            case 91:
                return new ComposerPollOptionData[i];
            case 92:
                return new ComposerPostCollaboratorsData[i];
            case 93:
                return new ComposerPostToInstagramData[i];
            case 94:
                return new ComposerProductExclusiveModel[i];
            case 95:
                return new ComposerProductMiniAttachment[i];
            case 96:
                return new ComposerProfileDirectoryPostData[i];
            case 97:
                return new ComposerProfilePlusData[i];
            case 98:
                return new ComposerPublishJobPostCrosspostLocationData[i];
            case 99:
                return new ComposerPublishJobPostData[i];
            default:
                return C18N.A1Z();
        }
    }
}
