package p000X;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.messaging.phoneconfirmation.protocol.ResponseConfirmationCodeParams;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.messaging.photos.editing.model.LayerPosition;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.facebook.messaging.photos.view.DefaultPhotoMessageItem;
import com.facebook.messaging.photos.view.VideoMessageItem;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageLocation;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.platform.utilities.LinkShareMessageBatchOperation$Params;
import com.facebook.messaging.platform.utilities.OpenGraphMessageBatchOperation$Params;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.messaging.polling.plugins.interfaces.polldetailsdata.PollDetailsDataInterfaceSpec$DataSourceOverride;
import com.facebook.messaging.polling.plugins.interfaces.pollmutation.PollMutationHandlerInterfaceSpec$MutationHandlerOverride;
import com.facebook.messaging.polling.plugins.interfaces.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec$DataSourceOverride;
import com.facebook.messaging.professionalservices.appointmentreminder.shared.AppointmentReminderExtensionParams;
import com.facebook.messaging.professionalservices.booking.protocol.AppointmentQueryConfig$QueryScenario;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.messaging.profile.common.ProfileBottomSheetFragmentParams;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.messaging.profilepicture.notifications.FailedToSetProfilePictureNotification;
import com.facebook.messaging.profilepicture.protocol.GetLoggedInUserProfilePicGraphQlResult;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatParams;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatResult;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatSummary;
import com.facebook.messaging.publicchats.memberlist.model.Member;
import com.facebook.messaging.publicchats.memberlist.model.ParticipantsListSource;
import com.facebook.messaging.publicchats.notify.MessengerChannelsDefaultNotification;
import com.facebook.messaging.publicchats.notify.MessengerChannelsDirectInviteNotification;
import com.facebook.messaging.publicchats.notify.MessengerChannelsNewChannelNotification;
import com.facebook.messaging.publicchats.plugins.events.createeventcomposerentrypoint.params.PublicChatsEventExtensionParams;
import com.facebook.messaging.publicchats.prompts.composerextension.CreatePromptExtensionExtras;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetModel;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.messaging.reels.unreadviewer.model.SenderInfo;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Pending;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.messaging.registration.protocol.UpdateAccountRecoveryIdParams;
import com.facebook.messaging.rollcall.presentation.viewer.model.ContributionReactionsViewState;
import com.facebook.messaging.rooms.logging.model.RoomSuggestionLogData;
import com.facebook.messaging.rtc.analytics.model.RtcListItemTrackableItem;
import com.facebook.messaging.rtc.calllog.database.api.RtcCallLogInfo;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.messaging.rtc.crossprofile.model.CrossProfileDismissCallNotification;
import com.facebook.messaging.rtc.crossprofile.model.CrossProfileIncomingCallNotification;
import com.facebook.messaging.rtc.groupcall.notify.GroupCallUpdateNotification;
import com.facebook.messaging.rtc.incall.impl.links.sharedstate.api.VideoChatLinkJoiningContext;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardUserInfo;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.messaging.rtc.links.join.p065ui.JoinVideoChatData;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkParticipant;
import com.facebook.messaging.rtc.meetups.speakeasy.model.JoinableVideoChatAvailabilitySettings;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyRoomOptionsModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyTopicModel;
import com.facebook.messaging.rtc.safetywarning.SafetyWarningInterstitialViewState;
import com.facebook.messaging.search.capsection.CapSectionParam;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.FreeFormDataSourceIdentifier;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.search.lists.model.FTSMessageIndexProgress;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.messaging.search.lists.model.SearchViewerThreadModel;
import com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig;
import com.facebook.messaging.service.model.AddAdminsToGroupParams;
import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.messaging.service.model.AddMembersResult;
import com.facebook.messaging.service.model.CreateLocalAdminMessageParams;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import com.facebook.messaging.service.model.DeleteThreadParams;
import com.facebook.messaging.service.model.DeleteThreadsParams;
import com.facebook.messaging.service.model.DeliveredReceiptParams;
import com.facebook.messaging.service.model.EditDisplayNameParams;
import com.facebook.messaging.service.model.EditDisplayNameResult;
import com.facebook.messaging.service.model.EditPasswordParams;
import com.facebook.messaging.service.model.EditPasswordResult;
import com.facebook.messaging.service.model.EditUsernameParams;
import com.facebook.messaging.service.model.EditUsernameResult;
import com.facebook.messaging.service.model.FetchMessageParams;
import com.facebook.messaging.service.model.FetchMessageResult;
import com.facebook.messaging.service.model.FetchMessagesContextParams;
import com.facebook.messaging.service.model.FetchMessagesContextResult;
import com.facebook.messaging.service.model.FetchMoreMessagesParams;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesParams;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.push.constants.PushProperty;
import com.facebook.rtc.interfaces.LinkLogMetadata;
import com.facebook.rtc.interfaces.RtcCallVideoOptions;
import com.facebook.share.model.ShareItem;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EGL implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f1654$t;

    public EGL(int i) {
        this.f1654$t = i;
    }

    public static EGL A00(int i) {
        return new EGL(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1316:0x17eb A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v103 */
    /* JADX WARN: Type inference failed for: r15v105 */
    /* JADX WARN: Type inference failed for: r15v106 */
    /* JADX WARN: Type inference failed for: r15v107 */
    /* JADX WARN: Type inference failed for: r15v108 */
    /* JADX WARN: Type inference failed for: r15v109 */
    /* JADX WARN: Type inference failed for: r15v110 */
    /* JADX WARN: Type inference failed for: r15v111 */
    /* JADX WARN: Type inference failed for: r15v112 */
    /* JADX WARN: Type inference failed for: r15v113 */
    /* JADX WARN: Type inference failed for: r15v114 */
    /* JADX WARN: Type inference failed for: r15v115 */
    /* JADX WARN: Type inference failed for: r15v116 */
    /* JADX WARN: Type inference failed for: r15v117 */
    /* JADX WARN: Type inference failed for: r15v118 */
    /* JADX WARN: Type inference failed for: r15v119 */
    /* JADX WARN: Type inference failed for: r15v120 */
    /* JADX WARN: Type inference failed for: r15v121 */
    /* JADX WARN: Type inference failed for: r15v122 */
    /* JADX WARN: Type inference failed for: r15v123 */
    /* JADX WARN: Type inference failed for: r15v124 */
    /* JADX WARN: Type inference failed for: r15v125 */
    /* JADX WARN: Type inference failed for: r15v126 */
    /* JADX WARN: Type inference failed for: r15v127 */
    /* JADX WARN: Type inference failed for: r15v128 */
    /* JADX WARN: Type inference failed for: r15v129 */
    /* JADX WARN: Type inference failed for: r15v130 */
    /* JADX WARN: Type inference failed for: r15v131 */
    /* JADX WARN: Type inference failed for: r15v132 */
    /* JADX WARN: Type inference failed for: r15v133 */
    /* JADX WARN: Type inference failed for: r15v134 */
    /* JADX WARN: Type inference failed for: r15v135 */
    /* JADX WARN: Type inference failed for: r15v136 */
    /* JADX WARN: Type inference failed for: r15v137 */
    /* JADX WARN: Type inference failed for: r15v138 */
    /* JADX WARN: Type inference failed for: r15v139 */
    /* JADX WARN: Type inference failed for: r15v14, types: [com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel] */
    /* JADX WARN: Type inference failed for: r15v140 */
    /* JADX WARN: Type inference failed for: r15v141 */
    /* JADX WARN: Type inference failed for: r15v142 */
    /* JADX WARN: Type inference failed for: r15v143 */
    /* JADX WARN: Type inference failed for: r15v144 */
    /* JADX WARN: Type inference failed for: r15v145 */
    /* JADX WARN: Type inference failed for: r15v146 */
    /* JADX WARN: Type inference failed for: r15v147 */
    /* JADX WARN: Type inference failed for: r15v148 */
    /* JADX WARN: Type inference failed for: r15v149 */
    /* JADX WARN: Type inference failed for: r15v150 */
    /* JADX WARN: Type inference failed for: r15v151 */
    /* JADX WARN: Type inference failed for: r15v152 */
    /* JADX WARN: Type inference failed for: r15v153 */
    /* JADX WARN: Type inference failed for: r15v154 */
    /* JADX WARN: Type inference failed for: r15v155 */
    /* JADX WARN: Type inference failed for: r15v156 */
    /* JADX WARN: Type inference failed for: r15v157 */
    /* JADX WARN: Type inference failed for: r15v158 */
    /* JADX WARN: Type inference failed for: r15v159 */
    /* JADX WARN: Type inference failed for: r15v160 */
    /* JADX WARN: Type inference failed for: r15v161 */
    /* JADX WARN: Type inference failed for: r15v162 */
    /* JADX WARN: Type inference failed for: r15v163 */
    /* JADX WARN: Type inference failed for: r15v164 */
    /* JADX WARN: Type inference failed for: r15v165 */
    /* JADX WARN: Type inference failed for: r15v166 */
    /* JADX WARN: Type inference failed for: r15v167 */
    /* JADX WARN: Type inference failed for: r15v168 */
    /* JADX WARN: Type inference failed for: r15v169 */
    /* JADX WARN: Type inference failed for: r15v17, types: [com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched] */
    /* JADX WARN: Type inference failed for: r15v170 */
    /* JADX WARN: Type inference failed for: r15v171 */
    /* JADX WARN: Type inference failed for: r15v172 */
    /* JADX WARN: Type inference failed for: r15v173 */
    /* JADX WARN: Type inference failed for: r15v174 */
    /* JADX WARN: Type inference failed for: r15v175 */
    /* JADX WARN: Type inference failed for: r15v176 */
    /* JADX WARN: Type inference failed for: r15v177 */
    /* JADX WARN: Type inference failed for: r15v178 */
    /* JADX WARN: Type inference failed for: r15v179 */
    /* JADX WARN: Type inference failed for: r15v180 */
    /* JADX WARN: Type inference failed for: r15v181 */
    /* JADX WARN: Type inference failed for: r15v182 */
    /* JADX WARN: Type inference failed for: r15v183 */
    /* JADX WARN: Type inference failed for: r15v184 */
    /* JADX WARN: Type inference failed for: r15v185 */
    /* JADX WARN: Type inference failed for: r15v19, types: [com.facebook.messaging.reactions.model.ReactionsSet] */
    /* JADX WARN: Type inference failed for: r15v20, types: [com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList] */
    /* JADX WARN: Type inference failed for: r15v21, types: [com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience] */
    /* JADX WARN: Type inference failed for: r15v24, types: [com.facebook.messaging.publicchats.prompts.composerextension.CreatePromptExtensionExtras] */
    /* JADX WARN: Type inference failed for: r15v29, types: [com.facebook.messaging.publicchats.memberlist.model.ParticipantsListSource] */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.facebook.messaging.search.constants.ClientDataSourceIdentifier] */
    /* JADX WARN: Type inference failed for: r15v31, types: [com.facebook.messaging.polling.plugins.interfaces.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec$DataSourceOverride] */
    /* JADX WARN: Type inference failed for: r15v32, types: [com.facebook.messaging.polling.plugins.interfaces.pollmutation.PollMutationHandlerInterfaceSpec$MutationHandlerOverride] */
    /* JADX WARN: Type inference failed for: r15v33, types: [com.facebook.messaging.polling.plugins.interfaces.polldetailsdata.PollDetailsDataInterfaceSpec$DataSourceOverride] */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v35, types: [com.facebook.messaging.platform.utilities.OpenGraphMessageBatchOperation$Params, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v37, types: [com.facebook.messaging.pinnedmessages.model.PinnedMessageLocation] */
    /* JADX WARN: Type inference failed for: r15v38, types: [com.facebook.messaging.photos.view.VideoMessageItem] */
    /* JADX WARN: Type inference failed for: r15v4, types: [com.facebook.messaging.search.constants.ClientDataSourceIdentifier] */
    /* JADX WARN: Type inference failed for: r15v40, types: [com.facebook.messaging.photos.editing.layer.Layer, com.facebook.messaging.photos.editing.photolayer.PhotoLayer] */
    /* JADX WARN: Type inference failed for: r15v41, types: [com.facebook.messaging.photos.editing.model.LayerPosition] */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r15v44, types: [com.facebook.messaging.photos.editing.layer.Layer] */
    /* JADX WARN: Type inference failed for: r15v93, types: [com.facebook.messaging.professionalservices.booking.protocol.AppointmentQueryConfig$QueryScenario] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Object messageSearchMatchRangesModel;
        Integer num;
        switch (this.f1654$t) {
            case 0:
                PhoneNumberParam phoneNumberParam = new PhoneNumberParam();
                phoneNumberParam.A02 = parcel.readString();
                phoneNumberParam.A00 = parcel.readString();
                phoneNumberParam.A01 = parcel.readString();
                messageSearchMatchRangesModel = phoneNumberParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return messageSearchMatchRangesModel;
            case 1:
                RecoveredAccount recoveredAccount = new RecoveredAccount();
                recoveredAccount.A00 = parcel.readInt();
                recoveredAccount.A01 = parcel.readString();
                recoveredAccount.A02 = parcel.readString();
                recoveredAccount.A04 = parcel.readString();
                recoveredAccount.A03 = parcel.readString();
                recoveredAccount.A06 = parcel.readString();
                recoveredAccount.A07 = C51T.A0L(parcel);
                recoveredAccount.A05 = parcel.readString();
                messageSearchMatchRangesModel = recoveredAccount;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                RequestConfirmationCodeParams requestConfirmationCodeParams = new RequestConfirmationCodeParams();
                requestConfirmationCodeParams.A0B = AnonymousClass001.A1P(parcel.readInt(), 1);
                requestConfirmationCodeParams.A08 = C18P.A1T(parcel);
                requestConfirmationCodeParams.A04 = parcel.readString();
                requestConfirmationCodeParams.A05 = parcel.readString();
                requestConfirmationCodeParams.A03 = parcel.readString();
                requestConfirmationCodeParams.A02 = parcel.readString();
                requestConfirmationCodeParams.A07 = parcel.readString();
                requestConfirmationCodeParams.A06 = parcel.readString();
                requestConfirmationCodeParams.A01 = (InstagramUserInfo) C18O.A07(parcel, InstagramUserInfo.class);
                requestConfirmationCodeParams.A00 = parcel.readInt();
                requestConfirmationCodeParams.A0A = C18P.A1T(parcel);
                requestConfirmationCodeParams.A09 = ECI.A1Z(parcel);
                messageSearchMatchRangesModel = requestConfirmationCodeParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                ResponseConfirmationCodeParams responseConfirmationCodeParams = new ResponseConfirmationCodeParams();
                responseConfirmationCodeParams.A02 = (RequestConfirmationCodeParams) C18O.A07(parcel, RequestConfirmationCodeParams.class);
                responseConfirmationCodeParams.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                responseConfirmationCodeParams.A04 = ECI.A1Z(parcel);
                responseConfirmationCodeParams.A03 = parcel.readString();
                responseConfirmationCodeParams.A00 = (RecoveredAccount) C18O.A07(parcel, RecoveredAccount.class);
                responseConfirmationCodeParams.A01 = (RecoveredAccount) C18O.A07(parcel, RecoveredAccount.class);
                messageSearchMatchRangesModel = responseConfirmationCodeParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                C24750yX.A0G(parcel, 0);
                messageSearchMatchRangesModel = new Layer(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                TextLayer textLayer = new TextLayer(parcel);
                textLayer.A04 = -1;
                textLayer.A06 = 1;
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                if (creator != null) {
                    textLayer.A0A = (CharSequence) creator.createFromParcel(parcel);
                }
                textLayer.A05 = parcel.readInt();
                textLayer.A06 = parcel.readInt();
                textLayer.A00 = parcel.readFloat();
                textLayer.A02 = parcel.readFloat();
                textLayer.A01 = parcel.readFloat();
                textLayer.A08 = FKG.CLEAR;
                textLayer.A07 = null;
                textLayer.A0C = false;
                textLayer.A0D = true;
                textLayer.A0E = false;
                textLayer.A09 = EnumC32439FKg.REGULAR;
                textLayer.A0B = C0RG.A00;
                messageSearchMatchRangesModel = textLayer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                messageSearchMatchRangesModel = new LayerPosition(ECI.A01(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                C24750yX.A0G(parcel, 0);
                messageSearchMatchRangesModel = new PhotoLayer(parcel);
                messageSearchMatchRangesModel.A09 = AnonymousClass001.A0t();
                messageSearchMatchRangesModel.A0A = true;
                messageSearchMatchRangesModel.A07 = parcel.readInt();
                messageSearchMatchRangesModel.A04 = parcel.readInt();
                messageSearchMatchRangesModel.A02 = parcel.readFloat();
                messageSearchMatchRangesModel.A01 = parcel.readFloat();
                messageSearchMatchRangesModel.A03 = parcel.readFloat();
                messageSearchMatchRangesModel.A00 = parcel.readFloat();
                messageSearchMatchRangesModel.A05 = parcel.readInt();
                messageSearchMatchRangesModel.A08 = (Uri) C18O.A07(parcel, Uri.class);
                messageSearchMatchRangesModel.A06 = parcel.readInt();
                parcel.readTypedList(messageSearchMatchRangesModel.A09, Uri.CREATOR);
                messageSearchMatchRangesModel.A0A = parcel.readInt() == 1;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                C24750yX.A0G(parcel, 0);
                DefaultPhotoMessageItem defaultPhotoMessageItem = new DefaultPhotoMessageItem();
                defaultPhotoMessageItem.A04 = true;
                defaultPhotoMessageItem.A03 = true;
                Parcelable parcelableA07 = C18O.A07(parcel, ImageAttachmentData.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                defaultPhotoMessageItem.A00 = (ImageAttachmentData) parcelableA07;
                Parcelable parcelableA072 = C18O.A07(parcel, MediaResource.class);
                if (parcelableA072 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                defaultPhotoMessageItem.A02 = (MediaResource) parcelableA072;
                Parcelable parcelableA073 = C18O.A07(parcel, Message.class);
                if (parcelableA073 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                defaultPhotoMessageItem.A01 = (Message) parcelableA073;
                messageSearchMatchRangesModel = defaultPhotoMessageItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                C24750yX.A0G(parcel, 0);
                Parcelable parcelableA074 = C18O.A07(parcel, VideoAttachmentData.class);
                if (parcelableA074 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                VideoAttachmentData videoAttachmentData = (VideoAttachmentData) parcelableA074;
                Parcelable parcelableA075 = C18O.A07(parcel, Message.class);
                if (parcelableA075 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messageSearchMatchRangesModel = new VideoMessageItem(videoAttachmentData, (Message) parcelableA075);
                Parcelable parcelableA076 = C18O.A07(parcel, MediaResource.class);
                if (parcelableA076 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MediaResource mediaResource = (MediaResource) parcelableA076;
                C24750yX.A0G(mediaResource, 0);
                messageSearchMatchRangesModel.A00 = mediaResource;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                messageSearchMatchRangesModel = PinnedMessageLocation.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                PinnedMessageMetadata pinnedMessageMetadata = new PinnedMessageMetadata();
                pinnedMessageMetadata.A01 = ECI.A03(parcel, pinnedMessageMetadata) == 0 ? null : PinnedMessageLocation.values()[parcel.readInt()];
                pinnedMessageMetadata.A00 = parcel.readLong();
                messageSearchMatchRangesModel = pinnedMessageMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                C24750yX.A0G(parcel, 0);
                try {
                    LinkShareMessageBatchOperation$Params linkShareMessageBatchOperation$Params = new LinkShareMessageBatchOperation$Params();
                    linkShareMessageBatchOperation$Params.A00 = (ShareItem) C18O.A07(parcel, ShareItem.class);
                    messageSearchMatchRangesModel = linkShareMessageBatchOperation$Params;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                break;
            case 13:
                C24750yX.A0G(parcel, 0);
                try {
                    messageSearchMatchRangesModel = new OpenGraphMessageBatchOperation$Params();
                    messageSearchMatchRangesModel.A01 = (ShareItem) C18O.A07(parcel, ShareItem.class);
                    messageSearchMatchRangesModel.A00 = parcel.readBundle();
                    messageSearchMatchRangesModel.A02 = parcel.readString();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } catch (IOException unused) {
                    messageSearchMatchRangesModel = 0;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                PollingInputParams pollingInputParams = new PollingInputParams();
                if (ECI.A03(parcel, pollingInputParams) == 0) {
                    pollingInputParams.A00 = null;
                } else {
                    pollingInputParams.A00 = EnumC198449Za.values()[parcel.readInt()];
                }
                int iA02 = 0;
                pollingInputParams.A06 = AbstractC93754aD.A1R(parcel.readInt());
                if (parcel.readInt() == 0) {
                    pollingInputParams.A03 = null;
                } else {
                    pollingInputParams.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    pollingInputParams.A02 = null;
                } else {
                    int i = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                    while (iA02 < i) {
                        iA02 = C18O.A02(parcel, arrayListA0u, iA02);
                    }
                    pollingInputParams.A02 = ImmutableList.copyOf((Collection) arrayListA0u);
                }
                pollingInputParams.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                pollingInputParams.A05 = C18P.A0j(parcel);
                pollingInputParams.A01 = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                messageSearchMatchRangesModel = pollingInputParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                PollingDraftOption pollingDraftOption = new PollingDraftOption();
                AbstractC22353AkE.A1T(pollingDraftOption);
                pollingDraftOption.A02 = parcel.readLong();
                pollingDraftOption.A00 = parcel.readInt();
                pollingDraftOption.A04 = parcel.readString();
                int iA022 = 0;
                pollingDraftOption.A07 = AnonymousClass001.A1P(parcel.readInt(), 1);
                pollingDraftOption.A08 = C18P.A1T(parcel);
                pollingDraftOption.A09 = ECI.A1Y(parcel);
                pollingDraftOption.A05 = parcel.readString();
                pollingDraftOption.A03 = parcel.readInt() == 0 ? null : AbstractC22359AkK.A0u(parcel, 3);
                pollingDraftOption.A01 = parcel.readInt();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i2 = parcel.readInt();
                while (iA022 < i2) {
                    iA022 = C18O.A02(parcel, hashSetA0x, iA022);
                }
                pollingDraftOption.A06 = Collections.unmodifiableSet(hashSetA0x);
                messageSearchMatchRangesModel = pollingDraftOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                PollingPublishedOption pollingPublishedOption = new PollingPublishedOption();
                ClassLoader classLoaderA0Q = C18O.A0Q(pollingPublishedOption);
                pollingPublishedOption.A03 = ECJ.A0h(parcel);
                int iA01 = 0;
                pollingPublishedOption.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                pollingPublishedOption.A07 = ECI.A1Y(parcel);
                pollingPublishedOption.A04 = parcel.readString();
                pollingPublishedOption.A05 = parcel.readString();
                int i3 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
                int iA023 = 0;
                while (iA023 < i3) {
                    iA023 = C18O.A02(parcel, arrayListA0u2, iA023);
                }
                pollingPublishedOption.A01 = ImmutableList.copyOf((Collection) arrayListA0u2);
                pollingPublishedOption.A00 = parcel.readInt();
                int i4 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i4);
                while (iA01 < i4) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u3, iA01);
                }
                pollingPublishedOption.A02 = ImmutableList.copyOf((Collection) arrayListA0u3);
                messageSearchMatchRangesModel = pollingPublishedOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                messageSearchMatchRangesModel = PollDetailsDataInterfaceSpec$DataSourceOverride.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                messageSearchMatchRangesModel = PollMutationHandlerInterfaceSpec$MutationHandlerOverride.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                messageSearchMatchRangesModel = PollVotersListDataProviderInterfaceSpec$DataSourceOverride.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                AppointmentReminderExtensionParams appointmentReminderExtensionParams = new AppointmentReminderExtensionParams();
                appointmentReminderExtensionParams.A01 = parcel.readLong();
                appointmentReminderExtensionParams.A02 = ECI.A0M(parcel);
                appointmentReminderExtensionParams.A07 = AnonymousClass001.A1P(parcel.readByte(), 1);
                appointmentReminderExtensionParams.A08 = parcel.readByte() == 1;
                appointmentReminderExtensionParams.A06 = parcel.readString();
                appointmentReminderExtensionParams.A03 = parcel.readString();
                appointmentReminderExtensionParams.A00 = parcel.readInt();
                appointmentReminderExtensionParams.A04 = parcel.readString();
                appointmentReminderExtensionParams.A05 = parcel.readString();
                messageSearchMatchRangesModel = appointmentReminderExtensionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                messageSearchMatchRangesModel = AppointmentQueryConfig$QueryScenario.valueOf(parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                ProfileSheet profileSheet = new ProfileSheet();
                profileSheet.A02 = ECI.A0x(parcel, profileSheet);
                if (parcel.readInt() == 0) {
                    profileSheet.A03 = null;
                } else {
                    profileSheet.A03 = parcel.readString();
                }
                profileSheet.A04 = parcel.readString();
                profileSheet.A01 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                profileSheet.A05 = parcel.readString();
                profileSheet.A06 = parcel.readString();
                profileSheet.A07 = parcel.readString();
                profileSheet.A08 = parcel.readString();
                profileSheet.A09 = parcel.readString();
                profileSheet.A0A = parcel.readString();
                profileSheet.A0B = parcel.readString();
                profileSheet.A0C = parcel.readString();
                profileSheet.A0D = parcel.readString();
                profileSheet.A00 = parcel.readLong();
                messageSearchMatchRangesModel = profileSheet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = new ProfileBottomSheetFragmentParams();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(profileBottomSheetFragmentParams);
                if (parcel.readInt() == 0) {
                    profileBottomSheetFragmentParams.A02 = null;
                } else {
                    profileBottomSheetFragmentParams.A02 = (MigColorScheme) parcel.readParcelable(classLoaderA0Q2);
                }
                profileBottomSheetFragmentParams.A05 = parcel.readString();
                if (parcel.readInt() == 0) {
                    profileBottomSheetFragmentParams.A04 = null;
                } else {
                    profileBottomSheetFragmentParams.A04 = (ParcelableSecondaryData) ParcelableSecondaryData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    profileBottomSheetFragmentParams.A01 = null;
                } else {
                    profileBottomSheetFragmentParams.A01 = EnumC28011By.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    profileBottomSheetFragmentParams.A00 = null;
                } else {
                    profileBottomSheetFragmentParams.A00 = EnumC131656Hr.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    profileBottomSheetFragmentParams.A06 = null;
                } else {
                    profileBottomSheetFragmentParams.A06 = parcel.readString();
                }
                profileBottomSheetFragmentParams.A03 = parcel.readInt() != 0 ? (User) parcel.readParcelable(classLoaderA0Q2) : null;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i5 = parcel.readInt();
                int iA024 = 0;
                while (iA024 < i5) {
                    iA024 = C18O.A02(parcel, hashSetA0x2, iA024);
                }
                profileBottomSheetFragmentParams.A07 = Collections.unmodifiableSet(hashSetA0x2);
                messageSearchMatchRangesModel = profileBottomSheetFragmentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                ProfileFragmentParams profileFragmentParams = new ProfileFragmentParams();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(profileFragmentParams);
                if (parcel.readInt() == 0) {
                    profileFragmentParams.A01 = null;
                } else {
                    profileFragmentParams.A01 = (MigColorScheme) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    profileFragmentParams.A03 = null;
                } else {
                    profileFragmentParams.A03 = (ParcelableSecondaryData) ParcelableSecondaryData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    profileFragmentParams.A00 = null;
                } else {
                    profileFragmentParams.A00 = EnumC28011By.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    profileFragmentParams.A04 = null;
                } else {
                    profileFragmentParams.A04 = (ContextualProfileLoggingData) ContextualProfileLoggingData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    profileFragmentParams.A05 = null;
                } else {
                    profileFragmentParams.A05 = parcel.readString();
                }
                profileFragmentParams.A02 = parcel.readInt() != 0 ? (User) parcel.readParcelable(classLoaderA0Q3) : null;
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i6 = parcel.readInt();
                int iA025 = 0;
                while (iA025 < i6) {
                    iA025 = C18O.A02(parcel, hashSetA0x3, iA025);
                }
                profileFragmentParams.A06 = Collections.unmodifiableSet(hashSetA0x3);
                messageSearchMatchRangesModel = profileFragmentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                C24750yX.A0G(parcel, 0);
                FailedToSetProfilePictureNotification failedToSetProfilePictureNotification = new FailedToSetProfilePictureNotification(parcel);
                String string = parcel.readString();
                if (string == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                failedToSetProfilePictureNotification.A02 = string;
                String string2 = parcel.readString();
                if (string2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                failedToSetProfilePictureNotification.A01 = string2;
                String string3 = parcel.readString();
                if (string3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                failedToSetProfilePictureNotification.A00 = string3;
                failedToSetProfilePictureNotification.A03 = C51T.A0L(parcel);
                messageSearchMatchRangesModel = failedToSetProfilePictureNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                GetLoggedInUserProfilePicGraphQlResult getLoggedInUserProfilePicGraphQlResult = new GetLoggedInUserProfilePicGraphQlResult();
                getLoggedInUserProfilePicGraphQlResult.A01 = (PicSquare) C18O.A07(parcel, PicSquare.class);
                getLoggedInUserProfilePicGraphQlResult.A00 = TriState.fromDbValue(parcel.readInt());
                messageSearchMatchRangesModel = getLoggedInUserProfilePicGraphQlResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                CreatePublicChatParams createPublicChatParams = new CreatePublicChatParams();
                if (ECI.A03(parcel, createPublicChatParams) == 0) {
                    createPublicChatParams.A02 = null;
                } else {
                    createPublicChatParams.A02 = parcel.readString();
                }
                int iA026 = 0;
                createPublicChatParams.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                createPublicChatParams.A07 = C18P.A1T(parcel);
                createPublicChatParams.A08 = C18P.A1T(parcel);
                createPublicChatParams.A09 = ECI.A1Y(parcel);
                createPublicChatParams.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                int i7 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i7);
                int iA027 = 0;
                while (iA027 < i7) {
                    iA027 = C18O.A02(parcel, arrayListA0u4, iA027);
                }
                createPublicChatParams.A00 = ImmutableList.copyOf((Collection) arrayListA0u4);
                createPublicChatParams.A04 = C18P.A0j(parcel);
                int i8 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i8);
                while (iA026 < i8) {
                    iA026 = C18O.A02(parcel, arrayListA0u5, iA026);
                }
                createPublicChatParams.A01 = ImmutableList.copyOf((Collection) arrayListA0u5);
                createPublicChatParams.A05 = parcel.readString();
                messageSearchMatchRangesModel = createPublicChatParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                CreatePublicChatResult createPublicChatResult = new CreatePublicChatResult();
                createPublicChatResult.A00 = ECI.A03(parcel, createPublicChatResult) != 0 ? parcel.readString() : null;
                createPublicChatResult.A01 = C18P.A0j(parcel);
                messageSearchMatchRangesModel = createPublicChatResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                CreatePublicChatSummary createPublicChatSummary = new CreatePublicChatSummary();
                if (ECI.A03(parcel, createPublicChatSummary) == 0) {
                    createPublicChatSummary.A00 = null;
                } else {
                    createPublicChatSummary.A00 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    createPublicChatSummary.A01 = null;
                } else {
                    createPublicChatSummary.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    createPublicChatSummary.A02 = null;
                } else {
                    createPublicChatSummary.A02 = parcel.readString();
                }
                createPublicChatSummary.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                createPublicChatSummary.A05 = ECI.A1X(parcel);
                createPublicChatSummary.A04 = C18P.A0j(parcel);
                messageSearchMatchRangesModel = createPublicChatSummary;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                Member member = new Member();
                AbstractC22353AkE.A1T(member);
                member.A00 = parcel.readLong();
                member.A02 = parcel.readString();
                member.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                member.A09 = ECI.A1Z(parcel);
                member.A03 = parcel.readString();
                member.A04 = parcel.readString();
                member.A05 = parcel.readString();
                member.A01 = parcel.readLong();
                member.A06 = parcel.readString();
                member.A07 = parcel.readString();
                messageSearchMatchRangesModel = member;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                messageSearchMatchRangesModel = ParticipantsListSource.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                Integer numA00 = parcel.readInt() == 0 ? null : GEN.A00(parcel.readString());
                String string8 = parcel.readString();
                PushProperty pushProperty = (PushProperty) C18O.A07(parcel, MessengerChannelsDefaultNotification.class);
                EnumC83273tb enumC83273tbValueOf = EnumC83273tb.valueOf(parcel.readString());
                Integer numA0W = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                C18Q.A0W(strA15, string4, string5);
                C24750yX.A0G(enumC83273tbValueOf, 9);
                MessengerChannelsDefaultNotification messengerChannelsDefaultNotification = new MessengerChannelsDefaultNotification(enumC83273tbValueOf, pushProperty);
                messengerChannelsDefaultNotification.A09 = strA15;
                messengerChannelsDefaultNotification.A06 = string4;
                messengerChannelsDefaultNotification.A05 = string5;
                messengerChannelsDefaultNotification.A08 = string6;
                messengerChannelsDefaultNotification.A07 = string7;
                messengerChannelsDefaultNotification.A03 = numA00;
                messengerChannelsDefaultNotification.A04 = string8;
                messengerChannelsDefaultNotification.A01 = pushProperty;
                messengerChannelsDefaultNotification.A00 = enumC83273tbValueOf;
                messengerChannelsDefaultNotification.A02 = numA0W;
                messageSearchMatchRangesModel = messengerChannelsDefaultNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                String strA152 = AbstractC165627oS.A15(parcel);
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                PushProperty pushProperty2 = (PushProperty) C18O.A07(parcel, MessengerChannelsDirectInviteNotification.class);
                AbstractC22363AkO.A1U(strA152, string9, string10, string11);
                MessengerChannelsDirectInviteNotification messengerChannelsDirectInviteNotification = new MessengerChannelsDirectInviteNotification(EnumC83273tb.A1t, pushProperty2);
                messengerChannelsDirectInviteNotification.A05 = strA152;
                messengerChannelsDirectInviteNotification.A03 = string9;
                messengerChannelsDirectInviteNotification.A01 = string10;
                messengerChannelsDirectInviteNotification.A02 = string11;
                messengerChannelsDirectInviteNotification.A04 = string12;
                messengerChannelsDirectInviteNotification.A00 = pushProperty2;
                messageSearchMatchRangesModel = messengerChannelsDirectInviteNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                String strA153 = AbstractC165627oS.A15(parcel);
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                PushProperty pushProperty3 = (PushProperty) C18O.A07(parcel, MessengerChannelsNewChannelNotification.class);
                String string17 = parcel.readString();
                AbstractC22363AkO.A1U(strA153, string13, string14, string15);
                MessengerChannelsNewChannelNotification messengerChannelsNewChannelNotification = new MessengerChannelsNewChannelNotification(EnumC83273tb.A1u, pushProperty3);
                messengerChannelsNewChannelNotification.A06 = strA153;
                messengerChannelsNewChannelNotification.A04 = string13;
                messengerChannelsNewChannelNotification.A01 = string14;
                messengerChannelsNewChannelNotification.A03 = string15;
                messengerChannelsNewChannelNotification.A05 = string16;
                messengerChannelsNewChannelNotification.A00 = pushProperty3;
                messengerChannelsNewChannelNotification.A02 = string17;
                messageSearchMatchRangesModel = messengerChannelsNewChannelNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(parcel, 0);
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, PublicChatsEventExtensionParams.class);
                String string18 = parcel.readString();
                C18P.A1I(threadKey, string18);
                PublicChatsEventExtensionParams publicChatsEventExtensionParams = new PublicChatsEventExtensionParams();
                publicChatsEventExtensionParams.A00 = threadKey;
                publicChatsEventExtensionParams.A01 = string18;
                messageSearchMatchRangesModel = publicChatsEventExtensionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                messageSearchMatchRangesModel = new CreatePromptExtensionExtras((ThreadKey) C18O.A07(parcel, CreatePromptExtensionExtras.class));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel = new ChannelTakedownBottomSheetModel();
                channelTakedownBottomSheetModel.A01 = ECI.A03(parcel, channelTakedownBottomSheetModel) != 0 ? parcel.readString() : null;
                channelTakedownBottomSheetModel.A03 = ECI.A1X(parcel);
                channelTakedownBottomSheetModel.A00 = (ThreadSummary) ThreadSummary.CREATOR.createFromParcel(parcel);
                channelTakedownBottomSheetModel.A02 = C18P.A0j(parcel);
                messageSearchMatchRangesModel = channelTakedownBottomSheetModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24750yX.A0G(parcel, 0);
                MessengerQuickPromotionViewModel.BulletListItem bulletListItem = new MessengerQuickPromotionViewModel.BulletListItem();
                bulletListItem.A03 = parcel.readString();
                bulletListItem.A02 = parcel.readString();
                bulletListItem.A01 = parcel.readString();
                bulletListItem.A00 = parcel.readString();
                messageSearchMatchRangesModel = bulletListItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C24750yX.A0G(parcel, 0);
                MessengerQuickPromotionViewModel messengerQuickPromotionViewModel = new MessengerQuickPromotionViewModel();
                messengerQuickPromotionViewModel.A00 = parcel.readLong();
                messengerQuickPromotionViewModel.A09 = parcel.readString();
                messengerQuickPromotionViewModel.A05 = parcel.readString();
                messengerQuickPromotionViewModel.A06 = parcel.readString();
                messengerQuickPromotionViewModel.A07 = parcel.readString();
                messengerQuickPromotionViewModel.A08 = parcel.readString();
                messengerQuickPromotionViewModel.A03 = C18O.A0a(parcel);
                messengerQuickPromotionViewModel.A04 = C18O.A0a(parcel);
                messengerQuickPromotionViewModel.A02 = C18O.A0a(parcel);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                parcel.readTypedList(arrayListA0t, MessengerQuickPromotionViewModel.BulletListItem.CREATOR);
                messengerQuickPromotionViewModel.A01 = ImmutableList.copyOf((Collection) arrayListA0t);
                messageSearchMatchRangesModel = messengerQuickPromotionViewModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                messageSearchMatchRangesModel = new MsgrQuicksnapAudience(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String strA154 = AbstractC165627oS.A15(parcel);
                int i9 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i9);
                int iA028 = 0;
                while (iA028 != i9) {
                    iA028 = ECI.A02(parcel, MsgrQuicksnapAudience.CREATOR, arrayListA0u6, iA028);
                }
                messageSearchMatchRangesModel = new MsgrQuicksnapAudienceList(strA154, parcel.readString(), parcel.readString(), parcel.readString(), arrayListA0u6, C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                int iA012 = ECI.A01(parcel);
                LinkedHashSet linkedHashSet = new LinkedHashSet(iA012);
                int iA029 = 0;
                int iA0210 = 0;
                while (iA0210 != iA012) {
                    iA0210 = C18O.A02(parcel, linkedHashSet, iA0210);
                }
                int i10 = parcel.readInt();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(i10);
                while (iA029 != i10) {
                    iA029 = C18O.A02(parcel, linkedHashSet2, iA029);
                }
                messageSearchMatchRangesModel = new ReactionsSet(linkedHashSet, linkedHashSet2);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                String strA155 = AbstractC165627oS.A15(parcel);
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                C18P.A1J(strA155, string20);
                SenderInfo senderInfo = new SenderInfo();
                senderInfo.A00 = strA155;
                senderInfo.A01 = string19;
                senderInfo.A03 = string20;
                senderInfo.A02 = string21;
                messageSearchMatchRangesModel = senderInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                messageSearchMatchRangesModel = new UnreadReelModel$ReceiverFetch$Fetched((SenderInfo) SenderInfo.CREATOR.createFromParcel(parcel), ECJ.A0b(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                String strA156 = AbstractC165627oS.A15(parcel);
                String string22 = parcel.readString();
                SenderInfo senderInfo2 = (SenderInfo) SenderInfo.CREATOR.createFromParcel(parcel);
                String string23 = parcel.readString();
                Long lA0b = ECJ.A0b(parcel);
                C18Q.A0W(strA156, string22, senderInfo2);
                UnreadReelModel$ReceiverFetch$Pending unreadReelModel$ReceiverFetch$Pending = new UnreadReelModel$ReceiverFetch$Pending();
                unreadReelModel$ReceiverFetch$Pending.A04 = strA156;
                unreadReelModel$ReceiverFetch$Pending.A03 = string22;
                unreadReelModel$ReceiverFetch$Pending.A00 = senderInfo2;
                unreadReelModel$ReceiverFetch$Pending.A02 = string23;
                unreadReelModel$ReceiverFetch$Pending.A01 = lA0b;
                messageSearchMatchRangesModel = unreadReelModel$ReceiverFetch$Pending;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                String strA157 = AbstractC165627oS.A15(parcel);
                String string24 = parcel.readString();
                SenderInfo senderInfo3 = (SenderInfo) SenderInfo.CREATOR.createFromParcel(parcel);
                String string25 = parcel.readString();
                Long lA0b2 = ECJ.A0b(parcel);
                C18Q.A0W(strA157, string24, senderInfo3);
                UnreadReelModel.SenderCopy senderCopy = new UnreadReelModel.SenderCopy();
                senderCopy.A04 = strA157;
                senderCopy.A03 = string24;
                senderCopy.A00 = senderInfo3;
                senderCopy.A02 = string25;
                senderCopy.A01 = lA0b2;
                messageSearchMatchRangesModel = senderCopy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                int iA013 = ECI.A01(parcel);
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(iA013);
                int iA014 = 0;
                while (iA014 != iA013) {
                    iA014 = C18O.A01(parcel, UnreadReelsViewerModel.class.getClassLoader(), arrayListA0u7, iA014);
                }
                messageSearchMatchRangesModel = new UnreadReelsViewerModel(arrayListA0u7, parcel.readInt() != 0);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                UpdateAccountRecoveryIdParams updateAccountRecoveryIdParams = new UpdateAccountRecoveryIdParams();
                updateAccountRecoveryIdParams.A00 = parcel.readString();
                messageSearchMatchRangesModel = updateAccountRecoveryIdParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                C24750yX.A0G(parcel, 0);
                ImmutableMultimap immutableMultimap = (ImmutableMultimap) parcel.readSerializable();
                String string26 = parcel.readString();
                C24750yX.A0G(immutableMultimap, 1);
                ContributionReactionsViewState contributionReactionsViewState = new ContributionReactionsViewState();
                contributionReactionsViewState.A00 = immutableMultimap;
                contributionReactionsViewState.A01 = string26;
                messageSearchMatchRangesModel = contributionReactionsViewState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C24750yX.A0G(parcel, 0);
                RoomSuggestionLogData roomSuggestionLogData = new RoomSuggestionLogData();
                roomSuggestionLogData.A02 = parcel.readLong();
                roomSuggestionLogData.A05 = parcel.readString();
                roomSuggestionLogData.A00 = parcel.readInt();
                roomSuggestionLogData.A01 = parcel.readInt();
                roomSuggestionLogData.A04 = parcel.readString();
                roomSuggestionLogData.A03 = parcel.readString();
                messageSearchMatchRangesModel = roomSuggestionLogData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                C24750yX.A0G(parcel, 0);
                RtcListItemTrackableItem rtcListItemTrackableItem = new RtcListItemTrackableItem();
                rtcListItemTrackableItem.A01 = parcel.readInt();
                rtcListItemTrackableItem.A00 = parcel.readInt();
                Enum enumA06 = C51T.A06(parcel, FKU.class);
                if (enumA06 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                rtcListItemTrackableItem.A02 = (FKU) enumA06;
                rtcListItemTrackableItem.A05 = parcel.readString();
                String string27 = parcel.readString();
                if (string27 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                rtcListItemTrackableItem.A03 = string27;
                String string28 = parcel.readString();
                if (string28 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                rtcListItemTrackableItem.A04 = string28;
                messageSearchMatchRangesModel = rtcListItemTrackableItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                RtcCallLogInfo rtcCallLogInfo = new RtcCallLogInfo();
                rtcCallLogInfo.A04 = parcel.readLong();
                rtcCallLogInfo.A06 = ECI.A0M(parcel);
                rtcCallLogInfo.A07 = parcel.readString();
                int i11 = parcel.readInt();
                if (i11 < 0 || i11 > 4) {
                    i11 = 0;
                }
                rtcCallLogInfo.A02 = i11;
                int i12 = parcel.readInt();
                if (i12 < 0 || i12 > 4) {
                    i12 = 0;
                }
                rtcCallLogInfo.A00 = i12;
                int i13 = parcel.readInt();
                if (i13 < 0 || i13 > 5) {
                    i13 = 0;
                }
                rtcCallLogInfo.A01 = i13;
                rtcCallLogInfo.A05 = parcel.readLong();
                rtcCallLogInfo.A03 = parcel.readLong();
                rtcCallLogInfo.A08 = C18O.A1T(parcel.readInt());
                messageSearchMatchRangesModel = rtcCallLogInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                C24750yX.A0G(parcel, 0);
                MissedCallNotification missedCallNotification = new MissedCallNotification(parcel);
                missedCallNotification.A0D = parcel.readString();
                missedCallNotification.A0C = parcel.readString();
                missedCallNotification.A07 = parcel.readString();
                missedCallNotification.A0B = parcel.readString();
                missedCallNotification.A08 = parcel.readString();
                missedCallNotification.A09 = parcel.readString();
                missedCallNotification.A06 = parcel.readString();
                missedCallNotification.A0A = parcel.readString();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                missedCallNotification.A0E = arrayListA0t2;
                parcel.readStringList(arrayListA0t2);
                missedCallNotification.A00 = parcel.readLong();
                missedCallNotification.A0F = parcel.readInt() != 0;
                missedCallNotification.A05 = parcel.readString();
                missedCallNotification.A03 = new C4MI();
                missedCallNotification.A04 = AbstractC22359AkK.A0u(parcel, 3);
                missedCallNotification.A02 = ECI.A0M(parcel);
                missedCallNotification.A01 = (MessengerAccountType) C18O.A07(parcel, MessengerAccountType.class);
                messageSearchMatchRangesModel = missedCallNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                String strA158 = AbstractC165627oS.A15(parcel);
                PushProperty pushProperty4 = (PushProperty) C18O.A07(parcel, CrossProfileDismissCallNotification.class);
                C24750yX.A0G(strA158, 1);
                CrossProfileDismissCallNotification crossProfileDismissCallNotification = new CrossProfileDismissCallNotification(EnumC83273tb.A05, pushProperty4);
                crossProfileDismissCallNotification.A01 = strA158;
                crossProfileDismissCallNotification.A00 = pushProperty4;
                messageSearchMatchRangesModel = crossProfileDismissCallNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                String strA159 = AbstractC165627oS.A15(parcel);
                String string29 = parcel.readString();
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                String string32 = parcel.readString();
                String string33 = parcel.readString();
                MessengerAccountType messengerAccountType = (MessengerAccountType) C18O.A07(parcel, CrossProfileIncomingCallNotification.class);
                boolean zA1S = C18P.A1S(parcel);
                PushProperty pushProperty5 = (PushProperty) C18O.A07(parcel, CrossProfileIncomingCallNotification.class);
                C18P.A1I(strA159, string29);
                C18O.A1P(string32, 5, messengerAccountType);
                CrossProfileIncomingCallNotification crossProfileIncomingCallNotification = new CrossProfileIncomingCallNotification(EnumC83273tb.A06, pushProperty5);
                crossProfileIncomingCallNotification.A02 = strA159;
                crossProfileIncomingCallNotification.A05 = string29;
                crossProfileIncomingCallNotification.A06 = string30;
                crossProfileIncomingCallNotification.A07 = string31;
                crossProfileIncomingCallNotification.A03 = string32;
                crossProfileIncomingCallNotification.A04 = string33;
                crossProfileIncomingCallNotification.A00 = messengerAccountType;
                crossProfileIncomingCallNotification.A08 = zA1S;
                crossProfileIncomingCallNotification.A01 = pushProperty5;
                messageSearchMatchRangesModel = crossProfileIncomingCallNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C24750yX.A0G(parcel, 0);
                GroupCallUpdateNotification groupCallUpdateNotification = new GroupCallUpdateNotification(parcel);
                String string34 = parcel.readString();
                if (string34 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                groupCallUpdateNotification.A04 = string34;
                String string35 = parcel.readString();
                if (string35 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                groupCallUpdateNotification.A01 = string35;
                groupCallUpdateNotification.A05 = AbstractC33256FmW.A00(parcel.readString());
                groupCallUpdateNotification.A06 = C51T.A0L(parcel);
                groupCallUpdateNotification.A03 = parcel.readString();
                groupCallUpdateNotification.A00 = ECI.A0M(parcel);
                groupCallUpdateNotification.A02 = parcel.readString();
                groupCallUpdateNotification.A07 = C51T.A0L(parcel);
                messageSearchMatchRangesModel = groupCallUpdateNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                VideoChatLinkJoiningContext videoChatLinkJoiningContext = new VideoChatLinkJoiningContext();
                videoChatLinkJoiningContext.A00 = ECI.A0x(parcel, videoChatLinkJoiningContext);
                messageSearchMatchRangesModel = videoChatLinkJoiningContext;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                C24750yX.A0G(parcel, 0);
                Parcelable parcelableA077 = C18O.A07(parcel, User.class);
                if (parcelableA077 == null) {
                    throw AnonymousClass001.A0O();
                }
                User user = (User) parcelableA077;
                int i14 = parcel.readInt();
                int i15 = parcel.readInt();
                C24750yX.A0G(user, 1);
                ProfileCardUserInfo profileCardUserInfo = new ProfileCardUserInfo();
                profileCardUserInfo.A02 = user;
                profileCardUserInfo.A00 = i14;
                profileCardUserInfo.A01 = i15;
                messageSearchMatchRangesModel = profileCardUserInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                VideoChatLink videoChatLink = new VideoChatLink();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(videoChatLink);
                videoChatLink.A02 = parcel.readLong();
                int i16 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i16);
                int iA0211 = 0;
                int iA015 = 0;
                while (iA015 < i16) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u8, iA015);
                }
                videoChatLink.A07 = ImmutableList.copyOf((Collection) arrayListA0u8);
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() == 0) {
                    videoChatLink.A0C = null;
                } else {
                    videoChatLink.A0C = C18O.A0a(parcel);
                }
                videoChatLink.A0R = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    videoChatLink.A0D = null;
                } else {
                    videoChatLink.A0D = parcel.readString();
                }
                videoChatLink.A06 = (User) parcel.readParcelable(classLoaderA0Q4);
                if (parcel.readInt() == 0) {
                    videoChatLink.A0E = null;
                } else {
                    videoChatLink.A0E = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A0F = null;
                } else {
                    videoChatLink.A0F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A0B = null;
                } else {
                    videoChatLink.A0B = AbstractC22359AkK.A0u(parcel, 11);
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A0G = null;
                } else {
                    videoChatLink.A0G = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A0H = null;
                } else {
                    videoChatLink.A0H = parcel.readString();
                }
                videoChatLink.A0S = C18P.A1T(parcel);
                videoChatLink.A0T = C18P.A1T(parcel);
                videoChatLink.A0U = C18P.A1T(parcel);
                videoChatLink.A0V = C18P.A1T(parcel);
                videoChatLink.A0W = C18P.A1T(parcel);
                videoChatLink.A0X = C18P.A1T(parcel);
                videoChatLink.A0Y = C18P.A1T(parcel);
                videoChatLink.A0Z = C18P.A1T(parcel);
                videoChatLink.A0a = C18P.A1T(parcel);
                videoChatLink.A0b = C18P.A1T(parcel);
                videoChatLink.A0c = C18P.A1T(parcel);
                videoChatLink.A0d = C18P.A1T(parcel);
                videoChatLink.A0e = C18P.A1T(parcel);
                videoChatLink.A0f = C18P.A1T(parcel);
                videoChatLink.A0g = C18P.A1T(parcel);
                videoChatLink.A03 = parcel.readLong();
                if (parcel.readInt() != 0) {
                    NQ3.A01(parcel);
                }
                videoChatLink.A0I = parcel.readString();
                if (parcel.readInt() == 0) {
                    videoChatLink.A0J = null;
                } else {
                    videoChatLink.A0J = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A05 = null;
                } else {
                    videoChatLink.A05 = (C31275Ejv) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A04 = null;
                } else {
                    videoChatLink.A04 = EnumC32488FMg.values()[parcel.readInt()];
                }
                if (parcel.readInt() != 0) {
                    NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A0K = null;
                } else {
                    videoChatLink.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A0L = null;
                } else {
                    videoChatLink.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A0M = null;
                } else {
                    videoChatLink.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    videoChatLink.A0N = null;
                } else {
                    videoChatLink.A0N = parcel.readString();
                }
                if (parcel.readInt() != 0) {
                    int i17 = parcel.readInt();
                    ArrayList arrayListA0u9 = AnonymousClass001.A0u(i17);
                    int iA016 = 0;
                    while (iA016 < i17) {
                        iA016 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u9, iA016);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u9);
                }
                videoChatLink.A08 = immutableListCopyOf;
                int i18 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i18);
                int iA017 = 0;
                while (iA017 < i18) {
                    iA017 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u10, iA017);
                }
                videoChatLink.A09 = ImmutableList.copyOf((Collection) arrayListA0u10);
                if (parcel.readInt() != 0) {
                    NQ3.A01(parcel);
                }
                videoChatLink.A0h = C18P.A1T(parcel);
                videoChatLink.A0i = ECI.A1Y(parcel);
                int i19 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i19);
                int iA0212 = 0;
                while (iA0212 < i19) {
                    iA0212 = C18O.A02(parcel, arrayListA0u11, iA0212);
                }
                videoChatLink.A0A = ImmutableList.copyOf((Collection) arrayListA0u11);
                videoChatLink.A0O = C18P.A0j(parcel);
                videoChatLink.A0P = parcel.readString();
                videoChatLink.A00 = parcel.readInt();
                videoChatLink.A01 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    NQ3.A01(parcel);
                }
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i20 = parcel.readInt();
                while (iA0211 < i20) {
                    iA0211 = C18O.A02(parcel, hashSetA0x4, iA0211);
                }
                videoChatLink.A0Q = Collections.unmodifiableSet(hashSetA0x4);
                messageSearchMatchRangesModel = videoChatLink;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                VideoChatLinkRingableParticipant videoChatLinkRingableParticipant = new VideoChatLinkRingableParticipant();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(videoChatLinkRingableParticipant);
                videoChatLinkRingableParticipant.A01 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                videoChatLinkRingableParticipant.A03 = ECI.A1X(parcel);
                videoChatLinkRingableParticipant.A02 = parcel.readString();
                videoChatLinkRingableParticipant.A00 = (User) parcel.readParcelable(classLoaderA0Q5);
                messageSearchMatchRangesModel = videoChatLinkRingableParticipant;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                String strA1510 = AbstractC165627oS.A15(parcel);
                String string36 = parcel.readString();
                Integer numA0W2 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                boolean zA1S2 = C18P.A1S(parcel);
                boolean zA1S3 = C18P.A1S(parcel);
                RtcCallVideoOptions rtcCallVideoOptions = (RtcCallVideoOptions) C18O.A07(parcel, JoinVideoChatData.class);
                boolean zA1S4 = C18P.A1S(parcel);
                boolean zA1S5 = C18P.A1S(parcel);
                ImmutableList immutableList = (ImmutableList) parcel.readSerializable();
                Integer numA0W3 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                LinkLogMetadata linkLogMetadata = (LinkLogMetadata) C18O.A07(parcel, JoinVideoChatData.class);
                ImmutableList immutableList2 = (ImmutableList) parcel.readSerializable();
                Long lA0c = ECJ.A0c(parcel);
                String string37 = parcel.readString();
                C24750yX.A0G(rtcCallVideoOptions, 6);
                JoinVideoChatData joinVideoChatData = new JoinVideoChatData();
                joinVideoChatData.A08 = strA1510;
                joinVideoChatData.A09 = string36;
                joinVideoChatData.A05 = numA0W2;
                joinVideoChatData.A0A = zA1S2;
                joinVideoChatData.A0D = zA1S3;
                joinVideoChatData.A01 = rtcCallVideoOptions;
                joinVideoChatData.A0B = zA1S4;
                joinVideoChatData.A0C = zA1S5;
                joinVideoChatData.A02 = immutableList;
                joinVideoChatData.A04 = numA0W3;
                joinVideoChatData.A00 = linkLogMetadata;
                joinVideoChatData.A03 = immutableList2;
                joinVideoChatData.A06 = lA0c;
                joinVideoChatData.A07 = string37;
                messageSearchMatchRangesModel = joinVideoChatData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                CallLinkModel callLinkModel = new CallLinkModel();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(callLinkModel);
                callLinkModel.A00 = parcel.readInt();
                int i21 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i21);
                int iA018 = 0;
                while (iA018 < i21) {
                    iA018 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u12, iA018);
                }
                callLinkModel.A06 = ImmutableList.copyOf((Collection) arrayListA0u12);
                callLinkModel.A01 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    callLinkModel.A09 = null;
                } else {
                    callLinkModel.A09 = parcel.readString();
                }
                callLinkModel.A02 = parcel.readLong();
                callLinkModel.A0A = parcel.readString();
                int i22 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i22);
                int iA019 = 0;
                while (iA019 < i22) {
                    iA019 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u13, iA019);
                }
                callLinkModel.A07 = ImmutableList.copyOf((Collection) arrayListA0u13);
                callLinkModel.A0K = AnonymousClass001.A1P(parcel.readInt(), 1);
                callLinkModel.A0L = C18P.A1T(parcel);
                callLinkModel.A0M = C18P.A1T(parcel);
                callLinkModel.A0N = C18P.A1T(parcel);
                callLinkModel.A0O = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    callLinkModel.A04 = null;
                } else {
                    callLinkModel.A04 = (JoinableVideoChatAvailabilitySettings) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    callLinkModel.A08 = null;
                } else {
                    callLinkModel.A08 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    callLinkModel.A0B = null;
                } else {
                    callLinkModel.A0B = parcel.readString();
                }
                callLinkModel.A0C = parcel.readString();
                callLinkModel.A0D = parcel.readString();
                callLinkModel.A0E = parcel.readString();
                if (parcel.readInt() == 0) {
                    callLinkModel.A0F = null;
                } else {
                    callLinkModel.A0F = parcel.readString();
                }
                callLinkModel.A0G = parcel.readString();
                callLinkModel.A0H = parcel.readString();
                callLinkModel.A0I = parcel.readString();
                if (parcel.readInt() == 0) {
                    callLinkModel.A03 = null;
                } else {
                    callLinkModel.A03 = (RankingLoggingItem) RankingLoggingItem.CREATOR.createFromParcel(parcel);
                }
                callLinkModel.A05 = parcel.readInt() != 0 ? (SpeakeasyRoomOptionsModel) parcel.readParcelable(classLoaderA0Q6) : null;
                callLinkModel.A0J = parcel.readString();
                callLinkModel.A0P = ECI.A1Z(parcel);
                messageSearchMatchRangesModel = callLinkModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                CallLinkParticipant callLinkParticipant = new CallLinkParticipant();
                callLinkParticipant.A00 = ECI.A03(parcel, callLinkParticipant) != 0 ? parcel.readString() : null;
                callLinkParticipant.A01 = parcel.readString();
                callLinkParticipant.A02 = C18P.A0j(parcel);
                messageSearchMatchRangesModel = callLinkParticipant;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                JoinableVideoChatAvailabilitySettings joinableVideoChatAvailabilitySettings = new JoinableVideoChatAvailabilitySettings();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(joinableVideoChatAvailabilitySettings);
                joinableVideoChatAvailabilitySettings.A01 = parcel.readInt() != 0 ? AbstractC22359AkK.A0u(parcel, 6) : null;
                joinableVideoChatAvailabilitySettings.A02 = C18P.A0j(parcel);
                int i23 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i23);
                int iA0213 = 0;
                int iA0110 = 0;
                while (iA0110 < i23) {
                    iA0110 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u14, iA0110);
                }
                joinableVideoChatAvailabilitySettings.A00 = ImmutableList.copyOf((Collection) arrayListA0u14);
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i24 = parcel.readInt();
                while (iA0213 < i24) {
                    iA0213 = C18O.A02(parcel, hashSetA0x5, iA0213);
                }
                joinableVideoChatAvailabilitySettings.A03 = Collections.unmodifiableSet(hashSetA0x5);
                messageSearchMatchRangesModel = joinableVideoChatAvailabilitySettings;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                SpeakeasyRoomOptionsModel speakeasyRoomOptionsModel = new SpeakeasyRoomOptionsModel();
                speakeasyRoomOptionsModel.A00 = AnonymousClass001.A1P(ECI.A03(parcel, speakeasyRoomOptionsModel), 1);
                speakeasyRoomOptionsModel.A01 = C18P.A1T(parcel);
                speakeasyRoomOptionsModel.A02 = C18P.A1T(parcel);
                speakeasyRoomOptionsModel.A03 = ECI.A1Z(parcel);
                messageSearchMatchRangesModel = speakeasyRoomOptionsModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                SpeakeasyShareSheetModel speakeasyShareSheetModel = new SpeakeasyShareSheetModel();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(speakeasyShareSheetModel);
                speakeasyShareSheetModel.A00 = FOP.values()[parcel.readInt()];
                speakeasyShareSheetModel.A08 = AbstractC22359AkK.A0u(parcel, 3);
                speakeasyShareSheetModel.A0A = parcel.readString();
                ImmutableList immutableListCopyOf2 = null;
                if (parcel.readInt() == 0) {
                    speakeasyShareSheetModel.A02 = null;
                } else {
                    speakeasyShareSheetModel.A02 = (CallLinkModel) parcel.readParcelable(classLoaderA0Q8);
                }
                speakeasyShareSheetModel.A0B = parcel.readString();
                if (parcel.readInt() == 0) {
                    speakeasyShareSheetModel.A01 = null;
                } else {
                    speakeasyShareSheetModel.A01 = (InboxTrackableItem) InboxTrackableItem.CREATOR.createFromParcel(parcel);
                }
                int iA0214 = 0;
                if (parcel.readInt() == 0) {
                    speakeasyShareSheetModel.A05 = null;
                } else {
                    int i25 = parcel.readInt();
                    ArrayList arrayListA0u15 = AnonymousClass001.A0u(i25);
                    int iA0111 = 0;
                    while (iA0111 < i25) {
                        iA0111 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u15, iA0111);
                    }
                    speakeasyShareSheetModel.A05 = ImmutableList.copyOf((Collection) arrayListA0u15);
                }
                speakeasyShareSheetModel.A0E = AnonymousClass001.A1P(parcel.readInt(), 1);
                speakeasyShareSheetModel.A0F = ECI.A1Y(parcel);
                speakeasyShareSheetModel.A0C = parcel.readString();
                speakeasyShareSheetModel.A04 = (User) parcel.readParcelable(classLoaderA0Q8);
                speakeasyShareSheetModel.A0D = parcel.readString();
                HashMap mapA0w = AnonymousClass001.A0w();
                int i26 = parcel.readInt();
                for (int i27 = 0; i27 < i26; i27++) {
                    mapA0w.put(parcel.readString(), AbstractC93744aC.A0W(parcel));
                }
                speakeasyShareSheetModel.A07 = ImmutableMap.copyOf((Map) mapA0w);
                if (parcel.readInt() == 0) {
                    speakeasyShareSheetModel.A09 = null;
                } else {
                    speakeasyShareSheetModel.A09 = C18O.A0a(parcel);
                }
                speakeasyShareSheetModel.A03 = (SpeakeasyTopicModel) parcel.readParcelable(classLoaderA0Q8);
                if (parcel.readInt() != 0) {
                    int i28 = parcel.readInt();
                    ArrayList arrayListA0u16 = AnonymousClass001.A0u(i28);
                    while (iA0214 < i28) {
                        iA0214 = C18O.A02(parcel, arrayListA0u16, iA0214);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u16);
                }
                speakeasyShareSheetModel.A06 = immutableListCopyOf2;
                messageSearchMatchRangesModel = speakeasyShareSheetModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                SpeakeasyTopicModel speakeasyTopicModel = new SpeakeasyTopicModel();
                speakeasyTopicModel.A01 = ECI.A0x(parcel, speakeasyTopicModel);
                speakeasyTopicModel.A03 = ECI.A1X(parcel);
                speakeasyTopicModel.A02 = parcel.readString();
                speakeasyTopicModel.A00 = parcel.readInt();
                messageSearchMatchRangesModel = speakeasyTopicModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                SafetyWarningInterstitialViewState safetyWarningInterstitialViewState = new SafetyWarningInterstitialViewState();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(safetyWarningInterstitialViewState);
                if (parcel.readInt() == 0) {
                    safetyWarningInterstitialViewState.A00 = null;
                } else {
                    safetyWarningInterstitialViewState.A00 = EnumC34141dR.values()[parcel.readInt()];
                }
                safetyWarningInterstitialViewState.A03 = parcel.readString();
                safetyWarningInterstitialViewState.A04 = parcel.readString();
                safetyWarningInterstitialViewState.A01 = parcel.readInt() != 0 ? EnumC34141dR.values()[parcel.readInt()] : null;
                safetyWarningInterstitialViewState.A05 = parcel.readString();
                safetyWarningInterstitialViewState.A06 = parcel.readString();
                int i29 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i29);
                int iA0215 = 0;
                int iA0112 = 0;
                while (iA0112 < i29) {
                    iA0112 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u17, iA0112);
                }
                safetyWarningInterstitialViewState.A02 = ImmutableList.copyOf((Collection) arrayListA0u17);
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i30 = parcel.readInt();
                while (iA0215 < i30) {
                    iA0215 = C18O.A02(parcel, hashSetA0x6, iA0215);
                }
                safetyWarningInterstitialViewState.A07 = Collections.unmodifiableSet(hashSetA0x6);
                messageSearchMatchRangesModel = safetyWarningInterstitialViewState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                CapSectionParam capSectionParam = new CapSectionParam();
                capSectionParam.A00 = ECI.A03(parcel, capSectionParam);
                capSectionParam.A01 = parcel.readInt();
                capSectionParam.A03 = parcel.readString();
                capSectionParam.A04 = parcel.readString();
                capSectionParam.A05 = parcel.readString();
                capSectionParam.A07 = AnonymousClass001.A1P(parcel.readInt(), 1);
                capSectionParam.A08 = C18P.A1T(parcel);
                capSectionParam.A09 = C18P.A1T(parcel);
                capSectionParam.A0A = ECI.A1Z(parcel);
                capSectionParam.A02 = parcel.readInt();
                capSectionParam.A06 = parcel.readString();
                messageSearchMatchRangesModel = capSectionParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                C24750yX.A0G(parcel, 0);
                EnumEntries enumEntries = ClientDataSourceIdentifier.A01;
                String string38 = parcel.readString();
                ClientDataSourceIdentifier[] clientDataSourceIdentifierArr = ClientDataSourceIdentifier.A00;
                int length = clientDataSourceIdentifierArr.length;
                int i31 = 0;
                while (true) {
                    if (i31 < length) {
                        messageSearchMatchRangesModel = clientDataSourceIdentifierArr[i31];
                        if (!C24750yX.areEqual(string38, messageSearchMatchRangesModel._loggingName)) {
                            i31++;
                        }
                    } else {
                        C18960nH.A0E("DataSourceIdentifier", "Unknown data source type!");
                        messageSearchMatchRangesModel = ClientDataSourceIdentifier.A10;
                    }
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                String strA1511 = AbstractC165627oS.A15(parcel);
                if (strA1511 == null) {
                    throw AnonymousClass001.A0O();
                }
                FreeFormDataSourceIdentifier freeFormDataSourceIdentifier = new FreeFormDataSourceIdentifier();
                freeFormDataSourceIdentifier.A00 = strA1511;
                messageSearchMatchRangesModel = freeFormDataSourceIdentifier;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                C24750yX.A0G(parcel, 0);
                messageSearchMatchRangesModel = new MessageSearchMatchRangesModel();
                messageSearchMatchRangesModel.A00 = parcel.readInt();
                messageSearchMatchRangesModel.A01 = parcel.readInt();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                FTSMessageIndexProgress fTSMessageIndexProgress = new FTSMessageIndexProgress();
                fTSMessageIndexProgress.A00 = ECI.A03(parcel, fTSMessageIndexProgress);
                fTSMessageIndexProgress.A01 = parcel.readInt();
                messageSearchMatchRangesModel = fTSMessageIndexProgress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                MessageSearchMessageModel messageSearchMessageModel = new MessageSearchMessageModel();
                if (ECI.A03(parcel, messageSearchMessageModel) == 0) {
                    messageSearchMessageModel.A07 = null;
                } else {
                    messageSearchMessageModel.A07 = parcel.readString();
                }
                messageSearchMessageModel.A0G = AnonymousClass001.A1P(parcel.readInt(), 1);
                messageSearchMessageModel.A0H = C18P.A1T(parcel);
                messageSearchMessageModel.A04 = Boolean.valueOf(C18P.A1T(parcel));
                messageSearchMessageModel.A08 = parcel.readString();
                messageSearchMessageModel.A09 = parcel.readString();
                if (parcel.readInt() == 0) {
                    messageSearchMessageModel.A05 = null;
                } else {
                    messageSearchMessageModel.A05 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    messageSearchMessageModel.A0A = null;
                } else {
                    messageSearchMessageModel.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    messageSearchMessageModel.A03 = null;
                } else {
                    int i32 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i32);
                    int iA0216 = 0;
                    while (iA0216 < i32) {
                        iA0216 = ECI.A02(parcel, MessageSearchMatchRangesModel.CREATOR, arrayListA0u18, iA0216);
                    }
                    messageSearchMessageModel.A03 = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                messageSearchMessageModel.A02 = C51b.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    messageSearchMessageModel.A0B = null;
                } else {
                    messageSearchMessageModel.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    messageSearchMessageModel.A0C = null;
                } else {
                    messageSearchMessageModel.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    messageSearchMessageModel.A0D = null;
                } else {
                    messageSearchMessageModel.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    messageSearchMessageModel.A0E = null;
                } else {
                    messageSearchMessageModel.A0E = parcel.readString();
                }
                messageSearchMessageModel.A0I = ECI.A1Z(parcel);
                messageSearchMessageModel.A0F = parcel.readString();
                messageSearchMessageModel.A01 = parcel.readInt() != 0 ? (ThreadSummary) ThreadSummary.CREATOR.createFromParcel(parcel) : null;
                messageSearchMessageModel.A00 = parcel.readLong();
                messageSearchMessageModel.A06 = ECJ.A0c(parcel);
                messageSearchMatchRangesModel = messageSearchMessageModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                MessageSearchThreadModel messageSearchThreadModel = new MessageSearchThreadModel();
                if (ECI.A03(parcel, messageSearchThreadModel) == 0) {
                    messageSearchThreadModel.A06 = null;
                } else {
                    messageSearchThreadModel.A06 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    messageSearchThreadModel.A08 = null;
                } else {
                    messageSearchThreadModel.A08 = parcel.readString();
                }
                messageSearchThreadModel.A0E = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    messageSearchThreadModel.A05 = null;
                } else {
                    messageSearchThreadModel.A05 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    messageSearchThreadModel.A09 = null;
                } else {
                    messageSearchThreadModel.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    messageSearchThreadModel.A0A = null;
                } else {
                    messageSearchThreadModel.A0A = parcel.readString();
                }
                messageSearchThreadModel.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    messageSearchThreadModel.A04 = null;
                } else {
                    int i33 = parcel.readInt();
                    ArrayList arrayListA0u19 = AnonymousClass001.A0u(i33);
                    int iA0217 = 0;
                    while (iA0217 < i33) {
                        iA0217 = ECI.A02(parcel, MessageSearchMatchRangesModel.CREATOR, arrayListA0u19, iA0217);
                    }
                    messageSearchThreadModel.A04 = ImmutableList.copyOf((Collection) arrayListA0u19);
                }
                messageSearchThreadModel.A03 = C51b.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    messageSearchThreadModel.A0B = null;
                } else {
                    messageSearchThreadModel.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    messageSearchThreadModel.A0C = null;
                } else {
                    messageSearchThreadModel.A0C = parcel.readString();
                }
                messageSearchThreadModel.A0D = parcel.readInt() != 0 ? parcel.readString() : null;
                messageSearchThreadModel.A0F = ECI.A1Z(parcel);
                messageSearchThreadModel.A07 = ECJ.A0c(parcel);
                messageSearchThreadModel.A02 = (ThreadSummary) ThreadSummary.CREATOR.createFromParcel(parcel);
                messageSearchThreadModel.A01 = parcel.readLong();
                messageSearchMatchRangesModel = messageSearchThreadModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                C24750yX.A0G(parcel, 0);
                SearchViewerThreadModel searchViewerThreadModel = new SearchViewerThreadModel();
                Parcelable parcelableA078 = C18O.A07(parcel, ThreadKey.class);
                if (parcelableA078 == null) {
                    throw AnonymousClass001.A0P("threadKey cannot be null from Parcel");
                }
                searchViewerThreadModel.A01 = (ThreadKey) parcelableA078;
                searchViewerThreadModel.A02 = AbstractC93764aE.A0S(parcel.createTypedArrayList(ThreadParticipant.CREATOR));
                searchViewerThreadModel.A03 = parcel.readString();
                searchViewerThreadModel.A00 = (Uri) C18O.A07(parcel, Uri.class);
                messageSearchMatchRangesModel = searchViewerThreadModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                SearchListItemFragmentConfig searchListItemFragmentConfig = new SearchListItemFragmentConfig();
                searchListItemFragmentConfig.A00 = ECI.A0x(parcel, searchListItemFragmentConfig);
                messageSearchMatchRangesModel = searchListItemFragmentConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                AddAdminsToGroupParams addAdminsToGroupParams = new AddAdminsToGroupParams();
                addAdminsToGroupParams.A01 = ECI.A0j(parcel, UserKey.class);
                addAdminsToGroupParams.A00 = ECI.A0M(parcel);
                messageSearchMatchRangesModel = addAdminsToGroupParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                AddMembersParams addMembersParams = new AddMembersParams();
                Parcelable parcelableA079 = C18O.A07(parcel, ThreadKey.class);
                Preconditions.checkNotNull(parcelableA079);
                addMembersParams.A00 = (ThreadKey) parcelableA079;
                ArrayList arrayListA0p = C18O.A0p(parcel, UserFbidIdentifier.class);
                Preconditions.checkNotNull(arrayListA0p);
                addMembersParams.A01 = ImmutableList.copyOf((Collection) arrayListA0p);
                addMembersParams.A02 = C18P.A1S(parcel);
                messageSearchMatchRangesModel = addMembersParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                AddMembersResult addMembersResult = new AddMembersResult();
                addMembersResult.A00 = parcel.readLong();
                addMembersResult.A01 = AbstractC93764aE.A0S(C18O.A0p(parcel, UserFbidIdentifier.class));
                messageSearchMatchRangesModel = addMembersResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                CreateLocalAdminMessageParams createLocalAdminMessageParams = new CreateLocalAdminMessageParams();
                createLocalAdminMessageParams.A00 = (Message) C18O.A07(parcel, Message.class);
                createLocalAdminMessageParams.A01 = C51T.A0L(parcel);
                messageSearchMatchRangesModel = createLocalAdminMessageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                DeleteMessagesParams deleteMessagesParams = new DeleteMessagesParams();
                deleteMessagesParams.A01 = ImmutableSet.A08(parcel.createStringArrayList());
                String string39 = parcel.readString();
                if (string39.equals("MUST_UPDATE_SERVER")) {
                    num = C0RG.A00;
                } else {
                    if (!string39.equals(AbstractC36434HSp.A00(32))) {
                        throw AnonymousClass001.A0L(string39);
                    }
                    num = C0RG.A01;
                }
                deleteMessagesParams.A03 = num;
                deleteMessagesParams.A00 = ECI.A0M(parcel);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                deleteMessagesParams.A02 = arrayListCreateStringArrayList != null ? ImmutableSet.A08(arrayListCreateStringArrayList) : RegularImmutableSet.A05;
                messageSearchMatchRangesModel = deleteMessagesParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                DeleteMessagesResult deleteMessagesResult = new DeleteMessagesResult();
                deleteMessagesResult.A01 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
                deleteMessagesResult.A00 = ECI.A0M(parcel);
                deleteMessagesResult.A03 = (ImmutableSet) parcel.readSerializable();
                deleteMessagesResult.A02 = (ImmutableMap) parcel.readSerializable();
                deleteMessagesResult.A04 = (ImmutableSet) parcel.readSerializable();
                deleteMessagesResult.A05 = AnonymousClass001.A1N(parcel.readInt());
                deleteMessagesResult.A06 = parcel.readInt() != 0;
                messageSearchMatchRangesModel = deleteMessagesResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                DeleteThreadParams deleteThreadParams = new DeleteThreadParams();
                deleteThreadParams.A00 = ECI.A0M(parcel);
                messageSearchMatchRangesModel = deleteThreadParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                DeleteThreadsParams deleteThreadsParams = new DeleteThreadsParams();
                deleteThreadsParams.A00 = ECI.A0j(parcel, ThreadKey.class);
                deleteThreadsParams.A01 = ECI.A1X(parcel);
                messageSearchMatchRangesModel = deleteThreadsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                DeliveredReceiptParams deliveredReceiptParams = new DeliveredReceiptParams();
                deliveredReceiptParams.A02 = ECI.A0M(parcel);
                deliveredReceiptParams.A03 = UserKey.A02(parcel.readString());
                deliveredReceiptParams.A04 = parcel.readString();
                deliveredReceiptParams.A00 = parcel.readLong();
                deliveredReceiptParams.A01 = parcel.readLong();
                messageSearchMatchRangesModel = deliveredReceiptParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                EditDisplayNameParams editDisplayNameParams = new EditDisplayNameParams();
                editDisplayNameParams.A00 = (Name) C18O.A07(parcel, Name.class);
                messageSearchMatchRangesModel = editDisplayNameParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                EditDisplayNameResult editDisplayNameResult = new EditDisplayNameResult();
                editDisplayNameResult.A00 = parcel.readString();
                editDisplayNameResult.A01 = parcel.readString();
                messageSearchMatchRangesModel = editDisplayNameResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                EditPasswordParams editPasswordParams = new EditPasswordParams();
                editPasswordParams.A00 = parcel.readString();
                editPasswordParams.A01 = parcel.readString();
                editPasswordParams.A02 = parcel.readString();
                messageSearchMatchRangesModel = editPasswordParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                EditPasswordResult editPasswordResult = new EditPasswordResult();
                editPasswordResult.A00 = C18P.A1S(parcel);
                messageSearchMatchRangesModel = editPasswordResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                EditUsernameParams editUsernameParams = new EditUsernameParams();
                editUsernameParams.A00 = parcel.readString();
                messageSearchMatchRangesModel = editUsernameParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                EditUsernameResult editUsernameResult = new EditUsernameResult();
                editUsernameResult.A00 = parcel.readString();
                messageSearchMatchRangesModel = editUsernameResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                FetchMessageParams fetchMessageParams = new FetchMessageParams();
                fetchMessageParams.A01 = parcel.readString();
                fetchMessageParams.A00 = ECI.A0M(parcel);
                messageSearchMatchRangesModel = fetchMessageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                FetchMessageResult fetchMessageResult = new FetchMessageResult(parcel);
                fetchMessageResult.A00 = (Message) C18O.A07(parcel, Message.class);
                messageSearchMatchRangesModel = fetchMessageResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                FetchMessagesContextParams fetchMessagesContextParams = new FetchMessagesContextParams();
                fetchMessagesContextParams.A03 = ECI.A0M(parcel);
                fetchMessagesContextParams.A04 = parcel.readString();
                fetchMessagesContextParams.A01 = parcel.readInt();
                fetchMessagesContextParams.A00 = parcel.readInt();
                fetchMessagesContextParams.A02 = parcel.readLong();
                messageSearchMatchRangesModel = fetchMessagesContextParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                FetchMessagesContextResult fetchMessagesContextResult = new FetchMessagesContextResult();
                fetchMessagesContextResult.A02 = (MessagesCollection) C18O.A07(parcel, MessagesCollection.class);
                fetchMessagesContextResult.A01 = (DataFetchDisposition) C18O.A07(parcel, DataFetchDisposition.class);
                fetchMessagesContextResult.A00 = parcel.readLong();
                fetchMessagesContextResult.A03 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
                messageSearchMatchRangesModel = fetchMessagesContextResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                FetchMoreMessagesParams fetchMoreMessagesParams = new FetchMoreMessagesParams();
                fetchMoreMessagesParams.A02 = ECI.A0M(parcel);
                fetchMoreMessagesParams.A01 = parcel.readLong();
                fetchMoreMessagesParams.A00 = parcel.readInt();
                fetchMoreMessagesParams.A03 = C51T.A0L(parcel);
                fetchMoreMessagesParams.A04 = C51T.A0L(parcel);
                messageSearchMatchRangesModel = fetchMoreMessagesParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                FetchMoreMessagesResult fetchMoreMessagesResult = new FetchMoreMessagesResult();
                fetchMoreMessagesResult.A01 = (DataFetchDisposition) C18O.A07(parcel, DataFetchDisposition.class);
                fetchMoreMessagesResult.A02 = (MessagesCollection) C18O.A07(parcel, MessagesCollection.class);
                fetchMoreMessagesResult.A00 = parcel.readLong();
                fetchMoreMessagesResult.A03 = C51T.A0L(parcel);
                messageSearchMatchRangesModel = fetchMoreMessagesResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                FetchMoreRecentMessagesParams fetchMoreRecentMessagesParams = new FetchMoreRecentMessagesParams();
                fetchMoreRecentMessagesParams.A02 = ECI.A0M(parcel);
                fetchMoreRecentMessagesParams.A01 = parcel.readLong();
                fetchMoreRecentMessagesParams.A03 = parcel.readString();
                fetchMoreRecentMessagesParams.A04 = parcel.readString();
                fetchMoreRecentMessagesParams.A00 = parcel.readInt();
                fetchMoreRecentMessagesParams.A05 = C51T.A0L(parcel);
                messageSearchMatchRangesModel = fetchMoreRecentMessagesParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f1654$t) {
            case 0:
                return new PhoneNumberParam[i];
            case 1:
                return new RecoveredAccount[i];
            case 2:
                return new RequestConfirmationCodeParams[i];
            case 3:
                return new ResponseConfirmationCodeParams[i];
            case 4:
                return new Layer[i];
            case 5:
                return new TextLayer[i];
            case 6:
                return new LayerPosition[i];
            case 7:
                return new PhotoLayer[i];
            case 8:
                return new DefaultPhotoMessageItem[i];
            case 9:
                return new VideoMessageItem[i];
            case 10:
                return new PinnedMessageLocation[i];
            case 11:
                return new PinnedMessageMetadata[i];
            case 12:
                return new LinkShareMessageBatchOperation$Params[i];
            case 13:
                return new OpenGraphMessageBatchOperation$Params[i];
            case 14:
                return new PollingInputParams[i];
            case 15:
                return new PollingDraftOption[i];
            case 16:
                return new PollingPublishedOption[i];
            case 17:
                return new PollDetailsDataInterfaceSpec$DataSourceOverride[i];
            case 18:
                return new PollMutationHandlerInterfaceSpec$MutationHandlerOverride[i];
            case 19:
                return new PollVotersListDataProviderInterfaceSpec$DataSourceOverride[i];
            case 20:
                return new AppointmentReminderExtensionParams[i];
            case 21:
                return new AppointmentQueryConfig$QueryScenario[i];
            case 22:
                return new ProfileSheet[i];
            case 23:
                return new ProfileBottomSheetFragmentParams[i];
            case 24:
                return new ProfileFragmentParams[i];
            case 25:
                return new FailedToSetProfilePictureNotification[i];
            case 26:
                return new GetLoggedInUserProfilePicGraphQlResult[i];
            case 27:
                return new CreatePublicChatParams[i];
            case 28:
                return new CreatePublicChatResult[i];
            case 29:
                return new CreatePublicChatSummary[i];
            case 30:
                return new Member[i];
            case 31:
                return new ParticipantsListSource[i];
            case 32:
                return new MessengerChannelsDefaultNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new MessengerChannelsDirectInviteNotification[i];
            case 34:
                return new MessengerChannelsNewChannelNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new PublicChatsEventExtensionParams[i];
            case 36:
                return new CreatePromptExtensionExtras[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new ChannelTakedownBottomSheetModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new MessengerQuickPromotionViewModel.BulletListItem[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new MessengerQuickPromotionViewModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new MsgrQuicksnapAudience[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new MsgrQuicksnapAudienceList[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new ReactionsSet[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new SenderInfo[i];
            case 44:
                return new UnreadReelModel$ReceiverFetch$Fetched[i];
            case 45:
                return new UnreadReelModel$ReceiverFetch$Pending[i];
            case 46:
                return new UnreadReelModel.SenderCopy[i];
            case 47:
                return new UnreadReelsViewerModel[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new UpdateAccountRecoveryIdParams[i];
            case 49:
                return new ContributionReactionsViewState[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new RoomSuggestionLogData[i];
            case 51:
                return new RtcListItemTrackableItem[i];
            case 52:
                return new RtcCallLogInfo[i];
            case 53:
                return new MissedCallNotification[i];
            case 54:
                return new CrossProfileDismissCallNotification[i];
            case 55:
                return new CrossProfileIncomingCallNotification[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new GroupCallUpdateNotification[i];
            case 57:
                return new VideoChatLinkJoiningContext[i];
            case 58:
                return new ProfileCardUserInfo[i];
            case 59:
                return new VideoChatLink[i];
            case 60:
                return new VideoChatLinkRingableParticipant[i];
            case 61:
                return new JoinVideoChatData[i];
            case 62:
                return new CallLinkModel[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new CallLinkParticipant[i];
            case 64:
                return new JoinableVideoChatAvailabilitySettings[i];
            case 65:
                return new SpeakeasyRoomOptionsModel[i];
            case 66:
                return new SpeakeasyShareSheetModel[i];
            case 67:
                return new SpeakeasyTopicModel[i];
            case 68:
                return new SafetyWarningInterstitialViewState[i];
            case 69:
                return new CapSectionParam[i];
            case 70:
                return new ClientDataSourceIdentifier[i];
            case 71:
                return new FreeFormDataSourceIdentifier[i];
            case 72:
                return new MessageSearchMatchRangesModel[i];
            case 73:
                return new FTSMessageIndexProgress[i];
            case 74:
                return new MessageSearchMessageModel[i];
            case 75:
                return new MessageSearchThreadModel[i];
            case 76:
                return new SearchViewerThreadModel[i];
            case 77:
                return new SearchListItemFragmentConfig[i];
            case 78:
                return new AddAdminsToGroupParams[i];
            case 79:
                return new AddMembersParams[i];
            case 80:
                return new AddMembersResult[i];
            case 81:
                return new CreateLocalAdminMessageParams[i];
            case 82:
                return new DeleteMessagesParams[i];
            case 83:
                return new DeleteMessagesResult[i];
            case 84:
                return new DeleteThreadParams[i];
            case 85:
                return new DeleteThreadsParams[i];
            case 86:
                return new DeliveredReceiptParams[i];
            case 87:
                return new EditDisplayNameParams[i];
            case 88:
                return new EditDisplayNameResult[i];
            case 89:
                return new EditPasswordParams[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new EditPasswordResult[i];
            case 91:
                return new EditUsernameParams[i];
            case 92:
                return new EditUsernameResult[i];
            case 93:
                return new FetchMessageParams[i];
            case 94:
                return new FetchMessageResult[i];
            case 95:
                return new FetchMessagesContextParams[i];
            case 96:
                return new FetchMessagesContextResult[i];
            case 97:
                return new FetchMoreMessagesParams[i];
            case 98:
                return new FetchMoreMessagesResult[i];
            case 99:
                return new FetchMoreRecentMessagesParams[i];
            default:
                return C18N.A1Z();
        }
    }
}
