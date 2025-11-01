package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.growth.model.Contactpoint;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.channels.pause.model.PausedReasonEnum;
import com.facebook.messaging.chatheads.ipc.ChatHeadMessageNotification;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.model.CommunityRule;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequence;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequenceViewModel;
import com.facebook.messaging.communitymessaging.adminonboarding.hintcard.HintCardParams;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationRequestStatus;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetModel;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.model.ChannelJoiningBottomSheetSubtitleModel;
import com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet.ChatCaptainEducationSheetParams;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.ChatTemplate;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityTemplate;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityTopic;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItemIcon;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItemKey;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItemUriIcon;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model.DisclosureBottomSheetParentSurface;
import com.facebook.messaging.communitymessaging.events.creation.CommunityMessagingEventCreationViewData$CommunityInfo;
import com.facebook.messaging.communitymessaging.events.creation.EventCreationState;
import com.facebook.messaging.communitymessaging.events.extension.LegacyCommunityEventExtensionParams;
import com.facebook.messaging.communitymessaging.events.extension.eventrsvp.EventRsvpInputParams;
import com.facebook.messaging.communitymessaging.events.extension.eventrsvp.viewdata.uimodel.EventRsvpState;
import com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher.C0130x90520c17;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityJoinChainingChatData;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.memberlist.extradata.CommunityTabInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.model.ChannelMember;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.communitymessaging.model.MemberInfo;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingDefaultNotification;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChannelCreationNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatJoinRequestAddedNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatMentionsAndRepliesNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityDirectInviteNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityInviteLinkJoinNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityLevelDirectInviteNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityReactionNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityTrendingNotification;
import com.facebook.messaging.communitymessaging.notify.survey.CommunityMessagingNotificationSurveyData;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheetParams;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.messaging.communitymessaging.pausechat.pausecommunitybottomsheet.PausedCommunityBottomSheetModel;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetModel;
import com.facebook.messaging.communitymessaging.threadbans.data.ThreadBansModel;
import com.facebook.messaging.communitymessaging.threadfull.model.CommunityMessagingThreadFullData;
import com.facebook.messaging.communitymessaging.unread.calculator.count.CommunityItemsDataFetcherUnreadCounts;
import com.facebook.messaging.composer.ComposerKeyboardZeroRatingParam;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuHandleBarRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuNavigateRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuOptionsRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuRowList;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuSavedState;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuSendMessageRow;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.contactacquisition.GmailConfirmationMethod$Params;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.cowatch.intent.model.CowatchShareSheetOptions;
import com.facebook.messaging.cowatch.notifications.MessengerCowatchVideoStartedNotification;
import com.facebook.messaging.data.communitymessaging.DirectInvitePresetModel;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.facebook.messaging.data.repository.sharedmedia.ThreadKeyAndMedia;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.model.GroupMembersThreadSummary;
import com.facebook.messaging.deepsleepmode.MessengerDeepSleepModeNotification;
import com.facebook.messaging.dialog.ConfirmActionParams;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbDefaultUpsellBottomSheetViewModel$Lce;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.PinSetupViewData$FragmentResult;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.DeviceInfo;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.push.constants.PushProperty;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Stack;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Alg */
/* loaded from: classes6.dex */
public final class C22441Alg implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f914$t;

    public C22441Alg(int i) {
        this.f914$t = i;
    }

    public static int A00(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        return parcel.readInt();
    }

    public static C22441Alg A01(int i) {
        return new C22441Alg(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1080:0x147b A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        Integer num2;
        LinkedHashMap linkedHashMapA0s;
        LinkedHashMap linkedHashMapA0s2;
        UserAction.Action.Edit edit;
        Parcelable platformMenuSendMessageRow;
        MenuDialogParams menuDialogParams;
        switch (this.f914$t) {
            case 0:
                C24750yX.A0G(parcel, 0);
                ChatHeadMessageNotification chatHeadMessageNotification = new ChatHeadMessageNotification();
                Parcelable parcelableA07 = C18O.A07(parcel, Message.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0O();
                }
                chatHeadMessageNotification.A02 = (Message) parcelableA07;
                parcel.readString();
                chatHeadMessageNotification.A04 = AnonymousClass001.A1N(parcel.readInt());
                chatHeadMessageNotification.A05 = C18P.A1S(parcel);
                chatHeadMessageNotification.A03 = parcel.readInt() != 0;
                chatHeadMessageNotification.A01 = parcel.readLong();
                chatHeadMessageNotification.A00 = parcel.readLong();
                edit = chatHeadMessageNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                return platformMenuSendMessageRow;
            case 1:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (parcel.readInt() == 0) {
                    linkedHashMapA0s2 = null;
                } else {
                    int i = parcel.readInt();
                    linkedHashMapA0s2 = AbstractC22352AkD.A0s(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        linkedHashMapA0s2.put(parcel.readString(), parcel.readString());
                    }
                }
                platformMenuSendMessageRow = new AdminActionsLoggingExtras(strA15, string, string2, linkedHashMapA0s2);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                String strA152 = AbstractC165627oS.A15(parcel);
                String string3 = parcel.readString();
                long j = parcel.readLong();
                C24750yX.A0G(strA152, 1);
                CommunityRule communityRule = new CommunityRule();
                communityRule.A02 = strA152;
                communityRule.A01 = string3;
                communityRule.A00 = j;
                edit = communityRule;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                AdminAssistCommandSequence adminAssistCommandSequence = new AdminAssistCommandSequence();
                AbstractC22353AkE.A1T(adminAssistCommandSequence);
                adminAssistCommandSequence.A00 = parcel.readInt();
                adminAssistCommandSequence.A02 = parcel.readString();
                adminAssistCommandSequence.A03 = parcel.readString();
                adminAssistCommandSequence.A04 = parcel.readString();
                adminAssistCommandSequence.A01 = parcel.readInt();
                menuDialogParams = adminAssistCommandSequence;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                C24750yX.A0G(parcel, 0);
                AdminAssistCommandSequence adminAssistCommandSequence2 = (AdminAssistCommandSequence) C18O.A07(parcel, AdminAssistCommandSequenceViewModel.class);
                boolean zA1S = C18P.A1S(parcel);
                AdminAssistCommandSequenceViewModel adminAssistCommandSequenceViewModel = new AdminAssistCommandSequenceViewModel();
                adminAssistCommandSequenceViewModel.A00 = adminAssistCommandSequence2;
                adminAssistCommandSequenceViewModel.A01 = zA1S;
                edit = adminAssistCommandSequenceViewModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                String strA153 = AbstractC165627oS.A15(parcel);
                String string4 = parcel.readString();
                C18P.A1I(strA153, string4);
                HintCardParams hintCardParams = new HintCardParams();
                hintCardParams.A01 = strA153;
                hintCardParams.A00 = string4;
                edit = hintCardParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                String strA154 = AbstractC165627oS.A15(parcel);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                if (parcel.readInt() == 0) {
                    linkedHashMapA0s = null;
                } else {
                    int i3 = parcel.readInt();
                    linkedHashMapA0s = AbstractC22352AkD.A0s(i3);
                    for (int i4 = 0; i4 != i3; i4++) {
                        linkedHashMapA0s.put(parcel.readString(), parcel.readString());
                    }
                }
                platformMenuSendMessageRow = new CommunityMessagingLoggerModel(parcel.readInt() == 0 ? null : CO8.valueOf(parcel.readString()), parcel.readInt() != 0 ? Pj8.valueOf(parcel.readString()) : null, strA154, string5, string6, string7, string8, string9, string10, parcel.readString(), parcel.readString(), linkedHashMapA0s);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                platformMenuSendMessageRow = ChannelCreationRequestStatus.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                platformMenuSendMessageRow = new ChannelCreationViewState((ChannelCreationRequestStatus) ChannelCreationRequestStatus.CREATOR.createFromParcel(parcel), CommunityChannelPrivacyType.valueOf(parcel.readString()), (MessengerApprovalMode) C18O.A07(parcel, ChannelCreationViewState.class), parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() != 0 ? C18O.A0a(parcel) : null, AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel = new ChannelJoiningBottomSheetModel();
                ClassLoader classLoaderA0Q = C18O.A0Q(channelJoiningBottomSheetModel);
                channelJoiningBottomSheetModel.A09 = AnonymousClass001.A1P(parcel.readInt(), 1);
                channelJoiningBottomSheetModel.A03 = parcel.readString();
                channelJoiningBottomSheetModel.A00 = (MigColorScheme) parcel.readParcelable(classLoaderA0Q);
                if (parcel.readInt() == 0) {
                    channelJoiningBottomSheetModel.A04 = null;
                } else {
                    channelJoiningBottomSheetModel.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    channelJoiningBottomSheetModel.A05 = null;
                } else {
                    channelJoiningBottomSheetModel.A05 = parcel.readString();
                }
                channelJoiningBottomSheetModel.A0A = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    channelJoiningBottomSheetModel.A06 = null;
                } else {
                    channelJoiningBottomSheetModel.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    channelJoiningBottomSheetModel.A07 = null;
                } else {
                    channelJoiningBottomSheetModel.A07 = parcel.readString();
                }
                channelJoiningBottomSheetModel.A02 = parcel.readInt() != 0 ? AbstractC22359AkK.A0u(parcel, 15) : null;
                int i5 = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i5);
                for (int i6 = 0; i6 < i5; i6++) {
                    arrayListA0u.add(ChannelJoiningBottomSheetSubtitleModel.CREATOR.createFromParcel(parcel));
                }
                channelJoiningBottomSheetModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
                channelJoiningBottomSheetModel.A08 = parcel.readString();
                channelJoiningBottomSheetModel.A0B = parcel.readInt() == 1;
                menuDialogParams = channelJoiningBottomSheetModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                ChannelJoiningBottomSheetSubtitleModel channelJoiningBottomSheetSubtitleModel = new ChannelJoiningBottomSheetSubtitleModel();
                AbstractC22353AkE.A1T(channelJoiningBottomSheetSubtitleModel);
                if (parcel.readInt() == 0) {
                    channelJoiningBottomSheetSubtitleModel.A01 = null;
                } else {
                    channelJoiningBottomSheetSubtitleModel.A01 = Float.valueOf(parcel.readFloat());
                }
                if (parcel.readInt() == 0) {
                    channelJoiningBottomSheetSubtitleModel.A02 = null;
                } else {
                    channelJoiningBottomSheetSubtitleModel.A02 = Float.valueOf(parcel.readFloat());
                }
                channelJoiningBottomSheetSubtitleModel.A03 = parcel.readString();
                channelJoiningBottomSheetSubtitleModel.A00 = parcel.readInt() != 0 ? C29T.values()[parcel.readInt()] : null;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i7 = parcel.readInt();
                int iA02 = 0;
                while (iA02 < i7) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                channelJoiningBottomSheetSubtitleModel.A04 = Collections.unmodifiableSet(hashSetA0x);
                menuDialogParams = channelJoiningBottomSheetSubtitleModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                String strA155 = AbstractC165627oS.A15(parcel);
                long j2 = parcel.readLong();
                long j3 = parcel.readLong();
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, ChatCaptainEducationSheetParams.class);
                AbstractC22360AkL.A1N(strA155, threadKey);
                ChatCaptainEducationSheetParams chatCaptainEducationSheetParams = new ChatCaptainEducationSheetParams();
                chatCaptainEducationSheetParams.A03 = strA155;
                chatCaptainEducationSheetParams.A01 = j2;
                chatCaptainEducationSheetParams.A00 = j3;
                chatCaptainEducationSheetParams.A02 = threadKey;
                edit = chatCaptainEducationSheetParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                C24750yX.A0G(parcel, 0);
                long j4 = parcel.readLong();
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                boolean zA1N = AnonymousClass001.A1N(parcel.readInt());
                boolean z = parcel.readInt() != 0;
                AbstractC93764aE.A0k(2, string11, string12, string13);
                ChatTemplate chatTemplate = new ChatTemplate();
                chatTemplate.A00 = j4;
                chatTemplate.A02 = string11;
                chatTemplate.A01 = string12;
                chatTemplate.A03 = string13;
                chatTemplate.A04 = zA1N;
                chatTemplate.A05 = z;
                edit = chatTemplate;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                String strA156 = AbstractC165627oS.A15(parcel);
                CommunityCreationStatus communityCreationStatus = (CommunityCreationStatus) C18O.A07(parcel, CommunityCreationState.class);
                String string14 = parcel.readString();
                Long lA0a = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                Long lA0a2 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                Long lA0a3 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                String string15 = parcel.readString();
                Integer numA00 = parcel.readInt() == 0 ? null : AbstractC27818D5t.A00(parcel.readString());
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                String string16 = parcel.readString();
                MediaResource mediaResource = (MediaResource) C18O.A07(parcel, CommunityCreationState.class);
                int i8 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    arrayListA0u2.add(ChatTemplate.CREATOR.createFromParcel(parcel));
                }
                platformMenuSendMessageRow = new CommunityCreationState(Pj8.valueOf(parcel.readString()), communityCreationStatus, mediaResource, numA00, lA0a, lA0a2, lA0a3, parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt() == 0 ? null : C18O.A0a(parcel), strA156, string14, string15, string16, parcel.readString(), arrayListCreateStringArrayList, arrayListA0u2, C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                Integer numA002 = AbstractC27818D5t.A00(AbstractC165627oS.A15(parcel));
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                EnumC34131dQ enumC34131dQValueOf = EnumC34131dQ.valueOf(parcel.readString());
                int i10 = parcel.readInt();
                AbstractC22363AkO.A1U(numA002, string17, string18, enumC34131dQValueOf);
                CommunityTemplate communityTemplate = new CommunityTemplate();
                communityTemplate.A02 = numA002;
                communityTemplate.A04 = string17;
                communityTemplate.A03 = string18;
                communityTemplate.A01 = enumC34131dQValueOf;
                communityTemplate.A00 = i10;
                edit = communityTemplate;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                String strA157 = AbstractC165627oS.A15(parcel);
                String string19 = parcel.readString();
                C18P.A1I(strA157, string19);
                CommunityTopic communityTopic = new CommunityTopic();
                communityTopic.A01 = strA157;
                communityTopic.A00 = string19;
                edit = communityTopic;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                C24750yX.A0G(parcel, 0);
                platformMenuSendMessageRow = new CommunityItem((CommunityItemIcon) C18O.A07(parcel, CommunityItem.class), (CommunityItemKey) CommunityItemKey.CREATOR.createFromParcel(parcel), (CommunityMessagingCommunityType) C18O.A07(parcel, CommunityItem.class), parcel.readString(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                C24750yX.A0G(parcel, 0);
                long j5 = parcel.readLong();
                String string20 = parcel.readString();
                C24750yX.A0G(string20, 2);
                CommunityItemKey communityItemKey = new CommunityItemKey();
                communityItemKey.A00 = j5;
                communityItemKey.A01 = string20;
                edit = communityItemKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                String strA158 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA158, 1);
                CommunityItemUriIcon communityItemUriIcon = new CommunityItemUriIcon();
                communityItemUriIcon.A00 = strA158;
                edit = communityItemUriIcon;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                platformMenuSendMessageRow = DisclosureBottomSheetParentSurface.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                String strA159 = AbstractC165627oS.A15(parcel);
                String string21 = parcel.readString();
                C18P.A1I(strA159, string21);
                CommunityMessagingEventCreationViewData$CommunityInfo communityMessagingEventCreationViewData$CommunityInfo = new CommunityMessagingEventCreationViewData$CommunityInfo();
                communityMessagingEventCreationViewData$CommunityInfo.A01 = strA159;
                communityMessagingEventCreationViewData$CommunityInfo.A00 = string21;
                edit = communityMessagingEventCreationViewData$CommunityInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                String strA1510 = AbstractC165627oS.A15(parcel);
                Calendar calendar = (Calendar) parcel.readSerializable();
                Calendar calendar2 = (Calendar) parcel.readSerializable();
                String string22 = parcel.readString();
                if (string22.equals("NOT_SHOWING")) {
                    num2 = C0RG.A00;
                } else if (string22.equals("LINK")) {
                    num2 = C0RG.A01;
                } else {
                    if (!string22.equals("INPUT")) {
                        throw AnonymousClass001.A0L(string22);
                    }
                    num2 = C0RG.A0C;
                }
                platformMenuSendMessageRow = new EventCreationState((NearbyPlace) C18O.A07(parcel, EventCreationState.class), num2, strA1510, parcel.readString(), parcel.readString(), calendar, calendar2, (Calendar) parcel.readSerializable(), (Calendar) parcel.readSerializable(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                C24750yX.A0G(parcel, 0);
                long j6 = parcel.readLong();
                ThreadKey threadKey2 = (ThreadKey) C18O.A07(parcel, LegacyCommunityEventExtensionParams.class);
                Pi7 pi7ValueOf = Pi7.valueOf(parcel.readString());
                Calendar calendar3 = (Calendar) parcel.readSerializable();
                String string23 = parcel.readString();
                String string24 = parcel.readString();
                C24750yX.A0J(threadKey2, pi7ValueOf);
                LegacyCommunityEventExtensionParams legacyCommunityEventExtensionParams = new LegacyCommunityEventExtensionParams();
                legacyCommunityEventExtensionParams.A00 = j6;
                legacyCommunityEventExtensionParams.A02 = threadKey2;
                legacyCommunityEventExtensionParams.A01 = pi7ValueOf;
                legacyCommunityEventExtensionParams.A05 = calendar3;
                legacyCommunityEventExtensionParams.A03 = string23;
                legacyCommunityEventExtensionParams.A04 = string24;
                edit = legacyCommunityEventExtensionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                EventRsvpInputParams eventRsvpInputParams = new EventRsvpInputParams();
                AbstractC22353AkE.A1T(eventRsvpInputParams);
                eventRsvpInputParams.A02 = parcel.readInt() == 0 ? null : parcel.readString();
                eventRsvpInputParams.A00 = parcel.readLong();
                eventRsvpInputParams.A03 = parcel.readString();
                eventRsvpInputParams.A04 = parcel.readString();
                eventRsvpInputParams.A01 = parcel.readLong();
                menuDialogParams = eventRsvpInputParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                platformMenuSendMessageRow = new EventRsvpState(CLH.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : CLH.valueOf(parcel.readString()), AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                int iA00 = A00(parcel);
                String string25 = parcel.readString();
                int i11 = parcel.readInt();
                int i12 = parcel.readInt();
                C0130x90520c17 c0130x90520c17 = new C0130x90520c17();
                c0130x90520c17.A02 = iA00;
                c0130x90520c17.A03 = string25;
                c0130x90520c17.A00 = i11;
                c0130x90520c17.A01 = i12;
                edit = c0130x90520c17;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                CommunityJoinChainingChatData communityJoinChainingChatData = new CommunityJoinChainingChatData();
                AbstractC22353AkE.A1T(communityJoinChainingChatData);
                communityJoinChainingChatData.A03 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    communityJoinChainingChatData.A05 = null;
                } else {
                    communityJoinChainingChatData.A05 = parcel.readString();
                }
                communityJoinChainingChatData.A00 = parcel.readDouble();
                communityJoinChainingChatData.A01 = parcel.readInt();
                communityJoinChainingChatData.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                communityJoinChainingChatData.A07 = parcel.readString();
                communityJoinChainingChatData.A04 = parcel.readLong();
                communityJoinChainingChatData.A08 = parcel.readString();
                communityJoinChainingChatData.A09 = parcel.readString();
                communityJoinChainingChatData.A02 = parcel.readInt();
                menuDialogParams = communityJoinChainingChatData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData = new CommunityMessagingInviteLinkData();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(communityMessagingInviteLinkData);
                communityMessagingInviteLinkData.A0K = AnonymousClass001.A1P(parcel.readInt(), 1);
                communityMessagingInviteLinkData.A0L = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A0A = null;
                } else {
                    communityMessagingInviteLinkData.A0A = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A01 = null;
                } else {
                    communityMessagingInviteLinkData.A01 = (Uri) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A0B = null;
                } else {
                    communityMessagingInviteLinkData.A0B = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A0C = null;
                } else {
                    communityMessagingInviteLinkData.A0C = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A02 = null;
                } else {
                    communityMessagingInviteLinkData.A02 = (Uri) parcel.readParcelable(classLoaderA0Q2);
                }
                communityMessagingInviteLinkData.A07 = AbstractC22359AkK.A0u(parcel, 3);
                communityMessagingInviteLinkData.A08 = AbstractC22359AkK.A0u(parcel, 3);
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A09 = null;
                } else {
                    communityMessagingInviteLinkData.A09 = AbstractC22359AkK.A0u(parcel, 3);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A0D = null;
                } else {
                    communityMessagingInviteLinkData.A0D = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A0F = null;
                } else {
                    communityMessagingInviteLinkData.A0F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A0G = null;
                } else {
                    communityMessagingInviteLinkData.A0G = parcel.readString();
                }
                communityMessagingInviteLinkData.A05 = CommunityMessagingFbGroupType.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A0E = null;
                } else {
                    communityMessagingInviteLinkData.A0E = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A04 = null;
                } else {
                    communityMessagingInviteLinkData.A04 = EnumC182918jA.values()[parcel.readInt()];
                }
                communityMessagingInviteLinkData.A0M = C18P.A1T(parcel);
                communityMessagingInviteLinkData.A0N = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    communityMessagingInviteLinkData.A0H = null;
                } else {
                    communityMessagingInviteLinkData.A0H = parcel.readString();
                }
                communityMessagingInviteLinkData.A0I = parcel.readString();
                communityMessagingInviteLinkData.A03 = FLX.values()[parcel.readInt()];
                communityMessagingInviteLinkData.A0O = parcel.readInt() == 1;
                communityMessagingInviteLinkData.A00 = parcel.readInt();
                communityMessagingInviteLinkData.A06 = parcel.readInt() != 0 ? C2MT.values()[parcel.readInt()] : null;
                communityMessagingInviteLinkData.A0J = parcel.readString();
                menuDialogParams = communityMessagingInviteLinkData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                int iA002 = A00(parcel);
                int i13 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayListA0u3.add(CL8.valueOf(parcel.readString()));
                }
                CommunityTabInfo communityTabInfo = new CommunityTabInfo();
                communityTabInfo.A00 = iA002;
                communityTabInfo.A01 = arrayListA0u3;
                edit = communityTabInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                C24750yX.A0G(parcel, 0);
                platformMenuSendMessageRow = new RequestToJoinChatInfo((RequestToJoinVersion) RequestToJoinVersion.CREATOR.createFromParcel(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                platformMenuSendMessageRow = RequestToJoinVersion.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                C24750yX.A0G(parcel, 0);
                Member member = (Member) C18O.A07(parcel, ChannelMember.class);
                C31739Ere c31739Ere = (C31739Ere) parcel.readValue(ChannelMember.class.getClassLoader());
                boolean zA1N2 = AnonymousClass001.A1N(parcel.readInt());
                String string26 = parcel.readString();
                boolean zA1S2 = C18P.A1S(parcel);
                boolean zA1S3 = C18P.A1S(parcel);
                boolean zA1S4 = C18P.A1S(parcel);
                platformMenuSendMessageRow = new ChannelMember(member, c31739Ere, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), string26, zA1N2, zA1S2, zA1S3, zA1S4);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                platformMenuSendMessageRow = new Community(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                platformMenuSendMessageRow = CommunityCreationStatus.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                String strA1511 = AbstractC165627oS.A15(parcel);
                long j7 = parcel.readLong();
                Long lA0a4 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel));
                String string27 = parcel.readString();
                Integer numA0W = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                platformMenuSendMessageRow = new CommunityExtraData(parcel.readInt() == 0 ? null : EnumC182918jA.valueOf(parcel.readString()), (CommunityMessagingCommunityType) (parcel.readInt() != 0 ? CommunityMessagingCommunityType.CREATOR.createFromParcel(parcel) : null), boolValueOf, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), numA0W, lA0a4, strA1511, string27, j7);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                platformMenuSendMessageRow = CommunityMessagingCommunityType.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                platformMenuSendMessageRow = CommunityMessagingFbGroupType.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                platformMenuSendMessageRow = CommunityMessagingJoinFlowEntrypoint.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Member member2 = new Member();
                AbstractC22353AkE.A1T(member2);
                if (parcel.readInt() == 0) {
                    member2.A08 = null;
                } else {
                    member2.A08 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    member2.A09 = null;
                } else {
                    member2.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    member2.A07 = null;
                } else {
                    member2.A07 = AbstractC93744aC.A0W(parcel);
                }
                int iA022 = 0;
                member2.A0I = AnonymousClass001.A1P(parcel.readInt(), 1);
                member2.A01 = parcel.readLong();
                member2.A02 = parcel.readLong();
                member2.A03 = parcel.readLong();
                member2.A0A = parcel.readString();
                if (parcel.readInt() == 0) {
                    member2.A06 = null;
                } else {
                    member2.A06 = C1CQ.values()[parcel.readInt()];
                }
                member2.A0J = C18P.A1T(parcel);
                member2.A0K = C18P.A1T(parcel);
                member2.A0L = C18P.A1T(parcel);
                member2.A0M = C18P.A1T(parcel);
                member2.A0N = C18P.A1T(parcel);
                member2.A0O = C18P.A1T(parcel);
                member2.A0P = C18P.A1T(parcel);
                member2.A0Q = C18P.A1T(parcel);
                member2.A0R = parcel.readInt() == 1;
                member2.A04 = parcel.readLong();
                member2.A0B = parcel.readString();
                member2.A0C = parcel.readString();
                member2.A0D = parcel.readString();
                if (parcel.readInt() == 0) {
                    member2.A0E = null;
                } else {
                    member2.A0E = parcel.readString();
                }
                member2.A00 = parcel.readInt();
                member2.A0F = parcel.readString();
                member2.A0G = parcel.readString();
                member2.A05 = parcel.readInt() != 0 ? C5SY.values()[parcel.readInt()] : null;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i15 = parcel.readInt();
                while (iA022 < i15) {
                    iA022 = C18O.A02(parcel, hashSetA0x2, iA022);
                }
                member2.A0H = Collections.unmodifiableSet(hashSetA0x2);
                menuDialogParams = member2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Long lA0a5 = A00(parcel) == 0 ? null : C18O.A0a(parcel);
                String string28 = parcel.readString();
                boolean zA1N3 = AnonymousClass001.A1N(parcel.readInt());
                boolean z2 = parcel.readInt() != 0;
                MemberActionsState memberActionsState = new MemberActionsState();
                memberActionsState.A00 = lA0a5;
                memberActionsState.A01 = string28;
                memberActionsState.A02 = zA1N3;
                memberActionsState.A03 = z2;
                edit = memberActionsState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                int iA003 = A00(parcel);
                MemberInfo memberInfo = new MemberInfo();
                memberInfo.A00 = iA003;
                edit = memberInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                platformMenuSendMessageRow = MemberRequestApprovalSetting.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                platformMenuSendMessageRow = MessengerApprovalMode.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                platformMenuSendMessageRow = new CommunityMessagingDefaultNotification((ThreadKey) C18O.A07(parcel, CommunityMessagingDefaultNotification.class), EnumC83273tb.valueOf(parcel.readString()), (PushProperty) C18O.A07(parcel, CommunityMessagingDefaultNotification.class), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                platformMenuSendMessageRow = new MessengerCommunityChannelCreationNotification((ThreadKey) C18O.A07(parcel, MessengerCommunityChannelCreationNotification.class), (PushProperty) C18O.A07(parcel, MessengerCommunityChannelCreationNotification.class), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null, AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                platformMenuSendMessageRow = new MessengerCommunityChatJoinRequestAddedNotification((ThreadKey) C18O.A07(parcel, MessengerCommunityChatJoinRequestAddedNotification.class), (PushProperty) C18O.A07(parcel, MessengerCommunityChatJoinRequestAddedNotification.class), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                platformMenuSendMessageRow = new MessengerCommunityChatMentionsAndRepliesNotification((ThreadKey) C18O.A07(parcel, MessengerCommunityChatMentionsAndRepliesNotification.class), (PushProperty) C18O.A07(parcel, MessengerCommunityChatMentionsAndRepliesNotification.class), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                platformMenuSendMessageRow = new MessengerCommunityChatNotification((Message) C18O.A07(parcel, MessengerCommunityChatNotification.class), C2A9.valueOf(parcel.readString()), (ThreadKey) C18O.A07(parcel, MessengerCommunityChatNotification.class), (PushProperty) C18O.A07(parcel, MessengerCommunityChatNotification.class), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                platformMenuSendMessageRow = new MessengerCommunityDirectInviteNotification((ThreadKey) C18O.A07(parcel, MessengerCommunityDirectInviteNotification.class), (PushProperty) C18O.A07(parcel, MessengerCommunityDirectInviteNotification.class), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null, AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                platformMenuSendMessageRow = new MessengerCommunityInviteLinkJoinNotification((ThreadKey) C18O.A07(parcel, MessengerCommunityInviteLinkJoinNotification.class), (PushProperty) C18O.A07(parcel, MessengerCommunityInviteLinkJoinNotification.class), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                platformMenuSendMessageRow = new MessengerCommunityLevelDirectInviteNotification((PushProperty) C18O.A07(parcel, MessengerCommunityLevelDirectInviteNotification.class), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                String strA1512 = AbstractC165627oS.A15(parcel);
                String string29 = parcel.readString();
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                ThreadKey threadKey3 = (ThreadKey) C18O.A07(parcel, MessengerCommunityReactionNotification.class);
                String string32 = parcel.readString();
                String string33 = parcel.readString();
                PushProperty pushProperty = (PushProperty) C18O.A07(parcel, MessengerCommunityReactionNotification.class);
                boolean zA1S5 = C18P.A1S(parcel);
                String string34 = parcel.readString();
                String string35 = parcel.readString();
                String string36 = parcel.readString();
                boolean zA1S6 = C18P.A1S(parcel);
                boolean zA1S7 = C18P.A1S(parcel);
                String string37 = parcel.readString();
                C24750yX.A0G(strA1512, 1);
                AbstractC22363AkO.A1V(string29, string30, string31, threadKey3, string32);
                C24750yX.A0G(string33, 7);
                MessengerCommunityReactionNotification messengerCommunityReactionNotification = new MessengerCommunityReactionNotification(EnumC83273tb.A2N, pushProperty);
                ((CommunityMessagingNotification) messengerCommunityReactionNotification).A01 = threadKey3;
                ((CommunityMessagingNotification) messengerCommunityReactionNotification).A02 = pushProperty;
                ((CommunityMessagingNotification) messengerCommunityReactionNotification).A04 = null;
                ((CommunityMessagingNotification) messengerCommunityReactionNotification).A03 = null;
                ((CommunityMessagingNotification) messengerCommunityReactionNotification).A05 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                messengerCommunityReactionNotification.A07 = strA1512;
                messengerCommunityReactionNotification.A0B = string29;
                messengerCommunityReactionNotification.A09 = string30;
                messengerCommunityReactionNotification.A06 = string31;
                messengerCommunityReactionNotification.A00 = threadKey3;
                messengerCommunityReactionNotification.A02 = string32;
                messengerCommunityReactionNotification.A04 = string33;
                messengerCommunityReactionNotification.A01 = pushProperty;
                messengerCommunityReactionNotification.A0E = zA1S5;
                messengerCommunityReactionNotification.A05 = string34;
                messengerCommunityReactionNotification.A03 = string35;
                messengerCommunityReactionNotification.A08 = string36;
                messengerCommunityReactionNotification.A0C = zA1S6;
                messengerCommunityReactionNotification.A0D = zA1S7;
                messengerCommunityReactionNotification.A0A = string37;
                edit = messengerCommunityReactionNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                platformMenuSendMessageRow = new MessengerCommunityTrendingNotification((ThreadKey) C18O.A07(parcel, MessengerCommunityTrendingNotification.class), (PushProperty) C18O.A07(parcel, MessengerCommunityTrendingNotification.class), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null, AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                String strA1513 = AbstractC165627oS.A15(parcel);
                boolean zA1N4 = AnonymousClass001.A1N(parcel.readInt());
                boolean z3 = parcel.readInt() != 0;
                int i16 = parcel.readInt();
                int i17 = parcel.readInt();
                int i18 = parcel.readInt();
                int i19 = parcel.readInt();
                C24750yX.A0G(strA1513, 1);
                CommunityMessagingNotificationSurveyData communityMessagingNotificationSurveyData = new CommunityMessagingNotificationSurveyData();
                communityMessagingNotificationSurveyData.A04 = strA1513;
                communityMessagingNotificationSurveyData.A05 = zA1N4;
                communityMessagingNotificationSurveyData.A06 = z3;
                communityMessagingNotificationSurveyData.A03 = i16;
                communityMessagingNotificationSurveyData.A01 = i17;
                communityMessagingNotificationSurveyData.A00 = i18;
                communityMessagingNotificationSurveyData.A02 = i19;
                edit = communityMessagingNotificationSurveyData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                C24750yX.A0G(parcel, 0);
                platformMenuSendMessageRow = new PauseChatBottomSheetParams((ThreadKey) C18O.A07(parcel, PauseChatBottomSheetParams.class), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                C24750yX.A0G(parcel, 0);
                Function1 function1 = (Function1) parcel.readSerializable();
                PauseDurationController pauseDurationController = new PauseDurationController();
                pauseDurationController.A00 = function1;
                platformMenuSendMessageRow = pauseDurationController;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C24750yX.A0G(parcel, 0);
                Function1 function12 = (Function1) parcel.readSerializable();
                PauseReasonController pauseReasonController = new PauseReasonController();
                pauseReasonController.A00 = function12;
                platformMenuSendMessageRow = pauseReasonController;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                C24750yX.A0G(parcel, 0);
                platformMenuSendMessageRow = new PausedReasonData((PausedReasonEnum) C18O.A07(parcel, PausedReasonData.class), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                PausedCommunityBottomSheetModel pausedCommunityBottomSheetModel = new PausedCommunityBottomSheetModel();
                AbstractC22353AkE.A1T(pausedCommunityBottomSheetModel);
                pausedCommunityBottomSheetModel.A00 = parcel.readString();
                menuDialogParams = pausedCommunityBottomSheetModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                ChatTakedownBottomSheetModel chatTakedownBottomSheetModel = new ChatTakedownBottomSheetModel();
                AbstractC22353AkE.A1T(chatTakedownBottomSheetModel);
                if (parcel.readInt() == 0) {
                    chatTakedownBottomSheetModel.A00 = null;
                } else {
                    chatTakedownBottomSheetModel.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    chatTakedownBottomSheetModel.A01 = null;
                } else {
                    chatTakedownBottomSheetModel.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    chatTakedownBottomSheetModel.A02 = null;
                } else {
                    chatTakedownBottomSheetModel.A02 = parcel.readString();
                }
                chatTakedownBottomSheetModel.A05 = AbstractC93754aD.A1R(parcel.readInt());
                chatTakedownBottomSheetModel.A03 = parcel.readString();
                chatTakedownBottomSheetModel.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                menuDialogParams = chatTakedownBottomSheetModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                int iA004 = A00(parcel);
                ThreadBansModel threadBansModel = new ThreadBansModel();
                threadBansModel.A00 = iA004;
                edit = threadBansModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                CommunityMessagingThreadFullData communityMessagingThreadFullData = new CommunityMessagingThreadFullData();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(communityMessagingThreadFullData);
                int iA023 = 0;
                communityMessagingThreadFullData.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                communityMessagingThreadFullData.A06 = parcel.readInt() == 1;
                communityMessagingThreadFullData.A02 = parcel.readInt() == 0 ? null : (Uri) parcel.readParcelable(classLoaderA0Q3);
                communityMessagingThreadFullData.A03 = parcel.readString();
                communityMessagingThreadFullData.A00 = parcel.readLong();
                communityMessagingThreadFullData.A01 = parcel.readLong();
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i20 = parcel.readInt();
                while (iA023 < i20) {
                    iA023 = C18O.A02(parcel, hashSetA0x3, iA023);
                }
                communityMessagingThreadFullData.A04 = Collections.unmodifiableSet(hashSetA0x3);
                menuDialogParams = communityMessagingThreadFullData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                platformMenuSendMessageRow = new CommunityItemsDataFetcherUnreadCounts(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ComposerKeyboardZeroRatingParam composerKeyboardZeroRatingParam = new ComposerKeyboardZeroRatingParam();
                AbstractC22353AkE.A1T(composerKeyboardZeroRatingParam);
                composerKeyboardZeroRatingParam.A01 = parcel.readString();
                composerKeyboardZeroRatingParam.A00 = parcel.readInt() == 0 ? null : (ParcelableSecondaryData) ParcelableSecondaryData.CREATOR.createFromParcel(parcel);
                composerKeyboardZeroRatingParam.A02 = parcel.readString();
                menuDialogParams = composerKeyboardZeroRatingParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                C24750yX.A0G(parcel, 0);
                AvatarAudioMessagePose avatarAudioMessagePose = AvatarAudioMessagePose.A0D;
                int i21 = parcel.readInt();
                String string38 = parcel.readString();
                if (string38 == null) {
                    string38 = "";
                }
                String string39 = parcel.readString();
                String string40 = parcel.readString();
                if (string40 == null) {
                    string40 = "";
                }
                String string41 = parcel.readString();
                String string42 = parcel.readString();
                if (string42 == null) {
                    string42 = "";
                }
                long j8 = parcel.readLong();
                String string43 = parcel.readString();
                if (string43 == null) {
                    string43 = "";
                }
                String string44 = parcel.readString();
                if (string44 == null) {
                    string44 = "";
                }
                platformMenuSendMessageRow = new AvatarAudioMessagePose(string38, string39, string40, string41, string42, string43, string44, parcel.readString(), i21, j8);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                platformMenuSendMessageRow = new PlatformMenuHandleBarRow();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                String strA1514 = AbstractC165627oS.A15(parcel);
                if (strA1514 == null) {
                    throw AnonymousClass001.A0O();
                }
                PlatformMenuNavigateRow platformMenuNavigateRow = new PlatformMenuNavigateRow();
                platformMenuNavigateRow.A00 = strA1514;
                platformMenuNavigateRow.A01 = strA1514;
                edit = platformMenuNavigateRow;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                C24750yX.A0G(parcel, 0);
                CallToAction callToAction = (CallToAction) C18O.A07(parcel, CallToAction.class);
                if (callToAction == null) {
                    throw AnonymousClass001.A0O();
                }
                platformMenuSendMessageRow = new PlatformMenuOptionsRow(callToAction);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                C24750yX.A0G(parcel, 0);
                ArrayList arrayList = parcel.readArrayList(PlatformMenuRow.class.getClassLoader());
                C24750yX.A0K(arrayList, "null cannot be cast to non-null type java.util.ArrayList<com.facebook.messaging.composer.platformmenu.row.PlatformMenuRow>");
                C24750yX.A0G(arrayList, 1);
                PlatformMenuRowList platformMenuRowList = new PlatformMenuRowList();
                platformMenuRowList.A00 = arrayList;
                edit = platformMenuRowList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(parcel, 0);
                parcel.readTypedList(arrayListA0v, PlatformMenuRowList.CREATOR);
                ThreadKey threadKey4 = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
                boolean zA1R = AbstractC93754aD.A1R(parcel.readInt());
                Stack stack = new Stack();
                int size = arrayListA0v.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i22 = size - 1;
                        stack.push(ImmutableList.copyOf((Collection) ((PlatformMenuRowList) arrayListA0v.get(size)).A00));
                        if (i22 >= 0) {
                            size = i22;
                        }
                    }
                }
                if (threadKey4 == null) {
                    throw AnonymousClass001.A0O();
                }
                PlatformMenuSavedState platformMenuSavedState = new PlatformMenuSavedState();
                platformMenuSavedState.A01 = stack;
                platformMenuSavedState.A00 = threadKey4;
                platformMenuSavedState.A02 = zA1R;
                edit = platformMenuSavedState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                platformMenuSendMessageRow = new PlatformMenuSendMessageRow();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                platformMenuSendMessageRow = QuickReplyLoggingType.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                GmailConfirmationMethod$Params gmailConfirmationMethod$Params = new GmailConfirmationMethod$Params();
                gmailConfirmationMethod$Params.A00 = (Contactpoint) C18O.A07(parcel, Contactpoint.class);
                gmailConfirmationMethod$Params.A03 = parcel.readString();
                gmailConfirmationMethod$Params.A01 = NHP.A00(parcel.readString());
                String string45 = parcel.readString();
                if (!string45.equals("GOOGLE")) {
                    throw AnonymousClass001.A0L(string45);
                }
                gmailConfirmationMethod$Params.A02 = C0RG.A00;
                menuDialogParams = gmailConfirmationMethod$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                C24750yX.A0G(parcel, 0);
                FriendsSubTabTag friendsSubTabTag = (FriendsSubTabTag) FriendsSubTabTag.A00.get(parcel.readInt());
                int i23 = parcel.readInt();
                int i24 = parcel.readInt();
                friendsSubTabTag.nameResId = i23;
                friendsSubTabTag.viewId = i24;
                platformMenuSendMessageRow = friendsSubTabTag;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                String strA1515 = AbstractC165627oS.A15(parcel);
                String string46 = parcel.readString();
                if (string46.equals("PROMOTION")) {
                    num = C0RG.A00;
                } else if (string46.equals("PRE_CALL_DISCOVERY_CALL")) {
                    num = C0RG.A01;
                } else {
                    if (!string46.equals("PRE_CALL_DISCOVERY_MESSAGE")) {
                        throw AnonymousClass001.A0L(string46);
                    }
                    num = C0RG.A0C;
                }
                Object objCreateFromParcel = parcel.readInt() == 0 ? null : CowatchShareSheetOptions.CREATOR.createFromParcel(parcel);
                String string47 = parcel.readString();
                String string48 = parcel.readString();
                String string49 = parcel.readString();
                C18P.A1I(strA1515, num);
                CowatchShareModel cowatchShareModel = new CowatchShareModel();
                cowatchShareModel.A03 = strA1515;
                cowatchShareModel.A01 = num;
                cowatchShareModel.A00 = (CowatchShareSheetOptions) objCreateFromParcel;
                cowatchShareModel.A02 = string47;
                cowatchShareModel.A04 = string48;
                cowatchShareModel.A05 = string49;
                edit = cowatchShareModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                String strA1516 = AbstractC165627oS.A15(parcel);
                String string50 = parcel.readString();
                String string51 = parcel.readString();
                C18P.A1J(strA1516, string51);
                CowatchShareSheetOptions cowatchShareSheetOptions = new CowatchShareSheetOptions();
                cowatchShareSheetOptions.A02 = strA1516;
                cowatchShareSheetOptions.A00 = string50;
                cowatchShareSheetOptions.A01 = string51;
                edit = cowatchShareSheetOptions;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                C24750yX.A0G(parcel, 0);
                MessengerCowatchVideoStartedNotification messengerCowatchVideoStartedNotification = new MessengerCowatchVideoStartedNotification(parcel);
                String string52 = parcel.readString();
                if (string52 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerCowatchVideoStartedNotification.A03 = string52;
                String string53 = parcel.readString();
                if (string53 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerCowatchVideoStartedNotification.A01 = string53;
                Parcelable parcelableA072 = C18O.A07(parcel, ThreadKey.class);
                if (parcelableA072 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerCowatchVideoStartedNotification.A00 = (ThreadKey) parcelableA072;
                String string54 = parcel.readString();
                if (string54 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerCowatchVideoStartedNotification.A02 = string54;
                messengerCowatchVideoStartedNotification.A04 = C51T.A0L(parcel);
                edit = messengerCowatchVideoStartedNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                C24750yX.A0G(parcel, 0);
                long j9 = parcel.readLong();
                String string55 = parcel.readString();
                String string56 = parcel.readString();
                String string57 = parcel.readString();
                String string58 = parcel.readString();
                String string59 = parcel.readString();
                String string60 = parcel.readString();
                int i25 = parcel.readInt();
                String string61 = parcel.readString();
                AbstractC22363AkO.A1V(string55, string56, string57, string58, string59);
                C18O.A1Q(string60, 7, string61);
                DirectInvitePresetModel directInvitePresetModel = new DirectInvitePresetModel();
                directInvitePresetModel.A01 = j9;
                directInvitePresetModel.A05 = string55;
                directInvitePresetModel.A03 = string56;
                directInvitePresetModel.A07 = string57;
                directInvitePresetModel.A02 = string58;
                directInvitePresetModel.A04 = string59;
                directInvitePresetModel.A08 = string60;
                directInvitePresetModel.A00 = i25;
                directInvitePresetModel.A06 = string61;
                edit = directInvitePresetModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                platformMenuSendMessageRow = CommunityMemberListSource.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                SharedMediaDataModel sharedMediaDataModel = new SharedMediaDataModel();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(sharedMediaDataModel);
                int i26 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i26);
                for (int i27 = 0; i27 < i26; i27++) {
                    arrayListA0u4.add(parcel.readParcelable(classLoaderA0Q4));
                }
                sharedMediaDataModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u4);
                sharedMediaDataModel.A01 = parcel.readString();
                sharedMediaDataModel.A02 = parcel.readString();
                sharedMediaDataModel.A03 = parcel.readString();
                menuDialogParams = sharedMediaDataModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                ThreadKeyAndMedia threadKeyAndMedia = new ThreadKeyAndMedia();
                AbstractC22353AkE.A1T(threadKeyAndMedia);
                threadKeyAndMedia.A01 = parcel.readString();
                threadKeyAndMedia.A00 = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                menuDialogParams = threadKeyAndMedia;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                UserDataModel userDataModel = new UserDataModel();
                userDataModel.A00 = parcel.readInt() == 0 ? null : (User) parcel.readParcelable(C18O.A0Q(userDataModel));
                userDataModel.A01 = parcel.readString();
                userDataModel.A02 = parcel.readString();
                menuDialogParams = userDataModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                GroupMembersThreadSummary groupMembersThreadSummary = new GroupMembersThreadSummary();
                groupMembersThreadSummary.A00 = (ThreadSummary) C18O.A07(parcel, GroupMembersThreadSummary.class);
                menuDialogParams = groupMembersThreadSummary;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                C24750yX.A0G(parcel, 0);
                MessengerDeepSleepModeNotification messengerDeepSleepModeNotification = new MessengerDeepSleepModeNotification(parcel);
                String string62 = parcel.readString();
                if (string62 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerDeepSleepModeNotification.A01 = string62;
                String string63 = parcel.readString();
                if (string63 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerDeepSleepModeNotification.A00 = string63;
                messengerDeepSleepModeNotification.A02 = C51T.A0L(parcel);
                edit = messengerDeepSleepModeNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                ConfirmActionParams confirmActionParams = new ConfirmActionParams();
                confirmActionParams.A06 = parcel.readString();
                confirmActionParams.A05 = parcel.readString();
                confirmActionParams.A03 = parcel.readString();
                confirmActionParams.A01 = (FKF) parcel.readSerializable();
                confirmActionParams.A04 = parcel.readString();
                confirmActionParams.A00 = (FKF) parcel.readSerializable();
                confirmActionParams.A02 = parcel.readString();
                confirmActionParams.A07 = C51T.A0L(parcel);
                menuDialogParams = confirmActionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                MenuDialogItem menuDialogItem = new MenuDialogItem();
                menuDialogItem.A02 = parcel.readInt();
                menuDialogItem.A03 = parcel.readInt();
                menuDialogItem.A01 = parcel.readInt();
                menuDialogItem.A00 = parcel.readInt();
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                menuDialogItem.A06 = (CharSequence) creator.createFromParcel(parcel);
                menuDialogItem.A05 = (CharSequence) creator.createFromParcel(parcel);
                menuDialogItem.A07 = parcel.readString();
                menuDialogItem.A04 = C18O.A07(parcel, menuDialogItem.getClass());
                menuDialogParams = menuDialogItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = menuDialogParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                MenuDialogParams menuDialogParams2 = new MenuDialogParams();
                menuDialogParams2.A00 = parcel.readInt();
                menuDialogParams2.A03 = parcel.readString();
                menuDialogParams2.A04 = false;
                ClassLoader classLoader = MenuDialogItem.class.getClassLoader();
                menuDialogParams2.A01 = ImmutableList.copyOf((Collection) parcel.readArrayList(classLoader));
                Bundle bundle = parcel.readBundle(classLoader);
                Object objA02 = null;
                if (bundle != null) {
                    try {
                        objA02 = NQ3.A02(bundle, "extra_data");
                        if (objA02 instanceof Bundle) {
                            ((Bundle) objA02).setClassLoader(classLoader);
                        }
                        menuDialogParams2.A02 = objA02;
                        menuDialogParams = menuDialogParams2;
                    } catch (IllegalStateException unused) {
                        menuDialogParams2.A02 = null;
                        menuDialogParams = menuDialogParams2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    platformMenuSendMessageRow = menuDialogParams;
                } else {
                    menuDialogParams2.A02 = objA02;
                    menuDialogParams = menuDialogParams2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    platformMenuSendMessageRow = menuDialogParams;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                C24750yX.A0G(parcel, 0);
                Object value = parcel.readValue(EbDefaultUpsellBottomSheetViewModel$Lce.Content.class.getClassLoader());
                EbDefaultUpsellBottomSheetViewModel$Lce.Content content = new EbDefaultUpsellBottomSheetViewModel$Lce.Content();
                content.A00 = value;
                edit = content;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                C24750yX.A0G(parcel, 0);
                Object value2 = parcel.readValue(EbDefaultUpsellBottomSheetViewModel$Lce.Failure.class.getClassLoader());
                EbDefaultUpsellBottomSheetViewModel$Lce.Failure failure = new EbDefaultUpsellBottomSheetViewModel$Lce.Failure();
                failure.A00 = value2;
                edit = failure;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                C24750yX.A0G(parcel, 0);
                parcel.readInt();
                platformMenuSendMessageRow = EbDefaultUpsellBottomSheetViewModel$Lce.Loading.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                int iA005 = A00(parcel);
                boolean zA1S8 = C18P.A1S(parcel);
                PinSetupViewData$FragmentResult pinSetupViewData$FragmentResult = new PinSetupViewData$FragmentResult();
                pinSetupViewData$FragmentResult.A00 = iA005;
                pinSetupViewData$FragmentResult.A01 = zA1S8;
                edit = pinSetupViewData$FragmentResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                C24750yX.A0G(parcel, 0);
                parcel.readInt();
                platformMenuSendMessageRow = ViewState.Loading.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                String strA1517 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA1517, 1);
                ViewState.LockedOutError lockedOutError = new ViewState.LockedOutError();
                lockedOutError.A00 = strA1517;
                edit = lockedOutError;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                C24750yX.A0G(parcel, 0);
                parcel.readInt();
                platformMenuSendMessageRow = ViewState.NoError.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                String strA1518 = AbstractC165627oS.A15(parcel);
                int i28 = parcel.readInt();
                long j10 = parcel.readLong();
                C24750yX.A0G(strA1518, 1);
                ViewState.RequestLimitError requestLimitError = new ViewState.RequestLimitError();
                requestLimitError.A02 = strA1518;
                requestLimitError.A00 = i28;
                requestLimitError.A01 = j10;
                edit = requestLimitError;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                String strA1519 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA1519, 1);
                ViewState.SomeError someError = new ViewState.SomeError();
                someError.A00 = strA1519;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = someError;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                String strA1520 = AbstractC165627oS.A15(parcel);
                String string64 = parcel.readString();
                C18P.A1I(strA1520, string64);
                DeviceInfo deviceInfo = new DeviceInfo();
                deviceInfo.A00 = strA1520;
                deviceInfo.A01 = string64;
                edit = deviceInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                Long lA0a6 = A00(parcel) == 0 ? null : C18O.A0a(parcel);
                UserAction.Action.Edit edit2 = new UserAction.Action.Edit();
                edit2.A00 = lA0a6;
                edit = edit2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                platformMenuSendMessageRow = edit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                C24750yX.A0G(parcel, 0);
                parcel.readInt();
                platformMenuSendMessageRow = UserAction.Action.Reaction.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                C24750yX.A0G(parcel, 0);
                parcel.readInt();
                platformMenuSendMessageRow = UserAction.Action.TopLevelMessage.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f914$t) {
            case 0:
                return new ChatHeadMessageNotification[i];
            case 1:
                return new AdminActionsLoggingExtras[i];
            case 2:
                return new CommunityRule[i];
            case 3:
                return new AdminAssistCommandSequence[i];
            case 4:
                return new AdminAssistCommandSequenceViewModel[i];
            case 5:
                return new HintCardParams[i];
            case 6:
                return new CommunityMessagingLoggerModel[i];
            case 7:
                return new ChannelCreationRequestStatus[i];
            case 8:
                return new ChannelCreationViewState[i];
            case 9:
                return new ChannelJoiningBottomSheetModel[i];
            case 10:
                return new ChannelJoiningBottomSheetSubtitleModel[i];
            case 11:
                return new ChatCaptainEducationSheetParams[i];
            case 12:
                return new ChatTemplate[i];
            case 13:
                return new CommunityCreationState[i];
            case 14:
                return new CommunityTemplate[i];
            case 15:
                return new CommunityTopic[i];
            case 16:
                return new CommunityItem[i];
            case 17:
                return new CommunityItemKey[i];
            case 18:
                return new CommunityItemUriIcon[i];
            case 19:
                return new DisclosureBottomSheetParentSurface[i];
            case 20:
                return new CommunityMessagingEventCreationViewData$CommunityInfo[i];
            case 21:
                return new EventCreationState[i];
            case 22:
                return new LegacyCommunityEventExtensionParams[i];
            case 23:
                return new EventRsvpInputParams[i];
            case 24:
                return new EventRsvpState[i];
            case 25:
                return new C0130x90520c17[i];
            case 26:
                return new CommunityJoinChainingChatData[i];
            case 27:
                return new CommunityMessagingInviteLinkData[i];
            case 28:
                return new CommunityTabInfo[i];
            case 29:
                return new RequestToJoinChatInfo[i];
            case 30:
                return new RequestToJoinVersion[i];
            case 31:
                return new ChannelMember[i];
            case 32:
                return new Community[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new CommunityCreationStatus[i];
            case 34:
                return new CommunityExtraData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new CommunityMessagingCommunityType[i];
            case 36:
                return new CommunityMessagingFbGroupType[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new CommunityMessagingJoinFlowEntrypoint[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new Member[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new MemberActionsState[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new MemberInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new MemberRequestApprovalSetting[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new MessengerApprovalMode[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new CommunityMessagingDefaultNotification[i];
            case 44:
                return new MessengerCommunityChannelCreationNotification[i];
            case 45:
                return new MessengerCommunityChatJoinRequestAddedNotification[i];
            case 46:
                return new MessengerCommunityChatMentionsAndRepliesNotification[i];
            case 47:
                return new MessengerCommunityChatNotification[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new MessengerCommunityDirectInviteNotification[i];
            case 49:
                return new MessengerCommunityInviteLinkJoinNotification[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new MessengerCommunityLevelDirectInviteNotification[i];
            case 51:
                return new MessengerCommunityReactionNotification[i];
            case 52:
                return new MessengerCommunityTrendingNotification[i];
            case 53:
                return new CommunityMessagingNotificationSurveyData[i];
            case 54:
                return new PauseChatBottomSheetParams[i];
            case 55:
                return new PauseDurationController[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new PauseReasonController[i];
            case 57:
                return new PausedReasonData[i];
            case 58:
                return new PausedCommunityBottomSheetModel[i];
            case 59:
                return new ChatTakedownBottomSheetModel[i];
            case 60:
                return new ThreadBansModel[i];
            case 61:
                return new CommunityMessagingThreadFullData[i];
            case 62:
                return new CommunityItemsDataFetcherUnreadCounts[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new ComposerKeyboardZeroRatingParam[i];
            case 64:
                return new AvatarAudioMessagePose[i];
            case 65:
                return new PlatformMenuHandleBarRow[i];
            case 66:
                return new PlatformMenuNavigateRow[i];
            case 67:
                return new PlatformMenuOptionsRow[i];
            case 68:
                return new PlatformMenuRowList[i];
            case 69:
                return new PlatformMenuSavedState[i];
            case 70:
                return new PlatformMenuSendMessageRow[i];
            case 71:
                return new QuickReplyLoggingType[i];
            case 72:
                return new GmailConfirmationMethod$Params[i];
            case 73:
                return new FriendsSubTabTag[i];
            case 74:
                return new CowatchShareModel[i];
            case 75:
                return new CowatchShareSheetOptions[i];
            case 76:
                return new MessengerCowatchVideoStartedNotification[i];
            case 77:
                return new DirectInvitePresetModel[i];
            case 78:
                return new CommunityMemberListSource[i];
            case 79:
                return new SharedMediaDataModel[i];
            case 80:
                return new ThreadKeyAndMedia[i];
            case 81:
                return new UserDataModel[i];
            case 82:
                return new GroupMembersThreadSummary[i];
            case 83:
                return new MessengerDeepSleepModeNotification[i];
            case 84:
                return new ConfirmActionParams[i];
            case 85:
                return new MenuDialogItem[i];
            case 86:
                return new MenuDialogParams[i];
            case 87:
                return new EbDefaultUpsellBottomSheetViewModel$Lce.Content[i];
            case 88:
                return new EbDefaultUpsellBottomSheetViewModel$Lce.Failure[i];
            case 89:
                return new EbDefaultUpsellBottomSheetViewModel$Lce.Loading[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new PinSetupViewData$FragmentResult[i];
            case 91:
                return new ViewState.Loading[i];
            case 92:
                return new ViewState.LockedOutError[i];
            case 93:
                return new ViewState.NoError[i];
            case 94:
                return new ViewState.RequestLimitError[i];
            case 95:
                return new ViewState.SomeError[i];
            case 96:
                return new DeviceInfo[i];
            case 97:
                return new UserAction.Action.Edit[i];
            case 98:
                return new UserAction.Action.Reaction[i];
            case 99:
                return new UserAction.Action.TopLevelMessage[i];
            default:
                return C18N.A1Z();
        }
    }
}
