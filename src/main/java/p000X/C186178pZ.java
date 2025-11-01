package p000X;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.server.FetchContactsResult;
import com.facebook.contacts.server.FetchMultipleContactsByFbidParams;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.http.observer.AdaptiveParameter;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.handlers.initparams.OnWelcomeMessageReceivedSendMessageParamsMetadata;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.badging.logging.ThreadReadStats;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.deliveryreceipt.RowReceiptParticipant;
import com.facebook.messaging.dma.initparams.metadataprovider.model.DmaConsentMetadata;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageReactions;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.mms.MmsData;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.montage.composer.model.CameraPreviewConfig;
import com.facebook.messaging.montage.composer.model.MentionReshareModel;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageBloksSticker;
import com.facebook.messaging.montage.model.cards.MontageChannelSticker;
import com.facebook.messaging.montage.model.cards.MontageCommunitySticker;
import com.facebook.messaging.montage.model.cards.MontageEventsSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFundraiserSticker;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageResharedFbShortsSticker;
import com.facebook.messaging.montage.model.cards.MontageSliderSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.montage.model.montageattribution.EntityWithImage;
import com.facebook.messaging.montage.model.montageattribution.Image;
import com.facebook.messaging.montage.model.montageattribution.ImageAtRange;
import com.facebook.messaging.montage.model.montagereactions.MontageReactions;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.MinPrimarySortKeyParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.PromptToTopParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableComposerParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableTitleParamsMetadata;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionDetailsModel;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsResult;
import com.facebook.messaging.threadview.initparams.metadataprovider.navigationtrigger.model.NavigationTriggerMetadata;
import com.facebook.messaging.threadview.initparams.metadataprovider.rtc.model.RtcMetadata;
import com.facebook.messaging.threadview.initparams.metadataprovider.threadviewsource.model.ThreadViewSourceMetadata;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.snippet.model.MessageRequestsSnippet;
import com.facebook.messaginginblue.mtv.threadview.initparams.MibThreadInitParamsMetadata;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.presence.model.PresenceItem;
import com.facebook.presence.model.PresenceList;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.push.constants.PushProperty;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.rtc.fragments.statusbar.CallStatusBarViewState;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.stickers.service.models.FetchStickersParams;
import com.facebook.stickers.service.models.FetchStickersResult;
import com.facebook.user.model.UserPhoneNumber;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8pZ */
/* loaded from: classes5.dex */
public final class C186178pZ implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f397$t;

    public C186178pZ(int i) {
        this.f397$t = i;
    }

    public static final OnWelcomeMessageReceivedSendMessageParamsMetadata A00(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = OnWelcomeMessageReceivedSendMessageParamsMetadata.CREATOR;
        String string = parcel.readString();
        OnWelcomeMessageReceivedSendMessageParamsMetadata onWelcomeMessageReceivedSendMessageParamsMetadata = new OnWelcomeMessageReceivedSendMessageParamsMetadata();
        onWelcomeMessageReceivedSendMessageParamsMetadata.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return onWelcomeMessageReceivedSendMessageParamsMetadata;
    }

    public static final MinPrimarySortKeyParamsMetadata A01(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = MinPrimarySortKeyParamsMetadata.CREATOR;
        Long lA0a = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
        MinPrimarySortKeyParamsMetadata minPrimarySortKeyParamsMetadata = new MinPrimarySortKeyParamsMetadata();
        minPrimarySortKeyParamsMetadata.A00 = lA0a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return minPrimarySortKeyParamsMetadata;
    }

    public static final PromptToTopParamsMetadata A02(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = PromptToTopParamsMetadata.CREATOR;
        boolean zA1S = C18P.A1S(parcel);
        PromptToTopParamsMetadata promptToTopParamsMetadata = new PromptToTopParamsMetadata();
        promptToTopParamsMetadata.A00 = zA1S;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return promptToTopParamsMetadata;
    }

    public static final ThreadViewDisableComposerParamsMetadata A03(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = ThreadViewDisableComposerParamsMetadata.CREATOR;
        boolean zA1S = C18P.A1S(parcel);
        ThreadViewDisableComposerParamsMetadata threadViewDisableComposerParamsMetadata = new ThreadViewDisableComposerParamsMetadata();
        threadViewDisableComposerParamsMetadata.A00 = zA1S;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadViewDisableComposerParamsMetadata;
    }

    public static final ThreadViewDisableTitleParamsMetadata A04(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = ThreadViewDisableTitleParamsMetadata.CREATOR;
        boolean zA1S = C18P.A1S(parcel);
        ThreadViewDisableTitleParamsMetadata threadViewDisableTitleParamsMetadata = new ThreadViewDisableTitleParamsMetadata();
        threadViewDisableTitleParamsMetadata.A00 = zA1S;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadViewDisableTitleParamsMetadata;
    }

    public static final RtcMetadata A05(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        AnonymousClass289 anonymousClass289 = RtcMetadata.A06;
        boolean zA1S = C18P.A1S(parcel);
        boolean zA1S2 = C18P.A1S(parcel);
        boolean zA1S3 = C18P.A1S(parcel);
        String string = parcel.readString();
        boolean zA1S4 = C18P.A1S(parcel);
        boolean zA1S5 = C18P.A1S(parcel);
        RtcMetadata rtcMetadata = new RtcMetadata();
        rtcMetadata.A05 = zA1S;
        rtcMetadata.A02 = zA1S2;
        rtcMetadata.A04 = zA1S3;
        rtcMetadata.A00 = string;
        rtcMetadata.A03 = zA1S4;
        rtcMetadata.A01 = zA1S5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rtcMetadata;
    }

    public static ThreadViewParams A06(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        ThreadViewParams threadViewParams = new ThreadViewParams();
        Parcelable parcelableA07 = C18O.A07(parcel, ThreadKey.class);
        if (parcelableA07 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        threadViewParams.A08 = (ThreadKey) parcelableA07;
        threadViewParams.A0C = (ThreadViewMessagesInitParams) C18O.A07(parcel, ThreadViewMessagesInitParams.class);
        Serializable serializable = parcel.readSerializable();
        if (serializable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        threadViewParams.A0E = (EnumC28021Bz) serializable;
        threadViewParams.A09 = (NavigationTrigger) C18O.A07(parcel, NavigationTrigger.class);
        threadViewParams.A0A = (MessageDeepLinkInfo) C18O.A07(parcel, MessageDeepLinkInfo.class);
        threadViewParams.A02 = parcel.readInt();
        threadViewParams.A0f = C51T.A0L(parcel);
        threadViewParams.A0k = C51T.A0L(parcel);
        threadViewParams.A04 = parcel.readLong();
        threadViewParams.A0Y = C51T.A0L(parcel);
        threadViewParams.A0X = C51T.A0L(parcel);
        threadViewParams.A0Z = C51T.A0L(parcel);
        threadViewParams.A0a = C51T.A0L(parcel);
        threadViewParams.A0d = C51T.A0L(parcel);
        threadViewParams.A06 = parcel.readLong();
        threadViewParams.A0D = (FKV) parcel.readSerializable();
        threadViewParams.A0W = C51T.A0L(parcel);
        threadViewParams.A0G = parcel.readString();
        threadViewParams.A0F = (ThreadPreviewParams) C18O.A07(parcel, ThreadPreviewParams.class);
        threadViewParams.A0B = (ThreadAndMaybeMessage) C18O.A07(parcel, ThreadAndMaybeMessage.class);
        threadViewParams.A0c = C51T.A0L(parcel);
        threadViewParams.A0P = parcel.readString();
        threadViewParams.A0Q = parcel.readString();
        threadViewParams.A07 = parcel.readLong();
        threadViewParams.A0b = C51T.A0L(parcel);
        threadViewParams.A01 = parcel.readInt();
        threadViewParams.A0I = parcel.readString();
        threadViewParams.A0J = parcel.readString();
        threadViewParams.A0K = parcel.readString();
        threadViewParams.A0M = parcel.readString();
        threadViewParams.A0L = parcel.readString();
        threadViewParams.A0N = parcel.readString();
        threadViewParams.A0O = parcel.readString();
        ArrayList arrayListA0p = C18O.A0p(parcel, String.class);
        if (!(arrayListA0p instanceof List)) {
            arrayListA0p = null;
        }
        threadViewParams.A0U = arrayListA0p;
        ArrayList arrayListA0p2 = C18O.A0p(parcel, String.class);
        threadViewParams.A0T = arrayListA0p2 instanceof List ? arrayListA0p2 : null;
        threadViewParams.A0j = C51T.A0L(parcel);
        threadViewParams.A0S = parcel.readString();
        threadViewParams.A0h = C51T.A0L(parcel);
        threadViewParams.A0R = parcel.readString();
        threadViewParams.A00 = parcel.readInt();
        threadViewParams.A05 = parcel.readLong();
        threadViewParams.A03 = parcel.readLong();
        threadViewParams.A0e = C51T.A0L(parcel);
        threadViewParams.A0i = C51T.A0L(parcel);
        threadViewParams.A0H = parcel.readString();
        threadViewParams.A0g = C51T.A0L(parcel);
        threadViewParams.A0V = C51T.A0L(parcel);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadViewParams;
    }

    public static final MibThreadInitParamsMetadata A07(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = MibThreadInitParamsMetadata.CREATOR;
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        long j = parcel.readLong();
        MK5 mk5ValueOf = MK5.valueOf(parcel.readString());
        boolean zA1S = C18P.A1S(parcel);
        boolean zA1S2 = C18P.A1S(parcel);
        boolean zA1S3 = C18P.A1S(parcel);
        boolean zA1S4 = C18P.A1S(parcel);
        boolean zA1S5 = C18P.A1S(parcel);
        ImmutableMap immutableMap = (ImmutableMap) parcel.readSerializable();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        EnumC198429Yx enumC198429YxValueOf = parcel.readInt() == 0 ? null : EnumC198429Yx.valueOf(parcel.readString());
        boolean zA1S6 = C18P.A1S(parcel);
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        boolean zA1S7 = C18P.A1S(parcel);
        boolean zA1S8 = C18P.A1S(parcel);
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        boolean zA1S9 = C18P.A1S(parcel);
        boolean zA1S10 = C18P.A1S(parcel);
        String string11 = parcel.readString();
        String string12 = parcel.readString();
        C18P.A1I(string, string2);
        C24750yX.A0G(mk5ValueOf, 5);
        C24750yX.A0G(string6, 16);
        MibThreadInitParamsMetadata mibThreadInitParamsMetadata = new MibThreadInitParamsMetadata();
        mibThreadInitParamsMetadata.A09 = string;
        mibThreadInitParamsMetadata.A06 = string2;
        mibThreadInitParamsMetadata.A0A = string3;
        mibThreadInitParamsMetadata.A00 = j;
        mibThreadInitParamsMetadata.A01 = mk5ValueOf;
        mibThreadInitParamsMetadata.A0I = zA1S;
        mibThreadInitParamsMetadata.A0H = zA1S2;
        mibThreadInitParamsMetadata.A0L = zA1S3;
        mibThreadInitParamsMetadata.A0N = zA1S4;
        mibThreadInitParamsMetadata.A0K = zA1S5;
        mibThreadInitParamsMetadata.A03 = immutableMap;
        mibThreadInitParamsMetadata.A0F = string4;
        mibThreadInitParamsMetadata.A0D = string5;
        mibThreadInitParamsMetadata.A02 = enumC198429YxValueOf;
        mibThreadInitParamsMetadata.A0M = zA1S6;
        mibThreadInitParamsMetadata.A04 = string6;
        mibThreadInitParamsMetadata.A0C = string7;
        mibThreadInitParamsMetadata.A0E = string8;
        mibThreadInitParamsMetadata.A0G = zA1S7;
        mibThreadInitParamsMetadata.A0O = zA1S8;
        mibThreadInitParamsMetadata.A08 = string9;
        mibThreadInitParamsMetadata.A07 = string10;
        mibThreadInitParamsMetadata.A0J = zA1S9;
        mibThreadInitParamsMetadata.A0P = zA1S10;
        mibThreadInitParamsMetadata.A0B = string11;
        mibThreadInitParamsMetadata.A05 = string12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mibThreadInitParamsMetadata;
    }

    public static Object A08(Parcel parcel) {
        Integer num;
        Integer num2;
        C24750yX.A0G(parcel, 0);
        AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
        boolean zA1S = C18P.A1S(parcel);
        boolean zA1S2 = C18P.A1S(parcel);
        boolean zA1S3 = C18P.A1S(parcel);
        boolean zA1S4 = C18P.A1S(parcel);
        EnumC28021Bz enumC28021BzValueOf = parcel.readInt() == 0 ? null : EnumC28021Bz.valueOf(parcel.readString());
        C74E c74eValueOf = C74E.valueOf(parcel.readString());
        boolean zA1S5 = C18P.A1S(parcel);
        if (parcel.readInt() == 0) {
            num = null;
        } else {
            String string = parcel.readString();
            if (string.equals("META_AI_BOOKMARK")) {
                num = C0RG.A00;
            } else if (string.equals("META_AI_FAB")) {
                num = C0RG.A01;
            } else if (string.equals("META_AI_TAB")) {
                num = C0RG.A0C;
            } else if (string.equals("INTERSTITIAL_QP")) {
                num = C0RG.A0N;
            } else {
                if (!string.equals("GROUPS_UGC_NULL_STATE")) {
                    throw AnonymousClass001.A0L(string);
                }
                num = C0RG.A0Y;
            }
        }
        boolean zA1S6 = C18P.A1S(parcel);
        boolean zA1S7 = C18P.A1S(parcel);
        boolean zA1S8 = C18P.A1S(parcel);
        boolean zA1S9 = C18P.A1S(parcel);
        boolean zA1S10 = C18P.A1S(parcel);
        Long lA0a = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
        boolean zA1S11 = C18P.A1S(parcel);
        boolean zA1S12 = C18P.A1S(parcel);
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        boolean zA1S13 = C18P.A1S(parcel);
        boolean zA1S14 = C18P.A1S(parcel);
        boolean zA1S15 = C18P.A1S(parcel);
        boolean zA1S16 = C18P.A1S(parcel);
        boolean zA1S17 = C18P.A1S(parcel);
        boolean zA1S18 = C18P.A1S(parcel);
        boolean zA1S19 = C18P.A1S(parcel);
        boolean zA1S20 = C18P.A1S(parcel);
        if (parcel.readInt() == 0) {
            num2 = null;
        } else {
            String string6 = parcel.readString();
            if (string6.equals(AbstractC93724aA.A00(755))) {
                num2 = C0RG.A00;
            } else {
                if (!string6.equals(AbstractC93724aA.A00(601))) {
                    throw AnonymousClass001.A0L(string6);
                }
                num2 = C0RG.A01;
            }
        }
        Integer numA0W = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
        Long lA0a2 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        boolean zA1S21 = C18P.A1S(parcel);
        Integer numA0W2 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
        boolean zA1S22 = C18P.A1S(parcel);
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        boolean zA1S23 = C18P.A1S(parcel);
        boolean zA1S24 = C18P.A1S(parcel);
        boolean zA1S25 = C18P.A1S(parcel);
        boolean zA1S26 = C18P.A1S(parcel);
        boolean zA1S27 = C18P.A1S(parcel);
        boolean zA1S28 = C18P.A1S(parcel);
        boolean zA1S29 = C18P.A1S(parcel);
        String string9 = parcel.readString();
        boolean zA1S30 = C18P.A1S(parcel);
        boolean zA1S31 = C18P.A1S(parcel);
        boolean zA1S32 = C18P.A1S(parcel);
        Integer numA0W3 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) C18O.A07(parcel, ThreadViewAiBotParamsMetadata.class);
        boolean zA1S33 = C18P.A1S(parcel);
        boolean zA1S34 = C18P.A1S(parcel);
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = new ThreadViewAiBotParamsMetadata(enumC28021BzValueOf, c74eValueOf, threadThemeInfo, num, num2, numA0W, numA0W2, numA0W3, parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null, lA0a, lA0a2, string2, string3, string4, string5, string7, string8, string9, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), arrayListCreateStringArrayList, zA1S, zA1S2, zA1S3, zA1S4, zA1S5, zA1S6, zA1S7, zA1S8, zA1S9, zA1S10, zA1S11, zA1S12, zA1S13, zA1S14, zA1S15, zA1S16, zA1S17, zA1S18, zA1S19, zA1S20, zA1S21, zA1S22, zA1S23, zA1S24, zA1S25, zA1S26, zA1S27, zA1S28, zA1S29, zA1S30, zA1S31, zA1S32, zA1S33, zA1S34, C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
        synchronized (AnonymousClass085.A00) {
        }
        return threadViewAiBotParamsMetadata;
    }

    public static Object A09(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0a = true;
        C6HZ c6hz = C6HZ.A05;
        builder.A0A = c6hz;
        C6HU c6hu = C6HU.A04;
        builder.A0B = c6hu;
        builder.A0R = C17700kr.A00;
        EnumC131556Ha enumC131556Ha = EnumC131556Ha.A05;
        builder.A07 = enumC131556Ha;
        builder.A0Q = AbstractC16250gj.A1H(enumC131556Ha, EnumC131556Ha.A09);
        C6HY c6hy = C6HY.A02;
        builder.A0D = c6hy;
        MediaPickerEnvironment mediaPickerEnvironment = MediaPickerEnvironment.A0Q;
        builder.A02 = mediaPickerEnvironment;
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C24750yX.A0C(regularImmutableSet);
        builder.A0J = regularImmutableSet;
        builder.A09 = EnumC131566Hd.A03;
        builder.A0U = true;
        builder.A0H = C18N.A0c();
        builder.A0S = C142426lR.A00;
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        builder.A0I = immutableMap;
        C6HY c6hy2 = (C6HY) C51T.A06(parcel, C6HY.class);
        if (c6hy2 == null) {
            c6hy2 = c6hy;
        }
        builder.A0D = c6hy2;
        builder.A0E = (C6HV) C51T.A06(parcel, C6HV.class);
        builder.A0Y = C51T.A0L(parcel);
        builder.A0Z = C51T.A0L(parcel);
        builder.A0a = C51T.A0L(parcel);
        C6HZ c6hz2 = (C6HZ) C51T.A06(parcel, C6HZ.class);
        if (c6hz2 == null) {
            c6hz2 = c6hz;
        }
        builder.A0A = c6hz2;
        builder.A0R = C51T.A02(parcel, C6HZ.class);
        EnumC131556Ha enumC131556Ha2 = (EnumC131556Ha) C51T.A06(parcel, EnumC131556Ha.class);
        if (enumC131556Ha2 == null) {
            enumC131556Ha2 = EnumC131556Ha.A04;
        }
        builder.A07 = enumC131556Ha2;
        builder.A0Q = C51T.A02(parcel, EnumC131556Ha.class);
        MediaPickerEnvironment mediaPickerEnvironment2 = (MediaPickerEnvironment) C18O.A07(parcel, MediaPickerEnvironment.class);
        if (mediaPickerEnvironment2 == null) {
            mediaPickerEnvironment2 = mediaPickerEnvironment;
        }
        builder.A02 = mediaPickerEnvironment2;
        builder.A0G = (MediaResource) C18O.A07(parcel, MediaResource.class);
        builder.A04 = (Message) C18O.A07(parcel, Message.class);
        builder.A05 = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
        builder.A0P = parcel.readString();
        builder.A0W = C51T.A0L(parcel);
        C6HU c6hu2 = (C6HU) C51T.A06(parcel, C6HU.class);
        if (c6hu2 == null) {
            c6hu2 = c6hu;
        }
        builder.A0B = c6hu2;
        builder.A00 = (Uri) C18O.A07(parcel, Uri.class);
        builder.A0C = (MentionReshareModel) C18O.A07(parcel, MentionReshareModel.class);
        builder.A0V = C51T.A0L(parcel);
        builder.A06 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
        builder.A0O = parcel.readString();
        builder.A03 = (Message) C18O.A07(parcel, Message.class);
        builder.A0J = ImmutableSet.A08(C51T.A02(parcel, EnumC84593wU.class));
        Enum enumA06 = C51T.A06(parcel, EnumC131566Hd.class);
        if (enumA06 == null) {
            throw AnonymousClass001.A0O();
        }
        builder.A09 = (EnumC131566Hd) enumA06;
        builder.A08 = (CameraPreviewConfig) C18O.A07(parcel, CameraPreviewConfig.class);
        builder.A0U = C51T.A0L(parcel);
        ArrayList arrayListA0p = C18O.A0p(parcel, Layer.class);
        C24750yX.A0K(arrayListA0p, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.messaging.photos.editing.layer.Layer>");
        builder.A0H = ImmutableList.copyOf((Collection) arrayListA0p);
        builder.A0X = C51T.A0L(parcel);
        builder.A01 = (HighlightsMomentData) C18O.A07(parcel, HighlightsMomentData.class);
        builder.A0I = C51T.A04(parcel);
        builder.A0F = (MontageFeedbackOverlay) C18O.A07(parcel, MontageFeedbackOverlay.class);
        builder.A0c = C51T.A0L(parcel);
        synchronized (AnonymousClass085.A00) {
        }
        return builder;
    }

    public static Object A0A(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        MontageFeedbackPoll montageFeedbackPoll = (MontageFeedbackPoll) (parcel.readInt() == 0 ? null : MontageFeedbackPoll.CREATOR.createFromParcel(parcel));
        Object objCreateFromParcel = parcel.readInt() != 0 ? MontageReactionSticker.CREATOR.createFromParcel(parcel) : null;
        MontageSliderSticker montageSliderSticker = (MontageSliderSticker) C18O.A07(parcel, MontageFeedbackOverlay.class);
        MontageEventsSticker montageEventsSticker = (MontageEventsSticker) C18O.A07(parcel, MontageFeedbackOverlay.class);
        MontageLinkSticker montageLinkSticker = (MontageLinkSticker) C18O.A07(parcel, MontageFeedbackOverlay.class);
        MontageFundraiserSticker montageFundraiserSticker = (MontageFundraiserSticker) C18O.A07(parcel, MontageFeedbackOverlay.class);
        MontageReshareContentSticker montageReshareContentSticker = (MontageReshareContentSticker) C18O.A07(parcel, MontageFeedbackOverlay.class);
        MontageTagSticker montageTagSticker = (MontageTagSticker) C18O.A07(parcel, MontageFeedbackOverlay.class);
        MontageFeedbackOverlay montageFeedbackOverlay = new MontageFeedbackOverlay((MontageAddYoursSticker) C18O.A07(parcel, MontageFeedbackOverlay.class), (MontageBloksSticker) C18O.A07(parcel, MontageFeedbackOverlay.class), (MontageChannelSticker) C18O.A07(parcel, MontageFeedbackOverlay.class), (MontageCommunitySticker) C18O.A07(parcel, MontageFeedbackOverlay.class), montageEventsSticker, montageFeedbackPoll, montageFundraiserSticker, montageLinkSticker, (MontageMusicSticker) C18O.A07(parcel, MontageFeedbackOverlay.class), (MontageReactionSticker) objCreateFromParcel, montageReshareContentSticker, (MontageResharedFbShortsSticker) C18O.A07(parcel, MontageFeedbackOverlay.class), montageSliderSticker, montageTagSticker);
        synchronized (AnonymousClass085.A00) {
        }
        return montageFeedbackOverlay;
    }

    public static Object A0B(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        C5I4 c5i4 = PushInfraMetaData.A0G;
        String string = parcel.readString();
        Long lA0a = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        Long lA0a2 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
        Long lA0a3 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
        String string9 = parcel.readString();
        PushInfraMetaData pushInfraMetaData = new PushInfraMetaData(lA0a, lA0a2, lA0a3, parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() != 0 ? C18O.A0a(parcel) : null, string, string2, string3, string4, string5, string6, string7, string8, string9, parcel.readString(), parcel.readString());
        synchronized (AnonymousClass085.A00) {
        }
        return pushInfraMetaData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable videoPlayerParams;
        switch (this.f397$t) {
            case 0:
                videoPlayerParams = new ContextChain(parcel);
                break;
            case 1:
                videoPlayerParams = new Contact(parcel);
                break;
            case 2:
                videoPlayerParams = new FetchContactsResult(parcel);
                break;
            case 3:
                videoPlayerParams = new FetchMultipleContactsByFbidParams(parcel);
                break;
            case 4:
                videoPlayerParams = new FirstPartySsoSessionInfo(parcel);
                break;
            case 5:
                videoPlayerParams = new SsoSource(parcel);
                break;
            case 6:
                videoPlayerParams = new GraphQLResult(parcel);
                break;
            case 7:
                videoPlayerParams = new AdaptiveParameter(parcel);
                break;
            case 8:
                videoPlayerParams = new LoggingConfiguration(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), AnonymousClass001.A1P(parcel.readInt(), 1), C18P.A1T(parcel));
                break;
            case 9:
                videoPlayerParams = A00(parcel);
                break;
            case 10:
                videoPlayerParams = MsgrGenAiImagineIntentFeature.valueOf(AbstractC165627oS.A15(parcel));
                break;
            case 11:
                videoPlayerParams = new ImageAttachmentData(parcel);
                break;
            case 12:
                videoPlayerParams = new ImageAttachmentUris(parcel);
                break;
            case 13:
                C24750yX.A0G(parcel, 0);
                ThreadReadStats threadReadStats = new ThreadReadStats();
                threadReadStats.A02 = parcel.readInt();
                threadReadStats.A03 = parcel.readInt();
                threadReadStats.A04 = parcel.readInt();
                threadReadStats.A05 = parcel.readInt();
                threadReadStats.A00 = parcel.readInt();
                threadReadStats.A01 = parcel.readInt();
                videoPlayerParams = threadReadStats;
                break;
            case 14:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new AdCallToAction(parcel);
                break;
            case 15:
                videoPlayerParams = new InboxAdsData(parcel);
                break;
            case 16:
                videoPlayerParams = new InboxAdsImage(parcel);
                break;
            case 17:
                videoPlayerParams = new InboxAdsMediaInfo(parcel);
                break;
            case 18:
                C24750yX.A0G(parcel, 0);
                PlatformRefParams platformRefParams = new PlatformRefParams();
                platformRefParams.A00 = parcel.readString();
                platformRefParams.A01 = parcel.readString();
                platformRefParams.A02 = parcel.readString();
                platformRefParams.A03 = parcel.readString();
                videoPlayerParams = platformRefParams;
                break;
            case 19:
                videoPlayerParams = CommunityNewBadgeStatus.valueOf(AbstractC165627oS.A15(parcel));
                break;
            case 20:
                videoPlayerParams = new MigComposerColorTheme(parcel);
                break;
            case 21:
                videoPlayerParams = new ThreadSummaryDataModel(parcel);
                break;
            case 22:
                videoPlayerParams = new RowReceiptParticipant(parcel);
                break;
            case 23:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = DmaConsentMetadata.CREATOR;
                videoPlayerParams = new DmaConsentMetadata(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
                break;
            case 24:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new MediaPickerEnvironment(parcel);
                break;
            case 25:
                videoPlayerParams = new AdminMessageCta(parcel);
                break;
            case 26:
                videoPlayerParams = new Message(parcel);
                break;
            case 27:
                videoPlayerParams = new MessageReactions(parcel);
                break;
            case 28:
                videoPlayerParams = new MessageRepliedTo(parcel);
                break;
            case 29:
                videoPlayerParams = new MessagesCollection(parcel);
                break;
            case 30:
                videoPlayerParams = new Publicity(parcel);
                break;
            case 31:
                videoPlayerParams = new ReactionMetaData(parcel);
                break;
            case 32:
                videoPlayerParams = new MmsData(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                videoPlayerParams = new SendError(parcel);
                break;
            case 34:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = ShareMedia.Type.A00.get(parcel.readInt());
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new GroupThreadAssociatedFbGroup(parcel);
                break;
            case 36:
                videoPlayerParams = new ThreadConnectivityData(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new ThreadCriteria(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new ThreadUpdate(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A09(parcel);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0G(parcel, 0);
                C6HY c6hy = (C6HY) C51T.A06(parcel, C6HY.class);
                if (c6hy == null) {
                    c6hy = C6HY.A02;
                }
                C6HV c6hv = (C6HV) C51T.A06(parcel, C6HV.class);
                if (c6hv == null) {
                    c6hv = C6HV.A0B;
                }
                boolean zA0L = C51T.A0L(parcel);
                boolean zA0L2 = C51T.A0L(parcel);
                boolean zA0L3 = C51T.A0L(parcel);
                boolean zA0L4 = C51T.A0L(parcel);
                C6HZ c6hz = (C6HZ) C51T.A06(parcel, C6HZ.class);
                if (c6hz == null) {
                    c6hz = C6HZ.A04;
                }
                ImmutableList immutableListA02 = C51T.A02(parcel, C6HZ.class);
                C24750yX.A0C(immutableListA02);
                EnumC131556Ha enumC131556Ha = (EnumC131556Ha) C51T.A06(parcel, EnumC131556Ha.class);
                if (enumC131556Ha == null) {
                    enumC131556Ha = EnumC131556Ha.A04;
                }
                ImmutableList immutableListA022 = C51T.A02(parcel, EnumC131556Ha.class);
                C24750yX.A0C(immutableListA022);
                MediaPickerEnvironment mediaPickerEnvironment = (MediaPickerEnvironment) parcel.readParcelable(MediaPickerEnvironment.class.getClassLoader());
                if (mediaPickerEnvironment == null) {
                    mediaPickerEnvironment = MediaPickerEnvironment.A0Q;
                }
                MediaResource mediaResource = (MediaResource) parcel.readParcelable(MediaResource.class.getClassLoader());
                Message message = (Message) parcel.readParcelable(Message.class.getClassLoader());
                ThreadKey threadKey = (ThreadKey) parcel.readParcelable(ThreadKey.class.getClassLoader());
                String string = parcel.readString();
                boolean zA0L5 = C51T.A0L(parcel);
                C6HU c6hu = (C6HU) C51T.A06(parcel, C6HU.class);
                if (c6hu == null) {
                    c6hu = C6HU.A04;
                }
                Uri uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
                MentionReshareModel mentionReshareModel = (MentionReshareModel) parcel.readParcelable(MentionReshareModel.class.getClassLoader());
                boolean zA0L6 = C51T.A0L(parcel);
                ThreadSummary threadSummary = (ThreadSummary) parcel.readParcelable(ThreadSummary.class.getClassLoader());
                String string2 = parcel.readString();
                Message message2 = (Message) parcel.readParcelable(Message.class.getClassLoader());
                ImmutableSet immutableSetA08 = ImmutableSet.A08(C51T.A02(parcel, EnumC84593wU.class));
                C24750yX.A0C(immutableSetA08);
                EnumC131566Hd enumC131566Hd = (EnumC131566Hd) C51T.A06(parcel, EnumC131566Hd.class);
                if (enumC131566Hd == null) {
                    enumC131566Hd = EnumC131566Hd.A03;
                }
                CameraPreviewConfig cameraPreviewConfig = (CameraPreviewConfig) parcel.readParcelable(CameraPreviewConfig.class.getClassLoader());
                Integer numA07 = C51T.A07(parcel);
                Integer numA072 = C51T.A07(parcel);
                Integer numA073 = C51T.A07(parcel);
                Integer numA074 = C51T.A07(parcel);
                boolean zA0L7 = C51T.A0L(parcel);
                ArrayList arrayList = parcel.readArrayList(Layer.class.getClassLoader());
                if (arrayList != null) {
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                    C24750yX.A0C(immutableListCopyOf);
                    boolean zA0L8 = C51T.A0L(parcel);
                    HighlightsMomentData highlightsMomentData = (HighlightsMomentData) parcel.readParcelable(HighlightsMomentData.class.getClassLoader());
                    ImmutableMap immutableMapA04 = C51T.A04(parcel);
                    C24750yX.A0C(immutableMapA04);
                    MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) parcel.readParcelable(MontageFeedbackOverlay.class.getClassLoader());
                    boolean zA0L9 = C51T.A0L(parcel);
                    C131576Hh c131576Hh = C131576Hh.A00;
                    C24750yX.A0G(c131576Hh, 34);
                    MontageComposerFragmentParams montageComposerFragmentParams = new MontageComposerFragmentParams();
                    montageComposerFragmentParams.A0Y = zA0L;
                    montageComposerFragmentParams.A0Z = zA0L2;
                    montageComposerFragmentParams.A0a = zA0L3;
                    montageComposerFragmentParams.A0b = zA0L4;
                    montageComposerFragmentParams.A0A = c6hz;
                    montageComposerFragmentParams.A0I = immutableListA02;
                    montageComposerFragmentParams.A07 = enumC131556Ha;
                    montageComposerFragmentParams.A0H = immutableListA022;
                    montageComposerFragmentParams.A0B = c6hu;
                    montageComposerFragmentParams.A0D = c6hy;
                    montageComposerFragmentParams.A02 = mediaPickerEnvironment;
                    montageComposerFragmentParams.A0G = mediaResource;
                    montageComposerFragmentParams.A04 = message;
                    montageComposerFragmentParams.A0E = c6hv;
                    montageComposerFragmentParams.A05 = threadKey;
                    montageComposerFragmentParams.A0R = string;
                    montageComposerFragmentParams.A0W = zA0L5;
                    montageComposerFragmentParams.A00 = uri;
                    montageComposerFragmentParams.A0C = mentionReshareModel;
                    montageComposerFragmentParams.A0V = zA0L6;
                    montageComposerFragmentParams.A06 = threadSummary;
                    montageComposerFragmentParams.A0Q = string2;
                    montageComposerFragmentParams.A03 = message2;
                    montageComposerFragmentParams.A0L = immutableSetA08;
                    montageComposerFragmentParams.A09 = enumC131566Hd;
                    montageComposerFragmentParams.A08 = cameraPreviewConfig;
                    montageComposerFragmentParams.A0N = numA07;
                    montageComposerFragmentParams.A0P = numA072;
                    montageComposerFragmentParams.A0O = numA073;
                    montageComposerFragmentParams.A0M = numA074;
                    montageComposerFragmentParams.A0U = zA0L7;
                    montageComposerFragmentParams.A0J = immutableListCopyOf;
                    montageComposerFragmentParams.A0X = zA0L8;
                    montageComposerFragmentParams.A0S = c131576Hh;
                    montageComposerFragmentParams.A0T = null;
                    montageComposerFragmentParams.A01 = highlightsMomentData;
                    montageComposerFragmentParams.A0K = immutableMapA04;
                    montageComposerFragmentParams.A0F = montageFeedbackOverlay;
                    montageComposerFragmentParams.A0c = zA0L9;
                    videoPlayerParams = montageComposerFragmentParams;
                    break;
                } else {
                    C24750yX.A0K(arrayList, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.messaging.photos.editing.layer.Layer>");
                    throw C0RU.createAndThrow();
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                videoPlayerParams = new MontageBloksSticker(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A0A(parcel);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                videoPlayerParams = new MontageMessageReaction(AbstractC165627oS.A15(parcel), parcel.readLong(), parcel.readLong());
                break;
            case 44:
                videoPlayerParams = new MontageResharedFbShortsSticker(parcel);
                break;
            case 45:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new MontageStickerOverlayBounds(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
                break;
            case 46:
                videoPlayerParams = new EntityWithImage(parcel);
                break;
            case 47:
                videoPlayerParams = new Image(parcel);
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                videoPlayerParams = new ImageAtRange(parcel);
                break;
            case 49:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new MontageReactions(parcel);
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                videoPlayerParams = A01(parcel);
                break;
            case 51:
                videoPlayerParams = A02(parcel);
                break;
            case 52:
                return A08(parcel);
            case 53:
                videoPlayerParams = A03(parcel);
                break;
            case 54:
                videoPlayerParams = A04(parcel);
                break;
            case 55:
                videoPlayerParams = new AutomatedResponseCustomQuestionDetailsModel(parcel);
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                videoPlayerParams = new FolderNameDrawerFolderKey(EnumC28011By.valueOf(AbstractC165627oS.A15(parcel)));
                break;
            case 57:
                videoPlayerParams = new NewMessageNotification(parcel);
                break;
            case 58:
                videoPlayerParams = new MessagePowerup(parcel);
                break;
            case 59:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new ServerMessageAlertFlags(parcel);
                break;
            case 60:
                videoPlayerParams = new NavigationTrigger(parcel);
                break;
            case 61:
                videoPlayerParams = new FetchThreadParams(parcel);
                break;
            case 62:
                videoPlayerParams = new FetchThreadResult(parcel);
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                videoPlayerParams = new MarkThreadFields(parcel);
                break;
            case 64:
                videoPlayerParams = new MarkThreadsParams(parcel);
                break;
            case 65:
                videoPlayerParams = new FetchVirtualFolderThreadsResult(parcel);
                break;
            case 66:
                C24750yX.A0G(parcel, 0);
                AnonymousClass289 anonymousClass289 = NavigationTriggerMetadata.A01;
                videoPlayerParams = new NavigationTriggerMetadata((NavigationTrigger) parcel.readParcelable(NavigationTriggerMetadata.class.getClassLoader()));
                break;
            case 67:
                videoPlayerParams = A05(parcel);
                break;
            case 68:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator2 = ThreadViewSourceMetadata.CREATOR;
                videoPlayerParams = new ThreadViewSourceMetadata(EnumC28021Bz.valueOf(parcel.readString()));
                break;
            case 69:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new ThreadViewMessagesInitParams(parcel);
                break;
            case 70:
                videoPlayerParams = A06(parcel);
                break;
            case 71:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new MessageRequestsSnippet(parcel);
                break;
            case 72:
                videoPlayerParams = A07(parcel);
                break;
            case 73:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = NotificationType.values()[parcel.readInt()];
                break;
            case 74:
                videoPlayerParams = new PresenceItem(parcel);
                break;
            case 75:
                videoPlayerParams = new PresenceList(parcel);
                break;
            case 76:
                videoPlayerParams = ZonePolicy.valueOf(AbstractC165627oS.A15(parcel));
                break;
            case 77:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new PushProperty(parcel);
                break;
            case 78:
                return A0B(parcel);
            case 79:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new QuickPromotionDefinition.Action(parcel);
                break;
            case 80:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new QuickPromotionDefinition.BooleanFilter(parcel);
                break;
            case 81:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new QuickPromotionDefinition(parcel);
                break;
            case 82:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new QuickPromotionDefinition.ContextualFilter(parcel);
                break;
            case 83:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new QuickPromotionDefinition.Creative(parcel);
                break;
            case 84:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new QuickPromotionDefinition.FilterClause(parcel);
                break;
            case 85:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new QuickPromotionDefinition.ImageParameters(parcel);
                break;
            case 86:
                videoPlayerParams = new CallStatusBarViewState(parcel);
                break;
            case 87:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new CallStartOutcome(parcel);
                break;
            case 88:
                videoPlayerParams = new RequestPermissionsConfig(parcel);
                break;
            case 89:
                videoPlayerParams = new AvatarStickerMetadata(AbstractC165627oS.A15(parcel), parcel.readInt(), parcel.readString(), parcel.readString(), C18P.A1S(parcel));
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new Sticker(parcel);
                break;
            case 91:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new StickerCapabilities(parcel);
                break;
            case 92:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new FetchStickersParams(parcel);
                break;
            case 93:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new FetchStickersResult(parcel);
                break;
            case 94:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new MediaResource(parcel);
                break;
            case 95:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new MediaResourceCameraPosition(parcel);
                break;
            case 96:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new MediaResourceSendSource(parcel);
                break;
            case 97:
                videoPlayerParams = new UserPhoneNumber(parcel);
                break;
            case 98:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new PlayerOrigin(parcel);
                break;
            case 99:
                C24750yX.A0G(parcel, 0);
                videoPlayerParams = new VideoPlayerParams(parcel);
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return videoPlayerParams;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f397$t) {
            case 0:
                return new ContextChain[i];
            case 1:
                return new Contact[i];
            case 2:
                return new FetchContactsResult[i];
            case 3:
                return new FetchMultipleContactsByFbidParams[i];
            case 4:
                return new FirstPartySsoSessionInfo[i];
            case 5:
                return new SsoSource[i];
            case 6:
                return new GraphQLResult[i];
            case 7:
                return new AdaptiveParameter[i];
            case 8:
                return new LoggingConfiguration[i];
            case 9:
                return new OnWelcomeMessageReceivedSendMessageParamsMetadata[i];
            case 10:
                return new MsgrGenAiImagineIntentFeature[i];
            case 11:
                return new ImageAttachmentData[i];
            case 12:
                return new ImageAttachmentUris[i];
            case 13:
                return new ThreadReadStats[i];
            case 14:
                return new AdCallToAction[i];
            case 15:
                return new InboxAdsData[i];
            case 16:
                return new InboxAdsImage[i];
            case 17:
                return new InboxAdsMediaInfo[i];
            case 18:
                return new PlatformRefParams[i];
            case 19:
                return new CommunityNewBadgeStatus[i];
            case 20:
                return new MigComposerColorTheme[i];
            case 21:
                return new ThreadSummaryDataModel[i];
            case 22:
                return new RowReceiptParticipant[i];
            case 23:
                return new DmaConsentMetadata[i];
            case 24:
                return new MediaPickerEnvironment[i];
            case 25:
                return new AdminMessageCta[i];
            case 26:
                return new Message[i];
            case 27:
                return new MessageReactions[i];
            case 28:
                return new MessageRepliedTo[i];
            case 29:
                return new MessagesCollection[i];
            case 30:
                return new Publicity[i];
            case 31:
                return new ReactionMetaData[i];
            case 32:
                return new MmsData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new SendError[i];
            case 34:
                return new ShareMedia.Type[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new GroupThreadAssociatedFbGroup[i];
            case 36:
                return new ThreadConnectivityData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new ThreadCriteria[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new ThreadUpdate[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new MontageComposerFragmentParams.Builder[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new MontageComposerFragmentParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new MontageBloksSticker[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new MontageFeedbackOverlay[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new MontageMessageReaction[i];
            case 44:
                return new MontageResharedFbShortsSticker[i];
            case 45:
                return new MontageStickerOverlayBounds[i];
            case 46:
                return new EntityWithImage[i];
            case 47:
                return new Image[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new ImageAtRange[i];
            case 49:
                return new MontageReactions[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new MinPrimarySortKeyParamsMetadata[i];
            case 51:
                return new PromptToTopParamsMetadata[i];
            case 52:
                return new ThreadViewAiBotParamsMetadata[i];
            case 53:
                return new ThreadViewDisableComposerParamsMetadata[i];
            case 54:
                return new ThreadViewDisableTitleParamsMetadata[i];
            case 55:
                return new AutomatedResponseCustomQuestionDetailsModel[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new FolderNameDrawerFolderKey[i];
            case 57:
                return new NewMessageNotification[i];
            case 58:
                return new MessagePowerup[i];
            case 59:
                return new ServerMessageAlertFlags[i];
            case 60:
                return new NavigationTrigger[i];
            case 61:
                return new FetchThreadParams[i];
            case 62:
                return new FetchThreadResult[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new MarkThreadFields[i];
            case 64:
                return new MarkThreadsParams[i];
            case 65:
                return new FetchVirtualFolderThreadsResult[i];
            case 66:
                return new NavigationTriggerMetadata[i];
            case 67:
                return new RtcMetadata[i];
            case 68:
                return new ThreadViewSourceMetadata[i];
            case 69:
                return new ThreadViewMessagesInitParams[i];
            case 70:
                return new ThreadViewParams[i];
            case 71:
                return new MessageRequestsSnippet[i];
            case 72:
                return new MibThreadInitParamsMetadata[i];
            case 73:
                return new NotificationType[i];
            case 74:
                return new PresenceItem[i];
            case 75:
                return new PresenceList[i];
            case 76:
                return new ZonePolicy[i];
            case 77:
                return new PushProperty[i];
            case 78:
                return new PushInfraMetaData[i];
            case 79:
                return new QuickPromotionDefinition.Action[i];
            case 80:
                return new QuickPromotionDefinition.BooleanFilter[i];
            case 81:
                return new QuickPromotionDefinition[i];
            case 82:
                return new QuickPromotionDefinition.ContextualFilter[i];
            case 83:
                return new QuickPromotionDefinition.Creative[i];
            case 84:
                return new QuickPromotionDefinition.FilterClause[i];
            case 85:
                return new QuickPromotionDefinition.ImageParameters[i];
            case 86:
                return new CallStatusBarViewState[i];
            case 87:
                return new CallStartOutcome[i];
            case 88:
                return new RequestPermissionsConfig[i];
            case 89:
                return new AvatarStickerMetadata[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new Sticker[i];
            case 91:
                return new StickerCapabilities[i];
            case 92:
                return new FetchStickersParams[i];
            case 93:
                return new FetchStickersResult[i];
            case 94:
                return new MediaResource[i];
            case 95:
                return new MediaResourceCameraPosition[i];
            case 96:
                return new MediaResourceSendSource[i];
            case 97:
                return new UserPhoneNumber[i];
            case 98:
                return new PlayerOrigin[i];
            case 99:
                return new VideoPlayerParams[i];
            default:
                return C18N.A1Z();
        }
    }
}
