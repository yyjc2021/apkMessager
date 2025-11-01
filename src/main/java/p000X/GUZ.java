package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesResult;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.messaging.service.model.FetchThreadByParticipantsResult;
import com.facebook.messaging.service.model.FetchThreadKeyByParticipantsParams;
import com.facebook.messaging.service.model.FetchThreadMetadataParams;
import com.facebook.messaging.service.model.FetchThreadMetadataResult;
import com.facebook.messaging.service.model.FetchUnreadMessageParams;
import com.facebook.messaging.service.model.FetchUnreadMessageResult;
import com.facebook.messaging.service.model.IgnoreMessageRequestsParams;
import com.facebook.messaging.service.model.MarkFolderSeenResult;
import com.facebook.messaging.service.model.MarkThreadResult;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.messaging.service.model.RemoveAdminsFromGroupParams;
import com.facebook.messaging.service.model.RemoveAdminsFromGroupResult;
import com.facebook.messaging.service.model.RemoveMemberParams;
import com.facebook.messaging.service.model.SaveDraftParams;
import com.facebook.messaging.service.model.SearchUserParams;
import com.facebook.messaging.service.model.SearchUserResult;
import com.facebook.messaging.service.model.SendMessageByRecipientsParams;
import com.facebook.messaging.service.model.SendMessageMethodParams;
import com.facebook.messaging.service.model.SendMessageParams;
import com.facebook.messaging.service.model.SetSettingsParams;
import com.facebook.messaging.service.model.UpdateFolderCountsParams;
import com.facebook.messaging.service.model.UpdateFolderCountsResult;
import com.facebook.messaging.service.model.UpdateProfilePicUriWithFilePathParams;
import com.facebook.messaging.service.model.UpdateVanishingModePairedTimestampParams;
import com.facebook.messaging.service.model.UpdateVanishingModePairedTimestampResult;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummaryResult;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummarySaveParams;
import com.facebook.messaging.service.model.virtualfolders.FetchMoreVirtualFolderThreadsParams;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsParams;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.model.Photos;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumAdditionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumCreationNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumDeletionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumReactionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumRemovalNotification;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.messaging.sharing.broadcastflow.intent.model.AiActivityShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.CowatchShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.GameShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.OpenGraphShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.PlatformExtensionShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.PlatformLinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowConfigModel;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowRealTimeFetchParam;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowUIConfigModel;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.messaging.sharing.broadcastflow.model.LoadMoreState;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;
import com.facebook.messaging.stickers.keyboardopenparams.StickerLSKeyboardOpenParams;
import com.facebook.messaging.stickers.keyboardopenparams.StickerPackOpenParams;
import com.facebook.messaging.stickers.keyboardopenparams.StickerSuggestionsOpenParams;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.messaging.sync.delta.PrefetchedSyncData;
import com.facebook.messaging.threadsettings2.params.ThreadSettingsParams;
import com.facebook.messaging.threadview.attachment.video.VideoMessageContainer$VideoState;
import com.facebook.messaging.threadview.environment.contextmenu.menuitem.forward.ForwardMenuItemExtraData;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.message.growthupsell.GrowthGenericAdminMessageData;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerButtonModel;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerSingleViewModel;
import com.facebook.messaging.threadview.params.HighlightRange;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.threadview.surfaceoptions.model.ColorSchemeConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.CustomUpButtonConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.DismissConfig;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify.MessengerGenericTincanMessage;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import com.facebook.messaging.util.launchtimeline.LaunchTimelineHelper$ProfileParam;
import com.facebook.messaging.video.fullscreen.FullScreenVideoLaunchParam;
import com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation.GroupThreadLimitWarningLeaveConfirmationModel;
import com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation.ListItem;
import com.facebook.messaging.wellbeing.harmfulcontent.forward.ratelimit.common.data.ForwardRateLimitInfo;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.common.data.XMAInformTreatmentParams;
import com.facebook.messaging.wellbeing.selfremediation.block.group.groupwarning.WarningBottomSheetParam;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.interfaces.blockmemberlistdata.EnumC0183xc6a3c454;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.data.BlockBottomSheetFragmentParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.push.constants.PushProperty;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import com.facebook.share.model.LinksPreview;
import com.facebook.share.model.ShareItem;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.ProfilePicUriWithFilePath;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GUZ implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f1773$t;

    public GUZ(int i) {
        this.f1773$t = i;
    }

    public static EnumC32463FLf A00(Parcel parcel) {
        String string = parcel.readString();
        return string != null ? EnumC32463FLf.valueOf(string) : EnumC32463FLf.A0E;
    }

    public static GUZ A01(int i) {
        return new GUZ(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1365:0x15f3 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        Integer num2;
        Parcelable parcelable;
        Parcelable parcelableValueOf;
        BlockUserPersistingState blockUserPersistingState;
        switch (this.f1773$t) {
            case 0:
                FetchMoreRecentMessagesResult fetchMoreRecentMessagesResult = new FetchMoreRecentMessagesResult();
                fetchMoreRecentMessagesResult.A01 = (DataFetchDisposition) C18O.A07(parcel, DataFetchDisposition.class);
                fetchMoreRecentMessagesResult.A02 = (MessagesCollection) C18O.A07(parcel, MessagesCollection.class);
                fetchMoreRecentMessagesResult.A00 = parcel.readLong();
                blockUserPersistingState = fetchMoreRecentMessagesResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                return parcelableValueOf;
            case 1:
                parcelableValueOf = new FetchMoreThreadsResult(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                FetchThreadByParticipantsResult fetchThreadByParticipantsResult = new FetchThreadByParticipantsResult();
                Parcelable[] parcelableArray = parcel.readParcelableArray(ThreadSummary.class.getClassLoader());
                fetchThreadByParticipantsResult.A00 = ImmutableList.copyOf(Arrays.copyOf(parcelableArray, parcelableArray.length, ThreadSummary[].class));
                blockUserPersistingState = fetchThreadByParticipantsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                FetchThreadKeyByParticipantsParams fetchThreadKeyByParticipantsParams = new FetchThreadKeyByParticipantsParams();
                fetchThreadKeyByParticipantsParams.A02 = new EEX(fetchThreadKeyByParticipantsParams, 25);
                fetchThreadKeyByParticipantsParams.A01 = new EEX(fetchThreadKeyByParticipantsParams, 26);
                fetchThreadKeyByParticipantsParams.A00 = (UserKey) C18O.A07(parcel, UserKey.class);
                ArrayList arrayListA0p = C18O.A0p(parcel, List.class);
                HashSet hashSetA04 = arrayListA0p == null ? null : C27C.A04(arrayListA0p);
                Preconditions.checkNotNull(hashSetA04);
                fetchThreadKeyByParticipantsParams.A03 = ImmutableSet.A08(hashSetA04);
                ArrayList arrayListA0p2 = C18O.A0p(parcel, List.class);
                HashSet hashSetA042 = arrayListA0p2 == null ? null : C27C.A04(arrayListA0p2);
                Preconditions.checkNotNull(hashSetA042);
                fetchThreadKeyByParticipantsParams.A04 = ImmutableSet.A08(hashSetA042);
                fetchThreadKeyByParticipantsParams.A06 = C51T.A0L(parcel);
                fetchThreadKeyByParticipantsParams.A05 = C51T.A0L(parcel);
                blockUserPersistingState = fetchThreadKeyByParticipantsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                FetchThreadMetadataParams fetchThreadMetadataParams = new FetchThreadMetadataParams();
                Object[] objArrCreateTypedArray = parcel.createTypedArray(ThreadKey.CREATOR);
                fetchThreadMetadataParams.A00 = objArrCreateTypedArray == null ? RegularImmutableSet.A05 : ImmutableSet.A09(objArrCreateTypedArray);
                fetchThreadMetadataParams.A01 = parcel.createStringArray();
                blockUserPersistingState = fetchThreadMetadataParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                FetchThreadMetadataResult fetchThreadMetadataResult = new FetchThreadMetadataResult();
                Parcelable[] parcelableArray2 = parcel.readParcelableArray(ThreadMetadata.class.getClassLoader());
                fetchThreadMetadataResult.A00 = ImmutableList.copyOf(Arrays.copyOf(parcelableArray2, parcelableArray2.length, ThreadMetadata[].class));
                blockUserPersistingState = fetchThreadMetadataResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                FetchUnreadMessageParams fetchUnreadMessageParams = new FetchUnreadMessageParams();
                fetchUnreadMessageParams.A01 = ECI.A0M(parcel);
                fetchUnreadMessageParams.A00 = parcel.readInt();
                blockUserPersistingState = fetchUnreadMessageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                FetchUnreadMessageResult fetchUnreadMessageResult = new FetchUnreadMessageResult();
                HashMap mapA0w = AnonymousClass001.A0w();
                parcel.readMap(mapA0w, Map.class.getClassLoader());
                fetchUnreadMessageResult.A00 = ImmutableMap.copyOf((Map) mapA0w);
                blockUserPersistingState = fetchUnreadMessageResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                IgnoreMessageRequestsParams ignoreMessageRequestsParams = new IgnoreMessageRequestsParams();
                ignoreMessageRequestsParams.A01 = parcel.readString();
                ignoreMessageRequestsParams.A00 = ECI.A0j(parcel, ThreadKey.class);
                blockUserPersistingState = ignoreMessageRequestsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                MarkFolderSeenResult markFolderSeenResult = new MarkFolderSeenResult();
                markFolderSeenResult.A00 = parcel.readLong();
                markFolderSeenResult.A01 = (EnumC28011By) parcel.readSerializable();
                blockUserPersistingState = markFolderSeenResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                MarkThreadResult markThreadResult = new MarkThreadResult();
                markThreadResult.A00 = ECI.A0M(parcel);
                blockUserPersistingState = markThreadResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                ModifyThreadParams modifyThreadParams = new ModifyThreadParams();
                modifyThreadParams.A02 = ECI.A0M(parcel);
                modifyThreadParams.A09 = parcel.readString();
                modifyThreadParams.A0D = AnonymousClass001.A1N(parcel.readInt());
                modifyThreadParams.A07 = parcel.readString();
                modifyThreadParams.A0F = C18P.A1S(parcel);
                modifyThreadParams.A06 = (MediaResource) C18O.A07(parcel, MediaResource.class);
                modifyThreadParams.A0E = C18P.A1S(parcel);
                modifyThreadParams.A03 = (NotificationSetting) C18O.A07(parcel, NotificationSetting.class);
                modifyThreadParams.A0B = C18P.A1S(parcel);
                modifyThreadParams.A04 = (ThreadCustomization) C18O.A07(parcel, ThreadCustomization.class);
                modifyThreadParams.A0C = C51T.A0L(parcel);
                modifyThreadParams.A00 = parcel.readLong();
                modifyThreadParams.A01 = parcel.readLong();
                modifyThreadParams.A08 = parcel.readString();
                modifyThreadParams.A05 = (ModifyThreadParams.NicknamePair) C18O.A07(parcel, ModifyThreadParams.NicknamePair.class);
                modifyThreadParams.A0A = parcel.readInt() != 0;
                blockUserPersistingState = modifyThreadParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                ModifyThreadParams.NicknamePair nicknamePair = new ModifyThreadParams.NicknamePair();
                nicknamePair.A01 = parcel.readString();
                nicknamePair.A00 = parcel.readString();
                parcelableValueOf = nicknamePair;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                NewMessageResult newMessageResult = new NewMessageResult(parcel);
                Parcelable parcelableA07 = C18O.A07(parcel, Message.class);
                Preconditions.checkNotNull(parcelableA07);
                newMessageResult.A01 = (Message) parcelableA07;
                newMessageResult.A02 = (MessagesCollection) C18O.A07(parcel, MessagesCollection.class);
                newMessageResult.A03 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
                String string = parcel.readString();
                Preconditions.checkNotNull(string);
                newMessageResult.A04 = string;
                newMessageResult.A00 = parcel.readInt();
                newMessageResult.A05 = AbstractC165627oS.A1V(parcel.readInt());
                blockUserPersistingState = newMessageResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                RemoveAdminsFromGroupParams removeAdminsFromGroupParams = new RemoveAdminsFromGroupParams();
                removeAdminsFromGroupParams.A01 = ECI.A0j(parcel, UserKey.class);
                removeAdminsFromGroupParams.A00 = ECI.A0M(parcel);
                blockUserPersistingState = removeAdminsFromGroupParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                RemoveAdminsFromGroupResult removeAdminsFromGroupResult = new RemoveAdminsFromGroupResult();
                removeAdminsFromGroupResult.A00 = C51T.A0L(parcel);
                blockUserPersistingState = removeAdminsFromGroupResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                RemoveMemberParams removeMemberParams = new RemoveMemberParams();
                removeMemberParams.A00 = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
                removeMemberParams.A03 = C51T.A0L(parcel);
                removeMemberParams.A02 = ECI.A0j(parcel, UserFbidIdentifier.class);
                removeMemberParams.A01 = (UserKey) C18O.A07(parcel, ThreadKey.class);
                blockUserPersistingState = removeMemberParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                SaveDraftParams saveDraftParams = new SaveDraftParams();
                saveDraftParams.A01 = ECI.A0M(parcel);
                saveDraftParams.A00 = (MessageDraft) C18O.A07(parcel, MessageDraft.class);
                blockUserPersistingState = saveDraftParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                SearchUserParams searchUserParams = new SearchUserParams();
                ArrayList arrayListA0p3 = C18O.A0p(parcel, SearchUserParams.class);
                Preconditions.checkNotNull(arrayListA0p3);
                searchUserParams.A01 = ImmutableSet.A08(arrayListA0p3);
                searchUserParams.A02 = parcel.readString();
                searchUserParams.A03 = parcel.readString();
                searchUserParams.A00 = parcel.readInt();
                blockUserPersistingState = searchUserParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                SearchUserResult searchUserResult = new SearchUserResult();
                searchUserResult.A01 = ECI.A0j(parcel, User.class);
                searchUserResult.A02 = ECI.A0j(parcel, User.class);
                searchUserResult.A00 = ECI.A0j(parcel, User.class);
                searchUserResult.A03 = ECI.A0j(parcel, User.class);
                searchUserResult.A04 = parcel.readString();
                parcelableValueOf = searchUserResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                SendMessageByRecipientsParams sendMessageByRecipientsParams = new SendMessageByRecipientsParams();
                sendMessageByRecipientsParams.A02 = parcel.readString();
                sendMessageByRecipientsParams.A00 = (Message) C18O.A07(parcel, Message.class);
                sendMessageByRecipientsParams.A01 = ECI.A0j(parcel, ParticipantInfo.class);
                blockUserPersistingState = sendMessageByRecipientsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                SendMessageMethodParams sendMessageMethodParams = new SendMessageMethodParams();
                sendMessageMethodParams.A00 = (Message) C18O.A07(parcel, Message.class);
                sendMessageMethodParams.A01 = parcel.readString();
                sendMessageMethodParams.A02 = parcel.readString();
                blockUserPersistingState = sendMessageMethodParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                SendMessageParams sendMessageParams = new SendMessageParams();
                sendMessageParams.A05 = (Message) C18O.A07(parcel, Message.class);
                sendMessageParams.A08 = AnonymousClass001.A1N(parcel.readInt());
                sendMessageParams.A04 = (FbTraceNode) C18O.A07(parcel, FbTraceNode.class);
                sendMessageParams.A01 = parcel.readInt();
                sendMessageParams.A03 = parcel.readLong();
                sendMessageParams.A02 = parcel.readLong();
                sendMessageParams.A0B = AbstractC93754aD.A1V(parcel);
                sendMessageParams.A0C = AbstractC93754aD.A1V(parcel);
                sendMessageParams.A00 = parcel.readInt();
                sendMessageParams.A06 = parcel.readString();
                sendMessageParams.A09 = AbstractC93754aD.A1V(parcel);
                sendMessageParams.A07 = parcel.readString();
                sendMessageParams.A0A = parcel.readByte() != 0;
                blockUserPersistingState = sendMessageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                SetSettingsParams setSettingsParams = new SetSettingsParams();
                setSettingsParams.A01 = C18P.A1S(parcel);
                setSettingsParams.A00 = (NotificationSetting) C18O.A07(parcel, NotificationSetting.class);
                parcelableValueOf = setSettingsParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                UpdateFolderCountsParams updateFolderCountsParams = new UpdateFolderCountsParams();
                updateFolderCountsParams.A02 = (EnumC28011By) parcel.readSerializable();
                updateFolderCountsParams.A00 = parcel.readInt();
                updateFolderCountsParams.A01 = parcel.readInt();
                blockUserPersistingState = updateFolderCountsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                UpdateFolderCountsResult updateFolderCountsResult = new UpdateFolderCountsResult();
                updateFolderCountsResult.A00 = (FolderCounts) C18O.A07(parcel, FolderCounts.class);
                blockUserPersistingState = updateFolderCountsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                UpdateProfilePicUriWithFilePathParams updateProfilePicUriWithFilePathParams = new UpdateProfilePicUriWithFilePathParams();
                updateProfilePicUriWithFilePathParams.A00 = UserKey.A02(parcel.readString());
                updateProfilePicUriWithFilePathParams.A01 = (ProfilePicUriWithFilePath) C18O.A07(parcel, ProfilePicUriWithFilePath.class);
                blockUserPersistingState = updateProfilePicUriWithFilePathParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                UpdateVanishingModePairedTimestampParams updateVanishingModePairedTimestampParams = new UpdateVanishingModePairedTimestampParams();
                updateVanishingModePairedTimestampParams.A01 = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
                updateVanishingModePairedTimestampParams.A00 = parcel.readLong();
                blockUserPersistingState = updateVanishingModePairedTimestampParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                UpdateVanishingModePairedTimestampResult updateVanishingModePairedTimestampResult = new UpdateVanishingModePairedTimestampResult();
                updateVanishingModePairedTimestampResult.A00 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
                blockUserPersistingState = updateVanishingModePairedTimestampResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                CommunityMessagingThreadSummary communityMessagingThreadSummary = new CommunityMessagingThreadSummary();
                if (ECI.A03(parcel, communityMessagingThreadSummary) == 0) {
                    communityMessagingThreadSummary.A01 = null;
                } else {
                    communityMessagingThreadSummary.A01 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummary.A02 = null;
                } else {
                    communityMessagingThreadSummary.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummary.A03 = null;
                } else {
                    communityMessagingThreadSummary.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummary.A04 = null;
                } else {
                    communityMessagingThreadSummary.A04 = parcel.readString();
                }
                communityMessagingThreadSummary.A00 = parcel.readInt() != 0 ? Boolean.valueOf(C18P.A1T(parcel)) : null;
                communityMessagingThreadSummary.A06 = C18P.A1T(parcel);
                communityMessagingThreadSummary.A07 = ECI.A1Z(parcel);
                communityMessagingThreadSummary.A05 = C18P.A0j(parcel);
                blockUserPersistingState = communityMessagingThreadSummary;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                CommunityMessagingThreadSummaryResult communityMessagingThreadSummaryResult = new CommunityMessagingThreadSummaryResult();
                if (ECI.A03(parcel, communityMessagingThreadSummaryResult) == 0) {
                    communityMessagingThreadSummaryResult.A01 = null;
                } else {
                    communityMessagingThreadSummaryResult.A01 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummaryResult.A02 = null;
                } else {
                    communityMessagingThreadSummaryResult.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummaryResult.A03 = null;
                } else {
                    communityMessagingThreadSummaryResult.A03 = parcel.readString();
                }
                communityMessagingThreadSummaryResult.A00 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1X(parcel)) : null;
                communityMessagingThreadSummaryResult.A04 = C18P.A0j(parcel);
                blockUserPersistingState = communityMessagingThreadSummaryResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                CommunityMessagingThreadSummarySaveParams communityMessagingThreadSummarySaveParams = new CommunityMessagingThreadSummarySaveParams();
                if (ECI.A03(parcel, communityMessagingThreadSummarySaveParams) == 0) {
                    communityMessagingThreadSummarySaveParams.A01 = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A01 = MessengerApprovalMode.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A07 = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A07 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A09 = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A00 = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A00 = CommunityChannelPrivacyType.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A08 = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A08 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A0A = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A0B = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A0B = parcel.readString();
                }
                int iA02 = 0;
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A04 = null;
                } else {
                    int i = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                    int iA022 = 0;
                    while (iA022 < i) {
                        iA022 = C18O.A02(parcel, arrayListA0u, iA022);
                    }
                    communityMessagingThreadSummarySaveParams.A04 = ImmutableList.copyOf((Collection) arrayListA0u);
                }
                communityMessagingThreadSummarySaveParams.A0C = parcel.readString();
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A02 = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A02 = MessengerJoinRequestApprovalSetting.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A05 = null;
                } else {
                    int i2 = parcel.readInt();
                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
                    int iA023 = 0;
                    while (iA023 < i2) {
                        iA023 = C18O.A02(parcel, arrayListA0u2, iA023);
                    }
                    communityMessagingThreadSummarySaveParams.A05 = ImmutableList.copyOf((Collection) arrayListA0u2);
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A0D = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A0E = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A0E = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    communityMessagingThreadSummarySaveParams.A06 = null;
                } else {
                    communityMessagingThreadSummarySaveParams.A06 = AbstractC22359AkK.A0u(parcel, 4);
                }
                communityMessagingThreadSummarySaveParams.A0F = parcel.readString();
                communityMessagingThreadSummarySaveParams.A03 = parcel.readInt() != 0 ? (ThreadSummary) ThreadSummary.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i3 = parcel.readInt();
                while (iA02 < i3) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                communityMessagingThreadSummarySaveParams.A0G = Collections.unmodifiableSet(hashSetA0x);
                blockUserPersistingState = communityMessagingThreadSummarySaveParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                FetchMoreVirtualFolderThreadsParams fetchMoreVirtualFolderThreadsParams = new FetchMoreVirtualFolderThreadsParams();
                AbstractC22353AkE.A1T(fetchMoreVirtualFolderThreadsParams);
                fetchMoreVirtualFolderThreadsParams.A01 = parcel.readLong();
                fetchMoreVirtualFolderThreadsParams.A00 = parcel.readInt();
                fetchMoreVirtualFolderThreadsParams.A02 = EnumC57382hd.values()[parcel.readInt()];
                blockUserPersistingState = fetchMoreVirtualFolderThreadsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                FetchVirtualFolderThreadsParams fetchVirtualFolderThreadsParams = new FetchVirtualFolderThreadsParams();
                fetchVirtualFolderThreadsParams.A00 = ECI.A03(parcel, fetchVirtualFolderThreadsParams);
                fetchVirtualFolderThreadsParams.A01 = EnumC57382hd.values()[parcel.readInt()];
                blockUserPersistingState = fetchVirtualFolderThreadsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                int iA01 = ECI.A01(parcel);
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(iA01);
                int iA012 = 0;
                while (iA012 != iA01) {
                    iA012 = C18O.A01(parcel, MediaResourceList.class.getClassLoader(), arrayListA0u3, iA012);
                }
                parcelableValueOf = new MediaResourceList(arrayListA0u3);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(parcel, 0);
                ImmutableList immutableList = (ImmutableList) parcel.readSerializable();
                C24750yX.A0G(immutableList, 1);
                Photos photos = new Photos();
                photos.A00 = immutableList;
                parcelable = photos;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                long j = parcel.readLong();
                String string2 = parcel.readString();
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, SharedAlbumArgs.class);
                String string3 = parcel.readString();
                if (string3.equals("BACK")) {
                    num2 = C0RG.A00;
                } else {
                    if (!string3.equals("CLOSE")) {
                        throw AnonymousClass001.A0L(string3);
                    }
                    num2 = C0RG.A01;
                }
                parcelableValueOf = new SharedAlbumArgs(threadKey, num2, string2, j);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string4 = parcel.readString();
                ThreadKey threadKey2 = (ThreadKey) C18O.A07(parcel, MessengerSharedAlbumAdditionNotification.class);
                PushProperty pushProperty = (PushProperty) C18O.A07(parcel, MessengerSharedAlbumAdditionNotification.class);
                boolean zA1S = C18P.A1S(parcel);
                C18Q.A0W(strA15, string4, threadKey2);
                MessengerSharedAlbumAdditionNotification messengerSharedAlbumAdditionNotification = new MessengerSharedAlbumAdditionNotification(EnumC83273tb.A2v, pushProperty);
                MessengerSharedAlbumNotification.A01(threadKey2, messengerSharedAlbumAdditionNotification, pushProperty);
                messengerSharedAlbumAdditionNotification.A03 = strA15;
                messengerSharedAlbumAdditionNotification.A02 = string4;
                messengerSharedAlbumAdditionNotification.A00 = threadKey2;
                messengerSharedAlbumAdditionNotification.A01 = pushProperty;
                messengerSharedAlbumAdditionNotification.A04 = zA1S;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = messengerSharedAlbumAdditionNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                String strA152 = AbstractC165627oS.A15(parcel);
                String string5 = parcel.readString();
                ThreadKey threadKey3 = (ThreadKey) C18O.A07(parcel, MessengerSharedAlbumCreationNotification.class);
                PushProperty pushProperty2 = (PushProperty) C18O.A07(parcel, MessengerSharedAlbumCreationNotification.class);
                boolean zA1S2 = C18P.A1S(parcel);
                C18Q.A0W(strA152, string5, threadKey3);
                MessengerSharedAlbumCreationNotification messengerSharedAlbumCreationNotification = new MessengerSharedAlbumCreationNotification(EnumC83273tb.A2w, pushProperty2);
                MessengerSharedAlbumNotification.A01(threadKey3, messengerSharedAlbumCreationNotification, pushProperty2);
                messengerSharedAlbumCreationNotification.A03 = strA152;
                messengerSharedAlbumCreationNotification.A02 = string5;
                messengerSharedAlbumCreationNotification.A00 = threadKey3;
                messengerSharedAlbumCreationNotification.A01 = pushProperty2;
                messengerSharedAlbumCreationNotification.A04 = zA1S2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = messengerSharedAlbumCreationNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                String strA153 = AbstractC165627oS.A15(parcel);
                String string6 = parcel.readString();
                ThreadKey threadKey4 = (ThreadKey) C18O.A07(parcel, MessengerSharedAlbumDeletionNotification.class);
                PushProperty pushProperty3 = (PushProperty) C18O.A07(parcel, MessengerSharedAlbumDeletionNotification.class);
                boolean zA1S3 = C18P.A1S(parcel);
                C18Q.A0W(strA153, string6, threadKey4);
                MessengerSharedAlbumDeletionNotification messengerSharedAlbumDeletionNotification = new MessengerSharedAlbumDeletionNotification(EnumC83273tb.A2x, pushProperty3);
                MessengerSharedAlbumNotification.A01(threadKey4, messengerSharedAlbumDeletionNotification, pushProperty3);
                messengerSharedAlbumDeletionNotification.A03 = strA153;
                messengerSharedAlbumDeletionNotification.A02 = string6;
                messengerSharedAlbumDeletionNotification.A00 = threadKey4;
                messengerSharedAlbumDeletionNotification.A01 = pushProperty3;
                messengerSharedAlbumDeletionNotification.A04 = zA1S3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = messengerSharedAlbumDeletionNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                String strA154 = AbstractC165627oS.A15(parcel);
                String string7 = parcel.readString();
                ThreadKey threadKey5 = (ThreadKey) C18O.A07(parcel, MessengerSharedAlbumReactionNotification.class);
                PushProperty pushProperty4 = (PushProperty) C18O.A07(parcel, MessengerSharedAlbumReactionNotification.class);
                boolean zA1S4 = C18P.A1S(parcel);
                C18Q.A0W(strA154, string7, threadKey5);
                MessengerSharedAlbumReactionNotification messengerSharedAlbumReactionNotification = new MessengerSharedAlbumReactionNotification(EnumC83273tb.A2y, pushProperty4);
                MessengerSharedAlbumNotification.A01(threadKey5, messengerSharedAlbumReactionNotification, pushProperty4);
                messengerSharedAlbumReactionNotification.A03 = strA154;
                messengerSharedAlbumReactionNotification.A02 = string7;
                messengerSharedAlbumReactionNotification.A00 = threadKey5;
                messengerSharedAlbumReactionNotification.A01 = pushProperty4;
                messengerSharedAlbumReactionNotification.A04 = zA1S4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = messengerSharedAlbumReactionNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String strA155 = AbstractC165627oS.A15(parcel);
                String string8 = parcel.readString();
                ThreadKey threadKey6 = (ThreadKey) C18O.A07(parcel, MessengerSharedAlbumRemovalNotification.class);
                PushProperty pushProperty5 = (PushProperty) C18O.A07(parcel, MessengerSharedAlbumRemovalNotification.class);
                boolean zA1S5 = C18P.A1S(parcel);
                C18Q.A0W(strA155, string8, threadKey6);
                MessengerSharedAlbumRemovalNotification messengerSharedAlbumRemovalNotification = new MessengerSharedAlbumRemovalNotification(EnumC83273tb.A2z, pushProperty5);
                MessengerSharedAlbumNotification.A01(threadKey6, messengerSharedAlbumRemovalNotification, pushProperty5);
                messengerSharedAlbumRemovalNotification.A03 = strA155;
                messengerSharedAlbumRemovalNotification.A02 = string8;
                messengerSharedAlbumRemovalNotification.A00 = threadKey6;
                messengerSharedAlbumRemovalNotification.A01 = pushProperty5;
                messengerSharedAlbumRemovalNotification.A04 = zA1S5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = messengerSharedAlbumRemovalNotification;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                String strA156 = AbstractC165627oS.A15(parcel);
                long j2 = parcel.readLong();
                long j3 = parcel.readLong();
                long j4 = parcel.readLong();
                long j5 = parcel.readLong();
                int i4 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i4);
                int iA013 = 0;
                while (iA013 != i4) {
                    iA013 = C18O.A01(parcel, SharedAlbumViewState.class.getClassLoader(), arrayListA0u4, iA013);
                }
                int i5 = parcel.readInt();
                C24750yX.A0G(strA156, 1);
                SharedAlbumViewState sharedAlbumViewState = new SharedAlbumViewState();
                sharedAlbumViewState.A05 = strA156;
                sharedAlbumViewState.A02 = j2;
                sharedAlbumViewState.A04 = j3;
                sharedAlbumViewState.A01 = j4;
                sharedAlbumViewState.A03 = j5;
                sharedAlbumViewState.A06 = arrayListA0u4;
                sharedAlbumViewState.A00 = i5;
                parcelable = sharedAlbumViewState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                String strA157 = AbstractC165627oS.A15(parcel);
                if (strA157.equals("LOAD_MORE")) {
                    num = C0RG.A00;
                } else if (strA157.equals("LOADING")) {
                    num = C0RG.A01;
                } else if (strA157.equals("NO_MORE_DATA")) {
                    num = C0RG.A0C;
                } else {
                    if (!strA157.equals("NO_RESULT")) {
                        throw AnonymousClass001.A0L(strA157);
                    }
                    num = C0RG.A0N;
                }
                int i6 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i6);
                int iA024 = 0;
                while (iA024 != i6) {
                    iA024 = ECI.A02(parcel, SharedAlbumViewState.CREATOR, arrayListA0u5, iA024);
                }
                C24750yX.A0G(num, 1);
                SharedAlbumsViewState sharedAlbumsViewState = new SharedAlbumsViewState();
                sharedAlbumsViewState.A00 = num;
                sharedAlbumsViewState.A01 = arrayListA0u5;
                parcelable = sharedAlbumsViewState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                parcelableValueOf = new SharedMedia(null, (MediaResource) C18O.A07(parcel, MediaResource.class), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), 0, C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                String strA158 = AbstractC165627oS.A15(parcel);
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                NavigationTrigger navigationTrigger = (NavigationTrigger) C18O.A07(parcel, AiActivityShareIntentModel.class);
                C24750yX.A0G(navigationTrigger, 5);
                AiActivityShareIntentModel aiActivityShareIntentModel = new AiActivityShareIntentModel();
                aiActivityShareIntentModel.A01 = strA158;
                aiActivityShareIntentModel.A03 = string9;
                aiActivityShareIntentModel.A04 = string10;
                aiActivityShareIntentModel.A02 = string11;
                aiActivityShareIntentModel.A00 = navigationTrigger;
                parcelable = aiActivityShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                C24750yX.A0G(parcel, 0);
                ContactShareIntentModel contactShareIntentModel = new ContactShareIntentModel();
                Parcelable parcelableA072 = C18O.A07(parcel, ContactShareModel.class);
                if (parcelableA072 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                contactShareIntentModel.A01 = (ContactShareModel) parcelableA072;
                Parcelable parcelableA073 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA073 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                contactShareIntentModel.A00 = (NavigationTrigger) parcelableA073;
                contactShareIntentModel.A02 = parcel.readString();
                parcelable = contactShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                C24750yX.A0G(parcel, 0);
                CowatchShareIntentModel cowatchShareIntentModel = new CowatchShareIntentModel();
                cowatchShareIntentModel.A03 = true;
                cowatchShareIntentModel.A01 = (NavigationTrigger) C18O.A07(parcel, NavigationTrigger.class);
                Parcelable parcelableA074 = C18O.A07(parcel, CowatchShareModel.class);
                if (parcelableA074 == null) {
                    throw AnonymousClass001.A0O();
                }
                cowatchShareIntentModel.A00 = (CowatchShareModel) parcelableA074;
                cowatchShareIntentModel.A02 = A00(parcel);
                parcelable = cowatchShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24750yX.A0G(parcel, 0);
                FacebookStoryIntentModel facebookStoryIntentModel = new FacebookStoryIntentModel();
                Parcelable parcelableA075 = C18O.A07(parcel, Share.class);
                if (parcelableA075 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                facebookStoryIntentModel.A00 = (Share) parcelableA075;
                Parcelable parcelableA076 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA076 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                facebookStoryIntentModel.A01 = (NavigationTrigger) parcelableA076;
                facebookStoryIntentModel.A04 = parcel.readString();
                facebookStoryIntentModel.A02 = parcel.readString();
                facebookStoryIntentModel.A03 = parcel.readString();
                facebookStoryIntentModel.A05 = parcel.readString();
                facebookStoryIntentModel.A07 = parcel.readString();
                facebookStoryIntentModel.A06 = parcel.readString();
                parcelable = facebookStoryIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                C24750yX.A0G(parcel, 0);
                Message message = (Message) C18O.A07(parcel, ForwardIntentModel.class);
                NavigationTrigger navigationTrigger2 = (NavigationTrigger) C18O.A07(parcel, ForwardIntentModel.class);
                C18P.A1I(message, navigationTrigger2);
                ForwardIntentModel forwardIntentModel = new ForwardIntentModel();
                forwardIntentModel.A00 = message;
                forwardIntentModel.A01 = navigationTrigger2;
                forwardIntentModel.A02 = AbstractC93734aB.A13(message);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = forwardIntentModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C24750yX.A0G(parcel, 0);
                GameShareIntentModel gameShareIntentModel = new GameShareIntentModel();
                gameShareIntentModel.A02 = true;
                Parcelable parcelableA077 = C18O.A07(parcel, GameShareExtras.class);
                if (parcelableA077 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                gameShareIntentModel.A01 = (GameShareExtras) parcelableA077;
                Parcelable parcelableA078 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA078 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                gameShareIntentModel.A00 = (NavigationTrigger) parcelableA078;
                parcelable = gameShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                C24750yX.A0G(parcel, 0);
                InviteLinkShareIntentModel inviteLinkShareIntentModel = new InviteLinkShareIntentModel();
                inviteLinkShareIntentModel.A04 = true;
                Parcelable parcelableA079 = C18O.A07(parcel, Message.class);
                if (parcelableA079 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                inviteLinkShareIntentModel.A01 = (Message) parcelableA079;
                String string12 = parcel.readString();
                if (string12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                inviteLinkShareIntentModel.A03 = string12;
                Parcelable parcelableA0710 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA0710 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                inviteLinkShareIntentModel.A02 = (NavigationTrigger) parcelableA0710;
                Parcelable parcelableA0711 = C18O.A07(parcel, GroupInviteLinkData.class);
                if (parcelableA0711 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                inviteLinkShareIntentModel.A00 = (GroupInviteLinkData) parcelableA0711;
                parcelable = inviteLinkShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                C24750yX.A0G(parcel, 0);
                LinkShareIntentModel linkShareIntentModel = new LinkShareIntentModel();
                String string13 = parcel.readString();
                if (string13 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                linkShareIntentModel.A04 = string13;
                linkShareIntentModel.A02 = parcel.readString();
                Parcelable parcelableA0712 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA0712 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                linkShareIntentModel.A00 = (NavigationTrigger) parcelableA0712;
                linkShareIntentModel.A01 = A00(parcel);
                linkShareIntentModel.A03 = parcel.readString();
                parcelable = linkShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                C24750yX.A0G(parcel, 0);
                MediaShareIntentModel mediaShareIntentModel = new MediaShareIntentModel();
                Object[] objArrCreateTypedArray2 = parcel.createTypedArray(MediaResource.CREATOR);
                if (objArrCreateTypedArray2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                mediaShareIntentModel.A03 = ImmutableList.copyOf(objArrCreateTypedArray2);
                Parcelable parcelableA0713 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA0713 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                mediaShareIntentModel.A01 = (NavigationTrigger) parcelableA0713;
                mediaShareIntentModel.A02 = A00(parcel);
                mediaShareIntentModel.A00 = (ContentAppAttribution) C18O.A07(parcel, ContentAppAttribution.class);
                mediaShareIntentModel.A05 = parcel.readString();
                mediaShareIntentModel.A04 = parcel.readString();
                parcelable = mediaShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                C24750yX.A0G(parcel, 0);
                MontageShareIntentModel montageShareIntentModel = new MontageShareIntentModel();
                montageShareIntentModel.A00 = (Message) C18O.A07(parcel, Message.class);
                Parcelable parcelableA0714 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA0714 == null) {
                    throw AnonymousClass001.A0O();
                }
                montageShareIntentModel.A01 = (NavigationTrigger) parcelableA0714;
                parcelable = montageShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                C24750yX.A0G(parcel, 0);
                OpenGraphShareIntentModel openGraphShareIntentModel = new OpenGraphShareIntentModel();
                openGraphShareIntentModel.A01 = (LinksPreview) C18O.A07(parcel, LinksPreview.class);
                Object[] objArrCreateTypedArray3 = parcel.createTypedArray(MediaResource.CREATOR);
                openGraphShareIntentModel.A03 = objArrCreateTypedArray3 == null ? null : ImmutableList.copyOf(objArrCreateTypedArray3);
                openGraphShareIntentModel.A02 = (ShareItem) C18O.A07(parcel, ShareItem.class);
                openGraphShareIntentModel.A00 = A00(parcel);
                parcelable = openGraphShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C24750yX.A0G(parcel, 0);
                PlatformExtensionShareIntentModel platformExtensionShareIntentModel = new PlatformExtensionShareIntentModel();
                platformExtensionShareIntentModel.A00 = (MessengerPlatformExtensibleShareContentFields) C18O.A07(parcel, MessengerPlatformExtensibleShareContentFields.class);
                platformExtensionShareIntentModel.A01 = (NavigationTrigger) C18O.A07(parcel, NavigationTrigger.class);
                platformExtensionShareIntentModel.A02 = A00(parcel);
                parcelable = platformExtensionShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                C24750yX.A0G(parcel, 0);
                PlatformLinkShareIntentModel platformLinkShareIntentModel = new PlatformLinkShareIntentModel();
                platformLinkShareIntentModel.A03 = parcel.readString();
                platformLinkShareIntentModel.A00 = (MessengerPlatformExtensibleShareContentFields) C18O.A07(parcel, MessengerPlatformExtensibleShareContentFields.class);
                platformLinkShareIntentModel.A01 = (NavigationTrigger) C18O.A07(parcel, NavigationTrigger.class);
                platformLinkShareIntentModel.A02 = A00(parcel);
                parcelable = platformLinkShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                C24750yX.A0G(parcel, 0);
                TextShareIntentModel textShareIntentModel = new TextShareIntentModel();
                textShareIntentModel.A02 = parcel.readString();
                Parcelable parcelableA0715 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA0715 == null) {
                    throw AnonymousClass001.A0O();
                }
                textShareIntentModel.A00 = (NavigationTrigger) parcelableA0715;
                textShareIntentModel.A01 = A00(parcel);
                parcelable = textShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                BroadcastFlowMnetItem broadcastFlowMnetItem = new BroadcastFlowMnetItem();
                broadcastFlowMnetItem.A00 = ECI.A03(parcel, broadcastFlowMnetItem);
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0C = null;
                } else {
                    broadcastFlowMnetItem.A0C = parcel.readString();
                }
                broadcastFlowMnetItem.A0D = parcel.readString();
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A09 = null;
                } else {
                    broadcastFlowMnetItem.A09 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0A = null;
                } else {
                    broadcastFlowMnetItem.A0A = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0E = null;
                } else {
                    broadcastFlowMnetItem.A0E = parcel.readString();
                }
                broadcastFlowMnetItem.A01 = parcel.readInt();
                int iA025 = 0;
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A08 = null;
                } else {
                    broadcastFlowMnetItem.A08 = Boolean.valueOf(ECI.A1X(parcel));
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0F = null;
                } else {
                    broadcastFlowMnetItem.A0F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0G = null;
                } else {
                    broadcastFlowMnetItem.A0G = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0H = null;
                } else {
                    broadcastFlowMnetItem.A0H = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A05 = null;
                } else {
                    broadcastFlowMnetItem.A05 = FOT.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A07 = null;
                } else {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int i7 = parcel.readInt();
                    for (int i8 = 0; i8 < i7; i8++) {
                        mapA0w2.put(C18O.A0a(parcel), EnumC1079154t.values()[parcel.readInt()]);
                    }
                    broadcastFlowMnetItem.A07 = ImmutableMap.copyOf((Map) mapA0w2);
                }
                broadcastFlowMnetItem.A02 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0I = null;
                } else {
                    broadcastFlowMnetItem.A0I = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0J = null;
                } else {
                    broadcastFlowMnetItem.A0J = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0K = null;
                } else {
                    broadcastFlowMnetItem.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0L = null;
                } else {
                    broadcastFlowMnetItem.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0M = null;
                } else {
                    broadcastFlowMnetItem.A0M = parcel.readString();
                }
                broadcastFlowMnetItem.A0N = parcel.readString();
                broadcastFlowMnetItem.A06 = FO6.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0O = null;
                } else {
                    broadcastFlowMnetItem.A0O = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0P = null;
                } else {
                    broadcastFlowMnetItem.A0P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowMnetItem.A0Q = null;
                } else {
                    broadcastFlowMnetItem.A0Q = parcel.readString();
                }
                broadcastFlowMnetItem.A04 = parcel.readLong();
                broadcastFlowMnetItem.A0R = parcel.readInt() != 0 ? parcel.readString() : null;
                broadcastFlowMnetItem.A03 = parcel.readInt();
                broadcastFlowMnetItem.A0B = ECJ.A0c(parcel);
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i9 = parcel.readInt();
                while (iA025 < i9) {
                    iA025 = C18O.A02(parcel, hashSetA0x2, iA025);
                }
                broadcastFlowMnetItem.A0S = Collections.unmodifiableSet(hashSetA0x2);
                blockUserPersistingState = broadcastFlowMnetItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
            case 67:
                parcelableValueOf = SendState.values()[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                BroadcastFlowConfigModel broadcastFlowConfigModel = new BroadcastFlowConfigModel();
                broadcastFlowConfigModel.A00 = ImmutableList.copyOf(parcel.createTypedArray(ThreadKey.CREATOR));
                broadcastFlowConfigModel.A02 = C51T.A0L(parcel);
                broadcastFlowConfigModel.A01 = parcel.readString();
                blockUserPersistingState = broadcastFlowConfigModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam = new BroadcastFlowRealTimeFetchParam();
                if (ECI.A03(parcel, broadcastFlowRealTimeFetchParam) == 0) {
                    broadcastFlowRealTimeFetchParam.A00 = null;
                } else {
                    broadcastFlowRealTimeFetchParam.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowRealTimeFetchParam.A01 = null;
                } else {
                    broadcastFlowRealTimeFetchParam.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowRealTimeFetchParam.A02 = null;
                } else {
                    broadcastFlowRealTimeFetchParam.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    broadcastFlowRealTimeFetchParam.A03 = null;
                } else {
                    broadcastFlowRealTimeFetchParam.A03 = parcel.readString();
                }
                broadcastFlowRealTimeFetchParam.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                broadcastFlowRealTimeFetchParam.A05 = C18P.A0j(parcel);
                blockUserPersistingState = broadcastFlowRealTimeFetchParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                BroadcastFlowUIConfigModel broadcastFlowUIConfigModel = new BroadcastFlowUIConfigModel();
                broadcastFlowUIConfigModel.A00 = C51T.A0L(parcel);
                blockUserPersistingState = broadcastFlowUIConfigModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                ContactShareModel contactShareModel = new ContactShareModel();
                if (ECI.A03(parcel, contactShareModel) == 0) {
                    contactShareModel.A00 = null;
                } else {
                    contactShareModel.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contactShareModel.A01 = null;
                } else {
                    contactShareModel.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contactShareModel.A02 = null;
                } else {
                    contactShareModel.A02 = parcel.readString();
                }
                contactShareModel.A07 = AnonymousClass001.A1P(parcel.readInt(), 1);
                contactShareModel.A08 = ECI.A1Z(parcel);
                if (parcel.readInt() == 0) {
                    contactShareModel.A03 = null;
                } else {
                    contactShareModel.A03 = parcel.readString();
                }
                contactShareModel.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                contactShareModel.A05 = C18P.A0j(parcel);
                contactShareModel.A06 = parcel.readString();
                blockUserPersistingState = contactShareModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                parcelableValueOf = LoadMoreState.values()[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                SendButtonStates sendButtonStates = new SendButtonStates();
                sendButtonStates.A00 = C271918d.A00(68383);
                int i10 = parcel.readInt();
                ImmutableMap.Builder builderA15 = ECF.A15();
                for (int i11 = 0; i11 < i10; i11++) {
                    Parcelable parcelableA0716 = C18O.A07(parcel, ThreadKey.class);
                    Parcelable parcelableA0717 = C18O.A07(parcel, SendState.class);
                    if (parcelableA0716 != null && parcelableA0717 != null) {
                        builderA15.put(parcelableA0716, parcelableA0717);
                    }
                }
                sendButtonStates.A01 = builderA15.build();
                blockUserPersistingState = sendButtonStates;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                C24750yX.A0G(parcel, 0);
                Parcelable parcelableA0718 = C18O.A07(parcel, SpeakeasyShareSheetModel.class);
                if (parcelableA0718 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                SpeakeasyShareSheetModel speakeasyShareSheetModel = (SpeakeasyShareSheetModel) parcelableA0718;
                Parcelable parcelableA0719 = C18O.A07(parcel, NavigationTrigger.class);
                if (parcelableA0719 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                SpeakeasyRoomShareIntentModel speakeasyRoomShareIntentModel = new SpeakeasyRoomShareIntentModel();
                speakeasyRoomShareIntentModel.A00 = speakeasyShareSheetModel;
                speakeasyRoomShareIntentModel.A01 = (NavigationTrigger) parcelableA0719;
                parcelable = speakeasyRoomShareIntentModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                LifeEvent lifeEvent = new LifeEvent();
                if (ECI.A03(parcel, lifeEvent) == 0) {
                    lifeEvent.A05 = null;
                } else {
                    lifeEvent.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    lifeEvent.A06 = null;
                } else {
                    lifeEvent.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    lifeEvent.A07 = null;
                } else {
                    lifeEvent.A07 = parcel.readString();
                }
                lifeEvent.A00 = parcel.readInt();
                lifeEvent.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    lifeEvent.A02 = null;
                } else {
                    int i12 = parcel.readInt();
                    ArrayList arrayListA0u6 = AnonymousClass001.A0u(i12);
                    for (int i13 = 0; i13 < i12; i13++) {
                        AnonymousClass001.A1J(arrayListA0u6, parcel.readInt());
                    }
                    lifeEvent.A02 = ImmutableList.copyOf((Collection) arrayListA0u6);
                }
                if (parcel.readInt() == 0) {
                    lifeEvent.A09 = null;
                } else {
                    lifeEvent.A09 = parcel.readString();
                }
                lifeEvent.A0A = parcel.readString();
                if (parcel.readInt() == 0) {
                    lifeEvent.A03 = null;
                } else {
                    lifeEvent.A03 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    lifeEvent.A04 = null;
                } else {
                    lifeEvent.A04 = C18O.A0a(parcel);
                }
                lifeEvent.A01 = parcel.readInt();
                lifeEvent.A0B = parcel.readString();
                lifeEvent.A0C = parcel.readString();
                lifeEvent.A0D = parcel.readInt() != 0 ? parcel.readString() : null;
                lifeEvent.A0E = C18P.A0j(parcel);
                lifeEvent.A0F = parcel.readString();
                blockUserPersistingState = lifeEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                StickerLSKeyboardOpenParams stickerLSKeyboardOpenParams = new StickerLSKeyboardOpenParams();
                AbstractC22353AkE.A1T(stickerLSKeyboardOpenParams);
                stickerLSKeyboardOpenParams.A00 = AbstractC22359AkK.A0u(parcel, 6);
                blockUserPersistingState = stickerLSKeyboardOpenParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                StickerPackOpenParams stickerPackOpenParams = new StickerPackOpenParams();
                stickerPackOpenParams.A00 = ECI.A0x(parcel, stickerPackOpenParams);
                blockUserPersistingState = stickerPackOpenParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                StickerSuggestionsOpenParams stickerSuggestionsOpenParams = new StickerSuggestionsOpenParams();
                stickerSuggestionsOpenParams.A00 = ECI.A0x(parcel, stickerSuggestionsOpenParams);
                blockUserPersistingState = stickerSuggestionsOpenParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                MediaItem mediaItem = new MediaItem();
                mediaItem.A0D = ECI.A0x(parcel, mediaItem);
                mediaItem.A04 = parcel.readLong();
                mediaItem.A05 = parcel.readLong();
                mediaItem.A0E = parcel.readString();
                mediaItem.A00 = parcel.readInt();
                mediaItem.A01 = parcel.readInt();
                int iA026 = 0;
                mediaItem.A0J = AnonymousClass001.A1P(parcel.readInt(), 1);
                mediaItem.A0K = ECI.A1Y(parcel);
                mediaItem.A06 = parcel.readLong();
                mediaItem.A0F = parcel.readString();
                mediaItem.A0C = ECJ.A0b(parcel);
                mediaItem.A0G = parcel.readString();
                mediaItem.A02 = parcel.readInt();
                mediaItem.A0H = parcel.readString();
                mediaItem.A03 = parcel.readInt();
                mediaItem.A0I = parcel.readString();
                int i14 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i14);
                for (int i15 = 0; i15 < i14; i15++) {
                    C18N.A1R(arrayListA0u7, parcel.readLong());
                }
                mediaItem.A08 = ImmutableList.copyOf((Collection) arrayListA0u7);
                int i16 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i16);
                for (int i17 = 0; i17 < i16; i17++) {
                    C18N.A1R(arrayListA0u8, parcel.readLong());
                }
                mediaItem.A09 = ImmutableList.copyOf((Collection) arrayListA0u8);
                int i18 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i18);
                int iA027 = 0;
                while (iA027 < i18) {
                    iA027 = C18O.A02(parcel, arrayListA0u9, iA027);
                }
                mediaItem.A0A = ImmutableList.copyOf((Collection) arrayListA0u9);
                int i19 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i19);
                while (iA026 < i19) {
                    iA026 = C18O.A02(parcel, arrayListA0u10, iA026);
                }
                mediaItem.A0B = ImmutableList.copyOf((Collection) arrayListA0u10);
                mediaItem.A07 = parcel.readLong();
                blockUserPersistingState = mediaItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                PrefetchedSyncData prefetchedSyncData = new PrefetchedSyncData();
                prefetchedSyncData.A01 = ImmutableMap.copyOf((Map) parcel.readHashMap(PrefetchedSyncData.class.getClassLoader()));
                prefetchedSyncData.A00 = ECI.A0j(parcel, PrefetchedSyncData.class);
                prefetchedSyncData.A02 = ImmutableSet.A08(C18O.A0p(parcel, PrefetchedSyncData.class));
                blockUserPersistingState = prefetchedSyncData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                C24750yX.A0G(parcel, 0);
                ThreadKey threadKey7 = (ThreadKey) C18O.A07(parcel, ThreadSettingsParams.class);
                int i20 = parcel.readInt();
                boolean zA1S6 = C18P.A1S(parcel);
                ParcelableSecondaryData parcelableSecondaryData = (ParcelableSecondaryData) C18O.A07(parcel, ThreadSettingsParams.class);
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                AbstractC22360AkL.A1N(threadKey7, parcelableSecondaryData);
                ThreadSettingsParams threadSettingsParams = new ThreadSettingsParams();
                threadSettingsParams.A01 = threadKey7;
                threadSettingsParams.A00 = i20;
                threadSettingsParams.A05 = zA1S6;
                threadSettingsParams.A02 = parcelableSecondaryData;
                threadSettingsParams.A04 = string14;
                threadSettingsParams.A03 = string15;
                parcelable = threadSettingsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                VideoMessageContainer$VideoState videoMessageContainer$VideoState = new VideoMessageContainer$VideoState();
                videoMessageContainer$VideoState.A01 = C18O.A1T(parcel.readInt());
                videoMessageContainer$VideoState.A00 = parcel.readInt();
                blockUserPersistingState = videoMessageContainer$VideoState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                C24750yX.A0G(parcel, 0);
                ForwardMenuItemExtraData forwardMenuItemExtraData = new ForwardMenuItemExtraData();
                forwardMenuItemExtraData.A01 = parcel.readString();
                forwardMenuItemExtraData.A00 = (ImageAttachmentData) C18O.A07(parcel, ImageAttachmentData.class);
                parcelableValueOf = forwardMenuItemExtraData;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                GrowthGenericAdminMessageData growthGenericAdminMessageData = new GrowthGenericAdminMessageData();
                if (ECI.A03(parcel, growthGenericAdminMessageData) == 0) {
                    growthGenericAdminMessageData.A02 = null;
                } else {
                    growthGenericAdminMessageData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    growthGenericAdminMessageData.A00 = null;
                } else {
                    int i21 = parcel.readInt();
                    ArrayList arrayListA0u11 = AnonymousClass001.A0u(i21);
                    int iA028 = 0;
                    while (iA028 < i21) {
                        iA028 = C18O.A02(parcel, arrayListA0u11, iA028);
                    }
                    growthGenericAdminMessageData.A00 = ImmutableList.copyOf((Collection) arrayListA0u11);
                }
                if (parcel.readInt() == 0) {
                    growthGenericAdminMessageData.A03 = null;
                } else {
                    growthGenericAdminMessageData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    growthGenericAdminMessageData.A04 = null;
                } else {
                    growthGenericAdminMessageData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    growthGenericAdminMessageData.A05 = null;
                } else {
                    growthGenericAdminMessageData.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    growthGenericAdminMessageData.A01 = null;
                } else {
                    int i22 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i22);
                    int iA029 = 0;
                    while (iA029 < i22) {
                        iA029 = C18O.A02(parcel, arrayListA0u12, iA029);
                    }
                    growthGenericAdminMessageData.A01 = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                if (parcel.readInt() == 0) {
                    growthGenericAdminMessageData.A06 = null;
                } else {
                    growthGenericAdminMessageData.A06 = parcel.readString();
                }
                growthGenericAdminMessageData.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                growthGenericAdminMessageData.A09 = AbstractC165627oS.A1V(parcel.readInt());
                growthGenericAdminMessageData.A08 = C18P.A0j(parcel);
                blockUserPersistingState = growthGenericAdminMessageData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                AnimatedThreadActivityBannerButtonModel animatedThreadActivityBannerButtonModel = new AnimatedThreadActivityBannerButtonModel();
                animatedThreadActivityBannerButtonModel.A00 = ECI.A03(parcel, animatedThreadActivityBannerButtonModel) == 0 ? null : parcel.readString();
                animatedThreadActivityBannerButtonModel.A01 = parcel.readString();
                blockUserPersistingState = animatedThreadActivityBannerButtonModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel = new AnimatedThreadActivityBannerDataModel();
                ClassLoader classLoaderA0Q = C18O.A0Q(animatedThreadActivityBannerDataModel);
                animatedThreadActivityBannerDataModel.A02 = parcel.readString();
                int i23 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i23);
                int iA0210 = 0;
                int iA014 = 0;
                while (iA014 < i23) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u13, iA014);
                }
                animatedThreadActivityBannerDataModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u13);
                animatedThreadActivityBannerDataModel.A00 = parcel.readLong();
                animatedThreadActivityBannerDataModel.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                animatedThreadActivityBannerDataModel.A04 = C18P.A0j(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i24 = parcel.readInt();
                while (iA0210 < i24) {
                    iA0210 = C18O.A02(parcel, hashSetA0x3, iA0210);
                }
                animatedThreadActivityBannerDataModel.A05 = Collections.unmodifiableSet(hashSetA0x3);
                blockUserPersistingState = animatedThreadActivityBannerDataModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                AnimatedThreadActivityBannerSingleViewModel animatedThreadActivityBannerSingleViewModel = new AnimatedThreadActivityBannerSingleViewModel();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(animatedThreadActivityBannerSingleViewModel);
                if (parcel.readInt() == 0) {
                    animatedThreadActivityBannerSingleViewModel.A04 = null;
                } else {
                    animatedThreadActivityBannerSingleViewModel.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    animatedThreadActivityBannerSingleViewModel.A00 = null;
                } else {
                    animatedThreadActivityBannerSingleViewModel.A00 = (AnimatedThreadActivityBannerButtonModel) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    animatedThreadActivityBannerSingleViewModel.A01 = null;
                } else {
                    animatedThreadActivityBannerSingleViewModel.A01 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    animatedThreadActivityBannerSingleViewModel.A05 = null;
                } else {
                    animatedThreadActivityBannerSingleViewModel.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    animatedThreadActivityBannerSingleViewModel.A02 = null;
                } else {
                    animatedThreadActivityBannerSingleViewModel.A02 = C18O.A0a(parcel);
                }
                animatedThreadActivityBannerSingleViewModel.A06 = parcel.readString();
                animatedThreadActivityBannerSingleViewModel.A07 = parcel.readString();
                animatedThreadActivityBannerSingleViewModel.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    animatedThreadActivityBannerSingleViewModel.A09 = null;
                } else {
                    animatedThreadActivityBannerSingleViewModel.A09 = parcel.readString();
                }
                animatedThreadActivityBannerSingleViewModel.A0A = parcel.readInt() != 0 ? parcel.readString() : null;
                animatedThreadActivityBannerSingleViewModel.A03 = ECJ.A0c(parcel);
                blockUserPersistingState = animatedThreadActivityBannerSingleViewModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                HighlightRange highlightRange = new HighlightRange();
                highlightRange.A00 = ECI.A03(parcel, highlightRange);
                highlightRange.A01 = parcel.readInt();
                blockUserPersistingState = highlightRange;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                MessageDeepLinkInfo messageDeepLinkInfo = new MessageDeepLinkInfo();
                int iA0211 = 0;
                messageDeepLinkInfo.A07 = AbstractC93754aD.A1R(ECI.A03(parcel, messageDeepLinkInfo));
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() == 0) {
                    messageDeepLinkInfo.A02 = null;
                } else {
                    int i25 = parcel.readInt();
                    ArrayList arrayListA0u14 = AnonymousClass001.A0u(i25);
                    int iA0212 = 0;
                    while (iA0212 < i25) {
                        iA0212 = ECI.A02(parcel, HighlightRange.CREATOR, arrayListA0u14, iA0212);
                    }
                    messageDeepLinkInfo.A02 = ImmutableList.copyOf((Collection) arrayListA0u14);
                }
                if (parcel.readInt() == 0) {
                    messageDeepLinkInfo.A04 = null;
                } else {
                    messageDeepLinkInfo.A04 = parcel.readString();
                }
                if (parcel.readInt() != 0) {
                    int i26 = parcel.readInt();
                    ArrayList arrayListA0u15 = AnonymousClass001.A0u(i26);
                    int iA0213 = 0;
                    while (iA0213 < i26) {
                        iA0213 = ECI.A02(parcel, MessageSearchMatchRangesModel.CREATOR, arrayListA0u15, iA0213);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u15);
                }
                messageDeepLinkInfo.A03 = immutableListCopyOf;
                messageDeepLinkInfo.A00 = parcel.readLong();
                messageDeepLinkInfo.A05 = parcel.readString();
                messageDeepLinkInfo.A01 = parcel.readLong();
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i27 = parcel.readInt();
                while (iA0211 < i27) {
                    iA0211 = C18O.A02(parcel, hashSetA0x4, iA0211);
                }
                messageDeepLinkInfo.A06 = Collections.unmodifiableSet(hashSetA0x4);
                blockUserPersistingState = messageDeepLinkInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                C24750yX.A0G(parcel, 0);
                parcelableValueOf = new ThreadAndMaybeMessage((ThreadKey) C18O.A07(parcel, ThreadAndMaybeMessage.class), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                ColorSchemeConfig colorSchemeConfig = new ColorSchemeConfig();
                AbstractC22353AkE.A1T(colorSchemeConfig);
                colorSchemeConfig.A00 = (ThreadViewColorScheme) ThreadViewColorScheme.CREATOR.createFromParcel(parcel);
                blockUserPersistingState = colorSchemeConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                CustomUpButtonConfig customUpButtonConfig = new CustomUpButtonConfig();
                customUpButtonConfig.A00 = ECI.A03(parcel, customUpButtonConfig);
                customUpButtonConfig.A01 = parcel.readInt();
                blockUserPersistingState = customUpButtonConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                DismissConfig dismissConfig = new DismissConfig();
                dismissConfig.A00 = AbstractC93754aD.A1R(ECI.A03(parcel, dismissConfig));
                blockUserPersistingState = dismissConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                C24750yX.A0G(parcel, 0);
                MessengerGenericTincanMessage messengerGenericTincanMessage = new MessengerGenericTincanMessage(parcel);
                String string16 = parcel.readString();
                if (string16 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerGenericTincanMessage.A00 = string16;
                String string17 = parcel.readString();
                if (string17 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                messengerGenericTincanMessage.A01 = string17;
                parcelable = messengerGenericTincanMessage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                C24750yX.A0G(parcel, 0);
                TypingAttributionData typingAttributionData = new TypingAttributionData();
                typingAttributionData.A00 = parcel.readLong();
                typingAttributionData.A01 = parcel.readLong();
                typingAttributionData.A02 = parcel.readString();
                typingAttributionData.A03 = parcel.readString();
                parcelable = typingAttributionData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                LaunchTimelineHelper$ProfileParam launchTimelineHelper$ProfileParam = new LaunchTimelineHelper$ProfileParam();
                launchTimelineHelper$ProfileParam.A06 = parcel.readString();
                launchTimelineHelper$ProfileParam.A07 = ECI.A1X(parcel);
                launchTimelineHelper$ProfileParam.A01 = (FL7) C51T.A06(parcel, FL7.class);
                launchTimelineHelper$ProfileParam.A00 = (FLE) C51T.A06(parcel, FLE.class);
                String string18 = parcel.readString();
                if (string18 == null) {
                    string18 = "Unknown";
                }
                launchTimelineHelper$ProfileParam.A03 = string18;
                String string19 = parcel.readString();
                if (string19 == null) {
                    string19 = "Unknown";
                }
                launchTimelineHelper$ProfileParam.A04 = string19;
                launchTimelineHelper$ProfileParam.A02 = (PicSquare) C18O.A07(parcel, PicSquare.class);
                String string20 = parcel.readString();
                if (string20 == null) {
                    string20 = "Unknown";
                }
                launchTimelineHelper$ProfileParam.A05 = string20;
                blockUserPersistingState = launchTimelineHelper$ProfileParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                C24750yX.A0G(parcel, 0);
                Parcelable parcelableA0720 = C18O.A07(parcel, VideoPlayerParams.class);
                if (parcelableA0720 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                VideoPlayerParams videoPlayerParams = (VideoPlayerParams) parcelableA0720;
                double d = parcel.readDouble();
                double d2 = parcel.readDouble();
                double d3 = parcel.readDouble();
                int i28 = parcel.readInt();
                Parcelable parcelableA0721 = C18O.A07(parcel, CallerContext.class);
                if (parcelableA0721 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                CallerContext callerContext = (CallerContext) parcelableA0721;
                C18O.A1O(videoPlayerParams, 1, callerContext);
                FullScreenVideoLaunchParam fullScreenVideoLaunchParam = new FullScreenVideoLaunchParam();
                fullScreenVideoLaunchParam.A05 = videoPlayerParams;
                fullScreenVideoLaunchParam.A02 = d;
                fullScreenVideoLaunchParam.A01 = d2;
                fullScreenVideoLaunchParam.A00 = d3;
                fullScreenVideoLaunchParam.A03 = i28;
                fullScreenVideoLaunchParam.A04 = callerContext;
                parcelable = fullScreenVideoLaunchParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                GroupThreadLimitWarningLeaveConfirmationModel groupThreadLimitWarningLeaveConfirmationModel = new GroupThreadLimitWarningLeaveConfirmationModel();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(groupThreadLimitWarningLeaveConfirmationModel);
                int i29 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i29);
                int iA015 = 0;
                int iA016 = 0;
                while (iA016 < i29) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u16, iA016);
                }
                groupThreadLimitWarningLeaveConfirmationModel.A00 = ImmutableList.copyOf((Collection) arrayListA0u16);
                groupThreadLimitWarningLeaveConfirmationModel.A02 = parcel.readString();
                groupThreadLimitWarningLeaveConfirmationModel.A03 = parcel.readString();
                int i30 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i30);
                while (iA015 < i30) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u17, iA015);
                }
                groupThreadLimitWarningLeaveConfirmationModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u17);
                blockUserPersistingState = groupThreadLimitWarningLeaveConfirmationModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                ListItem listItem = new ListItem();
                listItem.A02 = ECI.A0x(parcel, listItem);
                listItem.A01 = EnumC32443FKk.values()[parcel.readInt()];
                listItem.A00 = EnumC34131dQ.values()[parcel.readInt()];
                listItem.A03 = parcel.readString();
                blockUserPersistingState = listItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                parcelableValueOf = new ForwardRateLimitInfo(ECI.A01(parcel), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                String strA159 = AbstractC165627oS.A15(parcel);
                String string21 = parcel.readString();
                C18P.A1I(strA159, string21);
                XMAInformTreatmentParams xMAInformTreatmentParams = new XMAInformTreatmentParams();
                xMAInformTreatmentParams.A01 = strA159;
                xMAInformTreatmentParams.A00 = string21;
                parcelable = xMAInformTreatmentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                String strA1510 = AbstractC165627oS.A15(parcel);
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                String string24 = parcel.readString();
                AbstractC22363AkO.A1U(strA1510, string22, string23, string24);
                WarningBottomSheetParam warningBottomSheetParam = new WarningBottomSheetParam();
                warningBottomSheetParam.A03 = strA1510;
                warningBottomSheetParam.A00 = string22;
                warningBottomSheetParam.A01 = string23;
                warningBottomSheetParam.A02 = string24;
                parcelable = warningBottomSheetParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                parcelableValueOf = EnumC0183xc6a3c454.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                BlockUserPersistingState blockUserPersistingState2 = new BlockUserPersistingState();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(blockUserPersistingState2);
                if (parcel.readInt() == 0) {
                    blockUserPersistingState2.A02 = null;
                } else {
                    blockUserPersistingState2.A02 = FNA.values()[parcel.readInt()];
                }
                int iA0214 = 0;
                if (parcel.readInt() == 0) {
                    blockUserPersistingState2.A05 = null;
                } else {
                    int i31 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i31);
                    int iA0215 = 0;
                    while (iA0215 < i31) {
                        iA0215 = ECI.A02(parcel, ThreadSummary.CREATOR, arrayListA0u18, iA0215);
                    }
                    blockUserPersistingState2.A05 = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                blockUserPersistingState2.A09 = AnonymousClass001.A1P(parcel.readInt(), 1);
                blockUserPersistingState2.A0A = C18P.A1T(parcel);
                blockUserPersistingState2.A0B = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    blockUserPersistingState2.A03 = null;
                } else {
                    blockUserPersistingState2.A03 = EnumC32502FMu.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    blockUserPersistingState2.A00 = null;
                } else {
                    blockUserPersistingState2.A00 = EnumC32520FNw.values()[parcel.readInt()];
                }
                blockUserPersistingState2.A01 = parcel.readInt() != 0 ? (ThreadSummary) ThreadSummary.CREATOR.createFromParcel(parcel) : null;
                blockUserPersistingState2.A06 = parcel.readString();
                blockUserPersistingState2.A04 = (UserKey) parcel.readParcelable(classLoaderA0Q4);
                blockUserPersistingState2.A07 = parcel.readString();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i32 = parcel.readInt();
                while (iA0214 < i32) {
                    iA0214 = C18O.A02(parcel, hashSetA0x5, iA0214);
                }
                blockUserPersistingState2.A08 = Collections.unmodifiableSet(hashSetA0x5);
                blockUserPersistingState = blockUserPersistingState2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = blockUserPersistingState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                C24750yX.A0G(parcel, 0);
                User user = (User) C18O.A07(parcel, BlockBottomSheetFragmentParams.class);
                FNA fnaValueOf = FNA.valueOf(parcel.readString());
                ThreadSummary threadSummary = (ThreadSummary) C18O.A07(parcel, BlockBottomSheetFragmentParams.class);
                EnumC32502FMu enumC32502FMuValueOf = parcel.readInt() == 0 ? null : EnumC32502FMu.valueOf(parcel.readString());
                EnumC32520FNw enumC32520FNwValueOf = parcel.readInt() != 0 ? EnumC32520FNw.valueOf(parcel.readString()) : null;
                C18P.A1I(user, fnaValueOf);
                BlockBottomSheetFragmentParams blockBottomSheetFragmentParams = new BlockBottomSheetFragmentParams();
                blockBottomSheetFragmentParams.A04 = user;
                blockBottomSheetFragmentParams.A02 = fnaValueOf;
                blockBottomSheetFragmentParams.A01 = threadSummary;
                blockBottomSheetFragmentParams.A03 = enumC32502FMuValueOf;
                blockBottomSheetFragmentParams.A00 = enumC32520FNwValueOf;
                parcelable = blockBottomSheetFragmentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableValueOf = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f1773$t) {
            case 0:
                return new FetchMoreRecentMessagesResult[i];
            case 1:
                return new FetchMoreThreadsResult[i];
            case 2:
                return new FetchThreadByParticipantsResult[i];
            case 3:
                return new FetchThreadKeyByParticipantsParams[i];
            case 4:
                return new FetchThreadMetadataParams[i];
            case 5:
                return new FetchThreadMetadataResult[i];
            case 6:
                return new FetchUnreadMessageParams[i];
            case 7:
                return new FetchUnreadMessageResult[i];
            case 8:
                return new IgnoreMessageRequestsParams[i];
            case 9:
                return new MarkFolderSeenResult[i];
            case 10:
                return new MarkThreadResult[i];
            case 11:
                return new ModifyThreadParams[i];
            case 12:
                return new ModifyThreadParams.NicknamePair[i];
            case 13:
                return new NewMessageResult[i];
            case 14:
                return new RemoveAdminsFromGroupParams[i];
            case 15:
                return new RemoveAdminsFromGroupResult[i];
            case 16:
                return new RemoveMemberParams[i];
            case 17:
                return new SaveDraftParams[i];
            case 18:
                return new SearchUserParams[i];
            case 19:
                return new SearchUserResult[i];
            case 20:
                return new SendMessageByRecipientsParams[i];
            case 21:
                return new SendMessageMethodParams[i];
            case 22:
                return new SendMessageParams[i];
            case 23:
                return new SetSettingsParams[i];
            case 24:
                return new UpdateFolderCountsParams[i];
            case 25:
                return new UpdateFolderCountsResult[i];
            case 26:
                return new UpdateProfilePicUriWithFilePathParams[i];
            case 27:
                return new UpdateVanishingModePairedTimestampParams[i];
            case 28:
                return new UpdateVanishingModePairedTimestampResult[i];
            case 29:
                return new CommunityMessagingThreadSummary[i];
            case 30:
                return new CommunityMessagingThreadSummaryResult[i];
            case 31:
                return new CommunityMessagingThreadSummarySaveParams[i];
            case 32:
                return new FetchMoreVirtualFolderThreadsParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new FetchVirtualFolderThreadsParams[i];
            case 34:
                return new MediaResourceList[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new Photos[i];
            case 36:
                return new SharedAlbumArgs[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new MessengerSharedAlbumAdditionNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new MessengerSharedAlbumCreationNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new MessengerSharedAlbumDeletionNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new MessengerSharedAlbumReactionNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new MessengerSharedAlbumRemovalNotification[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new SharedAlbumViewState[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new SharedAlbumsViewState[i];
            case 44:
                return new SharedMedia[i];
            case 45:
                return new AiActivityShareIntentModel[i];
            case 46:
                return new ContactShareIntentModel[i];
            case 47:
                return new CowatchShareIntentModel[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new FacebookStoryIntentModel[i];
            case 49:
                return new ForwardIntentModel[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new GameShareIntentModel[i];
            case 51:
                return new InviteLinkShareIntentModel[i];
            case 52:
                return new LinkShareIntentModel[i];
            case 53:
                return new MediaShareIntentModel[i];
            case 54:
                return new MontageShareIntentModel[i];
            case 55:
                return new OpenGraphShareIntentModel[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new PlatformExtensionShareIntentModel[i];
            case 57:
                return new PlatformLinkShareIntentModel[i];
            case 58:
                return new TextShareIntentModel[i];
            case 59:
                return new BroadcastFlowMnetItem[i];
            case 60:
            case 67:
                return new SendState[i];
            case 61:
                return new BroadcastFlowConfigModel[i];
            case 62:
                return new BroadcastFlowRealTimeFetchParam[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new BroadcastFlowUIConfigModel[i];
            case 64:
                return new ContactShareModel[i];
            case 65:
                return new LoadMoreState[i];
            case 66:
                return new SendButtonStates[i];
            case 68:
                return new SpeakeasyRoomShareIntentModel[i];
            case 69:
                return new LifeEvent[i];
            case 70:
                return new StickerLSKeyboardOpenParams[i];
            case 71:
                return new StickerPackOpenParams[i];
            case 72:
                return new StickerSuggestionsOpenParams[i];
            case 73:
                return new MediaItem[i];
            case 74:
                return new PrefetchedSyncData[i];
            case 75:
                return new ThreadSettingsParams[i];
            case 76:
                return new VideoMessageContainer$VideoState[i];
            case 77:
                return new ForwardMenuItemExtraData[i];
            case 78:
                return new GrowthGenericAdminMessageData[i];
            case 79:
                return new AnimatedThreadActivityBannerButtonModel[i];
            case 80:
                return new AnimatedThreadActivityBannerDataModel[i];
            case 81:
                return new AnimatedThreadActivityBannerSingleViewModel[i];
            case 82:
                return new HighlightRange[i];
            case 83:
                return new MessageDeepLinkInfo[i];
            case 84:
                return new ThreadAndMaybeMessage[i];
            case 85:
                return new ColorSchemeConfig[i];
            case 86:
                return new CustomUpButtonConfig[i];
            case 87:
                return new DismissConfig[i];
            case 88:
                return new MessengerGenericTincanMessage[i];
            case 89:
                return new TypingAttributionData[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new LaunchTimelineHelper$ProfileParam[i];
            case 91:
                return new FullScreenVideoLaunchParam[i];
            case 92:
                return new GroupThreadLimitWarningLeaveConfirmationModel[i];
            case 93:
                return new ListItem[i];
            case 94:
                return new ForwardRateLimitInfo[i];
            case 95:
                return new XMAInformTreatmentParams[i];
            case 96:
                return new WarningBottomSheetParam[i];
            case 97:
                return new EnumC0183xc6a3c454[i];
            case 98:
                return new BlockUserPersistingState[i];
            case 99:
                return new BlockBottomSheetFragmentParams[i];
            default:
                return C18N.A1Z();
        }
    }
}
