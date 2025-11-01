package p000X;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.PowerManager;
import android.service.notification.StatusBarNotification;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.LruCache;
import android.view.View;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat$BigPictureStyle;
import androidx.core.app.NotificationCompat$BigTextStyle;
import androidx.core.app.NotificationCompat$MessagingStyle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fury.context.ReqContext;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.accountrecovery.notifications.PushToSessionNotification;
import com.facebook.messaging.accountrecovery.plugins.pushtosession.pushtosessionhandler.PushToSessionNotificationHandler;
import com.facebook.messaging.afs.notify.MessengerAFSCancelationIncompleteNotification;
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
import com.facebook.messaging.aibot.notify.MessengerRichResponseNotification;
import com.facebook.messaging.business.bizrtc.model.PageIncomingCallNotification;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.business.bizrtc.notification.plugins.pageincomingcall.notificationhandler.PageIncomingCallNotificationHandlerImpl;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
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
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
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
import com.facebook.messaging.deepsleepmode.MessengerDeepSleepModeNotification;
import com.facebook.messaging.deepsleepmode.plugins.notify.handler.MessengerDeepSleepModeNotificationHandlerImplementation;
import com.facebook.messaging.encryptedbackups.networkverification.notification.plugins.handler.EbNetworkVerificationRestoreNotificationHandlerImplementation;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.notification.plugins.handler.EbOneTimeCodeNotificationHandler;
import com.facebook.messaging.encryptedbackups.pinreset.notification.plugins.handler.EbPinResetNotificationHandlerImplementation;
import com.facebook.messaging.encryptedbackups.web2mobile.notification.plugins.reset.handler.Web2MobileResetNotificationHandlerImplementation;
import com.facebook.messaging.events.notifications.EventReminderNotification;
import com.facebook.messaging.events.plugins.reminder.notificationhandler.EventReminderNotificationHandler;
import com.facebook.messaging.familycenter.notifs.notifications.FamilyCenterNotification;
import com.facebook.messaging.familycenter.plugins.notify.handler.FamilyCenterNotificationHandlerImplementation;
import com.facebook.messaging.friending.notifications.FriendRequestNotification;
import com.facebook.messaging.friending.plugins.friendinstall.notificationhandler.FriendInstallNotificationHandlerImplementation;
import com.facebook.messaging.friending.plugins.notify.handler.FriendRequestNotificationHandlerImplementation;
import com.facebook.messaging.groups.plugins.joinrequest.notificationhandler.JoinRequestNotificationHandlerImplementation;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.integrity.supportinbox.plugins.notify.handler.SupportInboxNotificationHandlerImpl;
import com.facebook.messaging.invites.notifications.MessengerContactInviteNotification;
import com.facebook.messaging.invites.plugins.notify.handler.MessengerContactInviteNotificationHandlerImplementation;
import com.facebook.messaging.invites.settingsurface.InviteFriendSettingActivity;
import com.facebook.messaging.marketingmessages.MarketingMessagesUnreadOptinReminderNotification;
import com.facebook.messaging.marketingmessages.plugins.handler.MarketingMessagesUnreadOptinReminderHandlerImplementation;
import com.facebook.messaging.memories.notifications.MessengerMemoriesNotification;
import com.facebook.messaging.memories.plugins.notify.handler.MessengerMemoriesNotificationHandlerImplementation;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.marketplace.MarketplaceTabPlatformMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.notify.MessengerStoriesFailedToUploadNotification;
import com.facebook.messaging.montage.notify.MessengerStoriesNotification;
import com.facebook.messaging.montage.notify.plugins.addyours.handler.MessengerStoriesAddYoursNotificationHandlerImplementation;
import com.facebook.messaging.montage.notify.plugins.montagemessage.handler.MontageMessageNotificationHandlerImplementation;
import com.facebook.messaging.montage.notify.plugins.storyseen.handler.StorySeenNotificationHandlerImplementation;
import com.facebook.messaging.montage.notify.plugins.storyuploadfailed.handler.MessengerStoriesFailedToUploadNotificationHandlerImplementation;
import com.facebook.messaging.nativepagereply.notification.plugins.pageadminincomingcall.notificationhandler.PageAdminIncomingCallNotificationHandlerImpl;
import com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.disclosure.AggregatedReminderNotifQuickPromotionBanner;
import com.facebook.messaging.notify.BICConsentRequestNotification;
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
import com.facebook.messaging.notify.MessengerFbPayReferralExpirationNotification;
import com.facebook.messaging.notify.MessengerMessageReminderNotification;
import com.facebook.messaging.notify.MessengerSupportInboxNotification;
import com.facebook.messaging.notify.MontageMessageNotification;
import com.facebook.messaging.notify.MultipleAccountsNewMessagesNotification;
import com.facebook.messaging.notify.NotesNotification;
import com.facebook.messaging.notify.PageAdminIncomingCallNotification;
import com.facebook.messaging.notify.PageMessageAggregatedReminderNotification;
import com.facebook.messaging.notify.PaymentNotification;
import com.facebook.messaging.notify.SimpleMessageNotification;
import com.facebook.messaging.notify.SparkArTestEffectInCallNotification;
import com.facebook.messaging.notify.StaleNotification;
import com.facebook.messaging.notify.UriNotification;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountNotification;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountReplyReminderNotification;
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
import com.facebook.messaging.notify.replyreminder.model.MessengerE2EEUnopenedXmaReminderNotification;
import com.facebook.messaging.notify.replyreminder.model.ReadReplyReminderNotification;
import com.facebook.messaging.notify.replyreminder.model.ReplyReminderDigestNotification;
import com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.handler.ReadReplyReminderHandlerImplementation;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.handler.ReplyReminderDigestNotificationHandlerImplementation;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.pagereply.plugins.pagemessage.notificationhandler.PageMessageNotificationHandlerImplementation;
import com.facebook.messaging.payments.plugins.p2p.notificationhandler.PaymentNotificationHandlerImplementation;
import com.facebook.messaging.payments.vas.referral.notifhandler.plugins.referralexpiration.handler.ReferralExpirationNotifHandler;
import com.facebook.messaging.profilepicture.notifications.FailedToSetProfilePictureNotification;
import com.facebook.messaging.profilepicture.plugins.notificationhandler.failedtoset.FailedToSetProfilePictureNotificationHandler;
import com.facebook.messaging.publicchats.notify.MessengerChannelsDefaultNotification;
import com.facebook.messaging.publicchats.notify.MessengerChannelsDirectInviteNotification;
import com.facebook.messaging.publicchats.notify.MessengerChannelsNewChannelNotification;
import com.facebook.messaging.publicchats.plugins.newchannel.notificationhandler.NewChannelNotificationHandlerImplementation;
import com.facebook.messaging.publicchats.plugins.notify.channeldefault.ChannelDefaultNotificationHandlerImplementation;
import com.facebook.messaging.publicchats.plugins.notify.directinvite.DirectInviteNotificationHandlerImplementation;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.quicksnap.notify.MsgrQuicksnapNotification;
import com.facebook.messaging.quicksnap.notify.MsgrQuicksnapReactionNotification;
import com.facebook.messaging.quicksnap.notify.plugins.quicksnapreaction.notificationhandler.MsgrQuicksnapReactionNotificationHandlerImpl;
import com.facebook.messaging.quicksnap.notify.plugins.quicksnapsent.notificationhandler.MsgrQuicksnapSentNotificationHandlerImpl;
import com.facebook.messaging.reactions.plugins.reactions.notificationhandler.MessageReactionNotificationHandlerImplementation;
import com.facebook.messaging.rooms.logging.model.RoomSuggestionLogData;
import com.facebook.messaging.rtc.bic.plugins.bicconsentrequest.notificationhandler.BicConsentRequestNotificationHandlerImpl;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.messaging.rtc.groupcall.notify.GroupCallUpdateNotification;
import com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate.GroupCallUpdateNotificationHandler;
import com.facebook.messaging.rtc.plugins.crossprofile.notificationhandler.CrossProfileCallNotificationHandlerImplementation;
import com.facebook.messaging.rtc.plugins.missedcall.notificationhandler.MissedCallNotificationHandlerImplementation;
import com.facebook.messaging.rtc.plugins.tryareffect.notificationhandler.TryArEffectNotificationHandlerImpl;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumAdditionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumCreationNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumDeletionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumReactionNotification;
import com.facebook.messaging.sharedalbum.notifications.MessengerSharedAlbumRemovalNotification;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumaddition.handler.SharedAlbumAdditionNotificationHandlerImplementation;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumcreation.handler.SharedAlbumCreationNotificationHandlerImplementation;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumdeletion.handler.SharedAlbumDeletionNotificationHandlerImplementation;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumreaction.handler.SharedAlbumReactionNotificationHandlerImplementation;
import com.facebook.messaging.sharedalbum.plugins.notify.sharedalbumremoval.handler.SharedAlbumRemovalNotificationHandlerImplementation;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.tincan.plugins.devicechanged.notificationhandler.TincanDevicesChangedNotificationHandlerImplementation;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify.MessengerGenericTincanMessage;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.plugins.notify.newmessage.MessengerGenericTincanMessageHandlerImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.notify.handler.MessageRequestNotificationHandlerImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.factory.MobileConfigValueSource;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.notify.LoggedOutNotification;
import com.facebook.orca.notify.SwitchToFbAccountNotification;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.note.notify.MessengerNoteMentionNotification;
import com.facebook.presence.note.notify.MessengerNoteReactionNotification;
import com.facebook.presence.note.plugins.notesnotif.notificationhandler.NotesNotificationHandlerImplementation;
import com.facebook.presence.note.plugins.notify.mention.MessengerNoteMentionNotificationHandlerImplementation;
import com.facebook.presence.note.plugins.notify.reaction.MessengerNoteReactionNotificationHandlerImplementation;
import com.facebook.push.constants.PushProperty;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.52k */
/* loaded from: classes4.dex */
public final class C1073352k extends AbstractC30200ECt {
    public static final C1073652n A0z = new C1073652n((C1073452l) C1Y5.A00("com_facebook_messaging_notify_plugins_interfaces_sound_MessageNotificationSoundInterfaceSpec", "All", new Object[0]));
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final C0M4 A0K;
    public final C0M4 A0M;
    public final C0M4 A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public final C0M4 A0Q;
    public final C0M4 A0R;
    public final C0M4 A0S;
    public final C0M4 A0T;
    public final C0M4 A0V;
    public final C0M4 A0W;
    public final C0M4 A0X;
    public final C0M4 A0Y;
    public final C0M4 A0Z;
    public final C0M4 A0a;
    public final C0M4 A0b;
    public final C0M4 A0c;
    public final C0M4 A0d;
    public final C0M4 A0e;
    public final C0M4 A0f;
    public final C1ZI A0g;
    public final Context A0h;
    public final C02P A0i;
    public final C0M4 A0j;
    public final C0M4 A0k;
    public final C0M4 A0l;
    public final C0M4 A0m;
    public final C0M4 A0n;
    public final C0M4 A0p;
    public final C0M4 A0q;
    public final C0M4 A0r;
    public final C0M4 A0s;
    public final C0M4 A0t;
    public final C0M4 A0u;
    public final C0M4 A0w;
    public final C0M4 A0x;
    public final C0M4 A0y;
    public final Context A00 = FbInjector.A00();
    public final C0M4 A0U = new C271918d(FbInjector.A00(), 67054);
    public final C0M4 A0o = new C271918d(16562);
    public final C0M4 A0v = new C271918d(FbInjector.A00(), 67057);
    public final C0M4 A0L = new C271818c(81983);
    public final C0M4 A0J = new C271818c(49731);
    public final C0M4 A0G = new C271818c(98402);
    public final C0M4 A06 = new C271918d(98384);
    public final C0M4 A09 = new C271818c(65663);
    public final C0M4 A01 = new C271818c(67365);

    public C1073352k() {
        Context contextA00 = FbInjector.A00();
        this.A0h = contextA00;
        this.A0B = new C27801Bb(contextA00, 131201);
        this.A0b = new C27801Bb(contextA00, 131204);
        this.A0w = new C271818c(32872);
        this.A0i = (C02P) C272118f.A01(131141);
        this.A0d = new C271818c(100500);
        this.A0N = new C271818c(32937);
        this.A03 = new C27801Bb(contextA00, 131211);
        this.A0x = new C271818c(49159);
        this.A0R = new C271918d(100571);
        this.A0A = new C271818c(101358);
        this.A08 = new C271818c(65727);
        this.A0O = new C271818c(100514);
        this.A0M = new C271918d(100469);
        this.A0Z = new C271818c(131194);
        this.A0t = new C271918d(FbInjector.A00(), 98807);
        this.A0a = new C271918d(FbInjector.A00(), 32958);
        this.A0P = C273518x.A00(131091);
        this.A0V = new C271818c(68117);
        this.A0I = new C271918d(FbInjector.A00(), 67056);
        this.A0K = new C271918d(FbInjector.A00(), 100516);
        this.A0F = new C271818c(82986);
        this.A0y = new C271818c(32876);
        this.A0m = new C271818c(16661);
        this.A0T = new C271818c(66069);
        this.A0c = new C271818c(65718);
        this.A04 = new C271918d(FbInjector.A00(), 67037);
        this.A0k = new C271918d(FbInjector.A00(), 98383);
        this.A0j = new C271918d(100495);
        this.A05 = new C271818c(69035);
        this.A0f = new C271818c(100190);
        this.A02 = new C271818c(65725);
        this.A0C = new C271918d(66265);
        this.A0S = new C271818c(68774);
        this.A0s = new C271818c(68775);
        this.A0H = new C271918d(FbInjector.A00(), 82161);
        this.A0q = new C271918d(FbInjector.A00(), 82151);
        this.A0e = new C271818c(100498);
        this.A0n = new C271818c(68931);
        this.A0u = new C271818c(66068);
        this.A0r = new C271918d(100520);
        this.A0W = new C27801Bb(contextA00, 131210);
        this.A0Y = new C271818c(81927);
        this.A0p = new C271918d(82985);
        this.A0D = new C271818c(100476);
        this.A0l = new C271918d(82441);
        this.A07 = new C271918d(100496);
        this.A0E = new C271818c(16587);
        this.A0X = new C271818c(68118);
        this.A0Q = new C271918d(100098);
        this.A0g = ((C1ZH) C272118f.A01(16645)).A00("notification_instance");
    }

    private Activity A00() {
        Activity activityA0D = AbstractC93734aB.A0O(this.A02).A0D();
        if (activityA0D == null) {
            return null;
        }
        while (activityA0D.isChild()) {
            activityA0D = activityA0D.getParent();
            if (activityA0D == null) {
                return activityA0D;
            }
        }
        return activityA0D;
    }

    private Notification A01(C1518078k c1518078k) {
        C1ZI c1zi;
        StringBuilder sbA0k;
        String str;
        Notification notificationA06 = null;
        try {
            notificationA06 = c1518078k.A06();
            return notificationA06;
        } catch (IllegalStateException e) {
            e = e;
            c1zi = this.A0g;
            sbA0k = AnonymousClass001.A0k();
            str = "Failed to build Notification object due to IllegalStateException -- ";
            sbA0k.append(str);
            c1zi.Bet("notif_processing", AnonymousClass001.A0e(e.getMessage(), sbA0k));
            return notificationA06;
        } catch (NullPointerException e2) {
            e = e2;
            c1zi = this.A0g;
            sbA0k = AnonymousClass001.A0k();
            str = "Failed to build Notification object due to NullPointerException -- ";
            sbA0k.append(str);
            c1zi.Bet("notif_processing", AnonymousClass001.A0e(e.getMessage(), sbA0k));
            return notificationA06;
        }
    }

    public static PendingIntent A02(Intent intent, C273418w c273418w, MessagingNotification messagingNotification, int i) {
        return ((C126775xz) c273418w.A00.get()).A06(intent, messagingNotification, C0RG.A00, i);
    }

    public static PendingIntent A03(Intent intent, C273418w c273418w, MessagingNotification messagingNotification, int i) {
        return ((C126775xz) c273418w.A00.get()).A05(intent, messagingNotification, i);
    }

    public static PendingIntent A04(C273418w c273418w, MessagingNotification messagingNotification, String str, int i) {
        return ((C126775xz) c273418w.A00.get()).A0D(messagingNotification, str, i);
    }

    public static Intent A05() {
        return new Intent().setFlags(67108864).setAction("com.facebook.orca.notify.SECURE_VIEW");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Intent A06(FbUserSession fbUserSession, NewMessageNotification newMessageNotification) {
        boolean zAc7;
        Intent intentA05;
        ThreadKey threadKeyA04;
        ThreadKey threadKeyA042;
        ImmutableMap immutableMap;
        Long l;
        ThreadSummary threadSummary = newMessageNotification.A01;
        long jLongValue = (threadSummary == null || (l = threadSummary.A1V) == null) ? -1L : l.longValue();
        Message message = newMessageNotification.A0I;
        MarketplaceTabPlatformMetadata marketplaceTabPlatformMetadata = (message == null || (immutableMap = message.A1D) == null) ? null : (MarketplaceTabPlatformMetadata) AbstractC126755xw.A01(EnumC113895Vy.A07, immutableMap);
        C28051Cd c28051Cd = C1DM.A2A;
        C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, "bool_value_key");
        C28051Cd c28051CdA0S2 = C18N.A0S(c28051Cd, "update_version_key");
        int iA00 = ((C1LI) this.A0o.get()).A00();
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A09);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (c28051CdA0S == null || c28051CdA0S2 == null) {
            zAc7 = false;
        } else {
            zAc7 = fbSharedPreferencesA0Q.Ac7(c28051CdA0S, false);
            int iAtr = fbSharedPreferencesA0Q.Atr(c28051CdA0S2, -1);
            if (!fbSharedPreferencesA0Q.BRj(c28051CdA0S) || !fbSharedPreferencesA0Q.BRj(c28051CdA0S2) || iA00 != iAtr) {
                C1DO c1doA02 = AbstractC62132rj.A02();
                c1doA02.A06 = true;
                zAc7 = C18N.A1V(c1doA02, interfaceC90164IoA08, 36312294925406933L);
                MobileConfigValueSource mobileConfigValueSource = c1doA02.A04.A00;
                if (mobileConfigValueSource == MobileConfigValueSource.SERVER || mobileConfigValueSource == MobileConfigValueSource.OVERRIDE) {
                    C48c c48cEdit = fbSharedPreferencesA0Q.edit();
                    c48cEdit.putBoolean(c28051CdA0S, zAc7);
                    c48cEdit.Ck8(c28051CdA0S2, iA00);
                    c48cEdit.commit();
                }
            }
        }
        boolean z = newMessageNotification.A0C || (zAc7 && !C18N.A1X(C18N.A0N(this.A0P), 2342155304139035348L));
        boolean zA00 = ((C872844f) this.A07.get()).A00(fbUserSession, newMessageNotification);
        if (!zA00) {
            if (marketplaceTabPlatformMetadata == null || !marketplaceTabPlatformMetadata.A00 || (threadKeyA042 = newMessageNotification.A04()) == null) {
                if (z || (message != null && message.A1B.containsKey("should_land_in_thread_list"))) {
                    this.A0G.get();
                    intentA05 = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H("fb-messenger://threads"));
                } else if (jLongValue <= 0 || (threadKeyA04 = newMessageNotification.A04()) == null || !threadKeyA04.A14()) {
                    intentA05 = ((C122035or) this.A0G.get()).A05(newMessageNotification.A04(), EnumC28021Bz.A1o);
                } else {
                    this.A0G.get();
                    EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1o;
                    intentA05 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
                    AbstractC93734aB.A1H(intentA05, StringFormatUtil.formatStrLocaleSafe("fb-messenger://ai_group_activity/%s", Long.valueOf(jLongValue)));
                    intentA05.putExtra("extra_thread_view_source", enumC28021Bz);
                }
                intentA05.setFlags(67108864);
                A0R(intentA05);
                intentA05.putExtra("trigger", "notification");
                if (C2TH.A06(threadSummary)) {
                    intentA05.putExtra("thread_type", GEN.A01(C0RG.A0C));
                }
            } else {
                if (!z) {
                    intentA05 = AnonymousClass001.A08("android.intent.action.VIEW");
                    this.A0G.get();
                    AbstractC93734aB.A1H(intentA05, StringFormatUtil.formatStrLocaleSafe(C33651cP.A0V, Uri.encode(Long.toString(threadKeyA042.A04)), "notification"));
                    if (((C40351pV) this.A0V.get()).A04()) {
                        intentA05.setPackage("com.facebook.katana");
                        intentA05.addCategory("android.intent.category.DEFAULT");
                    }
                }
                intentA05.setFlags(67108864);
                A0R(intentA05);
                intentA05.putExtra("trigger", "notification");
                if (C2TH.A06(threadSummary)) {
                }
            }
            return intentA05;
        }
        intentA05 = ((PackageManager) this.A0Z.get()).getLaunchIntentForPackage(this.A00.getPackageName());
        if (intentA05 != null) {
            if (!zA00) {
                intentA05.setFlags(67108864);
            }
            A0R(intentA05);
            intentA05.putExtra("trigger", "notification");
            if (C2TH.A06(threadSummary)) {
            }
        }
        return intentA05;
    }

    public static Intent A07(String str) {
        LruCache lruCache = C0C4.A00;
        Uri uri = Uri.parse(str);
        C24750yX.A0C(uri);
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(67108864);
        intent.putExtra("from_notification", true);
        intent.putExtra("trigger", "notification");
        return intent;
    }

    public static FbUserSession A08() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static FbUserSession A09(C1517978j c1517978j, Object obj, int i, int i2) {
        FbUserSession fbUserSession = c1517978j.A01;
        C24750yX.A0G(obj, i);
        C24750yX.A0G(fbUserSession, i2);
        return fbUserSession;
    }

    public static C273418w A0A(Context context) {
        return C273318u.A01(context, 67056);
    }

    public static C273418w A0B(Context context) {
        return C273318u.A01(context, 100516);
    }

    public static C110905Ic A0C(C1073352k c1073352k) {
        return (C110905Ic) c1073352k.A0Y.get();
    }

    public static C100474md A0D(C273418w c273418w) {
        return (C100474md) c273418w.A00.get();
    }

    public static AnonymousClass531 A0E(C1073352k c1073352k) {
        return (AnonymousClass531) c1073352k.A0U.get();
    }

    public static MessagingNotification A0F(MessagingNotification messagingNotification, Object obj) {
        C24750yX.A0G(obj, 0);
        return messagingNotification;
    }

    private void A0G(Notification notification, FbUserSession fbUserSession, NewMessageNotification newMessageNotification) {
        String str = newMessageNotification.A0M;
        int i = newMessageNotification.A0H;
        AnonymousClass531.A00(notification, A0E(this), newMessageNotification, str, i);
        if (!newMessageNotification.A0B) {
            ((C5JQ) this.A0O.get()).A03(fbUserSession, newMessageNotification, str, i);
        }
        if (!AbstractC93734aB.A0O(this.A02).A0J()) {
            this.A0f.get();
            if (C82163ra.A00(fbUserSession)) {
                ((C1OF) this.A0E.get()).A0N(false);
            }
        }
        String strA00 = AbstractC126435xG.A00(newMessageNotification);
        PushProperty pushProperty = ((MessagingNotification) newMessageNotification).A03;
        AbstractC93744aC.A1J(this.A0g, "Render notification (End), messageId:", strA00, ", notificationId:", pushProperty != null ? pushProperty.A0C : null);
    }

    public static void A0H(PendingIntent pendingIntent, PendingIntent pendingIntent2, C1518078k c1518078k, C273418w c273418w) {
        c1518078k.A09(((InterfaceC17960lN) c273418w.A00.get()).now());
        c1518078k.A0g = true;
        c1518078k.A0B(pendingIntent);
        c1518078k.A0A(pendingIntent2);
    }

    public static void A0I(PendingIntent pendingIntent, PendingIntent pendingIntent2, C1518078k c1518078k, CharSequence charSequence) {
        c1518078k.A0J(charSequence);
        c1518078k.A0A(pendingIntent);
        c1518078k.A0B(pendingIntent2);
        c1518078k.A03 = 1;
        c1518078k.A0M(true);
    }

    public static void A0J(PendingIntent pendingIntent, PendingIntent pendingIntent2, C1518078k c1518078k, CharSequence charSequence) {
        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
        notificationCompat$BigTextStyle.A0A(charSequence);
        c1518078k.A0I(notificationCompat$BigTextStyle);
        c1518078k.A0A(pendingIntent);
        c1518078k.A0B(pendingIntent2);
        c1518078k.A0M(true);
    }

    public static void A0K(PendingIntent pendingIntent, C1518078k c1518078k, CharSequence charSequence) {
        c1518078k.A0J(charSequence);
        c1518078k.A0A(pendingIntent);
        c1518078k.A03 = 1;
        c1518078k.A0M(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:1050:0x062e A[Catch: Exception -> 0x0fa1, all -> 0x0fa3, TryCatch #20 {Exception -> 0x0fa1, blocks: (B:825:0x00c5, B:827:0x0116, B:830:0x0123, B:832:0x012f, B:835:0x0136, B:829:0x011c, B:869:0x01e5, B:871:0x01f6, B:873:0x0200, B:874:0x0204, B:875:0x020f, B:899:0x02a4, B:907:0x02b6, B:906:0x02b2, B:987:0x044a, B:988:0x0457, B:989:0x045a, B:991:0x046b, B:993:0x0471, B:994:0x0475, B:997:0x0498, B:998:0x04a0, B:1038:0x05b7, B:1040:0x05c2, B:1042:0x05d2, B:1044:0x05e0, B:1046:0x060d, B:1048:0x061c, B:1050:0x062e, B:1051:0x0639, B:1053:0x063f, B:1055:0x0647, B:1060:0x0654, B:1063:0x065b, B:1067:0x066e, B:1068:0x0672, B:1070:0x0678, B:1066:0x0667, B:1084:0x06e6, B:1079:0x06a9, B:1083:0x06da, B:1082:0x06ce, B:1071:0x0685, B:1073:0x0690, B:1085:0x070b, B:1087:0x0717, B:1091:0x0725, B:1093:0x0762, B:1094:0x0771, B:1089:0x0721, B:1075:0x0696, B:1095:0x0774, B:1096:0x078a, B:1143:0x0825, B:1228:0x09b0, B:1232:0x0a01, B:1234:0x0a06, B:1236:0x0a0f, B:1240:0x0a1a, B:1242:0x0a38, B:1244:0x0a50, B:1245:0x0a5a, B:1241:0x0a27, B:1231:0x09fb, B:1293:0x0b23, B:1295:0x0b67, B:1297:0x0b6d, B:1298:0x0b9f, B:1346:0x0c52, B:1348:0x0c67, B:1351:0x0c71, B:1353:0x0c7c, B:1355:0x0c85, B:1363:0x0c99, B:1365:0x0cbf, B:1368:0x0cc9, B:1369:0x0ce1, B:1370:0x0ce5, B:1372:0x0cf8, B:1373:0x0cfc, B:1375:0x0d07, B:1377:0x0d0b, B:1379:0x0d11, B:1395:0x0d4f, B:1401:0x0d63, B:1404:0x0d6b, B:1406:0x0d71, B:1408:0x0e2f, B:1410:0x0e35, B:1412:0x0e3b, B:1413:0x0e66, B:1414:0x0e7d, B:1398:0x0d54, B:1392:0x0d44, B:1394:0x0d48, B:1382:0x0d16, B:1384:0x0d1e, B:1386:0x0d22, B:1387:0x0d31, B:1390:0x0d38, B:1451:0x0f01), top: B:1500:0x0019, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x06a9 A[Catch: Exception -> 0x0fa1, all -> 0x0fa3, TryCatch #20 {Exception -> 0x0fa1, blocks: (B:825:0x00c5, B:827:0x0116, B:830:0x0123, B:832:0x012f, B:835:0x0136, B:829:0x011c, B:869:0x01e5, B:871:0x01f6, B:873:0x0200, B:874:0x0204, B:875:0x020f, B:899:0x02a4, B:907:0x02b6, B:906:0x02b2, B:987:0x044a, B:988:0x0457, B:989:0x045a, B:991:0x046b, B:993:0x0471, B:994:0x0475, B:997:0x0498, B:998:0x04a0, B:1038:0x05b7, B:1040:0x05c2, B:1042:0x05d2, B:1044:0x05e0, B:1046:0x060d, B:1048:0x061c, B:1050:0x062e, B:1051:0x0639, B:1053:0x063f, B:1055:0x0647, B:1060:0x0654, B:1063:0x065b, B:1067:0x066e, B:1068:0x0672, B:1070:0x0678, B:1066:0x0667, B:1084:0x06e6, B:1079:0x06a9, B:1083:0x06da, B:1082:0x06ce, B:1071:0x0685, B:1073:0x0690, B:1085:0x070b, B:1087:0x0717, B:1091:0x0725, B:1093:0x0762, B:1094:0x0771, B:1089:0x0721, B:1075:0x0696, B:1095:0x0774, B:1096:0x078a, B:1143:0x0825, B:1228:0x09b0, B:1232:0x0a01, B:1234:0x0a06, B:1236:0x0a0f, B:1240:0x0a1a, B:1242:0x0a38, B:1244:0x0a50, B:1245:0x0a5a, B:1241:0x0a27, B:1231:0x09fb, B:1293:0x0b23, B:1295:0x0b67, B:1297:0x0b6d, B:1298:0x0b9f, B:1346:0x0c52, B:1348:0x0c67, B:1351:0x0c71, B:1353:0x0c7c, B:1355:0x0c85, B:1363:0x0c99, B:1365:0x0cbf, B:1368:0x0cc9, B:1369:0x0ce1, B:1370:0x0ce5, B:1372:0x0cf8, B:1373:0x0cfc, B:1375:0x0d07, B:1377:0x0d0b, B:1379:0x0d11, B:1395:0x0d4f, B:1401:0x0d63, B:1404:0x0d6b, B:1406:0x0d71, B:1408:0x0e2f, B:1410:0x0e35, B:1412:0x0e3b, B:1413:0x0e66, B:1414:0x0e7d, B:1398:0x0d54, B:1392:0x0d44, B:1394:0x0d48, B:1382:0x0d16, B:1384:0x0d1e, B:1386:0x0d22, B:1387:0x0d31, B:1390:0x0d38, B:1451:0x0f01), top: B:1500:0x0019, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x078a A[Catch: Exception -> 0x0fa1, all -> 0x0fa3, TRY_LEAVE, TryCatch #20 {Exception -> 0x0fa1, blocks: (B:825:0x00c5, B:827:0x0116, B:830:0x0123, B:832:0x012f, B:835:0x0136, B:829:0x011c, B:869:0x01e5, B:871:0x01f6, B:873:0x0200, B:874:0x0204, B:875:0x020f, B:899:0x02a4, B:907:0x02b6, B:906:0x02b2, B:987:0x044a, B:988:0x0457, B:989:0x045a, B:991:0x046b, B:993:0x0471, B:994:0x0475, B:997:0x0498, B:998:0x04a0, B:1038:0x05b7, B:1040:0x05c2, B:1042:0x05d2, B:1044:0x05e0, B:1046:0x060d, B:1048:0x061c, B:1050:0x062e, B:1051:0x0639, B:1053:0x063f, B:1055:0x0647, B:1060:0x0654, B:1063:0x065b, B:1067:0x066e, B:1068:0x0672, B:1070:0x0678, B:1066:0x0667, B:1084:0x06e6, B:1079:0x06a9, B:1083:0x06da, B:1082:0x06ce, B:1071:0x0685, B:1073:0x0690, B:1085:0x070b, B:1087:0x0717, B:1091:0x0725, B:1093:0x0762, B:1094:0x0771, B:1089:0x0721, B:1075:0x0696, B:1095:0x0774, B:1096:0x078a, B:1143:0x0825, B:1228:0x09b0, B:1232:0x0a01, B:1234:0x0a06, B:1236:0x0a0f, B:1240:0x0a1a, B:1242:0x0a38, B:1244:0x0a50, B:1245:0x0a5a, B:1241:0x0a27, B:1231:0x09fb, B:1293:0x0b23, B:1295:0x0b67, B:1297:0x0b6d, B:1298:0x0b9f, B:1346:0x0c52, B:1348:0x0c67, B:1351:0x0c71, B:1353:0x0c7c, B:1355:0x0c85, B:1363:0x0c99, B:1365:0x0cbf, B:1368:0x0cc9, B:1369:0x0ce1, B:1370:0x0ce5, B:1372:0x0cf8, B:1373:0x0cfc, B:1375:0x0d07, B:1377:0x0d0b, B:1379:0x0d11, B:1395:0x0d4f, B:1401:0x0d63, B:1404:0x0d6b, B:1406:0x0d71, B:1408:0x0e2f, B:1410:0x0e35, B:1412:0x0e3b, B:1413:0x0e66, B:1414:0x0e7d, B:1398:0x0d54, B:1392:0x0d44, B:1394:0x0d48, B:1382:0x0d16, B:1384:0x0d1e, B:1386:0x0d22, B:1387:0x0d31, B:1390:0x0d38, B:1451:0x0f01), top: B:1500:0x0019, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1350:0x0c70  */
    /* JADX WARN: Removed duplicated region for block: B:1357:0x0c8e  */
    /* JADX WARN: Removed duplicated region for block: B:1359:0x0c91  */
    /* JADX WARN: Removed duplicated region for block: B:1360:0x0c94  */
    /* JADX WARN: Removed duplicated region for block: B:1370:0x0ce5 A[Catch: Exception -> 0x0fa1, all -> 0x0fa3, TryCatch #20 {Exception -> 0x0fa1, blocks: (B:825:0x00c5, B:827:0x0116, B:830:0x0123, B:832:0x012f, B:835:0x0136, B:829:0x011c, B:869:0x01e5, B:871:0x01f6, B:873:0x0200, B:874:0x0204, B:875:0x020f, B:899:0x02a4, B:907:0x02b6, B:906:0x02b2, B:987:0x044a, B:988:0x0457, B:989:0x045a, B:991:0x046b, B:993:0x0471, B:994:0x0475, B:997:0x0498, B:998:0x04a0, B:1038:0x05b7, B:1040:0x05c2, B:1042:0x05d2, B:1044:0x05e0, B:1046:0x060d, B:1048:0x061c, B:1050:0x062e, B:1051:0x0639, B:1053:0x063f, B:1055:0x0647, B:1060:0x0654, B:1063:0x065b, B:1067:0x066e, B:1068:0x0672, B:1070:0x0678, B:1066:0x0667, B:1084:0x06e6, B:1079:0x06a9, B:1083:0x06da, B:1082:0x06ce, B:1071:0x0685, B:1073:0x0690, B:1085:0x070b, B:1087:0x0717, B:1091:0x0725, B:1093:0x0762, B:1094:0x0771, B:1089:0x0721, B:1075:0x0696, B:1095:0x0774, B:1096:0x078a, B:1143:0x0825, B:1228:0x09b0, B:1232:0x0a01, B:1234:0x0a06, B:1236:0x0a0f, B:1240:0x0a1a, B:1242:0x0a38, B:1244:0x0a50, B:1245:0x0a5a, B:1241:0x0a27, B:1231:0x09fb, B:1293:0x0b23, B:1295:0x0b67, B:1297:0x0b6d, B:1298:0x0b9f, B:1346:0x0c52, B:1348:0x0c67, B:1351:0x0c71, B:1353:0x0c7c, B:1355:0x0c85, B:1363:0x0c99, B:1365:0x0cbf, B:1368:0x0cc9, B:1369:0x0ce1, B:1370:0x0ce5, B:1372:0x0cf8, B:1373:0x0cfc, B:1375:0x0d07, B:1377:0x0d0b, B:1379:0x0d11, B:1395:0x0d4f, B:1401:0x0d63, B:1404:0x0d6b, B:1406:0x0d71, B:1408:0x0e2f, B:1410:0x0e35, B:1412:0x0e3b, B:1413:0x0e66, B:1414:0x0e7d, B:1398:0x0d54, B:1392:0x0d44, B:1394:0x0d48, B:1382:0x0d16, B:1384:0x0d1e, B:1386:0x0d22, B:1387:0x0d31, B:1390:0x0d38, B:1451:0x0f01), top: B:1500:0x0019, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1372:0x0cf8 A[Catch: Exception -> 0x0fa1, all -> 0x0fa3, TryCatch #20 {Exception -> 0x0fa1, blocks: (B:825:0x00c5, B:827:0x0116, B:830:0x0123, B:832:0x012f, B:835:0x0136, B:829:0x011c, B:869:0x01e5, B:871:0x01f6, B:873:0x0200, B:874:0x0204, B:875:0x020f, B:899:0x02a4, B:907:0x02b6, B:906:0x02b2, B:987:0x044a, B:988:0x0457, B:989:0x045a, B:991:0x046b, B:993:0x0471, B:994:0x0475, B:997:0x0498, B:998:0x04a0, B:1038:0x05b7, B:1040:0x05c2, B:1042:0x05d2, B:1044:0x05e0, B:1046:0x060d, B:1048:0x061c, B:1050:0x062e, B:1051:0x0639, B:1053:0x063f, B:1055:0x0647, B:1060:0x0654, B:1063:0x065b, B:1067:0x066e, B:1068:0x0672, B:1070:0x0678, B:1066:0x0667, B:1084:0x06e6, B:1079:0x06a9, B:1083:0x06da, B:1082:0x06ce, B:1071:0x0685, B:1073:0x0690, B:1085:0x070b, B:1087:0x0717, B:1091:0x0725, B:1093:0x0762, B:1094:0x0771, B:1089:0x0721, B:1075:0x0696, B:1095:0x0774, B:1096:0x078a, B:1143:0x0825, B:1228:0x09b0, B:1232:0x0a01, B:1234:0x0a06, B:1236:0x0a0f, B:1240:0x0a1a, B:1242:0x0a38, B:1244:0x0a50, B:1245:0x0a5a, B:1241:0x0a27, B:1231:0x09fb, B:1293:0x0b23, B:1295:0x0b67, B:1297:0x0b6d, B:1298:0x0b9f, B:1346:0x0c52, B:1348:0x0c67, B:1351:0x0c71, B:1353:0x0c7c, B:1355:0x0c85, B:1363:0x0c99, B:1365:0x0cbf, B:1368:0x0cc9, B:1369:0x0ce1, B:1370:0x0ce5, B:1372:0x0cf8, B:1373:0x0cfc, B:1375:0x0d07, B:1377:0x0d0b, B:1379:0x0d11, B:1395:0x0d4f, B:1401:0x0d63, B:1404:0x0d6b, B:1406:0x0d71, B:1408:0x0e2f, B:1410:0x0e35, B:1412:0x0e3b, B:1413:0x0e66, B:1414:0x0e7d, B:1398:0x0d54, B:1392:0x0d44, B:1394:0x0d48, B:1382:0x0d16, B:1384:0x0d1e, B:1386:0x0d22, B:1387:0x0d31, B:1390:0x0d38, B:1451:0x0f01), top: B:1500:0x0019, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1373:0x0cfc A[Catch: Exception -> 0x0fa1, all -> 0x0fa3, TryCatch #20 {Exception -> 0x0fa1, blocks: (B:825:0x00c5, B:827:0x0116, B:830:0x0123, B:832:0x012f, B:835:0x0136, B:829:0x011c, B:869:0x01e5, B:871:0x01f6, B:873:0x0200, B:874:0x0204, B:875:0x020f, B:899:0x02a4, B:907:0x02b6, B:906:0x02b2, B:987:0x044a, B:988:0x0457, B:989:0x045a, B:991:0x046b, B:993:0x0471, B:994:0x0475, B:997:0x0498, B:998:0x04a0, B:1038:0x05b7, B:1040:0x05c2, B:1042:0x05d2, B:1044:0x05e0, B:1046:0x060d, B:1048:0x061c, B:1050:0x062e, B:1051:0x0639, B:1053:0x063f, B:1055:0x0647, B:1060:0x0654, B:1063:0x065b, B:1067:0x066e, B:1068:0x0672, B:1070:0x0678, B:1066:0x0667, B:1084:0x06e6, B:1079:0x06a9, B:1083:0x06da, B:1082:0x06ce, B:1071:0x0685, B:1073:0x0690, B:1085:0x070b, B:1087:0x0717, B:1091:0x0725, B:1093:0x0762, B:1094:0x0771, B:1089:0x0721, B:1075:0x0696, B:1095:0x0774, B:1096:0x078a, B:1143:0x0825, B:1228:0x09b0, B:1232:0x0a01, B:1234:0x0a06, B:1236:0x0a0f, B:1240:0x0a1a, B:1242:0x0a38, B:1244:0x0a50, B:1245:0x0a5a, B:1241:0x0a27, B:1231:0x09fb, B:1293:0x0b23, B:1295:0x0b67, B:1297:0x0b6d, B:1298:0x0b9f, B:1346:0x0c52, B:1348:0x0c67, B:1351:0x0c71, B:1353:0x0c7c, B:1355:0x0c85, B:1363:0x0c99, B:1365:0x0cbf, B:1368:0x0cc9, B:1369:0x0ce1, B:1370:0x0ce5, B:1372:0x0cf8, B:1373:0x0cfc, B:1375:0x0d07, B:1377:0x0d0b, B:1379:0x0d11, B:1395:0x0d4f, B:1401:0x0d63, B:1404:0x0d6b, B:1406:0x0d71, B:1408:0x0e2f, B:1410:0x0e35, B:1412:0x0e3b, B:1413:0x0e66, B:1414:0x0e7d, B:1398:0x0d54, B:1392:0x0d44, B:1394:0x0d48, B:1382:0x0d16, B:1384:0x0d1e, B:1386:0x0d22, B:1387:0x0d31, B:1390:0x0d38, B:1451:0x0f01), top: B:1500:0x0019, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1417:0x0e87  */
    /* JADX WARN: Removed duplicated region for block: B:1460:0x0f51  */
    /* JADX WARN: Removed duplicated region for block: B:1464:0x0f59  */
    /* JADX WARN: Removed duplicated region for block: B:1467:0x0f66  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0L(Context context, FbUserSession fbUserSession, C1517978j c1517978j, C7XN c7xn, MessagingNotification messagingNotification, C1YE c1ye, C1073352k c1073352k, Enum r32, AtomicInteger atomicInteger, int i) {
        long j;
        boolean zA0F;
        int i2;
        Integer numA06;
        long j2;
        boolean zA0F2;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        C1YE c1yeA00;
        boolean zBooleanValue;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean z;
        int i3;
        C271918d c271918d;
        String str;
        PowerManager.WakeLock wakeLockNewWakeLock;
        PowerManager powerManager;
        String strA0t;
        C2CD c2cdA01;
        PowerManager powerManager2;
        boolean zBooleanValue2;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        Intent intent;
        AbstractC38141kx abstractC38141kxA0G;
        boolean zA002;
        Boolean bool4;
        Object obj4;
        Boolean boolBZU4;
        boolean zA003;
        Boolean bool5;
        Object obj5;
        Boolean boolBZU5;
        boolean zBooleanValue3;
        Boolean bool6;
        Object obj6;
        Boolean boolBZU6;
        String string;
        C126475xS c126475xS;
        String strA00;
        String strA002;
        int iOrdinal;
        boolean zBooleanValue4;
        Object obj7;
        Boolean boolBZU7;
        Uri uriA0H;
        boolean zA004;
        Boolean bool7;
        Object obj8;
        Boolean boolBZU8;
        boolean zBooleanValue5;
        Boolean bool8;
        Object obj9;
        Boolean boolBZU9;
        boolean zA005;
        Boolean bool9;
        Object obj10;
        Boolean boolBZU10;
        C110905Ic c110905IcA0C;
        PushProperty pushProperty;
        String str2;
        C110905Ic c110905IcA0C2;
        PushProperty pushProperty2;
        String str3;
        boolean zBooleanValue6;
        Boolean bool10;
        Object obj11;
        Boolean boolBZU11;
        try {
            try {
                try {
                    if (i == 10026) {
                        if (c1517978j.A2B == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.notify.multipleaccountsnewmessages.handler.MultipleAccountsNewMessagesNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h2 = c1517978j.A02;
                                    if (c4h2 == null || (boolBZU11 = c4h2.BZU("com.facebook.messaging.notify.plugins.multipleaccountsnewmessages.NotifyMultipleaccountsnewmessagesKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        int i5 = C7OL.A00;
                                        if (i5 != i4 || (bool10 = C7OL.A01) == null) {
                                            if (C7OL.A01 == null || i5 != i4) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.notify.multipleaccountsnewmessages.NotifyMultipleaccountsnewmessagesKillSwitch");
                                                try {
                                                    try {
                                                        C7OL.A01 = true;
                                                        C7OL.A00 = i4;
                                                    } finally {
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            zBooleanValue6 = C7OL.A01.booleanValue();
                                        } else {
                                            zBooleanValue6 = bool10.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue6 = boolBZU11.booleanValue();
                                    }
                                    if (zBooleanValue6) {
                                        Context context2 = c1517978j.A00;
                                        FbUserSession fbUserSessionA09 = A09(c1517978j, context2, 1, 2);
                                        MultipleAccountsNewMessagesNotificationHandlerImplementation multipleAccountsNewMessagesNotificationHandlerImplementation = new MultipleAccountsNewMessagesNotificationHandlerImplementation();
                                        multipleAccountsNewMessagesNotificationHandlerImplementation.A00 = context2;
                                        multipleAccountsNewMessagesNotificationHandlerImplementation.A01 = fbUserSessionA09;
                                        multipleAccountsNewMessagesNotificationHandlerImplementation.A02 = C273518x.A00(49731);
                                        multipleAccountsNewMessagesNotificationHandlerImplementation.A03 = C273518x.A00(100514);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0n = multipleAccountsNewMessagesNotificationHandlerImplementation;
                                        obj11 = C1Y5.A02;
                                    } else {
                                        obj11 = C1Y5.A03;
                                    }
                                    c1517978j.A2B = obj11;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e2) {
                                    c1517978j.A2B = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        }
                        if (c1517978j.A2B != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.multipleaccountsnewmessages.handler.MultipleAccountsNewMessagesNotificationHandlerImplementation", "displayNotification");
                            MultipleAccountsNewMessagesNotificationHandlerImplementation multipleAccountsNewMessagesNotificationHandlerImplementation2 = c1517978j.A0n;
                            MultipleAccountsNewMessagesNotification multipleAccountsNewMessagesNotification = (MultipleAccountsNewMessagesNotification) messagingNotification;
                            String str4 = multipleAccountsNewMessagesNotification.A04;
                            Intent intentA0D = AbstractC93734aB.A0D(AbstractC93734aB.A0F("fb-messenger-secure://accounts"));
                            A0R(intentA0D);
                            intentA0D.putExtra(AbstractC76793hO.A00(9), EEG.A0S.sourceName);
                            intentA0D.putExtra(AbstractC76793hO.A00(31), str4);
                            Context context3 = multipleAccountsNewMessagesNotificationHandlerImplementation2.A00;
                            C126775xz c126775xz = (C126775xz) C273318u.A05(context3, 100516);
                            PendingIntent pendingIntentA0B = c126775xz.A0B(intentA0D, multipleAccountsNewMessagesNotification, str4, i);
                            PendingIntent pendingIntentA0D = c126775xz.A0D(multipleAccountsNewMessagesNotification, str4, i);
                            C100474md c100474md = (C100474md) C273318u.A05(context3, 67056);
                            FbUserSession fbUserSession2 = multipleAccountsNewMessagesNotificationHandlerImplementation2.A01;
                            C1518078k c1518078kA02 = c100474md.A02(context3, fbUserSession2, multipleAccountsNewMessagesNotification, i);
                            String string2 = multipleAccountsNewMessagesNotification.A03;
                            if (string2 == null || string2.length() == 0) {
                                string2 = context3.getString(2132018603);
                            }
                            c1518078kA02.A0K(string2);
                            String str5 = multipleAccountsNewMessagesNotification.A01;
                            c1518078kA02.A0J(str5);
                            String str6 = multipleAccountsNewMessagesNotification.A02;
                            if (str6 == null || str6.length() == 0) {
                                str6 = str5;
                            }
                            c1518078kA02.A0L(str6);
                            A0J(pendingIntentA0B, pendingIntentA0D, c1518078kA02, str5);
                            ((C126535xZ) C273418w.A0D(multipleAccountsNewMessagesNotificationHandlerImplementation2.A02)).A00(c1518078kA02, fbUserSession2, null, new C4MI(), null);
                            AnonymousClass531.A03(c1518078kA02, (AnonymousClass531) C273318u.A05(context3, 67054), messagingNotification, str4, 10026);
                            multipleAccountsNewMessagesNotification.A05 = true;
                            ((MessagingNotification) multipleAccountsNewMessagesNotification).A00 = true;
                            C5JQ.A00(fbUserSession2, multipleAccountsNewMessagesNotificationHandlerImplementation2.A03, multipleAccountsNewMessagesNotification);
                            numA06 = C0RG.A01;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            if (numA06 != C0RG.A01 && numA06 != C0RG.A0Y) {
                                if (numA06 != C0RG.A00) {
                                    c110905IcA0C2 = A0C(c1073352k);
                                    pushProperty2 = messagingNotification.A03;
                                    str3 = "d2_should_not_show";
                                } else if (numA06 == C0RG.A0j) {
                                    c110905IcA0C2 = A0C(c1073352k);
                                    pushProperty2 = messagingNotification.A03;
                                    str3 = "feature_disabled";
                                } else {
                                    if (numA06 != C0RG.A0N) {
                                        if (numA06 == C0RG.A0u) {
                                            c110905IcA0C = A0C(c1073352k);
                                            pushProperty = messagingNotification.A03;
                                            str2 = "missing_data";
                                        } else {
                                            if (numA06 != C0RG.A15) {
                                                return;
                                            }
                                            c110905IcA0C = A0C(c1073352k);
                                            pushProperty = messagingNotification.A03;
                                            str2 = "push_handler_error";
                                        }
                                        c110905IcA0C.A08(pushProperty, str2);
                                        return;
                                    }
                                    c110905IcA0C2 = A0C(c1073352k);
                                    pushProperty2 = messagingNotification.A03;
                                    str3 = "already_shown";
                                }
                                c110905IcA0C2.A09(pushProperty2, str3);
                                return;
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 10031) {
                        if (c1517978j.A1w == null) {
                            C1YE c1yeA002 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA002.A02("messaging.groups.joinrequest.notificationhandler.JoinRequestNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h22 = c1517978j.A02;
                                    if (c4h22 == null || (boolBZU10 = c4h22.BZU("com.facebook.messaging.groups.plugins.joinrequest.GroupsJoinrequestKillSwitch")) == null) {
                                        int i6 = C1Y5.A00;
                                        zA005 = (AbstractC156707We.A00 != i6 || (bool9 = AbstractC156707We.A01) == null) ? AbstractC156707We.A00(c1yeA002, atomicInteger, i6) : bool9.booleanValue();
                                    } else {
                                        zA005 = boolBZU10.booleanValue();
                                    }
                                    if (zA005) {
                                        FbUserSession fbUserSession3 = c1517978j.A01;
                                        C24750yX.A0G(fbUserSession3, 1);
                                        JoinRequestNotificationHandlerImplementation joinRequestNotificationHandlerImplementation = new JoinRequestNotificationHandlerImplementation();
                                        joinRequestNotificationHandlerImplementation.A00 = fbUserSession3;
                                        joinRequestNotificationHandlerImplementation.A01 = C18N.A0L();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0Z = joinRequestNotificationHandlerImplementation;
                                        obj10 = C1Y5.A02;
                                    } else {
                                        obj10 = C1Y5.A03;
                                    }
                                    c1517978j.A1w = obj10;
                                    C18P.A17(c1yeA002);
                                } catch (Exception e3) {
                                    c1517978j.A1w = C1Y5.A03;
                                    throw e3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1yeA002.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = -1763805368;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        }
                        if (c1517978j.A1w != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.groups.joinrequest.notificationhandler.JoinRequestNotificationHandlerImplementation", "displayNotification");
                            JoinRequestNotificationHandlerImplementation joinRequestNotificationHandlerImplementation2 = c1517978j.A0Z;
                            JoinRequestNotification joinRequestNotification = (JoinRequestNotification) messagingNotification;
                            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(joinRequestNotificationHandlerImplementation2.A01);
                            C28051Cd c28051Cd = C1DM.A4D;
                            ThreadKey threadKey = joinRequestNotification.A00;
                            if (threadKey == null) {
                                throw AnonymousClass001.A0O();
                            }
                            if (fbSharedPreferencesA0B.Ac7(C5S3.A02(threadKey), false)) {
                                numA06 = C0RG.A0j;
                            } else {
                                GKW gkw = (GKW) AbstractC29061Hl.A06(joinRequestNotificationHandlerImplementation2.A00, 100512);
                                synchronized (gkw) {
                                    try {
                                        C273418w.A07(gkw.A02).A00();
                                        ThreadKey threadKey2 = joinRequestNotification.A00;
                                        Preconditions.checkNotNull(threadKey2);
                                        C40321pS c40321pS = gkw.A0C;
                                        if (c40321pS.A02(threadKey2).A02() && c40321pS.A00().A02()) {
                                            C24750yX.A0F(threadKey2);
                                            long jA00 = C273418w.A00(gkw.A03);
                                            Map map = gkw.A0D;
                                            if (map.containsKey(threadKey2) || map.size() < 5) {
                                                AnonymousClass001.A1B(threadKey2, jA00, map);
                                            } else {
                                                Iterator itA0v = C18O.A0v(map);
                                                long j3 = 0;
                                                Object obj12 = null;
                                                while (itA0v.hasNext()) {
                                                    Object next = itA0v.next();
                                                    Object obj13 = map.get(next);
                                                    C24750yX.A0F(obj13);
                                                    long jA07 = AnonymousClass001.A07(obj13);
                                                    if (obj12 == null || j3 > jA07) {
                                                        obj12 = next;
                                                        j3 = jA07;
                                                    }
                                                }
                                                Preconditions.checkNotNull(obj12);
                                                C24750yX.A0C(obj12);
                                                gkw.A02((ThreadKey) obj12);
                                            }
                                            C79113lz c79113lz = new C79113lz();
                                            c79113lz.A0A = joinRequestNotification.A02;
                                            C4AG c4agA01 = C876846i.A01(c79113lz.A00(), null, gkw.A0B, false);
                                            if (c4agA01 != null) {
                                                c4agA01.DDv(new IE8(joinRequestNotification, gkw, 0), C1E5.A01);
                                            }
                                            numA06 = C0RG.A0Y;
                                        } else {
                                            numA06 = C0RG.A0j;
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            if (numA06 != C0RG.A01) {
                                if (numA06 != C0RG.A00) {
                                }
                                c110905IcA0C2.A09(pushProperty2, str3);
                                return;
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else {
                        try {
                            try {
                                if (i == 10032) {
                                    if (c1517978j.A2J == null) {
                                        c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                        c1yeA00.A02("messaging.notify.switchtofbaccount.handler.SwitchToFbAccountNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h23 = c1517978j.A02;
                                                if (c4h23 == null || (boolBZU9 = c4h23.BZU("com.facebook.messaging.notify.plugins.switchtofbaccount.NotifySwitchtofbaccountKillSwitch")) == null) {
                                                    int i7 = C1Y5.A00;
                                                    int i8 = C7OS.A00;
                                                    if (i8 != i7 || (bool8 = C7OS.A01) == null) {
                                                        if (C7OS.A01 == null || i8 != i7) {
                                                            atomicInteger.getAndIncrement();
                                                            c1yeA00.A03("messaging.notify.switchtofbaccount.NotifySwitchtofbaccountKillSwitch");
                                                            try {
                                                                try {
                                                                    C7OS.A01 = true;
                                                                    C7OS.A00 = i7;
                                                                } finally {
                                                                }
                                                            } catch (Exception e4) {
                                                                throw e4;
                                                            }
                                                        }
                                                        zBooleanValue5 = C7OS.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue5 = bool8.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue5 = boolBZU9.booleanValue();
                                                }
                                                if (zBooleanValue5) {
                                                    c1517978j.A0w = new SwitchToFbAccountNotificationHandlerImplementation();
                                                    obj9 = C1Y5.A02;
                                                } else {
                                                    obj9 = C1Y5.A03;
                                                }
                                                c1517978j.A2J = obj9;
                                                C18P.A17(c1yeA00);
                                            } catch (Exception e5) {
                                                c1517978j.A2J = C1Y5.A03;
                                                throw e5;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            j = c1yeA00.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A2J != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.notify.switchtofbaccount.handler.SwitchToFbAccountNotificationHandlerImplementation", "displayNotification");
                                        SwitchToFbAccountNotificationHandlerImplementation switchToFbAccountNotificationHandlerImplementation = c1517978j.A0w;
                                        Context context4 = c1517978j.A00;
                                        FbUserSession fbUserSessionA092 = A09(c1517978j, context4, 0, 1);
                                        SwitchToFbAccountNotification switchToFbAccountNotification = (SwitchToFbAccountNotification) messagingNotification;
                                        Intent intentA0D2 = AbstractC93734aB.A0D(C0C4.A04("fb-messenger-secure://accounts/triggersso"));
                                        intentA0D2.putExtra("from_notification", true).putExtra(AbstractC76793hO.A00(9), EEG.A0P.sourceName);
                                        C126775xz c126775xz2 = (C126775xz) AbstractC272018e.A07(context4, 100516);
                                        PendingIntent pendingIntentA05 = c126775xz2.A05(intentA0D2, switchToFbAccountNotification, i);
                                        PendingIntent pendingIntentA0D2 = c126775xz2.A0D(switchToFbAccountNotification, null, i);
                                        C5V0 c5v0A02 = ((C100474md) AbstractC272018e.A07(context4, 67056)).A02(context4, fbUserSessionA092, switchToFbAccountNotification, i);
                                        c5v0A02.A0K(switchToFbAccountNotification.A02);
                                        String str7 = switchToFbAccountNotification.A01;
                                        c5v0A02.A0J(str7);
                                        c5v0A02.A0L(str7);
                                        ((C1518078k) c5v0A02).A03 = 1;
                                        A0J(pendingIntentA05, pendingIntentA0D2, c5v0A02, str7);
                                        c5v0A02.A0C(pendingIntentA05, switchToFbAccountNotification.A00, C01892.ic_add_white);
                                        ((C126535xZ) C273418w.A0D(switchToFbAccountNotificationHandlerImplementation.A00)).A00(c5v0A02, fbUserSessionA092, null, new C4MI(), null);
                                        A0Z(c5v0A02, messagingNotification, AbstractC272018e.A07(context4, 67054), i);
                                        switchToFbAccountNotification.A03 = true;
                                        ((MessagingNotification) switchToFbAccountNotification).A00 = true;
                                        C5JQ.A00(fbUserSessionA092, switchToFbAccountNotificationHandlerImplementation.A01, switchToFbAccountNotification);
                                        numA06 = C0RG.A01;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA06 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                } else if (i == 10040) {
                                    if (c1517978j.A22 == null) {
                                        C1YE c1yeA003 = C1517978j.A00(c1517978j, atomicInteger);
                                        c1yeA003.A02("messaging.montage.notify.montagemessage.handler.MontageMessageNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h24 = c1517978j.A02;
                                                if (c4h24 == null || (boolBZU8 = c4h24.BZU("com.facebook.messaging.montage.notify.plugins.montagemessage.MontageNotifyMontagemessageKillSwitch")) == null) {
                                                    int i9 = C1Y5.A00;
                                                    zA004 = (AbstractC156747Wi.A00 != i9 || (bool7 = AbstractC156747Wi.A01) == null) ? AbstractC156747Wi.A00(c1yeA003, atomicInteger, i9) : bool7.booleanValue();
                                                } else {
                                                    zA004 = boolBZU8.booleanValue();
                                                }
                                                if (zA004) {
                                                    c1517978j.A0f = new MontageMessageNotificationHandlerImplementation();
                                                    obj8 = C1Y5.A02;
                                                } else {
                                                    obj8 = C1Y5.A03;
                                                }
                                                c1517978j.A22 = obj8;
                                                C18P.A17(c1yeA003);
                                            } catch (Exception e6) {
                                                c1517978j.A22 = C1Y5.A03;
                                                throw e6;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            j = c1yeA003.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A22 != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.montage.notify.montagemessage.handler.MontageMessageNotificationHandlerImplementation", "displayNotification");
                                        MontageMessageNotificationHandlerImplementation montageMessageNotificationHandlerImplementation = c1517978j.A0f;
                                        FbUserSession fbUserSession4 = c1517978j.A01;
                                        int i10 = 10040;
                                        C24750yX.A0G(fbUserSession4, 0);
                                        switch (r32.ordinal()) {
                                            case 26:
                                                i10 = 10037;
                                                break;
                                            case 27:
                                                i10 = 10049;
                                                break;
                                            case 28:
                                                i10 = 10038;
                                                break;
                                            case 29:
                                                i10 = 10039;
                                                break;
                                            case 32:
                                                i10 = 10053;
                                                break;
                                        }
                                        MontageMessageNotification montageMessageNotification = (MontageMessageNotification) messagingNotification;
                                        String str8 = montageMessageNotification.A03;
                                        String str9 = montageMessageNotification.A00;
                                        String str10 = montageMessageNotification.A02;
                                        String str11 = montageMessageNotification.A01;
                                        if (str8.length() == 0 || str9.length() == 0) {
                                            C273418w.A0G(montageMessageNotificationHandlerImplementation.A01);
                                            uriA0H = AbstractC93734aB.A0H("fb-messenger://threads");
                                        } else {
                                            uriA0H = C122035or.A02(str8, str9, str10, str11);
                                        }
                                        Intent intentA0D3 = AbstractC93734aB.A0D(uriA0H);
                                        A0S(intentA0D3);
                                        intentA0D3.putExtra("trigger", "notification");
                                        GEC gec = (GEC) C273418w.A0D(montageMessageNotificationHandlerImplementation.A00);
                                        NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
                                        String str12 = ((SimpleMessageNotification) montageMessageNotification).A00;
                                        if (str12 == null) {
                                            str12 = "";
                                        }
                                        notificationCompat$BigTextStyle.A0A(str12);
                                        numA06 = gec.A01(intentA0D3, notificationCompat$BigTextStyle, fbUserSession4, montageMessageNotification, i10);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA06 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                } else if (i == 10042) {
                                    if (c1517978j.A2V == null) {
                                        C1YE c1yeA004 = C1517978j.A00(c1517978j, atomicInteger);
                                        String strA003 = AbstractC165597oP.A00(35);
                                        c1yeA004.A02("messaging.reactions.reactions.notificationhandler.MessageReactionNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h25 = c1517978j.A02;
                                                if (c4h25 == null || (boolBZU7 = c4h25.BZU(strA003)) == null) {
                                                    int i11 = C1Y5.A00;
                                                    Boolean boolA00 = AbstractC183848kw.A00(i11);
                                                    zBooleanValue4 = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1yeA004, atomicInteger, i11);
                                                } else {
                                                    zBooleanValue4 = boolBZU7.booleanValue();
                                                }
                                                if (zBooleanValue4) {
                                                    Context context5 = c1517978j.A00;
                                                    FbUserSession fbUserSessionA093 = A09(c1517978j, context5, 1, 2);
                                                    MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation = new MessageReactionNotificationHandlerImplementation();
                                                    messageReactionNotificationHandlerImplementation.A00 = context5;
                                                    messageReactionNotificationHandlerImplementation.A01 = fbUserSessionA093;
                                                    messageReactionNotificationHandlerImplementation.A09 = C273518x.A00(49731);
                                                    messageReactionNotificationHandlerImplementation.A02 = C273518x.A00(49732);
                                                    messageReactionNotificationHandlerImplementation.A06 = C273318u.A00(100488);
                                                    messageReactionNotificationHandlerImplementation.A0F = C273518x.A00(100500);
                                                    messageReactionNotificationHandlerImplementation.A08 = C273318u.A01(context5, 82161);
                                                    messageReactionNotificationHandlerImplementation.A03 = C18N.A0L();
                                                    messageReactionNotificationHandlerImplementation.A04 = C273518x.A00(100090);
                                                    messageReactionNotificationHandlerImplementation.A0C = C273518x.A00(32937);
                                                    messageReactionNotificationHandlerImplementation.A0E = C273518x.A00(68117);
                                                    messageReactionNotificationHandlerImplementation.A0B = AbstractC29061Hl.A02(fbUserSessionA093, 32934);
                                                    messageReactionNotificationHandlerImplementation.A05 = C273518x.A00(100487);
                                                    messageReactionNotificationHandlerImplementation.A07 = C273518x.A00(82986);
                                                    messageReactionNotificationHandlerImplementation.A0D = C273518x.A00(100514);
                                                    messageReactionNotificationHandlerImplementation.A0A = AbstractC93734aB.A0Z();
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A19 = messageReactionNotificationHandlerImplementation;
                                                    obj7 = C1Y5.A02;
                                                } else {
                                                    obj7 = C1Y5.A03;
                                                }
                                                c1517978j.A2V = obj7;
                                                C18P.A17(c1yeA004);
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j = c1yeA004.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i2 = -1763805368;
                                                C0CT.A00(j, i2);
                                                throw th;
                                            }
                                        } catch (Exception e7) {
                                            c1517978j.A2V = C1Y5.A03;
                                            throw e7;
                                        }
                                    }
                                    if (c1517978j.A2V != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.reactions.reactions.notificationhandler.MessageReactionNotificationHandlerImplementation", "displayNotification");
                                        MessageReactionNotificationHandlerImplementation messageReactionNotificationHandlerImplementation2 = c1517978j.A19;
                                        MessageReactionNotification messageReactionNotification = (MessageReactionNotification) messagingNotification;
                                        ThreadKey threadKey3 = messageReactionNotification.A02.A0V;
                                        if (threadKey3 != null) {
                                            GEC gec2 = (GEC) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A05);
                                            FbUserSession fbUserSession5 = messageReactionNotificationHandlerImplementation2.A01;
                                            if (gec2.A04(fbUserSession5, threadKey3) || ((GEC) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A05)).A03()) {
                                                AbstractC93744aC.A0K(messageReactionNotificationHandlerImplementation2.A07).A0A(fbUserSession5, AnonymousClass641.A0G, messageReactionNotification, C0RG.A06, "suppress_reaction_notification", false);
                                                numA06 = C0RG.A00;
                                            } else {
                                                Context context6 = messageReactionNotificationHandlerImplementation2.A00;
                                                C5V0 c5v0A022 = ((C100474md) C273318u.A05(context6, 67056)).A02(context6, fbUserSession5, messagingNotification, i);
                                                String strA14 = AbstractC93734aB.A14(threadKey3);
                                                ThreadSummary threadSummaryA06 = ((C876846i) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A0C)).A06(fbUserSession5, threadKey3);
                                                C273418w.A0G(messageReactionNotificationHandlerImplementation2.A0E);
                                                C24750yX.A0G(fbUserSession5, 0);
                                                if (threadKey3.A12() && C18N.A1X(C1CO.A03(), 72343467061553118L)) {
                                                    c126475xS = (C126475xS) ((C126465xR) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A0F)).A0S.get(threadKey3);
                                                    if (c126475xS == null) {
                                                    }
                                                } else {
                                                    C273418w.A0G(messageReactionNotificationHandlerImplementation2.A0E);
                                                    if ((threadKey3.A1L() || threadKey3.A11()) && C18N.A1X(C1CO.A03(), 72343467061815265L)) {
                                                        c126475xS = (C126475xS) ((C126465xR) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A0F)).A0S.get(threadKey3);
                                                        if (c126475xS == null) {
                                                            boolean z2 = false;
                                                            Iterator it = AbstractC12100Xa.A0m(c126475xS.A01).iterator();
                                                            while (it.hasNext()) {
                                                                Message messageA0h = AbstractC93734aB.A0h(it);
                                                                C2M9 c2m9 = threadKey3.A06;
                                                                if (c2m9 == null || !((iOrdinal = c2m9.ordinal()) == 12 || iOrdinal == 13)) {
                                                                    strA00 = messageA0h.A1f;
                                                                    strA002 = messageReactionNotification.A02.A1f;
                                                                } else {
                                                                    String str13 = messageA0h.A1f;
                                                                    if (str13 == null) {
                                                                        str13 = "";
                                                                    }
                                                                    strA00 = C4IP.A00(str13);
                                                                    String str14 = messageReactionNotification.A02.A1f;
                                                                    strA002 = C4IP.A00(str14 != null ? str14 : "");
                                                                }
                                                                if (C24750yX.areEqual(strA00, strA002)) {
                                                                    ((C126465xR) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A0F)).A03(messageA0h, threadKey3);
                                                                    z2 = true;
                                                                }
                                                            }
                                                            if (!z2) {
                                                                String str15 = messageReactionNotification.A02.A1f;
                                                                ((C4uf) AbstractC29061Hl.A06(fbUserSession5, 49198)).A05(AbstractC104354uk.A01(threadKey3), str15);
                                                                C28051Cd c28051CdA00 = ((C1DM) AbstractC272018e.A05(68059)).A00(threadKey3);
                                                                int iA00 = str15 == null ? 0 : AbstractC872744d.A00((C4uf) AbstractC29061Hl.A06(messageReactionNotificationHandlerImplementation2.A01, 49198), threadKey3, str15);
                                                                C48c c48cA0A = C273418w.A0A(messageReactionNotificationHandlerImplementation2.A03);
                                                                c48cA0A.Ck8(c28051CdA00, iA00);
                                                                c48cA0A.commit();
                                                            }
                                                            ((C126465xR) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A0F)).A02(c5v0A022, fbUserSession5, new GoD(c5v0A022, threadKey3, threadSummaryA06, messageReactionNotification, messageReactionNotificationHandlerImplementation2, strA14), messageReactionNotification, strA14, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                                                            numA06 = C0RG.A0Y;
                                                        }
                                                    } else {
                                                        SecretString secretStringA0F = messageReactionNotification.A02.A0F();
                                                        if (MessageReactionNotificationHandlerImplementation.A02(threadSummaryA06, messageReactionNotificationHandlerImplementation2)) {
                                                            string = context6.getString(2132024859);
                                                        } else {
                                                            if (secretStringA0F != null) {
                                                                string = secretStringA0F.A00;
                                                            }
                                                            numA06 = C0RG.A0u;
                                                        }
                                                        if (string != null) {
                                                            C126595xf c126595xf = new C126595xf(fbUserSession5, AbstractC93744aC.A0K(messageReactionNotificationHandlerImplementation2.A07), messageReactionNotification, new GoJ(c5v0A022, threadKey3, threadSummaryA06, messageReactionNotification, messageReactionNotificationHandlerImplementation2, string, strA14), ((C1ZH) C272118f.A01(16645)).A00("notification_instance"));
                                                            ((C126605xg) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A02)).A00(fbUserSession5, c126595xf);
                                                            if (!MessageReactionNotificationHandlerImplementation.A02(threadSummaryA06, messageReactionNotificationHandlerImplementation2)) {
                                                                C876846i.A02(fbUserSession5, null, threadKey3, null, c126595xf, (C876846i) C273418w.A0D(messageReactionNotificationHandlerImplementation2.A0C));
                                                            }
                                                            numA06 = C0RG.A0Y;
                                                        } else {
                                                            numA06 = C0RG.A0u;
                                                        }
                                                    }
                                                }
                                            }
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                            c1ye.A00();
                                            if (numA06 != C0RG.A01) {
                                            }
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                } else if (i == 10045) {
                                    if (c1517978j.A2g == null) {
                                        c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                        c1yeA00.A02("messaging.tincan.devicechanged.notificationhandler.TincanDevicesChangedNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h26 = c1517978j.A02;
                                                if (c4h26 == null || (boolBZU6 = c4h26.BZU("com.facebook.messaging.tincan.plugins.devicechanged.TincanDevicechangedKillSwitch")) == null) {
                                                    int i12 = C1Y5.A00;
                                                    int i13 = AbstractC155567Od.A00;
                                                    if (i13 != i12 || (bool6 = AbstractC155567Od.A01) == null) {
                                                        if (AbstractC155567Od.A01 == null || i13 != i12) {
                                                            atomicInteger.getAndIncrement();
                                                            c1yeA00.A03("messaging.tincan.devicechanged.TincanDevicechangedKillSwitch");
                                                            try {
                                                                try {
                                                                    AbstractC155567Od.A01 = true;
                                                                    AbstractC155567Od.A00 = i12;
                                                                } catch (Exception e8) {
                                                                    throw e8;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        zBooleanValue3 = AbstractC155567Od.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue3 = bool6.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue3 = boolBZU6.booleanValue();
                                                }
                                                if (zBooleanValue3) {
                                                    c1517978j.A1K = new TincanDevicesChangedNotificationHandlerImplementation();
                                                    obj6 = C1Y5.A02;
                                                } else {
                                                    obj6 = C1Y5.A03;
                                                }
                                                c1517978j.A2g = obj6;
                                                C18P.A17(c1yeA00);
                                            } catch (Exception e9) {
                                                c1517978j.A2g = C1Y5.A03;
                                                throw e9;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            j = c1yeA00.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A2g != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.tincan.devicechanged.notificationhandler.TincanDevicesChangedNotificationHandlerImplementation", "displayNotification");
                                        TincanDevicesChangedNotificationHandlerImplementation tincanDevicesChangedNotificationHandlerImplementation = c1517978j.A1K;
                                        FbUserSession fbUserSession6 = c1517978j.A01;
                                        C24750yX.A0G(fbUserSession6, 0);
                                        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
                                        intentA08.setData(C0C4.A04("fb-messenger://settings/tincan"));
                                        numA06 = ((GEC) C273418w.A0D(tincanDevicesChangedNotificationHandlerImplementation.A00)).A01(intentA08, null, fbUserSession6, (SimpleMessageNotification) messagingNotification, i);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA06 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                } else if (i == 10051) {
                                    if (c1517978j.A2M == null) {
                                        C1YE c1yeA005 = C1517978j.A00(c1517978j, atomicInteger);
                                        c1yeA005.A02("messaging.pagereply.pagemessage.notificationhandler.PageMessageNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h27 = c1517978j.A02;
                                                if (c4h27 == null || (boolBZU5 = c4h27.BZU("com.facebook.messaging.pagereply.plugins.pagemessage.PagereplyPagemessageKillSwitch")) == null) {
                                                    int i14 = C1Y5.A00;
                                                    zA003 = (AbstractC156867Wv.A00 != i14 || (bool5 = AbstractC156867Wv.A01) == null) ? AbstractC156867Wv.A00(c1yeA005, atomicInteger, i14) : bool5.booleanValue();
                                                } else {
                                                    zA003 = boolBZU5.booleanValue();
                                                }
                                                if (zA003) {
                                                    FbUserSession fbUserSession7 = c1517978j.A01;
                                                    C24750yX.A0G(fbUserSession7, 1);
                                                    PageMessageNotificationHandlerImplementation pageMessageNotificationHandlerImplementation = new PageMessageNotificationHandlerImplementation();
                                                    pageMessageNotificationHandlerImplementation.A00 = fbUserSession7;
                                                    pageMessageNotificationHandlerImplementation.A01 = C273318u.A00(66265);
                                                    pageMessageNotificationHandlerImplementation.A02 = C273518x.A00(100487);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0z = pageMessageNotificationHandlerImplementation;
                                                    obj5 = C1Y5.A02;
                                                } else {
                                                    obj5 = C1Y5.A03;
                                                }
                                                c1517978j.A2M = obj5;
                                                C18P.A17(c1yeA005);
                                            } catch (Exception e10) {
                                                c1517978j.A2M = C1Y5.A03;
                                                throw e10;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            j = c1yeA005.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A2M != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.pagereply.pagemessage.notificationhandler.PageMessageNotificationHandlerImplementation", "displayNotification");
                                        PageMessageNotificationHandlerImplementation pageMessageNotificationHandlerImplementation2 = c1517978j.A0z;
                                        Context context7 = c1517978j.A00;
                                        FbUserSession fbUserSession8 = c1517978j.A01;
                                        C24750yX.A0G(context7, 0);
                                        C24750yX.A0G(fbUserSession8, 1);
                                        PageMessageNotification pageMessageNotification = (PageMessageNotification) messagingNotification;
                                        if (((GEC) C273418w.A0D(pageMessageNotificationHandlerImplementation2.A02)).A00() == null || !C24750yX.areEqual(pageMessageNotification.A05, ((User) C273418w.A0D(pageMessageNotificationHandlerImplementation2.A01)).A17)) {
                                            numA06 = ((C90774Ll) AbstractC272018e.A07(context7, 32958)).A07(context7, fbUserSession8, pageMessageNotification);
                                            C24750yX.A0C(numA06);
                                        } else {
                                            numA06 = C0RG.A00;
                                        }
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA06 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                } else if (i == 10059) {
                                    if (c1517978j.A23 == null) {
                                        C1YE c1yeA006 = C1517978j.A00(c1517978j, atomicInteger);
                                        c1yeA006.A02("messaging.montage.notify.storyseen.handler.StorySeenNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h28 = c1517978j.A02;
                                                if (c4h28 == null || (boolBZU4 = c4h28.BZU("com.facebook.messaging.montage.notify.plugins.storyseen.MontageNotifyStoryseenKillSwitch")) == null) {
                                                    int i15 = C1Y5.A00;
                                                    zA002 = (AbstractC156757Wj.A00 != i15 || (bool4 = AbstractC156757Wj.A01) == null) ? AbstractC156757Wj.A00(c1yeA006, atomicInteger, i15) : bool4.booleanValue();
                                                } else {
                                                    zA002 = boolBZU4.booleanValue();
                                                }
                                                if (zA002) {
                                                    FbUserSession fbUserSession9 = c1517978j.A01;
                                                    C24750yX.A0G(fbUserSession9, 1);
                                                    StorySeenNotificationHandlerImplementation storySeenNotificationHandlerImplementation = new StorySeenNotificationHandlerImplementation();
                                                    storySeenNotificationHandlerImplementation.A00 = fbUserSession9;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0g = storySeenNotificationHandlerImplementation;
                                                    obj4 = C1Y5.A02;
                                                } else {
                                                    obj4 = C1Y5.A03;
                                                }
                                                c1517978j.A23 = obj4;
                                                C18P.A17(c1yeA006);
                                            } catch (Throwable th9) {
                                                th = th9;
                                                j = c1yeA006.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i2 = -1763805368;
                                                C0CT.A00(j, i2);
                                                throw th;
                                            }
                                        } catch (Exception e11) {
                                            c1517978j.A23 = C1Y5.A03;
                                            throw e11;
                                        }
                                    }
                                    if (c1517978j.A23 != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.montage.notify.storyseen.handler.StorySeenNotificationHandlerImplementation", "displayNotification");
                                        StorySeenNotificationHandlerImplementation storySeenNotificationHandlerImplementation2 = c1517978j.A0g;
                                        Context context8 = c1517978j.A00;
                                        C24750yX.A0G(context8, 0);
                                        C7Yu c7Yu = (C7Yu) C272118f.A01(148178);
                                        FbUserSession fbUserSession10 = storySeenNotificationHandlerImplementation2.A00;
                                        DirectMessageStorySeenNotification directMessageStorySeenNotification = (DirectMessageStorySeenNotification) messagingNotification;
                                        C24750yX.A0G(fbUserSession10, 0);
                                        C24750yX.A0G(directMessageStorySeenNotification, 2);
                                        String str16 = directMessageStorySeenNotification.A01;
                                        C5V0 c5v0A023 = ((C100474md) AbstractC272018e.A07(context8, 67056)).A02(context8, fbUserSession10, directMessageStorySeenNotification, i);
                                        c5v0A023.A0L(str16);
                                        c5v0A023.A09(C273418w.A00(c7Yu.A00));
                                        c5v0A023.A0g = true;
                                        User userAwz = ((AnonymousClass497) C273418w.A0D(c7Yu.A01)).Awz();
                                        String strValueOf = userAwz == null ? null : String.valueOf(userAwz.A0R);
                                        AbstractC38141kx abstractC38141kx = directMessageStorySeenNotification.A00;
                                        String strA0K = null;
                                        if (abstractC38141kx != null && (abstractC38141kxA0G = abstractC38141kx.A0G("dt")) != null) {
                                            strA0K = abstractC38141kxA0G.A0K();
                                        }
                                        if (strValueOf == null || strA0K == null) {
                                            C273418w.A0G(c7Yu.A02);
                                            intent = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H("fb-messenger://threads"));
                                        } else {
                                            intent = new Intent("android.intent.action.VIEW", C122035or.A02(strValueOf, strA0K, "viewer_sheet", null));
                                        }
                                        A0S(intent);
                                        intent.putExtra("trigger", "notification");
                                        C126775xz c126775xz3 = (C126775xz) AbstractC272018e.A07(context8, 100516);
                                        PendingIntent pendingIntentA052 = c126775xz3.A05(intent, directMessageStorySeenNotification, i);
                                        if (pendingIntentA052 != null) {
                                            c5v0A023.A0A(pendingIntentA052);
                                            c5v0A023.A0B(c126775xz3.A0D(directMessageStorySeenNotification, null, i));
                                        }
                                        C1518078k.A04(c5v0A023, c7Yu.A03);
                                        c5v0A023.A0K(context8.getString(2132018603));
                                        c5v0A023.A0M(true);
                                        c5v0A023.A0J(str16);
                                        ((C1518078k) c5v0A023).A03 = 4;
                                        c5v0A023.A07(2);
                                        A0Z(c5v0A023, directMessageStorySeenNotification, AbstractC272018e.A07(context8, 67054), i);
                                        numA06 = C0RG.A01;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA06 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                } else if (i == 10068) {
                                    if (c1517978j.A25 == null) {
                                        c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                        c1yeA00.A02("messaging.nativepagereply.notification.pageadminincomingcall.notificationhandler.PageAdminIncomingCallNotificationHandlerImpl");
                                        try {
                                            try {
                                                C4H2 c4h29 = c1517978j.A02;
                                                if (c4h29 == null || (boolBZU3 = c4h29.BZU("com.facebook.messaging.nativepagereply.notification.plugins.pageadminincomingcall.NativepagereplyNotificationPageadminincomingcallKillSwitch")) == null) {
                                                    int i16 = C1Y5.A00;
                                                    int i17 = C7OH.A00;
                                                    if (i17 != i16 || (bool3 = C7OH.A01) == null) {
                                                        if (C7OH.A01 == null || i17 != i16) {
                                                            atomicInteger.getAndIncrement();
                                                            c1yeA00.A03("messaging.nativepagereply.notification.pageadminincomingcall.NativepagereplyNotificationPageadminincomingcallKillSwitch");
                                                            try {
                                                                try {
                                                                    C7OH.A01 = true;
                                                                    C7OH.A00 = i16;
                                                                } catch (Exception e12) {
                                                                    throw e12;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        zBooleanValue2 = C7OH.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue2 = bool3.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue2 = boolBZU3.booleanValue();
                                                }
                                                if (zBooleanValue2) {
                                                    FbUserSession fbUserSession11 = c1517978j.A01;
                                                    C24750yX.A0G(fbUserSession11, 1);
                                                    PageAdminIncomingCallNotificationHandlerImpl pageAdminIncomingCallNotificationHandlerImpl = new PageAdminIncomingCallNotificationHandlerImpl();
                                                    pageAdminIncomingCallNotificationHandlerImpl.A00 = fbUserSession11;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0i = pageAdminIncomingCallNotificationHandlerImpl;
                                                    obj3 = C1Y5.A02;
                                                } else {
                                                    obj3 = C1Y5.A03;
                                                }
                                                c1517978j.A25 = obj3;
                                                C18P.A17(c1yeA00);
                                            } catch (Exception e13) {
                                                c1517978j.A25 = C1Y5.A03;
                                                throw e13;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            j = c1yeA00.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A25 != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.notification.pageadminincomingcall.notificationhandler.PageAdminIncomingCallNotificationHandlerImpl", "displayNotification");
                                        PageAdminIncomingCallNotificationHandlerImpl pageAdminIncomingCallNotificationHandlerImpl2 = c1517978j.A0i;
                                        Context context9 = c1517978j.A00;
                                        C24750yX.A0G(context9, 0);
                                        PageAdminIncomingCallNotification pageAdminIncomingCallNotification = (PageAdminIncomingCallNotification) messagingNotification;
                                        C126775xz c126775xz4 = (C126775xz) AbstractC272018e.A07(context9, 100516);
                                        PendingIntent pendingIntentA053 = c126775xz4.A05(new Intent(), pageAdminIncomingCallNotification, i);
                                        PendingIntent pendingIntentA0D3 = c126775xz4.A0D(pageAdminIncomingCallNotification, null, i);
                                        FXN fxn = (FXN) AbstractC272018e.A07(context9, 98807);
                                        FbUserSession fbUserSession12 = pageAdminIncomingCallNotificationHandlerImpl2.A00;
                                        C24750yX.A0G(fbUserSession12, 0);
                                        C24750yX.A0G(pageAdminIncomingCallNotification, 1);
                                        C5V0 c5v0A00 = A0D(fxn.A01).A00(context9, fbUserSession12, i);
                                        c5v0A00.A0K(pageAdminIncomingCallNotification.A01);
                                        String string3 = pageAdminIncomingCallNotification.A00;
                                        if (string3 == null || string3.length() <= 0) {
                                            string3 = context9.getString(2132032169, "Messenger");
                                            C24750yX.A0C(string3);
                                        }
                                        c5v0A00.A0J(string3);
                                        c5v0A00.A0A(pendingIntentA053);
                                        c5v0A00.A0B(pendingIntentA0D3);
                                        c5v0A00.A08(C01892.voip_titlebar_button_white_icon);
                                        ((C1518078k) c5v0A00).A03 = 1;
                                        ((C1518078k) c5v0A00).A01 = context9.getColor(C01872._name_removed__res_0x7f1802a5);
                                        c5v0A00.A0M(true);
                                        Notification notificationA06 = c5v0A00.A06();
                                        C24750yX.A0C(notificationA06);
                                        ((AnonymousClass531) C273418w.A0D(fxn.A02)).A07(notificationA06, pageAdminIncomingCallNotification, i);
                                        numA06 = C0RG.A01;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA06 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                } else if (i == 10075) {
                                    if (c1517978j.A1b == null) {
                                        try {
                                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                            c1yeA00.A02("messaging.business.bizrtc.notification.pageincomingcall.notificationhandler.PageIncomingCallNotificationHandlerImpl");
                                            try {
                                                C4H2 c4h210 = c1517978j.A02;
                                                if (c4h210 == null || (boolBZU2 = c4h210.BZU("com.facebook.messaging.business.bizrtc.notification.plugins.pageincomingcall.BusinessBizrtcNotificationPageincomingcallKillSwitch")) == null) {
                                                    int i18 = C1Y5.A00;
                                                    int i19 = C7NU.A00;
                                                    if (i19 != i18 || (bool2 = C7NU.A01) == null) {
                                                        if (C7NU.A01 == null || i19 != i18) {
                                                            atomicInteger.getAndIncrement();
                                                            c1yeA00.A03("messaging.business.bizrtc.notification.pageincomingcall.BusinessBizrtcNotificationPageincomingcallKillSwitch");
                                                            try {
                                                                try {
                                                                    C7NU.A01 = true;
                                                                    C7NU.A00 = i18;
                                                                    c1yeA00.A01();
                                                                } catch (Exception e14) {
                                                                    throw e14;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        zBooleanValue = C7NU.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue = bool2.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue = boolBZU2.booleanValue();
                                                }
                                                if (zBooleanValue) {
                                                    FbUserSession fbUserSession13 = c1517978j.A01;
                                                    C24750yX.A0G(fbUserSession13, 1);
                                                    PageIncomingCallNotificationHandlerImpl pageIncomingCallNotificationHandlerImpl = new PageIncomingCallNotificationHandlerImpl();
                                                    pageIncomingCallNotificationHandlerImpl.A00 = fbUserSession13;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0E = pageIncomingCallNotificationHandlerImpl;
                                                    obj2 = C1Y5.A02;
                                                } else {
                                                    obj2 = C1Y5.A03;
                                                }
                                                c1517978j.A1b = obj2;
                                                C18P.A17(c1yeA00);
                                            } catch (Exception e15) {
                                                c1517978j.A1b = C1Y5.A03;
                                                throw e15;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            j = c1yeA00.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A1b != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.business.bizrtc.notification.pageincomingcall.notificationhandler.PageIncomingCallNotificationHandlerImpl", "displayNotification");
                                        PageIncomingCallNotificationHandlerImpl pageIncomingCallNotificationHandlerImpl2 = c1517978j.A0E;
                                        Context context10 = c1517978j.A00;
                                        C24750yX.A0G(context10, 0);
                                        PageIncomingCallNotification pageIncomingCallNotification = (PageIncomingCallNotification) messagingNotification;
                                        String str17 = pageIncomingCallNotification.A06;
                                        if (!C24750yX.areEqual(str17, "offer")) {
                                            boolean z3 = C24750yX.areEqual(str17, "RING");
                                            String str18 = pageIncomingCallNotification.A06;
                                            if (C24750yX.areEqual(str18, "other_dismiss") || C24750yX.areEqual(str18, "hang_up")) {
                                                z = true;
                                                if (z3) {
                                                    i3 = 0;
                                                    if (z) {
                                                        i3 = 10010;
                                                    }
                                                } else {
                                                    i3 = 10075;
                                                }
                                                Intent intent2 = new Intent();
                                                C126775xz c126775xz5 = (C126775xz) AbstractC272018e.A07(context10, 100516);
                                                PendingIntent pendingIntentA054 = c126775xz5.A05(intent2, pageIncomingCallNotification, i3);
                                                PendingIntent pendingIntentA0D4 = c126775xz5.A0D(pageIncomingCallNotification, null, i3);
                                                c271918d = new C271918d(context10, 100706);
                                                str = pageIncomingCallNotification.A06;
                                                if (!C24750yX.areEqual(str, "offer") || C24750yX.areEqual(str, "RING")) {
                                                    C34685Gdd c34685Gdd = (C34685Gdd) c271918d.get();
                                                    FbUserSession fbUserSession14 = pageIncomingCallNotificationHandlerImpl2.A00;
                                                    C24750yX.A0G(fbUserSession14, 0);
                                                    if (C34685Gdd.A05(pageIncomingCallNotification)) {
                                                        Object systemService = context10.getSystemService("power");
                                                        if (!(systemService instanceof PowerManager) || (powerManager2 = (PowerManager) systemService) == null || !powerManager2.isScreenOn()) {
                                                            Object systemService2 = context10.getSystemService("power");
                                                            if (!(systemService2 instanceof PowerManager) || (powerManager = (PowerManager) systemService2) == null) {
                                                                wakeLockNewWakeLock = null;
                                                            } else {
                                                                wakeLockNewWakeLock = powerManager.newWakeLock(805306394, C34685Gdd.__redex_internal_original_name);
                                                                C0HQ.A02(wakeLockNewWakeLock, C34685Gdd.__redex_internal_original_name);
                                                                C0HT.A02(wakeLockNewWakeLock);
                                                            }
                                                            c34685Gdd.A00 = wakeLockNewWakeLock;
                                                            if (wakeLockNewWakeLock != null) {
                                                                wakeLockNewWakeLock.acquire(60000L);
                                                                C0HQ.A01(wakeLockNewWakeLock, 60000L);
                                                            }
                                                        }
                                                        if (pageIncomingCallNotification.A08 == null) {
                                                            strA0t = null;
                                                        } else {
                                                            strA0t = pageIncomingCallNotification.A03;
                                                            if (strA0t == null) {
                                                                strA0t = C18N.A0t(context10, 2132030038);
                                                            }
                                                        }
                                                        String str19 = pageIncomingCallNotification.A08;
                                                        String string4 = str19 == null ? null : context10.getString(2132030037, str19);
                                                        if (strA0t == null || strA0t.length() == 0 || string4 == null || string4.length() == 0) {
                                                            numA06 = C0RG.A0u;
                                                        } else {
                                                            C5V0 c5v0A002 = ((C100474md) AbstractC272018e.A07(context10, 67056)).A00(context10, fbUserSession14, i3);
                                                            c5v0A002.A0K(strA0t);
                                                            c5v0A002.A0J(string4);
                                                            int i20 = i3;
                                                            c5v0A002.A0A(C34685Gdd.A00(pendingIntentA054, context10, pageIncomingCallNotification, c34685Gdd, "NOTIFICATION", i20));
                                                            SpannableString spannableString = new SpannableString(context10.getString(2132032093));
                                                            spannableString.setSpan(new ForegroundColorSpan(context10.getColor(C01872._name_removed__res_0x7f180302)), 0, spannableString.length(), 0);
                                                            c5v0A002.A0C(C34685Gdd.A00(pendingIntentA054, context10, pageIncomingCallNotification, c34685Gdd, "DECLINE", i20), spannableString, C01892.voip_end_call_white);
                                                            SpannableString spannableString2 = new SpannableString(context10.getString(2132031974));
                                                            spannableString2.setSpan(new ForegroundColorSpan(context10.getColor(C01872._name_removed__res_0x7f18037f)), 0, spannableString2.length(), 0);
                                                            c5v0A002.A0C(C34685Gdd.A00(pendingIntentA054, context10, pageIncomingCallNotification, c34685Gdd, "ACCEPT", i20), spannableString2, C01892.voip_accept_call_white);
                                                            c5v0A002.A0B(((C126775xz) AbstractC272018e.A07(context10, 100516)).A08(C34685Gdd.A01(pageIncomingCallNotification, "DELETE").addFlags(268435456), pageIncomingCallNotification, C0RG.A00, null, i20));
                                                            c5v0A002.A0B = pendingIntentA054;
                                                            C1518078k.A03(c5v0A002, 128, true);
                                                            c5v0A002.A08(C01892.voip_titlebar_button_white_icon);
                                                            ((C1518078k) c5v0A002).A03 = 2;
                                                            c5v0A002.A0M(false);
                                                            ((C1518078k) c5v0A002).A01 = context10.getColor(C01872._name_removed__res_0x7f1802a5);
                                                            String str20 = pageIncomingCallNotification.A04;
                                                            if (str20 == null || str20.length() == 0 || (c2cdA01 = C2CD.A01(str20)) == null) {
                                                                Notification notificationA062 = c5v0A002.A06();
                                                                C24750yX.A0C(notificationA062);
                                                                C34685Gdd.A04(notificationA062, pendingIntentA054, pendingIntentA0D4, context10, fbUserSession14, pageIncomingCallNotification, c34685Gdd, i3, false);
                                                                numA06 = C0RG.A01;
                                                            } else {
                                                                ((C2DT) ((C0M4) c34685Gdd.A03.getValue()).get()).A09(c2cdA01, C34685Gdd.A09).DDv(new C31707Er8(pendingIntentA054, pendingIntentA0D4, context10, c5v0A002, fbUserSession14, pageIncomingCallNotification, c34685Gdd, i20), C1E5.A01);
                                                                numA06 = C0RG.A0Y;
                                                            }
                                                        }
                                                    } else {
                                                        numA06 = C0RG.A0N;
                                                    }
                                                } else {
                                                    numA06 = z ? ((C34685Gdd) c271918d.get()).A06(pendingIntentA054, pendingIntentA0D4, context10, pageIncomingCallNotificationHandlerImpl2.A00, pageIncomingCallNotification, C0RG.A00, i3) : C0RG.A15;
                                                }
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                                c1ye.A00();
                                                if (numA06 != C0RG.A01) {
                                                }
                                            } else {
                                                z = false;
                                                if (C24750yX.areEqual(str18, "DISMISS")) {
                                                }
                                                if (z3) {
                                                }
                                                Intent intent22 = new Intent();
                                                C126775xz c126775xz52 = (C126775xz) AbstractC272018e.A07(context10, 100516);
                                                PendingIntent pendingIntentA0542 = c126775xz52.A05(intent22, pageIncomingCallNotification, i3);
                                                PendingIntent pendingIntentA0D42 = c126775xz52.A0D(pageIncomingCallNotification, null, i3);
                                                c271918d = new C271918d(context10, 100706);
                                                str = pageIncomingCallNotification.A06;
                                                if (C24750yX.areEqual(str, "offer")) {
                                                    C34685Gdd c34685Gdd2 = (C34685Gdd) c271918d.get();
                                                    FbUserSession fbUserSession142 = pageIncomingCallNotificationHandlerImpl2.A00;
                                                    C24750yX.A0G(fbUserSession142, 0);
                                                    if (C34685Gdd.A05(pageIncomingCallNotification)) {
                                                    }
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                    c1ye.A00();
                                                    if (numA06 != C0RG.A01) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                } else {
                                    if (i != 10188) {
                                        A0M(context, fbUserSession, c1517978j, c7xn, messagingNotification, c1ye, c1073352k, r32, atomicInteger, i);
                                        return;
                                    }
                                    if (c1517978j.A2a == null) {
                                        C1YE c1yeA007 = C1517978j.A00(c1517978j, atomicInteger);
                                        c1yeA007.A02("messaging.rtc.tryareffect.notificationhandler.TryArEffectNotificationHandlerImpl");
                                        try {
                                            try {
                                                C4H2 c4h211 = c1517978j.A02;
                                                if (c4h211 == null || (boolBZU = c4h211.BZU("com.facebook.messaging.rtc.plugins.tryareffect.RtcTryareffectKillSwitch")) == null) {
                                                    int i21 = C1Y5.A00;
                                                    zA00 = (C7X4.A00 != i21 || (bool = C7X4.A01) == null) ? C7X4.A00(c1yeA007, atomicInteger, i21) : bool.booleanValue();
                                                } else {
                                                    zA00 = boolBZU.booleanValue();
                                                }
                                                if (zA00) {
                                                    FbUserSession fbUserSession15 = c1517978j.A01;
                                                    C24750yX.A0G(fbUserSession15, 1);
                                                    TryArEffectNotificationHandlerImpl tryArEffectNotificationHandlerImpl = new TryArEffectNotificationHandlerImpl();
                                                    tryArEffectNotificationHandlerImpl.A00 = fbUserSession15;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A1E = tryArEffectNotificationHandlerImpl;
                                                    obj = C1Y5.A02;
                                                } else {
                                                    obj = C1Y5.A03;
                                                }
                                                c1517978j.A2a = obj;
                                                C18P.A17(c1yeA007);
                                            } catch (Exception e16) {
                                                c1517978j.A2a = C1Y5.A03;
                                                throw e16;
                                            }
                                        } finally {
                                            th = th;
                                            if (!zA0F2) {
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A2a != C1Y5.A03) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.rtc.tryareffect.notificationhandler.TryArEffectNotificationHandlerImpl", "displayNotification");
                                        Context context11 = c1517978j.A00;
                                        C24750yX.A0G(context11, 0);
                                        SparkArTestEffectInCallNotification sparkArTestEffectInCallNotification = (SparkArTestEffectInCallNotification) messagingNotification;
                                        C24750yX.A0G(sparkArTestEffectInCallNotification, 2);
                                        String str21 = sparkArTestEffectInCallNotification.A01;
                                        String str22 = sparkArTestEffectInCallNotification.A00;
                                        Intent intentA082 = AnonymousClass001.A08("com.facebook.orca.ar.APPLY_AR_TEST_EFFECT");
                                        intentA082.putExtra(AnonymousClass000.A00(68), str21);
                                        intentA082.putExtra("crypto_hash", str22);
                                        C09a.A00().A0E().A0I(context11, intentA082);
                                        numA06 = C0RG.A01;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA06 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i2 = 820237276;
                                C0CT.A00(j, i2);
                                throw th;
                            }
                        } catch (Exception e17) {
                            throw e17;
                        }
                    }
                    ((C5JQ) c1073352k.A0O.get()).A02(fbUserSession, messagingNotification);
                } catch (Throwable th13) {
                    c1ye.A00();
                    throw th13;
                }
            } catch (Exception e18) {
                throw e18;
            }
        } finally {
            th = th;
            if (!zA0F) {
            }
            i2 = 820237276;
            C0CT.A00(j, i2);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x09c4 A[Catch: Exception -> 0x101b, all -> 0x101d, TryCatch #34 {all -> 0x101d, blocks: (B:727:0x00a5, B:1291:0x101c, B:761:0x01b1, B:763:0x023b, B:765:0x0244, B:767:0x026e, B:766:0x0247, B:769:0x0279, B:771:0x028a, B:773:0x0297, B:774:0x029f, B:811:0x033c, B:859:0x0463, B:896:0x0537, B:933:0x062e, B:935:0x0664, B:936:0x066c, B:938:0x0683, B:939:0x0689, B:976:0x0752, B:977:0x07aa, B:978:0x07ae, B:980:0x07cd, B:981:0x07d0, B:1029:0x08cc, B:1066:0x099b, B:1068:0x09b2, B:1069:0x09b4, B:1071:0x09b7, B:1077:0x09be, B:1080:0x09c8, B:1082:0x09d7, B:1085:0x09f2, B:1087:0x0a27, B:1089:0x0a35, B:1091:0x0a43, B:1092:0x0a56, B:1094:0x0a64, B:1096:0x0a72, B:1097:0x0a8d, B:1084:0x09e3, B:1076:0x09bd, B:1079:0x09c4, B:1134:0x0b6a, B:1136:0x0b7d, B:1137:0x0b93, B:1139:0x0ba4, B:1140:0x0bc2, B:1177:0x0d4d, B:1179:0x0d56, B:1181:0x0d5c, B:1183:0x0d6e, B:1184:0x0d73, B:1185:0x0d77, B:1186:0x0d7d, B:1188:0x0d81, B:1189:0x0d94, B:1191:0x0db9, B:1192:0x0dc1, B:1195:0x0e10, B:1197:0x0e1d, B:1198:0x0e36, B:1235:0x0ed3, B:1237:0x0edc, B:1239:0x0ee2, B:1241:0x0ee6, B:1242:0x0ef6, B:1244:0x0efc, B:1246:0x0f08, B:1248:0x0f17, B:1250:0x0f29, B:1249:0x0f26, B:1251:0x0f2d, B:1253:0x0f31, B:1254:0x0f34, B:1256:0x0f52, B:1257:0x0f5a, B:1260:0x0fa4), top: B:1321:0x0017, outer: #10, inners: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:1269:0x0fcb  */
    /* JADX WARN: Removed duplicated region for block: B:1273:0x0fd3  */
    /* JADX WARN: Removed duplicated region for block: B:1276:0x0fe0  */
    /* JADX WARN: Type inference failed for: r3v108, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v110, types: [X.1YE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0M(Context context, FbUserSession fbUserSession, C1517978j c1517978j, C7XN c7xn, MessagingNotification messagingNotification, C1YE c1ye, C1073352k c1073352k, Object obj, AtomicInteger atomicInteger, int i) {
        Integer numA02;
        long j;
        long j2;
        boolean zA00;
        Boolean bool;
        Object obj2;
        Boolean boolBZU;
        boolean zA002;
        Boolean bool2;
        Object obj3;
        Boolean boolBZU2;
        boolean zA003;
        Boolean bool3;
        Object obj4;
        Boolean boolBZU3;
        ThreadKey threadKey;
        Uri uriA0H;
        boolean zA004;
        Boolean bool4;
        Object obj5;
        Boolean boolBZU4;
        C1YE c1yeA00;
        boolean zBooleanValue;
        Boolean bool5;
        Object obj6;
        Boolean boolBZU5;
        boolean zA005;
        Boolean bool6;
        Object obj7;
        Boolean boolBZU6;
        boolean zA006;
        Boolean bool7;
        Object obj8;
        Boolean boolBZU7;
        boolean zA007;
        Boolean bool8;
        Object obj9;
        Boolean boolBZU8;
        boolean zBooleanValue2;
        Boolean bool9;
        Object obj10;
        Boolean boolBZU9;
        boolean zA008;
        Boolean bool10;
        Object obj11;
        Boolean boolBZU10;
        boolean zA009;
        Boolean bool11;
        Object obj12;
        Boolean boolBZU11;
        C110905Ic c110905IcA0C;
        PushProperty pushProperty;
        String str;
        C110905Ic c110905IcA0C2;
        PushProperty pushProperty2;
        String str2;
        boolean zA0F;
        boolean zBooleanValue3;
        Boolean bool12;
        Object obj13;
        Boolean boolBZU12;
        try {
            try {
                try {
                    if (i == 10077) {
                        if (c1517978j.A1x == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.integrity.supportinbox.notify.handler.SupportInboxNotificationHandlerImpl");
                            try {
                                try {
                                    C4H2 c4h2 = c1517978j.A02;
                                    if (c4h2 == null || (boolBZU12 = c4h2.BZU("com.facebook.messaging.integrity.supportinbox.plugins.notify.IntegritySupportinboxNotifyKillSwitch")) == null) {
                                        int i2 = C1Y5.A00;
                                        int i3 = AbstractC155497Nw.A00;
                                        if (i3 != i2 || (bool12 = AbstractC155497Nw.A01) == null) {
                                            if (AbstractC155497Nw.A01 == null || i3 != i2) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.integrity.supportinbox.notify.IntegritySupportinboxNotifyKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155497Nw.A01 = true;
                                                        AbstractC155497Nw.A00 = i2;
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue3 = AbstractC155497Nw.A01.booleanValue();
                                        } else {
                                            zBooleanValue3 = bool12.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue3 = boolBZU12.booleanValue();
                                    }
                                    if (zBooleanValue3) {
                                        Context context2 = c1517978j.A00;
                                        FbUserSession fbUserSessionA09 = A09(c1517978j, context2, 1, 2);
                                        SupportInboxNotificationHandlerImpl supportInboxNotificationHandlerImpl = new SupportInboxNotificationHandlerImpl();
                                        supportInboxNotificationHandlerImpl.A00 = context2;
                                        supportInboxNotificationHandlerImpl.A01 = fbUserSessionA09;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0a = supportInboxNotificationHandlerImpl;
                                        obj13 = C1Y5.A02;
                                    } else {
                                        obj13 = C1Y5.A03;
                                    }
                                    c1517978j.A1x = obj13;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e2) {
                                    c1517978j.A1x = C1Y5.A03;
                                    throw e2;
                                }
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                                C0CT.A00(j2, -1763805368);
                                throw th;
                            }
                        }
                        if (c1517978j.A1x != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.integrity.supportinbox.notify.handler.SupportInboxNotificationHandlerImpl", "displayNotification");
                            SupportInboxNotificationHandlerImpl supportInboxNotificationHandlerImpl2 = c1517978j.A0a;
                            Context context3 = supportInboxNotificationHandlerImpl2.A00;
                            C200599fA c200599fA = (C200599fA) C273318u.A05(context3, 66971);
                            FbUserSession fbUserSession2 = supportInboxNotificationHandlerImpl2.A01;
                            MessengerSupportInboxNotification messengerSupportInboxNotification = (MessengerSupportInboxNotification) messagingNotification;
                            C104894vt c104894vt = (C104894vt) c200599fA.A00.get();
                            String strValueOf = String.valueOf(messengerSupportInboxNotification.A00);
                            C24750yX.A0G(c104894vt, 0);
                            String strA01 = c104894vt.A01("SUPPORT_INBOX_ITEM_DETAIL_ACTION");
                            C24750yX.A0C(strA01);
                            Intent intentA08 = AnonymousClass001.A08(strA01);
                            intentA08.putExtra("item_id", strValueOf);
                            intentA08.putExtra(ECE.A00(83), (String) null);
                            C0M4 c0m4 = c200599fA.A02;
                            PendingIntent pendingIntentA0A = ((C126775xz) c0m4.get()).A0A(intentA08, messengerSupportInboxNotification, null, 10077);
                            PendingIntent pendingIntentA0D = ((C126775xz) c0m4.get()).A0D(messengerSupportInboxNotification, null, 10077);
                            C5V0 c5v0A02 = ((C100474md) c200599fA.A01.get()).A02(context3, fbUserSession2, messengerSupportInboxNotification, 10077);
                            c5v0A02.A0K(messengerSupportInboxNotification.A01);
                            c5v0A02.A0A(pendingIntentA0A);
                            c5v0A02.A0B(pendingIntentA0D);
                            c5v0A02.A0M(true);
                            ((AnonymousClass531) c200599fA.A04.get()).A08(c5v0A02.A06(), messengerSupportInboxNotification, null, 10077);
                            messengerSupportInboxNotification.A02 = true;
                            ((MessagingNotification) messengerSupportInboxNotification).A00 = true;
                            ((C5JQ) c200599fA.A03.get()).A02(fbUserSession2, messengerSupportInboxNotification);
                            numA02 = C0RG.A01;
                            C24750yX.A0C(numA02);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01 && numA02 != C0RG.A0Y) {
                                if (numA02 != C0RG.A00) {
                                    c110905IcA0C2 = A0C(c1073352k);
                                    pushProperty2 = messagingNotification.A03;
                                    str2 = "d2_should_not_show";
                                } else if (numA02 == C0RG.A0j) {
                                    c110905IcA0C2 = A0C(c1073352k);
                                    pushProperty2 = messagingNotification.A03;
                                    str2 = "feature_disabled";
                                } else {
                                    if (numA02 != C0RG.A0N) {
                                        if (numA02 == C0RG.A0u) {
                                            c110905IcA0C = A0C(c1073352k);
                                            pushProperty = messagingNotification.A03;
                                            str = "missing_data";
                                        } else {
                                            if (numA02 != C0RG.A15) {
                                                return;
                                            }
                                            c110905IcA0C = A0C(c1073352k);
                                            pushProperty = messagingNotification.A03;
                                            str = "push_handler_error";
                                        }
                                        c110905IcA0C.A08(pushProperty, str);
                                        return;
                                    }
                                    c110905IcA0C2 = A0C(c1073352k);
                                    pushProperty2 = messagingNotification.A03;
                                    str2 = "already_shown";
                                }
                                c110905IcA0C2.A09(pushProperty2, str2);
                                return;
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 30948) {
                        if (c1517978j.A2W == null) {
                            C1YE c1yeA002 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA002.A02("messaging.rtc.bic.bicconsentrequest.notificationhandler.BicConsentRequestNotificationHandlerImpl");
                            try {
                                try {
                                    C4H2 c4h22 = c1517978j.A02;
                                    if (c4h22 == null || (boolBZU11 = c4h22.BZU("com.facebook.messaging.rtc.bic.plugins.bicconsentrequest.RtcBicBicconsentrequestKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        zA009 = (C7X1.A00 != i4 || (bool11 = C7X1.A01) == null) ? C7X1.A00(c1yeA002, atomicInteger, i4) : bool11.booleanValue();
                                    } else {
                                        zA009 = boolBZU11.booleanValue();
                                    }
                                    if (zA009) {
                                        Context context4 = c1517978j.A00;
                                        FbUserSession fbUserSessionA092 = A09(c1517978j, context4, 1, 2);
                                        BicConsentRequestNotificationHandlerImpl bicConsentRequestNotificationHandlerImpl = new BicConsentRequestNotificationHandlerImpl();
                                        bicConsentRequestNotificationHandlerImpl.A00 = context4;
                                        bicConsentRequestNotificationHandlerImpl.A01 = fbUserSessionA092;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A1A = bicConsentRequestNotificationHandlerImpl;
                                        obj12 = C1Y5.A02;
                                    } else {
                                        obj12 = C1Y5.A03;
                                    }
                                    c1517978j.A2W = obj12;
                                    C18P.A17(c1yeA002);
                                } catch (Throwable th) {
                                    th = th;
                                    j2 = c1yeA002.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    C0CT.A00(j2, -1763805368);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                c1517978j.A2W = C1Y5.A03;
                                throw e3;
                            }
                        }
                        if (c1517978j.A2W != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.rtc.bic.bicconsentrequest.notificationhandler.BicConsentRequestNotificationHandlerImpl", "displayNotification");
                            BicConsentRequestNotificationHandlerImpl bicConsentRequestNotificationHandlerImpl2 = c1517978j.A1A;
                            C156917Xa c156917Xa = (C156917Xa) AbstractC272018e.A05(148182);
                            FbUserSession fbUserSession3 = bicConsentRequestNotificationHandlerImpl2.A01;
                            Context context5 = bicConsentRequestNotificationHandlerImpl2.A00;
                            BICConsentRequestNotification bICConsentRequestNotification = (BICConsentRequestNotification) messagingNotification;
                            C24750yX.A0G(fbUserSession3, 0);
                            C24750yX.A0G(context5, 1);
                            C24750yX.A0G(bICConsentRequestNotification, 2);
                            AnonymousClass531 anonymousClass531 = (AnonymousClass531) AbstractC272018e.A07(context5, 67054);
                            C100474md c100474md = (C100474md) AbstractC272018e.A07(context5, 67056);
                            C122035or c122035or = (C122035or) C272118f.A01(98402);
                            C78773lK c78773lK = (C78773lK) C272118f.A01(81983);
                            C126775xz c126775xz = (C126775xz) AbstractC272018e.A07(context5, 100516);
                            String str3 = bICConsentRequestNotification.A01;
                            C5V0 c5v0A022 = c100474md.A02(context5, fbUserSession3, bICConsentRequestNotification, i);
                            c5v0A022.A0L(str3);
                            c5v0A022.A09(C273418w.A00(c156917Xa.A00));
                            c5v0A022.A0g = true;
                            C24750yX.A0K(c122035or, "null cannot be cast to non-null type com.facebook.messaging.intents.OrcaMessagingIntentUris");
                            ThreadKey threadKey2 = bICConsentRequestNotification.A00;
                            Uri uriA09 = c122035or.A09(threadKey2);
                            C24750yX.A0C(uriA09);
                            Intent intentA0D = AbstractC93734aB.A0D(uriA09);
                            A0S(intentA0D);
                            intentA0D.putExtra("trigger", "notification");
                            PendingIntent pendingIntentA05 = c126775xz.A05(intentA0D, bICConsentRequestNotification, i);
                            if (pendingIntentA05 != null) {
                                c5v0A022.A0A(pendingIntentA05);
                                PendingIntent pendingIntentA0D2 = c126775xz.A0D(bICConsentRequestNotification, null, i);
                                if (pendingIntentA0D2 != null) {
                                    c5v0A022.A0B(pendingIntentA0D2);
                                } else {
                                    C18960nH.A0E("BICConsentRequestNotificationHandler", "deleteIntent is null");
                                }
                            }
                            ((C1518078k) c5v0A022).A01 = c78773lK.A00();
                            c5v0A022.A0K(context5.getString(2132018603));
                            c5v0A022.A0M(true);
                            c5v0A022.A0J(str3);
                            ((C1518078k) c5v0A022).A03 = 4;
                            c5v0A022.A07(2);
                            Notification notificationA06 = c5v0A022.A06();
                            C24750yX.A0C(notificationA06);
                            anonymousClass531.A07(notificationA06, bICConsentRequestNotification, i);
                            if (threadKey2 != null) {
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "bic_consent_request_notification_impression");
                                if (c62112rgA0A.isSampled()) {
                                    try {
                                        AbstractC93744aC.A1A(c62112rgA0A, threadKey2.A02);
                                        AbstractC93754aD.A19(c62112rgA0A, threadKey2);
                                        c62112rgA0A.Beo();
                                    } catch (Exception e4) {
                                        C18960nH.A0Q("BICConsentRequestNotificationHandler", e4, "logBicConsentRequestNotificationImpression failure");
                                    }
                                }
                            }
                            numA02 = C0RG.A01;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                                if (numA02 != C0RG.A00) {
                                }
                                c110905IcA0C2.A09(pushProperty2, str2);
                                return;
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 10226) {
                        if (c1517978j.A21 == null) {
                            C1YE c1yeA003 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA003.A02("messaging.montage.notify.addyours.handler.MessengerStoriesAddYoursNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h23 = c1517978j.A02;
                                    if (c4h23 == null || (boolBZU10 = c4h23.BZU("com.facebook.messaging.montage.notify.plugins.addyours.MontageNotifyAddyoursKillSwitch")) == null) {
                                        int i5 = C1Y5.A00;
                                        zA008 = (AbstractC156737Wh.A00 != i5 || (bool10 = AbstractC156737Wh.A01) == null) ? AbstractC156737Wh.A00(c1yeA003, atomicInteger, i5) : bool10.booleanValue();
                                    } else {
                                        zA008 = boolBZU10.booleanValue();
                                    }
                                    if (zA008) {
                                        Context context6 = c1517978j.A00;
                                        FbUserSession fbUserSessionA093 = A09(c1517978j, context6, 1, 2);
                                        MessengerStoriesAddYoursNotificationHandlerImplementation messengerStoriesAddYoursNotificationHandlerImplementation = new MessengerStoriesAddYoursNotificationHandlerImplementation();
                                        messengerStoriesAddYoursNotificationHandlerImplementation.A00 = context6;
                                        messengerStoriesAddYoursNotificationHandlerImplementation.A01 = fbUserSessionA093;
                                        messengerStoriesAddYoursNotificationHandlerImplementation.A04 = AbstractC93734aB.A0Z();
                                        messengerStoriesAddYoursNotificationHandlerImplementation.A02 = A0A(context6);
                                        messengerStoriesAddYoursNotificationHandlerImplementation.A05 = AbstractC93734aB.A0e(context6);
                                        messengerStoriesAddYoursNotificationHandlerImplementation.A03 = A0B(context6);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0e = messengerStoriesAddYoursNotificationHandlerImplementation;
                                        obj11 = C1Y5.A02;
                                    } else {
                                        obj11 = C1Y5.A03;
                                    }
                                    c1517978j.A21 = obj11;
                                    C18P.A17(c1yeA003);
                                } catch (Throwable th2) {
                                    th = th2;
                                    j2 = c1yeA003.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    C0CT.A00(j2, -1763805368);
                                    throw th;
                                }
                            } catch (Exception e5) {
                                c1517978j.A21 = C1Y5.A03;
                                throw e5;
                            }
                        }
                        if (c1517978j.A21 != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.montage.notify.addyours.handler.MessengerStoriesAddYoursNotificationHandlerImplementation", "displayNotification");
                            MessengerStoriesAddYoursNotificationHandlerImplementation messengerStoriesAddYoursNotificationHandlerImplementation2 = c1517978j.A0e;
                            MessengerStoriesNotification messengerStoriesNotification = (MessengerStoriesNotification) messagingNotification;
                            Intent intentPutExtra = A05().setData(C122035or.A02(messengerStoriesNotification.A03, messengerStoriesNotification.A02, "", null)).putExtra("from_notification", true);
                            C24750yX.A0C(intentPutExtra);
                            PendingIntent pendingIntentA02 = A02(intentPutExtra, messengerStoriesAddYoursNotificationHandlerImplementation2.A03, messagingNotification, i);
                            C5V0 c5v0A023 = A0D(messengerStoriesAddYoursNotificationHandlerImplementation2.A02).A02(messengerStoriesAddYoursNotificationHandlerImplementation2.A00, messengerStoriesAddYoursNotificationHandlerImplementation2.A01, messagingNotification, 10226);
                            C1518078k.A04(c5v0A023, messengerStoriesAddYoursNotificationHandlerImplementation2.A04);
                            c5v0A023.A0K(messengerStoriesNotification.A04);
                            A0K(pendingIntentA02, c5v0A023, messengerStoriesNotification.A01);
                            AnonymousClass531.A03(c5v0A023, (AnonymousClass531) C273418w.A0D(messengerStoriesAddYoursNotificationHandlerImplementation2.A05), messagingNotification, obj.toString(), 10226);
                            numA02 = C0RG.A01;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 10235) {
                        if (c1517978j.A24 == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.montage.notify.storyuploadfailed.handler.MessengerStoriesFailedToUploadNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h24 = c1517978j.A02;
                                    if (c4h24 == null || (boolBZU9 = c4h24.BZU("com.facebook.messaging.montage.notify.plugins.storyuploadfailed.MontageNotifyStoryuploadfailedKillSwitch")) == null) {
                                        int i6 = C1Y5.A00;
                                        int i7 = C7OA.A00;
                                        if (i7 != i6 || (bool9 = C7OA.A01) == null) {
                                            if (C7OA.A01 == null || i7 != i6) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.montage.notify.storyuploadfailed.MontageNotifyStoryuploadfailedKillSwitch");
                                                try {
                                                    try {
                                                        C7OA.A01 = true;
                                                        C7OA.A00 = i6;
                                                    } catch (Exception e6) {
                                                        throw e6;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue2 = C7OA.A01.booleanValue();
                                        } else {
                                            zBooleanValue2 = bool9.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU9.booleanValue();
                                    }
                                    if (zBooleanValue2) {
                                        Context context7 = c1517978j.A00;
                                        FbUserSession fbUserSessionA094 = A09(c1517978j, context7, 1, 2);
                                        MessengerStoriesFailedToUploadNotificationHandlerImplementation messengerStoriesFailedToUploadNotificationHandlerImplementation = new MessengerStoriesFailedToUploadNotificationHandlerImplementation();
                                        messengerStoriesFailedToUploadNotificationHandlerImplementation.A00 = context7;
                                        messengerStoriesFailedToUploadNotificationHandlerImplementation.A01 = fbUserSessionA094;
                                        messengerStoriesFailedToUploadNotificationHandlerImplementation.A03 = A0A(context7);
                                        messengerStoriesFailedToUploadNotificationHandlerImplementation.A06 = AbstractC93734aB.A0e(context7);
                                        messengerStoriesFailedToUploadNotificationHandlerImplementation.A04 = A0B(context7);
                                        messengerStoriesFailedToUploadNotificationHandlerImplementation.A05 = C273518x.A00(32937);
                                        messengerStoriesFailedToUploadNotificationHandlerImplementation.A02 = C273318u.A01(context7, 65603);
                                        messengerStoriesFailedToUploadNotificationHandlerImplementation.A07 = C273518x.A00(98440);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0h = messengerStoriesFailedToUploadNotificationHandlerImplementation;
                                        obj10 = C1Y5.A02;
                                    } else {
                                        obj10 = C1Y5.A03;
                                    }
                                    c1517978j.A24 = obj10;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e7) {
                                    c1517978j.A24 = C1Y5.A03;
                                    throw e7;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j2 = c1yeA00.A00;
                                if (!Systrace.A0F(j2)) {
                                    throw th;
                                }
                                C0CT.A00(j2, -1763805368);
                                throw th;
                            }
                        }
                        if (c1517978j.A24 != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.montage.notify.storyuploadfailed.handler.MessengerStoriesFailedToUploadNotificationHandlerImplementation", "displayNotification");
                            MessengerStoriesFailedToUploadNotificationHandlerImplementation messengerStoriesFailedToUploadNotificationHandlerImplementation2 = c1517978j.A0h;
                            MessengerStoriesFailedToUploadNotification messengerStoriesFailedToUploadNotification = (MessengerStoriesFailedToUploadNotification) messagingNotification;
                            C2TU c2tu = (C2TU) C273418w.A0D(messengerStoriesFailedToUploadNotificationHandlerImplementation2.A02);
                            C17700kr c17700kr = C17700kr.A00;
                            List listA07 = C24750yX.A07(messengerStoriesFailedToUploadNotification.A00);
                            C273418w.A0G(messengerStoriesFailedToUploadNotificationHandlerImplementation2.A07);
                            c2tu.A00(new EGD(1, messengerStoriesFailedToUploadNotification, messagingNotification, messengerStoriesFailedToUploadNotificationHandlerImplementation2), c17700kr, listA07, c17700kr, 1, false, C54932cd.A00(messengerStoriesFailedToUploadNotificationHandlerImplementation2.A01));
                            numA02 = C0RG.A0Y;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 45798) {
                        if (c1517978j.A2K == null) {
                            C1YE c1yeA004 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA004.A02("messaging.notify.replyreminder.readreplyreminder.handler.ReadReplyReminderHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h25 = c1517978j.A02;
                                    if (c4h25 == null || (boolBZU8 = c4h25.BZU("com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.NotifyReplyreminderReadreplyreminderKillSwitch")) == null) {
                                        int i8 = C1Y5.A00;
                                        zA007 = (AbstractC156857Wt.A00 != i8 || (bool8 = AbstractC156857Wt.A01) == null) ? AbstractC156857Wt.A00(c1yeA004, atomicInteger, i8) : bool8.booleanValue();
                                    } else {
                                        zA007 = boolBZU8.booleanValue();
                                    }
                                    if (zA007) {
                                        Context context8 = c1517978j.A00;
                                        FbUserSession fbUserSessionA095 = A09(c1517978j, context8, 1, 2);
                                        ReadReplyReminderHandlerImplementation readReplyReminderHandlerImplementation = new ReadReplyReminderHandlerImplementation();
                                        readReplyReminderHandlerImplementation.A00 = context8;
                                        readReplyReminderHandlerImplementation.A01 = fbUserSessionA095;
                                        readReplyReminderHandlerImplementation.A02 = A0A(context8);
                                        readReplyReminderHandlerImplementation.A05 = AbstractC93734aB.A0Z();
                                        readReplyReminderHandlerImplementation.A04 = A0B(context8);
                                        readReplyReminderHandlerImplementation.A03 = C273318u.A01(context8, 82151);
                                        readReplyReminderHandlerImplementation.A06 = AbstractC93734aB.A0e(context8);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0x = readReplyReminderHandlerImplementation;
                                        obj9 = C1Y5.A02;
                                    } else {
                                        obj9 = C1Y5.A03;
                                    }
                                    c1517978j.A2K = obj9;
                                    C18P.A17(c1yeA004);
                                } catch (Throwable th4) {
                                    th = th4;
                                    j2 = c1yeA004.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    C0CT.A00(j2, -1763805368);
                                    throw th;
                                }
                            } catch (Exception e8) {
                                c1517978j.A2K = C1Y5.A03;
                                throw e8;
                            }
                        }
                        if (c1517978j.A2K != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.replyreminder.readreplyreminder.handler.ReadReplyReminderHandlerImplementation", "displayNotification");
                            ReadReplyReminderHandlerImplementation readReplyReminderHandlerImplementation2 = c1517978j.A0x;
                            ReadReplyReminderNotification readReplyReminderNotification = (ReadReplyReminderNotification) messagingNotification;
                            ThreadKey threadKey3 = readReplyReminderNotification.A00;
                            String strA03 = C24750yX.A03(threadKey3);
                            C126765xy c126765xy = (C126765xy) C273418w.A0D(readReplyReminderHandlerImplementation2.A03);
                            FbUserSession fbUserSession4 = readReplyReminderHandlerImplementation2.A01;
                            PendingIntent pendingIntentA052 = c126765xy.A05(fbUserSession4, threadKey3, readReplyReminderNotification, strA03, i);
                            PendingIntent pendingIntentA04 = A04(readReplyReminderHandlerImplementation2.A04, readReplyReminderNotification, strA03, i);
                            C5V0 c5v0A024 = A0D(readReplyReminderHandlerImplementation2.A02).A02(readReplyReminderHandlerImplementation2.A00, fbUserSession4, readReplyReminderNotification, i);
                            C1518078k.A04(c5v0A024, readReplyReminderHandlerImplementation2.A05);
                            c5v0A024.A0K(readReplyReminderNotification.A04);
                            A0I(pendingIntentA052, pendingIntentA04, c5v0A024, readReplyReminderNotification.A02);
                            AnonymousClass531.A02(c5v0A024, readReplyReminderHandlerImplementation2.A06, readReplyReminderNotification, null, 45798);
                            numA02 = C0RG.A01;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 41396) {
                        if (c1517978j.A2L == null) {
                            C1YE c1yeA005 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA005.A02("messaging.notify.replyreminder.replyreminderdigest.handler.ReplyReminderDigestNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h26 = c1517978j.A02;
                                    if (c4h26 == null || (boolBZU7 = c4h26.BZU("com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.NotifyReplyreminderReplyreminderdigestKillSwitch")) == null) {
                                        int i9 = C1Y5.A00;
                                        zA006 = (C7Wu.A00 != i9 || (bool7 = C7Wu.A01) == null) ? C7Wu.A00(c1yeA005, atomicInteger, i9) : bool7.booleanValue();
                                    } else {
                                        zA006 = boolBZU7.booleanValue();
                                    }
                                    if (zA006) {
                                        FbUserSession fbUserSession5 = c1517978j.A01;
                                        Context context9 = c1517978j.A00;
                                        C24750yX.A0G(fbUserSession5, 1);
                                        C24750yX.A0G(context9, 2);
                                        ReplyReminderDigestNotificationHandlerImplementation replyReminderDigestNotificationHandlerImplementation = new ReplyReminderDigestNotificationHandlerImplementation();
                                        replyReminderDigestNotificationHandlerImplementation.A01 = fbUserSession5;
                                        replyReminderDigestNotificationHandlerImplementation.A00 = context9;
                                        replyReminderDigestNotificationHandlerImplementation.A04 = A0A(context9);
                                        replyReminderDigestNotificationHandlerImplementation.A06 = AbstractC93734aB.A0Z();
                                        replyReminderDigestNotificationHandlerImplementation.A07 = AbstractC93734aB.A0e(context9);
                                        replyReminderDigestNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                                        replyReminderDigestNotificationHandlerImplementation.A05 = A0B(context9);
                                        replyReminderDigestNotificationHandlerImplementation.A02 = C273518x.A00(100661);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0y = replyReminderDigestNotificationHandlerImplementation;
                                        obj8 = C1Y5.A02;
                                    } else {
                                        obj8 = C1Y5.A03;
                                    }
                                    c1517978j.A2L = obj8;
                                    C18P.A17(c1yeA005);
                                } catch (Throwable th5) {
                                    th = th5;
                                    j2 = c1yeA005.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    C0CT.A00(j2, -1763805368);
                                    throw th;
                                }
                            } catch (Exception e9) {
                                c1517978j.A2L = C1Y5.A03;
                                throw e9;
                            }
                        }
                        if (c1517978j.A2L != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.replyreminder.replyreminderdigest.handler.ReplyReminderDigestNotificationHandlerImplementation", "displayNotification");
                            ReplyReminderDigestNotificationHandlerImplementation replyReminderDigestNotificationHandlerImplementation2 = c1517978j.A0y;
                            FbUserSession fbUserSession6 = c1517978j.A01;
                            C24750yX.A0G(fbUserSession6, 0);
                            ReplyReminderDigestNotification replyReminderDigestNotification = (ReplyReminderDigestNotification) messagingNotification;
                            C273418w.A0G(replyReminderDigestNotificationHandlerImplementation2.A03);
                            Intent intentA07 = C18Q.A07("fb-messenger://threads");
                            intentA07.putExtra(AbstractC76793hO.A00(600), true);
                            if (!C18N.A1X(C1073052h.A00((C1073052h) C273418w.A0D(replyReminderDigestNotificationHandlerImplementation2.A02)), 36323367351701687L)) {
                                intentA07.putExtra("show_inbox_with_filter", EnumC28201Db.A0P);
                            }
                            if (C18N.A1X(C1073052h.A00((C1073052h) C273418w.A0D(replyReminderDigestNotificationHandlerImplementation2.A02)), 36323367351832760L)) {
                                intentA07.putExtra("force_show_inbox_filter_tabs", true);
                            }
                            PendingIntent pendingIntentA03 = A03(intentA07, replyReminderDigestNotificationHandlerImplementation2.A05, replyReminderDigestNotification, i);
                            PendingIntent pendingIntentA042 = A04(replyReminderDigestNotificationHandlerImplementation2.A05, replyReminderDigestNotification, null, i);
                            C5V0 c5v0A025 = A0D(replyReminderDigestNotificationHandlerImplementation2.A04).A02(replyReminderDigestNotificationHandlerImplementation2.A00, fbUserSession6, replyReminderDigestNotification, i);
                            C1518078k.A04(c5v0A025, replyReminderDigestNotificationHandlerImplementation2.A06);
                            c5v0A025.A0K(replyReminderDigestNotification.A04);
                            A0I(pendingIntentA03, pendingIntentA042, c5v0A025, replyReminderDigestNotification.A02);
                            AnonymousClass531.A02(c5v0A025, replyReminderDigestNotificationHandlerImplementation2.A07, replyReminderDigestNotification, null, 41396);
                            numA02 = C0RG.A01;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 10232) {
                        if (c1517978j.A28 == null) {
                            C1YE c1yeA006 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA006.A02("messaging.notify.backgroundaccount.replyreminder.notificationhandler.BackgroundAccountReplyReminderNotificationHandlerImpl");
                            try {
                                try {
                                    C4H2 c4h27 = c1517978j.A02;
                                    if (c4h27 == null || (boolBZU6 = c4h27.BZU("com.facebook.messaging.notify.backgroundaccount.plugins.replyreminder.NotifyBackgroundaccountReplyreminderKillSwitch")) == null) {
                                        int i10 = C1Y5.A00;
                                        zA005 = (AbstractC156787Wm.A00 != i10 || (bool6 = AbstractC156787Wm.A01) == null) ? AbstractC156787Wm.A00(c1yeA006, atomicInteger, i10) : bool6.booleanValue();
                                    } else {
                                        zA005 = boolBZU6.booleanValue();
                                    }
                                    if (zA005) {
                                        Context context10 = c1517978j.A00;
                                        FbUserSession fbUserSessionA096 = A09(c1517978j, context10, 1, 2);
                                        BackgroundAccountReplyReminderNotificationHandlerImpl backgroundAccountReplyReminderNotificationHandlerImpl = new BackgroundAccountReplyReminderNotificationHandlerImpl();
                                        backgroundAccountReplyReminderNotificationHandlerImpl.A00 = context10;
                                        backgroundAccountReplyReminderNotificationHandlerImpl.A01 = fbUserSessionA096;
                                        backgroundAccountReplyReminderNotificationHandlerImpl.A04 = AbstractC93734aB.A0Z();
                                        backgroundAccountReplyReminderNotificationHandlerImpl.A02 = A0A(context10);
                                        backgroundAccountReplyReminderNotificationHandlerImpl.A05 = AbstractC93734aB.A0e(context10);
                                        backgroundAccountReplyReminderNotificationHandlerImpl.A03 = A0B(context10);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0k = backgroundAccountReplyReminderNotificationHandlerImpl;
                                        obj7 = C1Y5.A02;
                                    } else {
                                        obj7 = C1Y5.A03;
                                    }
                                    c1517978j.A28 = obj7;
                                    C18P.A17(c1yeA006);
                                } catch (Throwable th6) {
                                    th = th6;
                                    j2 = c1yeA006.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    C0CT.A00(j2, -1763805368);
                                    throw th;
                                }
                            } catch (Exception e10) {
                                c1517978j.A28 = C1Y5.A03;
                                throw e10;
                            }
                        }
                        if (c1517978j.A28 != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.backgroundaccount.replyreminder.notificationhandler.BackgroundAccountReplyReminderNotificationHandlerImpl", "displayNotification");
                            BackgroundAccountReplyReminderNotificationHandlerImpl backgroundAccountReplyReminderNotificationHandlerImpl2 = c1517978j.A0k;
                            BackgroundAccountReplyReminderNotification backgroundAccountReplyReminderNotification = (BackgroundAccountReplyReminderNotification) messagingNotification;
                            String strA0b = AbstractC10760Rg.A0b(backgroundAccountReplyReminderNotification.A04, backgroundAccountReplyReminderNotification.A03, ',');
                            Intent intent = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0G("fb-messenger-secure://accounts"));
                            intent.putExtra("from_notification", true);
                            intent.putExtra(AbstractC76793hO.A00(93), true);
                            intent.putExtra(AbstractC76793hO.A00(31), backgroundAccountReplyReminderNotification.A04);
                            intent.putExtra(AbstractC76793hO.A00(9), EEG.A0S.sourceName);
                            Uri uriA04 = null;
                            try {
                                uriA04 = C0C4.A04(AbstractC10760Rg.A0k(C18M.A00(183), backgroundAccountReplyReminderNotification.A03, C18M.A00(266)));
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            Intent intent2 = new Intent("android.intent.action.VIEW", uriA04);
                            intent2.putExtra("from_notification", true);
                            intent.putExtra(AbstractC76793hO.A00(616), A03(intent2, backgroundAccountReplyReminderNotificationHandlerImpl2.A03, backgroundAccountReplyReminderNotification, i));
                            PendingIntent pendingIntentA032 = A03(intent, backgroundAccountReplyReminderNotificationHandlerImpl2.A03, backgroundAccountReplyReminderNotification, i);
                            if (pendingIntentA032 == null) {
                                numA02 = C0RG.A15;
                            } else {
                                PendingIntent pendingIntentA043 = A04(backgroundAccountReplyReminderNotificationHandlerImpl2.A03, messagingNotification, null, i);
                                C5V0 c5v0A026 = A0D(backgroundAccountReplyReminderNotificationHandlerImpl2.A02).A02(backgroundAccountReplyReminderNotificationHandlerImpl2.A00, backgroundAccountReplyReminderNotificationHandlerImpl2.A01, backgroundAccountReplyReminderNotification, i);
                                A0X(c5v0A026, backgroundAccountReplyReminderNotificationHandlerImpl2.A04);
                                C1518078k.A04(c5v0A026, backgroundAccountReplyReminderNotificationHandlerImpl2.A04);
                                c5v0A026.A0K(backgroundAccountReplyReminderNotification.A05);
                                A0I(pendingIntentA032, pendingIntentA043, c5v0A026, backgroundAccountReplyReminderNotification.A01);
                                AnonymousClass531.A02(c5v0A026, backgroundAccountReplyReminderNotificationHandlerImpl2.A05, messagingNotification, strA0b, 10232);
                                numA02 = C0RG.A01;
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 10240) {
                        c1yeA00 = c1517978j.A2Y;
                        if (c1yeA00 == 0) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.rtc.crossprofile.notificationhandler.CrossProfileCallNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h28 = c1517978j.A02;
                                    if (c4h28 == null || (boolBZU5 = c4h28.BZU("com.facebook.messaging.rtc.plugins.crossprofile.RtcCrossprofileKillSwitch")) == null) {
                                        int i11 = C1Y5.A00;
                                        int i12 = AbstractC155547Ob.A00;
                                        if (i12 != i11 || (bool5 = AbstractC155547Ob.A01) == null) {
                                            if (AbstractC155547Ob.A01 == null || i12 != i11) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.rtc.crossprofile.RtcCrossprofileKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155547Ob.A01 = true;
                                                        AbstractC155547Ob.A00 = i11;
                                                    } catch (Exception e11) {
                                                        throw e11;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue = AbstractC155547Ob.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool5.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU5.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        Context context11 = c1517978j.A00;
                                        FbUserSession fbUserSessionA097 = A09(c1517978j, context11, 1, 2);
                                        CrossProfileCallNotificationHandlerImplementation crossProfileCallNotificationHandlerImplementation = new CrossProfileCallNotificationHandlerImplementation();
                                        crossProfileCallNotificationHandlerImplementation.A00 = context11;
                                        crossProfileCallNotificationHandlerImplementation.A02 = fbUserSessionA097;
                                        crossProfileCallNotificationHandlerImplementation.A04 = A0A(context11);
                                        crossProfileCallNotificationHandlerImplementation.A06 = C273318u.A00(131137);
                                        crossProfileCallNotificationHandlerImplementation.A05 = AbstractC29061Hl.A02(fbUserSessionA097, 67576);
                                        crossProfileCallNotificationHandlerImplementation.A03 = C273318u.A00(100502);
                                        crossProfileCallNotificationHandlerImplementation.A01 = AnonymousClass001.A09();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A1C = crossProfileCallNotificationHandlerImplementation;
                                        obj6 = C1Y5.A02;
                                    } else {
                                        obj6 = C1Y5.A03;
                                    }
                                    c1517978j.A2Y = obj6;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e12) {
                                    c1517978j.A2Y = C1Y5.A03;
                                    throw e12;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j2 = c1yeA00.A00;
                                if (!Systrace.A0F(j2)) {
                                    throw th;
                                }
                                C0CT.A00(j2, -1763805368);
                                throw th;
                            }
                        }
                        if (c1517978j.A2Y != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.rtc.crossprofile.notificationhandler.CrossProfileCallNotificationHandlerImplementation", "displayNotification");
                            numA02 = c1517978j.A1C.A02(messagingNotification);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 10234) {
                        if (c1517978j.A2E == null) {
                            C1YE c1yeA007 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA007.A02("messaging.notify.notifications.richresponse.handler.RichResponseNotificationHandlerImpl");
                            try {
                                try {
                                    C4H2 c4h29 = c1517978j.A02;
                                    if (c4h29 == null || (boolBZU4 = c4h29.BZU("com.facebook.messaging.notify.plugins.notifications.richresponse.NotifyNotificationsRichresponseKillSwitch")) == null) {
                                        int i13 = C1Y5.A00;
                                        zA004 = (AbstractC156827Wq.A00 != i13 || (bool4 = AbstractC156827Wq.A01) == null) ? AbstractC156827Wq.A00(c1yeA007, atomicInteger, i13) : bool4.booleanValue();
                                    } else {
                                        zA004 = boolBZU4.booleanValue();
                                    }
                                    if (zA004) {
                                        Context context12 = c1517978j.A00;
                                        FbUserSession fbUserSessionA098 = A09(c1517978j, context12, 1, 2);
                                        RichResponseNotificationHandlerImpl richResponseNotificationHandlerImpl = new RichResponseNotificationHandlerImpl();
                                        richResponseNotificationHandlerImpl.A00 = context12;
                                        richResponseNotificationHandlerImpl.A01 = fbUserSessionA098;
                                        richResponseNotificationHandlerImpl.A06 = AbstractC93734aB.A0a();
                                        richResponseNotificationHandlerImpl.A0A = C273518x.A00(100514);
                                        richResponseNotificationHandlerImpl.A07 = C273318u.A01(context12, 82161);
                                        richResponseNotificationHandlerImpl.A08 = AbstractC93734aB.A0Z();
                                        richResponseNotificationHandlerImpl.A05 = C273518x.A00(100487);
                                        richResponseNotificationHandlerImpl.A02 = C273518x.A00(16427);
                                        richResponseNotificationHandlerImpl.A09 = C273518x.A00(32937);
                                        richResponseNotificationHandlerImpl.A04 = AbstractC93734aB.A0d();
                                        richResponseNotificationHandlerImpl.A03 = C273318u.A00(100495);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0r = richResponseNotificationHandlerImpl;
                                        obj5 = C1Y5.A02;
                                    } else {
                                        obj5 = C1Y5.A03;
                                    }
                                    c1517978j.A2E = obj5;
                                    C18P.A17(c1yeA007);
                                } catch (Throwable th8) {
                                    th = th8;
                                    j2 = c1yeA007.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    C0CT.A00(j2, -1763805368);
                                    throw th;
                                }
                            } catch (Exception e13) {
                                c1517978j.A2E = C1Y5.A03;
                                throw e13;
                            }
                        }
                        if (c1517978j.A2E != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.notifications.richresponse.handler.RichResponseNotificationHandlerImpl", "displayNotification");
                            RichResponseNotificationHandlerImpl richResponseNotificationHandlerImpl2 = c1517978j.A0r;
                            MessengerRichResponseNotification messengerRichResponseNotification = (MessengerRichResponseNotification) messagingNotification;
                            GEC gec = (GEC) C273418w.A0D(richResponseNotificationHandlerImpl2.A05);
                            FbUserSession fbUserSession7 = richResponseNotificationHandlerImpl2.A01;
                            ThreadKey threadKey4 = messengerRichResponseNotification.A00;
                            if (gec.A05(fbUserSession7, threadKey4)) {
                                synchronized (C126495xU.A01) {
                                    threadKey = C126495xU.A00;
                                }
                                if (threadKey == null || !threadKey.equals(threadKey4)) {
                                    ((GEC) C273418w.A0D(richResponseNotificationHandlerImpl2.A05)).A00();
                                    ThreadKey threadKey5 = messengerRichResponseNotification.A00;
                                    if (threadKey5 == null || (uriA0H = AbstractC93754aD.A0V(richResponseNotificationHandlerImpl2.A06).A09(threadKey5)) == null) {
                                        C273418w.A0G(richResponseNotificationHandlerImpl2.A06);
                                        uriA0H = AbstractC93734aB.A0H("fb-messenger://threads");
                                        C24750yX.A0C(uriA0H);
                                    }
                                    Intent intentA0D2 = AbstractC93734aB.A0D(uriA0H);
                                    A0R(intentA0D2);
                                    Context context13 = richResponseNotificationHandlerImpl2.A00;
                                    C126775xz c126775xz2 = (C126775xz) C273318u.A05(context13, 100516);
                                    PendingIntent pendingIntentA053 = c126775xz2.A05(intentA0D2, messengerRichResponseNotification, i);
                                    PendingIntent pendingIntentA0D3 = c126775xz2.A0D(messengerRichResponseNotification, null, i);
                                    C5V0 c5v0A027 = ((C100474md) C273318u.A05(context13, 67056)).A02(context13, richResponseNotificationHandlerImpl2.A01, messengerRichResponseNotification, i);
                                    c5v0A027.A0K(messengerRichResponseNotification.A03);
                                    A0I(pendingIntentA053, pendingIntentA0D3, c5v0A027, messengerRichResponseNotification.A02);
                                    if (threadKey5 != null) {
                                        if (((C78773lK) C273418w.A0D(richResponseNotificationHandlerImpl2.A08)).A05() && ((C78773lK) C273418w.A0D(richResponseNotificationHandlerImpl2.A08)).A08(threadKey5)) {
                                            c5v0A027.A0G(((C1284963o) C273418w.A0D(richResponseNotificationHandlerImpl2.A07)).A00(richResponseNotificationHandlerImpl2.A00, richResponseNotificationHandlerImpl2.A01, threadKey5, messengerRichResponseNotification));
                                        }
                                        if (((C78773lK) C273418w.A0D(richResponseNotificationHandlerImpl2.A08)).A05() && ((C78773lK) C273418w.A0D(richResponseNotificationHandlerImpl2.A08)).A08(threadKey5)) {
                                            c5v0A027.A0G(((C1284963o) C273418w.A0D(richResponseNotificationHandlerImpl2.A07)).A01(richResponseNotificationHandlerImpl2.A00, richResponseNotificationHandlerImpl2.A01, threadKey5, messengerRichResponseNotification, true));
                                        }
                                    }
                                    SettableFuture settableFutureA0f = C18N.A0f();
                                    C876846i.A02(richResponseNotificationHandlerImpl2.A01, null, threadKey5, null, new KDO(settableFutureA0f, 0), (C876846i) C273418w.A0D(richResponseNotificationHandlerImpl2.A09));
                                    C1E6.A05(settableFutureA0f).A00(new RunnableC36089HEf(c5v0A027, richResponseNotificationHandlerImpl2, messagingNotification, settableFutureA0f), AbstractC93754aD.A0z(richResponseNotificationHandlerImpl2.A02));
                                    numA02 = C0RG.A0Y;
                                } else {
                                    numA02 = C0RG.A00;
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                                c1ye.A00();
                                if (numA02 != C0RG.A01) {
                                }
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 43858) {
                        if (c1517978j.A2G == null) {
                            C1YE c1yeA008 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA008.A02("messaging.notify.notifications.unwatchedreplyreminder.handler.UnwatchedReplyReminderNotificationHandlerImpl");
                            try {
                                try {
                                    C4H2 c4h210 = c1517978j.A02;
                                    if (c4h210 == null || (boolBZU3 = c4h210.BZU("com.facebook.messaging.notify.plugins.notifications.unwatchedreplyreminder.NotifyNotificationsUnwatchedreplyreminderKillSwitch")) == null) {
                                        int i14 = C1Y5.A00;
                                        zA003 = (AbstractC156847Ws.A00 != i14 || (bool3 = AbstractC156847Ws.A01) == null) ? AbstractC156847Ws.A00(c1yeA008, atomicInteger, i14) : bool3.booleanValue();
                                    } else {
                                        zA003 = boolBZU3.booleanValue();
                                    }
                                    if (zA003) {
                                        Context context14 = c1517978j.A00;
                                        FbUserSession fbUserSessionA099 = A09(c1517978j, context14, 1, 2);
                                        UnwatchedReplyReminderNotificationHandlerImpl unwatchedReplyReminderNotificationHandlerImpl = new UnwatchedReplyReminderNotificationHandlerImpl();
                                        unwatchedReplyReminderNotificationHandlerImpl.A00 = context14;
                                        unwatchedReplyReminderNotificationHandlerImpl.A01 = fbUserSessionA099;
                                        unwatchedReplyReminderNotificationHandlerImpl.A04 = AbstractC93734aB.A0Z();
                                        unwatchedReplyReminderNotificationHandlerImpl.A02 = AbstractC93734aB.A0d();
                                        unwatchedReplyReminderNotificationHandlerImpl.A03 = C18N.A0L();
                                        unwatchedReplyReminderNotificationHandlerImpl.A05 = C273318u.A00(100515);
                                        unwatchedReplyReminderNotificationHandlerImpl.A06 = AbstractC29061Hl.A02(fbUserSessionA099, 100662);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0t = unwatchedReplyReminderNotificationHandlerImpl;
                                        obj4 = C1Y5.A02;
                                    } else {
                                        obj4 = C1Y5.A03;
                                    }
                                    c1517978j.A2G = obj4;
                                    C18P.A17(c1yeA008);
                                } catch (Exception e14) {
                                    c1517978j.A2G = C1Y5.A03;
                                    throw e14;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                j2 = c1yeA008.A00;
                                if (!Systrace.A0F(j2)) {
                                    throw th;
                                }
                                C0CT.A00(j2, -1763805368);
                                throw th;
                            }
                        }
                        if (c1517978j.A2G != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.notifications.unwatchedreplyreminder.handler.UnwatchedReplyReminderNotificationHandlerImpl", "displayNotification");
                            UnwatchedReplyReminderNotificationHandlerImpl unwatchedReplyReminderNotificationHandlerImpl2 = c1517978j.A0t;
                            MessengerE2EEUnopenedXmaReminderNotification messengerE2EEUnopenedXmaReminderNotification = (MessengerE2EEUnopenedXmaReminderNotification) messagingNotification;
                            if (C273418w.A0B(unwatchedReplyReminderNotificationHandlerImpl2.A03).Ac7(C1DM.A3c, true)) {
                                FbUserSession fbUserSession8 = unwatchedReplyReminderNotificationHandlerImpl2.A01;
                                if (C18N.A1X(C1CO.A03(), 72342290240119354L)) {
                                    Context context15 = unwatchedReplyReminderNotificationHandlerImpl2.A00;
                                    C126775xz c126775xz3 = (C126775xz) C273318u.A05(context15, 100516);
                                    C126765xy c126765xy2 = (C126765xy) C273318u.A05(context15, 82151);
                                    ThreadKey threadKey6 = messengerE2EEUnopenedXmaReminderNotification.A00;
                                    String strA0z = threadKey6.A0z();
                                    String strA0g = C18O.A0g(threadKey6);
                                    PendingIntent pendingIntentA0D4 = c126775xz3.A0D(messengerE2EEUnopenedXmaReminderNotification, AbstractC10760Rg.A0b(strA0z, strA0g, ':'), i);
                                    String str4 = messengerE2EEUnopenedXmaReminderNotification.A02;
                                    String strA0b2 = AbstractC10760Rg.A0b(threadKey6.A0z(), strA0g, ':');
                                    C24750yX.A0G(fbUserSession8, 4);
                                    Intent intentA01 = C126765xy.A01(fbUserSession8, threadKey6, messagingNotification, c126765xy2, null);
                                    MessageDeepLinkInfo messageDeepLinkInfo = new MessageDeepLinkInfo(null, null, str4, "", AnonymousClass001.A0x(), 1L, -1L, false);
                                    intentA01.putExtra("prefer_chat_if_possible", false);
                                    intentA01.putExtra(AnonymousClass000.A00(70), messageDeepLinkInfo);
                                    PendingIntent pendingIntentA0B = ((C126775xz) C273418w.A0D(c126765xy2.A03)).A0B(intentA01, messagingNotification, strA0b2, i);
                                    C5V0 c5v0A028 = ((C100474md) C273318u.A05(context15, 67056)).A02(context15, fbUserSession8, messengerE2EEUnopenedXmaReminderNotification, i);
                                    C1518078k.A04(c5v0A028, unwatchedReplyReminderNotificationHandlerImpl2.A04);
                                    c5v0A028.A0K(messengerE2EEUnopenedXmaReminderNotification.A06);
                                    c5v0A028.A0J(messengerE2EEUnopenedXmaReminderNotification.A03);
                                    c5v0A028.A0B(pendingIntentA0D4);
                                    c5v0A028.A0A(pendingIntentA0B);
                                    c5v0A028.A0M(true);
                                    c5v0A028.A09(C273418w.A00(unwatchedReplyReminderNotificationHandlerImpl2.A02));
                                    c5v0A028.A0g = true;
                                    ((C1518078k) c5v0A028).A03 = 2;
                                    AnonymousClass531.A03(c5v0A028, (AnonymousClass531) C273318u.A05(context15, 67054), messagingNotification, null, 43858);
                                    messengerE2EEUnopenedXmaReminderNotification.A08 = true;
                                    C30380EKn c30380EKn = (C30380EKn) C273418w.A0D(unwatchedReplyReminderNotificationHandlerImpl2.A06);
                                    String str5 = messengerE2EEUnopenedXmaReminderNotification.A05;
                                    String strValueOf2 = String.valueOf(i);
                                    C48c c48cA0A = C273418w.A0A(c30380EKn.A00);
                                    c48cA0A.CkF(C1DM.A2q, str4);
                                    c48cA0A.CkF(C1DM.A2s, str5);
                                    c48cA0A.CkF(C1DM.A2r, strValueOf2);
                                    c48cA0A.CkF(C1DM.A2p, strA0g);
                                    c48cA0A.commit();
                                    numA02 = C0RG.A01;
                                } else {
                                    ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationHandlerImpl2.A05)).A06(messengerE2EEUnopenedXmaReminderNotification.A00, "user_not_in_experiment", messengerE2EEUnopenedXmaReminderNotification.A05, "unopened", String.valueOf(i), null);
                                    numA02 = C0RG.A0j;
                                }
                            } else {
                                C5JT.A02(messengerE2EEUnopenedXmaReminderNotification.A00, (C5JT) C273418w.A0D(unwatchedReplyReminderNotificationHandlerImpl2.A05), "notification_not_shown_setting_off", messengerE2EEUnopenedXmaReminderNotification.A05);
                                numA02 = C0RG.A00;
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else if (i == 13235) {
                        if (c1517978j.A2U == null) {
                            C1YE c1yeA009 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA009.A02("messaging.quicksnap.notify.quicksnapsent.notificationhandler.MsgrQuicksnapSentNotificationHandlerImpl");
                            try {
                                try {
                                    C4H2 c4h211 = c1517978j.A02;
                                    if (c4h211 == null || (boolBZU2 = c4h211.BZU("com.facebook.messaging.quicksnap.notify.plugins.quicksnapsent.QuicksnapNotifyQuicksnapsentKillSwitch")) == null) {
                                        int i15 = C1Y5.A00;
                                        zA002 = (C7X0.A00 != i15 || (bool2 = C7X0.A01) == null) ? C7X0.A00(c1yeA009, atomicInteger, i15) : bool2.booleanValue();
                                    } else {
                                        zA002 = boolBZU2.booleanValue();
                                    }
                                    if (zA002) {
                                        Context context16 = c1517978j.A00;
                                        FbUserSession fbUserSessionA0910 = A09(c1517978j, context16, 1, 2);
                                        MsgrQuicksnapSentNotificationHandlerImpl msgrQuicksnapSentNotificationHandlerImpl = new MsgrQuicksnapSentNotificationHandlerImpl();
                                        msgrQuicksnapSentNotificationHandlerImpl.A00 = context16;
                                        msgrQuicksnapSentNotificationHandlerImpl.A01 = fbUserSessionA0910;
                                        msgrQuicksnapSentNotificationHandlerImpl.A04 = AbstractC93734aB.A0Z();
                                        msgrQuicksnapSentNotificationHandlerImpl.A02 = A0A(context16);
                                        msgrQuicksnapSentNotificationHandlerImpl.A05 = AbstractC93734aB.A0e(context16);
                                        msgrQuicksnapSentNotificationHandlerImpl.A03 = A0B(context16);
                                        msgrQuicksnapSentNotificationHandlerImpl.A06 = C273318u.A00(68610);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A18 = msgrQuicksnapSentNotificationHandlerImpl;
                                        obj3 = C1Y5.A02;
                                    } else {
                                        obj3 = C1Y5.A03;
                                    }
                                    c1517978j.A2U = obj3;
                                    C18P.A17(c1yeA009);
                                } catch (Throwable th10) {
                                    th = th10;
                                    j2 = c1yeA009.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    C0CT.A00(j2, -1763805368);
                                    throw th;
                                }
                            } catch (Exception e15) {
                                c1517978j.A2U = C1Y5.A03;
                                throw e15;
                            }
                        }
                        if (c1517978j.A2U != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.quicksnap.notify.quicksnapsent.notificationhandler.MsgrQuicksnapSentNotificationHandlerImpl", "displayNotification");
                            MsgrQuicksnapSentNotificationHandlerImpl msgrQuicksnapSentNotificationHandlerImpl2 = c1517978j.A18;
                            MsgrQuicksnapNotification msgrQuicksnapNotification = (MsgrQuicksnapNotification) messagingNotification;
                            Integer num = msgrQuicksnapNotification.A00;
                            if (num == null || num.intValue() == 0) {
                                String str6 = msgrQuicksnapNotification.A02;
                                if (str6 != null) {
                                    ((C7ZT) C273418w.A0D(msgrQuicksnapSentNotificationHandlerImpl2.A06)).A01((AnonymousClass531) C273418w.A0D(msgrQuicksnapSentNotificationHandlerImpl2.A05), str6);
                                }
                                String str7 = msgrQuicksnapNotification.A03;
                                int iHashCode = str7.hashCode() + 13235 + AbstractC08010Dg.A01.A03();
                                Intent intentA05 = A05();
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(AbstractC76793hO.A00(475));
                                if (!str7.isEmpty()) {
                                    sbA0k.append("/");
                                    sbA0k.append(str7);
                                }
                                Intent intentPutExtra2 = AbstractC93744aC.A04(intentA05, sbA0k.toString()).putExtra("from_notification", true);
                                C24750yX.A0C(intentPutExtra2);
                                PendingIntent pendingIntentA022 = A02(intentPutExtra2, msgrQuicksnapSentNotificationHandlerImpl2.A03, messagingNotification, iHashCode);
                                C100474md c100474mdA0D = A0D(msgrQuicksnapSentNotificationHandlerImpl2.A02);
                                FbUserSession fbUserSession9 = msgrQuicksnapSentNotificationHandlerImpl2.A01;
                                C5V0 c5v0A029 = c100474mdA0D.A02(msgrQuicksnapSentNotificationHandlerImpl2.A00, fbUserSession9, messagingNotification, 13235);
                                C1518078k.A04(c5v0A029, msgrQuicksnapSentNotificationHandlerImpl2.A04);
                                c5v0A029.A0K(msgrQuicksnapNotification.A04);
                                c5v0A029.A0J(msgrQuicksnapNotification.A01);
                                c5v0A029.A0A(pendingIntentA022);
                                c5v0A029.A0M(true);
                                AnonymousClass531 anonymousClass5312 = (AnonymousClass531) C273418w.A0D(msgrQuicksnapSentNotificationHandlerImpl2.A05);
                                C273418w.A0G(msgrQuicksnapSentNotificationHandlerImpl2.A06);
                                if (str6 == null) {
                                    str6 = "";
                                }
                                AnonymousClass531.A03(c5v0A029, anonymousClass5312, messagingNotification, AbstractC10760Rg.A0Z("quicksnap_sent_notification_", str6), iHashCode);
                                if (C19510oB.A09()) {
                                    AbstractC272018e.A05(164230);
                                    C24750yX.A0G(fbUserSession9, 1);
                                    ((C27788D4f) AbstractC93734aB.A0L(fbUserSession9, 82734).get()).A02();
                                }
                                numA02 = C0RG.A01;
                            } else {
                                String str8 = msgrQuicksnapNotification.A02;
                                C7ZT c7zt = (C7ZT) C273418w.A0D(msgrQuicksnapSentNotificationHandlerImpl2.A06);
                                Object objA0D = C273418w.A0D(msgrQuicksnapSentNotificationHandlerImpl2.A05);
                                if (str8 == null) {
                                    c7zt.A00((AnonymousClass531) objA0D);
                                } else {
                                    c7zt.A01((AnonymousClass531) objA0D, str8);
                                }
                                numA02 = C0RG.A00;
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (numA02 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    } else {
                        if (i == 13236) {
                            if (c1517978j.A2T == null) {
                                C1YE c1yeA0010 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA0010.A02("messaging.quicksnap.notify.quicksnapreaction.notificationhandler.MsgrQuicksnapReactionNotificationHandlerImpl");
                                try {
                                    try {
                                        C4H2 c4h212 = c1517978j.A02;
                                        if (c4h212 == null || (boolBZU = c4h212.BZU("com.facebook.messaging.quicksnap.notify.plugins.quicksnapreaction.QuicksnapNotifyQuicksnapreactionKillSwitch")) == null) {
                                            int i16 = C1Y5.A00;
                                            zA00 = (AbstractC156907Wz.A00 != i16 || (bool = AbstractC156907Wz.A01) == null) ? AbstractC156907Wz.A00(c1yeA0010, atomicInteger, i16) : bool.booleanValue();
                                        } else {
                                            zA00 = boolBZU.booleanValue();
                                        }
                                        if (zA00) {
                                            Context context17 = c1517978j.A00;
                                            FbUserSession fbUserSessionA0911 = A09(c1517978j, context17, 1, 2);
                                            MsgrQuicksnapReactionNotificationHandlerImpl msgrQuicksnapReactionNotificationHandlerImpl = new MsgrQuicksnapReactionNotificationHandlerImpl();
                                            msgrQuicksnapReactionNotificationHandlerImpl.A00 = context17;
                                            msgrQuicksnapReactionNotificationHandlerImpl.A01 = fbUserSessionA0911;
                                            msgrQuicksnapReactionNotificationHandlerImpl.A04 = AbstractC93734aB.A0Z();
                                            msgrQuicksnapReactionNotificationHandlerImpl.A02 = A0A(context17);
                                            msgrQuicksnapReactionNotificationHandlerImpl.A05 = AbstractC93734aB.A0e(context17);
                                            msgrQuicksnapReactionNotificationHandlerImpl.A03 = A0B(context17);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c1517978j.A17 = msgrQuicksnapReactionNotificationHandlerImpl;
                                            obj2 = C1Y5.A02;
                                        } else {
                                            obj2 = C1Y5.A03;
                                        }
                                        c1517978j.A2T = obj2;
                                        C18P.A17(c1yeA0010);
                                    } catch (Throwable th11) {
                                        th = th11;
                                        j2 = c1yeA0010.A00;
                                        if (!Systrace.A0F(j2)) {
                                            throw th;
                                        }
                                        C0CT.A00(j2, -1763805368);
                                        throw th;
                                    }
                                } catch (Exception e16) {
                                    c1517978j.A2T = C1Y5.A03;
                                    throw e16;
                                }
                            }
                            if (c1517978j.A2T != C1Y5.A03) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.quicksnap.notify.quicksnapreaction.notificationhandler.MsgrQuicksnapReactionNotificationHandlerImpl", "displayNotification");
                                MsgrQuicksnapReactionNotificationHandlerImpl msgrQuicksnapReactionNotificationHandlerImpl2 = c1517978j.A17;
                                MsgrQuicksnapReactionNotification msgrQuicksnapReactionNotification = (MsgrQuicksnapReactionNotification) messagingNotification;
                                Integer num2 = msgrQuicksnapReactionNotification.A00;
                                if (num2 == null || num2.intValue() == 0) {
                                    String str9 = msgrQuicksnapReactionNotification.A02;
                                    if (str9 != null) {
                                        MsgrQuicksnapReactionNotificationHandlerImpl.A00(msgrQuicksnapReactionNotificationHandlerImpl2, str9);
                                    }
                                    String str10 = msgrQuicksnapReactionNotification.A03;
                                    int iHashCode2 = str10.hashCode() + 13236;
                                    Intent intentA052 = A05();
                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                    sbA0k2.append(AbstractC76793hO.A00(476));
                                    if (!str10.isEmpty()) {
                                        sbA0k2.append("/");
                                        sbA0k2.append(str10);
                                    }
                                    Intent intentPutExtra3 = AbstractC93744aC.A04(intentA052, sbA0k2.toString()).putExtra("from_notification", true);
                                    C24750yX.A0C(intentPutExtra3);
                                    PendingIntent pendingIntentA023 = A02(intentPutExtra3, msgrQuicksnapReactionNotificationHandlerImpl2.A03, messagingNotification, iHashCode2);
                                    C5V0 c5v0A0210 = A0D(msgrQuicksnapReactionNotificationHandlerImpl2.A02).A02(msgrQuicksnapReactionNotificationHandlerImpl2.A00, msgrQuicksnapReactionNotificationHandlerImpl2.A01, messagingNotification, 13236);
                                    C1518078k.A04(c5v0A0210, msgrQuicksnapReactionNotificationHandlerImpl2.A04);
                                    c5v0A0210.A0K(msgrQuicksnapReactionNotification.A04);
                                    c5v0A0210.A0J(msgrQuicksnapReactionNotification.A01);
                                    c5v0A0210.A0A(pendingIntentA023);
                                    c5v0A0210.A0M(true);
                                    AnonymousClass531 anonymousClass5313 = (AnonymousClass531) C273418w.A0D(msgrQuicksnapReactionNotificationHandlerImpl2.A05);
                                    if (str9 == null) {
                                        str9 = "";
                                    }
                                    AnonymousClass531.A03(c5v0A0210, anonymousClass5313, messagingNotification, AbstractC10760Rg.A0Z("quicksnap_reaction_notification_", str9), iHashCode2);
                                    numA02 = C0RG.A01;
                                } else {
                                    String str11 = msgrQuicksnapReactionNotification.A02;
                                    if (str11 == null) {
                                        for (StatusBarNotification statusBarNotification : ((AnonymousClass531) C273418w.A0D(msgrQuicksnapReactionNotificationHandlerImpl2.A05)).A05()) {
                                            String tag = statusBarNotification.getTag();
                                            if (tag != null && C24750yX.A0W(AbstractC10760Rg.A0Z("quicksnap_reaction_notification_", ""), 1, tag)) {
                                                statusBarNotification.getTag();
                                                AnonymousClass531.A01(statusBarNotification, (AnonymousClass531) C273418w.A0D(msgrQuicksnapReactionNotificationHandlerImpl2.A05));
                                            }
                                        }
                                    } else {
                                        MsgrQuicksnapReactionNotificationHandlerImpl.A00(msgrQuicksnapReactionNotificationHandlerImpl2, str11);
                                    }
                                    numA02 = C0RG.A00;
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                                c1ye.A00();
                                if (numA02 != C0RG.A01) {
                                }
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSession, c7xn, messagingNotification, i, i);
                    }
                    ((C5JQ) c1073352k.A0O.get()).A02(fbUserSession, messagingNotification);
                } catch (Throwable th12) {
                    C18P.A18(c1ye);
                    throw th12;
                }
            } catch (Exception e17) {
                throw e17;
            }
        } catch (Throwable th13) {
            c1ye.A00();
            throw th13;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1074:0x0d01  */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v11, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.1YE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0N(Context context, FbUserSession fbUserSession, C1517978j c1517978j, MessagingNotification messagingNotification, C1YE c1ye, AtomicInteger atomicInteger, int i, int i2) {
        long j;
        int i3;
        boolean zA0F;
        C1YE c1yeA00;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        String str;
        NotificationCompat$MessagingStyle notificationCompat$MessagingStyle;
        String strValueOf;
        int iHashCode;
        Intent intentA06;
        Uri.Builder builderBuildUpon;
        String str2;
        boolean zA00;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean zBooleanValue2;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        boolean zBooleanValue3;
        Boolean bool4;
        Object obj4;
        Boolean boolBZU4;
        String str3;
        String str4;
        Intent intentA062;
        int iIntValue;
        boolean zBooleanValue4;
        Boolean bool5;
        Object obj5;
        Boolean boolBZU5;
        Intent intentA063;
        CNX cnx;
        MessengerCommunityDirectInviteNotification messengerCommunityDirectInviteNotification;
        String str5;
        PendingIntent pendingIntentA09;
        PendingIntent pendingIntentA07;
        boolean zBooleanValue5;
        Boolean bool6;
        Object obj6;
        Boolean boolBZU6;
        PendingIntent pendingIntentA0B;
        boolean zBooleanValue6;
        Boolean bool7;
        Object obj7;
        Boolean boolBZU7;
        boolean zBooleanValue7;
        Boolean bool8;
        Object obj8;
        Boolean boolBZU8;
        boolean zBooleanValue8;
        Boolean bool9;
        Object obj9;
        Boolean boolBZU9;
        C1YE c1ye2 = i2;
        try {
            try {
                try {
                    if (c1ye2 == 29850) {
                        if (c1517978j.A1U == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycle.handler.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeNextBillingCycleNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h2 = c1517978j.A02;
                                    if (c4h2 == null || (boolBZU9 = c4h2.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycle.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeNextBillingCycleKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        int i5 = AbstractC155617Oi.A00;
                                        if (i5 != i4 || (bool9 = AbstractC155617Oi.A01) == null) {
                                            if (AbstractC155617Oi.A01 == null || i5 != i4) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycle.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeNextBillingCycleKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155617Oi.A01 = true;
                                                        AbstractC155617Oi.A00 = i4;
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue8 = AbstractC155617Oi.A01.booleanValue();
                                        } else {
                                            zBooleanValue8 = bool9.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue8 = boolBZU9.booleanValue();
                                    }
                                    if (zBooleanValue8) {
                                        Context context2 = c1517978j.A00;
                                        FbUserSession fbUserSession2 = c1517978j.A01;
                                        C24750yX.A0H(context2, 1, fbUserSession2);
                                        C0112x5ae63516 c0112x5ae63516 = new C0112x5ae63516();
                                        c0112x5ae63516.A00 = context2;
                                        c0112x5ae63516.A01 = fbUserSession2;
                                        c0112x5ae63516.A04 = A0B(context2);
                                        c0112x5ae63516.A03 = A0A(context2);
                                        c0112x5ae63516.A05 = AbstractC93734aB.A0Z();
                                        c0112x5ae63516.A02 = AbstractC93734aB.A0d();
                                        c0112x5ae63516.A06 = AbstractC93734aB.A0e(context2);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A07 = c0112x5ae63516;
                                        obj9 = C1Y5.A02;
                                    } else {
                                        obj9 = C1Y5.A03;
                                    }
                                    c1517978j.A1U = obj9;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e2) {
                                    c1517978j.A1U = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1U != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycle.handler.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeNextBillingCycleNotificationHandlerImplementation", "showNotification");
                            C0112x5ae63516 c0112x5ae635162 = c1517978j.A07;
                            C0163x36899426 c0163x36899426 = (C0163x36899426) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA02 = A02(A07("fb-messenger://fxcal/settings/individual_setting?entrypoint=notification&node_identifier=ad_preferences"), c0112x5ae635162.A04, c0163x36899426, i);
                            PendingIntent pendingIntentA04 = A04(c0112x5ae635162.A04, c0163x36899426, null, i);
                            C5V0 c5v0A02 = A0D(c0112x5ae635162.A03).A02(context, c0112x5ae635162.A01, c0163x36899426, 29850);
                            c5v0A02.A0K(c0163x36899426.A02);
                            c5v0A02.A0J(c0163x36899426.A01);
                            c5v0A02.A0L(c0163x36899426.A03);
                            A0W(c5v0A02, c0112x5ae635162.A05);
                            A0X(c5v0A02, c0112x5ae635162.A05);
                            A0H(pendingIntentA04, pendingIntentA02, c5v0A02, c0112x5ae635162.A02);
                            AnonymousClass531.A02(c5v0A02, c0112x5ae635162.A06, c0163x36899426, null, 29850);
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 29851) {
                        if (c1517978j.A1T == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngrade.handler.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h22 = c1517978j.A02;
                                    if (c4h22 == null || (boolBZU8 = c4h22.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafslinkingmultiplesubscriptiondeferreddowngrade.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeKillSwitch")) == null) {
                                        int i6 = C1Y5.A00;
                                        int i7 = AbstractC155607Oh.A00;
                                        if (i7 != i6 || (bool8 = AbstractC155607Oh.A01) == null) {
                                            if (AbstractC155607Oh.A01 == null || i7 != i6) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafslinkingmultiplesubscriptiondeferreddowngrade.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155607Oh.A01 = true;
                                                        AbstractC155607Oh.A00 = i6;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e3) {
                                                    throw e3;
                                                }
                                            }
                                            zBooleanValue7 = AbstractC155607Oh.A01.booleanValue();
                                        } else {
                                            zBooleanValue7 = bool8.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue7 = boolBZU8.booleanValue();
                                    }
                                    if (zBooleanValue7) {
                                        Context context3 = c1517978j.A00;
                                        FbUserSession fbUserSession3 = c1517978j.A01;
                                        C24750yX.A0H(context3, 1, fbUserSession3);
                                        C0110xe8385134 c0110xe8385134 = new C0110xe8385134();
                                        c0110xe8385134.A00 = context3;
                                        c0110xe8385134.A01 = fbUserSession3;
                                        c0110xe8385134.A04 = A0B(context3);
                                        c0110xe8385134.A03 = A0A(context3);
                                        c0110xe8385134.A05 = AbstractC93734aB.A0Z();
                                        c0110xe8385134.A02 = AbstractC93734aB.A0d();
                                        c0110xe8385134.A06 = AbstractC93734aB.A0e(context3);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A06 = c0110xe8385134;
                                        obj8 = C1Y5.A02;
                                    } else {
                                        obj8 = C1Y5.A03;
                                    }
                                    c1517978j.A1T = obj8;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e4) {
                                    c1517978j.A1T = C1Y5.A03;
                                    throw e4;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1T != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngrade.handler.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeNotificationHandlerImplementation", "showNotification");
                            C0110xe8385134 c0110xe83851342 = c1517978j.A06;
                            C0164x66ac6148 c0164x66ac6148 = (C0164x66ac6148) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA022 = A02(A07("fb-messenger://fxcal/settings/individual_setting?entrypoint=notification&node_identifier=ad_preferences"), c0110xe83851342.A04, c0164x66ac6148, i);
                            PendingIntent pendingIntentA042 = A04(c0110xe83851342.A04, c0164x66ac6148, null, i);
                            C5V0 c5v0A022 = A0D(c0110xe83851342.A03).A02(context, c0110xe83851342.A01, c0164x66ac6148, 29851);
                            c5v0A022.A0K(c0164x66ac6148.A02);
                            c5v0A022.A0J(c0164x66ac6148.A01);
                            c5v0A022.A0L(c0164x66ac6148.A03);
                            A0W(c5v0A022, c0110xe83851342.A05);
                            A0X(c5v0A022, c0110xe83851342.A05);
                            A0H(pendingIntentA042, pendingIntentA022, c5v0A022, c0110xe83851342.A02);
                            AnonymousClass531.A02(c5v0A022, c0110xe83851342.A06, c0164x66ac6148, null, 29851);
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10080) {
                        if (c1517978j.A1i == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.communitymessaging.notify.communityreactions.handler.CommunityReactionsNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h23 = c1517978j.A02;
                                    if (c4h23 == null || (boolBZU7 = c4h23.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communityreactions.CommunitymessagingNotifyCommunityreactionsKillSwitch")) == null) {
                                        int i8 = C1Y5.A00;
                                        int i9 = AbstractC155307Nd.A00;
                                        if (i9 != i8 || (bool7 = AbstractC155307Nd.A01) == null) {
                                            if (AbstractC155307Nd.A01 == null || i9 != i8) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.communitymessaging.notify.communityreactions.CommunitymessagingNotifyCommunityreactionsKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155307Nd.A01 = true;
                                                        AbstractC155307Nd.A00 = i8;
                                                        c1yeA00.A01();
                                                    } catch (Exception e5) {
                                                        throw e5;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue6 = AbstractC155307Nd.A01.booleanValue();
                                        } else {
                                            zBooleanValue6 = bool7.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue6 = boolBZU7.booleanValue();
                                    }
                                    if (zBooleanValue6) {
                                        Context context4 = c1517978j.A00;
                                        FbUserSession fbUserSession4 = c1517978j.A01;
                                        C24750yX.A0H(context4, 1, fbUserSession4);
                                        CommunityReactionsNotificationHandlerImplementation communityReactionsNotificationHandlerImplementation = new CommunityReactionsNotificationHandlerImplementation();
                                        communityReactionsNotificationHandlerImplementation.A00 = context4;
                                        communityReactionsNotificationHandlerImplementation.A01 = fbUserSession4;
                                        communityReactionsNotificationHandlerImplementation.A02 = C273318u.A01(context4, 131400);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0L = communityReactionsNotificationHandlerImplementation;
                                        obj7 = C1Y5.A02;
                                    } else {
                                        obj7 = C1Y5.A03;
                                    }
                                    c1517978j.A1i = obj7;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e6) {
                                    c1517978j.A1i = C1Y5.A03;
                                    throw e6;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1i != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communityreactions.handler.CommunityReactionsNotificationHandlerImplementation", "showNotification");
                            CommunityReactionsNotificationHandlerImplementation communityReactionsNotificationHandlerImplementation2 = c1517978j.A0L;
                            C24750yX.A0G(context, 0);
                            C46858MTe c46858MTe = (C46858MTe) C273418w.A0D(communityReactionsNotificationHandlerImplementation2.A02);
                            FbUserSession fbUserSession5 = communityReactionsNotificationHandlerImplementation2.A01;
                            MessengerCommunityReactionNotification messengerCommunityReactionNotification = (MessengerCommunityReactionNotification) messagingNotification;
                            C24750yX.A0H(fbUserSession5, 0, messengerCommunityReactionNotification);
                            GRf gRf = (GRf) C273418w.A0D(c46858MTe.A01);
                            ThreadKey threadKey = messengerCommunityReactionNotification.A00;
                            if (!gRf.A06(threadKey)) {
                                String strA03 = C24750yX.A03(threadKey);
                                GRf gRf2 = (GRf) C273418w.A0D(c46858MTe.A01);
                                ThreadKey threadKeyA04 = messengerCommunityReactionNotification.A04();
                                if (threadKeyA04 == null) {
                                    pendingIntentA0B = null;
                                } else {
                                    C122035or c122035orA0V = AbstractC93754aD.A0V(gRf2.A04);
                                    String strA06 = messengerCommunityReactionNotification.A06();
                                    String strA08 = messengerCommunityReactionNotification.A08();
                                    Intent intentA064 = c122035orA0V.A06(threadKeyA04, strA06, strA08, "notification");
                                    intentA064.putExtra("prefer_chat_if_possible", false);
                                    A0U(intentA064, strA06, strA08);
                                    A0T(intentA064, messengerCommunityReactionNotification, "notification", null);
                                    pendingIntentA0B = ((C126775xz) C273418w.A0D(gRf2.A07)).A0B(intentA064, messengerCommunityReactionNotification, strA03, i);
                                }
                                ((GRf) C273418w.A0D(c46858MTe.A01)).A05(context, null, fbUserSession5, messengerCommunityReactionNotification, strA03, new OP6(pendingIntentA0B, A04(c46858MTe.A02, messengerCommunityReactionNotification, strA03, i), c46858MTe, messengerCommunityReactionNotification, strA03, i, 0), i);
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    C1YE c1ye3 = fbUserSession;
                    if (c1ye2 == 10092) {
                        if (c1517978j.A1f == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.communitymessaging.notify.communitydirectinvite.handler.CommunityDirectInviteNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h24 = c1517978j.A02;
                                    if (c4h24 == null || (boolBZU6 = c4h24.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communitydirectinvite.CommunitymessagingNotifyCommunitydirectinviteKillSwitch")) == null) {
                                        int i10 = C1Y5.A00;
                                        int i11 = AbstractC155277Na.A00;
                                        if (i11 != i10 || (bool6 = AbstractC155277Na.A01) == null) {
                                            if (AbstractC155277Na.A01 == null || i11 != i10) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.communitymessaging.notify.communitydirectinvite.CommunitymessagingNotifyCommunitydirectinviteKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155277Na.A01 = true;
                                                        AbstractC155277Na.A00 = i10;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e7) {
                                                    throw e7;
                                                }
                                            }
                                            zBooleanValue5 = AbstractC155277Na.A01.booleanValue();
                                        } else {
                                            zBooleanValue5 = bool6.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue5 = boolBZU6.booleanValue();
                                    }
                                    if (zBooleanValue5) {
                                        Context context5 = c1517978j.A00;
                                        C24750yX.A0G(context5, 1);
                                        CommunityDirectInviteNotificationHandlerImplementation communityDirectInviteNotificationHandlerImplementation = new CommunityDirectInviteNotificationHandlerImplementation();
                                        communityDirectInviteNotificationHandlerImplementation.A00 = context5;
                                        communityDirectInviteNotificationHandlerImplementation.A01 = C273318u.A01(context5, 82867);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0I = communityDirectInviteNotificationHandlerImplementation;
                                        obj6 = C1Y5.A02;
                                    } else {
                                        obj6 = C1Y5.A03;
                                    }
                                    c1517978j.A1f = obj6;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e8) {
                                    c1517978j.A1f = C1Y5.A03;
                                    throw e8;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1f != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communitydirectinvite.handler.CommunityDirectInviteNotificationHandlerImplementation", "showNotification");
                            CommunityDirectInviteNotificationHandlerImplementation communityDirectInviteNotificationHandlerImplementation2 = c1517978j.A0I;
                            AbstractC93754aD.A1L(context, c1ye3);
                            C27304CsK c27304CsK = (C27304CsK) C273418w.A0D(communityDirectInviteNotificationHandlerImplementation2.A01);
                            MessengerCommunityDirectInviteNotification messengerCommunityDirectInviteNotification2 = (MessengerCommunityDirectInviteNotification) messagingNotification;
                            C24750yX.A0G(messengerCommunityDirectInviteNotification2, 1);
                            GRf gRf3 = (GRf) C273418w.A0D(c27304CsK.A01);
                            ThreadKey threadKey2 = messengerCommunityDirectInviteNotification2.A00;
                            if (!gRf3.A06(threadKey2)) {
                                String strA032 = C24750yX.A03(threadKey2);
                                C273418w.A0G(c27304CsK.A01);
                                CommunityMessagingLoggerModel communityMessagingLoggerModelA01 = GRf.A01(messengerCommunityDirectInviteNotification2, "direct_invite_notification", null);
                                boolean z = !messengerCommunityDirectInviteNotification2.A07;
                                String str6 = messengerCommunityDirectInviteNotification2.A06;
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                if (!messengerCommunityDirectInviteNotification2.A08) {
                                    String string = context.getString(2132020325);
                                    if (!z || str6 == null) {
                                        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA05 = C5JW.A01.A05(messengerCommunityDirectInviteNotification2, null);
                                        cnx = CNX.NOTIFICATION_LONG_PRESS;
                                        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA01 = C5JX.A01(cnx, messengerCommunityDirectInviteNotification2, "invite_accepted", "direct_invite_join_button", null);
                                        C122035or c122035orA0V2 = AbstractC93754aD.A0V(c27304CsK.A03);
                                        String str7 = messengerCommunityDirectInviteNotification2.A03;
                                        String str8 = messengerCommunityDirectInviteNotification2.A04;
                                        Intent intentA065 = c122035orA0V2.A06(threadKey2, str7, str8, "direct_invite_notification");
                                        A0U(intentA065, str7, str8);
                                        intentA065.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "DIRECT_INVITE_NOTIFICATION");
                                        intentA065.putExtra("logger", communityMessagingLoggerModelA01);
                                        intentA065.putExtra("notificationCtaLogger", communityMessagingNotificationsLoggerModelA01);
                                        intentA065.putExtra("notifications_logger_model", communityMessagingNotificationsLoggerModelA05);
                                        messengerCommunityDirectInviteNotification = messengerCommunityDirectInviteNotification2;
                                        str5 = strA032;
                                        pendingIntentA09 = ((C126775xz) C273418w.A0D(c27304CsK.A04)).A09(intentA065, messengerCommunityDirectInviteNotification, null, str5, null, i);
                                    } else {
                                        cnx = CNX.NOTIFICATION_LONG_PRESS;
                                        messengerCommunityDirectInviteNotification = messengerCommunityDirectInviteNotification2;
                                        str5 = strA032;
                                        pendingIntentA09 = ((C126775xz) C273418w.A0D(c27304CsK.A04)).A09(C27304CsK.A00(messengerCommunityDirectInviteNotification2, C5JX.A01(cnx, messengerCommunityDirectInviteNotification2, "invite_accepted", "direct_invite_join_button", null), c27304CsK, str6), messengerCommunityDirectInviteNotification, null, str5, null, i);
                                    }
                                    arrayListA0t.add(new C125725vt(pendingIntentA09, string, 0).A01());
                                    String string2 = context.getString(2132020322);
                                    CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA012 = C5JX.A01(cnx, messengerCommunityDirectInviteNotification2, "invite_declined", "direct_invite_decline_button", null);
                                    if (z) {
                                        Intent intentA08 = AnonymousClass001.A08("com.facebook.messaging.communitymessaging.receivers.action.NOTIFICATION_CHANNEL_NON_MEMBER_DIRECT_INVITE_DECLINED");
                                        intentA08.setPackage(context.getPackageName());
                                        A0R(intentA08);
                                        intentA08.putExtra("communityID", messengerCommunityDirectInviteNotification2.A03);
                                        intentA08.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "DIRECT_INVITE_NOTIFICATION");
                                        intentA08.putExtra("notificationCtaLogger", communityMessagingNotificationsLoggerModelA012);
                                        pendingIntentA07 = ((C126775xz) C273418w.A0D(c27304CsK.A04)).A07(intentA08, messengerCommunityDirectInviteNotification, C0RG.A01, str5, i);
                                    } else {
                                        Intent intentA082 = AnonymousClass001.A08("com.facebook.messaging.communitymessaging.receivers.action.NOTIFICATION_CHANNEL_DIRECT_INVITE_DECLINED");
                                        intentA082.setPackage(context.getPackageName());
                                        A0R(intentA082);
                                        intentA082.putExtra("threadID", threadKey2.A04);
                                        intentA082.putExtra("groupID", messengerCommunityDirectInviteNotification2.A04);
                                        intentA082.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "DIRECT_INVITE_NOTIFICATION");
                                        intentA082.putExtra("notificationCtaLogger", communityMessagingNotificationsLoggerModelA012);
                                        pendingIntentA07 = ((C126775xz) C273418w.A0D(c27304CsK.A04)).A07(intentA082, messengerCommunityDirectInviteNotification, C0RG.A01, str5, i);
                                    }
                                    arrayListA0t.add(new C125725vt(pendingIntentA07, string2, 0).A01());
                                }
                                GBE gbe = (GBE) C273418w.A0D(c27304CsK.A02);
                                if (!z || str6 == null) {
                                    C5JX c5jx = C5JW.A01;
                                    CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA052 = c5jx.A05(messengerCommunityDirectInviteNotification2, null);
                                    C122035or c122035orA0V3 = AbstractC93754aD.A0V(c27304CsK.A03);
                                    String str9 = messengerCommunityDirectInviteNotification2.A03;
                                    String str10 = messengerCommunityDirectInviteNotification2.A04;
                                    intentA063 = c122035orA0V3.A06(threadKey2, str9, str10, "direct_invite_notification");
                                    A0U(intentA063, str9, str10);
                                    intentA063.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "DIRECT_INVITE_NOTIFICATION");
                                    intentA063.putExtra("logger", communityMessagingLoggerModelA01);
                                    intentA063.putExtra("notifications_logger_model", communityMessagingNotificationsLoggerModelA052);
                                    intentA063.putExtra("thread_type", messengerCommunityDirectInviteNotification2.A02);
                                    intentA063.putExtra("join_behavior", messengerCommunityDirectInviteNotification2.A01);
                                    intentA063.putExtra("jewel_dedup_id", messengerCommunityDirectInviteNotification2.A05);
                                    C273418w.A0G(c27304CsK.A01);
                                    intentA063.putExtra("logger", GRf.A01(messengerCommunityDirectInviteNotification2, "direct_invite_notification", null));
                                    intentA063.putExtra("notifications_logger_model", c5jx.A05(messengerCommunityDirectInviteNotification2, null));
                                } else {
                                    intentA063 = C27304CsK.A00(messengerCommunityDirectInviteNotification2, C5JW.A01.A03(c1ye3, messengerCommunityDirectInviteNotification2, null), c27304CsK, str6);
                                }
                                gbe.A00(context, intentA063, null, c1ye3, messengerCommunityDirectInviteNotification2, strA032, arrayListA0t, i);
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10094) {
                        if (c1517978j.A1g == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.communitymessaging.notify.communityinvitelinkjoin.handler.CommunityInviteLinkJoinNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h25 = c1517978j.A02;
                                    if (c4h25 == null || (boolBZU5 = c4h25.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communityinvitelinkjoin.CommunitymessagingNotifyCommunityinvitelinkjoinKillSwitch")) == null) {
                                        int i12 = C1Y5.A00;
                                        int i13 = AbstractC155287Nb.A00;
                                        if (i13 != i12 || (bool5 = AbstractC155287Nb.A01) == null) {
                                            if (AbstractC155287Nb.A01 == null || i13 != i12) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.communitymessaging.notify.communityinvitelinkjoin.CommunitymessagingNotifyCommunityinvitelinkjoinKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155287Nb.A01 = true;
                                                        AbstractC155287Nb.A00 = i12;
                                                        c1yeA00.A01();
                                                    } catch (Exception e9) {
                                                        throw e9;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue4 = AbstractC155287Nb.A01.booleanValue();
                                        } else {
                                            zBooleanValue4 = bool5.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue4 = boolBZU5.booleanValue();
                                    }
                                    if (zBooleanValue4) {
                                        Context context6 = c1517978j.A00;
                                        C24750yX.A0G(context6, 1);
                                        CommunityInviteLinkJoinNotificationHandlerImplementation communityInviteLinkJoinNotificationHandlerImplementation = new CommunityInviteLinkJoinNotificationHandlerImplementation();
                                        communityInviteLinkJoinNotificationHandlerImplementation.A00 = context6;
                                        communityInviteLinkJoinNotificationHandlerImplementation.A01 = C273318u.A01(context6, 98787);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0J = communityInviteLinkJoinNotificationHandlerImplementation;
                                        obj5 = C1Y5.A02;
                                    } else {
                                        obj5 = C1Y5.A03;
                                    }
                                    c1517978j.A1g = obj5;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e10) {
                                    c1517978j.A1g = C1Y5.A03;
                                    throw e10;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1g != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communityinvitelinkjoin.handler.CommunityInviteLinkJoinNotificationHandlerImplementation", "showNotification");
                            CommunityInviteLinkJoinNotificationHandlerImplementation communityInviteLinkJoinNotificationHandlerImplementation2 = c1517978j.A0J;
                            AbstractC93754aD.A1L(context, c1ye3);
                            FYv fYv = (FYv) C273418w.A0D(communityInviteLinkJoinNotificationHandlerImplementation2.A01);
                            MessengerCommunityInviteLinkJoinNotification messengerCommunityInviteLinkJoinNotification = (MessengerCommunityInviteLinkJoinNotification) messagingNotification;
                            C24750yX.A0G(messengerCommunityInviteLinkJoinNotification, 1);
                            ThreadKey threadKey3 = messengerCommunityInviteLinkJoinNotification.A00;
                            if (threadKey3 == null) {
                                C122035or c122035orA0V4 = AbstractC93754aD.A0V(fYv.A03);
                                String str11 = messengerCommunityInviteLinkJoinNotification.A01;
                                String str12 = messengerCommunityInviteLinkJoinNotification.A02;
                                Intent intentA083 = c122035orA0V4.A08(str11, str12, null);
                                A0U(intentA083, str11, str12);
                                intentA083.putExtra("notifications_logger_model", C5JW.A01.A04(messengerCommunityInviteLinkJoinNotification, null));
                                ((GBE) C273418w.A0D(fYv.A02)).A00(context, intentA083, null, c1ye3, messengerCommunityInviteLinkJoinNotification, AbstractC10760Rg.A0x("communityID:", str11, "groupID:", str12), null, i);
                            } else if (!((GRf) C273418w.A0D(fYv.A01)).A06(threadKey3)) {
                                C122035or c122035orA0V5 = AbstractC93754aD.A0V(fYv.A03);
                                String str13 = messengerCommunityInviteLinkJoinNotification.A01;
                                String str14 = messengerCommunityInviteLinkJoinNotification.A02;
                                Intent intentA066 = c122035orA0V5.A06(threadKey3, str13, str14, "notification");
                                CommunityMessagingLoggerModel communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, str13, str14, C18O.A0g(threadKey3), null, "channel_open_notifications", "messenger", C18M.A00(248), null, null, AnonymousClass001.A0w());
                                AbstractC93754aD.A0V(fYv.A03).A08(str13, str14, null);
                                A0U(intentA066, str13, str14);
                                intentA066.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "NOTIFICATION");
                                intentA066.putExtra("logger", communityMessagingLoggerModel);
                                intentA066.putExtra("notifications_logger_model", C5JW.A01.A05(messengerCommunityInviteLinkJoinNotification, null));
                                ((GBE) C273418w.A0D(fYv.A02)).A00(context, intentA066, null, c1ye3, messengerCommunityInviteLinkJoinNotification, C24750yX.A03(threadKey3), null, i);
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10095) {
                        if (c1517978j.A1c == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.communitymessaging.notify.communitychannelcreation.handler.CommunityChannelCreationNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h26 = c1517978j.A02;
                                    if (c4h26 == null || (boolBZU4 = c4h26.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communitychannelcreation.CommunitymessagingNotifyCommunitychannelcreationKillSwitch")) == null) {
                                        int i14 = C1Y5.A00;
                                        int i15 = C7NX.A00;
                                        if (i15 != i14 || (bool4 = C7NX.A01) == null) {
                                            if (C7NX.A01 == null || i15 != i14) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.communitymessaging.notify.communitychannelcreation.CommunitymessagingNotifyCommunitychannelcreationKillSwitch");
                                                try {
                                                    try {
                                                        C7NX.A01 = true;
                                                        C7NX.A00 = i14;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e11) {
                                                    throw e11;
                                                }
                                            }
                                            zBooleanValue3 = C7NX.A01.booleanValue();
                                        } else {
                                            zBooleanValue3 = bool4.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue3 = boolBZU4.booleanValue();
                                    }
                                    if (zBooleanValue3) {
                                        Context context7 = c1517978j.A00;
                                        C24750yX.A0G(context7, 1);
                                        CommunityChannelCreationNotificationHandlerImplementation communityChannelCreationNotificationHandlerImplementation = new CommunityChannelCreationNotificationHandlerImplementation();
                                        communityChannelCreationNotificationHandlerImplementation.A00 = context7;
                                        communityChannelCreationNotificationHandlerImplementation.A01 = C273318u.A01(context7, 98788);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0F = communityChannelCreationNotificationHandlerImplementation;
                                        obj4 = C1Y5.A02;
                                    } else {
                                        obj4 = C1Y5.A03;
                                    }
                                    c1517978j.A1c = obj4;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e12) {
                                    c1517978j.A1c = C1Y5.A03;
                                    throw e12;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1c != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communitychannelcreation.handler.CommunityChannelCreationNotificationHandlerImplementation", "showNotification");
                            CommunityChannelCreationNotificationHandlerImplementation communityChannelCreationNotificationHandlerImplementation2 = c1517978j.A0F;
                            AbstractC93754aD.A1L(context, c1ye3);
                            C32702FYu c32702FYu = (C32702FYu) C273418w.A0D(communityChannelCreationNotificationHandlerImplementation2.A01);
                            MessengerCommunityChannelCreationNotification messengerCommunityChannelCreationNotification = (MessengerCommunityChannelCreationNotification) messagingNotification;
                            C24750yX.A0G(messengerCommunityChannelCreationNotification, 1);
                            GRf gRf4 = (GRf) C273418w.A0D(c32702FYu.A01);
                            ThreadKey threadKey4 = messengerCommunityChannelCreationNotification.A00;
                            if (!gRf4.A06(threadKey4)) {
                                Integer num = messengerCommunityChannelCreationNotification.A01;
                                int i16 = CL6.A04.intValue;
                                if (num == null || num.intValue() != i16) {
                                    C122035or c122035orA0V6 = AbstractC93754aD.A0V(c32702FYu.A03);
                                    str3 = messengerCommunityChannelCreationNotification.A03;
                                    str4 = messengerCommunityChannelCreationNotification.A04;
                                    intentA062 = c122035orA0V6.A06(threadKey4, str3, str4, "channel_creation_notification");
                                } else {
                                    C122035or c122035orA0V7 = AbstractC93754aD.A0V(c32702FYu.A03);
                                    str3 = messengerCommunityChannelCreationNotification.A03;
                                    str4 = messengerCommunityChannelCreationNotification.A04;
                                    intentA062 = c122035orA0V7.A08(str3, str4, "channel_creation_notification");
                                }
                                C24750yX.A0F(intentA062);
                                A0U(intentA062, str3, str4);
                                intentA062.putExtra("threadID", C18O.A0g(threadKey4));
                                intentA062.putExtra("thread_type", messengerCommunityChannelCreationNotification.A02);
                                intentA062.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "CHANNEL_CREATION_NOTIFICATION");
                                intentA062.putExtra("jewel_dedup_id", messengerCommunityChannelCreationNotification.A05);
                                int i17 = CL6.A05.intValue;
                                if (num != null && (iIntValue = num.intValue()) == i17) {
                                    intentA062.putExtra("join_behavior", iIntValue);
                                }
                                C273418w.A0G(c32702FYu.A01);
                                A0T(intentA062, messengerCommunityChannelCreationNotification, "channel_creation_notification", null);
                                String strA033 = C24750yX.A03(threadKey4);
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putCharSequence("msgId", messengerCommunityChannelCreationNotification.A06);
                                bundleA0G.putCharSequence("threadKeyString", threadKey4.toString());
                                bundleA0G.putBoolean("isCommunity", true);
                                ((GBE) C273418w.A0D(c32702FYu.A02)).A00(context, intentA062, bundleA0G, c1ye3, messengerCommunityChannelCreationNotification, strA033, null, i);
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10136) {
                        if (c1517978j.A1l == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.communitymessaging.notify.communitytrending.handler.CommunityTrendingNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h27 = c1517978j.A02;
                                    if (c4h27 == null || (boolBZU3 = c4h27.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communitytrending.CommunitymessagingNotifyCommunitytrendingKillSwitch")) == null) {
                                        int i18 = C1Y5.A00;
                                        int i19 = AbstractC155327Nf.A00;
                                        if (i19 != i18 || (bool3 = AbstractC155327Nf.A01) == null) {
                                            if (AbstractC155327Nf.A01 == null || i19 != i18) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.communitymessaging.notify.communitytrending.CommunitymessagingNotifyCommunitytrendingKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155327Nf.A01 = true;
                                                        AbstractC155327Nf.A00 = i18;
                                                        c1yeA00.A01();
                                                    } catch (Exception e13) {
                                                        throw e13;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue2 = AbstractC155327Nf.A01.booleanValue();
                                        } else {
                                            zBooleanValue2 = bool3.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU3.booleanValue();
                                    }
                                    if (zBooleanValue2) {
                                        Context context8 = c1517978j.A00;
                                        C24750yX.A0G(context8, 1);
                                        CommunityTrendingNotificationHandlerImplementation communityTrendingNotificationHandlerImplementation = new CommunityTrendingNotificationHandlerImplementation();
                                        communityTrendingNotificationHandlerImplementation.A00 = context8;
                                        communityTrendingNotificationHandlerImplementation.A01 = C273318u.A01(context8, 98786);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0O = communityTrendingNotificationHandlerImplementation;
                                        obj3 = C1Y5.A02;
                                    } else {
                                        obj3 = C1Y5.A03;
                                    }
                                    c1517978j.A1l = obj3;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e14) {
                                    c1517978j.A1l = C1Y5.A03;
                                    throw e14;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1l != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communitytrending.handler.CommunityTrendingNotificationHandlerImplementation", "showNotification");
                            CommunityTrendingNotificationHandlerImplementation communityTrendingNotificationHandlerImplementation2 = c1517978j.A0O;
                            AbstractC93754aD.A1L(context, c1ye3);
                            FYw fYw = (FYw) C273418w.A0D(communityTrendingNotificationHandlerImplementation2.A01);
                            MessengerCommunityTrendingNotification messengerCommunityTrendingNotification = (MessengerCommunityTrendingNotification) messagingNotification;
                            C24750yX.A0G(messengerCommunityTrendingNotification, 1);
                            GRf gRf5 = (GRf) C273418w.A0D(fYw.A01);
                            ThreadKey threadKey5 = messengerCommunityTrendingNotification.A00;
                            if (!gRf5.A06(threadKey5)) {
                                C122035or c122035orA0V8 = AbstractC93754aD.A0V(fYw.A03);
                                String str15 = messengerCommunityTrendingNotification.A02;
                                String str16 = messengerCommunityTrendingNotification.A03;
                                Intent intentA067 = c122035orA0V8.A06(threadKey5, str15, str16, "trending_notification");
                                A0U(intentA067, str15, str16);
                                intentA067.putExtra("threadID", C18O.A0g(threadKey5));
                                intentA067.putExtra("thread_type", messengerCommunityTrendingNotification.A01);
                                intentA067.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "TRENDING_NOTIFICATION");
                                long j2 = Long.parseLong(messengerCommunityTrendingNotification.A06());
                                long j3 = Long.parseLong(messengerCommunityTrendingNotification.A08());
                                ThreadKey threadKeyA042 = messengerCommunityTrendingNotification.A04();
                                long jA0w = threadKeyA042 != null ? threadKeyA042.A0w() : 0L;
                                String strA02 = C5JX.A02(((MessagingNotification) messengerCommunityTrendingNotification).A02, messengerCommunityTrendingNotification.A0B());
                                String strA0D = messengerCommunityTrendingNotification.A0D();
                                Long lA0c = strA0D != null ? C18O.A0c(strA0D) : null;
                                String str17 = ((CommunityMessagingNotification) messengerCommunityTrendingNotification).A04;
                                String strA07 = messengerCommunityTrendingNotification.A07();
                                PushProperty pushProperty = ((MessagingNotification) messengerCommunityTrendingNotification).A03;
                                intentA067.putExtra("notifications_logger_model", new CommunityMessagingNotificationsLoggerModel(CNC.TAP, CNX.MESSENGER, null, Long.valueOf(j2), Long.valueOf(jA0w), Long.valueOf(j3), lA0c, "chat_preview_open", "notification", strA02, strA07, pushProperty == null ? null : pushProperty.A0C, str17, null));
                                String strA034 = C24750yX.A03(threadKey5);
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putCharSequence("msgId", messengerCommunityTrendingNotification.A04);
                                bundleA0G2.putCharSequence("threadKeyString", threadKey5.toString());
                                bundleA0G2.putBoolean("isCommunity", true);
                                ((GBE) C273418w.A0D(fYw.A02)).A00(context, intentA067, bundleA0G2, c1ye3, messengerCommunityTrendingNotification, strA034, null, i);
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 != 10096) {
                        if (c1ye2 != 10111) {
                            A0O(context, c1ye3, c1517978j, messagingNotification, c1ye, atomicInteger, i, c1ye2);
                            return;
                        }
                        if (c1517978j.A1j == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.communitymessaging.notify.communityrecallnotification.handler.CommunityRecallNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h28 = c1517978j.A02;
                                    if (c4h28 == null || (boolBZU = c4h28.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communityrecallnotification.CommunitymessagingNotifyCommunityrecallnotificationKillSwitch")) == null) {
                                        int i20 = C1Y5.A00;
                                        int i21 = AbstractC155317Ne.A00;
                                        if (i21 != i20 || (bool = AbstractC155317Ne.A01) == null) {
                                            if (AbstractC155317Ne.A01 == null || i21 != i20) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.communitymessaging.notify.communityrecallnotification.CommunitymessagingNotifyCommunityrecallnotificationKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155317Ne.A01 = true;
                                                        AbstractC155317Ne.A00 = i20;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e15) {
                                                    throw e15;
                                                }
                                            }
                                            zBooleanValue = AbstractC155317Ne.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        FbUserSession fbUserSession6 = c1517978j.A01;
                                        C24750yX.A0G(fbUserSession6, 1);
                                        CommunityRecallNotificationHandlerImplementation communityRecallNotificationHandlerImplementation = new CommunityRecallNotificationHandlerImplementation();
                                        communityRecallNotificationHandlerImplementation.A00 = fbUserSession6;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0M = communityRecallNotificationHandlerImplementation;
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    c1517978j.A1j = obj;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e16) {
                                    c1517978j.A1j = C1Y5.A03;
                                    throw e16;
                                }
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1j != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communityrecallnotification.handler.CommunityRecallNotificationHandlerImplementation", "showNotification");
                            CommunityRecallNotificationHandlerImplementation communityRecallNotificationHandlerImplementation2 = c1517978j.A0M;
                            C24750yX.A0G(context, 0);
                            C271918d c271918d = new C271918d(context, 66317);
                            C271918d c271918dA00 = C271918d.A00(83072);
                            if (messagingNotification instanceof CommunityMessagingNotification) {
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                linkedHashMapA10.put("reason", "UnsendMessage");
                                CommunityMessagingNotification communityMessagingNotification = (CommunityMessagingNotification) messagingNotification;
                                String str18 = communityMessagingNotification.A04;
                                if (str18 == null || str18.length() == 0) {
                                    ((C45E) c271918d.get()).AFz(communityMessagingNotification.A04(), "UnsendMessage");
                                    str = "Message Id is null, clear thread notifications";
                                } else {
                                    ThreadKey threadKeyA043 = communityMessagingNotification.A04();
                                    AnonymousClass530 anonymousClass530 = (AnonymousClass530) C272118f.A01(68774);
                                    Iterator it = C86203zr.A00(((C86203zr) C272118f.A01(68736)).A02).iterator();
                                    boolean z2 = false;
                                    while (it.hasNext()) {
                                        C5JY c5jy = (C5JY) it.next();
                                        Notification notification = c5jy.A01;
                                        Bundle bundle = notification.extras;
                                        if (bundle != null) {
                                            int i22 = c5jy.A00;
                                            if (i22 == 10078 || i22 == 900010078) {
                                                C1518078k c1518078k = new C1518078k(notification, context);
                                                C271918d c271918dA002 = C271918d.A00(68771);
                                                ENQ enqA03 = ENQ.A03(notification);
                                                if ((enqA03 instanceof NotificationCompat$MessagingStyle) && (notificationCompat$MessagingStyle = (NotificationCompat$MessagingStyle) enqA03) != null && ((C63P) c271918dA002.get()).A00(notificationCompat$MessagingStyle, str18) != null) {
                                                    c271918dA002.get();
                                                    List list = notificationCompat$MessagingStyle.A03;
                                                    Iterator it2 = list.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            break;
                                                        }
                                                        C63O c63o = (C63O) C18N.A0o(it2);
                                                        C24750yX.A0G(c63o, 0);
                                                        if (C24750yX.areEqual(c63o.A01.getString("msgId"), str18)) {
                                                            it2.remove();
                                                            break;
                                                        }
                                                    }
                                                    if (list.size() == 0) {
                                                        ((AnonymousClass530) C272118f.A01(68774)).A00(c5jy.A02, i22);
                                                    } else {
                                                        c1518078k.A0I(notificationCompat$MessagingStyle);
                                                        c1518078k.A0N(true);
                                                        AnonymousClass531.A03(c1518078k, (AnonymousClass531) AbstractC272018e.A07(context, 67054), messagingNotification, c5jy.A02, i22);
                                                    }
                                                    z2 = true;
                                                }
                                            } else {
                                                String string3 = bundle.getString("msgId", "");
                                                if (string3 != null && string3.equalsIgnoreCase(str18)) {
                                                    C272118f.A01(68772);
                                                    if (i22 == 10079 && C18N.A1X(C1CO.A0B(communityRecallNotificationHandlerImplementation2.A00, 0), 36323058114252621L)) {
                                                        strValueOf = c5jy.A02;
                                                        iHashCode = 10079;
                                                    } else {
                                                        strValueOf = String.valueOf(threadKeyA043);
                                                        iHashCode = string3.hashCode();
                                                    }
                                                    anonymousClass530.A00(strValueOf, iHashCode);
                                                    z2 = true;
                                                }
                                            }
                                        }
                                    }
                                    str = z2 ? "Clear specific notification" : "Notification not found";
                                }
                                linkedHashMapA10.put("reason", "UnsendMessage");
                                linkedHashMapA10.put("notes", str);
                                C5JW.A00((C5JW) c271918dA00.get(), C5JX.A01(CNX.MESSENGER, communityMessagingNotification, "notification_remove", "notification_recall", linkedHashMapA10));
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1517978j.A1m == null) {
                        C1YE c1yeA002 = C1517978j.A00(c1517978j, atomicInteger);
                        c1yeA002.A02("messaging.communitymessaging.notify.defaulthandler.handler.CommunityDefaultHandlerImplementation");
                        try {
                            try {
                                C4H2 c4h29 = c1517978j.A02;
                                if (c4h29 == null || (boolBZU2 = c4h29.BZU("com.facebook.messaging.communitymessaging.plugins.notify.defaulthandler.CommunitymessagingNotifyDefaulthandlerKillSwitch")) == null) {
                                    int i23 = C1Y5.A00;
                                    zA00 = (C7WV.A00 != i23 || (bool2 = C7WV.A01) == null) ? C7WV.A00(c1yeA002, atomicInteger, i23) : bool2.booleanValue();
                                } else {
                                    zA00 = boolBZU2.booleanValue();
                                }
                                if (zA00) {
                                    Context context9 = c1517978j.A00;
                                    C24750yX.A0G(context9, 1);
                                    CommunityDefaultHandlerImplementation communityDefaultHandlerImplementation = new CommunityDefaultHandlerImplementation();
                                    communityDefaultHandlerImplementation.A00 = context9;
                                    communityDefaultHandlerImplementation.A01 = C273318u.A01(context9, 83047);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c1517978j.A0P = communityDefaultHandlerImplementation;
                                    obj2 = C1Y5.A02;
                                } else {
                                    obj2 = C1Y5.A03;
                                }
                                c1517978j.A1m = obj2;
                                C18P.A17(c1yeA002);
                            } catch (Exception e17) {
                                c1517978j.A1m = C1Y5.A03;
                                throw e17;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            j = c1yeA002.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i3 = -1763805368;
                            C0CT.A00(j, i3);
                            throw th;
                        }
                    }
                    if (c1517978j.A1m != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.notify.defaulthandler.handler.CommunityDefaultHandlerImplementation", "showNotification");
                        CommunityDefaultHandlerImplementation communityDefaultHandlerImplementation2 = c1517978j.A0P;
                        AbstractC93754aD.A1L(context, c1ye3);
                        C27276Crp c27276Crp = (C27276Crp) C273418w.A0D(communityDefaultHandlerImplementation2.A01);
                        CommunityMessagingDefaultNotification communityMessagingDefaultNotification = (CommunityMessagingDefaultNotification) messagingNotification;
                        C24750yX.A0G(communityMessagingDefaultNotification, 1);
                        GRf gRf6 = (GRf) C273418w.A0D(c27276Crp.A01);
                        ThreadKey threadKey6 = communityMessagingDefaultNotification.A00;
                        if (!gRf6.A06(threadKey6)) {
                            String str19 = communityMessagingDefaultNotification.A05;
                            int iHashCode2 = str19 != null ? str19.hashCode() : 0;
                            String strValueOf2 = String.valueOf(threadKey6);
                            HashMap mapA0w = AnonymousClass001.A0w();
                            String strA00 = C7U3.A00(C0RG.A00);
                            String str20 = communityMessagingDefaultNotification.A07;
                            if (str20 != null) {
                                strA00 = str20;
                            }
                            if (!C24750yX.areEqual(strA00, strA00)) {
                                if (C24750yX.areEqual(strA00, C7U3.A00(C0RG.A01))) {
                                    intentA06 = C27276Crp.A00(communityMessagingDefaultNotification, c27276Crp, mapA0w);
                                } else if (C24750yX.areEqual(strA00, C7U3.A00(C0RG.A0N))) {
                                    C273418w.A0G(c27276Crp.A03);
                                    Uri.Builder builderA07 = AbstractC93764aE.A07(communityMessagingDefaultNotification.A03, communityMessagingDefaultNotification.A02);
                                    AbstractC93764aE.A0n(builderA07, AbstractC76793hO.A00(605), "true", "notification");
                                    intentA06 = AbstractC93754aD.A0D(builderA07, "com.facebook.orca.notify.SECURE_VIEW");
                                    C273418w.A0G(c27276Crp.A01);
                                    intentA06.putExtra("logger", GRf.A02(communityMessagingDefaultNotification, mapA0w));
                                    intentA06.putExtra("notifications_logger_model", C5JW.A01.A04(communityMessagingDefaultNotification, mapA0w));
                                    intentA06.putExtra("jewel_dedup_id", communityMessagingDefaultNotification.A04);
                                } else {
                                    if (C24750yX.areEqual(strA00, C7U3.A00(C0RG.A0Y))) {
                                        C273418w.A0G(c27276Crp.A03);
                                        String str21 = communityMessagingDefaultNotification.A02;
                                        String str22 = communityMessagingDefaultNotification.A03;
                                        builderBuildUpon = AbstractC93734aB.A0H("fb-messenger://community").buildUpon();
                                        builderBuildUpon.appendQueryParameter("community_id", str21);
                                        builderBuildUpon.appendQueryParameter("group_id", str22);
                                        builderBuildUpon.appendQueryParameter(AbstractC76793hO.A00(442), "true");
                                        builderBuildUpon.appendQueryParameter(AbstractC76793hO.A00(7), "messenger_community_messaging:member_chat_suggestion_notification");
                                        str2 = "com.facebook.orca.notify.SECURE_VIEW";
                                    } else if (C24750yX.areEqual(strA00, C7U3.A00(C0RG.A0j))) {
                                        if (threadKey6 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        C273418w.A0G(c27276Crp.A03);
                                        String str23 = communityMessagingDefaultNotification.A02;
                                        String str24 = communityMessagingDefaultNotification.A03;
                                        String str25 = communityMessagingDefaultNotification.A08;
                                        if (str25 == null) {
                                            str25 = "";
                                        }
                                        builderBuildUpon = AbstractC93734aB.A0H("fb-messenger://community").buildUpon();
                                        builderBuildUpon.appendQueryParameter("community_id", str23);
                                        builderBuildUpon.appendQueryParameter("group_id", str24);
                                        builderBuildUpon.appendQueryParameter(AnonymousClass000.A00(148), str25);
                                        builderBuildUpon.appendQueryParameter("threadkey", threadKey6.toString());
                                        builderBuildUpon.appendQueryParameter(C18M.A00(113), "true");
                                        builderBuildUpon.appendQueryParameter("from_notification", String.valueOf(true));
                                        str2 = "android.intent.action.VIEW";
                                    } else if (C24750yX.areEqual(strA00, C7U3.A00(C0RG.A0u))) {
                                        C273418w.A0G(c27276Crp.A03);
                                        Uri.Builder builderA072 = AbstractC93764aE.A07(communityMessagingDefaultNotification.A03, communityMessagingDefaultNotification.A02);
                                        AbstractC93764aE.A0n(builderA072, AbstractC76793hO.A00(604), "true", "notification");
                                        intentA06 = AbstractC93754aD.A0D(builderA072, "com.facebook.orca.notify.SECURE_VIEW").putExtra("jewel_dedup_id", communityMessagingDefaultNotification.A04);
                                        C24750yX.A0C(intentA06);
                                    }
                                    intentA06 = AbstractC93754aD.A0D(builderBuildUpon, str2);
                                }
                                A0R(intentA06);
                                intentA06.putExtra("communityID", communityMessagingDefaultNotification.A02);
                                intentA06.putExtra("groupID", communityMessagingDefaultNotification.A03);
                                Bundle bundleA0G3 = C18N.A0G();
                                bundleA0G3.putCharSequence("msgId", str19);
                                bundleA0G3.putCharSequence("threadKeyString", String.valueOf(threadKey6));
                                bundleA0G3.putBoolean("isCommunity", true);
                                ((GBE) C273418w.A0D(c27276Crp.A02)).A00(context, intentA06, bundleA0G3, c1ye3, communityMessagingDefaultNotification, strValueOf2, null, iHashCode2);
                            } else if (threadKey6 == null) {
                                intentA06 = C27276Crp.A00(communityMessagingDefaultNotification, c27276Crp, AnonymousClass001.A0w());
                                Bundle bundleA0G32 = C18N.A0G();
                                bundleA0G32.putCharSequence("msgId", str19);
                                bundleA0G32.putCharSequence("threadKeyString", String.valueOf(threadKey6));
                                bundleA0G32.putBoolean("isCommunity", true);
                                ((GBE) C273418w.A0D(c27276Crp.A02)).A00(context, intentA06, bundleA0G32, c1ye3, communityMessagingDefaultNotification, strValueOf2, null, iHashCode2);
                            } else {
                                String str26 = communityMessagingDefaultNotification.A06;
                                Locale locale = Locale.US;
                                String strA0u = AbstractC93754aD.A0u(locale, str26);
                                String str27 = EnumC83273tb.A21.stringValue;
                                C24750yX.A0B(str27);
                                String str28 = strA0u.equals(AbstractC93734aB.A1B(locale, str27)) ? "friend_joined_community_chat_notification" : "notification";
                                intentA06 = AbstractC93754aD.A0V(c27276Crp.A03).A06(threadKey6, communityMessagingDefaultNotification.A02, communityMessagingDefaultNotification.A03, str28);
                                intentA06.putExtra("prefer_chat_if_possible", false);
                                C273418w.A0G(c27276Crp.A01);
                                A0T(intentA06, communityMessagingDefaultNotification, str28, mapA0w);
                                intentA06.putExtra("join_behavior", communityMessagingDefaultNotification.A01);
                                A0R(intentA06);
                                intentA06.putExtra("communityID", communityMessagingDefaultNotification.A02);
                                intentA06.putExtra("groupID", communityMessagingDefaultNotification.A03);
                                Bundle bundleA0G322 = C18N.A0G();
                                bundleA0G322.putCharSequence("msgId", str19);
                                bundleA0G322.putCharSequence("threadKeyString", String.valueOf(threadKey6));
                                bundleA0G322.putBoolean("isCommunity", true);
                                ((GBE) C273418w.A0D(c27276Crp.A02)).A00(context, intentA06, bundleA0G322, c1ye3, communityMessagingDefaultNotification, strValueOf2, null, iHashCode2);
                            }
                        }
                        C18P.A18(c1ye);
                    }
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e18) {
                throw e18;
            }
        } catch (Throwable th9) {
            th = th9;
            j = c1ye.A00;
            if (!Systrace.A0F(j)) {
                throw th;
            }
            i3 = 820237276;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:601:0x00a9 A[Catch: Exception -> 0x00ba, all -> 0x00c0, TRY_ENTER, TryCatch #35 {Exception -> 0x00ba, blocks: (B:579:0x0026, B:581:0x002a, B:583:0x0030, B:597:0x006f, B:599:0x008e, B:602:0x00ac, B:603:0x00b0, B:601:0x00a9, B:584:0x0035, B:586:0x003b, B:588:0x003f, B:589:0x0044, B:595:0x0067, B:592:0x004a, B:594:0x0064, B:607:0x00b6, B:608:0x00b9), top: B:1106:0x0026, outer: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:748:0x0454 A[Catch: Exception -> 0x0d68, all -> 0x0d6a, TryCatch #13 {Exception -> 0x0d68, blocks: (B:620:0x00dd, B:654:0x01d9, B:657:0x0209, B:702:0x02e7, B:703:0x02f6, B:704:0x02fa, B:738:0x03cf, B:739:0x03e5, B:740:0x03e9, B:742:0x0425, B:744:0x0431, B:746:0x0439, B:748:0x0454, B:749:0x0469, B:750:0x0483, B:828:0x0668, B:829:0x066c, B:745:0x0436, B:799:0x053e, B:823:0x065c, B:827:0x0664, B:874:0x0726, B:919:0x086e, B:953:0x09ac, B:955:0x09b6, B:957:0x09bc, B:959:0x09c7, B:961:0x09d4, B:964:0x09ec, B:966:0x09f8, B:972:0x0a14, B:974:0x0a2a, B:975:0x0a96, B:1020:0x0b76, B:1053:0x0c4b, B:1054:0x0c60, B:1056:0x0c8c, B:1057:0x0c98, B:1059:0x0cf4, B:1061:0x0d08, B:1062:0x0d2c, B:1064:0x0d43, B:1067:0x0d5d, B:1066:0x0d51), top: B:1094:0x0012, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:750:0x0483 A[Catch: Exception -> 0x0d68, all -> 0x0d6a, TryCatch #13 {Exception -> 0x0d68, blocks: (B:620:0x00dd, B:654:0x01d9, B:657:0x0209, B:702:0x02e7, B:703:0x02f6, B:704:0x02fa, B:738:0x03cf, B:739:0x03e5, B:740:0x03e9, B:742:0x0425, B:744:0x0431, B:746:0x0439, B:748:0x0454, B:749:0x0469, B:750:0x0483, B:828:0x0668, B:829:0x066c, B:745:0x0436, B:799:0x053e, B:823:0x065c, B:827:0x0664, B:874:0x0726, B:919:0x086e, B:953:0x09ac, B:955:0x09b6, B:957:0x09bc, B:959:0x09c7, B:961:0x09d4, B:964:0x09ec, B:966:0x09f8, B:972:0x0a14, B:974:0x0a2a, B:975:0x0a96, B:1020:0x0b76, B:1053:0x0c4b, B:1054:0x0c60, B:1056:0x0c8c, B:1057:0x0c98, B:1059:0x0cf4, B:1061:0x0d08, B:1062:0x0d2c, B:1064:0x0d43, B:1067:0x0d5d, B:1066:0x0d51), top: B:1094:0x0012, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:780:0x050a A[Catch: Exception -> 0x051b, all -> 0x0521, TRY_ENTER, TryCatch #10 {Exception -> 0x051b, blocks: (B:758:0x04a0, B:760:0x04a4, B:762:0x04aa, B:776:0x04e0, B:778:0x04f5, B:781:0x050d, B:782:0x0511, B:780:0x050a, B:763:0x04af, B:765:0x04b5, B:767:0x04b9, B:768:0x04be, B:774:0x04d8, B:771:0x04c4, B:773:0x04d5, B:786:0x0517, B:787:0x051a), top: B:1087:0x04a0, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:809:0x05aa A[Catch: all -> 0x0661, TryCatch #0 {all -> 0x0661, blocks: (B:800:0x0557, B:802:0x0567, B:803:0x057f, B:805:0x058d, B:807:0x059b, B:821:0x0647, B:809:0x05aa, B:811:0x05c1, B:812:0x05cd, B:813:0x05e0, B:815:0x05e6, B:817:0x05f8, B:819:0x060d, B:820:0x0618), top: B:1086:0x0557, inners: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:820:0x0618 A[Catch: all -> 0x0661, TryCatch #0 {all -> 0x0661, blocks: (B:800:0x0557, B:802:0x0567, B:803:0x057f, B:805:0x058d, B:807:0x059b, B:821:0x0647, B:809:0x05aa, B:811:0x05c1, B:812:0x05cd, B:813:0x05e0, B:815:0x05e6, B:817:0x05f8, B:819:0x060d, B:820:0x0618), top: B:1086:0x0557, inners: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:963:0x09eb  */
    /* JADX WARN: Removed duplicated region for block: B:969:0x0a0f  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9, types: [X.1YE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0O(Context context, FbUserSession fbUserSession, C1517978j c1517978j, MessagingNotification messagingNotification, C1YE c1ye, AtomicInteger atomicInteger, int i, int i2) {
        long j;
        int i3;
        C0NH c0nhA06;
        StringBuilder sbA0k;
        String str;
        boolean zA0F;
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        C1YE c1yeA00;
        boolean zBooleanValue;
        Boolean bool2;
        Object obj;
        Boolean boolBZU2;
        GroupCallUpdateNotification groupCallUpdateNotification;
        ThreadKey threadKey;
        boolean zA002;
        Boolean bool3;
        Object obj2;
        Boolean boolBZU3;
        boolean zBooleanValue2;
        Boolean bool4;
        Object obj3;
        Boolean boolBZU4;
        boolean zBooleanValue3;
        Boolean bool5;
        Object obj4;
        Boolean boolBZU5;
        String strA0c;
        boolean zBooleanValue4;
        Boolean bool6;
        Object obj5;
        Boolean boolBZU6;
        ThreadKey threadKey2;
        ParticipantInfo participantInfoA00;
        boolean zA003;
        Boolean bool7;
        Object obj6;
        Boolean boolBZU7;
        boolean zBooleanValue5;
        Boolean bool8;
        Object obj7;
        Boolean boolBZU8;
        boolean zA004;
        Boolean bool9;
        Object obj8;
        Boolean boolBZU9;
        boolean zBooleanValue6;
        Boolean bool10;
        Object obj9;
        Boolean boolBZU10;
        C1YE c1ye2 = i2;
        try {
            try {
                try {
                    if (c1ye2 == 10133) {
                        if (c1517978j.A1n == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.deepsleepmode.notify.handler.MessengerDeepSleepModeNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h2 = c1517978j.A02;
                                    if (c4h2 == null || (boolBZU10 = c4h2.BZU("com.facebook.messaging.deepsleepmode.plugins.notify.DeepsleepmodeNotifyKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        int i5 = AbstractC155417No.A00;
                                        if (i5 != i4 || (bool10 = AbstractC155417No.A01) == null) {
                                            if (AbstractC155417No.A01 == null || i5 != i4) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.deepsleepmode.notify.DeepsleepmodeNotifyKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155417No.A01 = C18P.A0b(C1CO.A08(), 36321048068637764L);
                                                        AbstractC155417No.A00 = i4;
                                                    } finally {
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            zBooleanValue6 = AbstractC155417No.A01.booleanValue();
                                        } else {
                                            zBooleanValue6 = bool10.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue6 = boolBZU10.booleanValue();
                                    }
                                    if (zBooleanValue6) {
                                        Context context2 = c1517978j.A00;
                                        Context contextA0D = C18N.A0D();
                                        Object systemService = contextA0D.getSystemService("power");
                                        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                                        if (((PowerManager) systemService).isIgnoringBatteryOptimizations(contextA0D.getPackageName())) {
                                            obj9 = C1Y5.A03;
                                        } else {
                                            FbUserSession fbUserSession2 = c1517978j.A01;
                                            C24750yX.A0H(context2, 1, fbUserSession2);
                                            MessengerDeepSleepModeNotificationHandlerImplementation messengerDeepSleepModeNotificationHandlerImplementation = new MessengerDeepSleepModeNotificationHandlerImplementation();
                                            messengerDeepSleepModeNotificationHandlerImplementation.A00 = context2;
                                            messengerDeepSleepModeNotificationHandlerImplementation.A01 = fbUserSession2;
                                            messengerDeepSleepModeNotificationHandlerImplementation.A02 = C273318u.A01(context2, 131402);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c1517978j.A0Q = messengerDeepSleepModeNotificationHandlerImplementation;
                                            obj9 = C1Y5.A02;
                                        }
                                        c1517978j.A1n = obj9;
                                        C18P.A17(c1yeA00);
                                    }
                                } catch (Exception e2) {
                                    c1517978j.A1n = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1n != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.deepsleepmode.notify.handler.MessengerDeepSleepModeNotificationHandlerImplementation", "showNotification");
                            MessengerDeepSleepModeNotificationHandlerImplementation messengerDeepSleepModeNotificationHandlerImplementation2 = c1517978j.A0Q;
                            C24750yX.A0G(context, 0);
                            MV4 mv4 = (MV4) C273418w.A0D(messengerDeepSleepModeNotificationHandlerImplementation2.A02);
                            FbUserSession fbUserSession3 = messengerDeepSleepModeNotificationHandlerImplementation2.A01;
                            MessengerDeepSleepModeNotification messengerDeepSleepModeNotification = (MessengerDeepSleepModeNotification) messagingNotification;
                            int iA04 = AbstractC93754aD.A04(fbUserSession3, messengerDeepSleepModeNotification, 0);
                            Intent intentA0C = AbstractC93734aB.A0C();
                            AbstractC93734aB.A1H(intentA0C, "fb-messenger://settings/ignore_battery_optimizations");
                            PendingIntent pendingIntentA02 = A02(intentA0C, mv4.A03, messengerDeepSleepModeNotification, i);
                            PendingIntent pendingIntentA04 = A04(mv4.A03, messengerDeepSleepModeNotification, null, i);
                            C5V0 c5v0A02 = A0D(mv4.A02).A02(context, fbUserSession3, messengerDeepSleepModeNotification, 10133);
                            String str2 = messengerDeepSleepModeNotification.A01;
                            c5v0A02.A0K(str2);
                            c5v0A02.A0J(messengerDeepSleepModeNotification.A00);
                            C1518078k.A04(c5v0A02, mv4.A04);
                            c5v0A02.A0K(str2);
                            ((C1518078k) c5v0A02).A03 = 1;
                            c5v0A02.A07(iA04);
                            c5v0A02.A0M(true);
                            A0X(c5v0A02, mv4.A04);
                            A0H(pendingIntentA04, pendingIntentA02, c5v0A02, mv4.A01);
                            AnonymousClass531.A02(c5v0A02, mv4.A05, messengerDeepSleepModeNotification, null, 10133);
                            messengerDeepSleepModeNotification.A02 = true;
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10135) {
                        if (c1517978j.A1p == null) {
                            C1YE c1yeA002 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA002.A02("messaging.encryptedbackups.onetimecode.generateflow.notification.handler.EbOneTimeCodeNotificationHandler");
                            try {
                                try {
                                    C4H2 c4h22 = c1517978j.A02;
                                    if (c4h22 == null || (boolBZU9 = c4h22.BZU("com.facebook.messaging.encryptedbackups.onetimecode.generateflow.notification.plugins.EncryptedbackupsOnetimecodeGenerateflowNotificationKillSwitch")) == null) {
                                        int i6 = C1Y5.A00;
                                        zA004 = (C7WX.A00 != i6 || (bool9 = C7WX.A01) == null) ? C7WX.A00(c1yeA002, atomicInteger, i6) : bool9.booleanValue();
                                    } else {
                                        zA004 = boolBZU9.booleanValue();
                                    }
                                    if (zA004) {
                                        Context context3 = c1517978j.A00;
                                        FbUserSession fbUserSession4 = c1517978j.A01;
                                        C24750yX.A0H(context3, 1, fbUserSession4);
                                        EbOneTimeCodeNotificationHandler ebOneTimeCodeNotificationHandler = new EbOneTimeCodeNotificationHandler();
                                        ebOneTimeCodeNotificationHandler.A00 = context3;
                                        ebOneTimeCodeNotificationHandler.A01 = fbUserSession4;
                                        ebOneTimeCodeNotificationHandler.A04 = A0B(context3);
                                        ebOneTimeCodeNotificationHandler.A03 = A0A(context3);
                                        ebOneTimeCodeNotificationHandler.A05 = AbstractC93734aB.A0Z();
                                        ebOneTimeCodeNotificationHandler.A02 = AbstractC93734aB.A0d();
                                        ebOneTimeCodeNotificationHandler.A06 = AbstractC93734aB.A0e(context3);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0S = ebOneTimeCodeNotificationHandler;
                                        obj8 = C1Y5.A02;
                                    } else {
                                        obj8 = C1Y5.A03;
                                    }
                                    c1517978j.A1p = obj8;
                                    C18P.A17(c1yeA002);
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1yeA002.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i3 = -1763805368;
                                    C0CT.A00(j, i3);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                c1517978j.A1p = C1Y5.A03;
                                throw e3;
                            }
                        }
                        if (c1517978j.A1p != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.encryptedbackups.onetimecode.generateflow.notification.handler.EbOneTimeCodeNotificationHandler", "showNotification");
                            EbOneTimeCodeNotificationHandler ebOneTimeCodeNotificationHandler2 = c1517978j.A0S;
                            SimpleMessageNotification simpleMessageNotification = (SimpleMessageNotification) A0F(messagingNotification, context);
                            Intent intentA0C2 = AbstractC93734aB.A0C();
                            AbstractC93734aB.A1H(intentA0C2, "fb-messenger-secure://encrypted_backup/one_time_code");
                            PendingIntent pendingIntentA022 = A02(intentA0C2, ebOneTimeCodeNotificationHandler2.A04, simpleMessageNotification, i);
                            PendingIntent pendingIntentA042 = A04(ebOneTimeCodeNotificationHandler2.A04, simpleMessageNotification, null, i);
                            C5V0 c5v0A022 = A0D(ebOneTimeCodeNotificationHandler2.A03).A02(context, ebOneTimeCodeNotificationHandler2.A01, simpleMessageNotification, 10135);
                            String str3 = simpleMessageNotification.A00;
                            if (str3 == null) {
                                str3 = "";
                            }
                            c5v0A022.A0J(str3);
                            A0W(c5v0A022, ebOneTimeCodeNotificationHandler2.A05);
                            A0X(c5v0A022, ebOneTimeCodeNotificationHandler2.A05);
                            A0H(pendingIntentA042, pendingIntentA022, c5v0A022, ebOneTimeCodeNotificationHandler2.A02);
                            AnonymousClass531.A02(c5v0A022, ebOneTimeCodeNotificationHandler2.A06, simpleMessageNotification, null, 10135);
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10139) {
                        if (c1517978j.A1Q == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.accountrecovery.pushtosession.pushtosessionhandler.PushToSessionNotificationHandler");
                            try {
                                try {
                                    C4H2 c4h23 = c1517978j.A02;
                                    if (c4h23 == null || (boolBZU8 = c4h23.BZU("com.facebook.messaging.accountrecovery.plugins.pushtosession.AccountrecoveryPushtosessionKillSwitch")) == null) {
                                        int i7 = C1Y5.A00;
                                        int i8 = C7NI.A00;
                                        if (i8 != i7 || (bool8 = C7NI.A01) == null) {
                                            if (C7NI.A01 == null || i8 != i7) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.accountrecovery.pushtosession.AccountrecoveryPushtosessionKillSwitch");
                                                try {
                                                    try {
                                                        C7NI.A01 = C18P.A0b(C1CO.A08(), 36321773918111901L);
                                                        C7NI.A00 = i7;
                                                        c1yeA00.A01();
                                                    } catch (Exception e4) {
                                                        throw e4;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue5 = C7NI.A01.booleanValue();
                                        } else {
                                            zBooleanValue5 = bool8.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue5 = boolBZU8.booleanValue();
                                    }
                                    if (zBooleanValue5) {
                                        Context context4 = c1517978j.A00;
                                        FbUserSession fbUserSession5 = c1517978j.A01;
                                        C24750yX.A0H(context4, 1, fbUserSession5);
                                        PushToSessionNotificationHandler pushToSessionNotificationHandler = new PushToSessionNotificationHandler();
                                        pushToSessionNotificationHandler.A00 = context4;
                                        pushToSessionNotificationHandler.A01 = fbUserSession5;
                                        pushToSessionNotificationHandler.A04 = A0B(context4);
                                        pushToSessionNotificationHandler.A03 = A0A(context4);
                                        pushToSessionNotificationHandler.A05 = AbstractC93734aB.A0Z();
                                        pushToSessionNotificationHandler.A02 = AbstractC93734aB.A0d();
                                        pushToSessionNotificationHandler.A06 = AbstractC93734aB.A0e(context4);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A03 = pushToSessionNotificationHandler;
                                        obj7 = C1Y5.A02;
                                    } else {
                                        obj7 = C1Y5.A03;
                                    }
                                    c1517978j.A1Q = obj7;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e5) {
                                    c1517978j.A1Q = C1Y5.A03;
                                    throw e5;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1Q != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.accountrecovery.pushtosession.pushtosessionhandler.PushToSessionNotificationHandler", "showNotification");
                            PushToSessionNotificationHandler pushToSessionNotificationHandler2 = c1517978j.A03;
                            PushToSessionNotification pushToSessionNotification = (PushToSessionNotification) A0F(messagingNotification, context);
                            Intent intentA0C3 = AbstractC93734aB.A0C();
                            Uri uriA04 = null;
                            try {
                                uriA04 = C0C4.A04(pushToSessionNotification.A03);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            intentA0C3.setData(uriA04);
                            PendingIntent pendingIntentA023 = A02(intentA0C3, pushToSessionNotificationHandler2.A04, pushToSessionNotification, i);
                            PendingIntent pendingIntentA043 = A04(pushToSessionNotificationHandler2.A04, pushToSessionNotification, null, i);
                            C5V0 c5v0A023 = A0D(pushToSessionNotificationHandler2.A03).A02(context, pushToSessionNotificationHandler2.A01, pushToSessionNotification, 10139);
                            c5v0A023.A0J(pushToSessionNotification.A02);
                            A0W(c5v0A023, pushToSessionNotificationHandler2.A05);
                            A0X(c5v0A023, pushToSessionNotificationHandler2.A05);
                            A0H(pendingIntentA043, pendingIntentA023, c5v0A023, pushToSessionNotificationHandler2.A02);
                            A0Y(c5v0A023, pushToSessionNotificationHandler2.A06, pushToSessionNotification, 10139);
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10034) {
                        if (c1517978j.A1s == null) {
                            C1YE c1yeA003 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA003.A02("messaging.events.reminder.notificationhandler.EventReminderNotificationHandler");
                            try {
                                try {
                                    C4H2 c4h24 = c1517978j.A02;
                                    if (c4h24 == null || (boolBZU7 = c4h24.BZU("com.facebook.messaging.events.plugins.reminder.EventsReminderKillSwitch")) == null) {
                                        int i9 = C1Y5.A00;
                                        zA003 = (AbstractC156667Wa.A00 != i9 || (bool7 = AbstractC156667Wa.A01) == null) ? AbstractC156667Wa.A00(c1yeA003, atomicInteger, i9) : bool7.booleanValue();
                                    } else {
                                        zA003 = boolBZU7.booleanValue();
                                    }
                                    if (zA003) {
                                        Context context5 = c1517978j.A00;
                                        FbUserSession fbUserSession6 = c1517978j.A01;
                                        C24750yX.A0H(context5, 1, fbUserSession6);
                                        EventReminderNotificationHandler eventReminderNotificationHandler = new EventReminderNotificationHandler();
                                        eventReminderNotificationHandler.A00 = context5;
                                        eventReminderNotificationHandler.A01 = fbUserSession6;
                                        eventReminderNotificationHandler.A05 = C273518x.A00(32937);
                                        eventReminderNotificationHandler.A04 = A0B(context5);
                                        eventReminderNotificationHandler.A02 = A0A(context5);
                                        eventReminderNotificationHandler.A03 = C273518x.A00(49731);
                                        eventReminderNotificationHandler.A06 = AbstractC93734aB.A0e(context5);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0V = eventReminderNotificationHandler;
                                        obj6 = C1Y5.A02;
                                    } else {
                                        obj6 = C1Y5.A03;
                                    }
                                    c1517978j.A1s = obj6;
                                    C18P.A17(c1yeA003);
                                } catch (Throwable th4) {
                                    th = th4;
                                    j = c1yeA003.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i3 = -1763805368;
                                    C0CT.A00(j, i3);
                                    throw th;
                                }
                            } catch (Exception e6) {
                                c1517978j.A1s = C1Y5.A03;
                                throw e6;
                            }
                        }
                        if (c1517978j.A1s != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.events.reminder.notificationhandler.EventReminderNotificationHandler", "showNotification");
                            EventReminderNotificationHandler eventReminderNotificationHandler2 = c1517978j.A0V;
                            C24750yX.A0G(context, 0);
                            EventReminderNotification eventReminderNotification = (EventReminderNotification) messagingNotification;
                            Intent intent = new Intent();
                            intent.setAction("android.intent.action.VIEW");
                            String str4 = eventReminderNotification.A05;
                            Uri uriA042 = null;
                            try {
                                uriA042 = C0C4.A04(str4);
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                            }
                            intent.setData(uriA042);
                            A0R(intent);
                            PendingIntent pendingIntentA0A = ((C126775xz) C273418w.A0D(eventReminderNotificationHandler2.A04)).A0A(intent, eventReminderNotification, null, 10034);
                            PendingIntent pendingIntentA044 = A04(eventReminderNotificationHandler2.A04, eventReminderNotification, null, 10034);
                            C100474md c100474mdA0D = A0D(eventReminderNotificationHandler2.A02);
                            FbUserSession fbUserSession7 = eventReminderNotificationHandler2.A01;
                            C5V0 c5v0A024 = c100474mdA0D.A02(context, fbUserSession7, eventReminderNotification, 10034);
                            c5v0A024.A0K(eventReminderNotification.A04);
                            c5v0A024.A0J(eventReminderNotification.A02);
                            c5v0A024.A0B(pendingIntentA044);
                            ((C1518078k) c5v0A024).A03 = 1;
                            c5v0A024.A0M(true);
                            EnumC32494FMm enumC32494FMm = eventReminderNotification.A00;
                            EnumC32494FMm enumC32494FMm2 = EnumC32494FMm.DIRECT_M;
                            if (enumC32494FMm == enumC32494FMm2) {
                                C24750yX.A0B(str4);
                                if (AbstractC93764aE.A1M(str4, "/", 0).length > 1) {
                                    c5v0A024.A0K("M");
                                    c5v0A024.A0A(pendingIntentA0A);
                                }
                                ((C126535xZ) C273418w.A0D(eventReminderNotificationHandler2.A03)).A00(c5v0A024, fbUserSession7, eventReminderNotification.A01, new C4MI(), null);
                                if (eventReminderNotification.A00 != enumC32494FMm2) {
                                    C79113lz c79113lz = new C79113lz();
                                    c79113lz.A0A = new UserKey(EnumC27841Bf.FACEBOOK, "881263441913087");
                                    participantInfoA00 = c79113lz.A00();
                                    threadKey2 = null;
                                } else {
                                    threadKey2 = eventReminderNotification.A01;
                                    if (threadKey2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    participantInfoA00 = null;
                                }
                                C876846i.A02(fbUserSession7, participantInfoA00, threadKey2, null, new GoK(0, c5v0A024, eventReminderNotification, eventReminderNotificationHandler2), (C876846i) C273418w.A0D(eventReminderNotificationHandler2.A05));
                                C18P.A18(c1ye);
                            } else {
                                c5v0A024.A0A(pendingIntentA0A);
                                ((C126535xZ) C273418w.A0D(eventReminderNotificationHandler2.A03)).A00(c5v0A024, fbUserSession7, eventReminderNotification.A01, new C4MI(), null);
                                if (eventReminderNotification.A00 != enumC32494FMm2) {
                                }
                                C876846i.A02(fbUserSession7, participantInfoA00, threadKey2, null, new GoK(0, c5v0A024, eventReminderNotification, eventReminderNotificationHandler2), (C876846i) C273418w.A0D(eventReminderNotificationHandler2.A05));
                                C18P.A18(c1ye);
                            }
                        }
                    }
                    if (c1ye2 == 10074) {
                        if (c1517978j.A2A == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.notify.handler.messagereminder.MessengerMessageReminderHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h25 = c1517978j.A02;
                                    if (c4h25 == null || (boolBZU6 = c4h25.BZU("com.facebook.messaging.notify.plugins.handler.NotifyHandlerKillSwitch")) == null) {
                                        int i10 = C1Y5.A00;
                                        int i11 = C7OJ.A00;
                                        if (i11 != i10 || (bool6 = C7OJ.A01) == null) {
                                            if (C7OJ.A01 == null || i11 != i10) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.notify.handler.NotifyHandlerKillSwitch");
                                                try {
                                                    try {
                                                        C7OJ.A01 = true;
                                                        C7OJ.A00 = i10;
                                                    } finally {
                                                    }
                                                } catch (Exception e7) {
                                                    throw e7;
                                                }
                                            }
                                            zBooleanValue4 = C7OJ.A01.booleanValue();
                                        } else {
                                            zBooleanValue4 = bool6.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue4 = boolBZU6.booleanValue();
                                    }
                                    if (zBooleanValue4) {
                                        Context context6 = c1517978j.A00;
                                        if (C18N.A1V(C1DO.A0A, C1CO.A0B(c1517978j.A01, 1), 36314115991478384L)) {
                                            C24750yX.A0G(context6, 1);
                                            MessengerMessageReminderHandlerImplementation messengerMessageReminderHandlerImplementation = new MessengerMessageReminderHandlerImplementation();
                                            messengerMessageReminderHandlerImplementation.A00 = C273318u.A01(context6, 100522);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c1517978j.A0m = messengerMessageReminderHandlerImplementation;
                                            obj5 = C1Y5.A02;
                                        } else {
                                            obj5 = C1Y5.A03;
                                        }
                                        c1517978j.A2A = obj5;
                                        C18P.A17(c1yeA00);
                                    }
                                } catch (Exception e8) {
                                    c1517978j.A2A = C1Y5.A03;
                                    throw e8;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A2A != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.notify.handler.messagereminder.MessengerMessageReminderHandlerImplementation", "showNotification");
                            MessengerMessageReminderHandlerImplementation messengerMessageReminderHandlerImplementation2 = c1517978j.A0m;
                            AbstractC93754aD.A1L(context, fbUserSession);
                            C34405GPu c34405GPu = (C34405GPu) C273418w.A0D(messengerMessageReminderHandlerImplementation2.A00);
                            MessengerMessageReminderNotification messengerMessageReminderNotification = (MessengerMessageReminderNotification) messagingNotification;
                            C24750yX.A0G(messengerMessageReminderNotification, 1);
                            ReqContext reqContextA04 = C03H.A04("MessageReminderNotificationHandler", 0);
                            try {
                                ThreadKey threadKey3 = messengerMessageReminderNotification.A00;
                                if (!C273418w.A0B(c34405GPu.A04).Ac7(C1DM.A3H, true)) {
                                    C5JT c5jt = (C5JT) C273418w.A0D(c34405GPu.A0C);
                                    String str5 = messengerMessageReminderNotification.A04;
                                    C24750yX.A0G(threadKey3, 0);
                                    C24750yX.A0G(str5, 1);
                                    C5JT.A02(threadKey3, c5jt, "notification_not_shown_setting_off", str5);
                                } else if (!((C78773lK) C273418w.A0D(c34405GPu.A0A)).A05()) {
                                    C273418w.A0G(c34405GPu.A07);
                                    C24750yX.A0G(threadKey3, 1);
                                    if (threadKey3.A15() && C18N.A1X(C1CO.A08(), 36323960056927248L)) {
                                        String strA03 = C24750yX.A03(threadKey3);
                                        if (C18N.A1V(C1DO.A0A, C273418w.A09(c34405GPu.A0F), 36312256271815366L)) {
                                            try {
                                                strA0c = AnonymousClass001.A0c(strA03, (Map) ((C37991kY) C273418w.A0D(c34405GPu.A03)).A0N(new AbstractC64452vz<Map<String, ? extends String>>() { // from class: X.7MF
                                                }, AbstractC93754aD.A0q(C273418w.A0B(c34405GPu.A04), C1DM.A3e)));
                                            } catch (IOException e9) {
                                                C273418w.A06(c34405GPu.A02).softReport("MessageReminderNotificationHandler", "Error deserializing map", e9);
                                            }
                                            if (strA0c != null) {
                                                if (C273418w.A00(c34405GPu.A01) - Long.parseLong(strA0c) < 86400000) {
                                                    C5JT c5jt2 = (C5JT) C273418w.A0D(c34405GPu.A0C);
                                                    String str6 = messengerMessageReminderNotification.A04;
                                                    C24750yX.A0G(str6, 1);
                                                    C5JT.A02(threadKey3, c5jt2, "notification_not_shown_user_reminder_scheduled", str6);
                                                } else {
                                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                    arrayListA0t.add(AbstractC93744aC.A0P(threadKey3.A05));
                                                    arrayListA0t.add(AbstractC93744aC.A0P(threadKey3.A02));
                                                    ((C876846i) C273418w.A0D(c34405GPu.A0B)).A0B(new GoP(context, fbUserSession, messengerMessageReminderNotification, c34405GPu, arrayListA0t, i), arrayListA0t, true);
                                                }
                                            }
                                        }
                                    } else {
                                        C5JT c5jt3 = (C5JT) C273418w.A0D(c34405GPu.A0C);
                                        String str7 = messengerMessageReminderNotification.A04;
                                        C24750yX.A0G(str7, 1);
                                        C5JT.A02(threadKey3, c5jt3, "notification_not_shown_preview_off", str7);
                                    }
                                }
                                if (reqContextA04 != null) {
                                    reqContextA04.close();
                                }
                                C18P.A18(c1ye);
                            } catch (Throwable th6) {
                                try {
                                    throw th6;
                                } catch (Throwable th7) {
                                    C0GM.A00(reqContextA04, th6);
                                    throw th7;
                                }
                            }
                        }
                    }
                    if (c1ye2 == 10035) {
                        if (c1517978j.A2P == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA00.A02("messaging.profilepicture.notificationhandler.failedtoset.FailedToSetProfilePictureNotificationHandler");
                            try {
                                try {
                                    C4H2 c4h26 = c1517978j.A02;
                                    if (c4h26 == null || (boolBZU5 = c4h26.BZU("com.facebook.messaging.profilepicture.plugins.notificationhandler.ProfilepictureNotificationhandlerKillSwitch")) == null) {
                                        int i12 = C1Y5.A00;
                                        int i13 = C7OY.A00;
                                        if (i13 != i12 || (bool5 = C7OY.A01) == null) {
                                            if (C7OY.A01 == null || i13 != i12) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.profilepicture.notificationhandler.ProfilepictureNotificationhandlerKillSwitch");
                                                try {
                                                    try {
                                                        C7OY.A01 = true;
                                                        C7OY.A00 = i12;
                                                        c1yeA00.A01();
                                                    } catch (Exception e10) {
                                                        throw e10;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue3 = C7OY.A01.booleanValue();
                                        } else {
                                            zBooleanValue3 = bool5.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue3 = boolBZU5.booleanValue();
                                    }
                                    if (zBooleanValue3) {
                                        Context context7 = c1517978j.A00;
                                        FbUserSession fbUserSession8 = c1517978j.A01;
                                        C24750yX.A0H(context7, 1, fbUserSession8);
                                        FailedToSetProfilePictureNotificationHandler failedToSetProfilePictureNotificationHandler = new FailedToSetProfilePictureNotificationHandler();
                                        failedToSetProfilePictureNotificationHandler.A00 = context7;
                                        failedToSetProfilePictureNotificationHandler.A01 = fbUserSession8;
                                        failedToSetProfilePictureNotificationHandler.A05 = AbstractC93734aB.A0e(context7);
                                        failedToSetProfilePictureNotificationHandler.A02 = A0A(context7);
                                        failedToSetProfilePictureNotificationHandler.A04 = A0B(context7);
                                        failedToSetProfilePictureNotificationHandler.A03 = C273518x.A00(49731);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A13 = failedToSetProfilePictureNotificationHandler;
                                        obj4 = C1Y5.A02;
                                    } else {
                                        obj4 = C1Y5.A03;
                                    }
                                    c1517978j.A2P = obj4;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e11) {
                                    c1517978j.A2P = C1Y5.A03;
                                    throw e11;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A2P != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.profilepicture.notificationhandler.failedtoset.FailedToSetProfilePictureNotificationHandler", "showNotification");
                            FailedToSetProfilePictureNotificationHandler failedToSetProfilePictureNotificationHandler2 = c1517978j.A13;
                            C24750yX.A0G(context, 0);
                            FailedToSetProfilePictureNotification failedToSetProfilePictureNotification = (FailedToSetProfilePictureNotification) messagingNotification;
                            Intent intentA07 = C18Q.A07(AbstractC10760Rg.A0Z("fb-messenger-secure://", "settings/retryprofilepictureupload"));
                            A0R(intentA07);
                            PendingIntent pendingIntentA03 = A03(intentA07, failedToSetProfilePictureNotificationHandler2.A04, failedToSetProfilePictureNotification, i);
                            PendingIntent pendingIntentA045 = A04(failedToSetProfilePictureNotificationHandler2.A04, failedToSetProfilePictureNotification, null, i);
                            C100474md c100474mdA0D2 = A0D(failedToSetProfilePictureNotificationHandler2.A02);
                            FbUserSession fbUserSession9 = failedToSetProfilePictureNotificationHandler2.A01;
                            C5V0 c5v0A025 = c100474mdA0D2.A02(context, fbUserSession9, failedToSetProfilePictureNotification, i);
                            c5v0A025.A0K(failedToSetProfilePictureNotification.A02);
                            String str8 = failedToSetProfilePictureNotification.A01;
                            c5v0A025.A0J(str8);
                            c5v0A025.A0L(str8);
                            ((C1518078k) c5v0A025).A03 = 1;
                            A0J(pendingIntentA03, pendingIntentA045, c5v0A025, str8);
                            c5v0A025.A0C(pendingIntentA03, failedToSetProfilePictureNotification.A00, 0);
                            ((C126535xZ) C273418w.A0D(failedToSetProfilePictureNotificationHandler2.A03)).A00(c5v0A025, fbUserSession9, null, new C4MI(), null);
                            A0Z(c5v0A025, messagingNotification, C273418w.A0D(failedToSetProfilePictureNotificationHandler2.A05), i);
                            failedToSetProfilePictureNotification.A03 = true;
                            ((MessagingNotification) failedToSetProfilePictureNotification).A00 = true;
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10081) {
                        if (c1517978j.A2O == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.payments.vas.referral.notifhandler.referralexpiration.handler.ReferralExpirationNotifHandler");
                                try {
                                    C4H2 c4h27 = c1517978j.A02;
                                    if (c4h27 == null || (boolBZU4 = c4h27.BZU("com.facebook.messaging.payments.vas.referral.notifhandler.plugins.referralexpiration.ReferralExpirationNotifKillSwitch")) == null) {
                                        int i14 = C1Y5.A00;
                                        int i15 = C7OW.A00;
                                        if (i15 != i14 || (bool4 = C7OW.A01) == null) {
                                            if (C7OW.A01 == null || i15 != i14) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.payments.vas.referral.notifhandler.referralexpiration.ReferralExpirationNotifKillSwitch");
                                                try {
                                                    try {
                                                        C7OW.A01 = C18P.A0b((InterfaceC88924Cq) C273418w.A0D(((C182898j8) AbstractC272018e.A05(68409)).A00), 2342155660625778049L);
                                                        C7OW.A00 = i14;
                                                        c1yeA00.A01();
                                                    } catch (Exception e12) {
                                                        throw e12;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue2 = C7OW.A01.booleanValue();
                                        } else {
                                            zBooleanValue2 = bool4.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU4.booleanValue();
                                    }
                                    if (zBooleanValue2) {
                                        Context context8 = c1517978j.A00;
                                        FbUserSession fbUserSession10 = c1517978j.A01;
                                        C24750yX.A0H(context8, 1, fbUserSession10);
                                        ReferralExpirationNotifHandler referralExpirationNotifHandler = new ReferralExpirationNotifHandler();
                                        referralExpirationNotifHandler.A00 = context8;
                                        referralExpirationNotifHandler.A01 = fbUserSession10;
                                        referralExpirationNotifHandler.A02 = AbstractC93734aB.A0d();
                                        referralExpirationNotifHandler.A06 = A0B(context8);
                                        referralExpirationNotifHandler.A03 = AbstractC93734aB.A0a();
                                        referralExpirationNotifHandler.A04 = A0A(context8);
                                        referralExpirationNotifHandler.A05 = C273518x.A00(49731);
                                        referralExpirationNotifHandler.A07 = AbstractC93734aB.A0e(context8);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A11 = referralExpirationNotifHandler;
                                        obj3 = C1Y5.A02;
                                    } else {
                                        obj3 = C1Y5.A03;
                                    }
                                    c1517978j.A2O = obj3;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e13) {
                                    c1517978j.A2O = C1Y5.A03;
                                    throw e13;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A2O != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.payments.vas.referral.notifhandler.referralexpiration.handler.ReferralExpirationNotifHandler", "showNotification");
                            ReferralExpirationNotifHandler referralExpirationNotifHandler2 = c1517978j.A11;
                            C24750yX.A0G(context, 0);
                            MessengerFbPayReferralExpirationNotification messengerFbPayReferralExpirationNotification = (MessengerFbPayReferralExpirationNotification) messagingNotification;
                            C122035or c122035orA0V = AbstractC93754aD.A0V(referralExpirationNotifHandler2.A03);
                            ThreadKey threadKey4 = messengerFbPayReferralExpirationNotification.A00;
                            Intent intentA05 = c122035orA0V.A05(threadKey4, EnumC28021Bz.A1o);
                            A0R(intentA05);
                            PendingIntent pendingIntentA032 = A03(intentA05, referralExpirationNotifHandler2.A06, messengerFbPayReferralExpirationNotification, i);
                            PendingIntent pendingIntentA046 = A04(referralExpirationNotifHandler2.A06, messengerFbPayReferralExpirationNotification, null, i);
                            C100474md c100474mdA0D3 = A0D(referralExpirationNotifHandler2.A04);
                            FbUserSession fbUserSession11 = referralExpirationNotifHandler2.A01;
                            C1518078k c1518078kA02 = c100474mdA0D3.A02(context, fbUserSession11, messengerFbPayReferralExpirationNotification, i);
                            c1518078kA02.A03 = 1;
                            NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
                            notificationCompat$BigTextStyle.A0A(messengerFbPayReferralExpirationNotification.A01);
                            c1518078kA02.A0I(notificationCompat$BigTextStyle);
                            c1518078kA02.A0A(pendingIntentA032);
                            c1518078kA02.A0B(pendingIntentA046);
                            c1518078kA02.A09(C273418w.A00(referralExpirationNotifHandler2.A02));
                            c1518078kA02.A0g = true;
                            ((C126535xZ) C273418w.A0D(referralExpirationNotifHandler2.A05)).A00(c1518078kA02, fbUserSession11, threadKey4, new C4MI(), null);
                            A0Z(c1518078kA02, messagingNotification, C273418w.A0D(referralExpirationNotifHandler2.A07), i);
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10088) {
                        if (c1517978j.A2X == null) {
                            C1YE c1yeA004 = C1517978j.A00(c1517978j, atomicInteger);
                            c1yeA004.A02("messaging.rtc.groupcall.notify.callupdate.GroupCallUpdateNotificationHandler");
                            try {
                                try {
                                    C4H2 c4h28 = c1517978j.A02;
                                    if (c4h28 == null || (boolBZU3 = c4h28.BZU("com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate.RtcGroupcallNotifyCallupdateKillSwitch")) == null) {
                                        int i16 = C1Y5.A00;
                                        zA002 = (C7X2.A00 != i16 || (bool3 = C7X2.A01) == null) ? C7X2.A00(c1yeA004, atomicInteger, i16) : bool3.booleanValue();
                                    } else {
                                        zA002 = boolBZU3.booleanValue();
                                    }
                                    if (zA002) {
                                        Context context9 = c1517978j.A00;
                                        FbUserSession fbUserSession12 = c1517978j.A01;
                                        C24750yX.A0H(context9, 1, fbUserSession12);
                                        GroupCallUpdateNotificationHandler groupCallUpdateNotificationHandler = new GroupCallUpdateNotificationHandler();
                                        groupCallUpdateNotificationHandler.A00 = context9;
                                        groupCallUpdateNotificationHandler.A01 = fbUserSession12;
                                        groupCallUpdateNotificationHandler.A07 = A0A(context9);
                                        groupCallUpdateNotificationHandler.A04 = AbstractC93734aB.A0d();
                                        groupCallUpdateNotificationHandler.A09 = AbstractC93734aB.A0Z();
                                        groupCallUpdateNotificationHandler.A03 = C273318u.A00(98384);
                                        groupCallUpdateNotificationHandler.A0B = AbstractC93734aB.A0e(context9);
                                        groupCallUpdateNotificationHandler.A06 = AbstractC93734aB.A0a();
                                        groupCallUpdateNotificationHandler.A08 = A0B(context9);
                                        groupCallUpdateNotificationHandler.A0A = C273518x.A00(32937);
                                        groupCallUpdateNotificationHandler.A05 = C273318u.A00(147971);
                                        groupCallUpdateNotificationHandler.A0C = C273318u.A01(context9, 99300);
                                        groupCallUpdateNotificationHandler.A02 = C273518x.A00(16427);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A1B = groupCallUpdateNotificationHandler;
                                        obj2 = C1Y5.A02;
                                    } else {
                                        obj2 = C1Y5.A03;
                                    }
                                    c1517978j.A2X = obj2;
                                    C18P.A17(c1yeA004);
                                } catch (Throwable th10) {
                                    th = th10;
                                    j = c1yeA004.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i3 = -1763805368;
                                    C0CT.A00(j, i3);
                                    throw th;
                                }
                            } catch (Exception e14) {
                                c1517978j.A2X = C1Y5.A03;
                                throw e14;
                            }
                        }
                        if (c1517978j.A2X != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.rtc.groupcall.notify.callupdate.GroupCallUpdateNotificationHandler", "showNotification");
                            GroupCallUpdateNotificationHandler groupCallUpdateNotificationHandler2 = c1517978j.A1B;
                            C24750yX.A0G(context, 0);
                            if ((messagingNotification instanceof GroupCallUpdateNotification) && (threadKey = (groupCallUpdateNotification = (GroupCallUpdateNotification) messagingNotification).A00) != null) {
                                String str9 = groupCallUpdateNotification.A05;
                                if (!XplatRemoteAsset.UNKNOWN.equals(str9)) {
                                    boolean z = true;
                                    if (ECE.A00(528).equals(str9)) {
                                        C273418w.A0G(groupCallUpdateNotificationHandler2.A05);
                                        boolean z2 = C18N.A1X(C1CO.A0B(groupCallUpdateNotificationHandler2.A01, 0), 36316598482578698L);
                                        if (ECE.A00(606).equals(str9)) {
                                            C273418w.A0G(groupCallUpdateNotificationHandler2.A05);
                                            if (!C18N.A1X(C1CO.A0B(groupCallUpdateNotificationHandler2.A01, 0), 36316598482578698L)) {
                                                z = false;
                                            }
                                            if (z2 || z) {
                                                FbUserSession fbUserSession13 = groupCallUpdateNotificationHandler2.A01;
                                                C273418w.A0G(groupCallUpdateNotificationHandler2.A05);
                                                if (C18N.A1X(C1CO.A0B(fbUserSession13, 0), 36316598483365132L)) {
                                                    SettableFuture settableFutureA0f = C18N.A0f();
                                                    C876846i.A02(groupCallUpdateNotificationHandler2.A01, null, threadKey, null, new KDO(settableFutureA0f, 1), (C876846i) C273418w.A0D(groupCallUpdateNotificationHandler2.A0A));
                                                    SettableFuture settableFutureA0f2 = C18N.A0f();
                                                    C5Rw.A01(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), (C5Rw) C273418w.A0D(groupCallUpdateNotificationHandler2.A0C), threadKey, true, false).A02(new C21182ABm(settableFutureA0f2, 1));
                                                    C1E6.A05(settableFutureA0f, settableFutureA0f2).A00(new HFP(context, fbUserSession13, threadKey, groupCallUpdateNotification, groupCallUpdateNotificationHandler2, settableFutureA0f, settableFutureA0f2), AbstractC93754aD.A0z(groupCallUpdateNotificationHandler2.A02));
                                                } else {
                                                    C876846i.A02(fbUserSession13, null, threadKey, null, new GoI(context, fbUserSession13, threadKey, ((C876846i) C273418w.A0D(groupCallUpdateNotificationHandler2.A0A)).A06(fbUserSession13, groupCallUpdateNotification.A00), groupCallUpdateNotification, groupCallUpdateNotificationHandler2), (C876846i) C273418w.A0D(groupCallUpdateNotificationHandler2.A0A));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 == 10230) {
                        if (c1517978j.A1y == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                                c1yeA00.A02("messaging.invites.notify.handler.MessengerContactInviteNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h29 = c1517978j.A02;
                                    if (c4h29 == null || (boolBZU2 = c4h29.BZU("com.facebook.messaging.invites.plugins.notify.InvitesNotifyKillSwitch")) == null) {
                                        int i17 = C1Y5.A00;
                                        int i18 = AbstractC155507Nx.A00;
                                        if (i18 != i17 || (bool2 = AbstractC155507Nx.A01) == null) {
                                            if (AbstractC155507Nx.A01 == null || i18 != i17) {
                                                atomicInteger.getAndIncrement();
                                                c1yeA00.A03("messaging.invites.notify.InvitesNotifyKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155507Nx.A01 = true;
                                                        AbstractC155507Nx.A00 = i17;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e15) {
                                                    throw e15;
                                                }
                                            }
                                            zBooleanValue = AbstractC155507Nx.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool2.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU2.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        Context context10 = c1517978j.A00;
                                        FbUserSession fbUserSession14 = c1517978j.A01;
                                        C24750yX.A0H(context10, 1, fbUserSession14);
                                        MessengerContactInviteNotificationHandlerImplementation messengerContactInviteNotificationHandlerImplementation = new MessengerContactInviteNotificationHandlerImplementation();
                                        messengerContactInviteNotificationHandlerImplementation.A00 = context10;
                                        messengerContactInviteNotificationHandlerImplementation.A01 = fbUserSession14;
                                        messengerContactInviteNotificationHandlerImplementation.A02 = A0A(context10);
                                        messengerContactInviteNotificationHandlerImplementation.A04 = AbstractC93734aB.A0Z();
                                        messengerContactInviteNotificationHandlerImplementation.A05 = AbstractC93734aB.A0e(context10);
                                        messengerContactInviteNotificationHandlerImplementation.A03 = A0B(context10);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0b = messengerContactInviteNotificationHandlerImplementation;
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    c1517978j.A1y = obj;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e16) {
                                    c1517978j.A1y = C1Y5.A03;
                                    throw e16;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1y != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.invites.notify.handler.MessengerContactInviteNotificationHandlerImplementation", "showNotification");
                            MessengerContactInviteNotificationHandlerImplementation messengerContactInviteNotificationHandlerImplementation2 = c1517978j.A0b;
                            C24750yX.A0G(context, 0);
                            MessengerContactInviteNotification messengerContactInviteNotification = (MessengerContactInviteNotification) messagingNotification;
                            String str10 = messengerContactInviteNotification.A03;
                            String str11 = messengerContactInviteNotification.A02;
                            String str12 = messengerContactInviteNotification.A04;
                            String str13 = messengerContactInviteNotification.A05;
                            CJZ cjz = CJZ.A02;
                            Intent intentA0E = C18N.A0E(context, InviteFriendSettingActivity.class);
                            intentA0E.putExtra(AbstractC22351AkC.A00(26), cjz);
                            A0R(intentA0E);
                            intentA0E.putExtra("notif_seen_id", str10);
                            intentA0E.putExtra("notif_push_id", str11);
                            intentA0E.putExtra("notif_type", str12);
                            intentA0E.putExtra("push_infra_notif_id", str13);
                            PendingIntent pendingIntentA024 = A02(intentA0E, messengerContactInviteNotificationHandlerImplementation2.A03, messagingNotification, i);
                            C5V0 c5v0A026 = A0D(messengerContactInviteNotificationHandlerImplementation2.A02).A02(context, messengerContactInviteNotificationHandlerImplementation2.A01, messagingNotification, 10230);
                            C1518078k.A04(c5v0A026, messengerContactInviteNotificationHandlerImplementation2.A04);
                            c5v0A026.A0J(messengerContactInviteNotification.A01);
                            c5v0A026.A0K(messengerContactInviteNotification.A06);
                            ((C1518078k) c5v0A026).A03 = 1;
                            c5v0A026.A0M(true);
                            c5v0A026.A0A(pendingIntentA024);
                            A0Y(c5v0A026, messengerContactInviteNotificationHandlerImplementation2.A05, messagingNotification, i);
                            C18P.A18(c1ye);
                        }
                    }
                    if (c1ye2 != 10089) {
                        A0P(context, fbUserSession, c1517978j, messagingNotification, c1ye, atomicInteger, i, c1ye2);
                        return;
                    }
                    if (c1517978j.A26 == null) {
                        C1YE c1yeA005 = C1517978j.A00(c1517978j, atomicInteger);
                        c1yeA005.A02("messaging.nativepagereply.aggregatedreminder.handler.PageMessageAggregatedReminderNotificationHandlerImplementation");
                        try {
                            try {
                                C4H2 c4h210 = c1517978j.A02;
                                if (c4h210 == null || (boolBZU = c4h210.BZU("com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.NativepagereplyAggregatedreminderKillSwitch")) == null) {
                                    int i19 = C1Y5.A00;
                                    zA00 = (AnonymousClass232.A00 != i19 || (bool = AnonymousClass232.A01) == null) ? AnonymousClass232.A00(c1yeA005, atomicInteger, i19) : bool.booleanValue();
                                } else {
                                    zA00 = boolBZU.booleanValue();
                                }
                                c1517978j.A26 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                C18P.A17(c1yeA005);
                            } catch (Exception e17) {
                                c1517978j.A26 = C1Y5.A03;
                                throw e17;
                            }
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            i3 = -1763805368;
                            C0CT.A00(j, i3);
                            throw th;
                        }
                    }
                    if (c1517978j.A26 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.aggregatedreminder.handler.PageMessageAggregatedReminderNotificationHandlerImplementation", "showNotification");
                        AbstractC93754aD.A1L(context, fbUserSession);
                        C57212Siu c57212Siu = (C57212Siu) AbstractC272018e.A07(context, 163889);
                        PageMessageAggregatedReminderNotification pageMessageAggregatedReminderNotification = (PageMessageAggregatedReminderNotification) messagingNotification;
                        C24750yX.A0G(pageMessageAggregatedReminderNotification, 2);
                        try {
                            int iA00 = ((C78773lK) C273418w.A0D(c57212Siu.A07)).A00();
                            String str14 = pageMessageAggregatedReminderNotification.A02;
                            C273418w.A0G(c57212Siu.A04);
                            Intent intentA072 = C18Q.A07("fb-messenger://threads");
                            intentA072.putExtra("show_inbox_with_filter", EnumC28201Db.A0P);
                            if (((C126775xz) C273418w.A0D(c57212Siu.A06)) == null) {
                                C273418w.A06(c57212Siu.A02).DBI("PageMassageAggregatedReminderNotificationHandler", "messagingNotificationLogIntentCreator is null");
                            }
                            PendingIntent pendingIntentA0B = ((C126775xz) C273418w.A0D(c57212Siu.A06)).A0B(intentA072, pageMessageAggregatedReminderNotification, str14, i);
                            PendingIntent pendingIntentA047 = A04(c57212Siu.A06, pageMessageAggregatedReminderNotification, str14, i);
                            C5V0 c5v0A027 = A0D(c57212Siu.A05).A02(context, fbUserSession, pageMessageAggregatedReminderNotification, i);
                            c5v0A027.A0K(pageMessageAggregatedReminderNotification.A05);
                            c5v0A027.A0J(pageMessageAggregatedReminderNotification.A04);
                            c5v0A027.A0R = ECE.A00(201);
                            ((C1518078k) c5v0A027).A01 = iA00;
                            c5v0A027.A09(C273418w.A00(c57212Siu.A01));
                            c5v0A027.A0g = true;
                            ((C1518078k) c5v0A027).A03 = 2;
                            c5v0A027.A0A(pendingIntentA0B);
                            c5v0A027.A0B(pendingIntentA047);
                            c5v0A027.A0M(true);
                            AnonymousClass531.A02(c5v0A027, c57212Siu.A08, pageMessageAggregatedReminderNotification, str14, i);
                            C30192ECj c30192ECj = (C30192ECj) C273418w.A0D(c57212Siu.A09);
                            C24750yX.A0G(str14, 1);
                            Long lA0g = AbstractC18180ln.A0g(str14);
                            if (lA0g != null) {
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1657));
                                if (c62112rgA0A.isSampled()) {
                                    C62112rg.A06(c62112rgA0A, "business_inbox_message_reminder");
                                    C7DD c7dd = new C7DD();
                                    c7dd.A07("reminder_notification_content_variant", C30192ECj.A00(c30192ECj));
                                    c62112rgA0A.A7h(c7dd, "event_data");
                                    c62112rgA0A.A6X("page_id", lA0g);
                                    c62112rgA0A.Beo();
                                }
                            }
                            C28051Cd c28051Cd = AggregatedReminderNotifQuickPromotionBanner.A05;
                            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c57212Siu.A03);
                            C24750yX.A0G(fbSharedPreferencesA0B, 0);
                            C18N.A1I(fbSharedPreferencesA0B.edit(), AggregatedReminderNotifQuickPromotionBanner.A05, true);
                        } catch (NullPointerException e18) {
                            e = e18;
                            c0nhA06 = C273418w.A06(c57212Siu.A02);
                            sbA0k = AnonymousClass001.A0k();
                            str = "Fail to show notification due to null pointer: ";
                            c0nhA06.DBI("PageMassageAggregatedReminderNotificationHandler", AnonymousClass001.A0Z(e, str, sbA0k));
                            C18P.A18(c1ye);
                        } catch (Exception e19) {
                            e = e19;
                            c0nhA06 = C273418w.A06(c57212Siu.A02);
                            sbA0k = AnonymousClass001.A0k();
                            str = "Fail to show notification ";
                            c0nhA06.DBI("PageMassageAggregatedReminderNotificationHandler", AnonymousClass001.A0Z(e, str, sbA0k));
                            C18P.A18(c1ye);
                        }
                        C18P.A18(c1ye);
                    }
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e20) {
                throw e20;
            }
        } catch (Throwable th12) {
            th = th12;
            j = c1ye.A00;
            if (!Systrace.A0F(j)) {
                throw th;
            }
            i3 = 820237276;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x040e A[Catch: Exception -> 0x1324, all -> 0x1326, TryCatch #41 {Exception -> 0x1324, blocks: (B:940:0x00b7, B:942:0x00d8, B:943:0x016e, B:977:0x020b, B:978:0x0222, B:979:0x0226, B:1013:0x02dc, B:1014:0x02f3, B:1015:0x02f7, B:1049:0x03c5, B:1051:0x03e2, B:1061:0x03fb, B:1062:0x03ff, B:1064:0x040e, B:1065:0x0410, B:1067:0x0416, B:1068:0x0420, B:1070:0x0424, B:1071:0x0431, B:1072:0x0446, B:1059:0x03f1, B:1060:0x03f6, B:1117:0x04e3, B:1118:0x050e, B:1119:0x0512, B:1121:0x052d, B:1122:0x0531, B:1156:0x05fb, B:1158:0x061d, B:1159:0x0640, B:1160:0x0666, B:1205:0x0738, B:1239:0x0809, B:1273:0x08c1, B:1307:0x0979, B:1341:0x0a31, B:1375:0x0ae9, B:1420:0x0bde, B:1421:0x0bf0, B:1422:0x0bf4, B:1424:0x0c26, B:1426:0x0c35, B:1428:0x0c3f, B:1429:0x0c57, B:1434:0x0c6b, B:1433:0x0c65, B:1435:0x0c80, B:1480:0x0d55, B:1482:0x0d80, B:1484:0x0d9a, B:1485:0x0daf, B:1486:0x0db3, B:1492:0x0df6, B:1494:0x0e49, B:1489:0x0de7, B:1528:0x0eee, B:1562:0x0fe9, B:1564:0x1043, B:1566:0x1051, B:1568:0x1056, B:1570:0x1060, B:1569:0x1059, B:1565:0x1046, B:1604:0x1104, B:1605:0x1112, B:1639:0x118e, B:1642:0x11f4, B:1676:0x1293, B:1678:0x12e5, B:1681:0x1301), top: B:1709:0x0016, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:1067:0x0416 A[Catch: Exception -> 0x1324, all -> 0x1326, TryCatch #41 {Exception -> 0x1324, blocks: (B:940:0x00b7, B:942:0x00d8, B:943:0x016e, B:977:0x020b, B:978:0x0222, B:979:0x0226, B:1013:0x02dc, B:1014:0x02f3, B:1015:0x02f7, B:1049:0x03c5, B:1051:0x03e2, B:1061:0x03fb, B:1062:0x03ff, B:1064:0x040e, B:1065:0x0410, B:1067:0x0416, B:1068:0x0420, B:1070:0x0424, B:1071:0x0431, B:1072:0x0446, B:1059:0x03f1, B:1060:0x03f6, B:1117:0x04e3, B:1118:0x050e, B:1119:0x0512, B:1121:0x052d, B:1122:0x0531, B:1156:0x05fb, B:1158:0x061d, B:1159:0x0640, B:1160:0x0666, B:1205:0x0738, B:1239:0x0809, B:1273:0x08c1, B:1307:0x0979, B:1341:0x0a31, B:1375:0x0ae9, B:1420:0x0bde, B:1421:0x0bf0, B:1422:0x0bf4, B:1424:0x0c26, B:1426:0x0c35, B:1428:0x0c3f, B:1429:0x0c57, B:1434:0x0c6b, B:1433:0x0c65, B:1435:0x0c80, B:1480:0x0d55, B:1482:0x0d80, B:1484:0x0d9a, B:1485:0x0daf, B:1486:0x0db3, B:1492:0x0df6, B:1494:0x0e49, B:1489:0x0de7, B:1528:0x0eee, B:1562:0x0fe9, B:1564:0x1043, B:1566:0x1051, B:1568:0x1056, B:1570:0x1060, B:1569:0x1059, B:1565:0x1046, B:1604:0x1104, B:1605:0x1112, B:1639:0x118e, B:1642:0x11f4, B:1676:0x1293, B:1678:0x12e5, B:1681:0x1301), top: B:1709:0x0016, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:1070:0x0424 A[Catch: Exception -> 0x1324, all -> 0x1326, TryCatch #41 {Exception -> 0x1324, blocks: (B:940:0x00b7, B:942:0x00d8, B:943:0x016e, B:977:0x020b, B:978:0x0222, B:979:0x0226, B:1013:0x02dc, B:1014:0x02f3, B:1015:0x02f7, B:1049:0x03c5, B:1051:0x03e2, B:1061:0x03fb, B:1062:0x03ff, B:1064:0x040e, B:1065:0x0410, B:1067:0x0416, B:1068:0x0420, B:1070:0x0424, B:1071:0x0431, B:1072:0x0446, B:1059:0x03f1, B:1060:0x03f6, B:1117:0x04e3, B:1118:0x050e, B:1119:0x0512, B:1121:0x052d, B:1122:0x0531, B:1156:0x05fb, B:1158:0x061d, B:1159:0x0640, B:1160:0x0666, B:1205:0x0738, B:1239:0x0809, B:1273:0x08c1, B:1307:0x0979, B:1341:0x0a31, B:1375:0x0ae9, B:1420:0x0bde, B:1421:0x0bf0, B:1422:0x0bf4, B:1424:0x0c26, B:1426:0x0c35, B:1428:0x0c3f, B:1429:0x0c57, B:1434:0x0c6b, B:1433:0x0c65, B:1435:0x0c80, B:1480:0x0d55, B:1482:0x0d80, B:1484:0x0d9a, B:1485:0x0daf, B:1486:0x0db3, B:1492:0x0df6, B:1494:0x0e49, B:1489:0x0de7, B:1528:0x0eee, B:1562:0x0fe9, B:1564:0x1043, B:1566:0x1051, B:1568:0x1056, B:1570:0x1060, B:1569:0x1059, B:1565:0x1046, B:1604:0x1104, B:1605:0x1112, B:1639:0x118e, B:1642:0x11f4, B:1676:0x1293, B:1678:0x12e5, B:1681:0x1301), top: B:1709:0x0016, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x0446 A[Catch: Exception -> 0x1324, all -> 0x1326, TryCatch #41 {Exception -> 0x1324, blocks: (B:940:0x00b7, B:942:0x00d8, B:943:0x016e, B:977:0x020b, B:978:0x0222, B:979:0x0226, B:1013:0x02dc, B:1014:0x02f3, B:1015:0x02f7, B:1049:0x03c5, B:1051:0x03e2, B:1061:0x03fb, B:1062:0x03ff, B:1064:0x040e, B:1065:0x0410, B:1067:0x0416, B:1068:0x0420, B:1070:0x0424, B:1071:0x0431, B:1072:0x0446, B:1059:0x03f1, B:1060:0x03f6, B:1117:0x04e3, B:1118:0x050e, B:1119:0x0512, B:1121:0x052d, B:1122:0x0531, B:1156:0x05fb, B:1158:0x061d, B:1159:0x0640, B:1160:0x0666, B:1205:0x0738, B:1239:0x0809, B:1273:0x08c1, B:1307:0x0979, B:1341:0x0a31, B:1375:0x0ae9, B:1420:0x0bde, B:1421:0x0bf0, B:1422:0x0bf4, B:1424:0x0c26, B:1426:0x0c35, B:1428:0x0c3f, B:1429:0x0c57, B:1434:0x0c6b, B:1433:0x0c65, B:1435:0x0c80, B:1480:0x0d55, B:1482:0x0d80, B:1484:0x0d9a, B:1485:0x0daf, B:1486:0x0db3, B:1492:0x0df6, B:1494:0x0e49, B:1489:0x0de7, B:1528:0x0eee, B:1562:0x0fe9, B:1564:0x1043, B:1566:0x1051, B:1568:0x1056, B:1570:0x1060, B:1569:0x1059, B:1565:0x1046, B:1604:0x1104, B:1605:0x1112, B:1639:0x118e, B:1642:0x11f4, B:1676:0x1293, B:1678:0x12e5, B:1681:0x1301), top: B:1709:0x0016, outer: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0P(Context context, FbUserSession fbUserSession, C1517978j c1517978j, MessagingNotification messagingNotification, C1YE c1ye, AtomicInteger atomicInteger, int i, int i2) {
        long j;
        int i3;
        boolean zA0F;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        boolean zA002;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean zA003;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        boolean zA004;
        Boolean bool4;
        Object obj4;
        Boolean boolBZU4;
        boolean zA005;
        Boolean bool5;
        Object obj5;
        Boolean boolBZU5;
        int i4;
        C1YE c1yeA00;
        boolean zBooleanValue;
        Boolean bool6;
        Object obj6;
        Boolean boolBZU6;
        boolean zBooleanValue2;
        Boolean bool7;
        Object obj7;
        Boolean boolBZU7;
        boolean zA006;
        Boolean bool8;
        Object obj8;
        Boolean boolBZU8;
        boolean zA007;
        Boolean bool9;
        Object obj9;
        Boolean boolBZU9;
        boolean zA008;
        Boolean bool10;
        Object obj10;
        Boolean boolBZU10;
        boolean zA009;
        Boolean bool11;
        Object obj11;
        Boolean boolBZU11;
        boolean zA0010;
        Boolean bool12;
        Object obj12;
        Boolean boolBZU12;
        boolean zBooleanValue3;
        Boolean bool13;
        Object obj13;
        Boolean boolBZU13;
        Intent intentA05;
        boolean zA0011;
        Boolean bool14;
        Object obj14;
        Boolean boolBZU14;
        boolean zBooleanValue4;
        Boolean bool15;
        Object obj15;
        Boolean boolBZU15;
        Integer num;
        boolean zA0012;
        Boolean bool16;
        Object obj16;
        Boolean boolBZU16;
        boolean zA0013;
        Boolean bool17;
        Object obj17;
        Boolean boolBZU17;
        boolean zA0014;
        Boolean bool18;
        Object obj18;
        Boolean boolBZU18;
        boolean zBooleanValue5;
        Boolean bool19;
        Object obj19;
        Boolean boolBZU19;
        int iIntValue = i;
        C1YE c1ye2 = i2;
        try {
            try {
                try {
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A00();
            }
        } catch (Throwable th) {
            th = th;
            j = c1ye.A00;
            if (!Systrace.A0F(j)) {
                throw th;
            }
            i3 = 820237276;
        }
        if (c1ye2 == 10102) {
            if (c1517978j.A1h == null) {
                try {
                    c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                    c1yeA00.A02("messaging.communitymessaging.notify.communityleveldirectinvite.handler.CommunityLevelDirectInviteNotificationHandlerImplementation");
                    try {
                        C4H2 c4h2 = c1517978j.A02;
                        if (c4h2 == null || (boolBZU19 = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communityleveldirectinvite.CommunitymessagingNotifyCommunityleveldirectinviteKillSwitch")) == null) {
                            int i5 = C1Y5.A00;
                            int i6 = AbstractC155297Nc.A00;
                            if (i6 != i5 || (bool19 = AbstractC155297Nc.A01) == null) {
                                if (AbstractC155297Nc.A01 == null || i6 != i5) {
                                    atomicInteger.getAndIncrement();
                                    c1yeA00.A03("messaging.communitymessaging.notify.communityleveldirectinvite.CommunitymessagingNotifyCommunityleveldirectinviteKillSwitch");
                                    try {
                                        try {
                                            AbstractC155297Nc.A01 = true;
                                            AbstractC155297Nc.A00 = i5;
                                        } finally {
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                }
                                zBooleanValue5 = AbstractC155297Nc.A01.booleanValue();
                            } else {
                                zBooleanValue5 = bool19.booleanValue();
                            }
                        } else {
                            zBooleanValue5 = boolBZU19.booleanValue();
                        }
                        if (zBooleanValue5) {
                            Context context2 = c1517978j.A00;
                            C24750yX.A0G(context2, 1);
                            CommunityLevelDirectInviteNotificationHandlerImplementation communityLevelDirectInviteNotificationHandlerImplementation = new CommunityLevelDirectInviteNotificationHandlerImplementation();
                            communityLevelDirectInviteNotificationHandlerImplementation.A00 = context2;
                            communityLevelDirectInviteNotificationHandlerImplementation.A01 = C273518x.A00(82868);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A0K = communityLevelDirectInviteNotificationHandlerImplementation;
                            obj19 = C1Y5.A02;
                        } else {
                            obj19 = C1Y5.A03;
                        }
                        c1517978j.A1h = obj19;
                        C18P.A17(c1yeA00);
                    } catch (Exception e3) {
                        c1517978j.A1h = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A1h != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.notify.communityleveldirectinvite.handler.CommunityLevelDirectInviteNotificationHandlerImplementation", "showNotification");
                CommunityLevelDirectInviteNotificationHandlerImplementation communityLevelDirectInviteNotificationHandlerImplementation2 = c1517978j.A0K;
                AbstractC93754aD.A1L(context, fbUserSession);
                D37 d37 = (D37) C273418w.A0D(communityLevelDirectInviteNotificationHandlerImplementation2.A01);
                MessengerCommunityLevelDirectInviteNotification messengerCommunityLevelDirectInviteNotification = (MessengerCommunityLevelDirectInviteNotification) messagingNotification;
                C24750yX.A0G(messengerCommunityLevelDirectInviteNotification, 1);
                String str = messengerCommunityLevelDirectInviteNotification.A00;
                Intent intentA00 = D37.A00(messengerCommunityLevelDirectInviteNotification, null, d37);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (!messengerCommunityLevelDirectInviteNotification.A03) {
                    CNX cnx = CNX.NOTIFICATION_LONG_PRESS;
                    Intent intentA002 = D37.A00(messengerCommunityLevelDirectInviteNotification, C5JX.A01(cnx, messengerCommunityLevelDirectInviteNotification, "invite_accepted", "direct_invite_join_button", null), d37);
                    Intent intentA08 = AnonymousClass001.A08("com.facebook.messaging.communitymessaging.receivers.action.NOTIFICATION_CHANNEL_COMMUNITY_LEVEL_DIRECT_INVITE_DECLINED");
                    intentA08.setPackage(context.getPackageName());
                    A0R(intentA08);
                    intentA08.putExtra("communityID", str);
                    intentA08.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "DIRECT_INVITE_NOTIFICATION");
                    Intent intentPutExtra = intentA08.putExtra("notificationCtaLogger", C5JX.A01(cnx, messengerCommunityLevelDirectInviteNotification, "invite_declined", "direct_invite_decline_button", null));
                    C24750yX.A0C(intentPutExtra);
                    String string = context.getString(2132020325);
                    C0M4 c0m4 = d37.A02.A00;
                    arrayListA0t.add(new C125725vt(((C126775xz) c0m4.get()).A09(intentA002, messengerCommunityLevelDirectInviteNotification, null, str, null, iIntValue), string, 0).A01());
                    arrayListA0t.add(new C125725vt(((C126775xz) c0m4.get()).A07(intentPutExtra, messengerCommunityLevelDirectInviteNotification, C0RG.A01, str, iIntValue), context.getString(2132020322), 0).A01());
                }
                ((GBE) C273418w.A0D(d37.A00)).A00(context, intentA00, null, fbUserSession, messengerCommunityLevelDirectInviteNotification, str, arrayListA0t, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10107) {
            if (c1517978j.A2S == null) {
                C1YE c1yeA002 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA002.A02("messaging.publicchats.notify.directinvite.DirectInviteNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h22 = c1517978j.A02;
                        if (c4h22 == null || (boolBZU18 = c4h22.BZU("com.facebook.messaging.publicchats.plugins.notify.PublicchatsNotifyKillSwitch")) == null) {
                            int i7 = C1Y5.A00;
                            zA0014 = (AbstractC156887Wx.A00 != i7 || (bool18 = AbstractC156887Wx.A01) == null) ? AbstractC156887Wx.A00(c1yeA002, atomicInteger, i7) : bool18.booleanValue();
                        } else {
                            zA0014 = boolBZU18.booleanValue();
                        }
                        if (zA0014) {
                            Context context3 = c1517978j.A00;
                            FbUserSession fbUserSession2 = c1517978j.A01;
                            C24750yX.A0H(context3, 1, fbUserSession2);
                            DirectInviteNotificationHandlerImplementation directInviteNotificationHandlerImplementation = new DirectInviteNotificationHandlerImplementation();
                            directInviteNotificationHandlerImplementation.A00 = context3;
                            directInviteNotificationHandlerImplementation.A01 = fbUserSession2;
                            directInviteNotificationHandlerImplementation.A02 = C273318u.A01(context3, 100505);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A16 = directInviteNotificationHandlerImplementation;
                            obj18 = C1Y5.A02;
                        } else {
                            obj18 = C1Y5.A03;
                        }
                        c1517978j.A2S = obj18;
                        C18P.A17(c1yeA002);
                    } catch (Throwable th3) {
                        th = th3;
                        j = c1yeA002.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i3 = -1763805368;
                        C0CT.A00(j, i3);
                        throw th;
                    }
                } catch (Exception e4) {
                    c1517978j.A2S = C1Y5.A03;
                    throw e4;
                }
            }
            if (c1517978j.A2S != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.publicchats.notify.directinvite.DirectInviteNotificationHandlerImplementation", "showNotification");
                DirectInviteNotificationHandlerImplementation directInviteNotificationHandlerImplementation2 = c1517978j.A16;
                C24750yX.A0G(context, 0);
                MessengerChannelsDirectInviteNotification messengerChannelsDirectInviteNotification = (MessengerChannelsDirectInviteNotification) messagingNotification;
                String str2 = messengerChannelsDirectInviteNotification.A01;
                messengerChannelsDirectInviteNotification.A04(C18O.A0x("thread_key", str2));
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(messengerChannelsDirectInviteNotification.A02);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                Intent intentPutExtra2 = AbstractC93734aB.A0D(uriA04).putExtra("thread_key", str2).putExtra(AbstractC76793hO.A00(74), true);
                C24750yX.A0C(intentPutExtra2);
                ((C32945Ffi) C273418w.A0D(directInviteNotificationHandlerImplementation2.A02)).A00(context, intentPutExtra2, directInviteNotificationHandlerImplementation2.A01, messengerChannelsDirectInviteNotification, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10108) {
            if (c1517978j.A2Q == null) {
                C1YE c1yeA003 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA003.A02("messaging.publicchats.newchannel.notificationhandler.NewChannelNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h23 = c1517978j.A02;
                        if (c4h23 == null || (boolBZU17 = c4h23.BZU("com.facebook.messaging.publicchats.plugins.newchannel.PublicchatsNewchannelKillSwitch")) == null) {
                            int i8 = C1Y5.A00;
                            zA0013 = (AbstractC58311T8y.A00 != i8 || (bool17 = AbstractC58311T8y.A01) == null) ? AbstractC58311T8y.A00(c1yeA003, atomicInteger, i8) : bool17.booleanValue();
                        } else {
                            zA0013 = boolBZU17.booleanValue();
                        }
                        if (zA0013) {
                            Context context4 = c1517978j.A00;
                            FbUserSession fbUserSession3 = c1517978j.A01;
                            C24750yX.A0H(context4, 1, fbUserSession3);
                            NewChannelNotificationHandlerImplementation newChannelNotificationHandlerImplementation = new NewChannelNotificationHandlerImplementation();
                            newChannelNotificationHandlerImplementation.A00 = context4;
                            newChannelNotificationHandlerImplementation.A01 = fbUserSession3;
                            newChannelNotificationHandlerImplementation.A03 = C273318u.A01(context4, 100505);
                            newChannelNotificationHandlerImplementation.A02 = C273518x.A00(68618);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A14 = newChannelNotificationHandlerImplementation;
                            obj17 = C1Y5.A02;
                        } else {
                            obj17 = C1Y5.A03;
                        }
                        c1517978j.A2Q = obj17;
                        C18P.A17(c1yeA003);
                    } catch (Exception e5) {
                        c1517978j.A2Q = C1Y5.A03;
                        throw e5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j = c1yeA003.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A2Q != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.publicchats.newchannel.notificationhandler.NewChannelNotificationHandlerImplementation", "showNotification");
                NewChannelNotificationHandlerImplementation newChannelNotificationHandlerImplementation2 = c1517978j.A14;
                C24750yX.A0G(context, 0);
                MessengerChannelsNewChannelNotification messengerChannelsNewChannelNotification = (MessengerChannelsNewChannelNotification) messagingNotification;
                String str3 = messengerChannelsNewChannelNotification.A01;
                messengerChannelsNewChannelNotification.A04(C18O.A0x("thread_key", str3));
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(messengerChannelsNewChannelNotification.A03);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                Intent intentPutExtra3 = AbstractC93734aB.A0D(uriA042).putExtra("thread_key", str3).putExtra(AbstractC76793hO.A00(36), true).putExtra("jewel_dedup_id", messengerChannelsNewChannelNotification.A02);
                C24750yX.A0C(intentPutExtra3);
                ((MobileConfigUnsafeContext) C273418w.A08(newChannelNotificationHandlerImplementation2.A02)).AcD(C1DO.A09, 36318990786575175L);
                ((C32945Ffi) C273418w.A0D(newChannelNotificationHandlerImplementation2.A03)).A00(context, intentPutExtra3, newChannelNotificationHandlerImplementation2.A01, messengerChannelsNewChannelNotification, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10110) {
            if (c1517978j.A2R == null) {
                C1YE c1yeA004 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA004.A02("messaging.publicchats.notify.channeldefault.ChannelDefaultNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h24 = c1517978j.A02;
                        if (c4h24 == null || (boolBZU16 = c4h24.BZU("com.facebook.messaging.publicchats.plugins.notify.PublicchatsNotifyKillSwitch")) == null) {
                            int i9 = C1Y5.A00;
                            zA0012 = (AbstractC156887Wx.A00 != i9 || (bool16 = AbstractC156887Wx.A01) == null) ? AbstractC156887Wx.A00(c1yeA004, atomicInteger, i9) : bool16.booleanValue();
                        } else {
                            zA0012 = boolBZU16.booleanValue();
                        }
                        if (zA0012) {
                            Context context5 = c1517978j.A00;
                            FbUserSession fbUserSession4 = c1517978j.A01;
                            C24750yX.A0H(context5, 1, fbUserSession4);
                            ChannelDefaultNotificationHandlerImplementation channelDefaultNotificationHandlerImplementation = new ChannelDefaultNotificationHandlerImplementation();
                            channelDefaultNotificationHandlerImplementation.A00 = context5;
                            channelDefaultNotificationHandlerImplementation.A01 = fbUserSession4;
                            channelDefaultNotificationHandlerImplementation.A03 = C273318u.A01(context5, 100505);
                            channelDefaultNotificationHandlerImplementation.A02 = AbstractC93734aB.A0a();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A15 = channelDefaultNotificationHandlerImplementation;
                            obj16 = C1Y5.A02;
                        } else {
                            obj16 = C1Y5.A03;
                        }
                        c1517978j.A2R = obj16;
                        C18P.A17(c1yeA004);
                    } catch (Exception e6) {
                        c1517978j.A2R = C1Y5.A03;
                        throw e6;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    j = c1yeA004.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A2R != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.publicchats.notify.channeldefault.ChannelDefaultNotificationHandlerImplementation", "showNotification");
                ChannelDefaultNotificationHandlerImplementation channelDefaultNotificationHandlerImplementation2 = c1517978j.A15;
                C24750yX.A0G(context, 0);
                MessengerChannelsDefaultNotification messengerChannelsDefaultNotification = (MessengerChannelsDefaultNotification) messagingNotification;
                String str4 = messengerChannelsDefaultNotification.A05;
                messengerChannelsDefaultNotification.A04(C18O.A0x("thread_key", str4));
                long j2 = Long.parseLong(str4);
                Integer num2 = messengerChannelsDefaultNotification.A03;
                if (num2 == null) {
                    C24750yX.A0F(threadKeyA08);
                    Intent intentA052 = AbstractC93754aD.A0V(channelDefaultNotificationHandlerImplementation2.A02).A05(threadKeyA08, messagingNotification.A02 != EnumC83273tb.A2s ? EnumC28021Bz.A0R : EnumC28021Bz.A1o);
                    if (num2 != null) {
                        intentA052.putExtra("thread_type", GEN.A01(num2));
                    }
                    num = messengerChannelsDefaultNotification.A02;
                    if (num != null) {
                        intentA052.putExtra(AbstractC76793hO.A00(391), num.intValue());
                    }
                    ((C32945Ffi) C273418w.A0D(channelDefaultNotificationHandlerImplementation2.A03)).A00(context, intentA052, channelDefaultNotificationHandlerImplementation2.A01, messengerChannelsDefaultNotification, iIntValue);
                    C18P.A18(c1ye);
                } else {
                    int iIntValue2 = num2.intValue();
                    ThreadKey threadKeyA08 = (iIntValue2 == 0 || iIntValue2 == 1) ? ThreadKey.A08(j2) : (iIntValue2 == 2 || iIntValue2 == 3) ? ThreadKey.A07(j2) : ThreadKey.A0A(j2);
                    C24750yX.A0F(threadKeyA08);
                    Intent intentA0522 = AbstractC93754aD.A0V(channelDefaultNotificationHandlerImplementation2.A02).A05(threadKeyA08, messagingNotification.A02 != EnumC83273tb.A2s ? EnumC28021Bz.A0R : EnumC28021Bz.A1o);
                    if (num2 != null) {
                    }
                    num = messengerChannelsDefaultNotification.A02;
                    if (num != null) {
                    }
                    ((C32945Ffi) C273418w.A0D(channelDefaultNotificationHandlerImplementation2.A03)).A00(context, intentA0522, channelDefaultNotificationHandlerImplementation2.A01, messengerChannelsDefaultNotification, iIntValue);
                    C18P.A18(c1ye);
                }
            }
            return;
        }
        if (c1ye2 == 10112) {
            if (c1517978j.A1t == null) {
                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA00.A02("messaging.familycenter.notify.handler.FamilyCenterNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h25 = c1517978j.A02;
                        if (c4h25 == null || (boolBZU15 = c4h25.BZU("com.facebook.messaging.familycenter.plugins.notify.FamilycenterNotifyKillSwitch")) == null) {
                            int i10 = C1Y5.A00;
                            int i11 = AbstractC155447Nr.A00;
                            if (i11 != i10 || (bool15 = AbstractC155447Nr.A01) == null) {
                                if (AbstractC155447Nr.A01 == null || i11 != i10) {
                                    atomicInteger.getAndIncrement();
                                    c1yeA00.A03("messaging.familycenter.notify.FamilycenterNotifyKillSwitch");
                                    try {
                                        try {
                                            AbstractC155447Nr.A01 = true;
                                            AbstractC155447Nr.A00 = i10;
                                            c1yeA00.A01();
                                        } catch (Exception e7) {
                                            throw e7;
                                        }
                                    } finally {
                                    }
                                }
                                zBooleanValue4 = AbstractC155447Nr.A01.booleanValue();
                            } else {
                                zBooleanValue4 = bool15.booleanValue();
                            }
                        } else {
                            zBooleanValue4 = boolBZU15.booleanValue();
                        }
                        if (zBooleanValue4) {
                            FbUserSession fbUserSession5 = c1517978j.A01;
                            C24750yX.A0G(fbUserSession5, 1);
                            FamilyCenterNotificationHandlerImplementation familyCenterNotificationHandlerImplementation = new FamilyCenterNotificationHandlerImplementation();
                            familyCenterNotificationHandlerImplementation.A00 = fbUserSession5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A0W = familyCenterNotificationHandlerImplementation;
                            obj15 = C1Y5.A02;
                        } else {
                            obj15 = C1Y5.A03;
                        }
                        c1517978j.A1t = obj15;
                        C18P.A17(c1yeA00);
                    } catch (Exception e8) {
                        c1517978j.A1t = C1Y5.A03;
                        throw e8;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    j = c1yeA00.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A1t != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.familycenter.notify.handler.FamilyCenterNotificationHandlerImplementation", "showNotification");
                FamilyCenterNotificationHandlerImplementation familyCenterNotificationHandlerImplementation2 = c1517978j.A0W;
                C24750yX.A0G(context, 0);
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                C100474md c100474md = (C100474md) AbstractC272018e.A07(context, 67056);
                C126775xz c126775xz = (C126775xz) AbstractC272018e.A07(context, 100516);
                AnonymousClass531 anonymousClass531 = (AnonymousClass531) AbstractC272018e.A07(context, 67054);
                FamilyCenterNotification familyCenterNotification = (FamilyCenterNotification) messagingNotification;
                Uri uriA043 = null;
                try {
                    uriA043 = C0C4.A04(familyCenterNotification.A04);
                } catch (SecurityException | UnsupportedOperationException unused3) {
                }
                String strA03 = C24750yX.A03(((MessagingNotification) familyCenterNotification).A02);
                Intent intentA0C = AbstractC93734aB.A0C();
                intentA0C.setData(uriA043);
                Integer num3 = (Integer) AbstractC156677Wb.A00.get(NotificationType.valueOf(strA03));
                if (num3 != null) {
                    iIntValue = num3.intValue();
                }
                PendingIntent pendingIntentA05 = c126775xz.A05(intentA0C, familyCenterNotification, iIntValue);
                PendingIntent pendingIntentA0D = c126775xz.A0D(familyCenterNotification, null, iIntValue);
                C5V0 c5v0A02 = c100474md.A02(context, familyCenterNotificationHandlerImplementation2.A00, familyCenterNotification, iIntValue);
                ((C1518078k) c5v0A02).A03 = 1;
                c5v0A02.A0K(familyCenterNotification.A03);
                c5v0A02.A0J(familyCenterNotification.A02);
                c5v0A02.A0A(pendingIntentA05);
                c5v0A02.A0B(pendingIntentA0D);
                c5v0A02.A0M(true);
                c5v0A02.A09(interfaceC17960lNA0P.now());
                c5v0A02.A0g = true;
                AnonymousClass531.A03(c5v0A02, anonymousClass531, messagingNotification, strA03, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 26357) {
            if (c1517978j.A1z == null) {
                C1YE c1yeA005 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA005.A02("messaging.marketingmessages.handler.MarketingMessagesUnreadOptinReminderHandlerImplementation");
                try {
                    try {
                        C4H2 c4h26 = c1517978j.A02;
                        if (c4h26 == null || (boolBZU14 = c4h26.BZU("com.facebook.messaging.marketingmessages.plugins.MarketingmessagesKillSwitch")) == null) {
                            int i12 = C1Y5.A00;
                            zA0011 = (LCJ.A00 != i12 || (bool14 = LCJ.A01) == null) ? LCJ.A00(c1yeA005, atomicInteger, i12) : bool14.booleanValue();
                        } else {
                            zA0011 = boolBZU14.booleanValue();
                        }
                        if (zA0011) {
                            Context context6 = c1517978j.A00;
                            FbUserSession fbUserSession6 = c1517978j.A01;
                            C24750yX.A0H(context6, 1, fbUserSession6);
                            MarketingMessagesUnreadOptinReminderHandlerImplementation marketingMessagesUnreadOptinReminderHandlerImplementation = new MarketingMessagesUnreadOptinReminderHandlerImplementation();
                            marketingMessagesUnreadOptinReminderHandlerImplementation.A00 = context6;
                            marketingMessagesUnreadOptinReminderHandlerImplementation.A01 = fbUserSession6;
                            marketingMessagesUnreadOptinReminderHandlerImplementation.A03 = A0A(context6);
                            marketingMessagesUnreadOptinReminderHandlerImplementation.A05 = AbstractC93734aB.A0Z();
                            marketingMessagesUnreadOptinReminderHandlerImplementation.A06 = AbstractC93734aB.A0e(context6);
                            marketingMessagesUnreadOptinReminderHandlerImplementation.A04 = A0B(context6);
                            marketingMessagesUnreadOptinReminderHandlerImplementation.A02 = AbstractC93734aB.A0a();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A0c = marketingMessagesUnreadOptinReminderHandlerImplementation;
                            obj14 = C1Y5.A02;
                        } else {
                            obj14 = C1Y5.A03;
                        }
                        c1517978j.A1z = obj14;
                        C18P.A17(c1yeA005);
                    } catch (Exception e9) {
                        c1517978j.A1z = C1Y5.A03;
                        throw e9;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    j = c1yeA005.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A1z != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.marketingmessages.handler.MarketingMessagesUnreadOptinReminderHandlerImplementation", "showNotification");
                MarketingMessagesUnreadOptinReminderHandlerImplementation marketingMessagesUnreadOptinReminderHandlerImplementation2 = c1517978j.A0c;
                C24750yX.A0G(context, 0);
                MarketingMessagesUnreadOptinReminderNotification marketingMessagesUnreadOptinReminderNotification = (MarketingMessagesUnreadOptinReminderNotification) messagingNotification;
                ThreadKey threadKey = marketingMessagesUnreadOptinReminderNotification.A00;
                AbstractC272018e.A05(147755);
                FbUserSession fbUserSession7 = marketingMessagesUnreadOptinReminderHandlerImplementation2.A01;
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession7, 0), 72339485626467793L)) {
                    intentA05 = C18Q.A07(AbstractC76793hO.A00(466));
                    intentA05.putExtra("topic", marketingMessagesUnreadOptinReminderNotification.A02);
                    C24750yX.A0F(intentA05.putExtra(AbstractC76793hO.A00(549), AbstractC93734aB.A15(threadKey)));
                } else {
                    intentA05 = AbstractC93754aD.A0V(marketingMessagesUnreadOptinReminderHandlerImplementation2.A02).A05(threadKey, EnumC28021Bz.A1R);
                }
                PendingIntent pendingIntentA03 = A03(intentA05, marketingMessagesUnreadOptinReminderHandlerImplementation2.A04, messagingNotification, iIntValue);
                C5V0 c5v0A022 = A0D(marketingMessagesUnreadOptinReminderHandlerImplementation2.A03).A02(context, fbUserSession7, messagingNotification, 26357);
                C1518078k.A04(c5v0A022, marketingMessagesUnreadOptinReminderHandlerImplementation2.A05);
                c5v0A022.A0K(marketingMessagesUnreadOptinReminderNotification.A03);
                A0K(pendingIntentA03, c5v0A022, marketingMessagesUnreadOptinReminderNotification.A02);
                A0Y(c5v0A022, marketingMessagesUnreadOptinReminderHandlerImplementation2.A06, messagingNotification, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10145) {
            if (c1517978j.A2h == null) {
                try {
                    c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                    c1yeA00.A02("messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify.newmessage.MessengerGenericTincanMessageHandlerImplementation");
                    try {
                        C4H2 c4h27 = c1517978j.A02;
                        if (c4h27 == null || (boolBZU13 = c4h27.BZU("com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.plugins.notify.TincanTincanoverwamsysBackgroundsyncGenericNotifyKillSwitch")) == null) {
                            int i13 = C1Y5.A00;
                            int i14 = AbstractC155577Oe.A00;
                            if (i14 != i13 || (bool13 = AbstractC155577Oe.A01) == null) {
                                if (AbstractC155577Oe.A01 == null || i14 != i13) {
                                    atomicInteger.getAndIncrement();
                                    c1yeA00.A03("messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify.TincanTincanoverwamsysBackgroundsyncGenericNotifyKillSwitch");
                                    try {
                                        try {
                                            AbstractC155577Oe.A01 = C18P.A0b(C1CO.A08(), 2342162974951882606L);
                                            AbstractC155577Oe.A00 = i13;
                                            c1yeA00.A01();
                                        } finally {
                                        }
                                    } catch (Exception e10) {
                                        throw e10;
                                    }
                                }
                                zBooleanValue3 = AbstractC155577Oe.A01.booleanValue();
                            } else {
                                zBooleanValue3 = bool13.booleanValue();
                            }
                        } else {
                            zBooleanValue3 = boolBZU13.booleanValue();
                        }
                        if (zBooleanValue3) {
                            Context context7 = c1517978j.A00;
                            FbUserSession fbUserSession8 = c1517978j.A01;
                            C24750yX.A0H(context7, 1, fbUserSession8);
                            MessengerGenericTincanMessageHandlerImplementation messengerGenericTincanMessageHandlerImplementation = new MessengerGenericTincanMessageHandlerImplementation();
                            messengerGenericTincanMessageHandlerImplementation.A00 = context7;
                            messengerGenericTincanMessageHandlerImplementation.A01 = fbUserSession8;
                            messengerGenericTincanMessageHandlerImplementation.A02 = AbstractC93734aB.A0a();
                            messengerGenericTincanMessageHandlerImplementation.A04 = A0B(context7);
                            messengerGenericTincanMessageHandlerImplementation.A05 = AbstractC93734aB.A0Z();
                            messengerGenericTincanMessageHandlerImplementation.A03 = A0A(context7);
                            messengerGenericTincanMessageHandlerImplementation.A06 = AbstractC93734aB.A0e(context7);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A1L = messengerGenericTincanMessageHandlerImplementation;
                            obj13 = C1Y5.A02;
                        } else {
                            obj13 = C1Y5.A03;
                        }
                        c1517978j.A2h = obj13;
                        C18P.A17(c1yeA00);
                    } catch (Exception e11) {
                        c1517978j.A2h = C1Y5.A03;
                        throw e11;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A2h != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify.newmessage.MessengerGenericTincanMessageHandlerImplementation", "showNotification");
                MessengerGenericTincanMessageHandlerImplementation messengerGenericTincanMessageHandlerImplementation2 = c1517978j.A1L;
                C24750yX.A0G(context, 0);
                MessengerGenericTincanMessage messengerGenericTincanMessage = (MessengerGenericTincanMessage) messagingNotification;
                FbUserSession fbUserSession9 = messengerGenericTincanMessageHandlerImplementation2.A01;
                C273418w.A0G(messengerGenericTincanMessageHandlerImplementation2.A02);
                Intent intentA07 = C18Q.A07("fb-messenger://threads");
                A0R(intentA07);
                PendingIntent pendingIntentA032 = A03(intentA07, messengerGenericTincanMessageHandlerImplementation2.A04, messagingNotification, iIntValue);
                C5V0 c5v0A023 = A0D(messengerGenericTincanMessageHandlerImplementation2.A03).A02(context, fbUserSession9, messengerGenericTincanMessage, 10145);
                A0X(c5v0A023, messengerGenericTincanMessageHandlerImplementation2.A05);
                C1518078k.A04(c5v0A023, messengerGenericTincanMessageHandlerImplementation2.A05);
                A0K(pendingIntentA032, c5v0A023, messengerGenericTincanMessage.A00);
                A0Z(c5v0A023, messagingNotification, C273418w.A0D(messengerGenericTincanMessageHandlerImplementation2.A06), 10145);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10146) {
            if (c1517978j.A2c == null) {
                C1YE c1yeA006 = C1517978j.A00(c1517978j, atomicInteger);
                String strA00 = AbstractC165597oP.A00(36);
                c1yeA006.A02("messaging.sharedalbum.notify.sharedalbumcreation.handler.SharedAlbumCreationNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h28 = c1517978j.A02;
                        if (c4h28 == null || (boolBZU12 = c4h28.BZU(strA00)) == null) {
                            int i15 = C1Y5.A00;
                            zA0010 = (AbstractC178038Yn.A00 != i15 || (bool12 = AbstractC178038Yn.A01) == null) ? AbstractC178038Yn.A00(c1yeA006, atomicInteger, i15) : bool12.booleanValue();
                        } else {
                            zA0010 = boolBZU12.booleanValue();
                        }
                        if (zA0010) {
                            Context context8 = c1517978j.A00;
                            FbUserSession fbUserSession10 = c1517978j.A01;
                            C24750yX.A0H(context8, 1, fbUserSession10);
                            SharedAlbumCreationNotificationHandlerImplementation sharedAlbumCreationNotificationHandlerImplementation = new SharedAlbumCreationNotificationHandlerImplementation();
                            sharedAlbumCreationNotificationHandlerImplementation.A00 = context8;
                            sharedAlbumCreationNotificationHandlerImplementation.A01 = fbUserSession10;
                            sharedAlbumCreationNotificationHandlerImplementation.A02 = C273318u.A01(context8, 100509);
                            sharedAlbumCreationNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A1G = sharedAlbumCreationNotificationHandlerImplementation;
                            obj12 = C1Y5.A02;
                        } else {
                            obj12 = C1Y5.A03;
                        }
                        c1517978j.A2c = obj12;
                        C18P.A17(c1yeA006);
                    } catch (Throwable th9) {
                        th = th9;
                        j = c1yeA006.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i3 = -1763805368;
                        C0CT.A00(j, i3);
                        throw th;
                    }
                } catch (Exception e12) {
                    c1517978j.A2c = C1Y5.A03;
                    throw e12;
                }
            }
            if (c1517978j.A2c != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.sharedalbum.notify.sharedalbumcreation.handler.SharedAlbumCreationNotificationHandlerImplementation", "showNotification");
                SharedAlbumCreationNotificationHandlerImplementation sharedAlbumCreationNotificationHandlerImplementation2 = c1517978j.A1G;
                MessengerSharedAlbumCreationNotification messengerSharedAlbumCreationNotification = (MessengerSharedAlbumCreationNotification) A0F(messagingNotification, context);
                ThreadKey threadKey2 = messengerSharedAlbumCreationNotification.A00;
                String strA032 = C24750yX.A03(threadKey2);
                Intent intentA01 = C122035or.A01(sharedAlbumCreationNotificationHandlerImplementation2.A03, threadKey2);
                A0R(intentA01);
                G3S.A00(context, intentA01, sharedAlbumCreationNotificationHandlerImplementation2.A01, messengerSharedAlbumCreationNotification, (G3S) C273418w.A0D(sharedAlbumCreationNotificationHandlerImplementation2.A02), strA032, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10147) {
            if (c1517978j.A2b == null) {
                C1YE c1yeA007 = C1517978j.A00(c1517978j, atomicInteger);
                String strA002 = AbstractC165597oP.A00(36);
                c1yeA007.A02("messaging.sharedalbum.notify.sharedalbumaddition.handler.SharedAlbumAdditionNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h29 = c1517978j.A02;
                        if (c4h29 == null || (boolBZU11 = c4h29.BZU(strA002)) == null) {
                            int i16 = C1Y5.A00;
                            zA009 = (AbstractC178038Yn.A00 != i16 || (bool11 = AbstractC178038Yn.A01) == null) ? AbstractC178038Yn.A00(c1yeA007, atomicInteger, i16) : bool11.booleanValue();
                        } else {
                            zA009 = boolBZU11.booleanValue();
                        }
                        if (zA009) {
                            Context context9 = c1517978j.A00;
                            FbUserSession fbUserSession11 = c1517978j.A01;
                            C24750yX.A0H(context9, 1, fbUserSession11);
                            SharedAlbumAdditionNotificationHandlerImplementation sharedAlbumAdditionNotificationHandlerImplementation = new SharedAlbumAdditionNotificationHandlerImplementation();
                            sharedAlbumAdditionNotificationHandlerImplementation.A00 = context9;
                            sharedAlbumAdditionNotificationHandlerImplementation.A01 = fbUserSession11;
                            sharedAlbumAdditionNotificationHandlerImplementation.A02 = C273318u.A01(context9, 100509);
                            sharedAlbumAdditionNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A1F = sharedAlbumAdditionNotificationHandlerImplementation;
                            obj11 = C1Y5.A02;
                        } else {
                            obj11 = C1Y5.A03;
                        }
                        c1517978j.A2b = obj11;
                        C18P.A17(c1yeA007);
                    } catch (Exception e13) {
                        c1517978j.A2b = C1Y5.A03;
                        throw e13;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    j = c1yeA007.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A2b != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.sharedalbum.notify.sharedalbumaddition.handler.SharedAlbumAdditionNotificationHandlerImplementation", "showNotification");
                SharedAlbumAdditionNotificationHandlerImplementation sharedAlbumAdditionNotificationHandlerImplementation2 = c1517978j.A1F;
                MessengerSharedAlbumAdditionNotification messengerSharedAlbumAdditionNotification = (MessengerSharedAlbumAdditionNotification) A0F(messagingNotification, context);
                ThreadKey threadKey3 = messengerSharedAlbumAdditionNotification.A00;
                String strA033 = C24750yX.A03(threadKey3);
                Intent intentA012 = C122035or.A01(sharedAlbumAdditionNotificationHandlerImplementation2.A03, threadKey3);
                A0R(intentA012);
                G3S.A00(context, intentA012, sharedAlbumAdditionNotificationHandlerImplementation2.A01, messengerSharedAlbumAdditionNotification, (G3S) C273418w.A0D(sharedAlbumAdditionNotificationHandlerImplementation2.A02), strA033, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10149) {
            if (c1517978j.A2f == null) {
                C1YE c1yeA008 = C1517978j.A00(c1517978j, atomicInteger);
                String strA003 = AbstractC165597oP.A00(36);
                c1yeA008.A02("messaging.sharedalbum.notify.sharedalbumremoval.handler.SharedAlbumRemovalNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h210 = c1517978j.A02;
                        if (c4h210 == null || (boolBZU10 = c4h210.BZU(strA003)) == null) {
                            int i17 = C1Y5.A00;
                            zA008 = (AbstractC178038Yn.A00 != i17 || (bool10 = AbstractC178038Yn.A01) == null) ? AbstractC178038Yn.A00(c1yeA008, atomicInteger, i17) : bool10.booleanValue();
                        } else {
                            zA008 = boolBZU10.booleanValue();
                        }
                        if (zA008) {
                            Context context10 = c1517978j.A00;
                            FbUserSession fbUserSession12 = c1517978j.A01;
                            C24750yX.A0H(context10, 1, fbUserSession12);
                            SharedAlbumRemovalNotificationHandlerImplementation sharedAlbumRemovalNotificationHandlerImplementation = new SharedAlbumRemovalNotificationHandlerImplementation();
                            sharedAlbumRemovalNotificationHandlerImplementation.A00 = context10;
                            sharedAlbumRemovalNotificationHandlerImplementation.A01 = fbUserSession12;
                            sharedAlbumRemovalNotificationHandlerImplementation.A02 = C273318u.A01(context10, 100509);
                            sharedAlbumRemovalNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A1J = sharedAlbumRemovalNotificationHandlerImplementation;
                            obj10 = C1Y5.A02;
                        } else {
                            obj10 = C1Y5.A03;
                        }
                        c1517978j.A2f = obj10;
                        C18P.A17(c1yeA008);
                    } catch (Exception e14) {
                        c1517978j.A2f = C1Y5.A03;
                        throw e14;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    j = c1yeA008.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A2f != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.sharedalbum.notify.sharedalbumremoval.handler.SharedAlbumRemovalNotificationHandlerImplementation", "showNotification");
                SharedAlbumRemovalNotificationHandlerImplementation sharedAlbumRemovalNotificationHandlerImplementation2 = c1517978j.A1J;
                MessengerSharedAlbumRemovalNotification messengerSharedAlbumRemovalNotification = (MessengerSharedAlbumRemovalNotification) A0F(messagingNotification, context);
                ThreadKey threadKey4 = messengerSharedAlbumRemovalNotification.A00;
                String strA034 = C24750yX.A03(threadKey4);
                Intent intentA013 = C122035or.A01(sharedAlbumRemovalNotificationHandlerImplementation2.A03, threadKey4);
                A0R(intentA013);
                G3S.A00(context, intentA013, sharedAlbumRemovalNotificationHandlerImplementation2.A01, messengerSharedAlbumRemovalNotification, (G3S) C273418w.A0D(sharedAlbumRemovalNotificationHandlerImplementation2.A02), strA034, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10150) {
            if (c1517978j.A2e == null) {
                C1YE c1yeA009 = C1517978j.A00(c1517978j, atomicInteger);
                String strA004 = AbstractC165597oP.A00(36);
                c1yeA009.A02("messaging.sharedalbum.notify.sharedalbumreaction.handler.SharedAlbumReactionNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h211 = c1517978j.A02;
                        if (c4h211 == null || (boolBZU9 = c4h211.BZU(strA004)) == null) {
                            int i18 = C1Y5.A00;
                            zA007 = (AbstractC178038Yn.A00 != i18 || (bool9 = AbstractC178038Yn.A01) == null) ? AbstractC178038Yn.A00(c1yeA009, atomicInteger, i18) : bool9.booleanValue();
                        } else {
                            zA007 = boolBZU9.booleanValue();
                        }
                        if (zA007) {
                            Context context11 = c1517978j.A00;
                            FbUserSession fbUserSession13 = c1517978j.A01;
                            C24750yX.A0H(context11, 1, fbUserSession13);
                            SharedAlbumReactionNotificationHandlerImplementation sharedAlbumReactionNotificationHandlerImplementation = new SharedAlbumReactionNotificationHandlerImplementation();
                            sharedAlbumReactionNotificationHandlerImplementation.A00 = context11;
                            sharedAlbumReactionNotificationHandlerImplementation.A01 = fbUserSession13;
                            sharedAlbumReactionNotificationHandlerImplementation.A02 = C273318u.A01(context11, 100509);
                            sharedAlbumReactionNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A1I = sharedAlbumReactionNotificationHandlerImplementation;
                            obj9 = C1Y5.A02;
                        } else {
                            obj9 = C1Y5.A03;
                        }
                        c1517978j.A2e = obj9;
                        C18P.A17(c1yeA009);
                    } catch (Throwable th12) {
                        th = th12;
                        j = c1yeA009.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i3 = -1763805368;
                        C0CT.A00(j, i3);
                        throw th;
                    }
                } catch (Exception e15) {
                    c1517978j.A2e = C1Y5.A03;
                    throw e15;
                }
            }
            if (c1517978j.A2e != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.sharedalbum.notify.sharedalbumreaction.handler.SharedAlbumReactionNotificationHandlerImplementation", "showNotification");
                SharedAlbumReactionNotificationHandlerImplementation sharedAlbumReactionNotificationHandlerImplementation2 = c1517978j.A1I;
                MessengerSharedAlbumReactionNotification messengerSharedAlbumReactionNotification = (MessengerSharedAlbumReactionNotification) A0F(messagingNotification, context);
                ThreadKey threadKey5 = messengerSharedAlbumReactionNotification.A00;
                String strA035 = C24750yX.A03(threadKey5);
                Intent intentA014 = C122035or.A01(sharedAlbumReactionNotificationHandlerImplementation2.A03, threadKey5);
                A0R(intentA014);
                G3S.A00(context, intentA014, sharedAlbumReactionNotificationHandlerImplementation2.A01, messengerSharedAlbumReactionNotification, (G3S) C273418w.A0D(sharedAlbumReactionNotificationHandlerImplementation2.A02), strA035, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10148) {
            if (c1517978j.A2d == null) {
                C1YE c1yeA0010 = C1517978j.A00(c1517978j, atomicInteger);
                String strA005 = AbstractC165597oP.A00(36);
                c1yeA0010.A02("messaging.sharedalbum.notify.sharedalbumdeletion.handler.SharedAlbumDeletionNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h212 = c1517978j.A02;
                        if (c4h212 == null || (boolBZU8 = c4h212.BZU(strA005)) == null) {
                            int i19 = C1Y5.A00;
                            zA006 = (AbstractC178038Yn.A00 != i19 || (bool8 = AbstractC178038Yn.A01) == null) ? AbstractC178038Yn.A00(c1yeA0010, atomicInteger, i19) : bool8.booleanValue();
                        } else {
                            zA006 = boolBZU8.booleanValue();
                        }
                        if (zA006) {
                            Context context12 = c1517978j.A00;
                            FbUserSession fbUserSession14 = c1517978j.A01;
                            C24750yX.A0H(context12, 1, fbUserSession14);
                            SharedAlbumDeletionNotificationHandlerImplementation sharedAlbumDeletionNotificationHandlerImplementation = new SharedAlbumDeletionNotificationHandlerImplementation();
                            sharedAlbumDeletionNotificationHandlerImplementation.A00 = context12;
                            sharedAlbumDeletionNotificationHandlerImplementation.A01 = fbUserSession14;
                            sharedAlbumDeletionNotificationHandlerImplementation.A02 = C273318u.A01(context12, 100509);
                            sharedAlbumDeletionNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A1H = sharedAlbumDeletionNotificationHandlerImplementation;
                            obj8 = C1Y5.A02;
                        } else {
                            obj8 = C1Y5.A03;
                        }
                        c1517978j.A2d = obj8;
                        C18P.A17(c1yeA0010);
                    } catch (Exception e16) {
                        c1517978j.A2d = C1Y5.A03;
                        throw e16;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    j = c1yeA0010.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A2d != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.sharedalbum.notify.sharedalbumdeletion.handler.SharedAlbumDeletionNotificationHandlerImplementation", "showNotification");
                SharedAlbumDeletionNotificationHandlerImplementation sharedAlbumDeletionNotificationHandlerImplementation2 = c1517978j.A1H;
                MessengerSharedAlbumDeletionNotification messengerSharedAlbumDeletionNotification = (MessengerSharedAlbumDeletionNotification) A0F(messagingNotification, context);
                ThreadKey threadKey6 = messengerSharedAlbumDeletionNotification.A00;
                String strA036 = C24750yX.A03(threadKey6);
                Intent intentA015 = C122035or.A01(sharedAlbumDeletionNotificationHandlerImplementation2.A03, threadKey6);
                A0R(intentA015);
                G3S.A00(context, intentA015, sharedAlbumDeletionNotificationHandlerImplementation2.A01, messengerSharedAlbumDeletionNotification, (G3S) C273418w.A0D(sharedAlbumDeletionNotificationHandlerImplementation2.A02), strA036, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10153) {
            if (c1517978j.A20 == null) {
                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA00.A02("messaging.memories.notify.handler.MessengerMemoriesNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h213 = c1517978j.A02;
                        if (c4h213 == null || (boolBZU7 = c4h213.BZU("com.facebook.messaging.memories.plugins.notify.MemoriesNotifyKillSwitch")) == null) {
                            int i20 = C1Y5.A00;
                            int i21 = C7O6.A00;
                            if (i21 != i20 || (bool7 = C7O6.A01) == null) {
                                if (C7O6.A01 == null || i21 != i20) {
                                    atomicInteger.getAndIncrement();
                                    c1yeA00.A03("messaging.memories.notify.MemoriesNotifyKillSwitch");
                                    try {
                                        try {
                                            C7O6.A01 = true;
                                            C7O6.A00 = i20;
                                            c1yeA00.A01();
                                        } catch (Exception e17) {
                                            throw e17;
                                        }
                                    } finally {
                                    }
                                }
                                zBooleanValue2 = C7O6.A01.booleanValue();
                            } else {
                                zBooleanValue2 = bool7.booleanValue();
                            }
                        } else {
                            zBooleanValue2 = boolBZU7.booleanValue();
                        }
                        if (zBooleanValue2) {
                            Context context13 = c1517978j.A00;
                            FbUserSession fbUserSession15 = c1517978j.A01;
                            C24750yX.A0H(context13, 1, fbUserSession15);
                            MessengerMemoriesNotificationHandlerImplementation messengerMemoriesNotificationHandlerImplementation = new MessengerMemoriesNotificationHandlerImplementation();
                            messengerMemoriesNotificationHandlerImplementation.A00 = context13;
                            messengerMemoriesNotificationHandlerImplementation.A01 = fbUserSession15;
                            messengerMemoriesNotificationHandlerImplementation.A05 = AbstractC93734aB.A0Z();
                            messengerMemoriesNotificationHandlerImplementation.A03 = A0A(context13);
                            messengerMemoriesNotificationHandlerImplementation.A06 = AbstractC93734aB.A0e(context13);
                            messengerMemoriesNotificationHandlerImplementation.A04 = A0B(context13);
                            messengerMemoriesNotificationHandlerImplementation.A02 = C273518x.A00(32785);
                            messengerMemoriesNotificationHandlerImplementation.A07 = (C36341hb) AbstractC272018e.A05(67996);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A0d = messengerMemoriesNotificationHandlerImplementation;
                            obj7 = C1Y5.A02;
                        } else {
                            obj7 = C1Y5.A03;
                        }
                        c1517978j.A20 = obj7;
                        C18P.A17(c1yeA00);
                    } catch (Exception e18) {
                        c1517978j.A20 = C1Y5.A03;
                        throw e18;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    j = c1yeA00.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A20 != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.memories.notify.handler.MessengerMemoriesNotificationHandlerImplementation", "showNotification");
                MessengerMemoriesNotificationHandlerImplementation messengerMemoriesNotificationHandlerImplementation2 = c1517978j.A0d;
                C24750yX.A0G(context, 0);
                MessengerMemoriesNotification messengerMemoriesNotification = (MessengerMemoriesNotification) messagingNotification;
                Intent intentA0C2 = AbstractC93734aB.A0C();
                Uri uriA044 = null;
                try {
                    uriA044 = C0C4.A04(messengerMemoriesNotification.A01);
                } catch (SecurityException | UnsupportedOperationException unused4) {
                }
                intentA0C2.setData(uriA044);
                A0R(intentA0C2);
                PendingIntent pendingIntentA02 = A02(intentA0C2, messengerMemoriesNotificationHandlerImplementation2.A04, messagingNotification, iIntValue);
                C100474md c100474mdA0D = A0D(messengerMemoriesNotificationHandlerImplementation2.A03);
                FbUserSession fbUserSession16 = messengerMemoriesNotificationHandlerImplementation2.A01;
                C5V0 c5v0A024 = c100474mdA0D.A02(context, fbUserSession16, messagingNotification, 10153);
                C1518078k.A04(c5v0A024, messengerMemoriesNotificationHandlerImplementation2.A05);
                c5v0A024.A0J(messengerMemoriesNotification.A02);
                ((C1518078k) c5v0A024).A03 = 1;
                c5v0A024.A07(2);
                c5v0A024.A0M(true);
                c5v0A024.A0A(pendingIntentA02);
                String str5 = messengerMemoriesNotification.A03;
                if (str5 != null && C18N.A1X(C1CO.A0B(fbUserSession16, 0), 36322525538700334L)) {
                    try {
                        SettableFuture settableFutureA0f = C18N.A0f();
                        C2CD c2cdA01 = C2CD.A01(str5);
                        if (c2cdA01 != null) {
                            ((C2DT) C273418w.A0D(messengerMemoriesNotificationHandlerImplementation2.A02)).A09(c2cdA01, MessengerMemoriesNotificationHandlerImplementation.A08).DDv(new IE5(settableFutureA0f), C1E5.A01);
                        }
                        Bitmap bitmap = (Bitmap) settableFutureA0f.get(3000L, TimeUnit.MILLISECONDS);
                        if (bitmap != null) {
                            c5v0A024.A0D(bitmap);
                            NotificationCompat$BigPictureStyle notificationCompat$BigPictureStyle = new NotificationCompat$BigPictureStyle();
                            notificationCompat$BigPictureStyle.A01 = IconCompat.A01(bitmap);
                            notificationCompat$BigPictureStyle.A00 = null;
                            notificationCompat$BigPictureStyle.A02 = true;
                            c5v0A024.A0I(notificationCompat$BigPictureStyle);
                        }
                    } catch (InterruptedException | ExecutionException e19) {
                        C18960nH.A0R("MessengerMemoriesNotificationHandlerImplementation", e19, "Error when retrieving memory image");
                    } catch (TimeoutException unused5) {
                    }
                }
                A0Y(c5v0A024, messengerMemoriesNotificationHandlerImplementation2.A06, messagingNotification, iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10227) {
            if (c1517978j.A1v == null) {
                c1yeA00 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA00.A02("messaging.friending.notify.handler.FriendRequestNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h214 = c1517978j.A02;
                        if (c4h214 == null || (boolBZU6 = c4h214.BZU("com.facebook.messaging.friending.plugins.notify.FriendingNotifyKillSwitch")) == null) {
                            int i22 = C1Y5.A00;
                            int i23 = AbstractC155467Nt.A00;
                            if (i23 != i22 || (bool6 = AbstractC155467Nt.A01) == null) {
                                if (AbstractC155467Nt.A01 == null || i23 != i22) {
                                    atomicInteger.getAndIncrement();
                                    c1yeA00.A03("messaging.friending.notify.FriendingNotifyKillSwitch");
                                    try {
                                        try {
                                            AbstractC155467Nt.A01 = true;
                                            AbstractC155467Nt.A00 = i22;
                                            c1yeA00.A01();
                                        } catch (Exception e20) {
                                            throw e20;
                                        }
                                    } finally {
                                    }
                                }
                                zBooleanValue = AbstractC155467Nt.A01.booleanValue();
                            } else {
                                zBooleanValue = bool6.booleanValue();
                            }
                        } else {
                            zBooleanValue = boolBZU6.booleanValue();
                        }
                        if (zBooleanValue) {
                            Context context14 = c1517978j.A00;
                            FbUserSession fbUserSession17 = c1517978j.A01;
                            C24750yX.A0H(context14, 1, fbUserSession17);
                            FriendRequestNotificationHandlerImplementation friendRequestNotificationHandlerImplementation = new FriendRequestNotificationHandlerImplementation();
                            friendRequestNotificationHandlerImplementation.A00 = context14;
                            friendRequestNotificationHandlerImplementation.A01 = fbUserSession17;
                            friendRequestNotificationHandlerImplementation.A04 = A0A(context14);
                            friendRequestNotificationHandlerImplementation.A06 = AbstractC93734aB.A0Z();
                            friendRequestNotificationHandlerImplementation.A07 = AbstractC93734aB.A0e(context14);
                            friendRequestNotificationHandlerImplementation.A05 = A0B(context14);
                            friendRequestNotificationHandlerImplementation.A08 = C273318u.A00(100141);
                            friendRequestNotificationHandlerImplementation.A03 = C273518x.A00(66942);
                            friendRequestNotificationHandlerImplementation.A02 = AbstractC93734aB.A0d();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A0Y = friendRequestNotificationHandlerImplementation;
                            obj6 = C1Y5.A02;
                        } else {
                            obj6 = C1Y5.A03;
                        }
                        c1517978j.A1v = obj6;
                        C18P.A17(c1yeA00);
                    } catch (Exception e21) {
                        c1517978j.A1v = C1Y5.A03;
                        throw e21;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    j = c1yeA00.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A1v != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.friending.notify.handler.FriendRequestNotificationHandlerImplementation", "showNotification");
                FriendRequestNotificationHandlerImplementation friendRequestNotificationHandlerImplementation2 = c1517978j.A0Y;
                C24750yX.A0G(context, 0);
                FbUserSession fbUserSession18 = friendRequestNotificationHandlerImplementation2.A01;
                C34171GAn c34171GAn = (C34171GAn) AbstractC29061Hl.A06(fbUserSession18, 100140);
                C273418w.A0G(friendRequestNotificationHandlerImplementation2.A03);
                C24750yX.A0G(fbUserSession18, 0);
                if (C18N.A08(C1CO.A03(), 72622523971404872L) != 4 || C18O.A06(C273418w.A0B(c34171GAn.A02), C34171GAn.A05) + 259200000 <= C273418w.A00(c34171GAn.A01)) {
                    FriendRequestNotification friendRequestNotification = (FriendRequestNotification) messagingNotification;
                    String str6 = friendRequestNotification.A04;
                    String str7 = friendRequestNotification.A03;
                    String str8 = friendRequestNotification.A05;
                    String str9 = friendRequestNotification.A06;
                    Intent intentA0C3 = AbstractC93734aB.A0C();
                    Uri uriA045 = null;
                    try {
                        uriA045 = C0C4.A04(friendRequestNotification.A01);
                    } catch (SecurityException | UnsupportedOperationException unused6) {
                    }
                    intentA0C3.setData(uriA045);
                    A0R(intentA0C3);
                    intentA0C3.putExtra("notif_seen_id", str6);
                    intentA0C3.putExtra("notif_push_id", str7);
                    intentA0C3.putExtra("notif_type", str8);
                    intentA0C3.putExtra("push_infra_notif_id", str9);
                    PendingIntent pendingIntentA022 = A02(intentA0C3, friendRequestNotificationHandlerImplementation2.A05, messagingNotification, iIntValue);
                    C273418w.A0G(friendRequestNotificationHandlerImplementation2.A03);
                    if (C37501jc.A01(fbUserSession18)) {
                        i4 = 10228;
                    } else {
                        C273418w.A0G(friendRequestNotificationHandlerImplementation2.A03);
                        i4 = 10227;
                        if (C37501jc.A00(fbUserSession18)) {
                            i4 = 10229;
                        }
                    }
                    C5V0 c5v0A025 = A0D(friendRequestNotificationHandlerImplementation2.A04).A02(context, fbUserSession18, messagingNotification, i4);
                    C1518078k.A04(c5v0A025, friendRequestNotificationHandlerImplementation2.A06);
                    c5v0A025.A0J(friendRequestNotification.A02);
                    c5v0A025.A0K(friendRequestNotification.A07);
                    ((C1518078k) c5v0A025).A03 = 1;
                    c5v0A025.A07(2);
                    c5v0A025.A0M(true);
                    c5v0A025.A0A(pendingIntentA022);
                    A0Y(c5v0A025, friendRequestNotificationHandlerImplementation2.A07, messagingNotification, iIntValue);
                    GQ6 gq6 = (GQ6) C273418w.A0D(friendRequestNotificationHandlerImplementation2.A08);
                    C24750yX.A0G(str7, 1);
                    C18O.A1L(str9, 2, str8);
                    GQ6.A00(Pil.NOTIF_DISPLAYED, gq6, str7, str9, str8);
                    GQ6.A01(Pim.NOTIF_DISPLAYED, gq6, str7, str9);
                    C273418w.A0G(friendRequestNotificationHandlerImplementation2.A03);
                    if (C18N.A08(C1CO.A03(), 72622523971404872L) == 4) {
                        c34171GAn.A00(C273418w.A00(friendRequestNotificationHandlerImplementation2.A02));
                    }
                }
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 36875) {
            if (c1517978j.A2k == null) {
                C1YE c1yeA0011 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA0011.A02("presence.note.notify.mention.MessengerNoteMentionNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h215 = c1517978j.A02;
                        if (c4h215 == null || (boolBZU5 = c4h215.BZU("com.facebook.presence.note.plugins.notify.NoteNotifyKillSwitch")) == null) {
                            int i24 = C1Y5.A00;
                            zA005 = (C7XA.A00 != i24 || (bool5 = C7XA.A01) == null) ? C7XA.A00(c1yeA0011, atomicInteger, i24) : bool5.booleanValue();
                        } else {
                            zA005 = boolBZU5.booleanValue();
                        }
                        if (zA005) {
                            Context context15 = c1517978j.A00;
                            FbUserSession fbUserSession19 = c1517978j.A01;
                            C24750yX.A0H(context15, 1, fbUserSession19);
                            MessengerNoteMentionNotificationHandlerImplementation messengerNoteMentionNotificationHandlerImplementation = new MessengerNoteMentionNotificationHandlerImplementation();
                            messengerNoteMentionNotificationHandlerImplementation.A00 = context15;
                            messengerNoteMentionNotificationHandlerImplementation.A01 = fbUserSession19;
                            messengerNoteMentionNotificationHandlerImplementation.A03 = A0A(context15);
                            messengerNoteMentionNotificationHandlerImplementation.A05 = AbstractC93734aB.A0Z();
                            messengerNoteMentionNotificationHandlerImplementation.A06 = AbstractC93734aB.A0e(context15);
                            messengerNoteMentionNotificationHandlerImplementation.A02 = AbstractC93734aB.A0a();
                            messengerNoteMentionNotificationHandlerImplementation.A04 = A0B(context15);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A1O = messengerNoteMentionNotificationHandlerImplementation;
                            obj5 = C1Y5.A02;
                        } else {
                            obj5 = C1Y5.A03;
                        }
                        c1517978j.A2k = obj5;
                        C18P.A17(c1yeA0011);
                    } catch (Exception e22) {
                        c1517978j.A2k = C1Y5.A03;
                        throw e22;
                    }
                } catch (Throwable th16) {
                    th = th16;
                    j = c1yeA0011.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A2k != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("presence.note.notify.mention.MessengerNoteMentionNotificationHandlerImplementation", "showNotification");
                MessengerNoteMentionNotificationHandlerImplementation messengerNoteMentionNotificationHandlerImplementation2 = c1517978j.A1O;
                C24750yX.A0G(context, 0);
                MessengerNoteMentionNotification messengerNoteMentionNotification = (MessengerNoteMentionNotification) messagingNotification;
                Intent intentA072 = AbstractC93754aD.A0V(messengerNoteMentionNotificationHandlerImplementation2.A02).A07(AbstractC10760Rg.A0O(messengerNoteMentionNotification.A02, '[', ']'));
                A0S(intentA072);
                intentA072.putExtra("note_id", messengerNoteMentionNotification.A01);
                intentA072.putExtra(AbstractC76793hO.A00(192), EnumC56827SXp.MENTION);
                PendingIntent pendingIntentA033 = A03(intentA072, messengerNoteMentionNotificationHandlerImplementation2.A04, messagingNotification, iIntValue);
                C5V0 c5v0A026 = A0D(messengerNoteMentionNotificationHandlerImplementation2.A03).A02(context, messengerNoteMentionNotificationHandlerImplementation2.A01, messagingNotification, 10107);
                C1518078k.A04(c5v0A026, messengerNoteMentionNotificationHandlerImplementation2.A05);
                c5v0A026.A0K(messengerNoteMentionNotification.A03);
                A0K(pendingIntentA033, c5v0A026, messengerNoteMentionNotification.A00);
                A0Z(c5v0A026, messagingNotification, C273418w.A0D(messengerNoteMentionNotificationHandlerImplementation2.A06), iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 38703) {
            if (c1517978j.A2l == null) {
                C1YE c1yeA0012 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA0012.A02("presence.note.notify.reaction.MessengerNoteReactionNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h216 = c1517978j.A02;
                        if (c4h216 == null || (boolBZU4 = c4h216.BZU("com.facebook.presence.note.plugins.notify.NoteNotifyKillSwitch")) == null) {
                            int i25 = C1Y5.A00;
                            zA004 = (C7XA.A00 != i25 || (bool4 = C7XA.A01) == null) ? C7XA.A00(c1yeA0012, atomicInteger, i25) : bool4.booleanValue();
                        } else {
                            zA004 = boolBZU4.booleanValue();
                        }
                        if (zA004) {
                            FbUserSession fbUserSession20 = c1517978j.A01;
                            Context context16 = c1517978j.A00;
                            C24750yX.A0H(fbUserSession20, 1, context16);
                            MessengerNoteReactionNotificationHandlerImplementation messengerNoteReactionNotificationHandlerImplementation = new MessengerNoteReactionNotificationHandlerImplementation();
                            messengerNoteReactionNotificationHandlerImplementation.A01 = fbUserSession20;
                            messengerNoteReactionNotificationHandlerImplementation.A00 = context16;
                            messengerNoteReactionNotificationHandlerImplementation.A03 = A0A(context16);
                            messengerNoteReactionNotificationHandlerImplementation.A05 = AbstractC93734aB.A0Z();
                            messengerNoteReactionNotificationHandlerImplementation.A06 = AbstractC93734aB.A0e(context16);
                            messengerNoteReactionNotificationHandlerImplementation.A02 = AbstractC93734aB.A0a();
                            messengerNoteReactionNotificationHandlerImplementation.A04 = A0B(context16);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A1P = messengerNoteReactionNotificationHandlerImplementation;
                            obj4 = C1Y5.A02;
                        } else {
                            obj4 = C1Y5.A03;
                        }
                        c1517978j.A2l = obj4;
                        C18P.A17(c1yeA0012);
                    } catch (Exception e23) {
                        c1517978j.A2l = C1Y5.A03;
                        throw e23;
                    }
                } catch (Throwable th17) {
                    th = th17;
                    j = c1yeA0012.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            }
            if (c1517978j.A2l != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("presence.note.notify.reaction.MessengerNoteReactionNotificationHandlerImplementation", "showNotification");
                MessengerNoteReactionNotificationHandlerImplementation messengerNoteReactionNotificationHandlerImplementation2 = c1517978j.A1P;
                AbstractC93754aD.A1L(context, fbUserSession);
                MessengerNoteReactionNotification messengerNoteReactionNotification = (MessengerNoteReactionNotification) messagingNotification;
                Intent intentA073 = AbstractC93754aD.A0V(messengerNoteReactionNotificationHandlerImplementation2.A02).A07(AbstractC10760Rg.A0O(((FbUserSessionImpl) fbUserSession).A00, '[', ']'));
                A0S(intentA073);
                intentA073.putExtra("note_id", messengerNoteReactionNotification.A01);
                intentA073.putExtra(AbstractC76793hO.A00(192), EnumC56827SXp.LIGHTWEIGHT_REACTION);
                PendingIntent pendingIntentA034 = A03(intentA073, messengerNoteReactionNotificationHandlerImplementation2.A04, messagingNotification, iIntValue);
                boolean zA05 = ((C78773lK) C273418w.A0D(messengerNoteReactionNotificationHandlerImplementation2.A05)).A05();
                C5V0 c5v0A027 = A0D(messengerNoteReactionNotificationHandlerImplementation2.A03).A02(context, fbUserSession, messagingNotification, 10107);
                C1518078k.A04(c5v0A027, messengerNoteReactionNotificationHandlerImplementation2.A05);
                c5v0A027.A0K(zA05 ? messengerNoteReactionNotification.A02 : AbstractC93744aC.A0k(context.getResources(), 2132026101));
                A0K(pendingIntentA034, c5v0A027, zA05 ? messengerNoteReactionNotification.A00 : C18N.A0t(context, 2132029300));
                A0Z(c5v0A027, messagingNotification, C273418w.A0D(messengerNoteReactionNotificationHandlerImplementation2.A06), iIntValue);
                C18P.A18(c1ye);
            }
            return;
        }
        if (c1ye2 == 10189) {
            if (c1517978j.A1o == null) {
                C1YE c1yeA0013 = C1517978j.A00(c1517978j, atomicInteger);
                c1yeA0013.A02("messaging.encryptedbackups.networkverification.notification.handler.EbNetworkVerificationRestoreNotificationHandlerImplementation");
                try {
                    try {
                        C4H2 c4h217 = c1517978j.A02;
                        if (c4h217 == null || (boolBZU3 = c4h217.BZU("com.facebook.messaging.encryptedbackups.networkverification.notification.plugins.EncryptedbackupsNetworkverificationNotificationKillSwitch")) == null) {
                            int i26 = C1Y5.A00;
                            zA003 = (C7WW.A00 != i26 || (bool3 = C7WW.A01) == null) ? C7WW.A00(c1yeA0013, atomicInteger, i26) : bool3.booleanValue();
                        } else {
                            zA003 = boolBZU3.booleanValue();
                        }
                        if (zA003) {
                            Context context17 = c1517978j.A00;
                            FbUserSession fbUserSession21 = c1517978j.A01;
                            C24750yX.A0H(context17, 1, fbUserSession21);
                            EbNetworkVerificationRestoreNotificationHandlerImplementation ebNetworkVerificationRestoreNotificationHandlerImplementation = new EbNetworkVerificationRestoreNotificationHandlerImplementation();
                            ebNetworkVerificationRestoreNotificationHandlerImplementation.A00 = context17;
                            ebNetworkVerificationRestoreNotificationHandlerImplementation.A01 = fbUserSession21;
                            C273318u.A01(context17, 100516);
                            C273318u.A01(context17, 67056);
                            C273318u.A01(context17, 67054);
                            ebNetworkVerificationRestoreNotificationHandlerImplementation.A02 = C273518x.A00(49307);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1517978j.A0R = ebNetworkVerificationRestoreNotificationHandlerImplementation;
                            obj3 = C1Y5.A02;
                        } else {
                            obj3 = C1Y5.A03;
                        }
                        c1517978j.A1o = obj3;
                        C18P.A17(c1yeA0013);
                    } catch (Throwable th18) {
                        th = th18;
                        j = c1yeA0013.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i3 = -1763805368;
                        C0CT.A00(j, i3);
                        throw th;
                    }
                } catch (Exception e24) {
                    c1517978j.A1o = C1Y5.A03;
                    throw e24;
                }
            }
            if (c1517978j.A1o != C1Y5.A03) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.encryptedbackups.networkverification.notification.handler.EbNetworkVerificationRestoreNotificationHandlerImplementation", "showNotification");
                C273418w.A0G(c1517978j.A0R.A02);
                throw AnonymousClass001.A0R("getThreadKey");
            }
            return;
        }
        if (c1ye2 != 10221) {
            if (c1ye2 == 10233) {
                if (c1517978j.A1r == null) {
                    C1YE c1yeA0014 = C1517978j.A00(c1517978j, atomicInteger);
                    c1yeA0014.A02("messaging.encryptedbackups.web2mobile.notification.reset.handler.Web2MobileResetNotificationHandlerImplementation");
                    try {
                        try {
                            C4H2 c4h218 = c1517978j.A02;
                            if (c4h218 == null || (boolBZU = c4h218.BZU("com.facebook.messaging.encryptedbackups.web2mobile.notification.plugins.reset.EncryptedbackupsWeb2mobileNotificationResetKillSwitch")) == null) {
                                int i27 = C1Y5.A00;
                                zA00 = (C7WZ.A00 != i27 || (bool = C7WZ.A01) == null) ? C7WZ.A00(c1yeA0014, atomicInteger, i27) : bool.booleanValue();
                            } else {
                                zA00 = boolBZU.booleanValue();
                            }
                            if (zA00) {
                                Context context18 = c1517978j.A00;
                                FbUserSession fbUserSession22 = c1517978j.A01;
                                C24750yX.A0H(context18, 1, fbUserSession22);
                                Web2MobileResetNotificationHandlerImplementation web2MobileResetNotificationHandlerImplementation = new Web2MobileResetNotificationHandlerImplementation();
                                web2MobileResetNotificationHandlerImplementation.A00 = context18;
                                web2MobileResetNotificationHandlerImplementation.A01 = fbUserSession22;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c1517978j.A0U = web2MobileResetNotificationHandlerImplementation;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c1517978j.A1r = obj;
                            C18P.A17(c1yeA0014);
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            i3 = -1763805368;
                            C0CT.A00(j, i3);
                            throw th;
                        }
                    } catch (Exception e25) {
                        c1517978j.A1r = C1Y5.A03;
                        throw e25;
                    }
                }
                if (c1517978j.A1r != C1Y5.A03) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.encryptedbackups.web2mobile.notification.reset.handler.Web2MobileResetNotificationHandlerImplementation", "showNotification");
                    Web2MobileResetNotificationHandlerImplementation web2MobileResetNotificationHandlerImplementation2 = c1517978j.A0U;
                    C24750yX.A0G(context, 0);
                    AbstractC272018e.A05(147783);
                    FbUserSession fbUserSession23 = web2MobileResetNotificationHandlerImplementation2.A01;
                    C24750yX.A0G(fbUserSession23, 1);
                    C7SK c7sk = new C7SK();
                    c7sk.A01 = fbUserSession23;
                    c7sk.A00 = context;
                    c7sk.A04 = A0B(context);
                    c7sk.A03 = A0A(context);
                    c7sk.A05 = AbstractC93734aB.A0Z();
                    c7sk.A02 = AbstractC93734aB.A0d();
                    c7sk.A06 = AbstractC93734aB.A0e(context);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    web2MobileResetNotificationHandlerImplementation2.A02 = c7sk;
                    SimpleMessageNotification simpleMessageNotification = (SimpleMessageNotification) messagingNotification;
                    Intent intentA003 = ((C27398CuL) AbstractC272018e.A05(82165)).A00(context, "web2mobile_reset", null);
                    if (intentA003 != null) {
                        PendingIntent pendingIntentA023 = A02(intentA003, c7sk.A04, simpleMessageNotification, iIntValue);
                        PendingIntent pendingIntentA04 = A04(c7sk.A04, simpleMessageNotification, null, iIntValue);
                        C5V0 c5v0A028 = A0D(c7sk.A03).A02(context, fbUserSession23, simpleMessageNotification, 10233);
                        String str10 = simpleMessageNotification.A00;
                        if (str10 == null) {
                            str10 = "";
                        }
                        c5v0A028.A0J(str10);
                        C1518078k.A04(c5v0A028, c7sk.A05);
                        ((C1518078k) c5v0A028).A03 = 1;
                        c5v0A028.A07(2);
                        c5v0A028.A0M(true);
                        A0X(c5v0A028, c7sk.A05);
                        A0H(pendingIntentA04, pendingIntentA023, c5v0A028, c7sk.A02);
                        AnonymousClass531.A02(c5v0A028, c7sk.A06, simpleMessageNotification, null, 10233);
                    }
                    C18P.A18(c1ye);
                }
            }
            return;
        }
        if (c1517978j.A1q == null) {
            C1YE c1yeA0015 = C1517978j.A00(c1517978j, atomicInteger);
            c1yeA0015.A02("messaging.encryptedbackups.pinreset.notification.handler.EbPinResetNotificationHandlerImplementation");
            try {
                try {
                    C4H2 c4h219 = c1517978j.A02;
                    if (c4h219 == null || (boolBZU2 = c4h219.BZU("com.facebook.messaging.encryptedbackups.pinreset.notification.plugins.EncryptedbackupsPinresetNotificationKillSwitch")) == null) {
                        int i28 = C1Y5.A00;
                        zA002 = (C7WY.A00 != i28 || (bool2 = C7WY.A01) == null) ? C7WY.A00(c1yeA0015, atomicInteger, i28) : bool2.booleanValue();
                    } else {
                        zA002 = boolBZU2.booleanValue();
                    }
                    if (zA002) {
                        Context context19 = c1517978j.A00;
                        FbUserSession fbUserSession24 = c1517978j.A01;
                        C24750yX.A0H(context19, 1, fbUserSession24);
                        EbPinResetNotificationHandlerImplementation ebPinResetNotificationHandlerImplementation = new EbPinResetNotificationHandlerImplementation();
                        ebPinResetNotificationHandlerImplementation.A00 = context19;
                        ebPinResetNotificationHandlerImplementation.A01 = fbUserSession24;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c1517978j.A0T = ebPinResetNotificationHandlerImplementation;
                        obj2 = C1Y5.A02;
                    } else {
                        obj2 = C1Y5.A03;
                    }
                    c1517978j.A1q = obj2;
                    C18P.A17(c1yeA0015);
                } catch (Throwable th19) {
                    th = th19;
                    j = c1yeA0015.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i3 = -1763805368;
                    C0CT.A00(j, i3);
                    throw th;
                }
            } catch (Exception e26) {
                c1517978j.A1q = C1Y5.A03;
                throw e26;
            }
        }
        if (c1517978j.A1q != C1Y5.A03) {
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.encryptedbackups.pinreset.notification.handler.EbPinResetNotificationHandlerImplementation", "showNotification");
            EbPinResetNotificationHandlerImplementation ebPinResetNotificationHandlerImplementation2 = c1517978j.A0T;
            C24750yX.A0G(context, 0);
            AbstractC272018e.A05(147772);
            FbUserSession fbUserSession25 = ebPinResetNotificationHandlerImplementation2.A01;
            C24750yX.A0G(fbUserSession25, 1);
            C7SJ c7sj = new C7SJ();
            c7sj.A01 = fbUserSession25;
            c7sj.A00 = context;
            c7sj.A04 = A0B(context);
            c7sj.A03 = A0A(context);
            c7sj.A05 = AbstractC93734aB.A0Z();
            c7sj.A02 = AbstractC93734aB.A0d();
            c7sj.A06 = AbstractC93734aB.A0e(context);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ebPinResetNotificationHandlerImplementation2.A02 = c7sj;
            SimpleMessageNotification simpleMessageNotification2 = (SimpleMessageNotification) messagingNotification;
            Intent intentA0C4 = AbstractC93734aB.A0C();
            AbstractC93734aB.A1H(intentA0C4, "fb-messenger-secure://encrypted_backup/pin_reset");
            PendingIntent pendingIntentA024 = A02(intentA0C4, c7sj.A04, simpleMessageNotification2, iIntValue);
            PendingIntent pendingIntentA042 = A04(c7sj.A04, simpleMessageNotification2, null, iIntValue);
            C5V0 c5v0A029 = A0D(c7sj.A03).A02(context, fbUserSession25, simpleMessageNotification2, 10221);
            String str11 = simpleMessageNotification2.A00;
            if (str11 == null) {
                str11 = "";
            }
            c5v0A029.A0J(str11);
            C1518078k.A04(c5v0A029, c7sj.A05);
            ((C1518078k) c5v0A029).A03 = 1;
            c5v0A029.A07(2);
            c5v0A029.A0M(true);
            A0X(c5v0A029, c7sj.A05);
            A0H(pendingIntentA042, pendingIntentA024, c5v0A029, c7sj.A02);
            AnonymousClass531.A02(c5v0A029, c7sj.A06, simpleMessageNotification2, null, 10221);
            C18P.A18(c1ye);
        }
        return;
        C0CT.A00(j, i3);
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r6v27, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r6v32, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r6v9, types: [X.1YE] */
    public static void A0Q(Context context, FbUserSession fbUserSession, C7XN c7xn, MessagingNotification messagingNotification, int i, int i2) {
        long j;
        int i3;
        C1YE c1yeA00;
        boolean zA0F;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean zBooleanValue3;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        boolean zBooleanValue4;
        Boolean bool4;
        Object obj4;
        Boolean boolBZU4;
        boolean zBooleanValue5;
        Boolean bool5;
        Object obj5;
        Boolean boolBZU5;
        boolean zBooleanValue6;
        Boolean bool6;
        Object obj6;
        Boolean boolBZU6;
        boolean zBooleanValue7;
        Boolean bool7;
        Object obj7;
        Boolean boolBZU7;
        boolean zBooleanValue8;
        Boolean bool8;
        Object obj8;
        Boolean boolBZU8;
        boolean zBooleanValue9;
        Boolean bool9;
        Object obj9;
        Boolean boolBZU9;
        ThreadKey threadKey;
        String strValueOf;
        Intent intentPutExtra;
        List listA1H;
        String str;
        boolean zA00;
        Boolean bool10;
        Object obj10;
        Boolean boolBZU10;
        int iHashCode = i2;
        C1517978j c1517978j = c7xn.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1517978j.A12;
        c1ye.A05("orca.notify.handler.MessagingNotificationHandlerInterfaceSpec", "showNotification");
        C1YE c1ye2 = fbUserSession;
        try {
            try {
                try {
                    if (i == 10134) {
                        if (c1517978j.A1k == null) {
                            C1YE c1yeA002 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            String strA00 = AbstractC165597oP.A00(84);
                            c1yeA002.A02("messaging.communitymessaging.notify.communityrequesttojoin.handler.JoinRequestAddedNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h2 = c1517978j.A02;
                                    if (c4h2 == null || (boolBZU10 = c4h2.BZU(strA00)) == null) {
                                        int i4 = C1Y5.A00;
                                        zA00 = (T8n.A00 != i4 || (bool10 = T8n.A01) == null) ? T8n.A00(c1yeA002, atomicIntegerA15, i4) : bool10.booleanValue();
                                    } else {
                                        zA00 = boolBZU10.booleanValue();
                                    }
                                    if (zA00) {
                                        c1517978j.A0N = new JoinRequestAddedNotificationHandlerImplementation();
                                        obj10 = C1Y5.A02;
                                    } else {
                                        obj10 = C1Y5.A03;
                                    }
                                    c1517978j.A1k = obj10;
                                    C18P.A17(c1yeA002);
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1yeA002.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i3 = -1763805368;
                                    C0CT.A00(j, i3);
                                    throw th;
                                }
                            } catch (Exception e) {
                                c1517978j.A1k = C1Y5.A03;
                                throw e;
                            }
                        }
                        if (c1517978j.A1k != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communityrequesttojoin.handler.JoinRequestAddedNotificationHandlerImplementation", "showNotification");
                            JoinRequestAddedNotificationHandlerImplementation joinRequestAddedNotificationHandlerImplementation = c1517978j.A0N;
                            AbstractC93754aD.A1L(context, c1ye2);
                            joinRequestAddedNotificationHandlerImplementation.A00 = (GBE) AbstractC272018e.A05(83077);
                            joinRequestAddedNotificationHandlerImplementation.A01 = (C126775xz) AbstractC272018e.A07(context, 100516);
                            MessengerCommunityChatJoinRequestAddedNotification messengerCommunityChatJoinRequestAddedNotification = (MessengerCommunityChatJoinRequestAddedNotification) messagingNotification;
                            GBE gbe = joinRequestAddedNotificationHandlerImplementation.A00;
                            if (gbe == null) {
                                C24750yX.A0O("delegate");
                                throw C0RU.createAndThrow();
                            }
                            C0M4 c0m4 = joinRequestAddedNotificationHandlerImplementation.A03.A00;
                            C27618Cyj c27618Cyj = (C27618Cyj) c0m4.get();
                            String str2 = messengerCommunityChatJoinRequestAddedNotification.A02;
                            if (!c27618Cyj.A00(c1ye2, Long.parseLong(str2)) || (str = messengerCommunityChatJoinRequestAddedNotification.A04) == null) {
                                threadKey = messengerCommunityChatJoinRequestAddedNotification.A00;
                                strValueOf = String.valueOf(threadKey);
                            } else {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                threadKey = messengerCommunityChatJoinRequestAddedNotification.A00;
                                sbA0k.append(threadKey);
                                sbA0k.append(':');
                                strValueOf = AnonymousClass001.A0e(str, sbA0k);
                            }
                            if (threadKey == null || !((C27618Cyj) c0m4.get()).A00(c1ye2, Long.parseLong(str2))) {
                                intentPutExtra = AbstractC93744aC.A04(A05(), AbstractC165597oP.A00(38)).putExtra(AbstractC165597oP.A00(19), threadKey).putExtra("start_fragment", 1001);
                            } else {
                                C273418w.A0G(joinRequestAddedNotificationHandlerImplementation.A02);
                                String str3 = messengerCommunityChatJoinRequestAddedNotification.A01;
                                Uri.Builder builderBuildUpon = AbstractC93734aB.A0H("fb-messenger://community").buildUpon();
                                builderBuildUpon.appendQueryParameter("thread_key", threadKey.toString());
                                builderBuildUpon.appendQueryParameter("group_id", str2);
                                builderBuildUpon.appendQueryParameter("community_id", str3);
                                AbstractC93764aE.A0n(builderBuildUpon, AbstractC76793hO.A00(608), "true", "notification");
                                intentPutExtra = AbstractC93754aD.A0D(builderBuildUpon, "com.facebook.orca.notify.SECURE_VIEW");
                            }
                            Intent intentPutExtra2 = intentPutExtra.putExtra("jewel_dedup_id", messengerCommunityChatJoinRequestAddedNotification.A03);
                            C24750yX.A0F(intentPutExtra2);
                            String str4 = messengerCommunityChatJoinRequestAddedNotification.A04;
                            if (threadKey == null || str4 == null) {
                                listA1H = null;
                            } else {
                                String string = context.getString(2132024535);
                                HashMap mapA03 = messengerCommunityChatJoinRequestAddedNotification.A03();
                                String str5 = messengerCommunityChatJoinRequestAddedNotification.A01;
                                listA1H = AbstractC16250gj.A1H(new C125735vu(JoinRequestAddedNotificationHandlerImplementation.A00(messengerCommunityChatJoinRequestAddedNotification, joinRequestAddedNotificationHandlerImplementation, threadKey, str4, str5, str2, mapA03, iHashCode, true), (IconCompat) null, string), new C125735vu(JoinRequestAddedNotificationHandlerImplementation.A00(messengerCommunityChatJoinRequestAddedNotification, joinRequestAddedNotificationHandlerImplementation, threadKey, str4, str5, str2, messengerCommunityChatJoinRequestAddedNotification.A03(), iHashCode, false), (IconCompat) null, context.getString(2132024536)));
                            }
                            gbe.A00(context, intentPutExtra2, null, fbUserSession, messengerCommunityChatJoinRequestAddedNotification, strValueOf, listA1H, i2);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 10079) {
                        if (c1517978j.A1e == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            c1yeA00.A02("messaging.communitymessaging.notify.communitychatmentionsandreplies.handler.CommunityChatMentionsAndRepliesNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h22 = c1517978j.A02;
                                    if (c4h22 == null || (boolBZU9 = c4h22.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communitychatmentionsandreplies.CommunitymessagingNotifyCommunitychatmentionsandrepliesKillSwitch")) == null) {
                                        int i5 = C1Y5.A00;
                                        int i6 = C7NZ.A00;
                                        if (i6 != i5 || (bool9 = C7NZ.A01) == null) {
                                            if (C7NZ.A01 == null || i6 != i5) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaging.communitymessaging.notify.communitychatmentionsandreplies.CommunitymessagingNotifyCommunitychatmentionsandrepliesKillSwitch");
                                                try {
                                                    try {
                                                        C7NZ.A01 = true;
                                                        C7NZ.A00 = i5;
                                                    } catch (Exception e2) {
                                                        throw e2;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue9 = C7NZ.A01.booleanValue();
                                        } else {
                                            zBooleanValue9 = bool9.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue9 = boolBZU9.booleanValue();
                                    }
                                    if (zBooleanValue9) {
                                        Context context2 = c1517978j.A00;
                                        C24750yX.A0G(context2, 1);
                                        CommunityChatMentionsAndRepliesNotificationHandlerImplementation communityChatMentionsAndRepliesNotificationHandlerImplementation = new CommunityChatMentionsAndRepliesNotificationHandlerImplementation();
                                        communityChatMentionsAndRepliesNotificationHandlerImplementation.A00 = context2;
                                        communityChatMentionsAndRepliesNotificationHandlerImplementation.A01 = C273318u.A01(context2, 98816);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0H = communityChatMentionsAndRepliesNotificationHandlerImplementation;
                                        obj9 = C1Y5.A02;
                                    } else {
                                        obj9 = C1Y5.A03;
                                    }
                                    c1517978j.A1e = obj9;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e3) {
                                    c1517978j.A1e = C1Y5.A03;
                                    throw e3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1e != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communitychatmentionsandreplies.handler.CommunityChatMentionsAndRepliesNotificationHandlerImplementation", "showNotification");
                            CommunityChatMentionsAndRepliesNotificationHandlerImplementation communityChatMentionsAndRepliesNotificationHandlerImplementation2 = c1517978j.A0H;
                            AbstractC93754aD.A1L(context, c1ye2);
                            C32735FaS c32735FaS = (C32735FaS) C273418w.A0D(communityChatMentionsAndRepliesNotificationHandlerImplementation2.A01);
                            MessengerCommunityChatMentionsAndRepliesNotification messengerCommunityChatMentionsAndRepliesNotification = (MessengerCommunityChatMentionsAndRepliesNotification) messagingNotification;
                            C24750yX.A0G(messengerCommunityChatMentionsAndRepliesNotification, 1);
                            GRf gRf = (GRf) C273418w.A0D(c32735FaS.A04);
                            ThreadKey threadKey2 = messengerCommunityChatMentionsAndRepliesNotification.A01;
                            if (!gRf.A06(threadKey2)) {
                                boolean zA1X = C18N.A1X(C273418w.A09(c32735FaS.A03), 36323058114252621L);
                                if (!zA1X) {
                                    iHashCode = messengerCommunityChatMentionsAndRepliesNotification.A07.hashCode();
                                }
                                String strA03 = C24750yX.A03(threadKey2);
                                if (zA1X) {
                                    strA03 = AbstractC10760Rg.A0P(strA03, '_', messengerCommunityChatMentionsAndRepliesNotification.A07.hashCode());
                                }
                                C122035or c122035orA0V = AbstractC93754aD.A0V(c32735FaS.A02);
                                String str6 = messengerCommunityChatMentionsAndRepliesNotification.A02;
                                String str7 = messengerCommunityChatMentionsAndRepliesNotification.A04;
                                Intent intentA06 = c122035orA0V.A06(threadKey2, str6, str7, "notification");
                                intentA06.putExtra("prefer_chat_if_possible", false);
                                A0U(intentA06, str6, str7);
                                C273418w.A0G(c32735FaS.A04);
                                A0T(intentA06, messengerCommunityChatMentionsAndRepliesNotification, "notification", null);
                                intentA06.putExtra("community_home", messengerCommunityChatMentionsAndRepliesNotification.A00);
                                ((GBE) C273418w.A0D(c32735FaS.A01)).A00(context, intentA06, null, c1ye2, messengerCommunityChatMentionsAndRepliesNotification, strA03, null, iHashCode);
                            }
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 26670) {
                        if (c1517978j.A1R == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                c1yeA00.A02("messaging.afs.messengerafscancelincomplete.handler.MessengerAFSCancelationIncompleteNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h23 = c1517978j.A02;
                                    if (c4h23 == null || (boolBZU8 = c4h23.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafscancelincomplete.MessengerAFSCancelationIncompleteKillSwitch")) == null) {
                                        int i7 = C1Y5.A00;
                                        int i8 = AbstractC155587Of.A00;
                                        if (i8 != i7 || (bool8 = AbstractC155587Of.A01) == null) {
                                            if (AbstractC155587Of.A01 == null || i8 != i7) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafscancelincomplete.MessengerAFSCancelationIncompleteKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155587Of.A01 = true;
                                                        AbstractC155587Of.A00 = i7;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e4) {
                                                    throw e4;
                                                }
                                            }
                                            zBooleanValue8 = AbstractC155587Of.A01.booleanValue();
                                        } else {
                                            zBooleanValue8 = bool8.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue8 = boolBZU8.booleanValue();
                                    }
                                    if (zBooleanValue8) {
                                        Context context3 = c1517978j.A00;
                                        FbUserSession fbUserSession2 = c1517978j.A01;
                                        C24750yX.A0H(context3, 1, fbUserSession2);
                                        C0108xa44eead3 c0108xa44eead3 = new C0108xa44eead3();
                                        c0108xa44eead3.A00 = context3;
                                        c0108xa44eead3.A01 = fbUserSession2;
                                        c0108xa44eead3.A04 = A0B(context3);
                                        c0108xa44eead3.A03 = A0A(context3);
                                        c0108xa44eead3.A05 = AbstractC93734aB.A0Z();
                                        c0108xa44eead3.A02 = AbstractC93734aB.A0d();
                                        c0108xa44eead3.A06 = AbstractC93734aB.A0e(context3);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A04 = c0108xa44eead3;
                                        obj8 = C1Y5.A02;
                                    } else {
                                        obj8 = C1Y5.A03;
                                    }
                                    c1517978j.A1R = obj8;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e5) {
                                    c1517978j.A1R = C1Y5.A03;
                                    throw e5;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1R != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafscancelincomplete.handler.MessengerAFSCancelationIncompleteNotificationHandlerImplementation", "showNotification");
                            C0108xa44eead3 c0108xa44eead32 = c1517978j.A04;
                            MessengerAFSCancelationIncompleteNotification messengerAFSCancelationIncompleteNotification = (MessengerAFSCancelationIncompleteNotification) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA02 = A02(A07("fb-messenger://fxcal/settings/individual_setting?entrypoint=afs_cancellation_incomplete_notification&node_identifier=afs"), c0108xa44eead32.A04, messengerAFSCancelationIncompleteNotification, iHashCode);
                            PendingIntent pendingIntentA04 = A04(c0108xa44eead32.A04, messengerAFSCancelationIncompleteNotification, null, iHashCode);
                            C5V0 c5v0A02 = A0D(c0108xa44eead32.A03).A02(context, c0108xa44eead32.A01, messengerAFSCancelationIncompleteNotification, 26670);
                            c5v0A02.A0K(messengerAFSCancelationIncompleteNotification.A02);
                            c5v0A02.A0J(messengerAFSCancelationIncompleteNotification.A01);
                            c5v0A02.A0L(messengerAFSCancelationIncompleteNotification.A03);
                            A0W(c5v0A02, c0108xa44eead32.A05);
                            A0X(c5v0A02, c0108xa44eead32.A05);
                            A0H(pendingIntentA04, pendingIntentA02, c5v0A02, c0108xa44eead32.A02);
                            AnonymousClass531.A02(c5v0A02, c0108xa44eead32.A06, messengerAFSCancelationIncompleteNotification, null, 26670);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 26376) {
                        if (c1517978j.A1X == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                c1yeA00.A02("messaging.afs.messengerafssubscriptioncanceleddevicesettings.handler.MessengerAFSSubscriptionCanceledDeviceSettingsNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h24 = c1517978j.A02;
                                    if (c4h24 == null || (boolBZU7 = c4h24.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafssubscriptioncanceleddevicesettings.MessengerAFSSubscriptionCanceledDeviceSettingsKillSwitch")) == null) {
                                        int i9 = C1Y5.A00;
                                        int i10 = AbstractC155647Ol.A00;
                                        if (i10 != i9 || (bool7 = AbstractC155647Ol.A01) == null) {
                                            if (AbstractC155647Ol.A01 == null || i10 != i9) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafssubscriptioncanceleddevicesettings.MessengerAFSSubscriptionCanceledDeviceSettingsKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155647Ol.A01 = true;
                                                        AbstractC155647Ol.A00 = i9;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e6) {
                                                    throw e6;
                                                }
                                            }
                                            zBooleanValue7 = AbstractC155647Ol.A01.booleanValue();
                                        } else {
                                            zBooleanValue7 = bool7.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue7 = boolBZU7.booleanValue();
                                    }
                                    if (zBooleanValue7) {
                                        Context context4 = c1517978j.A00;
                                        FbUserSession fbUserSession3 = c1517978j.A01;
                                        C24750yX.A0H(context4, 1, fbUserSession3);
                                        C0116xdabf6127 c0116xdabf6127 = new C0116xdabf6127();
                                        c0116xdabf6127.A00 = context4;
                                        c0116xdabf6127.A01 = fbUserSession3;
                                        c0116xdabf6127.A04 = A0B(context4);
                                        c0116xdabf6127.A03 = A0A(context4);
                                        c0116xdabf6127.A05 = AbstractC93734aB.A0Z();
                                        c0116xdabf6127.A02 = AbstractC93734aB.A0d();
                                        c0116xdabf6127.A06 = AbstractC93734aB.A0e(context4);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0A = c0116xdabf6127;
                                        obj7 = C1Y5.A02;
                                    } else {
                                        obj7 = C1Y5.A03;
                                    }
                                    c1517978j.A1X = obj7;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e7) {
                                    c1517978j.A1X = C1Y5.A03;
                                    throw e7;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1X != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafssubscriptioncanceleddevicesettings.handler.MessengerAFSSubscriptionCanceledDeviceSettingsNotificationHandlerImplementation", "showNotification");
                            C0116xdabf6127 c0116xdabf61272 = c1517978j.A0A;
                            MessengerAFSCanceledDSNotification messengerAFSCanceledDSNotification = (MessengerAFSCanceledDSNotification) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA022 = A02(A07("fb-messenger://fxcal/settings/individual_setting?entrypoint=afs_canceled_ds_notification&node_identifier=afs"), c0116xdabf61272.A04, messengerAFSCanceledDSNotification, iHashCode);
                            PendingIntent pendingIntentA042 = A04(c0116xdabf61272.A04, messengerAFSCanceledDSNotification, null, iHashCode);
                            C5V0 c5v0A022 = A0D(c0116xdabf61272.A03).A02(context, c0116xdabf61272.A01, messengerAFSCanceledDSNotification, 26376);
                            c5v0A022.A0K(messengerAFSCanceledDSNotification.A02);
                            c5v0A022.A0J(messengerAFSCanceledDSNotification.A01);
                            c5v0A022.A0L(messengerAFSCanceledDSNotification.A03);
                            A0W(c5v0A022, c0116xdabf61272.A05);
                            A0X(c5v0A022, c0116xdabf61272.A05);
                            A0H(pendingIntentA042, pendingIntentA022, c5v0A022, c0116xdabf61272.A02);
                            AnonymousClass531.A02(c5v0A022, c0116xdabf61272.A06, messengerAFSCanceledDSNotification, null, 26376);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 26780) {
                        if (c1517978j.A1S == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            c1yeA00.A02("messaging.afs.messengerafslinkingbothsubscribed.handler.MessengerAFSLinkingBothSubscribedNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h25 = c1517978j.A02;
                                    if (c4h25 == null || (boolBZU6 = c4h25.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafslinkingbothsubscribed.MessengerAFSLinkingBothSubscribedKillSwitch")) == null) {
                                        int i11 = C1Y5.A00;
                                        int i12 = AbstractC155597Og.A00;
                                        if (i12 != i11 || (bool6 = AbstractC155597Og.A01) == null) {
                                            if (AbstractC155597Og.A01 == null || i12 != i11) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafslinkingbothsubscribed.MessengerAFSLinkingBothSubscribedKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155597Og.A01 = true;
                                                        AbstractC155597Og.A00 = i11;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e8) {
                                                    throw e8;
                                                }
                                            }
                                            zBooleanValue6 = AbstractC155597Og.A01.booleanValue();
                                        } else {
                                            zBooleanValue6 = bool6.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue6 = boolBZU6.booleanValue();
                                    }
                                    if (zBooleanValue6) {
                                        Context context5 = c1517978j.A00;
                                        FbUserSession fbUserSession4 = c1517978j.A01;
                                        C24750yX.A0H(context5, 1, fbUserSession4);
                                        C0109x15b76a09 c0109x15b76a09 = new C0109x15b76a09();
                                        c0109x15b76a09.A00 = context5;
                                        c0109x15b76a09.A01 = fbUserSession4;
                                        c0109x15b76a09.A04 = A0B(context5);
                                        c0109x15b76a09.A03 = A0A(context5);
                                        c0109x15b76a09.A05 = AbstractC93734aB.A0Z();
                                        c0109x15b76a09.A02 = AbstractC93734aB.A0d();
                                        c0109x15b76a09.A06 = AbstractC93734aB.A0e(context5);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A05 = c0109x15b76a09;
                                        obj6 = C1Y5.A02;
                                    } else {
                                        obj6 = C1Y5.A03;
                                    }
                                    c1517978j.A1S = obj6;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e9) {
                                    c1517978j.A1S = C1Y5.A03;
                                    throw e9;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1S != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafslinkingbothsubscribed.handler.MessengerAFSLinkingBothSubscribedNotificationHandlerImplementation", "showNotification");
                            C0109x15b76a09 c0109x15b76a092 = c1517978j.A05;
                            MessengerAFSLinkingBothSubscribedNotification messengerAFSLinkingBothSubscribedNotification = (MessengerAFSLinkingBothSubscribedNotification) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA023 = A02(A07(C7W2.A00), c0109x15b76a092.A04, messengerAFSLinkingBothSubscribedNotification, iHashCode);
                            PendingIntent pendingIntentA043 = A04(c0109x15b76a092.A04, messengerAFSLinkingBothSubscribedNotification, null, iHashCode);
                            C5V0 c5v0A023 = A0D(c0109x15b76a092.A03).A02(context, c0109x15b76a092.A01, messengerAFSLinkingBothSubscribedNotification, 26780);
                            c5v0A023.A0K(messengerAFSLinkingBothSubscribedNotification.A02);
                            c5v0A023.A0J(messengerAFSLinkingBothSubscribedNotification.A01);
                            c5v0A023.A0L(messengerAFSLinkingBothSubscribedNotification.A03);
                            A0W(c5v0A023, c0109x15b76a092.A05);
                            A0X(c5v0A023, c0109x15b76a092.A05);
                            A0H(pendingIntentA043, pendingIntentA023, c5v0A023, c0109x15b76a092.A02);
                            AnonymousClass531.A02(c5v0A023, c0109x15b76a092.A06, messengerAFSLinkingBothSubscribedNotification, null, 26780);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 29853) {
                        if (c1517978j.A1W == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            c1yeA00.A02("messaging.afs.messengerafsstandardunlinking.handler.MessengerAFSStandardUnlinkingNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h26 = c1517978j.A02;
                                    if (c4h26 == null || (boolBZU5 = c4h26.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafsstandardunlinking.MessengerAFSStandardUnlinkingKillSwitch")) == null) {
                                        int i13 = C1Y5.A00;
                                        int i14 = AbstractC155637Ok.A00;
                                        if (i14 != i13 || (bool5 = AbstractC155637Ok.A01) == null) {
                                            if (AbstractC155637Ok.A01 == null || i14 != i13) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafsstandardunlinking.MessengerAFSStandardUnlinkingKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155637Ok.A01 = true;
                                                        AbstractC155637Ok.A00 = i13;
                                                        c1yeA00.A01();
                                                    } catch (Exception e10) {
                                                        throw e10;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue5 = AbstractC155637Ok.A01.booleanValue();
                                        } else {
                                            zBooleanValue5 = bool5.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue5 = boolBZU5.booleanValue();
                                    }
                                    if (zBooleanValue5) {
                                        Context context6 = c1517978j.A00;
                                        FbUserSession fbUserSession5 = c1517978j.A01;
                                        C24750yX.A0H(context6, 1, fbUserSession5);
                                        MessengerAFSStandardUnlinkingNotificationHandlerImplementation messengerAFSStandardUnlinkingNotificationHandlerImplementation = new MessengerAFSStandardUnlinkingNotificationHandlerImplementation();
                                        messengerAFSStandardUnlinkingNotificationHandlerImplementation.A00 = context6;
                                        messengerAFSStandardUnlinkingNotificationHandlerImplementation.A01 = fbUserSession5;
                                        messengerAFSStandardUnlinkingNotificationHandlerImplementation.A04 = A0B(context6);
                                        messengerAFSStandardUnlinkingNotificationHandlerImplementation.A03 = A0A(context6);
                                        messengerAFSStandardUnlinkingNotificationHandlerImplementation.A05 = AbstractC93734aB.A0Z();
                                        messengerAFSStandardUnlinkingNotificationHandlerImplementation.A02 = AbstractC93734aB.A0d();
                                        messengerAFSStandardUnlinkingNotificationHandlerImplementation.A06 = AbstractC93734aB.A0e(context6);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A09 = messengerAFSStandardUnlinkingNotificationHandlerImplementation;
                                        obj5 = C1Y5.A02;
                                    } else {
                                        obj5 = C1Y5.A03;
                                    }
                                    c1517978j.A1W = obj5;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e11) {
                                    c1517978j.A1W = C1Y5.A03;
                                    throw e11;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1W != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafsstandardunlinking.handler.MessengerAFSStandardUnlinkingNotificationHandlerImplementation", "showNotification");
                            MessengerAFSStandardUnlinkingNotificationHandlerImplementation messengerAFSStandardUnlinkingNotificationHandlerImplementation2 = c1517978j.A09;
                            MessengerAFSStandardUnlinkingNotification messengerAFSStandardUnlinkingNotification = (MessengerAFSStandardUnlinkingNotification) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA024 = A02(A07("fb-messenger://fxcal/settings/individual_setting?entrypoint=notification&node_identifier=ad_preferences"), messengerAFSStandardUnlinkingNotificationHandlerImplementation2.A04, messengerAFSStandardUnlinkingNotification, iHashCode);
                            PendingIntent pendingIntentA044 = A04(messengerAFSStandardUnlinkingNotificationHandlerImplementation2.A04, messengerAFSStandardUnlinkingNotification, null, iHashCode);
                            C5V0 c5v0A024 = A0D(messengerAFSStandardUnlinkingNotificationHandlerImplementation2.A03).A02(context, messengerAFSStandardUnlinkingNotificationHandlerImplementation2.A01, messengerAFSStandardUnlinkingNotification, 29853);
                            c5v0A024.A0K(messengerAFSStandardUnlinkingNotification.A02);
                            c5v0A024.A0J(messengerAFSStandardUnlinkingNotification.A01);
                            c5v0A024.A0L(messengerAFSStandardUnlinkingNotification.A03);
                            A0W(c5v0A024, messengerAFSStandardUnlinkingNotificationHandlerImplementation2.A05);
                            A0X(c5v0A024, messengerAFSStandardUnlinkingNotificationHandlerImplementation2.A05);
                            A0H(pendingIntentA044, pendingIntentA024, c5v0A024, messengerAFSStandardUnlinkingNotificationHandlerImplementation2.A02);
                            AnonymousClass531.A02(c5v0A024, messengerAFSStandardUnlinkingNotificationHandlerImplementation2.A06, messengerAFSStandardUnlinkingNotification, null, 29853);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 30512) {
                        if (c1517978j.A1V == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                c1yeA00.A02("messaging.afs.messengerafsmultiplesubscriptionvariablepricing.handler.MessengerAFSMultipleSubscriptionVariablePricingNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h27 = c1517978j.A02;
                                    if (c4h27 == null || (boolBZU4 = c4h27.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafsmultiplesubscriptionvariablepricing.MessengerAFSMultipleSubscriptionVariablePricingKillSwitch")) == null) {
                                        int i15 = C1Y5.A00;
                                        int i16 = AbstractC155627Oj.A00;
                                        if (i16 != i15 || (bool4 = AbstractC155627Oj.A01) == null) {
                                            if (AbstractC155627Oj.A01 == null || i16 != i15) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafsmultiplesubscriptionvariablepricing.MessengerAFSMultipleSubscriptionVariablePricingKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155627Oj.A01 = true;
                                                        AbstractC155627Oj.A00 = i15;
                                                        c1yeA00.A01();
                                                    } catch (Exception e12) {
                                                        throw e12;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue4 = AbstractC155627Oj.A01.booleanValue();
                                        } else {
                                            zBooleanValue4 = bool4.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue4 = boolBZU4.booleanValue();
                                    }
                                    if (zBooleanValue4) {
                                        Context context7 = c1517978j.A00;
                                        FbUserSession fbUserSession6 = c1517978j.A01;
                                        C24750yX.A0H(context7, 1, fbUserSession6);
                                        C0114xfedca9ef c0114xfedca9ef = new C0114xfedca9ef();
                                        c0114xfedca9ef.A00 = context7;
                                        c0114xfedca9ef.A01 = fbUserSession6;
                                        c0114xfedca9ef.A04 = A0B(context7);
                                        c0114xfedca9ef.A03 = A0A(context7);
                                        c0114xfedca9ef.A05 = AbstractC93734aB.A0Z();
                                        c0114xfedca9ef.A02 = AbstractC93734aB.A0d();
                                        c0114xfedca9ef.A06 = AbstractC93734aB.A0e(context7);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A08 = c0114xfedca9ef;
                                        obj4 = C1Y5.A02;
                                    } else {
                                        obj4 = C1Y5.A03;
                                    }
                                    c1517978j.A1V = obj4;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e13) {
                                    c1517978j.A1V = C1Y5.A03;
                                    throw e13;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1V != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafsmultiplesubscriptionvariablepricing.handler.MessengerAFSMultipleSubscriptionVariablePricingNotificationHandlerImplementation", "showNotification");
                            C0114xfedca9ef c0114xfedca9ef2 = c1517978j.A08;
                            MessengerAFSMultipleSubscriptionVariablePricingNotification messengerAFSMultipleSubscriptionVariablePricingNotification = (MessengerAFSMultipleSubscriptionVariablePricingNotification) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA025 = A02(A07("fb-messenger://fxcal/settings/individual_setting?entrypoint=notification&node_identifier=ad_preferences"), c0114xfedca9ef2.A04, messengerAFSMultipleSubscriptionVariablePricingNotification, iHashCode);
                            PendingIntent pendingIntentA045 = A04(c0114xfedca9ef2.A04, messengerAFSMultipleSubscriptionVariablePricingNotification, null, iHashCode);
                            C5V0 c5v0A025 = A0D(c0114xfedca9ef2.A03).A02(context, c0114xfedca9ef2.A01, messengerAFSMultipleSubscriptionVariablePricingNotification, 30512);
                            c5v0A025.A0K(messengerAFSMultipleSubscriptionVariablePricingNotification.A02);
                            c5v0A025.A0J(messengerAFSMultipleSubscriptionVariablePricingNotification.A01);
                            c5v0A025.A0L(messengerAFSMultipleSubscriptionVariablePricingNotification.A03);
                            A0W(c5v0A025, c0114xfedca9ef2.A05);
                            A0X(c5v0A025, c0114xfedca9ef2.A05);
                            A0H(pendingIntentA045, pendingIntentA025, c5v0A025, c0114xfedca9ef2.A02);
                            AnonymousClass531.A02(c5v0A025, c0114xfedca9ef2.A06, messengerAFSMultipleSubscriptionVariablePricingNotification, null, 30512);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 30947) {
                        if (c1517978j.A1Z == null) {
                            try {
                                c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                c1yeA00.A02("messaging.afs.messengerafsupgradedevicesetting.handler.MessengerAFSUpgradeDeviceSettingNotificationHandlerImplementation");
                                try {
                                    C4H2 c4h28 = c1517978j.A02;
                                    if (c4h28 == null || (boolBZU3 = c4h28.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafsupgradedevicesetting.MessengerAFSUpgradeDeviceSettingKillSwitch")) == null) {
                                        int i17 = C1Y5.A00;
                                        int i18 = AbstractC155667On.A00;
                                        if (i18 != i17 || (bool3 = AbstractC155667On.A01) == null) {
                                            if (AbstractC155667On.A01 == null || i18 != i17) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafsupgradedevicesetting.MessengerAFSUpgradeDeviceSettingKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155667On.A01 = true;
                                                        AbstractC155667On.A00 = i17;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e14) {
                                                    throw e14;
                                                }
                                            }
                                            zBooleanValue3 = AbstractC155667On.A01.booleanValue();
                                        } else {
                                            zBooleanValue3 = bool3.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue3 = boolBZU3.booleanValue();
                                    }
                                    if (zBooleanValue3) {
                                        Context context8 = c1517978j.A00;
                                        FbUserSession fbUserSession7 = c1517978j.A01;
                                        C24750yX.A0H(context8, 1, fbUserSession7);
                                        C0120xaa8f8078 c0120xaa8f8078 = new C0120xaa8f8078();
                                        c0120xaa8f8078.A00 = context8;
                                        c0120xaa8f8078.A01 = fbUserSession7;
                                        c0120xaa8f8078.A04 = A0B(context8);
                                        c0120xaa8f8078.A03 = A0A(context8);
                                        c0120xaa8f8078.A05 = AbstractC93734aB.A0Z();
                                        c0120xaa8f8078.A02 = AbstractC93734aB.A0d();
                                        c0120xaa8f8078.A06 = AbstractC93734aB.A0e(context8);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0C = c0120xaa8f8078;
                                        obj3 = C1Y5.A02;
                                    } else {
                                        obj3 = C1Y5.A03;
                                    }
                                    c1517978j.A1Z = obj3;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e15) {
                                    c1517978j.A1Z = C1Y5.A03;
                                    throw e15;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1Z != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafsupgradedevicesetting.handler.MessengerAFSUpgradeDeviceSettingNotificationHandlerImplementation", "showNotification");
                            C0120xaa8f8078 c0120xaa8f80782 = c1517978j.A0C;
                            MessengerAFSUpgradeDeviceSettingNotification messengerAFSUpgradeDeviceSettingNotification = (MessengerAFSUpgradeDeviceSettingNotification) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA026 = A02(A07("fb-messenger://fxcal/settings/individual_setting?entrypoint=notification&node_identifier=ad_preferences"), c0120xaa8f80782.A04, messengerAFSUpgradeDeviceSettingNotification, iHashCode);
                            PendingIntent pendingIntentA046 = A04(c0120xaa8f80782.A04, messengerAFSUpgradeDeviceSettingNotification, null, iHashCode);
                            C5V0 c5v0A026 = A0D(c0120xaa8f80782.A03).A02(context, c0120xaa8f80782.A01, messengerAFSUpgradeDeviceSettingNotification, 30947);
                            c5v0A026.A0K(messengerAFSUpgradeDeviceSettingNotification.A02);
                            c5v0A026.A0J(messengerAFSUpgradeDeviceSettingNotification.A01);
                            c5v0A026.A0L(messengerAFSUpgradeDeviceSettingNotification.A03);
                            A0W(c5v0A026, c0120xaa8f80782.A05);
                            A0X(c5v0A026, c0120xaa8f80782.A05);
                            A0H(pendingIntentA046, pendingIntentA026, c5v0A026, c0120xaa8f80782.A02);
                            AnonymousClass531.A02(c5v0A026, c0120xaa8f80782.A06, messengerAFSUpgradeDeviceSettingNotification, null, 30947);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i == 27085) {
                        if (c1517978j.A1a == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            c1yeA00.A02("messaging.afs.messengerafsyouthshouldcancelsubscription.handler.MessengerAFSYouthShouldCancelSubscriptionNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h29 = c1517978j.A02;
                                    if (c4h29 == null || (boolBZU2 = c4h29.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafsyouthshouldcancelsubscription.MessengerAFSYouthShouldCancelSubscriptionKillSwitch")) == null) {
                                        int i19 = C1Y5.A00;
                                        int i20 = AbstractC155677Oo.A00;
                                        if (i20 != i19 || (bool2 = AbstractC155677Oo.A01) == null) {
                                            if (AbstractC155677Oo.A01 == null || i20 != i19) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafsyouthshouldcancelsubscription.MessengerAFSYouthShouldCancelSubscriptionKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC155677Oo.A01 = true;
                                                        AbstractC155677Oo.A00 = i19;
                                                        c1yeA00.A01();
                                                    } finally {
                                                    }
                                                } catch (Exception e16) {
                                                    throw e16;
                                                }
                                            }
                                            zBooleanValue2 = AbstractC155677Oo.A01.booleanValue();
                                        } else {
                                            zBooleanValue2 = bool2.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU2.booleanValue();
                                    }
                                    if (zBooleanValue2) {
                                        Context context9 = c1517978j.A00;
                                        FbUserSession fbUserSession8 = c1517978j.A01;
                                        C24750yX.A0H(context9, 1, fbUserSession8);
                                        C0121x6e41070f c0121x6e41070f = new C0121x6e41070f();
                                        c0121x6e41070f.A00 = context9;
                                        c0121x6e41070f.A01 = fbUserSession8;
                                        c0121x6e41070f.A04 = A0B(context9);
                                        c0121x6e41070f.A03 = A0A(context9);
                                        c0121x6e41070f.A05 = AbstractC93734aB.A0Z();
                                        c0121x6e41070f.A02 = AbstractC93734aB.A0d();
                                        c0121x6e41070f.A06 = AbstractC93734aB.A0e(context9);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0D = c0121x6e41070f;
                                        obj2 = C1Y5.A02;
                                    } else {
                                        obj2 = C1Y5.A03;
                                    }
                                    c1517978j.A1a = obj2;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e17) {
                                    c1517978j.A1a = C1Y5.A03;
                                    throw e17;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i3 = -1763805368;
                                C0CT.A00(j, i3);
                                throw th;
                            }
                        }
                        if (c1517978j.A1a != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.afs.messengerafsyouthshouldcancelsubscription.handler.MessengerAFSYouthShouldCancelSubscriptionNotificationHandlerImplementation", "showNotification");
                            C0121x6e41070f c0121x6e41070f2 = c1517978j.A0D;
                            MessengerAFSYouthShouldCancelSubscriptionNotification messengerAFSYouthShouldCancelSubscriptionNotification = (MessengerAFSYouthShouldCancelSubscriptionNotification) A0F(messagingNotification, context);
                            PendingIntent pendingIntentA027 = A02(A07(C7W2.A00), c0121x6e41070f2.A04, messengerAFSYouthShouldCancelSubscriptionNotification, iHashCode);
                            PendingIntent pendingIntentA047 = A04(c0121x6e41070f2.A04, messengerAFSYouthShouldCancelSubscriptionNotification, null, iHashCode);
                            C5V0 c5v0A027 = A0D(c0121x6e41070f2.A03).A02(context, c0121x6e41070f2.A01, messengerAFSYouthShouldCancelSubscriptionNotification, 27085);
                            c5v0A027.A0K(messengerAFSYouthShouldCancelSubscriptionNotification.A02);
                            c5v0A027.A0J(messengerAFSYouthShouldCancelSubscriptionNotification.A01);
                            c5v0A027.A0L(messengerAFSYouthShouldCancelSubscriptionNotification.A03);
                            A0W(c5v0A027, c0121x6e41070f2.A05);
                            A0X(c5v0A027, c0121x6e41070f2.A05);
                            A0H(pendingIntentA047, pendingIntentA027, c5v0A027, c0121x6e41070f2.A02);
                            AnonymousClass531.A02(c5v0A027, c0121x6e41070f2.A06, messengerAFSYouthShouldCancelSubscriptionNotification, null, 27085);
                            C18P.A18(c1ye);
                        }
                    }
                    if (i != 29852) {
                        A0N(context, c1ye2, c1517978j, messagingNotification, c1ye, atomicIntegerA15, iHashCode, i);
                        return;
                    }
                    if (c1517978j.A1Y == null) {
                        c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                        c1yeA00.A02("messaging.afs.messengerafsunlinkingdeferreddowngradenextbillingcycle.handler.MessengerAFSUnlinkingDeferredDowngradeNextBillingCycleNotificationHandlerImplementation");
                        try {
                            try {
                                C4H2 c4h210 = c1517978j.A02;
                                if (c4h210 == null || (boolBZU = c4h210.BZU("com.facebook.messaginginblue.threadview.features.killswitch.afs.messengerafsunlinkingdeferreddowngradenextbillingcycle.MessengerAFSUnlinkingDeferredDowngradeNextBillingCycleKillSwitch")) == null) {
                                    int i21 = C1Y5.A00;
                                    int i22 = AbstractC155657Om.A00;
                                    if (i22 != i21 || (bool = AbstractC155657Om.A01) == null) {
                                        if (AbstractC155657Om.A01 == null || i22 != i21) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1yeA00.A03("messaginginblue.threadview.features.killswitch.afs.messengerafsunlinkingdeferreddowngradenextbillingcycle.MessengerAFSUnlinkingDeferredDowngradeNextBillingCycleKillSwitch");
                                            try {
                                                try {
                                                    AbstractC155657Om.A01 = true;
                                                    AbstractC155657Om.A00 = i21;
                                                    c1yeA00.A01();
                                                } catch (Exception e18) {
                                                    throw e18;
                                                }
                                            } finally {
                                            }
                                        }
                                        zBooleanValue = AbstractC155657Om.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                } else {
                                    zBooleanValue = boolBZU.booleanValue();
                                }
                                if (zBooleanValue) {
                                    Context context10 = c1517978j.A00;
                                    FbUserSession fbUserSession9 = c1517978j.A01;
                                    C24750yX.A0H(context10, 1, fbUserSession9);
                                    C0118x663ae3f1 c0118x663ae3f1 = new C0118x663ae3f1();
                                    c0118x663ae3f1.A00 = context10;
                                    c0118x663ae3f1.A01 = fbUserSession9;
                                    c0118x663ae3f1.A04 = A0B(context10);
                                    c0118x663ae3f1.A03 = A0A(context10);
                                    c0118x663ae3f1.A05 = AbstractC93734aB.A0Z();
                                    c0118x663ae3f1.A02 = AbstractC93734aB.A0d();
                                    c0118x663ae3f1.A06 = AbstractC93734aB.A0e(context10);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c1517978j.A0B = c0118x663ae3f1;
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                c1517978j.A1Y = obj;
                                C18P.A17(c1yeA00);
                            } catch (Exception e19) {
                                c1517978j.A1Y = C1Y5.A03;
                                throw e19;
                            }
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            i3 = -1763805368;
                            C0CT.A00(j, i3);
                            throw th;
                        }
                    }
                    if (c1517978j.A1Y != C1Y5.A03) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.afs.messengerafsunlinkingdeferreddowngradenextbillingcycle.handler.MessengerAFSUnlinkingDeferredDowngradeNextBillingCycleNotificationHandlerImplementation", "showNotification");
                        C0118x663ae3f1 c0118x663ae3f12 = c1517978j.A0B;
                        C0165x73e6f26b c0165x73e6f26b = (C0165x73e6f26b) A0F(messagingNotification, context);
                        PendingIntent pendingIntentA028 = A02(A07("fb-messenger://fxcal/settings/individual_setting?entrypoint=notification&node_identifier=ad_preferences"), c0118x663ae3f12.A04, c0165x73e6f26b, iHashCode);
                        PendingIntent pendingIntentA048 = A04(c0118x663ae3f12.A04, c0165x73e6f26b, null, iHashCode);
                        C5V0 c5v0A028 = A0D(c0118x663ae3f12.A03).A02(context, c0118x663ae3f12.A01, c0165x73e6f26b, 29852);
                        c5v0A028.A0K(c0165x73e6f26b.A02);
                        c5v0A028.A0J(c0165x73e6f26b.A01);
                        c5v0A028.A0L(c0165x73e6f26b.A03);
                        A0W(c5v0A028, c0118x663ae3f12.A05);
                        A0X(c5v0A028, c0118x663ae3f12.A05);
                        A0H(pendingIntentA048, pendingIntentA028, c5v0A028, c0118x663ae3f12.A02);
                        AnonymousClass531.A02(c5v0A028, c0118x663ae3f12.A06, c0165x73e6f26b, null, 29852);
                        C18P.A18(c1ye);
                    }
                } catch (Exception e20) {
                    throw e20;
                }
            } finally {
                c1ye.A00();
            }
        } catch (Throwable th10) {
            th = th10;
            j = c1ye.A00;
            if (!Systrace.A0F(j)) {
                throw th;
            }
            i3 = 820237276;
        }
    }

    public static void A0R(Intent intent) {
        intent.putExtra("from_notification", true);
    }

    public static void A0S(Intent intent) {
        intent.setFlags(67108864);
        intent.putExtra("from_notification", true);
    }

    public static void A0T(Intent intent, CommunityMessagingNotification communityMessagingNotification, String str, Map map) {
        intent.putExtra("logger", GRf.A01(communityMessagingNotification, str, map));
        intent.putExtra("notifications_logger_model", C5JW.A01.A05(communityMessagingNotification, map));
    }

    public static void A0U(Intent intent, String str, String str2) {
        intent.putExtra("from_notification", true);
        intent.putExtra("communityID", str);
        intent.putExtra("groupID", str2);
    }

    public static void A0V(C125725vt c125725vt, C126575xd c126575xd) {
        C1285063p c1285063p = new C1285063p();
        c1285063p.A00 &= -2;
        c125725vt.A02(c1285063p);
        c126575xd.A0C.add(c125725vt.A01());
    }

    public static void A0W(C1518078k c1518078k, C273418w c273418w) {
        c1518078k.A01 = ((C78773lK) c273418w.A00.get()).A00();
        c1518078k.A03 = 1;
        c1518078k.A07(2);
        c1518078k.A0M(true);
    }

    public static void A0X(C1518078k c1518078k, C273418w c273418w) {
        c1518078k.A08(((C78773lK) c273418w.A00.get()).A01());
    }

    public static void A0Y(C1518078k c1518078k, C273418w c273418w, MessagingNotification messagingNotification, int i) {
        AnonymousClass531 anonymousClass531 = (AnonymousClass531) c273418w.A00.get();
        String string = messagingNotification.A02.toString();
        Notification notificationA06 = c1518078k.A06();
        C24750yX.A0C(notificationA06);
        AnonymousClass531.A00(notificationA06, anonymousClass531, messagingNotification, string, i);
    }

    public static void A0Z(C1518078k c1518078k, MessagingNotification messagingNotification, Object obj, int i) {
        Notification notificationA06 = c1518078k.A06();
        C24750yX.A0C(notificationA06);
        ((AnonymousClass531) obj).A07(notificationA06, messagingNotification, i);
    }

    private void A0a(C1518078k c1518078k, NewMessageNotification newMessageNotification) {
        if (C4IA.A03(newMessageNotification.A0I)) {
            return;
        }
        EnumC89274Ei enumC89274Ei = newMessageNotification.A0K;
        int iOrdinal = enumC89274Ei.ordinal();
        boolean z = true;
        if (iOrdinal != 1 && iOrdinal != 0 && ((iOrdinal != 3 && iOrdinal != 4) || !newMessageNotification.A06() || !((AudioManager) this.A03.get()).isMusicActive() || ((C40351pV) this.A0V.get()).A03())) {
            z = false;
        }
        C4MI c4mi = newMessageNotification.A0J;
        Preconditions.checkNotNull(c4mi);
        if (c4mi.A06) {
            return;
        }
        ServerMessageAlertFlags serverMessageAlertFlags = newMessageNotification.A0L;
        if ((serverMessageAlertFlags == null || !serverMessageAlertFlags.A02) && z) {
            FbUserSession fbUserSessionA08 = A08();
            if ((((AnonymousClass463) C1C7.A04(fbUserSessionA08, 66124)).A0L(fbUserSessionA08) || ((C97074gd) this.A0x.get()).A03() || enumC89274Ei == EnumC89274Ei.A02) ? ((C126535xZ) this.A0J.get()).A01() : ((C126535xZ) this.A0J.get()).A02(c1518078k)) {
                c4mi.A06();
            }
        }
    }

    private boolean A0b() {
        ComponentCallbacks2 componentCallbacks2A00 = A00();
        if (!(componentCallbacks2A00 instanceof C4CF)) {
            return false;
        }
        try {
            return ((C4CF) componentCallbacks2A00).ADe();
        } catch (NullPointerException e) {
            C18N.A0I(this.A08).softReport("Messaging_Notification_CanSeeTopThreadIsUnread_Npe", e);
            return true;
        }
    }

    private boolean A0c(FbUserSession fbUserSession, Message message, ThreadSummary threadSummary) {
        ThreadKey threadKey = message.A0V;
        if (threadKey == null || ((AnonymousClass255) this.A0v.get()).A01(fbUserSession, C0RG.A0N)) {
            return false;
        }
        C0M4 c0m4 = this.A0L;
        return ((C78773lK) c0m4.get()).A07(message, threadSummary) && ((C78773lK) c0m4.get()).A08(threadKey);
    }

    private boolean A0d(ThreadKey threadKey) {
        ThreadKey threadKeyAi0;
        if (threadKey == null) {
            return false;
        }
        ComponentCallbacks2 componentCallbacks2A00 = A00();
        if (!(componentCallbacks2A00 instanceof C4CF) || (threadKeyAi0 = ((C4CF) componentCallbacks2A00).Ai0()) == null) {
            return false;
        }
        return (threadKeyAi0.A15() && C18N.A1X(C18N.A0N(this.A0P), 2342163262713380995L)) ? threadKeyAi0.A06 == threadKey.A06 && threadKeyAi0.A01 == threadKey.A01 : Objects.equal(threadKeyAi0, threadKey);
    }

    private boolean A0e(ThreadKey threadKey) {
        return this.A0i == C02P.A0D || !(A00() == null || A0d(threadKey) || A0b());
    }

    private boolean A0f(NewMessageNotification newMessageNotification) {
        EnumC89274Ei enumC89274Ei = newMessageNotification.A0K;
        if ((enumC89274Ei != EnumC89274Ei.A03 && enumC89274Ei != EnumC89274Ei.A02) || newMessageNotification.A0B || !A0b()) {
            return false;
        }
        this.A0V.get();
        return C18N.A1X(C1CO.A05(A08()), 72343467061422045L);
    }

    @Override // p000X.AbstractC30200ECt
    public void A0g(MessagingNotification messagingNotification) {
        EnumC83273tb enumC83273tb = messagingNotification.A02;
        int iA00 = C5x4.A00(enumC83273tb);
        C1ZI c1zi = this.A0g;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (iA00 == -1) {
            c1zi.Bet("notif_processing", AnonymousClass001.A0Z(enumC83273tb, "Skip beforeNotify (Unknown notification ID), notification.type: ", sbA0k));
            return;
        }
        sbA0k.append("beforeNotify, notificationID: ");
        sbA0k.append(iA00);
        c1zi.Bet("notif_processing", AnonymousClass001.A0Z(enumC83273tb, ", notification.type: ", sbA0k));
        C7XN c7xn = (C7XN) C1Y5.A00("com_facebook_orca_notify_plugins_interfaces_handler_MessagingNotificationHandlerInterfaceSpec", "All", new Object[]{this.A00, A08()});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1517978j c1517978j = c7xn.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1517978j.A12;
        c1ye.A05("orca.notify.handler.MessagingNotificationHandlerInterfaceSpec", "beforeNotify");
        if (iA00 == 10000) {
            try {
                if (C1517978j.A01(c1517978j)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.notifications.newmessage.handler.NewMessageNotificationHandler", "beforeNotify");
                    try {
                        try {
                            NewMessageNotificationHandler newMessageNotificationHandler = c1517978j.A0q;
                            NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                            C126335wy.A00(newMessageNotificationHandler.A03, newMessageNotification).A00("prefetch_thread_bitmap");
                            ((C876846i) C273418w.A0D(newMessageNotificationHandler.A04)).A07(newMessageNotificationHandler.A00, newMessageNotification);
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1190:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:1319:0x0dee  */
    /* JADX WARN: Removed duplicated region for block: B:1323:0x0df6  */
    /* JADX WARN: Removed duplicated region for block: B:1326:0x0e03  */
    /* JADX WARN: Removed duplicated region for block: B:830:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:831:0x01bd A[Catch: Exception -> 0x0f55, all -> 0x0f57, TryCatch #37 {all -> 0x0f57, blocks: (B:813:0x00f2, B:815:0x011c, B:816:0x0130, B:825:0x014a, B:826:0x0150, B:828:0x0162, B:832:0x01cd, B:831:0x01bd, B:827:0x0155, B:1469:0x0f56, B:862:0x025f, B:864:0x029b, B:865:0x029f, B:867:0x02a3, B:868:0x02ad, B:869:0x02d8, B:875:0x02ee, B:877:0x031b, B:879:0x0338, B:1363:0x0e70, B:1364:0x0e73, B:909:0x03b4, B:939:0x0466, B:969:0x04f6, B:1075:0x0732, B:1077:0x0738, B:1078:0x074e, B:1079:0x0751, B:1081:0x0755, B:1117:0x0818, B:1119:0x0821, B:1120:0x0823, B:1121:0x0829, B:1123:0x082d, B:1128:0x0838, B:1131:0x0876, B:1133:0x08c1, B:1134:0x08c8, B:1135:0x0907, B:1130:0x0862, B:1129:0x084d, B:1136:0x090c, B:1172:0x09a6, B:1173:0x09dd, B:1174:0x09e4, B:1176:0x09f0, B:1182:0x0a0f, B:1186:0x0a19, B:1187:0x0a2b, B:1177:0x09f5, B:1178:0x09f9, B:1180:0x09fb, B:1217:0x0af6, B:1247:0x0be7, B:1250:0x0c01, B:1252:0x0c14, B:1253:0x0c34, B:1255:0x0c41, B:1256:0x0c48, B:1258:0x0c96, B:1260:0x0c9c, B:1262:0x0cab, B:1263:0x0cb1, B:1265:0x0cc7, B:1266:0x0cd2, B:1269:0x0cdb, B:1271:0x0ce1, B:1273:0x0cf0, B:1274:0x0cf8, B:1310:0x0da7), top: B:1510:0x0069, outer: #20, inners: #30 }] */
    /* JADX WARN: Type inference failed for: r7v59, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v61, types: [X.1YE] */
    @Override // p000X.AbstractC30200ECt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0h(MessagingNotification messagingNotification) {
        long j;
        boolean zA0F;
        int i;
        Integer numA01;
        long j2;
        C1YE c1yeA00;
        boolean zA0F2;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        Intent intentA0D;
        PendingIntent pendingIntentA05;
        boolean zA00;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean zA002;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        boolean zBooleanValue2;
        Boolean bool4;
        Object obj4;
        Boolean boolBZU4;
        String queryParameter;
        long j3;
        String queryParameter2;
        boolean zBooleanValue3;
        Boolean bool5;
        Object obj5;
        Boolean boolBZU5;
        String strA0k;
        Resources resources;
        int i2;
        boolean zBooleanValue4;
        Boolean bool6;
        Object obj6;
        Boolean boolBZU6;
        boolean zA003;
        Boolean bool7;
        Object obj7;
        Boolean boolBZU7;
        boolean zA004;
        Boolean bool8;
        Object obj8;
        Boolean boolBZU8;
        boolean zA005;
        Boolean bool9;
        Object obj9;
        Boolean boolBZU9;
        boolean zA006;
        Boolean bool10;
        Object obj10;
        Boolean boolBZU10;
        boolean zA007;
        Boolean bool11;
        Object obj11;
        Boolean boolBZU11;
        int i3;
        boolean zA008;
        Boolean bool12;
        Object obj12;
        Boolean boolBZU12;
        C110905Ic c110905IcA0C;
        PushProperty pushProperty;
        String str;
        C110905Ic c110905IcA0C2;
        PushProperty pushProperty2;
        String str2;
        int iHashCode;
        String strValueOf;
        boolean zBooleanValue5;
        Boolean bool13;
        Object obj13;
        Boolean boolBZU13;
        EnumC83273tb enumC83273tb = messagingNotification.A02;
        int iA00 = C5x4.A00(enumC83273tb);
        C1ZI c1zi = this.A0g;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (iA00 == -1) {
            c1zi.Bet("notif_processing", AnonymousClass001.A0Z(enumC83273tb, "Notification dropped (Unknown notification ID), notification.type: ", sbA0k));
            return;
        }
        sbA0k.append("Show Notification, notificationID: ");
        sbA0k.append(iA00);
        c1zi.Bet("notif_processing", AnonymousClass001.A0Z(enumC83273tb, ", notification.type: ", sbA0k));
        FbUserSession fbUserSessionA08 = A08();
        Context context = this.A00;
        C7XN c7xn = (C7XN) C1Y5.A00("com_facebook_orca_notify_plugins_interfaces_handler_MessagingNotificationHandlerInterfaceSpec", "All", new Object[]{context, A08()});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1517978j c1517978j = c7xn.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1517978j.A12;
        c1ye.A05("orca.notify.handler.MessagingNotificationHandlerInterfaceSpec", "displayNotification");
        try {
            try {
                try {
                    if (iA00 == 10078) {
                        if (c1517978j.A1d == null) {
                            c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            c1yeA00.A02("messaging.communitymessaging.notify.communitychat.handler.CommunityChatNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h2 = c1517978j.A02;
                                    if (c4h2 == null || (boolBZU13 = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.notify.communitychat.CommunitymessagingNotifyCommunitychatKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        int i5 = C7NY.A00;
                                        if (i5 != i4 || (bool13 = C7NY.A01) == null) {
                                            if (C7NY.A01 == null || i5 != i4) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1yeA00.A03("messaging.communitymessaging.notify.communitychat.CommunitymessagingNotifyCommunitychatKillSwitch");
                                                try {
                                                    try {
                                                        C7NY.A01 = true;
                                                        C7NY.A00 = i4;
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue5 = C7NY.A01.booleanValue();
                                        } else {
                                            zBooleanValue5 = bool13.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue5 = boolBZU13.booleanValue();
                                    }
                                    if (zBooleanValue5) {
                                        Context context2 = c1517978j.A00;
                                        FbUserSession fbUserSessionA09 = A09(c1517978j, context2, 1, 2);
                                        CommunityChatNotificationHandlerImplementation communityChatNotificationHandlerImplementation = new CommunityChatNotificationHandlerImplementation();
                                        communityChatNotificationHandlerImplementation.A00 = context2;
                                        communityChatNotificationHandlerImplementation.A01 = fbUserSessionA09;
                                        communityChatNotificationHandlerImplementation.A02 = C273318u.A01(context2, 131403);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0G = communityChatNotificationHandlerImplementation;
                                        obj13 = C1Y5.A02;
                                    } else {
                                        obj13 = C1Y5.A03;
                                    }
                                    c1517978j.A1d = obj13;
                                    C18P.A17(c1yeA00);
                                } catch (Exception e2) {
                                    c1517978j.A1d = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1yeA00.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c1517978j.A1d != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.notify.communitychat.handler.CommunityChatNotificationHandlerImplementation", "displayNotification");
                            CommunityChatNotificationHandlerImplementation communityChatNotificationHandlerImplementation2 = c1517978j.A0G;
                            MV1 mv1 = (MV1) C273418w.A0D(communityChatNotificationHandlerImplementation2.A02);
                            Context context3 = communityChatNotificationHandlerImplementation2.A00;
                            MessengerCommunityChatNotification messengerCommunityChatNotification = (MessengerCommunityChatNotification) messagingNotification;
                            FbUserSession fbUserSession = communityChatNotificationHandlerImplementation2.A01;
                            C24750yX.A0G(context3, 0);
                            C18O.A1L(messengerCommunityChatNotification, 1, fbUserSession);
                            GRf gRf = (GRf) C273418w.A0D(mv1.A05);
                            ThreadKey threadKey = messengerCommunityChatNotification.A03;
                            if (gRf.A06(threadKey)) {
                                ((C110905Ic) C273418w.A0D(mv1.A04)).A09(messengerCommunityChatNotification.A04, "d2_should_not_show");
                                numA01 = C0RG.A00;
                            } else {
                                boolean z = messengerCommunityChatNotification.A0K;
                                C273418w.A0G(mv1.A05);
                                boolean zA03 = GRf.A03(messengerCommunityChatNotification);
                                if (zA03) {
                                    iHashCode = 10078;
                                    if (z) {
                                    }
                                    C273418w.A0G(mv1.A05);
                                    strValueOf = String.valueOf(messengerCommunityChatNotification.A04());
                                    C122035or c122035orA0V = AbstractC93754aD.A0V(mv1.A02);
                                    String str3 = messengerCommunityChatNotification.A05;
                                    String str4 = messengerCommunityChatNotification.A08;
                                    Intent intentA06 = c122035orA0V.A06(threadKey, str3, str4, "notification");
                                    intentA06.putExtra("prefer_chat_if_possible", false);
                                    intentA06.putExtra("parent_thread_fbid", messengerCommunityChatNotification.A0C);
                                    intentA06.putExtra(C18M.A00(57), messengerCommunityChatNotification.A0E);
                                    A0U(intentA06, str3, str4);
                                    C273418w.A0G(mv1.A05);
                                    A0T(intentA06, messengerCommunityChatNotification, "notification", null);
                                    intentA06.putExtra("community_home", messengerCommunityChatNotification.A00);
                                    intentA06.putExtra(AbstractC22351AkC.A00(70), messengerCommunityChatNotification.A07);
                                    GBE gbe = (GBE) C273418w.A0D(mv1.A01);
                                    C273418w.A0G(mv1.A05);
                                    gbe.A00(context3, intentA06, null, fbUserSession, messengerCommunityChatNotification, strValueOf, GRf.A03(messengerCommunityChatNotification) ? null : C24750yX.A07(((C1284963o) C273418w.A0D(mv1.A03)).A02(context3, threadKey, messengerCommunityChatNotification)), iHashCode);
                                    numA01 = C0RG.A01;
                                } else {
                                    iHashCode = z ? 900010078 : messengerCommunityChatNotification.A0B.hashCode();
                                    strValueOf = C24750yX.A03(threadKey);
                                    C122035or c122035orA0V2 = AbstractC93754aD.A0V(mv1.A02);
                                    String str32 = messengerCommunityChatNotification.A05;
                                    String str42 = messengerCommunityChatNotification.A08;
                                    Intent intentA062 = c122035orA0V2.A06(threadKey, str32, str42, "notification");
                                    intentA062.putExtra("prefer_chat_if_possible", false);
                                    intentA062.putExtra("parent_thread_fbid", messengerCommunityChatNotification.A0C);
                                    intentA062.putExtra(C18M.A00(57), messengerCommunityChatNotification.A0E);
                                    A0U(intentA062, str32, str42);
                                    C273418w.A0G(mv1.A05);
                                    A0T(intentA062, messengerCommunityChatNotification, "notification", null);
                                    intentA062.putExtra("community_home", messengerCommunityChatNotification.A00);
                                    intentA062.putExtra(AbstractC22351AkC.A00(70), messengerCommunityChatNotification.A07);
                                    GBE gbe2 = (GBE) C273418w.A0D(mv1.A01);
                                    C273418w.A0G(mv1.A05);
                                    gbe2.A00(context3, intentA062, null, fbUserSession, messengerCommunityChatNotification, strValueOf, GRf.A03(messengerCommunityChatNotification) ? null : C24750yX.A07(((C1284963o) C273418w.A0D(mv1.A03)).A02(context3, threadKey, messengerCommunityChatNotification)), iHashCode);
                                    numA01 = C0RG.A01;
                                }
                                if (zA03) {
                                    C273418w.A0G(mv1.A05);
                                    strValueOf = String.valueOf(messengerCommunityChatNotification.A04());
                                    C122035or c122035orA0V22 = AbstractC93754aD.A0V(mv1.A02);
                                    String str322 = messengerCommunityChatNotification.A05;
                                    String str422 = messengerCommunityChatNotification.A08;
                                    Intent intentA0622 = c122035orA0V22.A06(threadKey, str322, str422, "notification");
                                    intentA0622.putExtra("prefer_chat_if_possible", false);
                                    intentA0622.putExtra("parent_thread_fbid", messengerCommunityChatNotification.A0C);
                                    intentA0622.putExtra(C18M.A00(57), messengerCommunityChatNotification.A0E);
                                    A0U(intentA0622, str322, str422);
                                    C273418w.A0G(mv1.A05);
                                    A0T(intentA0622, messengerCommunityChatNotification, "notification", null);
                                    intentA0622.putExtra("community_home", messengerCommunityChatNotification.A00);
                                    intentA0622.putExtra(AbstractC22351AkC.A00(70), messengerCommunityChatNotification.A07);
                                    GBE gbe22 = (GBE) C273418w.A0D(mv1.A01);
                                    C273418w.A0G(mv1.A05);
                                    gbe22.A00(context3, intentA0622, null, fbUserSession, messengerCommunityChatNotification, strValueOf, GRf.A03(messengerCommunityChatNotification) ? null : C24750yX.A07(((C1284963o) C273418w.A0D(mv1.A03)).A02(context3, threadKey, messengerCommunityChatNotification)), iHashCode);
                                    numA01 = C0RG.A01;
                                }
                                strValueOf = C24750yX.A03(threadKey);
                                C122035or c122035orA0V222 = AbstractC93754aD.A0V(mv1.A02);
                                String str3222 = messengerCommunityChatNotification.A05;
                                String str4222 = messengerCommunityChatNotification.A08;
                                Intent intentA06222 = c122035orA0V222.A06(threadKey, str3222, str4222, "notification");
                                intentA06222.putExtra("prefer_chat_if_possible", false);
                                intentA06222.putExtra("parent_thread_fbid", messengerCommunityChatNotification.A0C);
                                intentA06222.putExtra(C18M.A00(57), messengerCommunityChatNotification.A0E);
                                A0U(intentA06222, str3222, str4222);
                                C273418w.A0G(mv1.A05);
                                A0T(intentA06222, messengerCommunityChatNotification, "notification", null);
                                intentA06222.putExtra("community_home", messengerCommunityChatNotification.A00);
                                intentA06222.putExtra(AbstractC22351AkC.A00(70), messengerCommunityChatNotification.A07);
                                GBE gbe222 = (GBE) C273418w.A0D(mv1.A01);
                                C273418w.A0G(mv1.A05);
                                gbe222.A00(context3, intentA06222, null, fbUserSession, messengerCommunityChatNotification, strValueOf, GRf.A03(messengerCommunityChatNotification) ? null : C24750yX.A07(((C1284963o) C273418w.A0D(mv1.A03)).A02(context3, threadKey, messengerCommunityChatNotification)), iHashCode);
                                numA01 = C0RG.A01;
                            }
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            if (numA01 != C0RG.A01 && numA01 != C0RG.A0Y) {
                                if (numA01 != C0RG.A00) {
                                    c110905IcA0C2 = A0C(this);
                                    pushProperty2 = messagingNotification.A03;
                                    str2 = "d2_should_not_show";
                                } else if (numA01 == C0RG.A0j) {
                                    c110905IcA0C2 = A0C(this);
                                    pushProperty2 = messagingNotification.A03;
                                    str2 = "feature_disabled";
                                } else {
                                    if (numA01 != C0RG.A0N) {
                                        if (numA01 == C0RG.A0u) {
                                            c110905IcA0C = A0C(this);
                                            pushProperty = messagingNotification.A03;
                                            str = "missing_data";
                                        } else {
                                            if (numA01 != C0RG.A15) {
                                                return;
                                            }
                                            c110905IcA0C = A0C(this);
                                            pushProperty = messagingNotification.A03;
                                            str = "push_handler_error";
                                        }
                                        c110905IcA0C.A08(pushProperty, str);
                                        return;
                                    }
                                    c110905IcA0C2 = A0C(this);
                                    pushProperty2 = messagingNotification.A03;
                                    str2 = "already_shown";
                                }
                                c110905IcA0C2.A09(pushProperty2, str2);
                                return;
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                    } else if (iA00 == 10151) {
                        if (c1517978j.A27 == null) {
                            C1YE c1yeA002 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            c1yeA002.A02("messaging.notify.backgroundaccount.notify.handler.BackgroundAccountNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h22 = c1517978j.A02;
                                    if (c4h22 == null || (boolBZU12 = c4h22.BZU("com.facebook.messaging.notify.backgroundaccount.plugins.notify.NotifyBackgroundaccountNotifyKillSwitch")) == null) {
                                        int i6 = C1Y5.A00;
                                        zA008 = (AbstractC156777Wl.A00 != i6 || (bool12 = AbstractC156777Wl.A01) == null) ? AbstractC156777Wl.A00(c1yeA002, atomicIntegerA15, i6) : bool12.booleanValue();
                                    } else {
                                        zA008 = boolBZU12.booleanValue();
                                    }
                                    if (zA008) {
                                        Context context4 = c1517978j.A00;
                                        FbUserSession fbUserSessionA092 = A09(c1517978j, context4, 1, 2);
                                        BackgroundAccountNotificationHandlerImplementation backgroundAccountNotificationHandlerImplementation = new BackgroundAccountNotificationHandlerImplementation();
                                        backgroundAccountNotificationHandlerImplementation.A00 = context4;
                                        backgroundAccountNotificationHandlerImplementation.A01 = fbUserSessionA092;
                                        backgroundAccountNotificationHandlerImplementation.A03 = A0B(context4);
                                        backgroundAccountNotificationHandlerImplementation.A04 = AbstractC93734aB.A0Z();
                                        backgroundAccountNotificationHandlerImplementation.A02 = A0A(context4);
                                        backgroundAccountNotificationHandlerImplementation.A05 = AbstractC93734aB.A0e(context4);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0j = backgroundAccountNotificationHandlerImplementation;
                                        obj12 = C1Y5.A02;
                                    } else {
                                        obj12 = C1Y5.A03;
                                    }
                                    c1517978j.A27 = obj12;
                                    C18P.A17(c1yeA002);
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1yeA002.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                c1517978j.A27 = C1Y5.A03;
                                throw e3;
                            }
                        }
                        if (c1517978j.A27 != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.notify.backgroundaccount.notify.handler.BackgroundAccountNotificationHandlerImplementation", "displayNotification");
                            BackgroundAccountNotificationHandlerImplementation backgroundAccountNotificationHandlerImplementation2 = c1517978j.A0j;
                            BackgroundAccountNotification backgroundAccountNotification = (BackgroundAccountNotification) messagingNotification;
                            Intent intentA0D2 = AbstractC93734aB.A0D(AbstractC93734aB.A0G("fb-messenger-secure://accounts"));
                            A0R(intentA0D2);
                            intentA0D2.putExtra(AbstractC76793hO.A00(93), true);
                            intentA0D2.putExtra(AbstractC76793hO.A00(31), backgroundAccountNotification.A03);
                            intentA0D2.putExtra(AbstractC76793hO.A00(9), EEG.A0S.sourceName);
                            PendingIntent pendingIntentA03 = A03(intentA0D2, backgroundAccountNotificationHandlerImplementation2.A03, backgroundAccountNotification, iA00);
                            if (pendingIntentA03 == null) {
                                numA01 = C0RG.A15;
                            } else {
                                String strA0b = backgroundAccountNotification.A05 ? AbstractC10760Rg.A0b(backgroundAccountNotification.A03, backgroundAccountNotification.A02, ',') : backgroundAccountNotification.A03;
                                C5V0 c5v0A02 = A0D(backgroundAccountNotificationHandlerImplementation2.A02).A02(backgroundAccountNotificationHandlerImplementation2.A00, backgroundAccountNotificationHandlerImplementation2.A01, backgroundAccountNotification, 10151);
                                A0X(c5v0A02, backgroundAccountNotificationHandlerImplementation2.A04);
                                C1518078k.A04(c5v0A02, backgroundAccountNotificationHandlerImplementation2.A04);
                                c5v0A02.A0K(backgroundAccountNotification.A04);
                                A0K(pendingIntentA03, c5v0A02, backgroundAccountNotification.A01);
                                AnonymousClass531.A02(c5v0A02, backgroundAccountNotificationHandlerImplementation2.A05, messagingNotification, strA0b, 10151);
                                numA01 = C0RG.A01;
                            }
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            if (numA01 != C0RG.A01) {
                                if (numA01 != C0RG.A00) {
                                }
                                c110905IcA0C2.A09(pushProperty2, str2);
                                return;
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                    } else if (iA00 == 10000) {
                        if (C1517978j.A01(c1517978j)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.notify.notifications.newmessage.handler.NewMessageNotificationHandler", "displayNotification");
                            NewMessageNotificationHandler newMessageNotificationHandler = c1517978j.A0q;
                            FbUserSession fbUserSession2 = c1517978j.A01;
                            C24750yX.A0G(fbUserSession2, 0);
                            NewMessageNotification newMessageNotification = (NewMessageNotification) messagingNotification;
                            ((C5RE) C273418w.A0D(newMessageNotificationHandler.A02)).A01(((MessagingNotification) newMessageNotification).A03, "showNewMessageNotification", null);
                            C02M.A05("DefaultNotifHandler.mayPlaySound", -159270634);
                            try {
                                ((C1073352k) C273418w.A0D(newMessageNotificationHandler.A01)).A0k(newMessageNotification);
                                C02M.A00(897796383);
                                C02M.A05("DefaultNotifHandler.MayShowStatusBar", -62040266);
                            } catch (Throwable th3) {
                                th = th3;
                                i3 = -1123683408;
                            }
                            try {
                                numA01 = ((C1073352k) C273418w.A0D(newMessageNotificationHandler.A01)).A0i(fbUserSession2, newMessageNotification);
                                C24750yX.A0C(numA01);
                                C02M.A00(538683976);
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                                c1ye.A00();
                                if (numA01 != C0RG.A01) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                i3 = 619481691;
                                C02M.A00(i3);
                                throw th;
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                    } else if (iA00 == 10017) {
                        if (c1517978j.A2C == null) {
                            C1YE c1yeA003 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            c1yeA003.A02("messaging.notify.notifications.internalnotif.handler.InternalNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h23 = c1517978j.A02;
                                    if (c4h23 == null || (boolBZU11 = c4h23.BZU("com.facebook.messaging.notify.plugins.notifications.internalnotif.NotifyNotificationsInternalnotifKillSwitch")) == null) {
                                        int i7 = C1Y5.A00;
                                        zA007 = (AbstractC156807Wo.A00 != i7 || (bool11 = AbstractC156807Wo.A01) == null) ? AbstractC156807Wo.A00(c1yeA003, atomicIntegerA15, i7) : bool11.booleanValue();
                                    } else {
                                        zA007 = boolBZU11.booleanValue();
                                    }
                                    if (zA007) {
                                        FbUserSession fbUserSession3 = c1517978j.A01;
                                        C24750yX.A0G(fbUserSession3, 1);
                                        InternalNotificationHandlerImplementation internalNotificationHandlerImplementation = new InternalNotificationHandlerImplementation();
                                        internalNotificationHandlerImplementation.A00 = fbUserSession3;
                                        internalNotificationHandlerImplementation.A01 = C273518x.A00(100487);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A0o = internalNotificationHandlerImplementation;
                                        obj11 = C1Y5.A02;
                                    } else {
                                        obj11 = C1Y5.A03;
                                    }
                                    c1517978j.A2C = obj11;
                                    C18P.A17(c1yeA003);
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = c1yeA003.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e4) {
                                c1517978j.A2C = C1Y5.A03;
                                throw e4;
                            }
                        }
                        if (c1517978j.A2C != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.notify.notifications.internalnotif.handler.InternalNotificationHandlerImplementation", "displayNotification");
                            InternalNotificationHandlerImplementation internalNotificationHandlerImplementation2 = c1517978j.A0o;
                            numA01 = ((GEC) C273418w.A0D(internalNotificationHandlerImplementation2.A01)).A01(null, null, internalNotificationHandlerImplementation2.A00, (SimpleMessageNotification) messagingNotification, 10017);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            if (numA01 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                    } else if (iA00 == 10152) {
                        if (c1517978j.A2j == null) {
                            C1YE c1yeA004 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            String strA00 = AbstractC165597oP.A00(37);
                            c1yeA004.A02("presence.note.notesnotif.notificationhandler.NotesNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h24 = c1517978j.A02;
                                    if (c4h24 == null || (boolBZU10 = c4h24.BZU(strA00)) == null) {
                                        int i8 = C1Y5.A00;
                                        zA006 = (C7X9.A00 != i8 || (bool10 = C7X9.A01) == null) ? C7X9.A00(c1yeA004, atomicIntegerA15, i8) : bool10.booleanValue();
                                    } else {
                                        zA006 = boolBZU10.booleanValue();
                                    }
                                    if (zA006) {
                                        Context context5 = c1517978j.A00;
                                        FbUserSession fbUserSessionA093 = A09(c1517978j, context5, 1, 2);
                                        NotesNotificationHandlerImplementation notesNotificationHandlerImplementation = new NotesNotificationHandlerImplementation();
                                        notesNotificationHandlerImplementation.A00 = context5;
                                        notesNotificationHandlerImplementation.A01 = fbUserSessionA093;
                                        notesNotificationHandlerImplementation.A02 = AbstractC93734aB.A0d();
                                        notesNotificationHandlerImplementation.A04 = C273518x.A00(49731);
                                        notesNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                                        notesNotificationHandlerImplementation.A05 = C273518x.A00(32937);
                                        notesNotificationHandlerImplementation.A06 = C273518x.A00(100514);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A1N = notesNotificationHandlerImplementation;
                                        obj10 = C1Y5.A02;
                                    } else {
                                        obj10 = C1Y5.A03;
                                    }
                                    c1517978j.A2j = obj10;
                                    C18P.A17(c1yeA004);
                                } catch (Exception e5) {
                                    c1517978j.A2j = C1Y5.A03;
                                    throw e5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j = c1yeA004.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c1517978j.A2j != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("presence.note.notesnotif.notificationhandler.NotesNotificationHandlerImplementation", "displayNotification");
                            NotesNotificationHandlerImplementation notesNotificationHandlerImplementation2 = c1517978j.A1N;
                            NotesNotification notesNotification = (NotesNotification) messagingNotification;
                            C876846i.A02(notesNotificationHandlerImplementation2.A01, null, notesNotification.A00, null, new GoK(1, messagingNotification, notesNotification, notesNotificationHandlerImplementation2), (C876846i) C273418w.A0D(notesNotificationHandlerImplementation2.A05));
                            numA01 = C0RG.A0Y;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            if (numA01 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                    } else if (iA00 == 10010) {
                        if (c1517978j.A2Z == null) {
                            C1YE c1yeA005 = C1517978j.A00(c1517978j, atomicIntegerA15);
                            String strA002 = AbstractC165597oP.A00(91);
                            c1yeA005.A02("messaging.rtc.missedcall.notificationhandler.MissedCallNotificationHandlerImplementation");
                            try {
                                try {
                                    C4H2 c4h25 = c1517978j.A02;
                                    if (c4h25 == null || (boolBZU9 = c4h25.BZU(strA002)) == null) {
                                        int i9 = C1Y5.A00;
                                        zA005 = (C7X3.A00 != i9 || (bool9 = C7X3.A01) == null) ? C7X3.A00(c1yeA005, atomicIntegerA15, i9) : bool9.booleanValue();
                                    } else {
                                        zA005 = boolBZU9.booleanValue();
                                    }
                                    if (zA005) {
                                        FbUserSession fbUserSession4 = c1517978j.A01;
                                        C24750yX.A0G(fbUserSession4, 1);
                                        MissedCallNotificationHandlerImplementation missedCallNotificationHandlerImplementation = new MissedCallNotificationHandlerImplementation();
                                        missedCallNotificationHandlerImplementation.A00 = fbUserSession4;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1517978j.A1D = missedCallNotificationHandlerImplementation;
                                        obj9 = C1Y5.A02;
                                    } else {
                                        obj9 = C1Y5.A03;
                                    }
                                    c1517978j.A2Z = obj9;
                                    C18P.A17(c1yeA005);
                                } catch (Throwable th7) {
                                    th = th7;
                                    j = c1yeA005.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e6) {
                                c1517978j.A2Z = C1Y5.A03;
                                throw e6;
                            }
                        }
                        if (c1517978j.A2Z != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.rtc.missedcall.notificationhandler.MissedCallNotificationHandlerImplementation", "displayNotification");
                            numA01 = ((GBZ) AbstractC272018e.A05(100479)).A00(c1517978j.A1D.A00, messagingNotification);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            c1ye.A00();
                            if (numA01 != C0RG.A01) {
                            }
                        }
                        c1ye.A00();
                        A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                    } else {
                        try {
                            try {
                                if (iA00 == 10003) {
                                    if (c1517978j.A1u == null) {
                                        C1YE c1yeA006 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                        c1yeA006.A02("messaging.friending.friendinstall.notificationhandler.FriendInstallNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h26 = c1517978j.A02;
                                                if (c4h26 == null || (boolBZU8 = c4h26.BZU("com.facebook.messaging.friending.plugins.friendinstall.FriendingFriendinstallKillSwitch")) == null) {
                                                    int i10 = C1Y5.A00;
                                                    zA004 = (AbstractC156687Wc.A00 != i10 || (bool8 = AbstractC156687Wc.A01) == null) ? AbstractC156687Wc.A00(c1yeA006, atomicIntegerA15, i10) : bool8.booleanValue();
                                                } else {
                                                    zA004 = boolBZU8.booleanValue();
                                                }
                                                if (zA004) {
                                                    c1517978j.A0X = new FriendInstallNotificationHandlerImplementation();
                                                    obj8 = C1Y5.A02;
                                                } else {
                                                    obj8 = C1Y5.A03;
                                                }
                                                c1517978j.A1u = obj8;
                                                C18P.A17(c1yeA006);
                                            } catch (Exception e7) {
                                                c1517978j.A1u = C1Y5.A03;
                                                throw e7;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            j = c1yeA006.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A1u != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.friending.friendinstall.notificationhandler.FriendInstallNotificationHandlerImplementation", "displayNotification");
                                        FriendInstallNotificationHandlerImplementation friendInstallNotificationHandlerImplementation = c1517978j.A0X;
                                        Context context6 = c1517978j.A00;
                                        FbUserSession fbUserSessionA094 = A09(c1517978j, context6, 0, 1);
                                        FriendInstallNotification friendInstallNotification = (FriendInstallNotification) messagingNotification;
                                        C122035or c122035orA0V3 = AbstractC93754aD.A0V(friendInstallNotificationHandlerImplementation.A00);
                                        String str5 = friendInstallNotification.A01;
                                        Uri uriA0A = c122035orA0V3.A0A(str5);
                                        C24750yX.A0C(uriA0A);
                                        Intent intentA0C = AbstractC93734aB.A0C();
                                        intentA0C.setData(uriA0A);
                                        A0R(intentA0C);
                                        C79113lz c79113lz = new C79113lz();
                                        c79113lz.A0A = C18N.A0a(str5);
                                        c79113lz.A0E = null;
                                        C4AG c4agA01 = C876846i.A01(c79113lz.A00(), null, (C876846i) C273418w.A0D(friendInstallNotificationHandlerImplementation.A01), false);
                                        if (c4agA01 != null) {
                                            c4agA01.DDv(new C31709ErA(0, context6, intentA0C, fbUserSessionA094, friendInstallNotificationHandlerImplementation, friendInstallNotification, messagingNotification), C1E5.A01);
                                        }
                                        numA01 = C0RG.A0Y;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA01 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                                } else if (iA00 == 10014) {
                                    if (c1517978j.A2N == null) {
                                        C1YE c1yeA007 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                        c1yeA007.A02("messaging.payments.p2p.notificationhandler.PaymentNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h27 = c1517978j.A02;
                                                if (c4h27 == null || (boolBZU7 = c4h27.BZU("com.facebook.messaging.payments.plugins.p2p.PaymentsP2pKillSwitch")) == null) {
                                                    int i11 = C1Y5.A00;
                                                    zA003 = (AbstractC156877Ww.A00 != i11 || (bool7 = AbstractC156877Ww.A01) == null) ? AbstractC156877Ww.A00(c1yeA007, atomicIntegerA15, i11) : bool7.booleanValue();
                                                } else {
                                                    zA003 = boolBZU7.booleanValue();
                                                }
                                                if (zA003) {
                                                    c1517978j.A10 = new PaymentNotificationHandlerImplementation();
                                                    obj7 = C1Y5.A02;
                                                } else {
                                                    obj7 = C1Y5.A03;
                                                }
                                                c1517978j.A2N = obj7;
                                                C18P.A17(c1yeA007);
                                            } catch (Throwable th9) {
                                                th = th9;
                                                j = c1yeA007.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        } catch (Exception e8) {
                                            c1517978j.A2N = C1Y5.A03;
                                            throw e8;
                                        }
                                    }
                                    if (c1517978j.A2N != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.payments.p2p.notificationhandler.PaymentNotificationHandlerImplementation", "displayNotification");
                                        PaymentNotificationHandlerImplementation paymentNotificationHandlerImplementation = c1517978j.A10;
                                        Context context7 = c1517978j.A00;
                                        FbUserSession fbUserSession5 = c1517978j.A01;
                                        PaymentNotification paymentNotification = (PaymentNotification) messagingNotification;
                                        C51S c51s = (C51S) C28231Dh.A01(context7, 65901);
                                        String str6 = paymentNotification.A04;
                                        if (!AbstractC29281Ij.A0D(str6)) {
                                            C06D.A02(str6);
                                        }
                                        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                                        String str7 = paymentNotification.A06;
                                        if (!AbstractC29281Ij.A0A(str7)) {
                                            str6 = str7;
                                        }
                                        UserKey userKey = new UserKey(enumC27841Bf, str6);
                                        C79113lz c79113lz2 = new C79113lz();
                                        c79113lz2.A0A = userKey;
                                        c79113lz2.A0E = null;
                                        C4AG c4agA012 = C876846i.A01(c79113lz2.A00(), null, (C876846i) paymentNotificationHandlerImplementation.A01.get(), false);
                                        if (c4agA012 != null) {
                                            c4agA012.DDv(new C31709ErA(1, paymentNotificationHandlerImplementation, paymentNotification, context7, c51s, fbUserSession5, messagingNotification), C1E5.A01);
                                        }
                                        numA01 = C0RG.A0Y;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA01 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                                } else if (iA00 == 10004) {
                                    if (c1517978j.A2D == null) {
                                        c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                        c1yeA00.A02("messaging.notify.notifications.loggedout.handler.LoggedOutNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h28 = c1517978j.A02;
                                                if (c4h28 == null || (boolBZU6 = c4h28.BZU("com.facebook.messaging.notify.plugins.notifications.loggedout.NotifyNotificationsLoggedoutKillSwitch")) == null) {
                                                    int i12 = C1Y5.A00;
                                                    int i13 = C7ON.A00;
                                                    if (i13 != i12 || (bool6 = C7ON.A01) == null) {
                                                        if (C7ON.A01 == null || i13 != i12) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1yeA00.A03("messaging.notify.notifications.loggedout.NotifyNotificationsLoggedoutKillSwitch");
                                                            try {
                                                                try {
                                                                    C7ON.A01 = true;
                                                                    C7ON.A00 = i12;
                                                                } finally {
                                                                }
                                                            } catch (Exception e9) {
                                                                throw e9;
                                                            }
                                                        }
                                                        zBooleanValue4 = C7ON.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue4 = bool6.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue4 = boolBZU6.booleanValue();
                                                }
                                                if (zBooleanValue4) {
                                                    Context context8 = c1517978j.A00;
                                                    FbUserSession fbUserSessionA095 = A09(c1517978j, context8, 1, 2);
                                                    LoggedOutNotificationHandlerImplementation loggedOutNotificationHandlerImplementation = new LoggedOutNotificationHandlerImplementation();
                                                    loggedOutNotificationHandlerImplementation.A00 = context8;
                                                    loggedOutNotificationHandlerImplementation.A01 = fbUserSessionA095;
                                                    loggedOutNotificationHandlerImplementation.A02 = AbstractC93734aB.A0a();
                                                    loggedOutNotificationHandlerImplementation.A03 = C273518x.A00(49731);
                                                    loggedOutNotificationHandlerImplementation.A04 = C273518x.A00(100514);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0p = loggedOutNotificationHandlerImplementation;
                                                    obj6 = C1Y5.A02;
                                                } else {
                                                    obj6 = C1Y5.A03;
                                                }
                                                c1517978j.A2D = obj6;
                                                C18P.A17(c1yeA00);
                                            } catch (Exception e10) {
                                                c1517978j.A2D = C1Y5.A03;
                                                throw e10;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            j = c1yeA00.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A2D != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.notify.notifications.loggedout.handler.LoggedOutNotificationHandlerImplementation", "displayNotification");
                                        LoggedOutNotificationHandlerImplementation loggedOutNotificationHandlerImplementation2 = c1517978j.A0p;
                                        if (messagingNotification instanceof LoggedOutMessageNotification) {
                                            FbUserSession fbUserSession6 = loggedOutNotificationHandlerImplementation2.A01;
                                            Context context9 = loggedOutNotificationHandlerImplementation2.A00;
                                            LoggedOutMessageNotification loggedOutMessageNotification = (LoggedOutMessageNotification) messagingNotification;
                                            String str8 = loggedOutMessageNotification.A01;
                                            String str9 = loggedOutMessageNotification.A00;
                                            LoggedOutNotificationHandlerImplementation.A00(context9, fbUserSession6, loggedOutNotificationHandlerImplementation2, messagingNotification, str8, str9, str9);
                                            loggedOutMessageNotification.A02 = true;
                                        } else if (messagingNotification instanceof LoggedOutNotification) {
                                            LoggedOutNotification loggedOutNotification = (LoggedOutNotification) messagingNotification;
                                            LoggedOutNotificationHandlerImplementation.A00(loggedOutNotificationHandlerImplementation2.A00, loggedOutNotificationHandlerImplementation2.A01, loggedOutNotificationHandlerImplementation2, messagingNotification, loggedOutNotification.A02, loggedOutNotification.A00, loggedOutNotification.A01);
                                            loggedOutNotification.A03 = true;
                                        }
                                        numA01 = C0RG.A01;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA01 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                                } else if (iA00 == 10001) {
                                    if (c1517978j.A29 == null) {
                                        try {
                                            c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                            c1yeA00.A02("messaging.notify.failedtosend.handler.FailedToSendNotificationHandlerImplementation");
                                            try {
                                                C4H2 c4h29 = c1517978j.A02;
                                                if (c4h29 == null || (boolBZU5 = c4h29.BZU("com.facebook.messaging.notify.plugins.failedtosend.NotifyFailedtosendKillSwitch")) == null) {
                                                    int i14 = C1Y5.A00;
                                                    int i15 = C7OI.A00;
                                                    if (i15 != i14 || (bool5 = C7OI.A01) == null) {
                                                        if (C7OI.A01 == null || i15 != i14) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1yeA00.A03("messaging.notify.failedtosend.NotifyFailedtosendKillSwitch");
                                                            try {
                                                                try {
                                                                    C7OI.A01 = true;
                                                                    C7OI.A00 = i14;
                                                                } finally {
                                                                }
                                                            } catch (Exception e11) {
                                                                throw e11;
                                                            }
                                                        }
                                                        zBooleanValue3 = C7OI.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue3 = bool5.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue3 = boolBZU5.booleanValue();
                                                }
                                                if (zBooleanValue3) {
                                                    Context context10 = c1517978j.A00;
                                                    FbUserSession fbUserSessionA096 = A09(c1517978j, context10, 1, 2);
                                                    FailedToSendNotificationHandlerImplementation failedToSendNotificationHandlerImplementation = new FailedToSendNotificationHandlerImplementation();
                                                    failedToSendNotificationHandlerImplementation.A00 = context10;
                                                    failedToSendNotificationHandlerImplementation.A01 = fbUserSessionA096;
                                                    failedToSendNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                                                    failedToSendNotificationHandlerImplementation.A04 = C273518x.A00(49731);
                                                    failedToSendNotificationHandlerImplementation.A02 = AbstractC93734aB.A0d();
                                                    failedToSendNotificationHandlerImplementation.A05 = C273518x.A00(100514);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0l = failedToSendNotificationHandlerImplementation;
                                                    obj5 = C1Y5.A02;
                                                } else {
                                                    obj5 = C1Y5.A03;
                                                }
                                                c1517978j.A29 = obj5;
                                                C18P.A17(c1yeA00);
                                            } catch (Exception e12) {
                                                c1517978j.A29 = C1Y5.A03;
                                                throw e12;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            j = c1yeA00.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A29 != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.notify.failedtosend.handler.FailedToSendNotificationHandlerImplementation", "displayNotification");
                                        FailedToSendNotificationHandlerImplementation failedToSendNotificationHandlerImplementation2 = c1517978j.A0l;
                                        FailedToSendMessageNotification failedToSendMessageNotification = (FailedToSendMessageNotification) messagingNotification;
                                        if (failedToSendMessageNotification.A00 == null) {
                                            numA01 = C0RG.A0u;
                                        } else {
                                            C4IE c4ie = failedToSendMessageNotification.A01;
                                            if (c4ie == null) {
                                                numA01 = C0RG.A15;
                                            } else {
                                                int iOrdinal = c4ie.ordinal();
                                                if (iOrdinal == 2) {
                                                    Context context11 = failedToSendNotificationHandlerImplementation2.A00;
                                                    strA0k = AbstractC93744aC.A0k(context11.getResources(), 2132029332);
                                                    resources = context11.getResources();
                                                    i2 = 2132029316;
                                                } else if (iOrdinal != 4) {
                                                    if (iOrdinal == 0) {
                                                        Context context12 = failedToSendNotificationHandlerImplementation2.A00;
                                                        strA0k = AbstractC93744aC.A0k(context12.getResources(), 2132018603);
                                                        resources = context12.getResources();
                                                        i2 = 2132031830;
                                                    }
                                                    numA01 = C0RG.A15;
                                                } else {
                                                    Context context13 = failedToSendNotificationHandlerImplementation2.A00;
                                                    strA0k = AbstractC93744aC.A0k(context13.getResources(), 2132029332);
                                                    resources = context13.getResources();
                                                    i2 = 2132029317;
                                                }
                                                String strA0k2 = AbstractC93744aC.A0k(resources, i2);
                                                Context context14 = failedToSendNotificationHandlerImplementation2.A00;
                                                C100474md c100474md = (C100474md) C273318u.A05(context14, 67056);
                                                FbUserSession fbUserSession7 = failedToSendNotificationHandlerImplementation2.A01;
                                                C5V0 c5v0A022 = c100474md.A02(context14, fbUserSession7, failedToSendMessageNotification, 10001);
                                                c5v0A022.A09(C273418w.A00(failedToSendNotificationHandlerImplementation2.A02));
                                                c5v0A022.A0g = true;
                                                c5v0A022.A0K(strA0k);
                                                c5v0A022.A0J(strA0k2);
                                                c5v0A022.A0L(strA0k2);
                                                c5v0A022.A0M(true);
                                                ((C126535xZ) C273418w.A0D(failedToSendNotificationHandlerImplementation2.A04)).A00(c5v0A022, fbUserSession7, null, new C4MI(), null);
                                                ThreadKey threadKey2 = failedToSendMessageNotification.A00;
                                                Uri uriA0H = threadKey2 == null ? AbstractC93734aB.A0H("fb-messenger://threads") : AbstractC93754aD.A0V(failedToSendNotificationHandlerImplementation2.A03).A09(threadKey2);
                                                C24750yX.A0F(uriA0H);
                                                Intent intentA0D3 = AbstractC93734aB.A0D(uriA0H);
                                                A0S(intentA0D3);
                                                intentA0D3.putExtra("send_failure_reason", failedToSendMessageNotification.A01);
                                                Context context15 = failedToSendNotificationHandlerImplementation2.A00;
                                                c5v0A022.A0A(((C126775xz) C273318u.A05(context15, 100516)).A05(intentA0D3, failedToSendMessageNotification, 10001));
                                                A0Z(c5v0A022, failedToSendMessageNotification, C273318u.A05(context15, 67054), 10001);
                                                ((C5JQ) C273418w.A0D(failedToSendNotificationHandlerImplementation2.A05)).A02(failedToSendNotificationHandlerImplementation2.A01, failedToSendMessageNotification);
                                                numA01 = C0RG.A01;
                                            }
                                        }
                                        failedToSendMessageNotification.A02 = true;
                                        ((MessagingNotification) failedToSendMessageNotification).A00 = true;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA01 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                                } else if (iA00 == 10015) {
                                    C1YE c1ye2 = c1517978j.A2H;
                                    if (c1ye2 == 0) {
                                        try {
                                            c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                            c1yeA00.A02("messaging.notify.notifications.uri.handler.UriNotificationHandlerImplementation");
                                            try {
                                                C4H2 c4h210 = c1517978j.A02;
                                                if (c4h210 == null || (boolBZU4 = c4h210.BZU("com.facebook.messaging.notify.plugins.notifications.uri.NotifyNotificationsUriKillSwitch")) == null) {
                                                    int i16 = C1Y5.A00;
                                                    int i17 = C7OP.A00;
                                                    if (i17 != i16 || (bool4 = C7OP.A01) == null) {
                                                        if (C7OP.A01 == null || i17 != i16) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1yeA00.A03("messaging.notify.notifications.uri.NotifyNotificationsUriKillSwitch");
                                                            try {
                                                                try {
                                                                    C7OP.A01 = true;
                                                                    C7OP.A00 = i16;
                                                                } catch (Exception e13) {
                                                                    throw e13;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        zBooleanValue2 = C7OP.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue2 = bool4.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue2 = boolBZU4.booleanValue();
                                                }
                                                if (zBooleanValue2) {
                                                    Context context16 = c1517978j.A00;
                                                    FbUserSession fbUserSessionA097 = A09(c1517978j, context16, 1, 2);
                                                    UriNotificationHandlerImplementation uriNotificationHandlerImplementation = new UriNotificationHandlerImplementation();
                                                    uriNotificationHandlerImplementation.A00 = context16;
                                                    uriNotificationHandlerImplementation.A01 = fbUserSessionA097;
                                                    uriNotificationHandlerImplementation.A02 = C273518x.A00(100514);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0u = uriNotificationHandlerImplementation;
                                                    obj4 = C1Y5.A02;
                                                } else {
                                                    obj4 = C1Y5.A03;
                                                }
                                                c1517978j.A2H = obj4;
                                                C18P.A17(c1yeA00);
                                            } catch (Exception e14) {
                                                c1517978j.A2H = C1Y5.A03;
                                                throw e14;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            j = c1ye2.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A2H != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.notify.notifications.uri.handler.UriNotificationHandlerImplementation", "displayNotification");
                                        UriNotificationHandlerImplementation uriNotificationHandlerImplementation2 = c1517978j.A0u;
                                        UriNotification uriNotification = (UriNotification) messagingNotification;
                                        Uri uriA0F = AbstractC93734aB.A0F(uriNotification.A06);
                                        Intent intentA0D4 = AbstractC93734aB.A0D(uriA0F);
                                        A0R(intentA0D4);
                                        String str10 = uriNotification.A03;
                                        RoomSuggestionLogData roomSuggestionLogData = new RoomSuggestionLogData();
                                        roomSuggestionLogData.A02 = -1L;
                                        roomSuggestionLogData.A05 = null;
                                        roomSuggestionLogData.A00 = -1;
                                        roomSuggestionLogData.A01 = -1;
                                        roomSuggestionLogData.A04 = "notif_friend_create";
                                        roomSuggestionLogData.A03 = str10;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        intentA0D4.putExtra("room_suggestion_log_data_key", roomSuggestionLogData);
                                        try {
                                            queryParameter = uriA0F.getQueryParameter("artPickerSectionId");
                                        } catch (Exception unused) {
                                            queryParameter = ConstantsKt.CAMERA_ID_FRONT;
                                        }
                                        try {
                                            queryParameter2 = uriA0F.getQueryParameter(AbstractC76793hO.A00(431));
                                        } catch (Exception unused2) {
                                            C18960nH.A0N("UriNotificationHandlerImplementation", "sectionId or compositionId is not a long, uri = %s", uriA0F.toString());
                                            j3 = 0;
                                            if (queryParameter != null) {
                                                intentA0D4.putExtra(AbstractC76793hO.A00(381), queryParameter);
                                                intentA0D4.putExtra(AbstractC76793hO.A00(432), j3);
                                            }
                                            Context context17 = uriNotificationHandlerImplementation2.A00;
                                            C126775xz c126775xz = (C126775xz) C273318u.A05(context17, 100516);
                                            PendingIntent pendingIntentA052 = c126775xz.A05(intentA0D4, uriNotification, iA00);
                                            PendingIntent pendingIntentA0D = c126775xz.A0D(uriNotification, null, iA00);
                                            C100474md c100474md2 = (C100474md) C273318u.A05(context17, 67056);
                                            FbUserSession fbUserSession8 = uriNotificationHandlerImplementation2.A01;
                                            C5V0 c5v0A023 = c100474md2.A02(context17, fbUserSession8, uriNotification, iA00);
                                            c5v0A023.A0K(uriNotification.A05);
                                            String str11 = uriNotification.A01;
                                            c5v0A023.A0J(str11);
                                            c5v0A023.A0L(uriNotification.A04);
                                            A0J(pendingIntentA052, pendingIntentA0D, c5v0A023, str11);
                                            AnonymousClass531.A03(c5v0A023, (AnonymousClass531) C273318u.A05(context17, 67054), messagingNotification, null, 10015);
                                            uriNotification.A07 = true;
                                            ((MessagingNotification) uriNotification).A00 = true;
                                            C5JQ.A00(fbUserSession8, uriNotificationHandlerImplementation2.A02, uriNotification);
                                            numA01 = C0RG.A01;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                            }
                                            c1ye.A00();
                                            if (numA01 != C0RG.A01) {
                                            }
                                            ((C5JQ) this.A0O.get()).A02(fbUserSessionA08, messagingNotification);
                                        }
                                        if (queryParameter2 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        j3 = Long.parseLong(queryParameter2);
                                        if (queryParameter != null && !queryParameter.equals(ConstantsKt.CAMERA_ID_FRONT) && j3 >= 0) {
                                            intentA0D4.putExtra(AbstractC76793hO.A00(381), queryParameter);
                                            intentA0D4.putExtra(AbstractC76793hO.A00(432), j3);
                                        }
                                        Context context172 = uriNotificationHandlerImplementation2.A00;
                                        C126775xz c126775xz2 = (C126775xz) C273318u.A05(context172, 100516);
                                        PendingIntent pendingIntentA0522 = c126775xz2.A05(intentA0D4, uriNotification, iA00);
                                        PendingIntent pendingIntentA0D2 = c126775xz2.A0D(uriNotification, null, iA00);
                                        C100474md c100474md22 = (C100474md) C273318u.A05(context172, 67056);
                                        FbUserSession fbUserSession82 = uriNotificationHandlerImplementation2.A01;
                                        C5V0 c5v0A0232 = c100474md22.A02(context172, fbUserSession82, uriNotification, iA00);
                                        c5v0A0232.A0K(uriNotification.A05);
                                        String str112 = uriNotification.A01;
                                        c5v0A0232.A0J(str112);
                                        c5v0A0232.A0L(uriNotification.A04);
                                        A0J(pendingIntentA0522, pendingIntentA0D2, c5v0A0232, str112);
                                        AnonymousClass531.A03(c5v0A0232, (AnonymousClass531) C273318u.A05(context172, 67054), messagingNotification, null, 10015);
                                        uriNotification.A07 = true;
                                        ((MessagingNotification) uriNotification).A00 = true;
                                        C5JQ.A00(fbUserSession82, uriNotificationHandlerImplementation2.A02, uriNotification);
                                        numA01 = C0RG.A01;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA01 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                                } else if (iA00 == 10016) {
                                    if (c1517978j.A2F == null) {
                                        C1YE c1yeA008 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                        c1yeA008.A02("messaging.notify.notifications.stalenotif.handler.StaleNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h211 = c1517978j.A02;
                                                if (c4h211 == null || (boolBZU3 = c4h211.BZU("com.facebook.messaging.notify.plugins.notifications.stalenotif.NotifyNotificationsStalenotifKillSwitch")) == null) {
                                                    int i18 = C1Y5.A00;
                                                    zA002 = (AbstractC156837Wr.A00 != i18 || (bool3 = AbstractC156837Wr.A01) == null) ? AbstractC156837Wr.A00(c1yeA008, atomicIntegerA15, i18) : bool3.booleanValue();
                                                } else {
                                                    zA002 = boolBZU3.booleanValue();
                                                }
                                                if (zA002) {
                                                    Context context18 = c1517978j.A00;
                                                    FbUserSession fbUserSessionA098 = A09(c1517978j, context18, 1, 2);
                                                    StaleNotificationHandlerImplementation staleNotificationHandlerImplementation = new StaleNotificationHandlerImplementation();
                                                    staleNotificationHandlerImplementation.A00 = context18;
                                                    staleNotificationHandlerImplementation.A01 = fbUserSessionA098;
                                                    staleNotificationHandlerImplementation.A02 = AbstractC93734aB.A0a();
                                                    staleNotificationHandlerImplementation.A03 = C273518x.A00(100514);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0s = staleNotificationHandlerImplementation;
                                                    obj3 = C1Y5.A02;
                                                } else {
                                                    obj3 = C1Y5.A03;
                                                }
                                                c1517978j.A2F = obj3;
                                                C18P.A17(c1yeA008);
                                            } catch (Exception e15) {
                                                c1517978j.A2F = C1Y5.A03;
                                                throw e15;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            j = c1yeA008.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A2F != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.notify.notifications.stalenotif.handler.StaleNotificationHandlerImplementation", "displayNotification");
                                        StaleNotificationHandlerImplementation staleNotificationHandlerImplementation2 = c1517978j.A0s;
                                        StaleNotification staleNotification = (StaleNotification) messagingNotification;
                                        C273418w.A0G(staleNotificationHandlerImplementation2.A02);
                                        Intent intentA0D5 = AbstractC93734aB.A0D(AbstractC93734aB.A0G("fb-messenger://threads"));
                                        A0R(intentA0D5);
                                        Context context19 = staleNotificationHandlerImplementation2.A00;
                                        C126775xz c126775xz3 = (C126775xz) C273318u.A05(context19, 100516);
                                        PendingIntent pendingIntentA0A = c126775xz3.A0A(intentA0D5, staleNotification, null, iA00);
                                        PendingIntent pendingIntentA0D3 = c126775xz3.A0D(staleNotification, null, iA00);
                                        C100474md c100474md3 = (C100474md) C273318u.A05(context19, 67056);
                                        FbUserSession fbUserSession9 = staleNotificationHandlerImplementation2.A01;
                                        C5V0 c5v0A024 = c100474md3.A02(context19, fbUserSession9, staleNotification, iA00);
                                        c5v0A024.A0K(staleNotification.A02);
                                        c5v0A024.A0J(staleNotification.A00);
                                        c5v0A024.A0L(staleNotification.A01);
                                        c5v0A024.A0A(pendingIntentA0A);
                                        c5v0A024.A0B(pendingIntentA0D3);
                                        c5v0A024.A0M(true);
                                        AnonymousClass531.A03(c5v0A024, (AnonymousClass531) C273318u.A05(context19, 67054), messagingNotification, null, 10016);
                                        staleNotification.A03 = true;
                                        ((MessagingNotification) staleNotification).A00 = true;
                                        C5JQ.A00(fbUserSession9, staleNotificationHandlerImplementation2.A03, staleNotification);
                                        numA01 = C0RG.A01;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA01 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                                } else if (iA00 == 10018) {
                                    if (c1517978j.A2i == null) {
                                        C1YE c1yeA009 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                        c1yeA009.A02("messaging.wellbeing.unknowncontact.messagerequests.notify.handler.MessageRequestNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h212 = c1517978j.A02;
                                                if (c4h212 == null || (boolBZU2 = c4h212.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.notify.WellbeingUnknowncontactMessagerequestsNotifyKillSwitch")) == null) {
                                                    int i19 = C1Y5.A00;
                                                    zA00 = (C7X7.A00 != i19 || (bool2 = C7X7.A01) == null) ? C7X7.A00(c1yeA009, atomicIntegerA15, i19) : bool2.booleanValue();
                                                } else {
                                                    zA00 = boolBZU2.booleanValue();
                                                }
                                                if (zA00) {
                                                    Context context20 = c1517978j.A00;
                                                    FbUserSession fbUserSessionA099 = A09(c1517978j, context20, 1, 2);
                                                    MessageRequestNotificationHandlerImplementation messageRequestNotificationHandlerImplementation = new MessageRequestNotificationHandlerImplementation();
                                                    messageRequestNotificationHandlerImplementation.A00 = context20;
                                                    messageRequestNotificationHandlerImplementation.A01 = fbUserSessionA099;
                                                    messageRequestNotificationHandlerImplementation.A02 = C273518x.A00(100487);
                                                    messageRequestNotificationHandlerImplementation.A03 = AbstractC93734aB.A0a();
                                                    messageRequestNotificationHandlerImplementation.A04 = C273518x.A00(100514);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A1M = messageRequestNotificationHandlerImplementation;
                                                    obj2 = C1Y5.A02;
                                                } else {
                                                    obj2 = C1Y5.A03;
                                                }
                                                c1517978j.A2i = obj2;
                                                C18P.A17(c1yeA009);
                                            } catch (Throwable th14) {
                                                th = th14;
                                                j = c1yeA009.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        } catch (Exception e16) {
                                            c1517978j.A2i = C1Y5.A03;
                                            throw e16;
                                        }
                                    }
                                    if (c1517978j.A2i != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.notify.handler.MessageRequestNotificationHandlerImplementation", "displayNotification");
                                        MessageRequestNotificationHandlerImplementation messageRequestNotificationHandlerImplementation2 = c1517978j.A1M;
                                        MessageRequestNotification messageRequestNotification = (MessageRequestNotification) messagingNotification;
                                        C4A5 c4a5A03 = C1CO.A03();
                                        C1DO c1do = C1DO.A0A;
                                        int i20 = C18N.A1V(c1do, c4a5A03, 72339859288886492L) ? HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS : 10018;
                                        ThreadKey threadKey3 = messageRequestNotification.A00;
                                        C872844f c872844f = (C872844f) AbstractC272018e.A05(100496);
                                        FbUserSession fbUserSession10 = messageRequestNotificationHandlerImplementation2.A01;
                                        if (c872844f.A00(fbUserSession10, messageRequestNotification)) {
                                            GEC gec = (GEC) C273418w.A0D(messageRequestNotificationHandlerImplementation2.A02);
                                            intentA0D = ((PackageManager) C273418w.A0D(gec.A0B)).getLaunchIntentForPackage(((Context) gec.A00.get()).getPackageName());
                                        } else {
                                            intentA0D = (threadKey3 == null || threadKey3.A1L() || !C18N.A1V(c1do, C1CO.A03(), 72341517146004465L)) ? AbstractC93734aB.A0D(C0C4.A04(AbstractC76793hO.A00(467))) : C122035or.A01(messageRequestNotificationHandlerImplementation2.A03, threadKey3);
                                        }
                                        Context context21 = messageRequestNotificationHandlerImplementation2.A00;
                                        C126775xz c126775xz4 = (C126775xz) C273318u.A05(context21, 100516);
                                        if (intentA0D != null) {
                                            A0R(intentA0D);
                                            pendingIntentA05 = c126775xz4.A05(intentA0D, messageRequestNotification, i20);
                                        } else {
                                            pendingIntentA05 = null;
                                        }
                                        PendingIntent pendingIntentA0D4 = c126775xz4.A0D(messageRequestNotification, null, i20);
                                        C5V0 c5v0A025 = ((C100474md) C273318u.A05(context21, 67056)).A02(context21, fbUserSession10, messageRequestNotification, i20);
                                        c5v0A025.A0K(messageRequestNotification.A06);
                                        c5v0A025.A0J(messageRequestNotification.A02);
                                        C24750yX.A0G(context21, 0);
                                        ((C1518078k) c5v0A025).A01 = C0DE.A01(context21, R.attr._name_removed__res_0x7f040a24, context21.getColor(C01872._name_removed__res_0x7f1802a5));
                                        c5v0A025.A0A(pendingIntentA05);
                                        c5v0A025.A0B(pendingIntentA0D4);
                                        c5v0A025.A0I(new NotificationCompat$BigTextStyle());
                                        c5v0A025.A0M(true);
                                        AnonymousClass531 anonymousClass531 = (AnonymousClass531) C273318u.A05(context21, 67054);
                                        if (threadKey3 != null && !threadKey3.A1L() && C18N.A1V(c1do, C1CO.A03(), 72341517146004465L)) {
                                            i20 = MessageRequestNotificationHandlerImplementation.A05;
                                            MessageRequestNotificationHandlerImplementation.A05 = i20 + 1;
                                        }
                                        AnonymousClass531.A03(c5v0A025, anonymousClass531, messagingNotification, null, i20);
                                        messageRequestNotification.A08 = true;
                                        ((MessagingNotification) messageRequestNotification).A00 = true;
                                        C5JQ.A00(fbUserSession10, messageRequestNotificationHandlerImplementation2.A04, messageRequestNotification);
                                        if (C18N.A1V(c1do, C1CO.A03(), 72339859288886492L)) {
                                            ((GEC) C273418w.A0D(messageRequestNotificationHandlerImplementation2.A02)).A02(fbUserSession10);
                                        }
                                        numA01 = C0RG.A01;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA01 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                                } else {
                                    if (iA00 != 10019) {
                                        A0L(context, fbUserSessionA08, c1517978j, c7xn, messagingNotification, c1ye, this, enumC83273tb, atomicIntegerA15, iA00);
                                        return;
                                    }
                                    if (c1517978j.A2I == null) {
                                        c1yeA00 = C1517978j.A00(c1517978j, atomicIntegerA15);
                                        c1yeA00.A02("messaging.notify.preregpush.handler.PreRegPushNotificationHandlerImplementation");
                                        try {
                                            try {
                                                C4H2 c4h213 = c1517978j.A02;
                                                if (c4h213 == null || (boolBZU = c4h213.BZU("com.facebook.messaging.notify.plugins.preregpush.NotifyPreregpushKillSwitch")) == null) {
                                                    int i21 = C1Y5.A00;
                                                    int i22 = C7OR.A00;
                                                    if (i22 != i21 || (bool = C7OR.A01) == null) {
                                                        if (C7OR.A01 == null || i22 != i21) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1yeA00.A03("messaging.notify.preregpush.NotifyPreregpushKillSwitch");
                                                            try {
                                                                try {
                                                                    C7OR.A01 = true;
                                                                    C7OR.A00 = i21;
                                                                } catch (Exception e17) {
                                                                    throw e17;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        zBooleanValue = C7OR.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue = bool.booleanValue();
                                                    }
                                                } else {
                                                    zBooleanValue = boolBZU.booleanValue();
                                                }
                                                if (zBooleanValue) {
                                                    Context context22 = c1517978j.A00;
                                                    FbUserSession fbUserSessionA0910 = A09(c1517978j, context22, 1, 2);
                                                    PreRegPushNotificationHandlerImplementation preRegPushNotificationHandlerImplementation = new PreRegPushNotificationHandlerImplementation();
                                                    preRegPushNotificationHandlerImplementation.A00 = context22;
                                                    preRegPushNotificationHandlerImplementation.A01 = fbUserSessionA0910;
                                                    preRegPushNotificationHandlerImplementation.A03 = C273518x.A00(131194);
                                                    preRegPushNotificationHandlerImplementation.A02 = C273518x.A00(100487);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1517978j.A0v = preRegPushNotificationHandlerImplementation;
                                                    obj = C1Y5.A02;
                                                } else {
                                                    obj = C1Y5.A03;
                                                }
                                                c1517978j.A2I = obj;
                                                C18P.A17(c1yeA00);
                                            } catch (Exception e18) {
                                                c1517978j.A2I = C1Y5.A03;
                                                throw e18;
                                            }
                                        } finally {
                                            th = th;
                                            if (!zA0F2) {
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c1517978j.A2I != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.notify.preregpush.handler.PreRegPushNotificationHandlerImplementation", "displayNotification");
                                        PreRegPushNotificationHandlerImplementation preRegPushNotificationHandlerImplementation2 = c1517978j.A0v;
                                        numA01 = ((GEC) C273418w.A0D(preRegPushNotificationHandlerImplementation2.A02)).A01(((PackageManager) C273418w.A0D(preRegPushNotificationHandlerImplementation2.A03)).getLaunchIntentForPackage(preRegPushNotificationHandlerImplementation2.A00.getPackageName()), null, preRegPushNotificationHandlerImplementation2.A01, (SimpleMessageNotification) messagingNotification, 10019);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        if (numA01 != C0RG.A01) {
                                        }
                                    }
                                    c1ye.A00();
                                    A0Q(context, fbUserSessionA08, c7xn, messagingNotification, iA00, iA00);
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        } catch (Exception e19) {
                            throw e19;
                        }
                    }
                    ((C5JQ) this.A0O.get()).A02(fbUserSessionA08, messagingNotification);
                } finally {
                    th = th;
                    if (!zA0F) {
                    }
                    i = 820237276;
                    C0CT.A00(j, i);
                    throw th;
                }
            } catch (Exception e20) {
                throw e20;
            }
        } catch (Throwable th16) {
            c1ye.A00();
            throw th16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:380:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0117 A[PHI: r14
      0x0117: PHI (r14v2 boolean) = (r14v1 boolean), (r14v1 boolean), (r14v21 boolean) binds: [B:394:0x0113, B:395:0x0115, B:392:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:451:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0a36  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x0ada  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x0ae8  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0bc5  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0bdf  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0326 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A0i(FbUserSession fbUserSession, NewMessageNotification newMessageNotification) throws Throwable {
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        String str3;
        Integer num;
        C23941BRs c23941BRs;
        C1ZI c1zi;
        StringBuilder sbA0k;
        String str4;
        String str5;
        ThreadKey threadKey;
        boolean z4;
        boolean z5;
        int i;
        C126565xc c126565xc;
        boolean z6;
        Integer numA07;
        boolean z7;
        CharSequence quantityString;
        PendingIntent pendingIntentA01;
        String str6;
        ThreadKey threadKey2;
        SecretString secretString;
        User userA0Y;
        ThreadSummary threadSummaryA0X;
        Intent intentA05;
        PendingIntent pendingIntentA0B;
        String string;
        boolean z8;
        C0M4 c0m4 = this.A0M;
        C126345wz c126345wzA01 = ((C126335wy) c0m4.get()).A01(newMessageNotification);
        C0M4 c0m42 = this.A0D;
        C5RE c5re = (C5RE) c0m42.get();
        PushProperty pushProperty = ((MessagingNotification) newMessageNotification).A03;
        c5re.A01(pushProperty, "maybeShowStatusBarNotification", null);
        AbstractC31411Sq.A00().Bzf(newMessageNotification.A06);
        C82913sv.A03((C82913sv) this.A0y.get(), C0RG.A0T, newMessageNotification.A06);
        if (pushProperty != null) {
            str = pushProperty.A0A;
            str2 = pushProperty.A0C;
        } else {
            str = null;
            str2 = null;
        }
        ThreadKey threadKeyA04 = newMessageNotification.A04();
        if (threadKeyA04 == null) {
            C4JZ c4jzA00 = AbstractC31411Sq.A00();
            String strA00 = AbstractC126435xG.A00(newMessageNotification);
            Integer num2 = C0RG.A0u;
            c4jzA00.CHy(strA00, num2, null);
            C94424bR c94424bR = (C94424bR) this.A0p.get();
            String strA05 = newMessageNotification.A05();
            String string2 = Integer.toString(newMessageNotification.A0H);
            C0M4 c0m43 = this.A0F;
            c0m43.get();
            c94424bR.A03(C82823sl.A01(newMessageNotification), "open_message", "notif_suppressed", strA05, string2, "showNewMessageNotification: threadKey is null.");
            c126345wzA01.A02("threadkey_is_null", null);
            AbstractC93734aB.A0l(c0m43).A0G(AnonymousClass641.A00, newMessageNotification, "handler_null_threadkey", true);
            this.A0g.Bet("notif_processing", AbstractC10760Rg.A0x("Notification dropped (ThreadKey is null), messageId:", str, ", notificationId:", str2));
            return num2;
        }
        Message message = newMessageNotification.A0I;
        C4MI c4mi = newMessageNotification.A0J;
        ThreadKey threadKey3 = message.A0V;
        C0M4 c0m44 = this.A0d;
        Message messageA01 = ((C126465xR) c0m44.get()).A01(threadKeyA04, message.A1f, message.A1q);
        if (messageA01 != null) {
            z = messageA01.A2E;
        }
        C86203zr c86203zr = (C86203zr) C272118f.A01(68736);
        String str7 = newMessageNotification.A0M;
        int i2 = newMessageNotification.A0H;
        boolean zA1S = AnonymousClass001.A1S(c86203zr.A02.get(new C86213zs(i2, str7)));
        Boolean bool = message.A1E;
        if (bool != null) {
            z2 = bool.booleanValue();
        }
        if (z) {
            z3 = message.A2E ? false : true;
        }
        if (!z2) {
            boolean z9 = false;
            if (z3) {
                z9 = true;
                if (!z2 || messageA01 != null) {
                    if (!message.A2E || messageA01 == null) {
                        Preconditions.checkNotNull(c4mi);
                        if (!c4mi.A05 || (z2 && zA1S)) {
                            AbstractC272018e.A05(67558);
                            boolean zA06 = newMessageNotification.A06();
                            String str8 = null;
                            if (pushProperty != null) {
                                str5 = pushProperty.A0A;
                                str8 = pushProperty.A0C;
                            } else {
                                str5 = null;
                            }
                            boolean z10 = false;
                            if (zA06) {
                                EnumC89274Ei enumC89274Ei = newMessageNotification.A0K;
                                if (enumC89274Ei == EnumC89274Ei.A03 || enumC89274Ei == EnumC89274Ei.A02) {
                                    boolean z11 = newMessageNotification.A0B ? false : true;
                                    if (z11) {
                                        A08();
                                        if (!A0e(threadKeyA04)) {
                                            zA06 = false;
                                            if (A0f(newMessageNotification)) {
                                                zA06 = true;
                                            }
                                        }
                                    }
                                    if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                                        if (!zA06) {
                                            AbstractC31411Sq.A00().CI0(AbstractC126435xG.A00(newMessageNotification), C0RG.A06);
                                            this.A0g.Bet("notif_processing", AbstractC10760Rg.A0x("Notification dropped (User is actively reading messages), messageId:", str5, ", notificationId:", str8));
                                        }
                                        synchronized (C126495xU.A01) {
                                        }
                                    } else if (A00() == null || !((A0d(threadKeyA04) || A0b()) && pushProperty != null && pushProperty.A04 == EnumC110885Ia.A0M)) {
                                        zA06 = true;
                                        synchronized (C126495xU.A01) {
                                            threadKey = C126495xU.A00;
                                        }
                                        if (zA06) {
                                            if (threadKey == null || !threadKey.equals(threadKeyA04)) {
                                                if (((C48202Ak) this.A04.get()).A01() && (!newMessageNotification.BZ9()) && ((C5RF) this.A05.get()).A0B(fbUserSession, threadKeyA04)) {
                                                    AbstractC31411Sq.A00().CI0(AbstractC126435xG.A00(newMessageNotification), C0RG.A1E);
                                                    ((C5RE) c0m42.get()).A01(pushProperty, "maybeShowStatusBarNotification", "bubble currently expanded");
                                                    this.A0g.Bet("notif_processing", AbstractC10760Rg.A0x("Notification dropped (Bubble currently expanded), messageId:", str5, ", notificationId:", str8));
                                                }
                                                if (newMessageNotification.A09) {
                                                }
                                                ((C5RE) c0m42.get()).A01(pushProperty, "maybeShowStatusBarNotification", AbstractC10760Rg.A1D("show notification = ", z4));
                                            } else {
                                                AbstractC31411Sq.A00().CI0(AbstractC126435xG.A00(newMessageNotification), C0RG.A1D);
                                                ((C5RE) c0m42.get()).A01(pushProperty, "maybeShowStatusBarNotification", "Chat Heads currently expanded");
                                                this.A0g.Bet("notif_processing", AbstractC10760Rg.A0x("Notification dropped (ChatHead currently expanded), messageId:", str5, ", notificationId:", str8));
                                                zA06 = false;
                                            }
                                            z10 = zA06;
                                            if (newMessageNotification.A09) {
                                            }
                                            ((C5RE) c0m42.get()).A01(pushProperty, "maybeShowStatusBarNotification", AbstractC10760Rg.A1D("show notification = ", z4));
                                        } else {
                                            z10 = zA06;
                                            z4 = newMessageNotification.A09 ? true : z10;
                                            ((C5RE) c0m42.get()).A01(pushProperty, "maybeShowStatusBarNotification", AbstractC10760Rg.A1D("show notification = ", z4));
                                        }
                                    } else {
                                        ((C5RE) c0m42.get()).A01(pushProperty, "maybeShowStatusBarNotification", "logged in as page and user is actively reading messages");
                                        zA06 = false;
                                        AbstractC31411Sq.A00().CI0(AbstractC126435xG.A00(newMessageNotification), C0RG.A06);
                                        this.A0g.Bet("notif_processing", AbstractC10760Rg.A0x("Notification dropped (User is actively reading messages), messageId:", str5, ", notificationId:", str8));
                                        synchronized (C126495xU.A01) {
                                        }
                                    }
                                }
                            } else {
                                AbstractC31411Sq.A00().CI0(AbstractC126435xG.A00(newMessageNotification), C0RG.A1F);
                                ((C5RE) c0m42.get()).A01(pushProperty, "maybeShowStatusBarNotification", "notif cannot be notified");
                                this.A0g.Bet("notif_processing", AbstractC10760Rg.A0x("Notification dropped (Notification can not be notified), messageId:", str5, ", notificationId:", str8));
                                z4 = false;
                            }
                            if (z4) {
                                if (!newMessageNotification.A09) {
                                    C28051Cd c28051CdA00 = ((C1DM) AbstractC272018e.A05(68059)).A00(threadKeyA04);
                                    String strA01 = AbstractC872744d.A01(message);
                                    int iA00 = strA01 == null ? 0 : AbstractC872744d.A00((C4uf) C1C7.A04(fbUserSession, 49198), threadKeyA04, strA01);
                                    C48c c48cA0V = C18P.A0V(this.A09);
                                    c48cA0V.Ck8(c28051CdA00, iA00);
                                    c48cA0V.commit();
                                }
                                C272118f.A01(68784);
                                C208089uI c208089uIA00 = C4HS.A00(message);
                                if (c208089uIA00 == null) {
                                    if (C2A7.A0U(message)) {
                                        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
                                        if (genericAdminMessageInfo != null) {
                                            String string3 = threadKeyA04.toString();
                                            boolean z12 = genericAdminMessageInfo.A0M;
                                            String str9 = genericAdminMessageInfo.A0G;
                                            C0M4 c0m45 = this.A0N;
                                            Intent intentA00 = ((C4UQ) this.A06.get()).A00(threadKeyA04, AbstractC93754aD.A0X(fbUserSession, c0m45, threadKeyA04), "multiway_join_via_push_notification", str9, null, z12);
                                            Context context = this.A00;
                                            intentA00.setPackage(context.getPackageName());
                                            intentA00.addCategory("android.intent.category.DEFAULT");
                                            C0M4 c0m46 = this.A0K;
                                            PendingIntent pendingIntentA0C = ((C126775xz) c0m46.get()).A0C(intentA00, newMessageNotification, string3, z12 ? ECE.A00(118) : ECE.A00(115), null, 10041);
                                            if (pendingIntentA0C != null) {
                                                boolean zA0M = ((AnonymousClass463) C1C7.A04(fbUserSession, 66124)).A0M(fbUserSession);
                                                String strA012 = ((C45A) C1C7.A04(fbUserSession, 32934)).A01(message, AbstractC93754aD.A0X(fbUserSession, c0m45, threadKeyA04));
                                                C5V0 c5v0A02 = ((C100474md) this.A0I.get()).A02(context, fbUserSession, newMessageNotification, 10041);
                                                ((C1518078k) c5v0A02).A01 = C0DE.A01(context, R.attr._name_removed__res_0x7f040a24, context.getColor(C01872._name_removed__res_0x7f1802a5));
                                                c5v0A02.A0R = "call";
                                                c5v0A02.A0K(strA012);
                                                c5v0A02.A0J(AbstractC93734aB.A13(message));
                                                if (zA0M) {
                                                    ((C1518078k) c5v0A02).A03 = -2;
                                                    if (((C40351pV) this.A0V.get()).A03()) {
                                                        C0M4 c0m47 = this.A0T;
                                                        if (((C40341pU) c0m47.get()).A0H() != null) {
                                                            c5v0A02.A0S = ((C40341pU) c0m47.get()).A0H();
                                                        }
                                                    }
                                                } else {
                                                    ((C1518078k) c5v0A02).A03 = 2;
                                                    CharSequence charSequenceA02 = (!c4mi.A04 || ((KeyguardManager) this.A0B.get()).inKeyguardRestrictedInputMode() || !((PowerManager) this.A0b.get()).isScreenOn() || A0e(threadKeyA04)) ? ((C5xX) this.A0e.get()).A02(fbUserSession, message, newMessageNotification.A0D) : "";
                                                    c5v0A02.A0L(charSequenceA02);
                                                    ((C126535xZ) this.A0J.get()).A00(c5v0A02, fbUserSession, threadKeyA04, c4mi, newMessageNotification.A0L);
                                                    A0a(c5v0A02, newMessageNotification);
                                                    c5v0A02.A0A(pendingIntentA0C);
                                                    c5v0A02.A0C(pendingIntentA0C, context.getString(2132035433), 0);
                                                    if (((C872844f) this.A07.get()).A00(fbUserSession, newMessageNotification)) {
                                                        intentA05 = ((C122035or) this.A0G.get()).A05(threadKeyA04, EnumC28021Bz.A1o);
                                                        intentA05.setFlags(67108864);
                                                    } else {
                                                        intentA05 = ((PackageManager) this.A0Z.get()).getLaunchIntentForPackage(context.getPackageName());
                                                        if (intentA05 == null) {
                                                            pendingIntentA0B = null;
                                                        }
                                                        c5v0A02.A0C(pendingIntentA0B, context.getString(2132035434), 0);
                                                        c5v0A02.A0B(((C126775xz) c0m46.get()).A0D(newMessageNotification, string3, 10041));
                                                        ((C876846i) c0m45.get()).A08(fbUserSession, newMessageNotification, new GoM(c5v0A02, fbUserSession, threadKeyA04, newMessageNotification, this, string3));
                                                        numA07 = C0RG.A0Y;
                                                    }
                                                    intentA05.putExtra("from_notification", true);
                                                    intentA05.putExtra("trigger", "notification");
                                                    if (((Boolean) AbstractC272018e.A07(FbInjector.A00(), 69053)).booleanValue()) {
                                                        A08();
                                                        if (!A0e(threadKeyA04)) {
                                                            intentA05.putExtra("prefer_chat_if_possible", true);
                                                        }
                                                    }
                                                    pendingIntentA0B = ((C126775xz) c0m46.get()).A0B(intentA05, newMessageNotification, string3, 10041);
                                                    c5v0A02.A0C(pendingIntentA0B, context.getString(2132035434), 0);
                                                    c5v0A02.A0B(((C126775xz) c0m46.get()).A0D(newMessageNotification, string3, 10041));
                                                    ((C876846i) c0m45.get()).A08(fbUserSession, newMessageNotification, new GoM(c5v0A02, fbUserSession, threadKeyA04, newMessageNotification, this, string3));
                                                    numA07 = C0RG.A0Y;
                                                }
                                                c5v0A02.A0L(charSequenceA02);
                                                ((C126535xZ) this.A0J.get()).A00(c5v0A02, fbUserSession, threadKeyA04, c4mi, newMessageNotification.A0L);
                                                A0a(c5v0A02, newMessageNotification);
                                                c5v0A02.A0A(pendingIntentA0C);
                                                c5v0A02.A0C(pendingIntentA0C, context.getString(2132035433), 0);
                                                if (((C872844f) this.A07.get()).A00(fbUserSession, newMessageNotification)) {
                                                }
                                                intentA05.putExtra("from_notification", true);
                                                intentA05.putExtra("trigger", "notification");
                                                if (((Boolean) AbstractC272018e.A07(FbInjector.A00(), 69053)).booleanValue()) {
                                                }
                                                pendingIntentA0B = ((C126775xz) c0m46.get()).A0B(intentA05, newMessageNotification, string3, 10041);
                                                c5v0A02.A0C(pendingIntentA0B, context.getString(2132035434), 0);
                                                c5v0A02.A0B(((C126775xz) c0m46.get()).A0D(newMessageNotification, string3, 10041));
                                                ((C876846i) c0m45.get()).A08(fbUserSession, newMessageNotification, new GoM(c5v0A02, fbUserSession, threadKeyA04, newMessageNotification, this, string3));
                                                numA07 = C0RG.A0Y;
                                            } else {
                                                numA07 = C0RG.A0u;
                                            }
                                        }
                                    } else {
                                        boolean z13 = true;
                                        if (!message.A2G && ((threadSummaryA0X = AbstractC93754aD.A0X(fbUserSession, this.A0N, threadKeyA04)) == null || Platform.stringIsNullOrEmpty(threadSummaryA0X.A1q))) {
                                            z13 = false;
                                        }
                                        if (z13) {
                                            CharSequence charSequenceA01 = ((C45A) C1C7.A04(fbUserSession, 32934)).A01(message, AbstractC93754aD.A0X(fbUserSession, this.A0N, threadKeyA04));
                                            String string4 = threadKeyA04.toString();
                                            Intent intentA0D = AbstractC93734aB.A0D(((C122035or) this.A0G.get()).A09(threadKeyA04));
                                            A0S(intentA0D);
                                            intentA0D.putExtra("trigger", "notification");
                                            C0M4 c0m48 = this.A0K;
                                            PendingIntent pendingIntentA0B2 = ((C126775xz) c0m48.get()).A0B(intentA0D, newMessageNotification, string4, 10054);
                                            C100474md c100474md = (C100474md) this.A0I.get();
                                            Context context2 = this.A00;
                                            C5V0 c5v0A022 = c100474md.A02(context2, fbUserSession, newMessageNotification, 10054);
                                            ((C1518078k) c5v0A022).A01 = context2.getColor(C01872._name_removed__res_0x7f1802a5);
                                            NotificationCompat$BigTextStyle notificationCompat$BigTextStyle = new NotificationCompat$BigTextStyle();
                                            CharSequence charSequenceA13 = AbstractC93734aB.A13(message);
                                            notificationCompat$BigTextStyle.A0A(charSequenceA13);
                                            c5v0A022.A0I(notificationCompat$BigTextStyle);
                                            c5v0A022.A0K(charSequenceA01);
                                            c5v0A022.A0J(charSequenceA13);
                                            c5v0A022.A09(message.A05);
                                            c5v0A022.A0g = true;
                                            c5v0A022.A0R = "msg";
                                            ((C1518078k) c5v0A022).A03 = 1;
                                            c5v0A022.A0L(((C5xX) this.A0e.get()).A02(fbUserSession, message, newMessageNotification.A0D));
                                            c5v0A022.A0A(pendingIntentA0B2);
                                            c5v0A022.A0B(((C126775xz) c0m48.get()).A0D(newMessageNotification, string4, 10054));
                                            A0E(this).A08(c5v0A022.A06(), newMessageNotification, string4, 10054);
                                            ((C5JQ) this.A0O.get()).A03(fbUserSession, newMessageNotification, threadKeyA04.toString(), 10054);
                                            numA07 = C0RG.A01;
                                        } else {
                                            c0m44.get();
                                            if ((!C18P.A1O() || pushProperty == null || pushProperty.A04 != EnumC110885Ia.A0M || (userA0Y = C18P.A0Y()) == null || userA0Y.A0a.displayName == null) ? false : true) {
                                                this.A0u.get();
                                                if (pushProperty != null) {
                                                    C0M4 c0m49 = this.A0C;
                                                    if (!TextUtils.isEmpty(((User) c0m49.get()).A0a.displayName)) {
                                                        String strA13 = AbstractC93734aB.A13(message);
                                                        if (!TextUtils.isEmpty(strA13)) {
                                                            String str10 = null;
                                                            String strA013 = ((C45A) C1C7.A04(fbUserSession, 32934)).A01(message, null);
                                                            C126465xR c126465xR = (C126465xR) c0m44.get();
                                                            C24750yX.A0G(strA013, 0);
                                                            String string5 = c126465xR.A00.getResources().getString(2132027445, C18P.A0Y().A0a.displayName, strA013);
                                                            C24750yX.A0C(string5);
                                                            ParticipantInfo participantInfoA05 = ((C876846i) this.A0N.get()).A05(fbUserSession, message);
                                                            if (participantInfoA05 != null && (secretString = participantInfoA05.A0A) != null) {
                                                                str10 = secretString.A00;
                                                            }
                                                            numA07 = ((C90774Ll) this.A0a.get()).A07(this.A00, fbUserSession, AbstractC156137Tz.A00(EnumC83273tb.A3Y, pushProperty, null, newMessageNotification.A05(), null, null, String.valueOf(threadKeyA04.A05), ((User) c0m49.get()).A0a.displayName, null, AbstractC93734aB.A15(threadKeyA04), str10, null, strA13, string5, null));
                                                        }
                                                    }
                                                }
                                            } else if (!A0f(newMessageNotification)) {
                                                C0M4 c0m410 = this.A0A;
                                                C126505xV c126505xV = (C126505xV) c0m410.get();
                                                Context context3 = this.A00;
                                                C24750yX.A0G(context3, 0);
                                                C24750yX.A0G(fbUserSession, 1);
                                                if (C273418w.A0D(c126505xV.A03) != C02P.A0Q || AbstractC31971Xk.A00(context3)) {
                                                    z7 = false;
                                                    if ((!z7 && C126505xV.A00(c126505xV, newMessageNotification) && ((InterfaceC879447u) C273418w.A0D(c126505xV.A02)).BZb() && C18N.A1X(C1CO.A03(), 72343162118481534L)) || ((C126505xV) c0m410.get()).A01(context3, fbUserSession, newMessageNotification)) {
                                                        ThreadSummary threadSummary = newMessageNotification.A01;
                                                        boolean zA07 = ((C78773lK) C272118f.A01(81983)).A07(message, threadSummary);
                                                        String strA014 = ((C45A) C1C7.A04(fbUserSession, 32934)).A01(message, threadSummary);
                                                        C5xX c5xX = (C5xX) C272118f.A01(100498);
                                                        boolean z14 = newMessageNotification.A0D;
                                                        if (!zA07 || ((C119035j2) C273418w.A0D(c5xX.A01)).A00()) {
                                                            quantityString = c5xX.A00.getResources().getQuantityString(R.plurals._name_removed__res_0x7f1200d3, 1, AnonymousClass001.A1Z(1));
                                                        } else if (z14) {
                                                            quantityString = (threadSummary == null || (threadKey2 = threadSummary.A0i) == null || !threadKey2.A11()) ? C5xX.A00(fbUserSession, message, c5xX, AbstractC93734aB.A13(message), true) : AbstractC93734aB.A13(message);
                                                        } else {
                                                            C273418w.A0G(c5xX.A03);
                                                            quantityString = c5xX.A01(fbUserSession, message, threadSummary);
                                                        }
                                                        Intent intentA06 = A06(fbUserSession, newMessageNotification);
                                                        if (intentA06 != null) {
                                                            C126775xz c126775xz = (C126775xz) this.A0K.get();
                                                            Intent intentA02 = C126775xz.A02(fbUserSession, c126775xz, newMessageNotification);
                                                            if (intentA02 != null) {
                                                                intentA06 = intentA02;
                                                            }
                                                            pendingIntentA01 = null;
                                                            try {
                                                                C072409y c072409y = new C072409y();
                                                                Context context4 = c126775xz.A00;
                                                                AbstractC93754aD.A15(context4, intentA06, c072409y);
                                                                c072409y.A09();
                                                                c072409y.A02 = true;
                                                                c072409y.A03 = true;
                                                                c072409y.A01 = null;
                                                                pendingIntentA01 = c072409y.A01(context4, c126775xz.A04.nextInt(), 134217728);
                                                            } catch (SecurityException unused) {
                                                            }
                                                        } else {
                                                            pendingIntentA01 = null;
                                                        }
                                                        if (quantityString != null) {
                                                            C27355CtJ c27355CtJ = (C27355CtJ) C272118f.A01(83275);
                                                            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context3, 66203);
                                                            C1ZI c1zi2 = this.A0g;
                                                            String string6 = quantityString.toString();
                                                            C27179CqA c27179CqA = new C27179CqA(pendingIntentA01, this);
                                                            C24750yX.A0G(migColorScheme, 3);
                                                            C18P.A1K(c1zi2, strA014);
                                                            C24750yX.A0G(string6, 6);
                                                            Activity activityA0D = ((C1GO) C273418w.A0D(c27355CtJ.A02)).A0D();
                                                            if (activityA0D == null) {
                                                                str6 = "[In-app] Failed to show notification -- no foreground activity present.";
                                                            } else {
                                                                try {
                                                                    View viewFindViewById = activityA0D.findViewById(android.R.id.content);
                                                                    if (viewFindViewById != null) {
                                                                        C273418w.A0E(c27355CtJ.A08).execute(new RunnableC28906Dih(activityA0D, context3, viewFindViewById, (WindowManager) C28231Dh.A01(context3, 131208), fbUserSession, threadSummary, c27355CtJ, newMessageNotification, migColorScheme, c27179CqA, c1zi2, strA014, string6));
                                                                        z5 = true;
                                                                    }
                                                                } catch (NullPointerException e) {
                                                                    C18960nH.A0H(AbstractC22351AkC.A00(326), "Encountered exception while attempting to fetch contentView", e);
                                                                    c1zi2.Bet("notif_processing", AbstractC10760Rg.A1C("[In-app] Failed to fetch contentView of current activity -- encountered NullPointerException, ", e));
                                                                }
                                                                str6 = "[In-app] Failed to show notification -- no valid content view present";
                                                            }
                                                            c1zi2.Bet("notif_processing", str6);
                                                            z5 = false;
                                                        }
                                                        if (((InterfaceC879447u) C272118f.A01(66066)).BZb()) {
                                                        }
                                                    } else {
                                                        z5 = false;
                                                        if (((InterfaceC879447u) C272118f.A01(66066)).BZb()) {
                                                            ((C82823sl) this.A0F.get()).A0A(fbUserSession, AnonymousClass641.A0C, newMessageNotification, C0RG.A0y, "global_mute", false);
                                                            numA07 = C0RG.A0C;
                                                        } else {
                                                            String str11 = pushProperty != null ? pushProperty.A0A : null;
                                                            ((C5RE) c0m42.get()).A01(pushProperty, "sendNewMessageNotification", null);
                                                            C126345wz c126345wzA012 = ((C126335wy) c0m4.get()).A01(newMessageNotification);
                                                            ThreadSummary threadSummaryA0X2 = AbstractC93754aD.A0X(fbUserSession, this.A0N, threadKeyA04);
                                                            c126345wzA012.A00("create_notification_builder");
                                                            C100474md c100474md2 = (C100474md) this.A0I.get();
                                                            Context context5 = this.A00;
                                                            C5V0 c5v0A01 = c100474md2.A01(context5, fbUserSession, threadSummaryA0X2, newMessageNotification, i2);
                                                            boolean zA03 = C4IA.A03(message);
                                                            if (C2TH.A06(threadSummaryA0X2)) {
                                                                Bundle bundleA0G = C18N.A0G();
                                                                bundleA0G.putCharSequence("msgId", str11);
                                                                c5v0A01.A0D = bundleA0G;
                                                            }
                                                            CharSequence charSequenceA022 = "";
                                                            if (!c4mi.A04) {
                                                                if (!zA03 && !z3) {
                                                                    charSequenceA022 = ((C5xX) this.A0e.get()).A02(fbUserSession, message, newMessageNotification.A0D);
                                                                }
                                                                c5v0A01.A0L(charSequenceA022);
                                                                if (z3) {
                                                                    c5v0A01.A0h = true;
                                                                }
                                                                C1ZI c1zi3 = this.A0g;
                                                                String strA0Z = AbstractC10760Rg.A0Z("msgId:", newMessageNotification.A05());
                                                                C0M4 c0m411 = this.A03;
                                                                String strA0V = AbstractC10760Rg.A0V(" RM:", ((AudioManager) c0m411.get()).getRingerMode());
                                                                String strA0V2 = AbstractC10760Rg.A0V(" Vol:", ((AudioManager) c0m411.get()).getStreamVolume(2));
                                                                String strA0V3 = AbstractC10760Rg.A0V(" Act:", ((AudioManager) c0m411.get()).isMusicActive() ? 1 : 0);
                                                                C0M4 c0m412 = this.A0L;
                                                                c1zi3.Bet("notif_audio", AbstractC10760Rg.A15(strA0Z, strA0V, strA0V2, strA0V3, AbstractC10760Rg.A0V(" Vib:", ((C78773lK) c0m412.get()).A06() ? 1 : 0), AbstractC10760Rg.A0V(" Sound:", ((C78773lK) c0m412.get()).A04() ? 1 : 0), AbstractC10760Rg.A0V(" InApp:", ((C51032No) C273418w.A0D(((C78773lK) c0m412.get()).A04)).A00() ? 1 : 0)));
                                                                C02M.A05("DefaultNotifHandler.SoundVibrationLed", -1581421338);
                                                                try {
                                                                    c126345wzA012.A00("set_sound_vibration_led");
                                                                    ((C126535xZ) this.A0J.get()).A00(c5v0A01, fbUserSession, threadKeyA04, c4mi, newMessageNotification.A0L);
                                                                    C02M.A00(-1663636175);
                                                                    A0a(c5v0A01, newMessageNotification);
                                                                    c126565xc = (C126565xc) this.A0Q.get();
                                                                    C24750yX.A0G(fbUserSession, 0);
                                                                    try {
                                                                        if (C126565xc.A00(threadKeyA04, c126565xc)) {
                                                                            this.A0X.get();
                                                                            z6 = true;
                                                                            if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72342062607573174L)) {
                                                                            }
                                                                            if (z6) {
                                                                                C21S c21s = (C21S) C1C7.A04(fbUserSession, 66056);
                                                                                c21s.A00(context5, threadKeyA04, true);
                                                                                c21s.A01(context5, ImmutableList.m411of((Object) threadKeyA04));
                                                                            }
                                                                            C02M.A05("DefaultNotifHandler.render", -1136831446);
                                                                            ((C126465xR) c0m44.get()).A02(c5v0A01, fbUserSession, new GoC(c5v0A01, fbUserSession, newMessageNotification, this, z5), newMessageNotification, str7, i2);
                                                                            C02M.A00(-1940773101);
                                                                            numA07 = C0RG.A0Y;
                                                                        }
                                                                        ((C126465xR) c0m44.get()).A02(c5v0A01, fbUserSession, new GoC(c5v0A01, fbUserSession, newMessageNotification, this, z5), newMessageNotification, str7, i2);
                                                                        C02M.A00(-1940773101);
                                                                        numA07 = C0RG.A0Y;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        i = 1086723197;
                                                                        C02M.A00(i);
                                                                        throw th;
                                                                    }
                                                                    z6 = false;
                                                                    if (z6) {
                                                                    }
                                                                    C02M.A05("DefaultNotifHandler.render", -1136831446);
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    i = -1301625187;
                                                                }
                                                            } else if (!((KeyguardManager) this.A0B.get()).inKeyguardRestrictedInputMode()) {
                                                                boolean z15 = ((PowerManager) this.A0b.get()).isScreenOn() ? false : true;
                                                                if (z15 || A0e(threadKeyA04)) {
                                                                }
                                                                c5v0A01.A0L(charSequenceA022);
                                                                if (z3) {
                                                                }
                                                                C1ZI c1zi32 = this.A0g;
                                                                String strA0Z2 = AbstractC10760Rg.A0Z("msgId:", newMessageNotification.A05());
                                                                C0M4 c0m4112 = this.A03;
                                                                String strA0V4 = AbstractC10760Rg.A0V(" RM:", ((AudioManager) c0m4112.get()).getRingerMode());
                                                                String strA0V22 = AbstractC10760Rg.A0V(" Vol:", ((AudioManager) c0m4112.get()).getStreamVolume(2));
                                                                String strA0V32 = AbstractC10760Rg.A0V(" Act:", ((AudioManager) c0m4112.get()).isMusicActive() ? 1 : 0);
                                                                C0M4 c0m4122 = this.A0L;
                                                                c1zi32.Bet("notif_audio", AbstractC10760Rg.A15(strA0Z2, strA0V4, strA0V22, strA0V32, AbstractC10760Rg.A0V(" Vib:", ((C78773lK) c0m4122.get()).A06() ? 1 : 0), AbstractC10760Rg.A0V(" Sound:", ((C78773lK) c0m4122.get()).A04() ? 1 : 0), AbstractC10760Rg.A0V(" InApp:", ((C51032No) C273418w.A0D(((C78773lK) c0m4122.get()).A04)).A00() ? 1 : 0)));
                                                                C02M.A05("DefaultNotifHandler.SoundVibrationLed", -1581421338);
                                                                c126345wzA012.A00("set_sound_vibration_led");
                                                                ((C126535xZ) this.A0J.get()).A00(c5v0A01, fbUserSession, threadKeyA04, c4mi, newMessageNotification.A0L);
                                                                C02M.A00(-1663636175);
                                                                A0a(c5v0A01, newMessageNotification);
                                                                c126565xc = (C126565xc) this.A0Q.get();
                                                                C24750yX.A0G(fbUserSession, 0);
                                                                if (C126565xc.A00(threadKeyA04, c126565xc)) {
                                                                }
                                                                z6 = false;
                                                                if (z6) {
                                                                }
                                                                C02M.A05("DefaultNotifHandler.render", -1136831446);
                                                                ((C126465xR) c0m44.get()).A02(c5v0A01, fbUserSession, new GoC(c5v0A01, fbUserSession, newMessageNotification, this, z5), newMessageNotification, str7, i2);
                                                                C02M.A00(-1940773101);
                                                                numA07 = C0RG.A0Y;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    z7 = true;
                                                    if (((C34331dm) C273418w.A0D(c126505xV.A00)).A02() == 1) {
                                                    }
                                                    if (!z7) {
                                                        z5 = false;
                                                        if (((InterfaceC879447u) C272118f.A01(66066)).BZb()) {
                                                        }
                                                    } else {
                                                        z5 = false;
                                                        if (((InterfaceC879447u) C272118f.A01(66066)).BZb()) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (c208089uIA00.A06) {
                                    boolean z16 = c208089uIA00.A05 ? false : true;
                                    if (z16) {
                                        FXN fxn = (FXN) this.A0t.get();
                                        C24750yX.A0G(fbUserSession, 0);
                                        ((C45E) AbstractC93744aC.A0f(fxn.A00, 66317)).AFn();
                                        ParticipantInfo participantInfo = message.A0L;
                                        String string7 = participantInfo == null ? "" : participantInfo.A0A.A00;
                                        String strA132 = AbstractC93734aB.A13(message);
                                        if (AbstractC29281Ij.A0A(string7)) {
                                            string7 = this.A00.getString(2132032211);
                                        }
                                        if (AbstractC29281Ij.A0A(strA132)) {
                                            strA132 = this.A00.getString(2132035496);
                                        }
                                        numA07 = ((GBZ) AbstractC272018e.A05(100479)).A00(fbUserSession, new MissedCallNotification(newMessageNotification.A00, threadKey3, c4mi, pushProperty, C0RG.A00, string7, strA132, c208089uIA00.A04, newMessageNotification.A07, null, null, null, null, ECE.A00(74), null, message.A05, true));
                                    }
                                }
                                String str12 = newMessageNotification.A07;
                                if (str12 != null) {
                                    ParticipantInfo participantInfo2 = message.A0L;
                                    String str13 = participantInfo2 != null ? participantInfo2.A0G.f3830id : null;
                                    C33849Fws c33849Fws = (C33849Fws) this.A0r.get();
                                    if (str13 == null) {
                                        str13 = "";
                                    }
                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33849Fws.A00), C18M.A00(1694));
                                    if (c62112rgA0A.isSampled()) {
                                        c62112rgA0A.A7f("sender_id", str13);
                                        c62112rgA0A.A7f("target_uid", str12);
                                        c62112rgA0A.A5q(FNO.valueOf("SOAP"), "type");
                                        c62112rgA0A.Beo();
                                    }
                                }
                                c4mi.A05();
                                AbstractC93734aB.A0l(this.A0F).A0L(newMessageNotification, "set_showed_statusbar");
                                return numA07;
                            }
                            C94424bR c94424bR2 = (C94424bR) this.A0p.get();
                            String strA052 = newMessageNotification.A05();
                            String string8 = Integer.toString(i2);
                            C0M4 c0m413 = this.A0F;
                            c0m413.get();
                            c94424bR2.A03(C82823sl.A01(newMessageNotification), "open_message", "notif_suppressed", strA052, string8, "suppress notification due to user in same thread, call, or bubble");
                            C35261ff c35261ff = (C35261ff) this.A0m.get();
                            StringBuilder sbA0o = AnonymousClass001.A0o("notif_suppressed-");
                            sbA0o.append(pushProperty == null ? null : pushProperty.A04);
                            sbA0o.append("-");
                            c35261ff.A00(AnonymousClass001.A0e(pushProperty == null ? null : pushProperty.A0D, sbA0o));
                            AbstractC93734aB.A0l(c0m413).A0B(fbUserSession, AnonymousClass641.A0L, newMessageNotification, C0RG.A00, "d2_should_not_show", null);
                            c126345wzA01.A02("d2_should_not_show", null);
                        } else {
                            C94424bR c94424bR3 = (C94424bR) this.A0p.get();
                            String strA053 = newMessageNotification.A05();
                            String string9 = Integer.toString(i2);
                            C0M4 c0m414 = this.A0F;
                            c0m414.get();
                            c94424bR3.A03(C82823sl.A01(newMessageNotification), "open_message", "notif_duplicate_dropped", strA053, string9, "skip showing notification, already processed by other path.");
                            try {
                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                String str14 = "isPersistedDisposition";
                                if (c4mi instanceof C4EW) {
                                    jSONObjectA15.put("isPersistedDisposition", true);
                                    str14 = "dispositionRestored";
                                    z8 = ((C4EW) c4mi).A01;
                                } else {
                                    z8 = false;
                                }
                                jSONObjectA15.put(str14, z8);
                                string = jSONObjectA15.toString();
                            } catch (JSONException unused2) {
                                string = "";
                            }
                            AbstractC93734aB.A0l(c0m414).A0B(fbUserSession, AnonymousClass641.A0M, newMessageNotification, C0RG.A11, "skip_showed_statusbar", string);
                            c126345wzA01.A02("skip_showed_statusbar", string);
                            if (z9 && !zA1S && threadKey3 != null) {
                                C126465xR c126465xR2 = (C126465xR) c0m44.get();
                                synchronized (c126465xR2) {
                                    C126475xS c126475xS = (C126475xS) c126465xR2.A0S.get(threadKey3);
                                    if (c126475xS != null) {
                                        c126475xS.A01(message);
                                    }
                                }
                            }
                            c1zi = this.A0g;
                            sbA0k = AnonymousClass001.A0k();
                            str4 = "Notification dropped (Processed by other path), messageId:";
                            AnonymousClass001.A1F(str4, str, ", notificationId:", sbA0k);
                            c1zi.Bet("notif_processing", AnonymousClass001.A0e(str2, sbA0k));
                        }
                    } else {
                        if (z2) {
                            str3 = "no_message_to_edit";
                            num = C0RG.A05;
                            c23941BRs = AnonymousClass641.A0D;
                        } else {
                            str3 = "skip_placeholder";
                            num = C0RG.A1K;
                            c23941BRs = AnonymousClass641.A0E;
                        }
                        AbstractC31411Sq.A00().CI0(AbstractC126435xG.A00(newMessageNotification), num);
                        AbstractC93734aB.A0l(this.A0F).A0G(c23941BRs, newMessageNotification, str3, false);
                        ((C4A1) C1C7.A04(A08(), 98567)).A02(newMessageNotification.A04, newMessageNotification.A06, false, str3);
                        c1zi = this.A0g;
                        sbA0k = AnonymousClass001.A0k();
                        str4 = "Notification dropped (Edit message notification - no message to edit), messageId:";
                        AnonymousClass001.A1F(str4, str, ", notificationId:", sbA0k);
                        c1zi.Bet("notif_processing", AnonymousClass001.A0e(str2, sbA0k));
                    }
                }
            }
        }
        return C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x021b A[LOOP:0: B:221:0x0215->B:223:0x021b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x052a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0j(Bitmap bitmap, C1518078k c1518078k, C126575xd c126575xd, FbUserSession fbUserSession, NewMessageNotification newMessageNotification, boolean z) throws PackageManager.NameNotFoundException, ParseException {
        PendingIntent pendingIntentA02;
        boolean z2;
        boolean z3;
        ThreadKey threadKeyA00;
        boolean z4;
        C0M4 c0m4;
        Iterator<E> it;
        ThreadKey threadKey;
        boolean z5;
        C0M4 c0m42 = this.A0D;
        C5RE c5re = (C5RE) c0m42.get();
        PushProperty pushProperty = ((MessagingNotification) newMessageNotification).A03;
        c5re.A01(pushProperty, "buildAndSendNewMessageNotification", null);
        C126345wz c126345wzA01 = ((C126335wy) this.A0M.get()).A01(newMessageNotification);
        AbstractC93744aC.A1J(this.A0g, "Render notification (Build and send notification start), messageId:", AbstractC126435xG.A00(newMessageNotification), ", notificationId:", pushProperty != null ? pushProperty.A0C : null);
        C82823sl c82823slA0l = AbstractC93734aB.A0l(this.A0F);
        String strA05 = newMessageNotification.A05();
        ThreadKey threadKeyA04 = newMessageNotification.A04();
        if (pushProperty != null && strA05 != null) {
            String strName = pushProperty.A04.name();
            String str = pushProperty.A0C;
            HashMap mapA0w = AnonymousClass001.A0w();
            C82823sl.A06(threadKeyA04, mapA0w);
            c82823slA0l.A01.A05(strName, str, "Build&Send", "message_id", strA05, mapA0w);
        }
        Message message = newMessageNotification.A0I;
        ThreadSummary threadSummaryA0X = AbstractC93754aD.A0X(fbUserSession, this.A0N, threadKeyA04);
        String str2 = newMessageNotification.A0M;
        int i = newMessageNotification.A0H;
        Intent intentA06 = A06(fbUserSession, newMessageNotification);
        if (intentA06 != null) {
            pendingIntentA02 = ((C126765xy) this.A0q.get()).A02(this.A00, intentA06, intentA06.getAction());
            boolean zA04 = ((C40351pV) this.A0V.get()).A04();
            C126775xz c126775xz = (C126775xz) this.A0K.get();
            c1518078k.A0A(zA04 ? c126775xz.A0B(intentA06, newMessageNotification, str2, i) : c126775xz.A0A(intentA06, newMessageNotification, str2, i));
        } else {
            pendingIntentA02 = null;
        }
        c126345wzA01.A00("build_notif_actions");
        if (newMessageNotification.A07 == null && !newMessageNotification.A0C && threadKeyA04 != null) {
            FbUserSession fbUserSessionA08 = A08();
            ThreadSummary threadSummaryA05 = ((C36611i3) C1C7.A04(fbUserSessionA08, 16671)).A05(threadKeyA04);
            boolean zA00 = ((C872844f) this.A07.get()).A00(fbUserSessionA08, newMessageNotification);
            boolean z6 = false;
            if (((C34331dm) this.A01.get()).A03(fbUserSessionA08, 72) && !newMessageNotification.A09 && !zA00 && A0c(fbUserSessionA08, message, threadSummaryA05) && !C2TH.A07(threadSummaryA05)) {
                z6 = true;
            }
            if (z6) {
                C1284963o c1284963o = (C1284963o) this.A0H.get();
                Context context = this.A00;
                C125735vu c125735vuA00 = c1284963o.A00(context, fbUserSessionA08, threadKeyA04, newMessageNotification);
                c1518078k.A0G(c125735vuA00);
                A0V(new C125725vt(c125735vuA00.A01, context.getString(2132024689), C01892.orca_ic_like_action_big), c126575xd);
            }
            if (!A0c(fbUserSessionA08, message, threadSummaryA05) || newMessageNotification.A09 || zA00) {
                z4 = false;
                if (z4) {
                    Context context2 = this.A00;
                    C125725vt c125725vt = new C125725vt(pendingIntentA02, context2.getResources().getString(2132029648), C01892.orca_ic_reply_action_big);
                    c125725vt.A03(new C125745vv(C18N.A0G(), context2.getResources().getString(2132029648), "voice_reply", AnonymousClass001.A0x(), null, 0, true));
                    A0V(c125725vt, c126575xd);
                }
                if (A0c(fbUserSessionA08, message, threadSummaryA05) && !newMessageNotification.A09 && !zA00 && !C2TH.A07(threadSummaryA05) && (threadKey = message.A0V) != null) {
                    if (newMessageNotification.A0B) {
                        z5 = true;
                        if (threadSummaryA05 != null) {
                            z5 = !C18M.A00(276).equals(threadSummaryA05.AvS());
                        }
                    } else {
                        z5 = false;
                    }
                    c1518078k.A0G(((C1284963o) this.A0H.get()).A01(this.A00, fbUserSessionA08, threadKey, newMessageNotification, z5));
                }
                if (!newMessageNotification.A0D && ((C126465xR) this.A0d.get()).A04(fbUserSessionA08, threadKeyA04, newMessageNotification)) {
                    C1284963o c1284963o2 = (C1284963o) this.A0H.get();
                    Context context3 = this.A00;
                    C125735vu c125735vuA02 = c1284963o2.A02(context3, threadKeyA04, newMessageNotification);
                    c1518078k.A0G(c125735vuA02);
                    C125725vt c125725vt2 = new C125725vt(c125735vuA02.A01, context3.getString(2132028953), C01892.orca_ic_mute_action_big);
                    ImmutableList immutableListA01 = ((GCY) this.A0R.get()).A01(threadKeyA04);
                    String[] strArr = new String[immutableListA01.size()];
                    it = immutableListA01.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        strArr[i2] = ((C35511Gta) it.next()).A03;
                        i2++;
                    }
                    c125725vt2.A03(new C125745vv(C18N.A0G(), context3.getResources().getString(2132020775), "voice_reply", AnonymousClass001.A0x(), strArr, 0, false));
                    A0V(c125725vt2, c126575xd);
                }
                c0m4 = this.A0P;
                if (!C18N.A1X(C18N.A0N(c0m4), 36314356510302594L) || C18N.A1X(C18N.A0N(c0m4), 36314356510368131L)) {
                    C1284963o c1284963o3 = (C1284963o) this.A0H.get();
                    Context context4 = this.A00;
                    boolean zA1X = C18N.A1X(C18N.A0N(c0m4), 36314356510368131L);
                    C24750yX.A0G(context4, 0);
                    C24750yX.A0G(fbUserSessionA08, 4);
                    C125725vt c125725vt3 = new C125725vt(((C126765xy) C273418w.A0D(c1284963o3.A01)).A03(context4, fbUserSessionA08, threadKeyA04, newMessageNotification, "com.facebook.orca.notify.ACTION_MARK_AS_READ"), context4.getString(2132029647), 0);
                    c125725vt3.A00 = 2;
                    c125725vt3.A05 = zA1X;
                    C125735vu c125735vuA01 = c125725vt3.A01();
                    if (C18N.A1X(C18N.A0N(c0m4), 36314356510368131L)) {
                        c1518078k.A0X.add(c125735vuA01);
                    } else {
                        c1518078k.A0G(c125735vuA01);
                    }
                }
                c126575xd.A05 &= -2;
                c1518078k.A0H(c126575xd);
            } else {
                z4 = true;
                if (C2TH.A07(threadSummaryA05)) {
                }
                if (z4) {
                }
                if (A0c(fbUserSessionA08, message, threadSummaryA05)) {
                    if (newMessageNotification.A0B) {
                    }
                    c1518078k.A0G(((C1284963o) this.A0H.get()).A01(this.A00, fbUserSessionA08, threadKey, newMessageNotification, z5));
                }
                if (!newMessageNotification.A0D) {
                    C1284963o c1284963o22 = (C1284963o) this.A0H.get();
                    Context context32 = this.A00;
                    C125735vu c125735vuA022 = c1284963o22.A02(context32, threadKeyA04, newMessageNotification);
                    c1518078k.A0G(c125735vuA022);
                    C125725vt c125725vt22 = new C125725vt(c125735vuA022.A01, context32.getString(2132028953), C01892.orca_ic_mute_action_big);
                    ImmutableList immutableListA012 = ((GCY) this.A0R.get()).A01(threadKeyA04);
                    String[] strArr2 = new String[immutableListA012.size()];
                    it = immutableListA012.iterator();
                    int i22 = 0;
                    while (it.hasNext()) {
                    }
                    c125725vt22.A03(new C125745vv(C18N.A0G(), context32.getResources().getString(2132020775), "voice_reply", AnonymousClass001.A0x(), strArr2, 0, false));
                    A0V(c125725vt22, c126575xd);
                }
                c0m4 = this.A0P;
                if (!C18N.A1X(C18N.A0N(c0m4), 36314356510302594L)) {
                    C1284963o c1284963o32 = (C1284963o) this.A0H.get();
                    Context context42 = this.A00;
                    boolean zA1X2 = C18N.A1X(C18N.A0N(c0m4), 36314356510368131L);
                    C24750yX.A0G(context42, 0);
                    C24750yX.A0G(fbUserSessionA08, 4);
                    C125725vt c125725vt32 = new C125725vt(((C126765xy) C273418w.A0D(c1284963o32.A01)).A03(context42, fbUserSessionA08, threadKeyA04, newMessageNotification, "com.facebook.orca.notify.ACTION_MARK_AS_READ"), context42.getString(2132029647), 0);
                    c125725vt32.A00 = 2;
                    c125725vt32.A05 = zA1X2;
                    C125735vu c125735vuA012 = c125725vt32.A01();
                    if (C18N.A1X(C18N.A0N(c0m4), 36314356510368131L)) {
                    }
                    c126575xd.A05 &= -2;
                    c1518078k.A0H(c126575xd);
                }
            }
        }
        c1518078k.A0B(((C126775xz) this.A0K.get()).A0D(newMessageNotification, str2, i));
        if (threadSummaryA0X != null && ((C1285363s) this.A0k.get()).A02(fbUserSession, threadSummaryA0X) && ((((C48202Ak) this.A04.get()).A01() || ((G6O) this.A0l.get()).A00(fbUserSession, threadSummaryA0X)) && (!newMessageNotification.BZ9()) && !((C126365x1) this.A0n.get()).A00)) {
            z2 = true;
            if (newMessageNotification.A0C) {
            }
        } else {
            z2 = false;
        }
        ((C5RE) c0m42.get()).A01(pushProperty, "buildAndSendNewMessageNotification", AbstractC10760Rg.A1D("hasQualifiedForShortcuts = ", z2));
        c1518078k.A0M(true);
        C1073552m c1073552m = A0z.A00.A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c1073552m.A00;
        c1ye.A05("messaging.notify.sound.MessageNotificationSoundInterfaceSpec", "getCustomNotificationSoundExtra");
        c1ye.A00();
        Boolean bool = message.A1E;
        c1518078k.A0h = (bool != null && bool.booleanValue()) || z || A0f(newMessageNotification);
        if (z2 && threadSummaryA0X != null) {
            C0M4 c0m43 = this.A0j;
            C63y c63yA00 = ((C63u) c0m43.get()).A00(bitmap, c1518078k, fbUserSession, threadSummaryA0X);
            if (c63yA00 != null && ((C48202Ak) this.A04.get()).A01()) {
                c126345wzA01.A00("attach_conversation_shortcut");
                C63u c63u = (C63u) c0m43.get();
                boolean z7 = !newMessageNotification.BZ9();
                C24750yX.A0G(c63yA00, 6);
                if (threadSummaryA0X.A2L && threadSummaryA0X.A1Z != null && (threadKeyA00 = C2P5.A00(threadSummaryA0X, Long.parseLong(((FbUserSessionImpl) fbUserSession).A00))) != null && (((C5RF) C273418w.A0D(c63u.A06)).A0C.AA9().containsKey(threadKeyA00.A0z()) || ((C113995Wk) C273418w.A0D(c63u.A0A)).A03(threadKeyA00))) {
                    ((C34442GSc) C273318u.A05(c63u.A00, 100091)).A07(threadKeyA00);
                }
                ThreadKey threadKey2 = threadSummaryA0X.A0i;
                C24750yX.A0C(threadKey2);
                boolean zA1S = AnonymousClass001.A1S(((C5RF) C273418w.A0D(c63u.A06)).A01);
                GEC gec = (GEC) C273418w.A0D(c63u.A09);
                if (!((KeyguardManager) gec.A01.get()).inKeyguardRestrictedInputMode()) {
                    z3 = ((PowerManager) gec.A05.get()).isScreenOn() ? false : true;
                }
                boolean zA1X3 = AbstractC93754aD.A1X(c63u.A01);
                boolean zA03 = ((C113995Wk) C273418w.A0D(c63u.A0A)).A03(threadKey2);
                boolean z8 = ((C48202Ak) C273418w.A0D(c63u.A03)).A01() && z7 && !ThreadKey.A0a(threadKey2) && !((C113985Wj) C273418w.A0D(c63u.A07)).A00(fbUserSession, threadSummaryA0X) && (zA1S || z3 || !zA1X3 || zA03);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(" shouldAttachBubbles = ");
                sbA0k.append(z8);
                sbA0k.append(" areBubblesExpanded = ");
                sbA0k.append(zA1S);
                sbA0k.append(" isScreenLockedUp = ");
                sbA0k.append(z3);
                sbA0k.append(" isUserInApp = ");
                sbA0k.append(zA1X3);
                sbA0k.append(" isThreadBubbled = ");
                sbA0k.append(zA03);
                C0M4 c0m44 = c63u.A08.A00;
                ((C5RE) c0m44.get()).A01(pushProperty, "shouldAttachBubbleMetadataToNotification", sbA0k.toString());
                if (z8) {
                    ((C5RE) c0m44.get()).A01(pushProperty, "buildAndSendNewMessageNotification", "attaching bubblemetadata");
                    c126345wzA01.A00("attach_bubble_metadata");
                    GB6 gb6A03 = GS3.A03(c63u.A00, bitmap, fbUserSession, (GS3) C273418w.A0D(c63u.A04), c63yA00);
                    if (gb6A03 == null) {
                        ((C5RE) c0m44.get()).A01(pushProperty, "buildAndSendNewMessageNotification", "null bubbleMetadata");
                    } else {
                        c1518078k.A0H = gb6A03.A00();
                    }
                }
                Notification notificationA01 = A01(c1518078k);
                if (notificationA01 != null) {
                    A0G(notificationA01, fbUserSession, newMessageNotification);
                    ((C5RF) this.A05.get()).A08(notificationA01, fbUserSession, message);
                    return;
                }
                return;
            }
        }
        Notification notificationA012 = A01(c1518078k);
        if (notificationA012 != null) {
            A0G(notificationA012, fbUserSession, newMessageNotification);
        }
    }

    public void A0k(NewMessageNotification newMessageNotification) {
        C0M4 c0m4 = this.A0D;
        C5RE c5re = (C5RE) c0m4.get();
        PushProperty pushProperty = ((MessagingNotification) newMessageNotification).A03;
        c5re.A01(pushProperty, "maybePlaySound", null);
        C126345wz c126345wzA01 = ((C126335wy) this.A0M.get()).A01(newMessageNotification);
        C4MI c4mi = newMessageNotification.A0J;
        Preconditions.checkNotNull(c4mi);
        if (c4mi.A02) {
            ((C5RE) c0m4.get()).A01(pushProperty, "maybePlaySound", "suppress sound since already played in different notif of same msg id");
            this.A0g.Bet("notif_processing", "suppress sound since already played in different notif of same msg id");
            return;
        }
        int iOrdinal = newMessageNotification.A0K.ordinal();
        boolean z = true;
        if (iOrdinal != 1 && (iOrdinal == 0 || iOrdinal == 2 ? this.A0i != C02P.A0Q : !newMessageNotification.A06() || !((AudioManager) this.A03.get()).isMusicActive() || ((C40351pV) this.A0V.get()).A03())) {
            z = false;
        }
        FbUserSession fbUserSessionA08 = A08();
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A04(fbUserSessionA08, 66124);
        ServerMessageAlertFlags serverMessageAlertFlags = newMessageNotification.A0L;
        if ((serverMessageAlertFlags == null || !serverMessageAlertFlags.A01) && !anonymousClass463.A0L(fbUserSessionA08) && z) {
            c126345wzA01.A00("play_sound_if_allowed");
            if (!((C126535xZ) this.A0J.get()).A03(newMessageNotification.A0I, A0d(newMessageNotification.A04()), false)) {
                this.A0g.Bet("notif_processing", "Play sound is not allowed");
            } else {
                c4mi.A02();
                ((C5RE) c0m4.get()).A01(pushProperty, "maybePlaySound", AbstractC76793hO.A00(619));
            }
        }
    }

    @Override // p000X.HRF
    public void AFK(String str) throws Exception {
        ImmutableList immutableListBuild;
        ImmutableList immutableListBuild2;
        ImmutableList immutableListBuild3;
        boolean z = true;
        if (!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0P.get())).Ac4(2342155265484329668L) && AbstractC29281Ij.A0C(str, "InboxFragmentOnPause", "InboxFragmentOnVisible")) {
            z = false;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (z) {
            C28051Cd c28051CdA05 = ((C29051Hk) C273418w.A0D(((C1DM) AbstractC272018e.A05(68059)).A00)).A05(C1DM.A2S, "notifications/recent_threads/", true);
            Set setAvC = C18N.A0Q(this.A09).AvC(c28051CdA05);
            if (setAvC.isEmpty()) {
                immutableListBuild3 = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = setAvC.iterator();
                while (it.hasNext()) {
                    String strDecode = Uri.decode(((C4JC) it.next()).A02(c28051CdA05));
                    if (strDecode != null) {
                        builder.add((Object) strDecode);
                    }
                }
                immutableListBuild3 = builder.build();
            }
            C4GG it2 = immutableListBuild3.iterator();
            while (it2.hasNext()) {
                ThreadKey threadKeyA0Q = ThreadKey.A0Q(AnonymousClass001.A0h(it2), true);
                if (threadKeyA0Q != null) {
                    ((C1074352u) this.A0s.get()).A02(this.A00, fbUserSessionA06, threadKeyA0Q, str);
                }
            }
        }
        C0M4 c0m4 = this.A0S;
        ((AnonymousClass530) c0m4.get()).A00(null, 10001);
        ((AnonymousClass530) c0m4.get()).A00(null, 10004);
        C90774Ll c90774Ll = (C90774Ll) this.A0a.get();
        if ("SwitchAccountToPage".equals(str)) {
            for (StatusBarNotification statusBarNotification : ((NotificationManager) c90774Ll.A07.get()).getActiveNotifications()) {
                if (statusBarNotification.getId() != 10051) {
                    AnonymousClass531.A01(statusBarNotification, (AnonymousClass531) c90774Ll.A06.get());
                }
            }
        } else if ("Logout".equals(str)) {
            C0M4 c0m42 = c90774Ll.A08;
            C4VE c4ve = (C4VE) c0m42.get();
            C28051Cd c28051Cd = C4VE.A02;
            Set setAvC2 = C273418w.A0B(c4ve.A00).AvC(c28051Cd);
            if (setAvC2.isEmpty()) {
                immutableListBuild = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder2 = ImmutableList.builder();
                Iterator it3 = setAvC2.iterator();
                while (it3.hasNext()) {
                    String strDecode2 = Uri.decode(((C4JC) it3.next()).A02(c28051Cd));
                    if (strDecode2 != null) {
                        builder2.add((Object) strDecode2);
                    }
                }
                immutableListBuild = builder2.build();
            }
            C24750yX.A0C(immutableListBuild);
            C4GG it4 = immutableListBuild.iterator();
            while (it4.hasNext()) {
                ((AnonymousClass530) c90774Ll.A05.get()).A00(AnonymousClass001.A0h(it4), 10051);
            }
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A09(c90774Ll.A01, 65552));
            C4VE c4ve2 = (C4VE) c0m42.get();
            C28051Cd c28051Cd2 = C4VE.A03;
            C0M4 c0m43 = c4ve2.A00.A00;
            for (C28051Cd c28051Cd3 : C18N.A0R(c0m43).AvC(c28051Cd2)) {
                C48c c48cA0U = C18P.A0U(c0m43);
                c48cA0U.Co4(c28051Cd3);
                c48cA0U.commit();
            }
        }
        C0M4 c0m44 = this.A09;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m44.get();
        C28051Cd c28051Cd4 = C1DM.A2b;
        Set setAvC3 = fbSharedPreferences.AvC(c28051Cd4);
        if (setAvC3.isEmpty()) {
            immutableListBuild2 = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder3 = ImmutableList.builder();
            Iterator it5 = setAvC3.iterator();
            while (it5.hasNext()) {
                String strDecode3 = Uri.decode(C18N.A0Q(c0m44).BGI((C28051Cd) it5.next(), ""));
                if (strDecode3 != null) {
                    builder3.add((Object) strDecode3);
                }
            }
            immutableListBuild2 = builder3.build();
        }
        C4GG it6 = immutableListBuild2.iterator();
        while (it6.hasNext()) {
            ((AnonymousClass530) c0m4.get()).A00(AnonymousClass001.A0h(it6), 10010);
        }
        if (str.equals("InboxFragmentOnVisible")) {
            ((AnonymousClass530) c0m4.get()).A00(null, 10250);
        }
        C48c c48cEdit = ((FbSharedPreferences) c0m44.get()).edit();
        c48cEdit.Cph(((C29051Hk) ((C1DM) AbstractC272018e.A05(68059)).A00.A00.get()).A05(C1DM.A2S, "notifications/recent_threads/", true));
        c48cEdit.commit();
        C48c c48cEdit2 = ((FbSharedPreferences) c0m44.get()).edit();
        c48cEdit2.Cph(c28051Cd4);
        c48cEdit2.commit();
        if ("Logout".equals(str)) {
            AnonymousClass531 anonymousClass531A0E = A0E(this);
            ((C55322dd) C273418w.A0D(anonymousClass531A0E.A00)).A00.cancelAll();
            C83523uF c83523uF = anonymousClass531A0E.A03.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c83523uF.A0B;
            c1ye.A05("messaging.notify.notificationeventlistener.NotificationEventListenerInterfaceSpec", "onAllNotificationsCancelled");
            try {
                if (C83523uF.A01(c83523uF)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.notificationeventlistener.debug.DebugNotificationEventListener", "onAllNotificationsCancelled");
                }
                if (C83523uF.A00(c83523uF)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.notify.notificationeventlistener.activenotificationstracker.ActiveNotificationsTrackerNotificationEventListener", "onAllNotificationsCancelled");
                    try {
                        try {
                            C86203zr c86203zr = (C86203zr) C273418w.A0D(c83523uF.A00.A00);
                            c86203zr.A02.clear();
                            if (C86203zr.A01(c86203zr)) {
                                c86203zr.A03.clear();
                            }
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        this.A0w.get();
        this.A0g.Bet("notif_actions", AbstractC10760Rg.A0Z("Clear all notifications. Reason:", str));
    }

    @Override // p000X.HRF
    public void AFV() {
        A0E(this).A06(10035);
    }

    @Override // p000X.HRF
    public void AFZ(String str) {
        C0M4 c0m4 = this.A0U;
        ((AnonymousClass531) c0m4.get()).A09(str, 10003);
        ((AnonymousClass531) c0m4.get()).A09(str, 10010);
    }

    @Override // p000X.HRF
    public void AFe() {
        A0E(this).A06(10018);
    }

    @Override // p000X.HRF
    public void AFf(ImmutableList immutableList) {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            A0E(this).A09(it.next().toString(), 10018);
        }
    }

    @Override // p000X.HRF
    public void AFh(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A0E(this).A09(AnonymousClass001.A0h(it), 10026);
        }
    }

    @Override // p000X.HRF
    public void AFj(EnumC83273tb enumC83273tb) {
        if (enumC83273tb == EnumC83273tb.A3j) {
            A0E(this).A06(10004);
        }
    }

    @Override // p000X.HRF
    public void AFm() {
        A0E(this).A06(10068);
    }

    @Override // p000X.HRF
    public void AFv() {
        A0E(this).A06(10032);
    }

    @Override // p000X.HRF
    public void AFx(ThreadKey threadKey) {
        threadKey.toString();
        A0E(this).A09(threadKey.toString(), 10041);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00f7 A[SYNTHETIC] */
    @Override // p000X.HRF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AFy(FbUserSession fbUserSession, ThreadKey threadKey, String str) throws JSONException {
        String strA01;
        long j;
        String string = threadKey.toString();
        ((C1074352u) this.A0s.get()).A02(this.A00, fbUserSession, threadKey, str);
        C0M4 c0m4 = this.A0U;
        ((AnonymousClass531) c0m4.get()).A09(string, 10042);
        ((AnonymousClass531) c0m4.get()).A09(string, 10152);
        ((AnonymousClass531) c0m4.get()).A09(string, 30948);
        ((AnonymousClass531) c0m4.get()).A09(string, 10018);
        ((AnonymousClass531) c0m4.get()).A09(string, 10074);
        ((AnonymousClass531) c0m4.get()).A09(string, 10098);
        ((AnonymousClass531) c0m4.get()).A09(string, 10078);
        ((AnonymousClass531) c0m4.get()).A09(string, 900010078);
        ((AnonymousClass531) c0m4.get()).A09(string, 10079);
        ((AnonymousClass531) c0m4.get()).A09(string, 10080);
        ((AnonymousClass531) c0m4.get()).A09(string, 10092);
        FbUserSession fbUserSessionA08 = A08();
        Context context = AnonymousClass532.A00;
        C24750yX.A0G(fbUserSessionA08, 0);
        AbstractC272018e.A05(67974);
        if (C18N.A1X(C1CO.A0A(fbUserSessionA08), 36323646523920755L)) {
            JewelDataProvider jewelDataProvider = (JewelDataProvider) C1C7.A02(null, fbUserSessionA08, 82326);
            Set set = jewelDataProvider.A0J;
            int size = set.size();
            List listA0p = AbstractC12100Xa.A0p((Iterable) JewelDataProvider.A01(jewelDataProvider).A03.getValue(), 20);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA0p) {
                if (!((C5qI) obj).A02()) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            ArrayList<C5qI> arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C5qI c5qI = (C5qI) next;
                if (jewelDataProvider.A0I.contains(c5qI.A04)) {
                    String str2 = c5qI.A04;
                    switch (str2.hashCode()) {
                        case -1874205394:
                            if (str2.equals("msgr_e2ee_message_reminder")) {
                                strA01 = c5qI.A01("thread_pk");
                                j = threadKey.A01;
                                if (C24750yX.areEqual(strA01, String.valueOf(j))) {
                                    break;
                                } else {
                                    arrayList2.add(next);
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -481029299:
                            if (!str2.equals("messenger_om_missed_call")) {
                                break;
                            } else {
                                strA01 = c5qI.A01("sender_fbid");
                                j = threadKey.A02;
                                if (C24750yX.areEqual(strA01, String.valueOf(j))) {
                                }
                            }
                            break;
                        case -96849274:
                            if (!str2.equals("messenger_community_digest")) {
                                break;
                            } else {
                                strA01 = c5qI.A01("thread_id");
                                j = threadKey.A04;
                                if (C24750yX.areEqual(strA01, String.valueOf(j))) {
                                }
                            }
                            break;
                        case 367906136:
                            if (!str2.equals("marketplace_buyer_message_received_reminder")) {
                                break;
                            } else {
                                strA01 = c5qI.A01("thread_id");
                                j = threadKey.A04;
                                if (C24750yX.areEqual(strA01, String.valueOf(j))) {
                                }
                            }
                            break;
                    }
                }
            }
            for (C5qI c5qI2 : arrayList2) {
                set.remove(c5qI2.A0A);
                JewelDataProvider.A00(jewelDataProvider, c5qI2.A07).BiJ(jewelDataProvider.A08, jewelDataProvider.A09, c5qI2);
            }
            if (size != set.size()) {
                JewelDataProvider.A06(jewelDataProvider);
            }
        }
        if (threadKey.A17()) {
            try {
                for (StatusBarNotification statusBarNotification : ((NotificationManager) this.A0W.get()).getActiveNotifications()) {
                    Bundle bundle = statusBarNotification.getNotification().extras;
                    if (bundle != null) {
                        try {
                            String string2 = bundle.getString("msgId", "");
                            if (threadKey.toString().equals(bundle.getString("threadKeyString", null))) {
                                ((AnonymousClass530) this.A0S.get()).A00(threadKey.toString(), string2.hashCode());
                            }
                        } catch (RuntimeException e) {
                            C18N.A0I(this.A08).softReport("DefaultMessagingNotificationHandler", AbstractC10760Rg.A0x("Exception while accessing notification bundle for thread = ", threadKey.toString(), ", notification = ", statusBarNotification.getKey()), e);
                        }
                    }
                }
            } catch (Exception e2) {
                C18N.A0I(this.A08).softReport("DefaultMessagingNotificationHandler", "Failed to clear CommunityChat notifications", e2);
            }
        }
        String strA0z = threadKey.A0z();
        this.A0w.get();
        this.A0g.Bet("notif_actions", AbstractC10760Rg.A0x("Clear thread notification, ThreadKey:", strA0z, ", Reason:", str));
        if (str.equals("ThreadViewFragmentOnResume")) {
            ((AnonymousClass530) this.A0S.get()).A00(null, 10250);
        }
    }

    @Override // p000X.HRF
    public String getName() {
        return "DefaultNotifHandler";
    }
}
