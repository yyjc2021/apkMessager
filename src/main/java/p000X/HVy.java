package p000X;

import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.protocol.AuthCredentialCheckResult;
import com.facebook.auth.protocol.InstagramSSOUserInfo;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.facedetection.model.TagDescriptor;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.ipc.pages.PageInfo;
import com.facebook.ipc.stories.model.reactionsticker.KeyFrameInfo;
import com.facebook.ipc.stories.model.reactionsticker.ReactionStickerModel;
import com.facebook.location.logging.MaxImpressionsPerInterval;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.LocationSharingPresenterState;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.locationsharing.core.models.Place;
import com.facebook.locationsharing.core.models.PointOfInterest;
import com.facebook.locationsharing.core.models.PointOfInterestViewModel;
import com.facebook.lottie.FbLottieAnimationView$SavedState;
import com.facebook.maps.delegate.common.interfaces.MapOptions;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.media.model.MediaModel;
import com.facebook.media.model.features.MediaFeatures;
import com.facebook.media.model.features.MediaModelWithFeatures;
import com.facebook.media.model.features.XRayConcept;
import com.facebook.media.transcode.video.VideoEditConfig;
import com.facebook.media.transcode.video.VideoTranscodeParameters;
import com.facebook.media.upload.photo.model.CallerContextData;
import com.facebook.media.upload.photo.model.UploadFile;
import com.facebook.messaging.accountlogin.fragment.operation.FirstPartySsoContextResult;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueAutoIdentificationOauthContinueAs;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCheckpoint;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueClearCheckpoint;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueFbAccessTokenFromPlugin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueLogout;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueNewSSOInstagram;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecAccountSearch;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecAccountSelection;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecMethodSelection;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecPassword;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecPin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecSecurity;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecSmartAuthPin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegBaseData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatch;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatchLogin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSO;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOFacebook;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOInstagram;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSilent;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSmartlock;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSplash;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTOSAcceptance;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;
import com.facebook.messaging.accountrecovery.notifications.PushToSessionNotification;
import com.facebook.messaging.accountswitch.protocol.GetUnseenCountsNotificationResult;
import com.facebook.messaging.accountswitch.protocol.SwitchAccountFetchResult;
import com.facebook.messaging.afs.notify.MessengerAFSCancelationIncompleteNotification;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestAction;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestBackgroundMedia;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestContentRow;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestFacepileItem;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestItem;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestMedia;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestSuggestedAction;
import com.facebook.messaging.aibot.notify.MessengerAiAgentsUserOffWaitlistNotification;
import com.facebook.messaging.aibot.notify.MessengerRichResponseNotification;
import com.facebook.messaging.aibot.page.customcommand.AiPageCustomCommand;
import com.facebook.messaging.analytics.navigation.NavigationLogs;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.messaging.attachments.model.ImageAttachmentDataList;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.InstructionsVoiceClipParams;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.blocking.AdManageBlockingParam;
import com.facebook.messaging.blocking.api.BlockedPerson;
import com.facebook.messaging.blocking.params.BlockUnblockParams;
import com.facebook.messaging.business.ads.adcontext.MessengerAdsContextExtensionInputParams;
import com.facebook.messaging.business.ads.whatsapp.model.WhatsAppNumberSharingTopSheetOpenParams;
import com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet.AiAgentTakeOverBottomSheetDialogModel;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachment;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.attachments.media.model.PlatformMediaAttachmentItem;
import com.facebook.messaging.business.attachments.media.model.PlatformMediaAttachmentVideoData;
import com.facebook.messaging.business.bizrtc.model.PageIncomingCallNotification;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.business.bmcconversionfoundations.pdp.params.PdpInitParams;
import com.facebook.messaging.business.commerce.model.retail.AgentItemSuggestion;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.business.commerce.model.retail.ReceiptCancellation;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.messaging.business.commerce.model.retail.RetailAdjustment;
import com.facebook.messaging.business.commerce.model.retail.RetailCarrier;
import com.facebook.messaging.business.commerce.model.retail.Shipment;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.common.calltoaction.model.CTAInformationIdentify;
import com.facebook.messaging.business.common.calltoaction.model.CTAPaymentInfo;
import com.facebook.messaging.business.common.calltoaction.model.CTAUserConfirmation;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackFollowUpData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackIndicatorData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPageData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPrivacy;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsQuickReply;
import com.facebook.messaging.business.inboxads.common.InboxAdsVideo;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.messaging.business.informationidentify.model.PIISinglePage;
import com.facebook.messaging.business.messengerextensions.model.MessengerExtensionProperties;
import com.facebook.messaging.business.montageads.models.MontageAdsImage;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.MontageAdsVideo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.camerautil.ImageManager$ImageListParam;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.channels.pause.model.PausedReasonEnum;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.push.constants.PushProperty;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.UserKey;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.facebook.videocodec.policy.VideoTranscodeProfileLevelParams;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HVy implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2140$t;

    public HVy(int i) {
        this.f2140$t = i;
    }

    public static HVy A00(int i) {
        return new HVy(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1138:0x1ac2 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:805:0x0c76  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable parcelable;
        Integer num;
        AccountLoginSegueNewSSOInstagram accountLoginSegueNewSSOInstagram;
        Parcelable audioAttachmentData;
        Integer num2;
        Class cls;
        ClassLoader classLoader;
        PageInfo pageInfo;
        switch (this.f2140$t) {
            case 0:
                C24750yX.A0G(parcel, 0);
                PageInfo pageInfo2 = new PageInfo();
                pageInfo2.pageId = parcel.readLong();
                pageInfo2.pageName = parcel.readString();
                pageInfo2.accessToken = parcel.readString();
                pageInfo2.squareProfilePicUrl = parcel.readString();
                pageInfo2.pageUrl = parcel.readString();
                pageInfo = pageInfo2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                return audioAttachmentData;
            case 1:
                KeyFrameInfo keyFrameInfo = new KeyFrameInfo();
                keyFrameInfo.A04 = ECI.A0x(parcel, keyFrameInfo);
                keyFrameInfo.A05 = parcel.readString();
                keyFrameInfo.A06 = parcel.readString();
                keyFrameInfo.A07 = parcel.readString();
                keyFrameInfo.A00 = parcel.readFloat();
                keyFrameInfo.A01 = parcel.readFloat();
                keyFrameInfo.A02 = parcel.readFloat();
                keyFrameInfo.A03 = parcel.readFloat();
                parcelable = keyFrameInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                ReactionStickerModel reactionStickerModel = new ReactionStickerModel();
                ClassLoader classLoaderA0Q = C18O.A0Q(reactionStickerModel);
                int i = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                int iA01 = 0;
                while (iA01 < i) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
                }
                reactionStickerModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
                reactionStickerModel.A02 = parcel.readString();
                reactionStickerModel.A03 = parcel.readString();
                reactionStickerModel.A04 = parcel.readString();
                reactionStickerModel.A05 = parcel.readString();
                reactionStickerModel.A00 = parcel.readInt();
                parcelable = reactionStickerModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                MaxImpressionsPerInterval maxImpressionsPerInterval = new MaxImpressionsPerInterval();
                AbstractC22353AkE.A1T(maxImpressionsPerInterval);
                maxImpressionsPerInterval.A01 = parcel.readLong();
                maxImpressionsPerInterval.A00 = parcel.readInt();
                parcelable = maxImpressionsPerInterval;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                Address address = new Address();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(address);
                address.A02 = ECI.A1X(parcel);
                address.A01 = parcel.readString();
                address.A00 = (Location) parcel.readParcelable(classLoaderA0Q2);
                parcelable = address;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                LiveLocationSession liveLocationSession = new LiveLocationSession();
                if (ECI.A03(parcel, liveLocationSession) == 0) {
                    liveLocationSession.A03 = null;
                } else {
                    liveLocationSession.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    liveLocationSession.A04 = null;
                } else {
                    liveLocationSession.A04 = parcel.readString();
                }
                liveLocationSession.A01 = parcel.readLong();
                liveLocationSession.A05 = parcel.readString();
                liveLocationSession.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                liveLocationSession.A0A = ECI.A1X(parcel);
                liveLocationSession.A07 = C18P.A0j(parcel);
                liveLocationSession.A08 = parcel.readString();
                liveLocationSession.A02 = parcel.readLong();
                liveLocationSession.A00 = parcel.readInt();
                liveLocationSession.A09 = parcel.readString();
                parcelable = liveLocationSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                LiveLocationSharer liveLocationSharer = new LiveLocationSharer();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(liveLocationSharer);
                liveLocationSharer.A00 = parcel.readLong();
                liveLocationSharer.A02 = parcel.readString();
                liveLocationSharer.A01 = (Location) parcel.readParcelable(classLoaderA0Q3);
                liveLocationSharer.A03 = ECJ.A0h(parcel);
                liveLocationSharer.A04 = parcel.readString();
                liveLocationSharer.A05 = parcel.readString();
                parcelable = liveLocationSharer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                Location location = new Location();
                location.A02 = ECI.A03(parcel, location);
                location.A03 = parcel.readInt();
                location.A00 = parcel.readDouble();
                location.A01 = parcel.readDouble();
                location.A05 = parcel.readInt() == 0 ? null : C0RG.A00(4)[parcel.readInt()];
                location.A04 = parcel.readLong();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i2 = parcel.readInt();
                int iA02 = 0;
                while (iA02 < i2) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                location.A06 = Collections.unmodifiableSet(hashSetA0x);
                parcelable = location;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                LocationSharingPresenterState locationSharingPresenterState = new LocationSharingPresenterState();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(locationSharingPresenterState);
                int i3 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
                int iA022 = 0;
                int iA023 = 0;
                while (iA023 < i3) {
                    iA023 = C18O.A02(parcel, arrayListA0u2, iA023);
                }
                locationSharingPresenterState.A06 = ImmutableList.copyOf((Collection) arrayListA0u2);
                if (parcel.readInt() == 0) {
                    locationSharingPresenterState.A04 = null;
                } else {
                    locationSharingPresenterState.A04 = (Location) parcel.readParcelable(classLoaderA0Q4);
                }
                locationSharingPresenterState.A01 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    locationSharingPresenterState.A03 = null;
                } else {
                    locationSharingPresenterState.A03 = (LiveLocationSession) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    locationSharingPresenterState.A02 = null;
                } else {
                    locationSharingPresenterState.A02 = (Address) parcel.readParcelable(classLoaderA0Q4);
                }
                locationSharingPresenterState.A0D = ECI.A1X(parcel);
                locationSharingPresenterState.A05 = parcel.readInt() != 0 ? (Location) parcel.readParcelable(classLoaderA0Q4) : null;
                int i4 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i4);
                int iA012 = 0;
                while (iA012 < i4) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u3, iA012);
                }
                locationSharingPresenterState.A07 = ImmutableList.copyOf((Collection) arrayListA0u3);
                int i5 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i5);
                int iA024 = 0;
                while (iA024 < i5) {
                    iA024 = C18O.A02(parcel, arrayListA0u4, iA024);
                }
                locationSharingPresenterState.A08 = ImmutableList.copyOf((Collection) arrayListA0u4);
                locationSharingPresenterState.A00 = parcel.readInt();
                locationSharingPresenterState.A0B = C18P.A0j(parcel);
                int i6 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i6);
                int iA013 = 0;
                while (iA013 < i6) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u5, iA013);
                }
                locationSharingPresenterState.A09 = ImmutableList.copyOf((Collection) arrayListA0u5);
                int i7 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i7);
                while (iA022 < i7) {
                    iA022 = C18O.A02(parcel, arrayListA0u6, iA022);
                }
                locationSharingPresenterState.A0A = ImmutableList.copyOf((Collection) arrayListA0u6);
                locationSharingPresenterState.A0C = parcel.readString();
                parcelable = locationSharingPresenterState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                MultiLocationDirectionViewModel multiLocationDirectionViewModel = new MultiLocationDirectionViewModel();
                multiLocationDirectionViewModel.A03 = ECI.A0x(parcel, multiLocationDirectionViewModel);
                multiLocationDirectionViewModel.A00 = parcel.readDouble();
                multiLocationDirectionViewModel.A01 = parcel.readDouble();
                multiLocationDirectionViewModel.A04 = parcel.readString();
                multiLocationDirectionViewModel.A05 = parcel.readString();
                multiLocationDirectionViewModel.A02 = parcel.readInt();
                parcelable = multiLocationDirectionViewModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                Place place = new Place();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(place);
                place.A01 = parcel.readString();
                place.A00 = (Location) parcel.readParcelable(classLoaderA0Q5);
                place.A02 = parcel.readString();
                parcelable = place;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                PointOfInterest pointOfInterest = new PointOfInterest();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(pointOfInterest);
                pointOfInterest.A01 = parcel.readString();
                pointOfInterest.A00 = (Location) parcel.readParcelable(classLoaderA0Q6);
                if (parcel.readInt() == 0) {
                    pointOfInterest.A02 = null;
                } else {
                    pointOfInterest.A02 = parcel.readString();
                }
                pointOfInterest.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                pointOfInterest.A04 = C18P.A0j(parcel);
                parcelable = pointOfInterest;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                PointOfInterestViewModel pointOfInterestViewModel = new PointOfInterestViewModel();
                AbstractC22353AkE.A1T(pointOfInterestViewModel);
                pointOfInterestViewModel.A02 = parcel.readLong();
                pointOfInterestViewModel.A03 = parcel.readString();
                pointOfInterestViewModel.A00 = parcel.readDouble();
                pointOfInterestViewModel.A01 = parcel.readDouble();
                if (parcel.readInt() == 0) {
                    pointOfInterestViewModel.A04 = null;
                } else {
                    pointOfInterestViewModel.A04 = parcel.readString();
                }
                pointOfInterestViewModel.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                pointOfInterestViewModel.A06 = C18P.A0j(parcel);
                parcelable = pointOfInterestViewModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                FbLottieAnimationView$SavedState fbLottieAnimationView$SavedState = new FbLottieAnimationView$SavedState(parcel);
                fbLottieAnimationView$SavedState.A04 = parcel.readString();
                fbLottieAnimationView$SavedState.A00 = parcel.readFloat();
                fbLottieAnimationView$SavedState.A06 = ECI.A1X(parcel);
                fbLottieAnimationView$SavedState.A05 = parcel.readString();
                fbLottieAnimationView$SavedState.A03 = parcel.readInt();
                fbLottieAnimationView$SavedState.A02 = parcel.readInt();
                audioAttachmentData = fbLottieAnimationView$SavedState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                MapOptions mapOptions = new MapOptions();
                mapOptions.A02 = 1;
                mapOptions.A0E = true;
                mapOptions.A0J = true;
                mapOptions.A0C = true;
                mapOptions.A01 = 2.0f;
                mapOptions.A00 = 21.0f;
                mapOptions.A04 = EnumC39989IyE.UNKNOWN;
                mapOptions.A05 = C0RG.A0N;
                mapOptions.A03 = (CameraPosition) C18O.A07(parcel, CameraPosition.class);
                mapOptions.A09 = C51T.A0L(parcel);
                mapOptions.A02 = parcel.readInt();
                mapOptions.A0D = C51T.A0L(parcel);
                mapOptions.A0E = C51T.A0L(parcel);
                mapOptions.A0G = C51T.A0L(parcel);
                mapOptions.A0H = C51T.A0L(parcel);
                mapOptions.A0I = C51T.A0L(parcel);
                mapOptions.A0J = C51T.A0L(parcel);
                mapOptions.A0C = C51T.A0L(parcel);
                mapOptions.A07 = parcel.readString();
                mapOptions.A01 = parcel.readFloat();
                mapOptions.A00 = parcel.readFloat();
                mapOptions.A08 = parcel.readString();
                mapOptions.A06 = parcel.readString();
                mapOptions.A04 = (EnumC39989IyE) C51T.A06(parcel, EnumC39989IyE.class);
                mapOptions.A05 = JBX.A00(parcel.readString());
                mapOptions.A0B = C51T.A0L(parcel);
                mapOptions.A0F = C51T.A0L(parcel);
                mapOptions.A0A = C51T.A0L(parcel);
                audioAttachmentData = mapOptions;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                MediaModel mediaModel = new MediaModel();
                mediaModel.A00 = ECI.A03(parcel, mediaModel);
                mediaModel.A06 = parcel.readString();
                mediaModel.A01 = parcel.readInt();
                mediaModel.A07 = parcel.readString();
                if (parcel.readInt() == 0) {
                    mediaModel.A08 = null;
                } else {
                    mediaModel.A08 = parcel.readString();
                }
                mediaModel.A05 = parcel.readInt() != 0 ? (MimeType) MimeType.CREATOR.createFromParcel(parcel) : null;
                mediaModel.A02 = parcel.readInt();
                mediaModel.A04 = parcel.readLong();
                mediaModel.A03 = parcel.readInt();
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i8 = parcel.readInt();
                int iA025 = 0;
                while (iA025 < i8) {
                    iA025 = C18O.A02(parcel, hashSetA0x2, iA025);
                }
                mediaModel.A09 = Collections.unmodifiableSet(hashSetA0x2);
                parcelable = mediaModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                MediaFeatures mediaFeatures = new MediaFeatures();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(mediaFeatures);
                ImmutableList immutableListCopyOf = null;
                int iA026 = 0;
                if (parcel.readInt() == 0) {
                    mediaFeatures.A00 = null;
                } else {
                    int i9 = parcel.readInt();
                    ArrayList arrayListA0u7 = AnonymousClass001.A0u(i9);
                    int iA027 = 0;
                    while (iA027 < i9) {
                        iA027 = ECI.A02(parcel, TagDescriptor.CREATOR, arrayListA0u7, iA027);
                    }
                    mediaFeatures.A00 = ImmutableList.copyOf((Collection) arrayListA0u7);
                }
                if (parcel.readInt() != 0) {
                    int i10 = parcel.readInt();
                    ArrayList arrayListA0u8 = AnonymousClass001.A0u(i10);
                    int iA014 = 0;
                    while (iA014 < i10) {
                        iA014 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u8, iA014);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u8);
                }
                mediaFeatures.A01 = immutableListCopyOf;
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i11 = parcel.readInt();
                while (iA026 < i11) {
                    iA026 = C18O.A02(parcel, hashSetA0x3, iA026);
                }
                mediaFeatures.A02 = Collections.unmodifiableSet(hashSetA0x3);
                parcelable = mediaFeatures;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                MediaModelWithFeatures mediaModelWithFeatures = new MediaModelWithFeatures();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(mediaModelWithFeatures);
                if (parcel.readInt() == 0) {
                    mediaModelWithFeatures.A01 = null;
                } else {
                    mediaModelWithFeatures.A01 = (MediaFeatures) parcel.readParcelable(classLoaderA0Q8);
                }
                mediaModelWithFeatures.A00 = parcel.readInt() != 0 ? (MediaModel) MediaModel.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i12 = parcel.readInt();
                int iA028 = 0;
                while (iA028 < i12) {
                    iA028 = C18O.A02(parcel, hashSetA0x4, iA028);
                }
                mediaModelWithFeatures.A02 = Collections.unmodifiableSet(hashSetA0x4);
                parcelable = mediaModelWithFeatures;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                XRayConcept xRayConcept = new XRayConcept();
                AbstractC22353AkE.A1T(xRayConcept);
                xRayConcept.A00 = parcel.readFloat();
                xRayConcept.A01 = parcel.readString();
                parcelable = xRayConcept;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                C24750yX.A0G(parcel, 0);
                VideoEditConfig videoEditConfig = new VideoEditConfig();
                videoEditConfig.A05 = AnonymousClass001.A0t();
                videoEditConfig.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                videoEditConfig.A03 = parcel.readInt();
                videoEditConfig.A02 = parcel.readInt();
                videoEditConfig.A01 = parcel.readInt();
                videoEditConfig.A07 = ECI.A1Z(parcel);
                videoEditConfig.A04 = (RectF) C18O.A07(parcel, RectF.class);
                parcel.readTypedList(videoEditConfig.A05, PersistedGLRenderer.CREATOR);
                videoEditConfig.A00 = parcel.readFloat();
                audioAttachmentData = videoEditConfig;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                C24750yX.A0G(parcel, 0);
                VideoTranscodeParameters videoTranscodeParameters = new VideoTranscodeParameters();
                videoTranscodeParameters.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                videoTranscodeParameters.A01 = parcel.readInt();
                videoTranscodeParameters.A02 = (VideoEditConfig) C18O.A07(parcel, VideoEditConfig.class);
                videoTranscodeParameters.A03 = (VideoTranscodeProfileLevelParams) C18O.A07(parcel, VideoTranscodeProfileLevelParams.class);
                videoTranscodeParameters.A00 = parcel.readInt();
                videoTranscodeParameters.A04 = ECI.A1Z(parcel);
                audioAttachmentData = videoTranscodeParameters;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                CallerContextData callerContextData = new CallerContextData();
                if (ECI.A03(parcel, callerContextData) == 0) {
                    callerContextData.A00 = null;
                } else {
                    callerContextData.A00 = parcel.readString();
                }
                callerContextData.A01 = parcel.readString();
                callerContextData.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                callerContextData.A03 = C18P.A0j(parcel);
                parcelable = callerContextData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                UploadFile uploadFile = new UploadFile();
                uploadFile.A00 = ECI.A0x(parcel, uploadFile);
                uploadFile.A01 = ECJ.A0h(parcel);
                uploadFile.A02 = parcel.readString();
                uploadFile.A03 = AnonymousClass001.A1P(parcel.readInt(), 1);
                uploadFile.A04 = C18P.A1T(parcel);
                uploadFile.A05 = ECI.A1Z(parcel);
                parcelable = uploadFile;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                FirstPartySsoContextResult firstPartySsoContextResult = new FirstPartySsoContextResult();
                firstPartySsoContextResult.A00 = parcel.createIntArray();
                firstPartySsoContextResult.A01 = parcel.createIntArray();
                firstPartySsoContextResult.A02 = parcel.createIntArray();
                firstPartySsoContextResult.A04 = parcel.createIntArray();
                firstPartySsoContextResult.A03 = parcel.createIntArray();
                audioAttachmentData = firstPartySsoContextResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                switch (parcel.readInt()) {
                    case 1:
                        AccountLoginSegueSSOFacebook accountLoginSegueSSOFacebook = new AccountLoginSegueSSOFacebook(parcel);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        accountLoginSegueSSOFacebook.A06 = arrayListA0t;
                        parcel.readTypedList(arrayListA0t, FirstPartySsoSessionInfo.CREATOR);
                        accountLoginSegueSSOFacebook.A02 = (FirstPartySsoSessionInfo) C18O.A07(parcel, FirstPartySsoSessionInfo.class);
                        accountLoginSegueSSOFacebook.A03 = (AccountLoginSegueSSOInstagram) C18O.A07(parcel, AccountLoginSegueSSOInstagram.class);
                        accountLoginSegueSSOFacebook.A08 = C18O.A1T(parcel.readInt());
                        accountLoginSegueSSOFacebook.A00 = parcel.readInt();
                        audioAttachmentData = accountLoginSegueSSOFacebook;
                        break;
                    case 2:
                        AccountLoginSegueCredentials accountLoginSegueCredentials = new AccountLoginSegueCredentials(parcel);
                        accountLoginSegueCredentials.A05 = C271818c.A00(132345);
                        accountLoginSegueCredentials.A0A = "";
                        accountLoginSegueCredentials.A0D = "";
                        accountLoginSegueCredentials.A0G = "";
                        accountLoginSegueCredentials.A0F = "";
                        accountLoginSegueCredentials.A0E = "";
                        accountLoginSegueCredentials.A09 = "";
                        accountLoginSegueCredentials.A00 = 0;
                        accountLoginSegueCredentials.A0H = parcel.readString();
                        accountLoginSegueCredentials.A0A = parcel.readString();
                        accountLoginSegueCredentials.A0D = parcel.readString();
                        accountLoginSegueCredentials.A0G = parcel.readString();
                        accountLoginSegueCredentials.A0F = parcel.readString();
                        accountLoginSegueCredentials.A0E = parcel.readString();
                        accountLoginSegueCredentials.A0J = C18P.A1S(parcel);
                        accountLoginSegueCredentials.A02 = (LoginErrorData) C18O.A07(parcel, LoginErrorData.class);
                        accountLoginSegueCredentials.A0B = parcel.readString();
                        accountLoginSegueCredentials.A03 = (FirstPartySsoSessionInfo) C18O.A07(parcel, FirstPartySsoSessionInfo.class);
                        accountLoginSegueCredentials.A0K = parcel.readInt() != 0;
                        accountLoginSegueCredentials.A0C = parcel.readString();
                        accountLoginSegueNewSSOInstagram = accountLoginSegueCredentials;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        audioAttachmentData = accountLoginSegueNewSSOInstagram;
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 11:
                    case 26:
                    case 30:
                    case 31:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    default:
                        audioAttachmentData = null;
                        break;
                    case 8:
                        AccountLoginSegueSSOInstagram accountLoginSegueSSOInstagram = new AccountLoginSegueSSOInstagram(parcel);
                        accountLoginSegueSSOInstagram.A01 = (InstagramSSOUserInfo) C18O.A07(parcel, InstagramSSOUserInfo.class);
                        accountLoginSegueSSOInstagram.A06 = C18O.A1T(parcel.readInt());
                        audioAttachmentData = accountLoginSegueSSOInstagram;
                        break;
                    case 9:
                        AccountLoginSegueRegSoftMatch accountLoginSegueRegSoftMatch = new AccountLoginSegueRegSoftMatch(parcel);
                        accountLoginSegueRegSoftMatch.A03 = parcel.readString();
                        accountLoginSegueRegSoftMatch.A05 = parcel.readString();
                        accountLoginSegueRegSoftMatch.A06 = parcel.readString();
                        ((AccountLoginSegueRegBaseData) accountLoginSegueRegSoftMatch).A01 = parcel.readString();
                        accountLoginSegueRegSoftMatch.A04 = parcel.readString();
                        accountLoginSegueRegSoftMatch.A07 = parcel.readString();
                        accountLoginSegueRegSoftMatch.A08 = parcel.readString();
                        ((AccountLoginSegueRegBaseData) accountLoginSegueRegSoftMatch).A02 = parcel.readString();
                        accountLoginSegueRegSoftMatch.A0C = C18P.A1S(parcel);
                        ((AccountLoginSegueRegBaseData) accountLoginSegueRegSoftMatch).A00 = (AccountLoginSegueBase) C18O.A07(parcel, AccountLoginSegueBase.class);
                        accountLoginSegueRegSoftMatch.A0A = C18O.A0p(parcel, EnumC46585MGs.class);
                        accountLoginSegueRegSoftMatch.A0B = C18O.A0p(parcel, ApiErrorResult.class);
                        accountLoginSegueRegSoftMatch.A09 = C18O.A0p(parcel, RecoveredAccount.class);
                        accountLoginSegueRegSoftMatch.A00 = parcel.readInt();
                        audioAttachmentData = accountLoginSegueRegSoftMatch;
                        break;
                    case 10:
                        AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin = new AccountLoginSegueRegSoftMatchLogin(parcel);
                        accountLoginSegueRegSoftMatchLogin.A08 = "";
                        accountLoginSegueRegSoftMatchLogin.A09 = "";
                        accountLoginSegueRegSoftMatchLogin.A0A = "";
                        accountLoginSegueRegSoftMatchLogin.A07 = parcel.readString();
                        accountLoginSegueRegSoftMatchLogin.A08 = parcel.readString();
                        accountLoginSegueRegSoftMatchLogin.A09 = parcel.readString();
                        accountLoginSegueRegSoftMatchLogin.A0A = parcel.readString();
                        accountLoginSegueRegSoftMatchLogin.A0B = AnonymousClass001.A1N(parcel.readInt());
                        accountLoginSegueRegSoftMatchLogin.A01 = (RecoveredAccount) C18O.A07(parcel, RecoveredAccount.class);
                        accountLoginSegueRegSoftMatchLogin.A00 = (LoginErrorData) C18O.A07(parcel, LoginErrorData.class);
                        accountLoginSegueRegSoftMatchLogin.A05 = parcel.readString();
                        accountLoginSegueRegSoftMatchLogin.A04 = parcel.readString();
                        accountLoginSegueRegSoftMatchLogin.A0C = parcel.readInt() != 0;
                        accountLoginSegueRegSoftMatchLogin.A06 = parcel.readString();
                        audioAttachmentData = accountLoginSegueRegSoftMatchLogin;
                        break;
                    case 12:
                        AccountLoginSegueSilent accountLoginSegueSilent = new AccountLoginSegueSilent(parcel);
                        accountLoginSegueSilent.A00 = "";
                        accountLoginSegueSilent.A01 = "";
                        accountLoginSegueSilent.A00 = parcel.readString();
                        accountLoginSegueSilent.A01 = parcel.readString();
                        accountLoginSegueSilent.A02 = (HashSet) parcel.readSerializable();
                        audioAttachmentData = accountLoginSegueSilent;
                        break;
                    case 13:
                        AccountLoginSegueTwoFacAuth accountLoginSegueTwoFacAuth = new AccountLoginSegueTwoFacAuth(parcel);
                        accountLoginSegueTwoFacAuth.A03 = parcel.readString();
                        accountLoginSegueTwoFacAuth.A04 = parcel.readString();
                        accountLoginSegueTwoFacAuth.A07 = parcel.readString();
                        accountLoginSegueTwoFacAuth.A00 = (LoginErrorData) C18O.A07(parcel, LoginErrorData.class);
                        accountLoginSegueTwoFacAuth.A05 = parcel.readString();
                        accountLoginSegueTwoFacAuth.A06 = parcel.readString();
                        if (parcel.dataAvail() > 0) {
                            boolean z = parcel.readInt() == 1;
                            accountLoginSegueTwoFacAuth.A08 = z;
                            audioAttachmentData = accountLoginSegueTwoFacAuth;
                            break;
                        }
                    case 14:
                        audioAttachmentData = new AccountLoginSegueLogout(parcel);
                        break;
                    case 15:
                        AccountLoginSegueSplash accountLoginSegueSplash = new AccountLoginSegueSplash(parcel);
                        accountLoginSegueSplash.A00 = null;
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        accountLoginSegueSplash.A0A = arrayListA0t2;
                        accountLoginSegueSplash.A0B = AnonymousClass001.A0t();
                        accountLoginSegueSplash.A06 = "";
                        accountLoginSegueSplash.A02 = (InstagramSSOUserInfo) C18O.A07(parcel, InstagramSSOUserInfo.class);
                        parcel.readTypedList(arrayListA0t2, FirstPartySsoSessionInfo.CREATOR);
                        ((AccountLoginSegueBase) accountLoginSegueSplash).A00 = true;
                        accountLoginSegueNewSSOInstagram = accountLoginSegueSplash;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        audioAttachmentData = accountLoginSegueNewSSOInstagram;
                        break;
                    case 16:
                        audioAttachmentData = new AccountLoginSegueTOSAcceptance(parcel);
                        break;
                    case 17:
                        AccountLoginSegueCheckpoint accountLoginSegueCheckpoint = new AccountLoginSegueCheckpoint(parcel);
                        accountLoginSegueCheckpoint.A02 = "";
                        String string = parcel.readString();
                        accountLoginSegueCheckpoint.A02 = string != null ? string : "";
                        accountLoginSegueCheckpoint.A01 = string;
                        audioAttachmentData = accountLoginSegueCheckpoint;
                        break;
                    case 18:
                        AccountLoginSegueRecAccountSearch accountLoginSegueRecAccountSearch = new AccountLoginSegueRecAccountSearch(parcel);
                        accountLoginSegueRecAccountSearch.A00 = AnonymousClass001.A0t();
                        audioAttachmentData = accountLoginSegueRecAccountSearch;
                        break;
                    case 19:
                        AccountLoginSegueRecAccountSelection accountLoginSegueRecAccountSelection = new AccountLoginSegueRecAccountSelection(parcel);
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        accountLoginSegueRecAccountSelection.A00 = arrayListA0t3;
                        parcel.readList(arrayListA0t3, AccountCandidateModel.class.getClassLoader());
                        accountLoginSegueNewSSOInstagram = accountLoginSegueRecAccountSelection;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        audioAttachmentData = accountLoginSegueNewSSOInstagram;
                        break;
                    case 20:
                        audioAttachmentData = new AccountLoginSegueRecMethodSelection(parcel);
                        break;
                    case 21:
                        audioAttachmentData = new AccountLoginSegueRecPin(parcel);
                        break;
                    case 22:
                        audioAttachmentData = new AccountLoginSegueRecSecurity(parcel);
                        break;
                    case 23:
                        audioAttachmentData = new AccountLoginSegueRecPassword(parcel);
                        break;
                    case 24:
                        audioAttachmentData = new AccountLoginSegueRecSmartAuthPin(parcel);
                        break;
                    case 25:
                        AccountLoginSegueAutoIdentificationOauthContinueAs accountLoginSegueAutoIdentificationOauthContinueAs = new AccountLoginSegueAutoIdentificationOauthContinueAs(parcel);
                        accountLoginSegueAutoIdentificationOauthContinueAs.A01 = (AccountCandidateModel) C18O.A07(parcel, AccountCandidateModel.class);
                        accountLoginSegueAutoIdentificationOauthContinueAs.A08 = parcel.readString();
                        accountLoginSegueAutoIdentificationOauthContinueAs.A03 = MHA.valueOf(parcel.readString());
                        accountLoginSegueAutoIdentificationOauthContinueAs.A00 = parcel.readInt();
                        accountLoginSegueNewSSOInstagram = accountLoginSegueAutoIdentificationOauthContinueAs;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        audioAttachmentData = accountLoginSegueNewSSOInstagram;
                        break;
                    case 27:
                        AccountLoginSegueNewSSOInstagram accountLoginSegueNewSSOInstagram2 = new AccountLoginSegueNewSSOInstagram(parcel);
                        Parcelable parcelableA07 = C18O.A07(parcel, AccountCandidateModel.class);
                        AnonymousClass066.A00(parcelableA07);
                        accountLoginSegueNewSSOInstagram2.A01 = (LinkedFbUserFromIgSessionInfo) parcelableA07;
                        String string2 = parcel.readString();
                        AnonymousClass066.A00(string2);
                        accountLoginSegueNewSSOInstagram2.A02 = string2;
                        accountLoginSegueNewSSOInstagram = accountLoginSegueNewSSOInstagram2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        audioAttachmentData = accountLoginSegueNewSSOInstagram;
                        break;
                    case 28:
                        AccountLoginSegueSmartlock accountLoginSegueSmartlock = new AccountLoginSegueSmartlock(parcel);
                        Parcelable parcelableA072 = C18O.A07(parcel, AuthCredentialCheckResult.class);
                        AnonymousClass066.A00(parcelableA072);
                        accountLoginSegueSmartlock.A01 = (AuthCredentialCheckResult) parcelableA072;
                        String string3 = parcel.readString();
                        AnonymousClass066.A00(string3);
                        accountLoginSegueSmartlock.A04 = string3;
                        String string4 = parcel.readString();
                        AnonymousClass066.A00(string4);
                        accountLoginSegueSmartlock.A07 = string4;
                        audioAttachmentData = accountLoginSegueSmartlock;
                        break;
                    case 29:
                        AccountLoginSegueSSO accountLoginSegueSSO = new AccountLoginSegueSSO(parcel);
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        accountLoginSegueSSO.A06 = arrayListA0t4;
                        parcel.readTypedList(arrayListA0t4, SSOAccountModel.CREATOR);
                        accountLoginSegueNewSSOInstagram = accountLoginSegueSSO;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        audioAttachmentData = accountLoginSegueNewSSOInstagram;
                        break;
                    case 32:
                        AccountLoginSegueClearCheckpoint accountLoginSegueClearCheckpoint = new AccountLoginSegueClearCheckpoint(parcel);
                        String string5 = parcel.readString();
                        if (string5 == null) {
                            string5 = "";
                        }
                        accountLoginSegueClearCheckpoint.A01 = string5;
                        String string6 = parcel.readString();
                        accountLoginSegueClearCheckpoint.A00 = string6 != null ? string6 : "";
                        audioAttachmentData = accountLoginSegueClearCheckpoint;
                        break;
                    case 34:
                        AccountLoginSegueFbAccessTokenFromPlugin accountLoginSegueFbAccessTokenFromPlugin = new AccountLoginSegueFbAccessTokenFromPlugin(parcel);
                        accountLoginSegueFbAccessTokenFromPlugin.A01 = parcel.readString();
                        audioAttachmentData = accountLoginSegueFbAccessTokenFromPlugin;
                        break;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                SSOAccountModel sSOAccountModel = new SSOAccountModel();
                sSOAccountModel.A06 = parcel.readString();
                sSOAccountModel.A03 = parcel.readString();
                sSOAccountModel.A04 = parcel.readString();
                sSOAccountModel.A08 = AnonymousClass001.A1P(parcel.readByte(), 1);
                sSOAccountModel.A07 = parcel.readByte() == 1;
                sSOAccountModel.A00 = parcel.readInt();
                sSOAccountModel.A05 = parcel.readString();
                audioAttachmentData = sSOAccountModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string7 = parcel.readString();
                PushProperty pushProperty = (PushProperty) C18O.A07(parcel, PushToSessionNotification.class);
                EnumC83273tb enumC83273tbValueOf = EnumC83273tb.valueOf(parcel.readString());
                AbstractC165637oT.A1P(strA15, string7, enumC83273tbValueOf);
                PushToSessionNotification pushToSessionNotification = new PushToSessionNotification(enumC83273tbValueOf, pushProperty);
                pushToSessionNotification.A02 = strA15;
                pushToSessionNotification.A03 = string7;
                pushToSessionNotification.A01 = pushProperty;
                pushToSessionNotification.A00 = enumC83273tbValueOf;
                pageInfo = pushToSessionNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                C24750yX.A0G(parcel, 0);
                GetUnseenCountsNotificationResult getUnseenCountsNotificationResult = new GetUnseenCountsNotificationResult();
                getUnseenCountsNotificationResult.A02 = parcel.readString();
                getUnseenCountsNotificationResult.A01 = parcel.readString();
                getUnseenCountsNotificationResult.A00 = parcel.readInt();
                pageInfo = getUnseenCountsNotificationResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                C24750yX.A0G(parcel, 0);
                SwitchAccountFetchResult switchAccountFetchResult = new SwitchAccountFetchResult();
                switchAccountFetchResult.A00 = parcel.readInt();
                switchAccountFetchResult.A01 = C18O.A0p(parcel, GetUnseenCountsNotificationResult.class);
                pageInfo = switchAccountFetchResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                MessengerAFSCancelationIncompleteNotification messengerAFSCancelationIncompleteNotification = new MessengerAFSCancelationIncompleteNotification(parcel);
                messengerAFSCancelationIncompleteNotification.A00 = ECI.A0M(parcel);
                messengerAFSCancelationIncompleteNotification.A02 = parcel.readString();
                messengerAFSCancelationIncompleteNotification.A01 = parcel.readString();
                messengerAFSCancelationIncompleteNotification.A03 = parcel.readString();
                parcel.readInt();
                parcelable = messengerAFSCancelationIncompleteNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                audioAttachmentData = new AiBotPickerEntryPointResolver(ECI.A01(parcel) == 0 ? null : C2ON.valueOf(parcel.readString()), parcel.readInt() != 0 ? CKX.valueOf(parcel.readString()) : null);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                C24750yX.A0G(parcel, 0);
                audioAttachmentData = new AiThreadIdentifier((ThreadKey) C18O.A07(parcel, AiThreadIdentifier.class), ECJ.A0b(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                audioAttachmentData = new MetaAiDigestAction(AbstractC165627oS.A15(parcel), parcel.createStringArrayList(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                String strA152 = AbstractC165627oS.A15(parcel);
                MetaAiDigestBackgroundMedia metaAiDigestBackgroundMedia = new MetaAiDigestBackgroundMedia();
                metaAiDigestBackgroundMedia.A00 = strA152;
                pageInfo = metaAiDigestBackgroundMedia;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                String strA153 = AbstractC165627oS.A15(parcel);
                MetaAiDigestMedia metaAiDigestMedia = (MetaAiDigestMedia) MetaAiDigestMedia.CREATOR.createFromParcel(parcel);
                C18P.A1I(strA153, metaAiDigestMedia);
                MetaAiDigestContentRow metaAiDigestContentRow = new MetaAiDigestContentRow();
                metaAiDigestContentRow.A01 = strA153;
                metaAiDigestContentRow.A00 = metaAiDigestMedia;
                pageInfo = metaAiDigestContentRow;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                String strA154 = AbstractC165627oS.A15(parcel);
                String string8 = parcel.readString();
                C18P.A1I(strA154, string8);
                MetaAiDigestFacepileItem metaAiDigestFacepileItem = new MetaAiDigestFacepileItem();
                metaAiDigestFacepileItem.A00 = strA154;
                metaAiDigestFacepileItem.A01 = string8;
                pageInfo = metaAiDigestFacepileItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                MetaAiDigestBackgroundMedia metaAiDigestBackgroundMedia2 = (MetaAiDigestBackgroundMedia) (ECI.A01(parcel) == 0 ? null : MetaAiDigestBackgroundMedia.CREATOR.createFromParcel(parcel));
                int i13 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i13);
                int iA029 = 0;
                int iA0210 = 0;
                while (iA0210 != i13) {
                    iA0210 = ECI.A02(parcel, MetaAiDigestMedia.CREATOR, arrayListA0u9, iA0210);
                }
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                int i14 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i14);
                int iA0211 = 0;
                while (iA0211 != i14) {
                    iA0211 = ECI.A02(parcel, MetaAiDigestContentRow.CREATOR, arrayListA0u10, iA0211);
                }
                int i15 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i15);
                int iA0212 = 0;
                while (iA0212 != i15) {
                    iA0212 = ECI.A02(parcel, MetaAiDigestSuggestedAction.CREATOR, arrayListA0u11, iA0212);
                }
                String string11 = parcel.readString();
                if (string11.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                    num2 = C0RG.A00;
                } else if (string11.equals("SUMMARY")) {
                    num2 = C0RG.A01;
                } else if (string11.equals("POST")) {
                    num2 = C0RG.A0C;
                } else {
                    if (!string11.equals("TRENDING")) {
                        throw AnonymousClass001.A0L(string11);
                    }
                    num2 = C0RG.A0N;
                }
                MetaAiDigestAction metaAiDigestAction = (MetaAiDigestAction) MetaAiDigestAction.CREATOR.createFromParcel(parcel);
                int i16 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i16);
                while (iA029 != i16) {
                    iA029 = ECI.A02(parcel, MetaAiDigestFacepileItem.CREATOR, arrayListA0u12, iA029);
                }
                String string12 = parcel.readString();
                C24750yX.A0G(string9, 3);
                AbstractC22361AkM.A0z(4, string10, num2, metaAiDigestAction);
                C24750yX.A0G(string12, 10);
                MetaAiDigestItem metaAiDigestItem = new MetaAiDigestItem();
                metaAiDigestItem.A01 = metaAiDigestBackgroundMedia2;
                metaAiDigestItem.A08 = arrayListA0u9;
                metaAiDigestItem.A05 = string9;
                metaAiDigestItem.A04 = string10;
                metaAiDigestItem.A06 = arrayListA0u10;
                metaAiDigestItem.A09 = arrayListA0u11;
                metaAiDigestItem.A02 = num2;
                metaAiDigestItem.A00 = metaAiDigestAction;
                metaAiDigestItem.A07 = arrayListA0u12;
                metaAiDigestItem.A03 = string12;
                pageInfo = metaAiDigestItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                String strA155 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA155, 1);
                MetaAiDigestMedia metaAiDigestMedia2 = new MetaAiDigestMedia();
                metaAiDigestMedia2.A00 = strA155;
                pageInfo = metaAiDigestMedia2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                String strA156 = AbstractC165627oS.A15(parcel);
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                C18Q.A0W(strA156, string13, string14);
                MetaAiDigestSuggestedAction metaAiDigestSuggestedAction = new MetaAiDigestSuggestedAction();
                metaAiDigestSuggestedAction.A00 = strA156;
                metaAiDigestSuggestedAction.A01 = string13;
                metaAiDigestSuggestedAction.A02 = string14;
                pageInfo = metaAiDigestSuggestedAction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                String strA157 = AbstractC165627oS.A15(parcel);
                String string15 = parcel.readString();
                PushProperty pushProperty2 = (PushProperty) C18O.A07(parcel, MessengerAiAgentsUserOffWaitlistNotification.class);
                boolean zA1S = C18P.A1S(parcel);
                C18P.A1I(strA157, string15);
                MessengerAiAgentsUserOffWaitlistNotification messengerAiAgentsUserOffWaitlistNotification = new MessengerAiAgentsUserOffWaitlistNotification(EnumC83273tb.A1r, pushProperty2);
                messengerAiAgentsUserOffWaitlistNotification.A02 = strA157;
                messengerAiAgentsUserOffWaitlistNotification.A01 = string15;
                messengerAiAgentsUserOffWaitlistNotification.A00 = pushProperty2;
                messengerAiAgentsUserOffWaitlistNotification.A03 = zA1S;
                pageInfo = messengerAiAgentsUserOffWaitlistNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                String strA158 = AbstractC165627oS.A15(parcel);
                String string16 = parcel.readString();
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, MessengerRichResponseNotification.class);
                PushProperty pushProperty3 = (PushProperty) C18O.A07(parcel, MessengerRichResponseNotification.class);
                int i17 = parcel.readInt();
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    linkedHashMapA0s.put(parcel.readString(), parcel.readString());
                }
                boolean zA1S2 = C18P.A1S(parcel);
                C18P.A1I(strA158, string16);
                MessengerRichResponseNotification messengerRichResponseNotification = new MessengerRichResponseNotification(EnumC83273tb.A3E, pushProperty3);
                messengerRichResponseNotification.A03 = strA158;
                messengerRichResponseNotification.A02 = string16;
                messengerRichResponseNotification.A00 = threadKey;
                messengerRichResponseNotification.A01 = pushProperty3;
                messengerRichResponseNotification.A04 = linkedHashMapA0s;
                messengerRichResponseNotification.A05 = zA1S2;
                pageInfo = messengerRichResponseNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24750yX.A0G(parcel, 0);
                long j = parcel.readLong();
                long j2 = parcel.readLong();
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                boolean zA1S3 = C18P.A1S(parcel);
                int i19 = parcel.readInt();
                AbstractC22361AkM.A0y(3, string17, string18, string19);
                AiPageCustomCommand aiPageCustomCommand = new AiPageCustomCommand();
                aiPageCustomCommand.A02 = j;
                aiPageCustomCommand.A01 = j2;
                aiPageCustomCommand.A04 = string17;
                aiPageCustomCommand.A03 = string18;
                aiPageCustomCommand.A05 = string19;
                aiPageCustomCommand.A06 = zA1S3;
                aiPageCustomCommand.A00 = i19;
                pageInfo = aiPageCustomCommand;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24750yX.A0G(parcel, 0);
                NavigationLogs navigationLogs = new NavigationLogs();
                navigationLogs.A00 = (ImmutableMap) parcel.readSerializable();
                pageInfo = navigationLogs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                audioAttachmentData = new AudioAttachmentData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                OtherAttachmentData otherAttachmentData = new OtherAttachmentData();
                String string20 = parcel.readString();
                Preconditions.checkNotNull(string20);
                otherAttachmentData.A02 = string20;
                String string21 = parcel.readString();
                Preconditions.checkNotNull(string21);
                otherAttachmentData.A06 = string21;
                otherAttachmentData.A01 = (MediaResource) C18O.A07(parcel, MediaResource.class);
                String string22 = parcel.readString();
                Preconditions.checkNotNull(string22);
                otherAttachmentData.A05 = string22;
                otherAttachmentData.A04 = parcel.readString();
                otherAttachmentData.A00 = parcel.readInt();
                otherAttachmentData.A03 = parcel.readString();
                parcelable = otherAttachmentData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                int iA015 = ECI.A01(parcel);
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(iA015);
                int iA016 = 0;
                while (iA016 != iA015) {
                    iA016 = C18O.A01(parcel, ImageAttachmentDataList.class.getClassLoader(), arrayListA0u13, iA016);
                }
                audioAttachmentData = new ImageAttachmentDataList(arrayListA0u13);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                InstructionsVoiceClipParams instructionsVoiceClipParams = new InstructionsVoiceClipParams();
                instructionsVoiceClipParams.A00 = ECI.A03(parcel, instructionsVoiceClipParams);
                parcelable = instructionsVoiceClipParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                ECH.A1B(parcel);
                audioAttachmentData = DisclaimerTriggerSource.DxmaTap.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                String strA159 = AbstractC165627oS.A15(parcel);
                DisclaimerTriggerSource.StickerReceive stickerReceive = new DisclaimerTriggerSource.StickerReceive();
                stickerReceive.A00 = strA159;
                pageInfo = stickerReceive;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                ECH.A1B(parcel);
                audioAttachmentData = DisclaimerTriggerSource.StickerSend.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                ECH.A1B(parcel);
                audioAttachmentData = DisclaimerTriggerSource.StickerTrayOpen.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                AdManageBlockingParam adManageBlockingParam = new AdManageBlockingParam();
                adManageBlockingParam.A05 = parcel.readString();
                adManageBlockingParam.A03 = parcel.readString();
                adManageBlockingParam.A06 = parcel.readString();
                adManageBlockingParam.A02 = parcel.readString();
                adManageBlockingParam.A01 = parcel.readString();
                adManageBlockingParam.A04 = parcel.readString();
                adManageBlockingParam.A07 = C18P.A1S(parcel);
                adManageBlockingParam.A00 = ECI.A0M(parcel);
                parcelable = adManageBlockingParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                BlockedPerson blockedPerson = new BlockedPerson();
                blockedPerson.mFbid = parcel.readString();
                blockedPerson.mName = parcel.readString();
                blockedPerson.mBlockedType = FKE.valueOf(parcel.readString());
                blockedPerson.mBlockedDate = parcel.readString();
                blockedPerson.mUserName = parcel.readString();
                parcelable = blockedPerson;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                BlockUnblockParams blockUnblockParams = new BlockUnblockParams();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(blockUnblockParams);
                blockUnblockParams.A01 = parcel.readString();
                blockUnblockParams.A02 = parcel.readString();
                blockUnblockParams.A03 = ECJ.A0h(parcel);
                blockUnblockParams.A00 = (UserKey) parcel.readParcelable(classLoaderA0Q9);
                parcelable = blockUnblockParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                MessengerAdsContextExtensionInputParams messengerAdsContextExtensionInputParams = new MessengerAdsContextExtensionInputParams();
                messengerAdsContextExtensionInputParams.A00 = ECI.A0M(parcel);
                messengerAdsContextExtensionInputParams.A01 = parcel.readString();
                parcelable = messengerAdsContextExtensionInputParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                WhatsAppNumberSharingTopSheetOpenParams whatsAppNumberSharingTopSheetOpenParams = new WhatsAppNumberSharingTopSheetOpenParams();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(whatsAppNumberSharingTopSheetOpenParams);
                if (parcel.readInt() == 0) {
                    whatsAppNumberSharingTopSheetOpenParams.A02 = null;
                } else {
                    whatsAppNumberSharingTopSheetOpenParams.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    whatsAppNumberSharingTopSheetOpenParams.A00 = null;
                } else {
                    whatsAppNumberSharingTopSheetOpenParams.A00 = (Uri) parcel.readParcelable(classLoaderA0Q10);
                }
                if (parcel.readInt() == 0) {
                    whatsAppNumberSharingTopSheetOpenParams.A03 = null;
                } else {
                    whatsAppNumberSharingTopSheetOpenParams.A03 = parcel.readString();
                }
                whatsAppNumberSharingTopSheetOpenParams.A01 = parcel.readInt() != 0 ? (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel) : null;
                whatsAppNumberSharingTopSheetOpenParams.A04 = C18P.A0j(parcel);
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i20 = parcel.readInt();
                int iA0213 = 0;
                while (iA0213 < i20) {
                    iA0213 = C18O.A02(parcel, hashSetA0x5, iA0213);
                }
                whatsAppNumberSharingTopSheetOpenParams.A05 = Collections.unmodifiableSet(hashSetA0x5);
                parcelable = whatsAppNumberSharingTopSheetOpenParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                AiAgentTakeOverBottomSheetDialogModel aiAgentTakeOverBottomSheetDialogModel = new AiAgentTakeOverBottomSheetDialogModel();
                aiAgentTakeOverBottomSheetDialogModel.A00 = ECI.A0x(parcel, aiAgentTakeOverBottomSheetDialogModel);
                aiAgentTakeOverBottomSheetDialogModel.A01 = parcel.readString();
                aiAgentTakeOverBottomSheetDialogModel.A02 = parcel.readString();
                parcelable = aiAgentTakeOverBottomSheetDialogModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                C24750yX.A0G(parcel, 0);
                LogoImage logoImage = new LogoImage();
                logoImage.A02 = (Uri) C18O.A07(parcel, Uri.class);
                logoImage.A01 = parcel.readInt();
                logoImage.A00 = parcel.readInt();
                pageInfo = logoImage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                C24750yX.A0G(parcel, 0);
                PlatformGenericAttachment platformGenericAttachment = new PlatformGenericAttachment();
                platformGenericAttachment.A04 = String.valueOf(parcel.readString());
                platformGenericAttachment.A05 = parcel.readString();
                platformGenericAttachment.A00 = (LogoImage) C18O.A07(parcel, LogoImage.class);
                Collection collectionA0p = C18O.A0p(parcel, CallToAction.class);
                if (!(collectionA0p instanceof List) || collectionA0p == null) {
                    collectionA0p = C17700kr.A00;
                }
                platformGenericAttachment.A02 = ImmutableList.copyOf(collectionA0p);
                Parcelable parcelableA073 = C18O.A07(parcel, PlatformGenericAttachmentItem.class);
                C24750yX.A0F(parcelableA073);
                platformGenericAttachment.A01 = (PlatformGenericAttachmentItem) parcelableA073;
                platformGenericAttachment.A03 = parcel.readString();
                pageInfo = platformGenericAttachment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                C24750yX.A0G(parcel, 0);
                PlatformGenericAttachmentItem platformGenericAttachmentItem = new PlatformGenericAttachmentItem();
                platformGenericAttachmentItem.A0A = String.valueOf(parcel.readString());
                platformGenericAttachmentItem.A0G = parcel.readString();
                platformGenericAttachmentItem.A07 = parcel.readString();
                platformGenericAttachmentItem.A03 = (Uri) C18O.A07(parcel, Uri.class);
                platformGenericAttachmentItem.A09 = parcel.readString();
                platformGenericAttachmentItem.A01 = parcel.readInt();
                platformGenericAttachmentItem.A0F = parcel.readString();
                platformGenericAttachmentItem.A0B = parcel.readString();
                platformGenericAttachmentItem.A0C = parcel.readString();
                platformGenericAttachmentItem.A0D = parcel.readString();
                platformGenericAttachmentItem.A0E = parcel.readString();
                platformGenericAttachmentItem.A00 = parcel.readFloat();
                platformGenericAttachmentItem.A05 = (CallToAction) C18O.A07(parcel, CallToAction.class);
                Collection collectionA0p2 = C18O.A0p(parcel, CallToAction.class);
                if (!(collectionA0p2 instanceof List) || collectionA0p2 == null) {
                    collectionA0p2 = C17700kr.A00;
                }
                platformGenericAttachmentItem.A06 = ImmutableList.copyOf(collectionA0p2);
                platformGenericAttachmentItem.A02 = (Uri) C18O.A07(parcel, Uri.class);
                platformGenericAttachmentItem.A08 = parcel.readString();
                platformGenericAttachmentItem.A04 = (EnumC39964Ixl) C51T.A06(parcel, EnumC39964Ixl.class);
                pageInfo = platformGenericAttachmentItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                C24750yX.A0G(parcel, 0);
                PlatformMediaAttachmentItem platformMediaAttachmentItem = new PlatformMediaAttachmentItem();
                platformMediaAttachmentItem.A06 = parcel.readString();
                platformMediaAttachmentItem.A01 = (Uri) C18O.A07(parcel, Uri.class);
                platformMediaAttachmentItem.A00 = parcel.readFloat();
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                parcel.readList(arrayListA0t5, CallToAction.class.getClassLoader());
                platformMediaAttachmentItem.A04 = ImmutableList.copyOf((Collection) arrayListA0t5);
                platformMediaAttachmentItem.A03 = (PlatformMediaAttachmentVideoData) C18O.A07(parcel, PlatformMediaAttachmentVideoData.class);
                platformMediaAttachmentItem.A08 = parcel.readString();
                platformMediaAttachmentItem.A05 = parcel.readString();
                platformMediaAttachmentItem.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                platformMediaAttachmentItem.A09 = ECI.A1Z(parcel);
                platformMediaAttachmentItem.A07 = parcel.readString();
                platformMediaAttachmentItem.A02 = (EnumC39964Ixl) C51T.A06(parcel, EnumC39964Ixl.class);
                pageInfo = platformMediaAttachmentItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                C24750yX.A0G(parcel, 0);
                PlatformMediaAttachmentVideoData platformMediaAttachmentVideoData = new PlatformMediaAttachmentVideoData();
                platformMediaAttachmentVideoData.A07 = parcel.readString();
                platformMediaAttachmentVideoData.A04 = parcel.readString();
                platformMediaAttachmentVideoData.A03 = parcel.readInt();
                platformMediaAttachmentVideoData.A02 = parcel.readDouble();
                platformMediaAttachmentVideoData.A00 = parcel.readDouble();
                platformMediaAttachmentVideoData.A06 = parcel.readString();
                platformMediaAttachmentVideoData.A01 = parcel.readDouble();
                platformMediaAttachmentVideoData.A05 = parcel.readString();
                pageInfo = platformMediaAttachmentVideoData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                C24750yX.A0G(parcel, 0);
                PageIncomingCallNotification pageIncomingCallNotification = new PageIncomingCallNotification(parcel);
                pageIncomingCallNotification.A08 = parcel.readString();
                pageIncomingCallNotification.A07 = parcel.readString();
                pageIncomingCallNotification.A02 = parcel.readString();
                pageIncomingCallNotification.A01 = parcel.readString();
                pageIncomingCallNotification.A03 = parcel.readString();
                pageIncomingCallNotification.A04 = parcel.readString();
                pageIncomingCallNotification.A05 = parcel.readString();
                pageIncomingCallNotification.A06 = parcel.readString();
                pageIncomingCallNotification.A00 = parcel.readInt();
                pageIncomingCallNotification.A09 = C51T.A0L(parcel);
                pageInfo = pageIncomingCallNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                PageMessageNotification pageMessageNotification = new PageMessageNotification(parcel);
                pageMessageNotification.A03 = parcel.readString();
                pageMessageNotification.A0D = parcel.readString();
                pageMessageNotification.A0A = parcel.readString();
                pageMessageNotification.A0C = parcel.readString();
                pageMessageNotification.A0B = parcel.readString();
                pageMessageNotification.A05 = parcel.readString();
                pageMessageNotification.A06 = parcel.readString();
                pageMessageNotification.A07 = parcel.readString();
                pageMessageNotification.A08 = parcel.readString();
                pageMessageNotification.A09 = parcel.readString();
                pageMessageNotification.A02 = parcel.readString();
                pageMessageNotification.A04 = parcel.readString();
                pageMessageNotification.A0E = C51T.A0L(parcel);
                pageMessageNotification.A00 = C51T.A07(parcel);
                pageMessageNotification.A01 = parcel.readInt() == 1 ? C18O.A0a(parcel) : null;
                parcelable = pageMessageNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                PdpInitParams pdpInitParams = new PdpInitParams();
                if (ECI.A03(parcel, pdpInitParams) == 0) {
                    pdpInitParams.A00 = null;
                } else {
                    pdpInitParams.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    pdpInitParams.A01 = null;
                } else {
                    pdpInitParams.A01 = parcel.readString();
                }
                pdpInitParams.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                pdpInitParams.A03 = C18P.A0j(parcel);
                parcelable = pdpInitParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                C24750yX.A0G(parcel, 0);
                AgentItemSuggestion agentItemSuggestion = new AgentItemSuggestion();
                agentItemSuggestion.A02 = C0RG.A03;
                Parcelable parcelableA074 = C18O.A07(parcel, PlatformGenericAttachmentItem.class);
                if (parcelableA074 == null) {
                    throw AnonymousClass001.A0O();
                }
                agentItemSuggestion.A01 = (PlatformGenericAttachmentItem) parcelableA074;
                agentItemSuggestion.A00 = (Uri) C18O.A07(parcel, Uri.class);
                agentItemSuggestion.A05 = parcel.readString();
                agentItemSuggestion.A04 = parcel.readString();
                agentItemSuggestion.A06 = parcel.readString();
                agentItemSuggestion.A03 = parcel.readString();
                pageInfo = agentItemSuggestion;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                C24750yX.A0G(parcel, 0);
                CommerceData commerceData = new CommerceData();
                switch (AbstractC41091Jc0.A00(parcel.readInt()).intValue()) {
                    case 1:
                        cls = Receipt.class;
                        classLoader = cls.getClassLoader();
                        break;
                    case 2:
                        cls = ReceiptCancellation.class;
                        classLoader = cls.getClassLoader();
                        break;
                    case 3:
                    case 9:
                        cls = Shipment.class;
                        classLoader = cls.getClassLoader();
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                        cls = ShipmentTrackingEvent.class;
                        classLoader = cls.getClassLoader();
                        break;
                    case 11:
                        cls = AgentItemSuggestion.class;
                        classLoader = cls.getClassLoader();
                        break;
                    default:
                        classLoader = null;
                        break;
                }
                commerceData.A00 = (CommerceBubbleModel) parcel.readParcelable(classLoader);
                pageInfo = commerceData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                C24750yX.A0G(parcel, 0);
                Receipt receipt = new Receipt();
                receipt.A08 = C0RG.A01;
                String string23 = parcel.readString();
                if (string23 == null) {
                    throw AnonymousClass001.A0O();
                }
                receipt.A0E = string23;
                receipt.A0H = parcel.readString();
                receipt.A0K = parcel.readString();
                receipt.A0I = parcel.readString();
                receipt.A03 = (Uri) C18O.A07(parcel, Uri.class);
                receipt.A02 = (Uri) C18O.A07(parcel, Uri.class);
                receipt.A05 = (RetailAddress) C18O.A07(parcel, RetailAddress.class);
                receipt.A0L = parcel.readString();
                receipt.A0C = parcel.readString();
                receipt.A0D = parcel.readString();
                Collection collectionA0p3 = C18O.A0p(parcel, RetailAdjustment.class);
                if (!(collectionA0p3 instanceof List) || collectionA0p3 == null) {
                    collectionA0p3 = C17700kr.A00;
                }
                receipt.A07 = ImmutableList.copyOf(collectionA0p3);
                receipt.A0A = parcel.readString();
                receipt.A0B = parcel.readString();
                receipt.A04 = (LogoImage) C18O.A07(parcel, LogoImage.class);
                receipt.A0G = parcel.readString();
                receipt.A01 = parcel.readInt();
                receipt.A00 = parcel.readInt();
                Collection collectionA0p4 = C18O.A0p(parcel, PlatformGenericAttachmentItem.class);
                if (!(collectionA0p4 instanceof List) || collectionA0p4 == null) {
                    collectionA0p4 = C17700kr.A00;
                }
                receipt.A06 = ImmutableList.copyOf(collectionA0p4);
                receipt.A0J = parcel.readString();
                receipt.A09 = parcel.readString();
                receipt.A0M = AbstractC93754aD.A1V(parcel);
                receipt.A0F = parcel.readString();
                pageInfo = receipt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                C24750yX.A0G(parcel, 0);
                ReceiptCancellation receiptCancellation = new ReceiptCancellation();
                receiptCancellation.A03 = C0RG.A0C;
                String string24 = parcel.readString();
                if (string24 == null) {
                    throw AnonymousClass001.A0O();
                }
                receiptCancellation.A04 = string24;
                receiptCancellation.A01 = (Receipt) C18O.A07(parcel, Receipt.class);
                receiptCancellation.A00 = parcel.readInt();
                Collection collectionA0p5 = C18O.A0p(parcel, PlatformGenericAttachmentItem.class);
                if (!(collectionA0p5 instanceof List) || collectionA0p5 == null) {
                    collectionA0p5 = C17700kr.A00;
                }
                receiptCancellation.A02 = ImmutableList.copyOf(collectionA0p5);
                pageInfo = receiptCancellation;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                C24750yX.A0G(parcel, 0);
                RetailAddress retailAddress = new RetailAddress();
                retailAddress.A06 = parcel.readString();
                retailAddress.A07 = parcel.readString();
                retailAddress.A02 = parcel.readString();
                retailAddress.A05 = parcel.readString();
                retailAddress.A04 = parcel.readString();
                retailAddress.A03 = parcel.readString();
                retailAddress.A08 = parcel.readString();
                retailAddress.A00 = parcel.readDouble();
                retailAddress.A01 = parcel.readDouble();
                pageInfo = retailAddress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                C24750yX.A0G(parcel, 0);
                RetailAdjustment retailAdjustment = new RetailAdjustment();
                retailAdjustment.A01 = parcel.readString();
                retailAdjustment.A00 = parcel.readString();
                pageInfo = retailAdjustment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                C24750yX.A0G(parcel, 0);
                RetailCarrier retailCarrier = new RetailCarrier();
                String string25 = parcel.readString();
                if (string25 == null) {
                    throw AnonymousClass001.A0O();
                }
                retailCarrier.A03 = string25;
                retailCarrier.A01 = (LogoImage) C18O.A07(parcel, LogoImage.class);
                retailCarrier.A00 = (Uri) C18O.A07(parcel, Uri.class);
                retailCarrier.A02 = parcel.readString();
                pageInfo = retailCarrier;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                C24750yX.A0G(parcel, 0);
                Shipment shipment = new Shipment();
                shipment.A0A = C0RG.A0N;
                String string26 = parcel.readString();
                if (string26 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                shipment.A0E = string26;
                shipment.A0F = parcel.readString();
                String string27 = parcel.readString();
                if (string27 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                shipment.A0H = string27;
                Parcelable parcelableA075 = C18O.A07(parcel, RetailCarrier.class);
                if (parcelableA075 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                shipment.A07 = (RetailCarrier) parcelableA075;
                shipment.A03 = (Uri) C18O.A07(parcel, Uri.class);
                shipment.A02 = parcel.readLong();
                shipment.A0D = parcel.readString();
                shipment.A06 = (RetailAddress) C18O.A07(parcel, RetailAddress.class);
                shipment.A05 = (RetailAddress) C18O.A07(parcel, RetailAddress.class);
                shipment.A01 = parcel.readLong();
                shipment.A0C = parcel.readString();
                shipment.A00 = parcel.readLong();
                shipment.A0B = parcel.readString();
                String string28 = parcel.readString();
                if (string28 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                shipment.A0G = string28;
                shipment.A04 = (LogoImage) C18O.A07(parcel, LogoImage.class);
                Collection collectionA0p6 = C18O.A0p(parcel, PlatformGenericAttachmentItem.class);
                if (!(collectionA0p6 instanceof List) || collectionA0p6 == null) {
                    collectionA0p6 = C17700kr.A00;
                }
                shipment.A08 = ImmutableList.copyOf(collectionA0p6);
                Collection collectionA0p7 = C18O.A0p(parcel, ShipmentTrackingEvent.class);
                if (!(collectionA0p7 instanceof List) || collectionA0p7 == null) {
                    collectionA0p7 = C17700kr.A00;
                }
                shipment.A09 = ImmutableList.copyOf(collectionA0p7);
                pageInfo = shipment;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                C24750yX.A0G(parcel, 0);
                ShipmentTrackingEvent shipmentTrackingEvent = new ShipmentTrackingEvent();
                shipmentTrackingEvent.A03 = AbstractC41091Jc0.A00(parcel.readInt());
                String string29 = parcel.readString();
                if (string29 == null) {
                    throw AnonymousClass001.A0O();
                }
                shipmentTrackingEvent.A06 = string29;
                shipmentTrackingEvent.A04 = parcel.readString();
                shipmentTrackingEvent.A00 = parcel.readLong();
                shipmentTrackingEvent.A05 = parcel.readString();
                shipmentTrackingEvent.A01 = (RetailAddress) C18O.A07(parcel, RetailAddress.class);
                shipmentTrackingEvent.A02 = (Shipment) C18O.A07(parcel, Shipment.class);
                pageInfo = shipmentTrackingEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                C24750yX.A0G(parcel, 0);
                CallToActionContextParams callToActionContextParams = new CallToActionContextParams();
                callToActionContextParams.A06 = ECI.A0M(parcel);
                callToActionContextParams.A07 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
                callToActionContextParams.A05 = (Message) C18O.A07(parcel, Message.class);
                callToActionContextParams.A00 = parcel.readBundle();
                callToActionContextParams.A08 = (NavigationTrigger) C18O.A07(parcel, NavigationTrigger.class);
                callToActionContextParams.A0E = parcel.readString();
                callToActionContextParams.A0F = parcel.readString();
                callToActionContextParams.A0D = parcel.readString();
                String string30 = parcel.readString();
                EnumC32459FLb enumC32459FLb = null;
                callToActionContextParams.A09 = (string30 == null || string30.length() == 0) ? null : EnumC28021Bz.valueOf(string30);
                String string31 = parcel.readString();
                if (string31 != null && string31.length() != 0) {
                    EnumC32459FLb[] enumC32459FLbArrValues = EnumC32459FLb.values();
                    int length = enumC32459FLbArrValues.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 >= length) {
                            enumC32459FLb = EnumC32459FLb.A0W;
                        } else {
                            enumC32459FLb = enumC32459FLbArrValues[i21];
                            String str = enumC32459FLb.dbValue;
                            if (str == null || !str.equalsIgnoreCase(string31)) {
                                i21++;
                            }
                        }
                    }
                }
                callToActionContextParams.A03 = enumC32459FLb;
                callToActionContextParams.A0A = (MessengerWebViewParams) C18O.A07(parcel, MessengerWebViewParams.class);
                callToActionContextParams.A0B = (ImmutableMap) parcel.readSerializable();
                callToActionContextParams.A0G = AbstractC93754aD.A1V(parcel);
                callToActionContextParams.A0C = parcel.readString();
                pageInfo = callToActionContextParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                C24750yX.A0G(parcel, 0);
                CTACustomerFeedback cTACustomerFeedback = new CTACustomerFeedback();
                cTACustomerFeedback.A00 = parcel.readInt();
                cTACustomerFeedback.A01 = parcel.readInt();
                cTACustomerFeedback.A06 = parcel.readString();
                cTACustomerFeedback.A05 = parcel.readString();
                cTACustomerFeedback.A02 = (CJK) parcel.readSerializable();
                cTACustomerFeedback.A03 = (CustomerFeedbackPageData) C18O.A07(parcel, CustomerFeedbackPageData.class);
                cTACustomerFeedback.A04 = (CustomerFeedbackPrivacy) C18O.A07(parcel, CustomerFeedbackPrivacy.class);
                pageInfo = cTACustomerFeedback;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                C24750yX.A0G(parcel, 0);
                CTAInformationIdentify cTAInformationIdentify = new CTAInformationIdentify();
                cTAInformationIdentify.A05 = parcel.readString();
                cTAInformationIdentify.A03 = parcel.readString();
                cTAInformationIdentify.A04 = parcel.readString();
                cTAInformationIdentify.A02 = parcel.readString();
                cTAInformationIdentify.A01 = parcel.readString();
                cTAInformationIdentify.A00 = (PIISinglePage) C18O.A07(parcel, PIISinglePage.class);
                pageInfo = cTAInformationIdentify;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                C24750yX.A0G(parcel, 0);
                CTAPaymentInfo cTAPaymentInfo = new CTAPaymentInfo();
                cTAPaymentInfo.A01 = parcel.readString();
                cTAPaymentInfo.A00 = parcel.readString();
                pageInfo = cTAPaymentInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                C24750yX.A0G(parcel, 0);
                CTAUserConfirmation cTAUserConfirmation = new CTAUserConfirmation();
                cTAUserConfirmation.A02 = parcel.readString();
                cTAUserConfirmation.A01 = parcel.readString();
                cTAUserConfirmation.A03 = parcel.readString();
                cTAUserConfirmation.A00 = parcel.readString();
                pageInfo = cTAUserConfirmation;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                C24750yX.A0G(parcel, 0);
                CustomerFeedbackFollowUpData customerFeedbackFollowUpData = new CustomerFeedbackFollowUpData();
                customerFeedbackFollowUpData.A00 = (CIW) parcel.readSerializable();
                customerFeedbackFollowUpData.A01 = parcel.readString();
                pageInfo = customerFeedbackFollowUpData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                C24750yX.A0G(parcel, 0);
                CustomerFeedbackIndicatorData customerFeedbackIndicatorData = new CustomerFeedbackIndicatorData();
                customerFeedbackIndicatorData.A02 = parcel.readString();
                customerFeedbackIndicatorData.A00 = parcel.readString();
                customerFeedbackIndicatorData.A01 = parcel.readString();
                pageInfo = customerFeedbackIndicatorData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                C24750yX.A0G(parcel, 0);
                CustomerFeedbackPageData customerFeedbackPageData = new CustomerFeedbackPageData();
                customerFeedbackPageData.A03 = parcel.readString();
                customerFeedbackPageData.A02 = (EnumC25964CLk) parcel.readSerializable();
                customerFeedbackPageData.A04 = parcel.readString();
                customerFeedbackPageData.A01 = (CustomerFeedbackIndicatorData) C18O.A07(parcel, CustomerFeedbackIndicatorData.class);
                customerFeedbackPageData.A00 = (CustomerFeedbackFollowUpData) C18O.A07(parcel, CustomerFeedbackFollowUpData.class);
                pageInfo = customerFeedbackPageData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                C24750yX.A0G(parcel, 0);
                CustomerFeedbackPrivacy customerFeedbackPrivacy = new CustomerFeedbackPrivacy();
                customerFeedbackPrivacy.A01 = parcel.readString();
                customerFeedbackPrivacy.A00 = parcel.readString();
                customerFeedbackPrivacy.A02 = parcel.readString();
                pageInfo = customerFeedbackPrivacy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                InboxAdsQuickReply inboxAdsQuickReply = new InboxAdsQuickReply();
                inboxAdsQuickReply.A00 = ECI.A0x(parcel, inboxAdsQuickReply);
                inboxAdsQuickReply.A01 = parcel.readString();
                parcelable = inboxAdsQuickReply;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                InboxAdsVideo inboxAdsVideo = new InboxAdsVideo();
                ClassLoader classLoaderA0Q11 = C18O.A0Q(inboxAdsVideo);
                inboxAdsVideo.A00 = parcel.readInt();
                inboxAdsVideo.A08 = parcel.readString();
                inboxAdsVideo.A09 = parcel.readString();
                inboxAdsVideo.A01 = parcel.readInt();
                int iA0214 = 0;
                inboxAdsVideo.A0D = AnonymousClass001.A1P(parcel.readInt(), 1);
                inboxAdsVideo.A0E = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    inboxAdsVideo.A07 = null;
                } else {
                    inboxAdsVideo.A07 = (InboxAdsImage) parcel.readParcelable(classLoaderA0Q11);
                }
                if (parcel.readInt() == 0) {
                    inboxAdsVideo.A0A = null;
                } else {
                    inboxAdsVideo.A0A = parcel.readString();
                }
                inboxAdsVideo.A02 = parcel.readInt();
                inboxAdsVideo.A03 = parcel.readInt();
                inboxAdsVideo.A05 = parcel.readInt() != 0 ? (Uri) parcel.readParcelable(classLoaderA0Q11) : null;
                inboxAdsVideo.A0B = parcel.readString();
                inboxAdsVideo.A0F = ECI.A1Y(parcel);
                inboxAdsVideo.A04 = parcel.readInt();
                inboxAdsVideo.A06 = AbstractC36438HSt.A0R(parcel, classLoaderA0Q11);
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i22 = parcel.readInt();
                while (iA0214 < i22) {
                    iA0214 = C18O.A02(parcel, hashSetA0x6, iA0214);
                }
                inboxAdsVideo.A0C = Collections.unmodifiableSet(hashSetA0x6);
                parcelable = inboxAdsVideo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                InboxAdsPostclickRenderState inboxAdsPostclickRenderState = new InboxAdsPostclickRenderState();
                inboxAdsPostclickRenderState.A01 = ECI.A03(parcel, inboxAdsPostclickRenderState);
                inboxAdsPostclickRenderState.A02 = parcel.readInt();
                inboxAdsPostclickRenderState.A03 = parcel.readInt();
                inboxAdsPostclickRenderState.A04 = AnonymousClass001.A1P(parcel.readInt(), 1);
                inboxAdsPostclickRenderState.A05 = C18P.A1T(parcel);
                inboxAdsPostclickRenderState.A06 = C18P.A1T(parcel);
                inboxAdsPostclickRenderState.A07 = C18P.A1T(parcel);
                inboxAdsPostclickRenderState.A08 = C18P.A1T(parcel);
                inboxAdsPostclickRenderState.A09 = ECI.A1Z(parcel);
                inboxAdsPostclickRenderState.A00 = parcel.readDouble();
                parcelable = inboxAdsPostclickRenderState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                C24750yX.A0G(parcel, 0);
                PIIQuestion pIIQuestion = new PIIQuestion();
                String string32 = parcel.readString();
                if (string32 == null) {
                    string32 = "";
                }
                pIIQuestion.A02 = string32;
                pIIQuestion.A01 = JDT.A00(parcel.readString());
                String string33 = parcel.readString();
                pIIQuestion.A07 = string33 != null ? string33 : "";
                pIIQuestion.A05 = parcel.readString();
                pIIQuestion.A06 = parcel.readString();
                pIIQuestion.A03 = parcel.readString();
                pIIQuestion.A00 = AbstractC57498Sob.A00(parcel.readString());
                pIIQuestion.A04 = parcel.readString();
                pageInfo = pIIQuestion;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                C24750yX.A0G(parcel, 0);
                PIISinglePage pIISinglePage = new PIISinglePage();
                String string34 = parcel.readString();
                if (string34 == null) {
                    string34 = "";
                }
                pIISinglePage.A01 = string34;
                ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) C18O.A0p(parcel, PIIQuestion.class));
                C24750yX.A0K(immutableListCopyOf2, "null cannot be cast to non-null type com.google.common.collect.ImmutableList<com.facebook.messaging.business.informationidentify.model.PIIQuestion>");
                pIISinglePage.A00 = immutableListCopyOf2;
                pageInfo = pIISinglePage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                C24750yX.A0G(parcel, 0);
                MessengerExtensionProperties messengerExtensionProperties = new MessengerExtensionProperties();
                messengerExtensionProperties.A02 = parcel.readString();
                messengerExtensionProperties.A01 = parcel.readString();
                messengerExtensionProperties.A00 = parcel.readString();
                pageInfo = messengerExtensionProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = pageInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                MontageAdsImage montageAdsImage = new MontageAdsImage();
                ClassLoader classLoaderA0Q12 = C18O.A0Q(montageAdsImage);
                montageAdsImage.A00 = parcel.readInt();
                montageAdsImage.A02 = parcel.readInt() == 0 ? null : (Uri) parcel.readParcelable(classLoaderA0Q12);
                montageAdsImage.A01 = parcel.readInt();
                parcelable = montageAdsImage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                MontageAdsMediaInfo montageAdsMediaInfo = new MontageAdsMediaInfo();
                ClassLoader classLoaderA0Q13 = C18O.A0Q(montageAdsMediaInfo);
                montageAdsMediaInfo.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    montageAdsMediaInfo.A03 = null;
                } else {
                    montageAdsMediaInfo.A03 = (AdCallToAction) AdCallToAction.CREATOR.createFromParcel(parcel);
                }
                montageAdsMediaInfo.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    montageAdsMediaInfo.A04 = null;
                } else {
                    montageAdsMediaInfo.A04 = (MontageAdsImage) parcel.readParcelable(classLoaderA0Q13);
                }
                montageAdsMediaInfo.A06 = parcel.readString();
                if (parcel.readInt() == 0) {
                    montageAdsMediaInfo.A07 = null;
                } else {
                    montageAdsMediaInfo.A07 = parcel.readString();
                }
                montageAdsMediaInfo.A02 = parcel.readInt();
                montageAdsMediaInfo.A05 = parcel.readInt() != 0 ? (MontageAdsVideo) parcel.readParcelable(classLoaderA0Q13) : null;
                parcelable = montageAdsMediaInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                MontageAdsVideo montageAdsVideo = new MontageAdsVideo();
                ClassLoader classLoaderA0Q14 = C18O.A0Q(montageAdsVideo);
                montageAdsVideo.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                montageAdsVideo.A00 = parcel.readInt();
                montageAdsVideo.A01 = parcel.readInt();
                montageAdsVideo.A05 = parcel.readString();
                montageAdsVideo.A03 = AbstractC36438HSt.A0R(parcel, classLoaderA0Q14);
                montageAdsVideo.A02 = parcel.readInt();
                parcelable = montageAdsVideo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                SingleMontageAd singleMontageAd = new SingleMontageAd();
                ClassLoader classLoaderA0Q15 = C18O.A0Q(singleMontageAd);
                if (parcel.readInt() == 0) {
                    singleMontageAd.A07 = null;
                } else {
                    singleMontageAd.A07 = parcel.readString();
                }
                singleMontageAd.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    singleMontageAd.A09 = null;
                } else {
                    singleMontageAd.A09 = parcel.readString();
                }
                int iA0215 = 0;
                singleMontageAd.A0E = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    singleMontageAd.A01 = null;
                } else {
                    singleMontageAd.A01 = (Uri) parcel.readParcelable(classLoaderA0Q15);
                }
                singleMontageAd.A0A = parcel.readString();
                singleMontageAd.A00 = parcel.readInt();
                singleMontageAd.A0F = C18P.A1T(parcel);
                singleMontageAd.A0G = ECI.A1Y(parcel);
                int i23 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i23);
                int iA017 = 0;
                while (iA017 < i23) {
                    iA017 = C18O.A01(parcel, classLoaderA0Q15, arrayListA0u14, iA017);
                }
                singleMontageAd.A04 = ImmutableList.copyOf((Collection) arrayListA0u14);
                singleMontageAd.A0B = parcel.readString();
                singleMontageAd.A02 = parcel.readInt() != 0 ? (Uri) parcel.readParcelable(classLoaderA0Q15) : null;
                int i24 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i24);
                int iA0216 = 0;
                while (iA0216 < i24) {
                    iA0216 = C18O.A02(parcel, arrayListA0u15, iA0216);
                }
                singleMontageAd.A05 = ImmutableList.copyOf((Collection) arrayListA0u15);
                singleMontageAd.A0C = parcel.readString();
                int i25 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i25);
                while (iA0215 < i25) {
                    iA0215 = C18O.A02(parcel, arrayListA0u16, iA0215);
                }
                singleMontageAd.A06 = ImmutableList.copyOf((Collection) arrayListA0u16);
                singleMontageAd.A03 = AbstractC36438HSt.A0R(parcel, classLoaderA0Q15);
                singleMontageAd.A0D = parcel.readString();
                parcelable = singleMontageAd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                C24750yX.A0G(parcel, 0);
                HVy hVy = NotificationMessageManageParam.CREATOR;
                audioAttachmentData = new NotificationMessageManageParam(parcel.readString(), parcel.readInt());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                ReplyEntry replyEntry = new ReplyEntry();
                if (ECI.A03(parcel, replyEntry) == 0) {
                    replyEntry.A03 = null;
                } else {
                    replyEntry.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    replyEntry.A04 = null;
                } else {
                    replyEntry.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    replyEntry.A02 = null;
                } else {
                    replyEntry.A02 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    replyEntry.A05 = null;
                } else {
                    replyEntry.A05 = parcel.readString();
                }
                replyEntry.A06 = parcel.readString();
                if (parcel.readInt() == 0) {
                    replyEntry.A07 = null;
                } else {
                    replyEntry.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    replyEntry.A08 = null;
                } else {
                    replyEntry.A08 = parcel.readString();
                }
                replyEntry.A01 = parcel.readInt() != 0 ? EnumC39794Iv1.values()[parcel.readInt()] : null;
                replyEntry.A09 = parcel.readString();
                replyEntry.A00 = parcel.readInt();
                replyEntry.A0A = C18P.A0j(parcel);
                parcelable = replyEntry;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = new SuggestedReplyOpenTopSheetParams();
                ClassLoader classLoaderA0Q16 = C18O.A0Q(suggestedReplyOpenTopSheetParams);
                suggestedReplyOpenTopSheetParams.A00 = parcel.readLong();
                suggestedReplyOpenTopSheetParams.A01 = parcel.readLong();
                int i26 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i26);
                int iA018 = 0;
                while (iA018 < i26) {
                    iA018 = C18O.A01(parcel, classLoaderA0Q16, arrayListA0u17, iA018);
                }
                suggestedReplyOpenTopSheetParams.A02 = ImmutableList.copyOf((Collection) arrayListA0u17);
                suggestedReplyOpenTopSheetParams.A04 = AbstractC165627oS.A1V(parcel.readInt());
                suggestedReplyOpenTopSheetParams.A03 = ECJ.A0h(parcel);
                parcelable = suggestedReplyOpenTopSheetParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = new MessengerPlatformExtensibleShareContentFields();
                messengerPlatformExtensibleShareContentFields.A0F = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A0I = parcel.readString();
                String string35 = parcel.readString();
                if (string35.equals(AbstractC22351AkC.A00(394))) {
                    num = C0RG.A00;
                } else if (string35.equals(AbstractC22351AkC.A00(396))) {
                    num = C0RG.A01;
                } else if (string35.equals(AbstractC22351AkC.A00(397))) {
                    num = C0RG.A0C;
                } else if (string35.equals(AbstractC22351AkC.A00(395))) {
                    num = C0RG.A0N;
                } else if (string35.equals(AbstractC22351AkC.A00(398))) {
                    num = C0RG.A0Y;
                } else {
                    if (!string35.equals(AbstractC22351AkC.A00(393))) {
                        throw AnonymousClass001.A0L(string35);
                    }
                    num = C0RG.A0j;
                }
                messengerPlatformExtensibleShareContentFields.A01 = num;
                messengerPlatformExtensibleShareContentFields.A0G = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A08 = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A09 = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A04 = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A05 = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A0H = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A0D = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A00 = GEX.A00(parcel.readString());
                messengerPlatformExtensibleShareContentFields.A07 = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A0E = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A02 = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A0C = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A06 = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A03 = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A0B = parcel.readString();
                messengerPlatformExtensibleShareContentFields.A0A = parcel.readString();
                parcelable = messengerPlatformExtensibleShareContentFields;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                audioAttachmentData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                ImageManager$ImageListParam imageManager$ImageListParam = new ImageManager$ImageListParam();
                imageManager$ImageListParam.A03 = EnumC39765IuY.values()[parcel.readInt()];
                imageManager$ImageListParam.A00 = parcel.readInt();
                imageManager$ImageListParam.A01 = parcel.readInt();
                imageManager$ImageListParam.A04 = parcel.readString();
                imageManager$ImageListParam.A02 = (Uri) parcel.readParcelable(null);
                imageManager$ImageListParam.A05 = C18P.A1S(parcel);
                audioAttachmentData = imageManager$ImageListParam;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                audioAttachmentData = PauseDuration.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                audioAttachmentData = PausedReasonEnum.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2140$t) {
            case 0:
                return new PageInfo[i];
            case 1:
                return new KeyFrameInfo[i];
            case 2:
                return new ReactionStickerModel[i];
            case 3:
                return new MaxImpressionsPerInterval[i];
            case 4:
                return new Address[i];
            case 5:
                return new LiveLocationSession[i];
            case 6:
                return new LiveLocationSharer[i];
            case 7:
                return new Location[i];
            case 8:
                return new LocationSharingPresenterState[i];
            case 9:
                return new MultiLocationDirectionViewModel[i];
            case 10:
                return new Place[i];
            case 11:
                return new PointOfInterest[i];
            case 12:
                return new PointOfInterestViewModel[i];
            case 13:
                return new FbLottieAnimationView$SavedState[i];
            case 14:
                return new MapOptions[i];
            case 15:
                return new MediaModel[i];
            case 16:
                return new MediaFeatures[i];
            case 17:
                return new MediaModelWithFeatures[i];
            case 18:
                return new XRayConcept[i];
            case 19:
                return new VideoEditConfig[i];
            case 20:
                return new VideoTranscodeParameters[i];
            case 21:
                return new CallerContextData[i];
            case 22:
                return new UploadFile[i];
            case 23:
                return new FirstPartySsoContextResult[0];
            case 24:
                return new AccountLoginSegueBase[i];
            case 25:
                return new SSOAccountModel[i];
            case 26:
                return new PushToSessionNotification[i];
            case 27:
                return new GetUnseenCountsNotificationResult[i];
            case 28:
                return new SwitchAccountFetchResult[i];
            case 29:
                return new MessengerAFSCancelationIncompleteNotification[i];
            case 30:
                return new AiBotPickerEntryPointResolver[i];
            case 31:
                return new AiThreadIdentifier[i];
            case 32:
                return new MetaAiDigestAction[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new MetaAiDigestBackgroundMedia[i];
            case 34:
                return new MetaAiDigestContentRow[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new MetaAiDigestFacepileItem[i];
            case 36:
                return new MetaAiDigestItem[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new MetaAiDigestMedia[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new MetaAiDigestSuggestedAction[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new MessengerAiAgentsUserOffWaitlistNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new MessengerRichResponseNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new AiPageCustomCommand[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new NavigationLogs[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new AudioAttachmentData[i];
            case 44:
                return new OtherAttachmentData[i];
            case 45:
                return new ImageAttachmentDataList[i];
            case 46:
                return new InstructionsVoiceClipParams[i];
            case 47:
                return new DisclaimerTriggerSource.DxmaTap[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new DisclaimerTriggerSource.StickerReceive[i];
            case 49:
                return new DisclaimerTriggerSource.StickerSend[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new DisclaimerTriggerSource.StickerTrayOpen[i];
            case 51:
                return new AdManageBlockingParam[i];
            case 52:
                return new BlockedPerson[i];
            case 53:
                return new BlockUnblockParams[i];
            case 54:
                return new MessengerAdsContextExtensionInputParams[i];
            case 55:
                return new WhatsAppNumberSharingTopSheetOpenParams[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new AiAgentTakeOverBottomSheetDialogModel[i];
            case 57:
                return new LogoImage[i];
            case 58:
                return new PlatformGenericAttachment[i];
            case 59:
                return new PlatformGenericAttachmentItem[i];
            case 60:
                return new PlatformMediaAttachmentItem[i];
            case 61:
                return new PlatformMediaAttachmentVideoData[i];
            case 62:
                return new PageIncomingCallNotification[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new PageMessageNotification[i];
            case 64:
                return new PdpInitParams[i];
            case 65:
                return new AgentItemSuggestion[i];
            case 66:
                return new CommerceData[i];
            case 67:
                return new Receipt[i];
            case 68:
                return new ReceiptCancellation[i];
            case 69:
                return new RetailAddress[i];
            case 70:
                return new RetailAdjustment[i];
            case 71:
                return new RetailCarrier[i];
            case 72:
                return new Shipment[i];
            case 73:
                return new ShipmentTrackingEvent[i];
            case 74:
                return new CallToActionContextParams[i];
            case 75:
                return new CTACustomerFeedback[i];
            case 76:
                return new CTAInformationIdentify[i];
            case 77:
                return new CTAPaymentInfo[i];
            case 78:
                return new CTAUserConfirmation[i];
            case 79:
                return new CustomerFeedbackFollowUpData[i];
            case 80:
                return new CustomerFeedbackIndicatorData[i];
            case 81:
                return new CustomerFeedbackPageData[i];
            case 82:
                return new CustomerFeedbackPrivacy[i];
            case 83:
                return new InboxAdsQuickReply[i];
            case 84:
                return new InboxAdsVideo[i];
            case 85:
                return new InboxAdsPostclickRenderState[i];
            case 86:
                return new PIIQuestion[i];
            case 87:
                return new PIISinglePage[i];
            case 88:
                return new MessengerExtensionProperties[i];
            case 89:
                return new MontageAdsImage[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new MontageAdsMediaInfo[i];
            case 91:
                return new MontageAdsVideo[i];
            case 92:
                return new SingleMontageAd[i];
            case 93:
                return new NotificationMessageManageParam[i];
            case 94:
                return new ReplyEntry[i];
            case 95:
                return new SuggestedReplyOpenTopSheetParams[i];
            case 96:
                return new MessengerPlatformExtensibleShareContentFields[i];
            case 97:
                return new ImageManager$ImageListParam[i];
            case 98:
                return new PauseDuration[i];
            case 99:
                return new PausedReasonEnum[i];
            default:
                return C18N.A1Z();
        }
    }
}
