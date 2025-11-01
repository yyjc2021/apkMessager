package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountrecovery.plugins.pushtosession.pushtosessionhandler.PushToSessionNotificationHandler;
import com.facebook.messaging.afs.plugins.messengerafscancelincomplete.handler.C0108xa44eead3;
import com.facebook.messaging.afs.plugins.messengerafslinkingbothsubscribed.handler.C0109x15b76a09;
import com.facebook.messaging.afs.plugins.messengerafslinkingmultiplesubscriptiondeferreddowngrade.handler.C0110xe8385134;
import com.facebook.messaging.afs.plugins.messengerafsmultiplesubscriptionvariablepricing.handler.C0114xfedca9ef;
import com.facebook.messaging.afs.plugins.messengerafsstandardunlinking.handler.MessengerAFSStandardUnlinkingNotificationHandlerImplementation;
import com.facebook.messaging.afs.plugins.messengerafssubscriptioncanceleddevicesettings.handler.C0116xdabf6127;
import com.facebook.messaging.afs.plugins.messengerafsunlinkingdeferreddowngradenextbillingcycle.handler.C0118x663ae3f1;
import com.facebook.messaging.afs.plugins.messengerafsupgradedevicesetting.handler.C0120xaa8f8078;
import com.facebook.messaging.afs.plugins.messengerafsyouthshouldcancelsubscription.handler.C0121x6e41070f;
import com.facebook.messaging.afs.plugins.p022xfce8457a.handler.C0112x5ae63516;
import com.facebook.messaging.business.bizrtc.notification.plugins.pageincomingcall.notificationhandler.PageIncomingCallNotificationHandlerImpl;
import com.facebook.messaging.communitymessaging.plugins.notify.communitychannelcreation.handler.CommunityChannelCreationNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communitychat.handler.CommunityChatNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communitychatmentionsandreplies.handler.CommunityChatMentionsAndRepliesNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communitydirectinvite.handler.CommunityDirectInviteNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communityinvitelinkjoin.handler.CommunityInviteLinkJoinNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communityleveldirectinvite.handler.CommunityLevelDirectInviteNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communityreactions.handler.CommunityReactionsNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communityrecallnotification.handler.CommunityRecallNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communityrequesttojoin.handler.JoinRequestAddedNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.communitytrending.handler.CommunityTrendingNotificationHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.notify.defaulthandler.handler.CommunityDefaultHandlerImplementation;
import com.facebook.messaging.deepsleepmode.plugins.notify.handler.MessengerDeepSleepModeNotificationHandlerImplementation;
import com.facebook.messaging.encryptedbackups.networkverification.notification.plugins.handler.EbNetworkVerificationRestoreNotificationHandlerImplementation;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.notification.plugins.handler.EbOneTimeCodeNotificationHandler;
import com.facebook.messaging.encryptedbackups.pinreset.notification.plugins.handler.EbPinResetNotificationHandlerImplementation;
import com.facebook.messaging.encryptedbackups.web2mobile.notification.plugins.reset.handler.Web2MobileResetNotificationHandlerImplementation;
import com.facebook.messaging.events.plugins.reminder.notificationhandler.EventReminderNotificationHandler;
import com.facebook.messaging.familycenter.plugins.notify.handler.FamilyCenterNotificationHandlerImplementation;
import com.facebook.messaging.friending.plugins.friendinstall.notificationhandler.FriendInstallNotificationHandlerImplementation;
import com.facebook.messaging.friending.plugins.notify.handler.FriendRequestNotificationHandlerImplementation;
import com.facebook.messaging.groups.plugins.joinrequest.notificationhandler.JoinRequestNotificationHandlerImplementation;
import com.facebook.messaging.integrity.supportinbox.plugins.notify.handler.SupportInboxNotificationHandlerImpl;
import com.facebook.messaging.invites.plugins.notify.handler.MessengerContactInviteNotificationHandlerImplementation;
import com.facebook.messaging.marketingmessages.plugins.handler.MarketingMessagesUnreadOptinReminderHandlerImplementation;
import com.facebook.messaging.memories.plugins.notify.handler.MessengerMemoriesNotificationHandlerImplementation;
import com.facebook.messaging.montage.notify.plugins.addyours.handler.MessengerStoriesAddYoursNotificationHandlerImplementation;
import com.facebook.messaging.montage.notify.plugins.montagemessage.handler.MontageMessageNotificationHandlerImplementation;
import com.facebook.messaging.montage.notify.plugins.storyseen.handler.StorySeenNotificationHandlerImplementation;
import com.facebook.messaging.montage.notify.plugins.storyuploadfailed.handler.MessengerStoriesFailedToUploadNotificationHandlerImplementation;
import com.facebook.messaging.nativepagereply.notification.plugins.pageadminincomingcall.notificationhandler.PageAdminIncomingCallNotificationHandlerImpl;
import com.facebook.messaging.notify.backgroundaccount.plugins.notify.handler.BackgroundAccountNotificationHandlerImplementation;
import com.facebook.messaging.notify.backgroundaccount.plugins.replyreminder.notificationhandler.BackgroundAccountReplyReminderNotificationHandlerImpl;
import com.facebook.messaging.notify.plugins.failedtosend.handler.FailedToSendNotificationHandlerImplementation;
import com.facebook.messaging.notify.plugins.handler.messagereminder.MessengerMessageReminderHandlerImplementation;
import com.facebook.messaging.notify.plugins.multipleaccountsnewmessages.handler.MultipleAccountsNewMessagesNotificationHandlerImplementation;
import com.facebook.messaging.notify.plugins.notifications.internalnotif.handler.InternalNotificationHandlerImplementation;
import com.facebook.messaging.notify.plugins.notifications.loggedout.handler.LoggedOutNotificationHandlerImplementation;
import com.facebook.messaging.notify.plugins.notifications.newmessage.handler.NewMessageNotificationHandler;
import com.facebook.messaging.notify.plugins.notifications.richresponse.handler.RichResponseNotificationHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.stalenotif.handler.StaleNotificationHandlerImplementation;
import com.facebook.messaging.notify.plugins.notifications.unwatchedreplyreminder.handler.UnwatchedReplyReminderNotificationHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.uri.handler.UriNotificationHandlerImplementation;
import com.facebook.messaging.notify.plugins.preregpush.handler.PreRegPushNotificationHandlerImplementation;
import com.facebook.messaging.notify.plugins.switchtofbaccount.handler.SwitchToFbAccountNotificationHandlerImplementation;
import com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.handler.ReadReplyReminderHandlerImplementation;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.handler.ReplyReminderDigestNotificationHandlerImplementation;
import com.facebook.messaging.pagereply.plugins.pagemessage.notificationhandler.PageMessageNotificationHandlerImplementation;
import com.facebook.messaging.payments.plugins.p2p.notificationhandler.PaymentNotificationHandlerImplementation;
import com.facebook.messaging.payments.vas.referral.notifhandler.plugins.referralexpiration.handler.ReferralExpirationNotifHandler;
import com.facebook.messaging.profilepicture.plugins.notificationhandler.failedtoset.FailedToSetProfilePictureNotificationHandler;
import com.facebook.messaging.publicchats.plugins.newchannel.notificationhandler.NewChannelNotificationHandlerImplementation;
import com.facebook.messaging.publicchats.plugins.notify.channeldefault.ChannelDefaultNotificationHandlerImplementation;
import com.facebook.messaging.publicchats.plugins.notify.directinvite.DirectInviteNotificationHandlerImplementation;
import com.facebook.messaging.quicksnap.notify.plugins.quicksnapreaction.notificationhandler.MsgrQuicksnapReactionNotificationHandlerImpl;
import com.facebook.messaging.quicksnap.notify.plugins.quicksnapsent.notificationhandler.MsgrQuicksnapSentNotificationHandlerImpl;
import com.facebook.messaging.reactions.plugins.reactions.notificationhandler.MessageReactionNotificationHandlerImplementation;
import com.facebook.messaging.rtc.bic.plugins.bicconsentrequest.notificationhandler.BicConsentRequestNotificationHandlerImpl;
import com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate.GroupCallUpdateNotificationHandler;
import com.facebook.messaging.rtc.plugins.crossprofile.notificationhandler.CrossProfileCallNotificationHandlerImplementation;
import com.facebook.messaging.rtc.plugins.missedcall.notificationhandler.MissedCallNotificationHandlerImplementation;
import com.facebook.messaging.rtc.plugins.tryareffect.notificationhandler.TryArEffectNotificationHandlerImpl;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumaddition.handler.SharedAlbumAdditionNotificationHandlerImplementation;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumcreation.handler.SharedAlbumCreationNotificationHandlerImplementation;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumdeletion.handler.SharedAlbumDeletionNotificationHandlerImplementation;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumreaction.handler.SharedAlbumReactionNotificationHandlerImplementation;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumremoval.handler.SharedAlbumRemovalNotificationHandlerImplementation;
import com.facebook.messaging.tincan.plugins.devicechanged.notificationhandler.TincanDevicesChangedNotificationHandlerImplementation;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.plugins.notify.newmessage.MessengerGenericTincanMessageHandlerImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.notify.handler.MessageRequestNotificationHandlerImplementation;
import com.facebook.presence.note.plugins.notesnotif.notificationhandler.NotesNotificationHandlerImplementation;
import com.facebook.presence.note.plugins.notify.mention.MessengerNoteMentionNotificationHandlerImplementation;
import com.facebook.presence.note.plugins.notify.reaction.MessengerNoteReactionNotificationHandlerImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.78j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1517978j {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public PushToSessionNotificationHandler A03;
    public C0108xa44eead3 A04;
    public C0109x15b76a09 A05;
    public C0110xe8385134 A06;
    public C0112x5ae63516 A07;
    public C0114xfedca9ef A08;
    public MessengerAFSStandardUnlinkingNotificationHandlerImplementation A09;
    public C0116xdabf6127 A0A;
    public C0118x663ae3f1 A0B;
    public C0120xaa8f8078 A0C;
    public C0121x6e41070f A0D;
    public PageIncomingCallNotificationHandlerImpl A0E;
    public CommunityChannelCreationNotificationHandlerImplementation A0F;
    public CommunityChatNotificationHandlerImplementation A0G;
    public CommunityChatMentionsAndRepliesNotificationHandlerImplementation A0H;
    public CommunityDirectInviteNotificationHandlerImplementation A0I;
    public CommunityInviteLinkJoinNotificationHandlerImplementation A0J;
    public CommunityLevelDirectInviteNotificationHandlerImplementation A0K;
    public CommunityReactionsNotificationHandlerImplementation A0L;
    public CommunityRecallNotificationHandlerImplementation A0M;
    public JoinRequestAddedNotificationHandlerImplementation A0N;
    public CommunityTrendingNotificationHandlerImplementation A0O;
    public CommunityDefaultHandlerImplementation A0P;
    public MessengerDeepSleepModeNotificationHandlerImplementation A0Q;
    public EbNetworkVerificationRestoreNotificationHandlerImplementation A0R;
    public EbOneTimeCodeNotificationHandler A0S;
    public EbPinResetNotificationHandlerImplementation A0T;
    public Web2MobileResetNotificationHandlerImplementation A0U;
    public EventReminderNotificationHandler A0V;
    public FamilyCenterNotificationHandlerImplementation A0W;
    public FriendInstallNotificationHandlerImplementation A0X;
    public FriendRequestNotificationHandlerImplementation A0Y;
    public JoinRequestNotificationHandlerImplementation A0Z;
    public SupportInboxNotificationHandlerImpl A0a;
    public MessengerContactInviteNotificationHandlerImplementation A0b;
    public MarketingMessagesUnreadOptinReminderHandlerImplementation A0c;
    public MessengerMemoriesNotificationHandlerImplementation A0d;
    public MessengerStoriesAddYoursNotificationHandlerImplementation A0e;
    public MontageMessageNotificationHandlerImplementation A0f;
    public StorySeenNotificationHandlerImplementation A0g;
    public MessengerStoriesFailedToUploadNotificationHandlerImplementation A0h;
    public PageAdminIncomingCallNotificationHandlerImpl A0i;
    public BackgroundAccountNotificationHandlerImplementation A0j;
    public BackgroundAccountReplyReminderNotificationHandlerImpl A0k;
    public FailedToSendNotificationHandlerImplementation A0l;
    public MessengerMessageReminderHandlerImplementation A0m;
    public MultipleAccountsNewMessagesNotificationHandlerImplementation A0n;
    public InternalNotificationHandlerImplementation A0o;
    public LoggedOutNotificationHandlerImplementation A0p;
    public NewMessageNotificationHandler A0q;
    public RichResponseNotificationHandlerImpl A0r;
    public StaleNotificationHandlerImplementation A0s;
    public UnwatchedReplyReminderNotificationHandlerImpl A0t;
    public UriNotificationHandlerImplementation A0u;
    public PreRegPushNotificationHandlerImplementation A0v;
    public SwitchToFbAccountNotificationHandlerImplementation A0w;
    public ReadReplyReminderHandlerImplementation A0x;
    public ReplyReminderDigestNotificationHandlerImplementation A0y;
    public PageMessageNotificationHandlerImplementation A0z;
    public PaymentNotificationHandlerImplementation A10;
    public ReferralExpirationNotifHandler A11;
    public C1YE A12;
    public FailedToSetProfilePictureNotificationHandler A13;
    public NewChannelNotificationHandlerImplementation A14;
    public ChannelDefaultNotificationHandlerImplementation A15;
    public DirectInviteNotificationHandlerImplementation A16;
    public MsgrQuicksnapReactionNotificationHandlerImpl A17;
    public MsgrQuicksnapSentNotificationHandlerImpl A18;
    public MessageReactionNotificationHandlerImplementation A19;
    public BicConsentRequestNotificationHandlerImpl A1A;
    public GroupCallUpdateNotificationHandler A1B;
    public CrossProfileCallNotificationHandlerImplementation A1C;
    public MissedCallNotificationHandlerImplementation A1D;
    public TryArEffectNotificationHandlerImpl A1E;
    public SharedAlbumAdditionNotificationHandlerImplementation A1F;
    public SharedAlbumCreationNotificationHandlerImplementation A1G;
    public SharedAlbumDeletionNotificationHandlerImplementation A1H;
    public SharedAlbumReactionNotificationHandlerImplementation A1I;
    public SharedAlbumRemovalNotificationHandlerImplementation A1J;
    public TincanDevicesChangedNotificationHandlerImplementation A1K;
    public MessengerGenericTincanMessageHandlerImplementation A1L;
    public MessageRequestNotificationHandlerImplementation A1M;
    public NotesNotificationHandlerImplementation A1N;
    public MessengerNoteMentionNotificationHandlerImplementation A1O;
    public MessengerNoteReactionNotificationHandlerImplementation A1P;
    public Object A1Q;
    public Object A1R;
    public Object A1S;
    public Object A1T;
    public Object A1U;
    public Object A1V;
    public Object A1W;
    public Object A1X;
    public Object A1Y;
    public Object A1Z;
    public Object A1a;
    public Object A1b;
    public Object A1c;
    public Object A1d;
    public Object A1e;
    public Object A1f;
    public Object A1g;
    public Object A1h;
    public Object A1i;
    public Object A1j;
    public Object A1k;
    public Object A1l;
    public Object A1m;
    public Object A1n;
    public Object A1o;
    public Object A1p;
    public Object A1q;
    public Object A1r;
    public Object A1s;
    public Object A1t;
    public Object A1u;
    public Object A1v;
    public Object A1w;
    public Object A1x;
    public Object A1y;
    public Object A1z;
    public Object A20;
    public Object A21;
    public Object A22;
    public Object A23;
    public Object A24;
    public Object A25;
    public Object A26;
    public Object A27;
    public Object A28;
    public Object A29;
    public Object A2A;
    public Object A2B;
    public Object A2C;
    public Object A2D;
    public Object A2E;
    public Object A2F;
    public Object A2G;
    public Object A2H;
    public Object A2I;
    public Object A2J;
    public Object A2K;
    public Object A2L;
    public Object A2M;
    public Object A2N;
    public Object A2O;
    public Object A2P;
    public Object A2Q;
    public Object A2R;
    public Object A2S;
    public Object A2T;
    public Object A2U;
    public Object A2V;
    public Object A2W;
    public Object A2X;
    public Object A2Y;
    public Object A2Z;
    public Object A2a;
    public Object A2b;
    public Object A2c;
    public Object A2d;
    public Object A2e;
    public Object A2f;
    public Object A2g;
    public Object A2h;
    public Object A2i;
    public Object A2j;
    public Object A2k;
    public Object A2l;
    public Object A2m;

    public static C1YE A00(C1517978j c1517978j, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        return c1517978j.A12;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0086 A[Catch: Exception -> 0x008b, all -> 0x0091, TryCatch #1 {Exception -> 0x008b, blocks: (B:5:0x0014, B:7:0x0018, B:9:0x001e, B:17:0x0038, B:19:0x0053, B:21:0x0081, B:23:0x0088, B:22:0x0086, B:10:0x0023, B:12:0x0029, B:14:0x002d, B:15:0x0032), top: B:35:0x0014, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C1517978j c1517978j) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c1517978j.A2m == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1517978j.A12;
            c1ye.A02("messaging.notify.notifications.newmessage.handler.NewMessageNotificationHandler");
            try {
                try {
                    C4H2 c4h2 = c1517978j.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.notifications.newmessage.NotifyNotificationsNewmessageKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156817Wp.A00 != i || (bool = AbstractC156817Wp.A01) == null) ? AbstractC156817Wp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c1517978j.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(68932);
                        if (C18N.A1X(C1CO.A03(), 72340958800386242L)) {
                            NewMessageNotificationHandler newMessageNotificationHandler = new NewMessageNotificationHandler();
                            newMessageNotificationHandler.A00 = fbUserSession;
                            newMessageNotificationHandler.A04 = C273518x.A00(32937);
                            newMessageNotificationHandler.A03 = C273318u.A00(100469);
                            newMessageNotificationHandler.A02 = C273518x.A00(100476);
                            newMessageNotificationHandler.A01 = C273518x.A00(49246);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A0q = newMessageNotificationHandler;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c1517978j.A2m = obj;
                    }
                } catch (Exception e) {
                    c1517978j.A2m = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1517978j.A2m != C1Y5.A03;
    }
}
