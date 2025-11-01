package p000X;

import android.graphics.Rect;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVotesModel;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageFundraiserSticker;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageSliderSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerAnimationAsset;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.montage.model.montagemetadata.MontageStoryLocationData;
import com.facebook.messaging.montage.model.montagemetadata.MontageXRaySmartFeature;
import com.facebook.messaging.montage.model.previewvideo.EffectVideoPreviewData;
import com.facebook.messaging.montage.model.previewvideo.EffectVideoThumbnailData;
import com.facebook.messaging.montage.notify.MessengerStoriesFailedToUploadNotification;
import com.facebook.messaging.montage.notify.MessengerStoriesNotification;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerViewerPopupUiState;
import com.facebook.messaging.montage.send.model.PendingMontageCard;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.montage.viewer.reaction.MontageMessageReactionViewModel;
import com.facebook.messaging.montage.viewer.viewcontroller.model.MontageViewerPageFragmentModel;
import com.facebook.messaging.montage.widget.reboundhorizontalscrollview.ReboundHorizontalScrollView;
import com.facebook.messaging.msys.thread.aibot.citations.contextmenu.AiSearchCitationContextMenuArgs;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableProfileImgParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewQuickReplyTrayParamsMetadata;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsParams;
import com.facebook.messaging.msys.thread.whatsappupsell.contextmenu.PhoneNumberContextMenuArgs;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseAttachmentModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseButtonModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.messaging.nativepagereply.keyboard.topsheet.model.BusinessInboxComposerTopSheetOpenParams;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.model.SavedRepliesKeyboardOpenParams;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.messaging.navigation.home.drawer.fragment.HomeDrawerSwipeStateController$DrawerSwipeAction;
import com.facebook.messaging.navigation.home.drawer.model.AdsCreationDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.AiCreationDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.C0160x78af752d;
import com.facebook.messaging.navigation.home.drawer.model.C0161x3417c634;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DiscoverPublicChannelsDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerSnippetInfo;
import com.facebook.messaging.navigation.home.drawer.model.PlaceholderDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.PublicChannelsInvitesDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.SettingsFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.ShortcutFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.SpecialDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.TakenDownCommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.TravelDrawerFolderKey;
import com.facebook.messaging.neue.contactpicker.ContactPickerParams;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreViewModel;
import com.facebook.messaging.notify.C0163x36899426;
import com.facebook.messaging.notify.C0164x66ac6148;
import com.facebook.messaging.notify.C0165x73e6f26b;
import com.facebook.messaging.notify.DirectMessageStorySeenNotification;
import com.facebook.messaging.notify.FailedToSendMessageNotification;
import com.facebook.messaging.notify.FriendInstallNotification;
import com.facebook.messaging.notify.JoinRequestNotification;
import com.facebook.messaging.notify.LoggedOutMessageNotification;
import com.facebook.messaging.notify.MessengerAFSCanceledDSNotification;
import com.facebook.messaging.notify.MessengerAFSLinkingBothSubscribedNotification;
import com.facebook.messaging.notify.MessengerAFSMultipleSubscriptionVariablePricingNotification;
import com.facebook.messaging.notify.MessengerAFSStandardUnlinkingNotification;
import com.facebook.messaging.notify.MessengerAFSUpgradeDeviceSettingNotification;
import com.facebook.messaging.notify.MessengerAFSYouthShouldCancelSubscriptionNotification;
import com.facebook.messaging.notify.MessengerChatEncouragementNotification;
import com.facebook.messaging.notify.MessengerFbPayReferralExpirationNotification;
import com.facebook.messaging.notify.MessengerMessageReminderNotification;
import com.facebook.messaging.notify.MessengerSupportInboxNotification;
import com.facebook.messaging.notify.MultipleAccountsNewMessagesNotification;
import com.facebook.messaging.notify.PageAdminIncomingCallNotification;
import com.facebook.messaging.notify.PageMessageAggregatedReminderNotification;
import com.facebook.messaging.notify.PaymentNotification;
import com.facebook.messaging.notify.SimpleMessageNotification;
import com.facebook.messaging.notify.SparkArTestEffectInCallNotification;
import com.facebook.messaging.notify.StaleNotification;
import com.facebook.messaging.notify.TalkMessagingNotification;
import com.facebook.messaging.notify.UriNotification;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountNotification;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountReplyReminderNotification;
import com.facebook.messaging.notify.replyreminder.model.MessengerE2EEUnopenedXmaReminderNotification;
import com.facebook.messaging.notify.replyreminder.model.ReadReplyReminderNotification;
import com.facebook.messaging.notify.replyreminder.model.ReplyReminderDigestNotification;
import com.facebook.messaging.notify.survey.model.MessagingNotificationSurveyData;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.ProductExtras;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.omnipicker.plugins.interfaces.secondaryomnipickercomponent.SecondaryOmnipickerComponentExtras;
import com.facebook.messaging.onetrace.OneTraceInfo;
import com.facebook.messaging.pagesurface.about.params.PageAboutInputParams;
import com.facebook.messaging.phoneconfirmation.protocol.CheckConfirmationCodeParams;
import com.facebook.messaging.phoneconfirmation.protocol.CheckConfirmationCodeResult;
import com.facebook.messaging.phoneconfirmation.protocol.ConfirmPhoneMethod$Params;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.push.constants.PushProperty;
import com.facebook.quicksilver.common.sharing.GamesContextPickerFilterParams;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EIV implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f1663$t;

    public EIV(int i) {
        this.f1663$t = i;
    }

    public static EIV A00(int i) {
        return new EIV(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1348:0x1578 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        ImmutableList immutableListCopyOf;
        Integer num;
        Integer num2;
        MontageFeedbackPoll.LoggingData loggingData;
        ServerMessageAlertFlags serverMessageAlertFlags;
        Parcelable montageMusicSticker;
        MontageFeedbackPoll.LoggingData loggingData2;
        switch (this.f1663$t) {
            case 0:
                montageMusicSticker = new MontageFeedbackPoll((MontageFeedbackPoll.LoggingData) (parcel.readInt() != 0 ? MontageFeedbackPoll.LoggingData.CREATOR.createFromParcel(parcel) : null), (MontageStickerOverlayBounds) (parcel.readInt() == 0 ? null : MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel)), (ImmutableList) parcel.readSerializable(), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                return montageMusicSticker;
            case 1:
                C24750yX.A0G(parcel, 0);
                boolean zA1S = C18P.A1S(parcel);
                String string = parcel.readString();
                float f = parcel.readFloat();
                MontageFeedbackPoll.LoggingData loggingData3 = new MontageFeedbackPoll.LoggingData();
                loggingData3.A02 = zA1S;
                loggingData3.A01 = string;
                loggingData3.A00 = f;
                loggingData2 = loggingData3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                montageMusicSticker = new MontageFeedbackPollOption((ImmutableSet) parcel.readSerializable(), AbstractC165627oS.A15(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                MontageFundraiserSticker montageFundraiserSticker = new MontageFundraiserSticker();
                if (ECI.A03(parcel, montageFundraiserSticker) == 0) {
                    montageFundraiserSticker.A02 = null;
                } else {
                    montageFundraiserSticker.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageFundraiserSticker.A03 = null;
                } else {
                    montageFundraiserSticker.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageFundraiserSticker.A04 = null;
                } else {
                    montageFundraiserSticker.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageFundraiserSticker.A05 = null;
                } else {
                    montageFundraiserSticker.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageFundraiserSticker.A06 = null;
                } else {
                    montageFundraiserSticker.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageFundraiserSticker.A07 = null;
                } else {
                    montageFundraiserSticker.A07 = parcel.readString();
                }
                montageFundraiserSticker.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    montageFundraiserSticker.A01 = null;
                } else {
                    montageFundraiserSticker.A01 = (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel);
                }
                montageFundraiserSticker.A09 = parcel.readInt() != 0 ? parcel.readString() : null;
                montageFundraiserSticker.A00 = parcel.readDouble();
                montageFundraiserSticker.A0A = C18P.A0j(parcel);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i = parcel.readInt();
                int iA02 = 0;
                while (iA02 < i) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                montageFundraiserSticker.A0B = Collections.unmodifiableSet(hashSetA0x);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = montageFundraiserSticker;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                MontageLinkSticker montageLinkSticker = new MontageLinkSticker();
                if (ECI.A03(parcel, montageLinkSticker) == 0) {
                    montageLinkSticker.A01 = null;
                } else {
                    montageLinkSticker.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageLinkSticker.A02 = null;
                } else {
                    montageLinkSticker.A02 = parcel.readString();
                }
                montageLinkSticker.A00 = parcel.readInt() != 0 ? (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel) : null;
                montageLinkSticker.A03 = parcel.readString();
                montageLinkSticker.A04 = parcel.readString();
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i2 = parcel.readInt();
                int iA022 = 0;
                while (iA022 < i2) {
                    iA022 = C18O.A02(parcel, hashSetA0x2, iA022);
                }
                montageLinkSticker.A05 = Collections.unmodifiableSet(hashSetA0x2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = montageLinkSticker;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                montageMusicSticker = new MontageMusicSticker(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                montageMusicSticker = new MontageReactionSticker((MontageStickerOverlayBounds) (parcel.readInt() == 0 ? null : MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel)), (ImmutableList) parcel.readSerializable(), (ImmutableSet) parcel.readSerializable(), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                montageMusicSticker = new MontageReshareContentSticker(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                MontageSliderSticker montageSliderSticker = new MontageSliderSticker();
                if (ECI.A03(parcel, montageSliderSticker) == 0) {
                    montageSliderSticker.A03 = null;
                } else {
                    montageSliderSticker.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageSliderSticker.A04 = null;
                } else {
                    montageSliderSticker.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageSliderSticker.A05 = null;
                } else {
                    montageSliderSticker.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageSliderSticker.A00 = null;
                } else {
                    montageSliderSticker.A00 = (EJK) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    montageSliderSticker.A02 = null;
                } else {
                    montageSliderSticker.A02 = (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    montageSliderSticker.A06 = null;
                } else {
                    montageSliderSticker.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageSliderSticker.A07 = null;
                } else {
                    montageSliderSticker.A07 = parcel.readString();
                }
                montageSliderSticker.A01 = parcel.readInt() != 0 ? (FbSliderVotesModel) FbSliderVotesModel.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i3 = parcel.readInt();
                int iA023 = 0;
                while (iA023 < i3) {
                    iA023 = C18O.A02(parcel, hashSetA0x3, iA023);
                }
                montageSliderSticker.A08 = Collections.unmodifiableSet(hashSetA0x3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = montageSliderSticker;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                montageMusicSticker = new MontageStickerAnimationAsset((MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                MontageTagSticker montageTagSticker = new MontageTagSticker();
                montageTagSticker.A00 = ECI.A03(parcel, montageTagSticker) != 0 ? (MontageStickerOverlayBounds) MontageStickerOverlayBounds.CREATOR.createFromParcel(parcel) : null;
                montageTagSticker.A01 = C18P.A0j(parcel);
                montageTagSticker.A02 = parcel.readString();
                montageTagSticker.A03 = parcel.readString();
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i4 = parcel.readInt();
                int iA024 = 0;
                while (iA024 < i4) {
                    iA024 = C18O.A02(parcel, hashSetA0x4, iA024);
                }
                montageTagSticker.A04 = Collections.unmodifiableSet(hashSetA0x4);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = montageTagSticker;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                MontageStoryLocationData montageStoryLocationData = new MontageStoryLocationData();
                if (ECI.A03(parcel, montageStoryLocationData) == 0) {
                    montageStoryLocationData.A00 = null;
                } else {
                    montageStoryLocationData.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageStoryLocationData.A01 = null;
                } else {
                    montageStoryLocationData.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageStoryLocationData.A02 = null;
                } else {
                    montageStoryLocationData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    montageStoryLocationData.A03 = null;
                } else {
                    montageStoryLocationData.A03 = parcel.readString();
                }
                montageStoryLocationData.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                montageStoryLocationData.A05 = C18P.A0j(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = montageStoryLocationData;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                MontageXRaySmartFeature montageXRaySmartFeature = new MontageXRaySmartFeature();
                montageXRaySmartFeature.A01 = ECI.A0x(parcel, montageXRaySmartFeature);
                montageXRaySmartFeature.A00 = parcel.readDouble();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = montageXRaySmartFeature;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                C24750yX.A0G(parcel, 0);
                EffectVideoPreviewData effectVideoPreviewData = new EffectVideoPreviewData();
                effectVideoPreviewData.A02 = parcel.readString();
                effectVideoPreviewData.A00 = parcel.readDouble();
                effectVideoPreviewData.A03 = parcel.readString();
                effectVideoPreviewData.A01 = (EffectVideoThumbnailData) C18O.A07(parcel, EffectVideoThumbnailData.class);
                loggingData2 = effectVideoPreviewData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                C24750yX.A0G(parcel, 0);
                EffectVideoThumbnailData effectVideoThumbnailData = new EffectVideoThumbnailData();
                effectVideoThumbnailData.A00 = parcel.readString();
                effectVideoThumbnailData.A01 = parcel.readString();
                loggingData2 = effectVideoThumbnailData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                C18Q.A0W(strA15, string2, string3);
                MessengerStoriesFailedToUploadNotification messengerStoriesFailedToUploadNotification = new MessengerStoriesFailedToUploadNotification(EnumC83273tb.A31, null);
                messengerStoriesFailedToUploadNotification.A00 = strA15;
                messengerStoriesFailedToUploadNotification.A02 = string2;
                messengerStoriesFailedToUploadNotification.A01 = string3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = messengerStoriesFailedToUploadNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                String strA152 = AbstractC165627oS.A15(parcel);
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                PushProperty pushProperty = (PushProperty) C18O.A07(parcel, MessengerStoriesNotification.class);
                boolean zA1S2 = C18P.A1S(parcel);
                AbstractC22363AkO.A1U(strA152, string4, string5, string6);
                MessengerStoriesNotification messengerStoriesNotification = new MessengerStoriesNotification(EnumC83273tb.A30, pushProperty);
                messengerStoriesNotification.A04 = strA152;
                messengerStoriesNotification.A01 = string4;
                messengerStoriesNotification.A03 = string5;
                messengerStoriesNotification.A02 = string6;
                messengerStoriesNotification.A00 = pushProperty;
                messengerStoriesNotification.A05 = zA1S2;
                loggingData2 = messengerStoriesNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                PendingMontageCard pendingMontageCard = new PendingMontageCard();
                int iA025 = 0;
                ImmutableList immutableListCopyOf2 = null;
                if (ECI.A03(parcel, pendingMontageCard) == 0) {
                    pendingMontageCard.A01 = null;
                } else {
                    int i5 = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i5);
                    int iA026 = 0;
                    while (iA026 < i5) {
                        iA026 = C18O.A02(parcel, arrayListA0u, iA026);
                    }
                    pendingMontageCard.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
                }
                if (parcel.readInt() == 0) {
                    pendingMontageCard.A05 = null;
                } else {
                    pendingMontageCard.A05 = parcel.readString();
                }
                pendingMontageCard.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    pendingMontageCard.A02 = null;
                } else {
                    int i6 = parcel.readInt();
                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(i6);
                    int iA027 = 0;
                    while (iA027 < i6) {
                        iA027 = ECI.A02(parcel, MontageFeedbackOverlay.CREATOR, arrayListA0u2, iA027);
                    }
                    pendingMontageCard.A02 = ImmutableList.copyOf((Collection) arrayListA0u2);
                }
                if (parcel.readInt() == 0) {
                    pendingMontageCard.A06 = null;
                } else {
                    pendingMontageCard.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    pendingMontageCard.A03 = null;
                } else {
                    int i7 = parcel.readInt();
                    ArrayList arrayListA0u3 = AnonymousClass001.A0u(i7);
                    int iA028 = 0;
                    while (iA028 < i7) {
                        iA028 = C18O.A02(parcel, arrayListA0u3, iA028);
                    }
                    pendingMontageCard.A03 = ImmutableList.copyOf((Collection) arrayListA0u3);
                }
                pendingMontageCard.A07 = parcel.readString();
                pendingMontageCard.A0B = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    pendingMontageCard.A08 = null;
                } else {
                    pendingMontageCard.A08 = parcel.readString();
                }
                if (parcel.readInt() != 0) {
                    int i8 = parcel.readInt();
                    ArrayList arrayListA0u4 = AnonymousClass001.A0u(i8);
                    while (iA025 < i8) {
                        iA025 = C18O.A02(parcel, arrayListA0u4, iA025);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u4);
                }
                pendingMontageCard.A04 = immutableListCopyOf2;
                pendingMontageCard.A09 = C18P.A0j(parcel);
                pendingMontageCard.A00 = parcel.readLong();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = pendingMontageCard;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                montageMusicSticker = new MusicStickerPickerUiState((MontageStickerOverlayBounds) C18O.A07(parcel, MusicStickerPickerUiState.class), CL0.valueOf(AbstractC165627oS.A15(parcel)), (MusicData) C18O.A07(parcel, MusicStickerPickerUiState.class), parcel.readLong(), parcel.readLong(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                montageMusicSticker = new MusicStickerViewerPopupUiState(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                C24750yX.A0G(parcel, 0);
                MontageBackgroundColor montageBackgroundColor = new MontageBackgroundColor();
                montageBackgroundColor.A01 = new int[0];
                int[] iArr = new int[parcel.readInt()];
                montageBackgroundColor.A01 = iArr;
                parcel.readIntArray(iArr);
                montageBackgroundColor.A00 = parcel.readInt();
                montageMusicSticker = montageBackgroundColor;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                C24750yX.A0G(parcel, 0);
                montageMusicSticker = new MontageMessageReactionViewModel((Rect) C18O.A07(parcel, MontageMessageReactionViewModel.class), (UserKey) C18O.A07(parcel, MontageMessageReactionViewModel.class), parcel.readString(), parcel.readInt(), parcel.readInt());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                montageMusicSticker = new MontageViewerPageFragmentModel(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                C24750yX.A0G(parcel, 0);
                ReboundHorizontalScrollView.SavedState savedState = new ReboundHorizontalScrollView.SavedState(parcel);
                savedState.A00 = parcel.readInt();
                montageMusicSticker = savedState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                C24750yX.A0G(parcel, 0);
                AISearchSource aISearchSource = (AISearchSource) C18O.A07(parcel, AiSearchCitationContextMenuArgs.class);
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, AiSearchCitationContextMenuArgs.class);
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                C18P.A1I(aISearchSource, threadKey);
                AiSearchCitationContextMenuArgs aiSearchCitationContextMenuArgs = new AiSearchCitationContextMenuArgs();
                aiSearchCitationContextMenuArgs.A01 = aISearchSource;
                aiSearchCitationContextMenuArgs.A00 = threadKey;
                aiSearchCitationContextMenuArgs.A02 = string7;
                aiSearchCitationContextMenuArgs.A03 = string8;
                loggingData2 = aiSearchCitationContextMenuArgs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = ThreadViewDisableProfileImgParamsMetadata.CREATOR;
                boolean zA1S3 = C18P.A1S(parcel);
                ThreadViewDisableProfileImgParamsMetadata threadViewDisableProfileImgParamsMetadata = new ThreadViewDisableProfileImgParamsMetadata();
                threadViewDisableProfileImgParamsMetadata.A00 = zA1S3;
                loggingData2 = threadViewDisableProfileImgParamsMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator2 = ThreadViewQuickReplyTrayParamsMetadata.CREATOR;
                boolean zA1S4 = C18P.A1S(parcel);
                if (parcel.readInt() == 0) {
                    num = null;
                } else {
                    String string9 = parcel.readString();
                    if (string9.equals("H_SCROLL_BUBBLE_CARD")) {
                        num = C0RG.A00;
                    } else if (string9.equals("PROMINENT_BUBBLE_CARD")) {
                        num = C0RG.A01;
                    } else if (string9.equals("PROMINENT_INTENT_CARD")) {
                        num = C0RG.A0C;
                    } else {
                        if (!string9.equals("STICKY_H_SCROLL")) {
                            throw AnonymousClass001.A0L(string9);
                        }
                        num = C0RG.A0N;
                    }
                }
                ThreadViewQuickReplyTrayParamsMetadata threadViewQuickReplyTrayParamsMetadata = new ThreadViewQuickReplyTrayParamsMetadata();
                threadViewQuickReplyTrayParamsMetadata.A01 = zA1S4;
                threadViewQuickReplyTrayParamsMetadata.A00 = num;
                loggingData2 = threadViewQuickReplyTrayParamsMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                C24750yX.A0G(parcel, 0);
                HashMultimap hashMultimap = new HashMultimap();
                C51T.A0B(parcel, hashMultimap);
                ImmutableMultimap immutableMultimap = (ImmutableMultimap) ((C4G6) AbstractC33555FrZ.A00.invoke(hashMultimap));
                ThreadKey threadKey2 = (ThreadKey) C18O.A07(parcel, MessageReactorsParams.class);
                String string10 = parcel.readString();
                int iA01 = 0;
                boolean zA1N = AnonymousClass001.A1N(parcel.readInt());
                int i9 = parcel.readInt();
                int i10 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i10);
                while (iA01 != i10) {
                    iA01 = C18O.A01(parcel, MessageReactorsParams.class.getClassLoader(), arrayListA0u5, iA01);
                }
                montageMusicSticker = new MessageReactorsParams(threadKey2, (Capabilities) C18O.A07(parcel, MessageReactorsParams.class), (HeterogeneousMap) C18O.A07(parcel, MessageReactorsParams.class), immutableMultimap, ECJ.A0b(parcel), string10, parcel.readString(), arrayListA0u5, i9, zA1N);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                String strA153 = AbstractC165627oS.A15(parcel);
                ThreadKey threadKey3 = (ThreadKey) C18O.A07(parcel, PhoneNumberContextMenuArgs.class);
                C18P.A1I(strA153, threadKey3);
                PhoneNumberContextMenuArgs phoneNumberContextMenuArgs = new PhoneNumberContextMenuArgs();
                phoneNumberContextMenuArgs.A01 = strA153;
                phoneNumberContextMenuArgs.A00 = threadKey3;
                loggingData2 = phoneNumberContextMenuArgs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = new MessengerAccountSwitchUiInfo();
                if (ECI.A03(parcel, messengerAccountSwitchUiInfo) == 0) {
                    messengerAccountSwitchUiInfo.A01 = null;
                } else {
                    messengerAccountSwitchUiInfo.A01 = parcel.readString();
                }
                messengerAccountSwitchUiInfo.A02 = parcel.readString();
                if (parcel.readInt() == 0) {
                    messengerAccountSwitchUiInfo.A03 = null;
                } else {
                    messengerAccountSwitchUiInfo.A03 = parcel.readString();
                }
                messengerAccountSwitchUiInfo.A00 = parcel.readInt() != 0 ? EnumC32451FKt.values()[parcel.readInt()] : null;
                messengerAccountSwitchUiInfo.A04 = parcel.readString();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i11 = parcel.readInt();
                int iA029 = 0;
                while (iA029 < i11) {
                    iA029 = C18O.A02(parcel, hashSetA0x5, iA029);
                }
                messengerAccountSwitchUiInfo.A05 = Collections.unmodifiableSet(hashSetA0x5);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = messengerAccountSwitchUiInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                AutomatedResponseAttachmentModel automatedResponseAttachmentModel = new AutomatedResponseAttachmentModel();
                automatedResponseAttachmentModel.A00 = ECI.A03(parcel, automatedResponseAttachmentModel) != 0 ? parcel.readString() : null;
                automatedResponseAttachmentModel.A01 = C18P.A0j(parcel);
                automatedResponseAttachmentModel.A02 = parcel.readString();
                automatedResponseAttachmentModel.A03 = parcel.readString();
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i12 = parcel.readInt();
                int iA0210 = 0;
                while (iA0210 < i12) {
                    iA0210 = C18O.A02(parcel, hashSetA0x6, iA0210);
                }
                automatedResponseAttachmentModel.A04 = Collections.unmodifiableSet(hashSetA0x6);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = automatedResponseAttachmentModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                AutomatedResponseButtonModel automatedResponseButtonModel = new AutomatedResponseButtonModel();
                automatedResponseButtonModel.A01 = ECI.A0x(parcel, automatedResponseButtonModel);
                automatedResponseButtonModel.A00 = parcel.readInt() == 0 ? null : EnumC32477FLv.values()[parcel.readInt()];
                automatedResponseButtonModel.A02 = parcel.readString();
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i13 = parcel.readInt();
                int iA0211 = 0;
                while (iA0211 < i13) {
                    iA0211 = C18O.A02(parcel, hashSetA0x7, iA0211);
                }
                automatedResponseButtonModel.A03 = Collections.unmodifiableSet(hashSetA0x7);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = automatedResponseButtonModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = new AutomatedResponseCustomQuestionListModel();
                ClassLoader classLoaderA0Q = C18O.A0Q(automatedResponseCustomQuestionListModel);
                int i14 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i14);
                int iA012 = 0;
                while (iA012 < i14) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u6, iA012);
                }
                automatedResponseCustomQuestionListModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u6);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = automatedResponseCustomQuestionListModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel = new AutomatedResponseCustomQuestionModel();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(automatedResponseCustomQuestionModel);
                automatedResponseCustomQuestionModel.A01 = parcel.readInt() == 0 ? null : (AutomatedResponseAttachmentModel) parcel.readParcelable(classLoaderA0Q2);
                int i15 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i15);
                int iA013 = 0;
                while (iA013 < i15) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q2, arrayListA0u7, iA013);
                }
                automatedResponseCustomQuestionModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u7);
                automatedResponseCustomQuestionModel.A00 = parcel.readInt();
                automatedResponseCustomQuestionModel.A03 = parcel.readString();
                automatedResponseCustomQuestionModel.A04 = parcel.readString();
                automatedResponseCustomQuestionModel.A05 = AbstractC165627oS.A1V(parcel.readInt());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = automatedResponseCustomQuestionModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = new AutomatedResponseCustomQuestionSettingModel();
                automatedResponseCustomQuestionSettingModel.A02 = AnonymousClass001.A1P(ECI.A03(parcel, automatedResponseCustomQuestionSettingModel), 1);
                int i16 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i16);
                int iA0212 = 0;
                while (iA0212 < i16) {
                    iA0212 = C18O.A02(parcel, arrayListA0u8, iA0212);
                }
                automatedResponseCustomQuestionSettingModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u8);
                automatedResponseCustomQuestionSettingModel.A03 = ECI.A1Z(parcel);
                automatedResponseCustomQuestionSettingModel.A01 = ECJ.A0h(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = automatedResponseCustomQuestionSettingModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                BusinessInboxComposerTopSheetOpenParams businessInboxComposerTopSheetOpenParams = new BusinessInboxComposerTopSheetOpenParams();
                if (ECI.A03(parcel, businessInboxComposerTopSheetOpenParams) == 0) {
                    businessInboxComposerTopSheetOpenParams.A00 = null;
                } else {
                    businessInboxComposerTopSheetOpenParams.A00 = parcel.readString();
                }
                businessInboxComposerTopSheetOpenParams.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                businessInboxComposerTopSheetOpenParams.A02 = C18P.A0j(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = businessInboxComposerTopSheetOpenParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                BusinessInboxPlacedOrder businessInboxPlacedOrder = new BusinessInboxPlacedOrder();
                businessInboxPlacedOrder.A01 = ECI.A0x(parcel, businessInboxPlacedOrder);
                if (parcel.readInt() == 0) {
                    businessInboxPlacedOrder.A02 = null;
                } else {
                    businessInboxPlacedOrder.A02 = parcel.readString();
                }
                businessInboxPlacedOrder.A03 = parcel.readString();
                businessInboxPlacedOrder.A04 = parcel.readString();
                businessInboxPlacedOrder.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                businessInboxPlacedOrder.A06 = parcel.readString();
                businessInboxPlacedOrder.A00 = parcel.readLong();
                businessInboxPlacedOrder.A07 = C18P.A0j(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = businessInboxPlacedOrder;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                SavedRepliesKeyboardOpenParams savedRepliesKeyboardOpenParams = new SavedRepliesKeyboardOpenParams();
                savedRepliesKeyboardOpenParams.A01 = ECI.A0x(parcel, savedRepliesKeyboardOpenParams);
                savedRepliesKeyboardOpenParams.A00 = parcel.readInt() == 0 ? null : AbstractC22359AkK.A0u(parcel, 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = savedRepliesKeyboardOpenParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                SavedReplyItem savedReplyItem = new SavedReplyItem();
                if (ECI.A03(parcel, savedReplyItem) == 0) {
                    savedReplyItem.A06 = null;
                } else {
                    savedReplyItem.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    savedReplyItem.A07 = null;
                } else {
                    savedReplyItem.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    savedReplyItem.A08 = null;
                } else {
                    savedReplyItem.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    savedReplyItem.A01 = null;
                } else {
                    savedReplyItem.A01 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    savedReplyItem.A09 = null;
                } else {
                    savedReplyItem.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    savedReplyItem.A02 = null;
                } else {
                    savedReplyItem.A02 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    savedReplyItem.A03 = null;
                } else {
                    savedReplyItem.A03 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    savedReplyItem.A0A = null;
                } else {
                    savedReplyItem.A0A = parcel.readString();
                }
                savedReplyItem.A0B = parcel.readString();
                if (parcel.readInt() == 0) {
                    savedReplyItem.A04 = null;
                } else {
                    savedReplyItem.A04 = C18O.A0a(parcel);
                }
                savedReplyItem.A00 = parcel.readLong();
                savedReplyItem.A0C = parcel.readInt() != 0 ? parcel.readString() : null;
                savedReplyItem.A05 = ECJ.A0c(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = savedReplyItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                montageMusicSticker = HomeDrawerSwipeStateController$DrawerSwipeAction.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                EnumC28011By enumC28011ByValueOf = EnumC28011By.valueOf(AbstractC165627oS.A15(parcel));
                C24750yX.A0G(enumC28011ByValueOf, 1);
                C24750yX.A0B(enumC28011ByValueOf.dbName);
                AdsCreationDrawerFolderKey adsCreationDrawerFolderKey = new AdsCreationDrawerFolderKey();
                adsCreationDrawerFolderKey.A00 = enumC28011ByValueOf;
                loggingData2 = adsCreationDrawerFolderKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                montageMusicSticker = new AiCreationDrawerFolderKey(EnumC28011By.valueOf(AbstractC165627oS.A15(parcel)));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                montageMusicSticker = new AiHomeDrawerFolderKey(EnumC28011By.valueOf(AbstractC165627oS.A15(parcel)));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                montageMusicSticker = new C0160x78af752d(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                ECH.A1B(parcel);
                montageMusicSticker = C0161x3417c634.A01;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                C24750yX.A0G(parcel, 0);
                montageMusicSticker = new CommunityDrawerFolderKey((CommunityMessagingCommunityType) C18O.A07(parcel, CommunityDrawerFolderKey.class), parcel.readString(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                montageMusicSticker = new DiscoverPublicChannelsDrawerFolderKey(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                String strA154 = AbstractC165627oS.A15(parcel);
                boolean zA1S5 = C18P.A1S(parcel);
                String string11 = parcel.readString();
                if (string11.equals("NONE")) {
                    num2 = C0RG.A00;
                } else if (string11.equals("COMMUNITY_INVITE")) {
                    num2 = C0RG.A01;
                } else if (string11.equals("COMMUNITY_INVITE_REQUEST_PENDING")) {
                    num2 = C0RG.A0C;
                } else if (string11.equals("COMMUNITY_INVITE_ADDED_BUT_UNCONFIRMED")) {
                    num2 = C0RG.A0N;
                } else if (string11.equals("PENDING_MEMBER_REQUESTS")) {
                    num2 = C0RG.A0Y;
                } else if (string11.equals("PRESENCE_ACTIVE_NUM")) {
                    num2 = C0RG.A0j;
                } else {
                    if (!string11.equals("COMMUNITY_TAKEN_DOWN")) {
                        throw AnonymousClass001.A0L(string11);
                    }
                    num2 = C0RG.A0u;
                }
                montageMusicSticker = new DrawerSnippetInfo(num2, strA154, zA1S5);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                montageMusicSticker = new PlaceholderDrawerFolderKey(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                String strA155 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA155, 1);
                PublicChannelsInvitesDrawerFolderKey publicChannelsInvitesDrawerFolderKey = new PublicChannelsInvitesDrawerFolderKey();
                publicChannelsInvitesDrawerFolderKey.A00 = strA155;
                loggingData2 = publicChannelsInvitesDrawerFolderKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                ECH.A1B(parcel);
                montageMusicSticker = SettingsFolderKey.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                EnumC32465FLh enumC32465FLhValueOf = EnumC32465FLh.valueOf(AbstractC165627oS.A15(parcel));
                C24750yX.A0G(enumC32465FLhValueOf, 1);
                ShortcutFolderKey shortcutFolderKey = new ShortcutFolderKey();
                shortcutFolderKey.A00 = enumC32465FLhValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = shortcutFolderKey;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                String strA156 = AbstractC165627oS.A15(parcel);
                if (!strA156.equals("MARKETPLACE")) {
                    throw AnonymousClass001.A0L(strA156);
                }
                Integer num3 = C0RG.A00;
                C24750yX.A0G(num3, 1);
                SpecialDrawerFolderKey specialDrawerFolderKey = new SpecialDrawerFolderKey();
                specialDrawerFolderKey.A00 = num3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = specialDrawerFolderKey;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                C24750yX.A0G(parcel, 0);
                montageMusicSticker = new TakenDownCommunityDrawerFolderKey(parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                montageMusicSticker = new TravelDrawerFolderKey(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                ContactPickerParams contactPickerParams = new ContactPickerParams();
                contactPickerParams.A0E = C51T.A0L(parcel);
                contactPickerParams.A0F = C51T.A0L(parcel);
                contactPickerParams.A0G = C51T.A0L(parcel);
                contactPickerParams.A0H = C51T.A0L(parcel);
                contactPickerParams.A0A = C51T.A0L(parcel);
                contactPickerParams.A0I = C51T.A0L(parcel);
                contactPickerParams.A0J = C51T.A0L(parcel);
                contactPickerParams.A0K = C51T.A0L(parcel);
                Enum enumA06 = C51T.A06(parcel, FL0.class);
                Preconditions.checkNotNull(enumA06);
                contactPickerParams.A03 = (FL0) enumA06;
                contactPickerParams.A09 = parcel.readString();
                contactPickerParams.A06 = C51T.A03(parcel, ThreadKey.class);
                contactPickerParams.A07 = C51T.A03(parcel, ThreadKey.class);
                if (parcel.readInt() == 0) {
                    immutableListCopyOf = null;
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    parcel.readStringList(arrayListA0t);
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                }
                contactPickerParams.A08 = immutableListCopyOf;
                contactPickerParams.A05 = C51T.A03(parcel, ThreadKey.class);
                contactPickerParams.A01 = parcel.readBundle();
                contactPickerParams.A02 = (SingleTapActionConfig) C18O.A07(parcel, SingleTapActionConfig.class);
                contactPickerParams.A04 = (GamesContextPickerFilterParams) C18O.A07(parcel, GamesContextPickerFilterParams.class);
                contactPickerParams.A00 = parcel.readLong();
                contactPickerParams.A0B = C51T.A0L(parcel);
                contactPickerParams.A0D = C51T.A0L(parcel);
                contactPickerParams.A0C = C51T.A0L(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = contactPickerParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                NeueNuxLearnMoreViewModel neueNuxLearnMoreViewModel = new NeueNuxLearnMoreViewModel();
                String string12 = parcel.readString();
                if (string12 == null) {
                    string12 = "";
                }
                neueNuxLearnMoreViewModel.A03 = string12;
                String string13 = parcel.readString();
                neueNuxLearnMoreViewModel.A02 = string13 != null ? string13 : "";
                neueNuxLearnMoreViewModel.A04 = AbstractC93754aD.A1V(parcel);
                String string14 = parcel.readString();
                C06D.A02(string14);
                if (!string14.equals("CONTACT_IMPORT")) {
                    throw AnonymousClass001.A0L(string14);
                }
                neueNuxLearnMoreViewModel.A00 = C0RG.A00;
                neueNuxLearnMoreViewModel.A01 = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = neueNuxLearnMoreViewModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                C24750yX.A0G(parcel, 0);
                DirectMessageStorySeenNotification directMessageStorySeenNotification = new DirectMessageStorySeenNotification(parcel);
                String string15 = parcel.readString();
                if (string15 == null) {
                    string15 = "";
                }
                directMessageStorySeenNotification.A01 = string15;
                directMessageStorySeenNotification.A00 = null;
                loggingData2 = directMessageStorySeenNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                C24750yX.A0G(parcel, 0);
                FailedToSendMessageNotification failedToSendMessageNotification = new FailedToSendMessageNotification(parcel);
                failedToSendMessageNotification.A00 = ECG.A0T(parcel.readString());
                failedToSendMessageNotification.A02 = C51T.A0L(parcel);
                failedToSendMessageNotification.A01 = (C4IE) C51T.A06(parcel, C4IE.class);
                loggingData2 = failedToSendMessageNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                C24750yX.A0G(parcel, 0);
                FriendInstallNotification friendInstallNotification = new FriendInstallNotification(parcel);
                String string16 = parcel.readString();
                if (string16 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                friendInstallNotification.A01 = string16;
                String string17 = parcel.readString();
                if (string17 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                friendInstallNotification.A03 = string17;
                String string18 = parcel.readString();
                if (string18 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                friendInstallNotification.A00 = string18;
                String string19 = parcel.readString();
                if (string19 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                friendInstallNotification.A02 = string19;
                friendInstallNotification.A04 = C51T.A0L(parcel);
                loggingData2 = friendInstallNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                C24750yX.A0G(parcel, 0);
                JoinRequestNotification joinRequestNotification = new JoinRequestNotification(parcel);
                joinRequestNotification.A04 = parcel.readString();
                joinRequestNotification.A03 = parcel.readString();
                joinRequestNotification.A00 = ECI.A0M(parcel);
                joinRequestNotification.A02 = (UserKey) C18O.A07(parcel, UserKey.class);
                joinRequestNotification.A05 = C51T.A0L(parcel);
                joinRequestNotification.A01 = (C5XY) C51T.A06(parcel, C5XY.class);
                loggingData2 = joinRequestNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                C24750yX.A0G(parcel, 0);
                LoggedOutMessageNotification loggedOutMessageNotification = new LoggedOutMessageNotification(parcel);
                String string20 = parcel.readString();
                if (string20 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                loggedOutMessageNotification.A01 = string20;
                String string21 = parcel.readString();
                if (string21 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                loggedOutMessageNotification.A00 = string21;
                loggedOutMessageNotification.A02 = C51T.A0L(parcel);
                loggingData2 = loggedOutMessageNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                C24750yX.A0G(parcel, 0);
                MessengerAFSCanceledDSNotification messengerAFSCanceledDSNotification = new MessengerAFSCanceledDSNotification(parcel);
                messengerAFSCanceledDSNotification.A00 = ECI.A0M(parcel);
                messengerAFSCanceledDSNotification.A02 = parcel.readString();
                messengerAFSCanceledDSNotification.A01 = parcel.readString();
                messengerAFSCanceledDSNotification.A03 = parcel.readString();
                loggingData = messengerAFSCanceledDSNotification;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C24750yX.A0G(parcel, 0);
                MessengerAFSLinkingBothSubscribedNotification messengerAFSLinkingBothSubscribedNotification = new MessengerAFSLinkingBothSubscribedNotification(parcel);
                messengerAFSLinkingBothSubscribedNotification.A00 = ECI.A0M(parcel);
                messengerAFSLinkingBothSubscribedNotification.A02 = parcel.readString();
                messengerAFSLinkingBothSubscribedNotification.A01 = parcel.readString();
                messengerAFSLinkingBothSubscribedNotification.A03 = parcel.readString();
                loggingData = messengerAFSLinkingBothSubscribedNotification;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                C24750yX.A0G(parcel, 0);
                C0163x36899426 c0163x36899426 = new C0163x36899426(parcel);
                c0163x36899426.A00 = ECI.A0M(parcel);
                c0163x36899426.A02 = parcel.readString();
                c0163x36899426.A01 = parcel.readString();
                c0163x36899426.A03 = parcel.readString();
                loggingData = c0163x36899426;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                C24750yX.A0G(parcel, 0);
                C0164x66ac6148 c0164x66ac6148 = new C0164x66ac6148(parcel);
                c0164x66ac6148.A00 = ECI.A0M(parcel);
                c0164x66ac6148.A02 = parcel.readString();
                c0164x66ac6148.A01 = parcel.readString();
                c0164x66ac6148.A03 = parcel.readString();
                loggingData = c0164x66ac6148;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                C24750yX.A0G(parcel, 0);
                MessengerAFSMultipleSubscriptionVariablePricingNotification messengerAFSMultipleSubscriptionVariablePricingNotification = new MessengerAFSMultipleSubscriptionVariablePricingNotification(parcel);
                messengerAFSMultipleSubscriptionVariablePricingNotification.A00 = ECI.A0M(parcel);
                messengerAFSMultipleSubscriptionVariablePricingNotification.A02 = parcel.readString();
                messengerAFSMultipleSubscriptionVariablePricingNotification.A01 = parcel.readString();
                messengerAFSMultipleSubscriptionVariablePricingNotification.A03 = parcel.readString();
                loggingData = messengerAFSMultipleSubscriptionVariablePricingNotification;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                C24750yX.A0G(parcel, 0);
                MessengerAFSStandardUnlinkingNotification messengerAFSStandardUnlinkingNotification = new MessengerAFSStandardUnlinkingNotification(parcel);
                messengerAFSStandardUnlinkingNotification.A00 = ECI.A0M(parcel);
                messengerAFSStandardUnlinkingNotification.A02 = parcel.readString();
                messengerAFSStandardUnlinkingNotification.A01 = parcel.readString();
                messengerAFSStandardUnlinkingNotification.A03 = parcel.readString();
                loggingData = messengerAFSStandardUnlinkingNotification;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                C24750yX.A0G(parcel, 0);
                C0165x73e6f26b c0165x73e6f26b = new C0165x73e6f26b(parcel);
                c0165x73e6f26b.A00 = ECI.A0M(parcel);
                c0165x73e6f26b.A02 = parcel.readString();
                c0165x73e6f26b.A01 = parcel.readString();
                c0165x73e6f26b.A03 = parcel.readString();
                loggingData = c0165x73e6f26b;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                C24750yX.A0G(parcel, 0);
                MessengerAFSUpgradeDeviceSettingNotification messengerAFSUpgradeDeviceSettingNotification = new MessengerAFSUpgradeDeviceSettingNotification(parcel);
                messengerAFSUpgradeDeviceSettingNotification.A00 = ECI.A0M(parcel);
                messengerAFSUpgradeDeviceSettingNotification.A02 = parcel.readString();
                messengerAFSUpgradeDeviceSettingNotification.A01 = parcel.readString();
                messengerAFSUpgradeDeviceSettingNotification.A03 = parcel.readString();
                loggingData = messengerAFSUpgradeDeviceSettingNotification;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                C24750yX.A0G(parcel, 0);
                MessengerAFSYouthShouldCancelSubscriptionNotification messengerAFSYouthShouldCancelSubscriptionNotification = new MessengerAFSYouthShouldCancelSubscriptionNotification(parcel);
                messengerAFSYouthShouldCancelSubscriptionNotification.A00 = ECI.A0M(parcel);
                messengerAFSYouthShouldCancelSubscriptionNotification.A02 = parcel.readString();
                messengerAFSYouthShouldCancelSubscriptionNotification.A01 = parcel.readString();
                messengerAFSYouthShouldCancelSubscriptionNotification.A03 = parcel.readString();
                loggingData = messengerAFSYouthShouldCancelSubscriptionNotification;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                C24750yX.A0G(parcel, 0);
                MessengerChatEncouragementNotification messengerChatEncouragementNotification = new MessengerChatEncouragementNotification(parcel);
                messengerChatEncouragementNotification.A00 = ECI.A0M(parcel);
                parcel.readString();
                parcel.readString();
                parcel.readString();
                loggingData = messengerChatEncouragementNotification;
                parcel.readInt();
                loggingData2 = loggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                C24750yX.A0G(parcel, 0);
                MessengerFbPayReferralExpirationNotification messengerFbPayReferralExpirationNotification = new MessengerFbPayReferralExpirationNotification(parcel);
                String string22 = parcel.readString();
                AnonymousClass066.A03(string22);
                messengerFbPayReferralExpirationNotification.A01 = string22;
                Parcelable parcelableA07 = C18O.A07(parcel, ThreadKey.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0O();
                }
                messengerFbPayReferralExpirationNotification.A00 = (ThreadKey) parcelableA07;
                loggingData2 = messengerFbPayReferralExpirationNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                C24750yX.A0G(parcel, 0);
                MessengerMessageReminderNotification messengerMessageReminderNotification = new MessengerMessageReminderNotification(parcel);
                String string23 = parcel.readString();
                if (string23 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerMessageReminderNotification.A05 = string23;
                String string24 = parcel.readString();
                if (string24 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerMessageReminderNotification.A03 = string24;
                Parcelable parcelableA072 = C18O.A07(parcel, ThreadKey.class);
                if (parcelableA072 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerMessageReminderNotification.A00 = (ThreadKey) parcelableA072;
                Enum enumA062 = C51T.A06(parcel, EnumC32484FMc.class);
                if (enumA062 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerMessageReminderNotification.A01 = (EnumC32484FMc) enumA062;
                messengerMessageReminderNotification.A06 = C51T.A0L(parcel);
                String string25 = parcel.readString();
                if (string25 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerMessageReminderNotification.A04 = string25;
                messengerMessageReminderNotification.A02 = parcel.readString();
                messengerMessageReminderNotification.A07 = C51T.A0L(parcel);
                loggingData2 = messengerMessageReminderNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                C24750yX.A0G(parcel, 0);
                MessengerSupportInboxNotification messengerSupportInboxNotification = new MessengerSupportInboxNotification(parcel);
                String string26 = parcel.readString();
                if (string26 == null) {
                    throw AnonymousClass001.A0O();
                }
                messengerSupportInboxNotification.A01 = string26;
                messengerSupportInboxNotification.A00 = parcel.readLong();
                messengerSupportInboxNotification.A02 = C51T.A0L(parcel);
                loggingData2 = messengerSupportInboxNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                C24750yX.A0G(parcel, 0);
                MultipleAccountsNewMessagesNotification multipleAccountsNewMessagesNotification = new MultipleAccountsNewMessagesNotification(parcel);
                multipleAccountsNewMessagesNotification.A04 = parcel.readString();
                multipleAccountsNewMessagesNotification.A03 = parcel.readString();
                multipleAccountsNewMessagesNotification.A01 = parcel.readString();
                multipleAccountsNewMessagesNotification.A02 = parcel.readString();
                multipleAccountsNewMessagesNotification.A00 = parcel.readInt();
                multipleAccountsNewMessagesNotification.A05 = C51T.A0L(parcel);
                loggingData2 = multipleAccountsNewMessagesNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                C24750yX.A0G(parcel, 0);
                PageAdminIncomingCallNotification pageAdminIncomingCallNotification = new PageAdminIncomingCallNotification(parcel);
                String string27 = parcel.readString();
                if (string27 == null) {
                    string27 = "";
                }
                pageAdminIncomingCallNotification.A01 = string27;
                String string28 = parcel.readString();
                pageAdminIncomingCallNotification.A00 = string28 != null ? string28 : "";
                pageAdminIncomingCallNotification.A02 = C51T.A0L(parcel);
                loggingData2 = pageAdminIncomingCallNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                C24750yX.A0G(parcel, 0);
                PageMessageAggregatedReminderNotification pageMessageAggregatedReminderNotification = new PageMessageAggregatedReminderNotification(parcel);
                pageMessageAggregatedReminderNotification.A00 = parcel.readString();
                String string29 = parcel.readString();
                if (string29 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                pageMessageAggregatedReminderNotification.A05 = string29;
                String string30 = parcel.readString();
                if (string30 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                pageMessageAggregatedReminderNotification.A04 = string30;
                String string31 = parcel.readString();
                if (string31 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                pageMessageAggregatedReminderNotification.A02 = string31;
                String string32 = parcel.readString();
                if (string32 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                pageMessageAggregatedReminderNotification.A03 = string32;
                pageMessageAggregatedReminderNotification.A01 = parcel.readString();
                pageMessageAggregatedReminderNotification.A06 = C51T.A0L(parcel);
                loggingData2 = pageMessageAggregatedReminderNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                C24750yX.A0G(parcel, 0);
                PaymentNotification paymentNotification = new PaymentNotification(parcel);
                String string33 = parcel.readString();
                if (string33 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                paymentNotification.A05 = string33;
                Serializable serializable = parcel.readSerializable();
                if (serializable == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                paymentNotification.A01 = (EnumC32440FKh) serializable;
                paymentNotification.A04 = parcel.readString();
                paymentNotification.A06 = parcel.readString();
                paymentNotification.A08 = parcel.readString();
                paymentNotification.A03 = parcel.readString();
                paymentNotification.A07 = parcel.readString();
                paymentNotification.A09 = C51T.A0L(parcel);
                paymentNotification.A00 = parcel.readInt();
                paymentNotification.A02 = (ProductExtras) C18O.A07(parcel, ProductExtras.class);
                loggingData2 = paymentNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                C24750yX.A0G(parcel, 0);
                SimpleMessageNotification simpleMessageNotification = new SimpleMessageNotification(parcel);
                simpleMessageNotification.A00 = parcel.readString();
                loggingData2 = simpleMessageNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                C24750yX.A0G(parcel, 0);
                SparkArTestEffectInCallNotification sparkArTestEffectInCallNotification = new SparkArTestEffectInCallNotification(parcel);
                String string34 = parcel.readString();
                if (string34 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                sparkArTestEffectInCallNotification.A02 = string34;
                String string35 = parcel.readString();
                if (string35 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                sparkArTestEffectInCallNotification.A01 = string35;
                String string36 = parcel.readString();
                if (string36 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                sparkArTestEffectInCallNotification.A00 = string36;
                sparkArTestEffectInCallNotification.A03 = C51T.A0L(parcel);
                loggingData2 = sparkArTestEffectInCallNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                C24750yX.A0G(parcel, 0);
                StaleNotification staleNotification = new StaleNotification(parcel);
                staleNotification.A02 = parcel.readString();
                staleNotification.A00 = parcel.readString();
                staleNotification.A01 = parcel.readString();
                staleNotification.A03 = C51T.A0L(parcel);
                loggingData2 = staleNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                C24750yX.A0G(parcel, 0);
                TalkMessagingNotification talkMessagingNotification = new TalkMessagingNotification(parcel);
                ((SimpleMessageNotification) talkMessagingNotification).A00 = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                talkMessagingNotification.A01 = AbstractC165607oQ.A0O();
                talkMessagingNotification.A00 = (Uri) C18O.A07(parcel, Uri.class);
                try {
                    serverMessageAlertFlags = (ServerMessageAlertFlags) C18O.A07(parcel, ServerMessageAlertFlags.class);
                } catch (BadParcelableException e) {
                    C18960nH.A0H("TalkMessagingNotification", "BadParcelableException when read ServerMessageAlertFlags.", e);
                    C273418w.A06(talkMessagingNotification.A01).softReport("TalkMessagingNotification", e);
                    serverMessageAlertFlags = null;
                }
                talkMessagingNotification.A02 = serverMessageAlertFlags;
                loggingData2 = talkMessagingNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                C24750yX.A0G(parcel, 0);
                UriNotification uriNotification = new UriNotification(parcel);
                String string37 = parcel.readString();
                if (string37 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                uriNotification.A05 = string37;
                String string38 = parcel.readString();
                if (string38 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                uriNotification.A01 = string38;
                String string39 = parcel.readString();
                if (string39 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                uriNotification.A04 = string39;
                String string40 = parcel.readString();
                if (string40 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                uriNotification.A06 = string40;
                String string41 = parcel.readString();
                if (string41 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                uriNotification.A02 = string41;
                uriNotification.A03 = parcel.readString();
                uriNotification.A07 = C51T.A0L(parcel);
                Parcelable parcelableA073 = C18O.A07(parcel, ServerMessageAlertFlags.class);
                if (parcelableA073 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                uriNotification.A00 = (ServerMessageAlertFlags) parcelableA073;
                loggingData2 = uriNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                String strA157 = AbstractC165627oS.A15(parcel);
                String string42 = parcel.readString();
                String string43 = parcel.readString();
                String string44 = parcel.readString();
                boolean zA1S6 = C18P.A1S(parcel);
                PushProperty pushProperty2 = (PushProperty) C18O.A07(parcel, BackgroundAccountNotification.class);
                C18Q.A0W(strA157, string42, string43);
                BackgroundAccountNotification backgroundAccountNotification = new BackgroundAccountNotification(EnumC83273tb.A01, pushProperty2);
                backgroundAccountNotification.A04 = strA157;
                backgroundAccountNotification.A01 = string42;
                backgroundAccountNotification.A03 = string43;
                backgroundAccountNotification.A02 = string44;
                backgroundAccountNotification.A05 = zA1S6;
                backgroundAccountNotification.A00 = pushProperty2;
                loggingData2 = backgroundAccountNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                String strA158 = AbstractC165627oS.A15(parcel);
                String string45 = parcel.readString();
                String string46 = parcel.readString();
                String string47 = parcel.readString();
                PushProperty pushProperty3 = (PushProperty) C18O.A07(parcel, BackgroundAccountReplyReminderNotification.class);
                String string48 = parcel.readString();
                AbstractC22363AkO.A1U(strA158, string45, string46, string47);
                C24750yX.A0G(string48, 6);
                BackgroundAccountReplyReminderNotification backgroundAccountReplyReminderNotification = new BackgroundAccountReplyReminderNotification(EnumC83273tb.A02, pushProperty3);
                backgroundAccountReplyReminderNotification.A05 = strA158;
                backgroundAccountReplyReminderNotification.A01 = string45;
                backgroundAccountReplyReminderNotification.A04 = string46;
                backgroundAccountReplyReminderNotification.A03 = string47;
                backgroundAccountReplyReminderNotification.A00 = pushProperty3;
                backgroundAccountReplyReminderNotification.A02 = string48;
                loggingData2 = backgroundAccountReplyReminderNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                String strA159 = AbstractC165627oS.A15(parcel);
                String string49 = parcel.readString();
                ThreadKey threadKey4 = (ThreadKey) C18O.A07(parcel, MessengerE2EEUnopenedXmaReminderNotification.class);
                String string50 = parcel.readString();
                String string51 = parcel.readString();
                PushProperty pushProperty4 = (PushProperty) C18O.A07(parcel, MessengerE2EEUnopenedXmaReminderNotification.class);
                boolean zA1S7 = C18P.A1S(parcel);
                String string52 = parcel.readString();
                AbstractC22363AkO.A1U(strA159, string49, threadKey4, string50);
                C24750yX.A0G(string51, 5);
                C24750yX.A0G(string52, 8);
                MessengerE2EEUnopenedXmaReminderNotification messengerE2EEUnopenedXmaReminderNotification = new MessengerE2EEUnopenedXmaReminderNotification(EnumC83273tb.A3D, pushProperty4);
                messengerE2EEUnopenedXmaReminderNotification.A06 = strA159;
                messengerE2EEUnopenedXmaReminderNotification.A03 = string49;
                messengerE2EEUnopenedXmaReminderNotification.A00 = threadKey4;
                messengerE2EEUnopenedXmaReminderNotification.A02 = string50;
                messengerE2EEUnopenedXmaReminderNotification.A05 = string51;
                messengerE2EEUnopenedXmaReminderNotification.A01 = pushProperty4;
                messengerE2EEUnopenedXmaReminderNotification.A08 = zA1S7;
                messengerE2EEUnopenedXmaReminderNotification.A04 = string52;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = messengerE2EEUnopenedXmaReminderNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                String strA1510 = AbstractC165627oS.A15(parcel);
                String string53 = parcel.readString();
                ThreadKey threadKey5 = (ThreadKey) C18O.A07(parcel, ReadReplyReminderNotification.class);
                PushProperty pushProperty5 = (PushProperty) C18O.A07(parcel, ReadReplyReminderNotification.class);
                String string54 = parcel.readString();
                boolean zA1S8 = C18P.A1S(parcel);
                C18Q.A0W(strA1510, string53, threadKey5);
                C24750yX.A0G(string54, 5);
                ReadReplyReminderNotification readReplyReminderNotification = new ReadReplyReminderNotification(EnumC83273tb.A3C, pushProperty5);
                readReplyReminderNotification.A04 = strA1510;
                readReplyReminderNotification.A02 = string53;
                readReplyReminderNotification.A00 = threadKey5;
                readReplyReminderNotification.A01 = pushProperty5;
                readReplyReminderNotification.A03 = string54;
                readReplyReminderNotification.A05 = zA1S8;
                loggingData2 = readReplyReminderNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                String strA1511 = AbstractC165627oS.A15(parcel);
                String string55 = parcel.readString();
                ThreadKey threadKey6 = (ThreadKey) C18O.A07(parcel, ReplyReminderDigestNotification.class);
                String string56 = parcel.readString();
                PushProperty pushProperty6 = (PushProperty) C18O.A07(parcel, ReplyReminderDigestNotification.class);
                boolean zA1S9 = C18P.A1S(parcel);
                String string57 = parcel.readString();
                AbstractC165637oT.A1P(strA1511, string55, string56);
                ReplyReminderDigestNotification replyReminderDigestNotification = new ReplyReminderDigestNotification(EnumC83273tb.A3H, pushProperty6);
                replyReminderDigestNotification.A04 = strA1511;
                replyReminderDigestNotification.A02 = string55;
                replyReminderDigestNotification.A00 = threadKey6;
                replyReminderDigestNotification.A05 = string56;
                replyReminderDigestNotification.A01 = pushProperty6;
                replyReminderDigestNotification.A07 = zA1S9;
                replyReminderDigestNotification.A03 = string57;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = replyReminderDigestNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                String strA1512 = AbstractC165627oS.A15(parcel);
                String string58 = parcel.readString();
                String string59 = parcel.readString();
                boolean zA1N2 = AnonymousClass001.A1N(parcel.readInt());
                boolean z = parcel.readInt() != 0;
                C18P.A1I(strA1512, string58);
                MessagingNotificationSurveyData messagingNotificationSurveyData = new MessagingNotificationSurveyData();
                messagingNotificationSurveyData.A02 = strA1512;
                messagingNotificationSurveyData.A00 = string58;
                messagingNotificationSurveyData.A01 = string59;
                messagingNotificationSurveyData.A03 = zA1N2;
                messagingNotificationSurveyData.A04 = z;
                loggingData2 = messagingNotificationSurveyData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                MessageReactionNotification messageReactionNotification = new MessageReactionNotification(parcel);
                Parcelable parcelableA074 = C18O.A07(parcel, Message.class);
                Preconditions.checkNotNull(parcelableA074);
                messageReactionNotification.A02 = (Message) parcelableA074;
                messageReactionNotification.A0A = C51T.A0L(parcel);
                messageReactionNotification.A07 = parcel.readString();
                messageReactionNotification.A06 = parcel.readString();
                messageReactionNotification.A08 = parcel.readString();
                messageReactionNotification.A01 = (MessengerAccountType) C18O.A07(parcel, MessengerAccountType.class);
                messageReactionNotification.A05 = null;
                messageReactionNotification.A03 = null;
                messageReactionNotification.A04 = (EnumC89274Ei) C18O.A07(parcel, EnumC89274Ei.class);
                messageReactionNotification.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = messageReactionNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                C24750yX.A0G(parcel, 0);
                MessageRequestNotification messageRequestNotification = new MessageRequestNotification(parcel);
                messageRequestNotification.A06 = parcel.readString();
                messageRequestNotification.A02 = parcel.readString();
                messageRequestNotification.A00 = ECI.A0M(parcel);
                messageRequestNotification.A08 = C51T.A0L(parcel);
                messageRequestNotification.A01 = parcel.readString();
                messageRequestNotification.A04 = parcel.readString();
                messageRequestNotification.A05 = parcel.readString();
                messageRequestNotification.A03 = parcel.readString();
                loggingData2 = messageRequestNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                String strA1513 = AbstractC165627oS.A15(parcel);
                if (!strA1513.equals("PAYMENT")) {
                    throw AnonymousClass001.A0L(strA1513);
                }
                Integer num4 = C0RG.A00;
                String string60 = parcel.readString();
                C18P.A1I(num4, string60);
                ProductExtras productExtras = new ProductExtras();
                productExtras.A00 = num4;
                productExtras.A01 = string60;
                loggingData2 = productExtras;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                M4OmnipickerParam m4OmnipickerParam = new M4OmnipickerParam();
                ImmutableList immutableListCopyOf3 = null;
                if (ECI.A03(parcel, m4OmnipickerParam) == 0) {
                    m4OmnipickerParam.A0A = null;
                } else {
                    m4OmnipickerParam.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0B = null;
                } else {
                    m4OmnipickerParam.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0C = null;
                } else {
                    m4OmnipickerParam.A0C = parcel.readString();
                }
                m4OmnipickerParam.A0D = parcel.readString();
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0E = null;
                } else {
                    m4OmnipickerParam.A0E = parcel.readString();
                }
                m4OmnipickerParam.A01 = FLD.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0F = null;
                } else {
                    m4OmnipickerParam.A0F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0G = null;
                } else {
                    m4OmnipickerParam.A0G = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0H = null;
                } else {
                    m4OmnipickerParam.A0H = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0I = null;
                } else {
                    m4OmnipickerParam.A0I = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A02 = null;
                } else {
                    m4OmnipickerParam.A02 = (MediaResource) MediaResource.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A06 = null;
                } else {
                    m4OmnipickerParam.A06 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A07 = null;
                } else {
                    m4OmnipickerParam.A07 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A08 = null;
                } else {
                    m4OmnipickerParam.A08 = AbstractC93744aC.A0W(parcel);
                }
                int iA0213 = 0;
                m4OmnipickerParam.A0O = AnonymousClass001.A1P(parcel.readInt(), 1);
                m4OmnipickerParam.A0P = C18P.A1T(parcel);
                m4OmnipickerParam.A0Q = C18P.A1T(parcel);
                m4OmnipickerParam.A0R = C18P.A1T(parcel);
                m4OmnipickerParam.A0S = C18P.A1T(parcel);
                m4OmnipickerParam.A0T = C18P.A1T(parcel);
                m4OmnipickerParam.A0U = C18P.A1T(parcel);
                m4OmnipickerParam.A0V = C18P.A1T(parcel);
                m4OmnipickerParam.A0W = C18P.A1T(parcel);
                m4OmnipickerParam.A0X = C18P.A1T(parcel);
                m4OmnipickerParam.A0Y = C18P.A1T(parcel);
                m4OmnipickerParam.A0Z = C18P.A1T(parcel);
                m4OmnipickerParam.A0a = C18P.A1T(parcel);
                m4OmnipickerParam.A0b = C18P.A1T(parcel);
                m4OmnipickerParam.A0c = C18P.A1T(parcel);
                m4OmnipickerParam.A0d = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A05 = null;
                } else {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    int i17 = parcel.readInt();
                    for (int i18 = 0; i18 < i17; i18++) {
                        mapA0w.put(parcel.readString(), parcel.readString());
                    }
                    m4OmnipickerParam.A05 = ImmutableMap.copyOf((Map) mapA0w);
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0J = null;
                } else {
                    m4OmnipickerParam.A0J = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A09 = null;
                } else {
                    m4OmnipickerParam.A09 = AbstractC93744aC.A0W(parcel);
                }
                m4OmnipickerParam.A0e = C18P.A1T(parcel);
                m4OmnipickerParam.A0f = C18P.A1T(parcel);
                m4OmnipickerParam.A0g = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A00 = null;
                } else {
                    m4OmnipickerParam.A00 = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0K = null;
                } else {
                    m4OmnipickerParam.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0L = null;
                } else {
                    m4OmnipickerParam.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A0M = null;
                } else {
                    m4OmnipickerParam.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    m4OmnipickerParam.A03 = null;
                } else {
                    int i19 = parcel.readInt();
                    ArrayList arrayListA0u9 = AnonymousClass001.A0u(i19);
                    int iA0214 = 0;
                    while (iA0214 < i19) {
                        iA0214 = C18O.A02(parcel, arrayListA0u9, iA0214);
                    }
                    m4OmnipickerParam.A03 = ImmutableList.copyOf((Collection) arrayListA0u9);
                }
                if (parcel.readInt() != 0) {
                    int i20 = parcel.readInt();
                    ArrayList arrayListA0u10 = AnonymousClass001.A0u(i20);
                    int iA0215 = 0;
                    while (iA0215 < i20) {
                        iA0215 = C18O.A02(parcel, arrayListA0u10, iA0215);
                    }
                    immutableListCopyOf3 = ImmutableList.copyOf((Collection) arrayListA0u10);
                }
                m4OmnipickerParam.A04 = immutableListCopyOf3;
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i21 = parcel.readInt();
                while (iA0213 < i21) {
                    iA0213 = C18O.A02(parcel, hashSetA0x8, iA0213);
                }
                m4OmnipickerParam.A0N = Collections.unmodifiableSet(hashSetA0x8);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = m4OmnipickerParam;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                int iA014 = ECI.A01(parcel);
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA014);
                for (int i22 = 0; i22 != iA014; i22++) {
                    linkedHashMap.put(parcel.readString(), Boolean.valueOf(C18P.A1S(parcel)));
                }
                SecondaryOmnipickerComponentExtras secondaryOmnipickerComponentExtras = new SecondaryOmnipickerComponentExtras();
                secondaryOmnipickerComponentExtras.A00 = linkedHashMap;
                loggingData2 = secondaryOmnipickerComponentExtras;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                OneTraceInfo oneTraceInfo = new OneTraceInfo();
                if (ECI.A03(parcel, oneTraceInfo) == 0) {
                    oneTraceInfo.A00 = null;
                } else {
                    oneTraceInfo.A00 = parcel.readString();
                }
                oneTraceInfo.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                oneTraceInfo.A02 = C18P.A0j(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = oneTraceInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                C24750yX.A0G(parcel, 0);
                PageAboutInputParams pageAboutInputParams = new PageAboutInputParams();
                pageAboutInputParams.A00 = ECI.A0M(parcel);
                pageAboutInputParams.A02 = parcel.readString();
                pageAboutInputParams.A01 = parcel.readString();
                loggingData2 = pageAboutInputParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = loggingData2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                CheckConfirmationCodeParams checkConfirmationCodeParams = new CheckConfirmationCodeParams();
                checkConfirmationCodeParams.A02 = parcel.readString();
                checkConfirmationCodeParams.A03 = parcel.readString();
                checkConfirmationCodeParams.A01 = parcel.readString();
                checkConfirmationCodeParams.A00 = (InstagramUserInfo) C18O.A07(parcel, InstagramUserInfo.class);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = checkConfirmationCodeParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                CheckConfirmationCodeResult checkConfirmationCodeResult = new CheckConfirmationCodeResult();
                checkConfirmationCodeResult.A02 = parcel.readString();
                checkConfirmationCodeResult.A00 = (RecoveredAccount) C18O.A07(parcel, RecoveredAccount.class);
                checkConfirmationCodeResult.A01 = (RecoveredAccount) C18O.A07(parcel, RecoveredAccount.class);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = checkConfirmationCodeResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                ConfirmPhoneMethod$Params confirmPhoneMethod$Params = new ConfirmPhoneMethod$Params();
                confirmPhoneMethod$Params.A00 = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageMusicSticker = confirmPhoneMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f1663$t) {
            case 0:
                return new MontageFeedbackPoll[i];
            case 1:
                return new MontageFeedbackPoll.LoggingData[i];
            case 2:
                return new MontageFeedbackPollOption[i];
            case 3:
                return new MontageFundraiserSticker[i];
            case 4:
                return new MontageLinkSticker[i];
            case 5:
                return new MontageMusicSticker[i];
            case 6:
                return new MontageReactionSticker[i];
            case 7:
                return new MontageReshareContentSticker[i];
            case 8:
                return new MontageSliderSticker[i];
            case 9:
                return new MontageStickerAnimationAsset[i];
            case 10:
                return new MontageTagSticker[i];
            case 11:
                return new MontageStoryLocationData[i];
            case 12:
                return new MontageXRaySmartFeature[i];
            case 13:
                return new EffectVideoPreviewData[i];
            case 14:
                return new EffectVideoThumbnailData[i];
            case 15:
                return new MessengerStoriesFailedToUploadNotification[i];
            case 16:
                return new MessengerStoriesNotification[i];
            case 17:
                return new PendingMontageCard[i];
            case 18:
                return new MusicStickerPickerUiState[i];
            case 19:
                return new MusicStickerViewerPopupUiState[i];
            case 20:
                return new MontageBackgroundColor[i];
            case 21:
                return new MontageMessageReactionViewModel[i];
            case 22:
                return new MontageViewerPageFragmentModel[i];
            case 23:
                return new ReboundHorizontalScrollView.SavedState[i];
            case 24:
                return new AiSearchCitationContextMenuArgs[i];
            case 25:
                return new ThreadViewDisableProfileImgParamsMetadata[i];
            case 26:
                return new ThreadViewQuickReplyTrayParamsMetadata[i];
            case 27:
                return new MessageReactorsParams[i];
            case 28:
                return new PhoneNumberContextMenuArgs[i];
            case 29:
                return new MessengerAccountSwitchUiInfo[i];
            case 30:
                return new AutomatedResponseAttachmentModel[i];
            case 31:
                return new AutomatedResponseButtonModel[i];
            case 32:
                return new AutomatedResponseCustomQuestionListModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new AutomatedResponseCustomQuestionModel[i];
            case 34:
                return new AutomatedResponseCustomQuestionSettingModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new BusinessInboxComposerTopSheetOpenParams[i];
            case 36:
                return new BusinessInboxPlacedOrder[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new SavedRepliesKeyboardOpenParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new SavedReplyItem[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new HomeDrawerSwipeStateController$DrawerSwipeAction[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new AdsCreationDrawerFolderKey[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new AiCreationDrawerFolderKey[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new AiHomeDrawerFolderKey[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C0160x78af752d[i];
            case 44:
                return new C0161x3417c634[i];
            case 45:
                return new CommunityDrawerFolderKey[i];
            case 46:
                return new DiscoverPublicChannelsDrawerFolderKey[i];
            case 47:
                return new DrawerSnippetInfo[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new PlaceholderDrawerFolderKey[i];
            case 49:
                return new PublicChannelsInvitesDrawerFolderKey[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new SettingsFolderKey[i];
            case 51:
                return new ShortcutFolderKey[i];
            case 52:
                return new SpecialDrawerFolderKey[i];
            case 53:
                return new TakenDownCommunityDrawerFolderKey[i];
            case 54:
                return new TravelDrawerFolderKey[i];
            case 55:
                return new ContactPickerParams[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new NeueNuxLearnMoreViewModel[i];
            case 57:
                return new DirectMessageStorySeenNotification[i];
            case 58:
                return new FailedToSendMessageNotification[i];
            case 59:
                return new FriendInstallNotification[i];
            case 60:
                return new JoinRequestNotification[i];
            case 61:
                return new LoggedOutMessageNotification[i];
            case 62:
                return new MessengerAFSCanceledDSNotification[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new MessengerAFSLinkingBothSubscribedNotification[i];
            case 64:
                return new C0163x36899426[i];
            case 65:
                return new C0164x66ac6148[i];
            case 66:
                return new MessengerAFSMultipleSubscriptionVariablePricingNotification[i];
            case 67:
                return new MessengerAFSStandardUnlinkingNotification[i];
            case 68:
                return new C0165x73e6f26b[i];
            case 69:
                return new MessengerAFSUpgradeDeviceSettingNotification[i];
            case 70:
                return new MessengerAFSYouthShouldCancelSubscriptionNotification[i];
            case 71:
                return new MessengerChatEncouragementNotification[i];
            case 72:
                return new MessengerFbPayReferralExpirationNotification[i];
            case 73:
                return new MessengerMessageReminderNotification[i];
            case 74:
                return new MessengerSupportInboxNotification[i];
            case 75:
                return new MultipleAccountsNewMessagesNotification[i];
            case 76:
                return new PageAdminIncomingCallNotification[i];
            case 77:
                return new PageMessageAggregatedReminderNotification[i];
            case 78:
                return new PaymentNotification[i];
            case 79:
                return new SimpleMessageNotification[i];
            case 80:
                return new SparkArTestEffectInCallNotification[i];
            case 81:
                return new StaleNotification[i];
            case 82:
                return new TalkMessagingNotification[i];
            case 83:
                return new UriNotification[i];
            case 84:
                return new BackgroundAccountNotification[i];
            case 85:
                return new BackgroundAccountReplyReminderNotification[i];
            case 86:
                return new MessengerE2EEUnopenedXmaReminderNotification[i];
            case 87:
                return new ReadReplyReminderNotification[i];
            case 88:
                return new ReplyReminderDigestNotification[i];
            case 89:
                return new MessagingNotificationSurveyData[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new MessageReactionNotification[i];
            case 91:
                return new MessageRequestNotification[i];
            case 92:
                return new ProductExtras[i];
            case 93:
                return new M4OmnipickerParam[i];
            case 94:
                return new SecondaryOmnipickerComponentExtras[i];
            case 95:
                return new OneTraceInfo[i];
            case 96:
                return new PageAboutInputParams[i];
            case 97:
                return new CheckConfirmationCodeParams[i];
            case 98:
                return new CheckConfirmationCodeResult[i];
            case 99:
                return new ConfirmPhoneMethod$Params[i];
            default:
                return C18N.A1Z();
        }
    }
}
