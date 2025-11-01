package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.afs.plugins.messengerafscancelincomplete.pushdatahandler.MessengerAFSCancelationIncompletePushDataHandlerImpl;
import com.facebook.messaging.afs.plugins.messengerafslinkingbothsubscribed.pushdatahandler.MessengerAFSLinkingBothSubscribedPushDataHandlerImpl;
import com.facebook.messaging.afs.plugins.messengerafslinkingmultiplesubscriptiondeferreddowngrade.pushdatahandler.C0111x8d87c909;
import com.facebook.messaging.afs.plugins.messengerafsmultiplesubscriptionvariablepricing.pushdatahandler.C0115xea223504;
import com.facebook.messaging.afs.plugins.messengerafsstandardunlinking.pushdatahandler.MessengerAFSStandardUnlinkingPushDataHandlerImpl;
import com.facebook.messaging.afs.plugins.messengerafssubscriptioncanceleddevicesettings.pushdatahandler.C0117x369d6e3c;
import com.facebook.messaging.afs.plugins.messengerafsunlinkingdeferreddowngradenextbillingcycle.pushdatahandler.C0119xc9413a86;
import com.facebook.messaging.afs.plugins.messengerafsupgradedevicesetting.pushdatahandler.MessengerAFSUpgradeDeviceSettingPushDataHandlerImpl;
import com.facebook.messaging.afs.plugins.messengerafsyouthshouldcancelsubscription.pushdatahandler.MessengerAFSYouthShouldCancelSubscriptionPushDataHandlerImpl;
import com.facebook.messaging.afs.plugins.p022xfce8457a.pushdatahandler.C0113xab13406b;
import com.facebook.messaging.communitymessaging.plugins.notify.defaulthandler.pushdatahandler.CommunityMessagingDefaultNotificationPushDataHandlerImpl;
import com.facebook.messaging.contacts.plugins.statuschange.pushdatahandler.MessengerStatusChangePushDataHandlerImpl;
import com.facebook.messaging.encryptedbackups.networkverification.notification.plugins.processor.EbNetworkVerificationRestoreNotificationProcessor;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.notification.plugins.processor.EbOneTimeCodeNotificationProcessor;
import com.facebook.messaging.encryptedbackups.pinreset.notification.plugins.processor.EbPinResetNotificationProcessor;
import com.facebook.messaging.encryptedbackups.web2mobile.notification.plugins.reset.processor.Web2MobileResetNotificationProcessor;
import com.facebook.messaging.events.plugins.reminder.pushdatahandler.EventReminderPushDataHandlerImpl;
import com.facebook.messaging.friending.plugins.friendinstall.pushdatahandler.FriendInstallPushDataHandlerImpl;
import com.facebook.messaging.groups.plugins.joinrequest.pushdatahandler.JoinRequestPushDataHandlerImpl;
import com.facebook.messaging.montage.notify.plugins.addyours.pushdatahandler.MessengerStoriesAddYoursPushDataHandlerImplementation;
import com.facebook.messaging.montage.notify.plugins.montagemessage.pushdatahandler.MontageMessagePushDataHandlerImpl;
import com.facebook.messaging.montage.notify.plugins.storyseen.pushdatahandler.DirectMessageStorySeenPushDataHandlerImpl;
import com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.pushdatahandler.PageMessageAggregatedReminderPushDataHandlerImpl;
import com.facebook.messaging.notify.backgroundaccount.plugins.notify.pushdatahandler.BackgroundAccountPushDataHandlerImpl;
import com.facebook.messaging.notify.backgroundaccount.plugins.replyreminder.pushdatahandler.BackgroundAccountReplyReminderPushDataHandlerImpl;
import com.facebook.messaging.notify.minos.plugins.editmessagepushdatahandler.MessengerMinosEditMessagePushDataHandlerImpl;
import com.facebook.messaging.notify.minos.plugins.pushdatahandler.MessengerMinosPushDataHandlerImpl;
import com.facebook.messaging.notify.minos.plugins.reactmessagepushdatahandler.MessengerMinosReactMessagePushDataHandlerImpl;
import com.facebook.messaging.notify.minos.plugins.unsendmessagepushdatahandler.MessengerMinosUnsendMessagePushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.mqtt.pushdatahandler.WakeupMqttPushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.chatencouragement.pushdatahandler.ChatEncouragementPushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.internalnotif.pushdatahandler.InternalNotificationPushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.newmessage.pushdatahandler.NewMessagePushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.reminder.pushdatahandler.ReminderPushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.richresponse.pushdatahandler.RichResponsePushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.stalenotif.pushdatahandler.StalePushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.unwatchedreplyreminder.pushhandler.UnwatchedReplyReminderNotificationPushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.zeropush.pushdatahandler.ZeroPushDataHandlerImpl;
import com.facebook.messaging.notify.replyreminder.plugins.pushdatahandler.impl.MessengerE2eeMessageReminderPushDataHandlerImpl;
import com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.pushdatahandler.ReadReplyReminderPushDataHandlerImpl;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.pushdatahandler.ReplyReminderDigestPushDataHandlerImpl;
import com.facebook.messaging.pagereply.plugins.pagemessage.pushdatahandler.PageMessagePushDataHandlerImpl;
import com.facebook.messaging.pagereply.plugins.profileplusmessage.pushdatahandler.ProfilePlusMessagePushDataHandlerImpl;
import com.facebook.messaging.payments.plugins.p2p.pushdatahandler.P2pPushDataHandlerImpl;
import com.facebook.messaging.quicksnap.notify.plugins.quicksnapreaction.notificationdatahandler.MsgrQuicksnapReactionNotificationPushDataHandlerImpl;
import com.facebook.messaging.quicksnap.notify.plugins.quicksnapsent.notificationdatahandler.MsgrQuicksnapSentNotificationPushDataHandlerImpl;
import com.facebook.messaging.reactions.plugins.reactions.pushdatahandler.MessageReactionPushDataHandlerImpl;
import com.facebook.messaging.rtc.bic.plugins.bicconsentrequest.pushdatahandler.BicConsentRequestPushDataHandlerImpl;
import com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate.pushdatahandler.GroupCallUpdatePushDataHandlerImpl;
import com.facebook.messaging.rtc.plugins.missedcall.pushdatahandler.MissedCallNotificationPushDataHandlerImpl;
import com.facebook.messaging.rtc.plugins.tryareffect.pushdatahandler.TryArEffectPushDataHandlerImpl;
import com.facebook.messaging.rtc.plugins.voip.pushdatahandler.VoipPushDataHandlerImpl;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushdatahandler.pushdatahandler.SecureMessageOverWAPushDataHandlerImpl;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.notify.pushdatahandler.MessageRequestPushDataHandlerImpl;
import com.facebook.presence.note.plugins.notesnotif.pushdatahandler.NotesNotificationPushDataHandlerImpl;
import com.facebook.pushlite.model.PushInfraMetaData;
import java.util.EnumSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5x7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5x7 {
    public MessengerAFSCancelationIncompletePushDataHandlerImpl A00;
    public MessengerAFSLinkingBothSubscribedPushDataHandlerImpl A01;
    public C0111x8d87c909 A02;
    public C0113xab13406b A03;
    public C0115xea223504 A04;
    public MessengerAFSStandardUnlinkingPushDataHandlerImpl A05;
    public C0117x369d6e3c A06;
    public C0119xc9413a86 A07;
    public MessengerAFSUpgradeDeviceSettingPushDataHandlerImpl A08;
    public MessengerAFSYouthShouldCancelSubscriptionPushDataHandlerImpl A09;
    public CommunityMessagingDefaultNotificationPushDataHandlerImpl A0A;
    public MessengerStatusChangePushDataHandlerImpl A0B;
    public EbNetworkVerificationRestoreNotificationProcessor A0C;
    public EbOneTimeCodeNotificationProcessor A0D;
    public EbPinResetNotificationProcessor A0E;
    public Web2MobileResetNotificationProcessor A0F;
    public EventReminderPushDataHandlerImpl A0G;
    public FriendInstallPushDataHandlerImpl A0H;
    public JoinRequestPushDataHandlerImpl A0I;
    public MessengerStoriesAddYoursPushDataHandlerImplementation A0J;
    public MontageMessagePushDataHandlerImpl A0K;
    public DirectMessageStorySeenPushDataHandlerImpl A0L;
    public PageMessageAggregatedReminderPushDataHandlerImpl A0M;
    public BackgroundAccountPushDataHandlerImpl A0N;
    public BackgroundAccountReplyReminderPushDataHandlerImpl A0O;
    public MessengerMinosPushDataHandlerImpl A0P;
    public ChatEncouragementPushDataHandlerImpl A0Q;
    public InternalNotificationPushDataHandlerImpl A0R;
    public NewMessagePushDataHandlerImpl A0S;
    public ReminderPushDataHandlerImpl A0T;
    public RichResponsePushDataHandlerImpl A0U;
    public StalePushDataHandlerImpl A0V;
    public UnwatchedReplyReminderNotificationPushDataHandlerImpl A0W;
    public MessengerE2eeMessageReminderPushDataHandlerImpl A0X;
    public ReadReplyReminderPushDataHandlerImpl A0Y;
    public ReplyReminderDigestPushDataHandlerImpl A0Z;
    public PageMessagePushDataHandlerImpl A0a;
    public ProfilePlusMessagePushDataHandlerImpl A0b;
    public P2pPushDataHandlerImpl A0c;
    public MsgrQuicksnapReactionNotificationPushDataHandlerImpl A0d;
    public MsgrQuicksnapSentNotificationPushDataHandlerImpl A0e;
    public MessageReactionPushDataHandlerImpl A0f;
    public BicConsentRequestPushDataHandlerImpl A0g;
    public GroupCallUpdatePushDataHandlerImpl A0h;
    public MissedCallNotificationPushDataHandlerImpl A0i;
    public TryArEffectPushDataHandlerImpl A0j;
    public VoipPushDataHandlerImpl A0k;
    public SecureMessageOverWAPushDataHandlerImpl A0l;
    public MessageRequestPushDataHandlerImpl A0m;
    public NotesNotificationPushDataHandlerImpl A0n;
    public Object A0o;
    public Object A0p;
    public Object A0q;
    public Object A0r;
    public Object A0s;
    public Object A0t;
    public Object A0u;
    public Object A0v;
    public Object A0w;
    public Object A0x;
    public Object A0y;
    public Object A0z;
    public Object A10;
    public Object A11;
    public Object A12;
    public Object A13;
    public Object A14;
    public Object A15;
    public Object A16;
    public Object A17;
    public Object A18;
    public Object A19;
    public Object A1A;
    public Object A1B;
    public MessengerMinosEditMessagePushDataHandlerImpl A1C;
    public MessengerMinosReactMessagePushDataHandlerImpl A1D;
    public MessengerMinosUnsendMessagePushDataHandlerImpl A1E;
    public WakeupMqttPushDataHandlerImpl A1F;
    public ZeroPushDataHandlerImpl A1G;
    public Object A1H;
    public Object A1I;
    public Object A1J;
    public Object A1K;
    public Object A1L;
    public Object A1M;
    public Object A1N;
    public Object A1O;
    public Object A1P;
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
    public final Context A1m;
    public final FbUserSession A1n;
    public final C4H2 A1o = C1Y9.A02;
    public final C1YE A1p = C1YE.A01;
    public final C1ZI A1q;
    public final PushInfraMetaData A1r;

    public C5x7(Context context, FbUserSession fbUserSession, C1ZI c1zi, PushInfraMetaData pushInfraMetaData) {
        this.A1m = context;
        this.A1n = fbUserSession;
        this.A1q = c1zi;
        this.A1r = pushInfraMetaData;
    }

    public static Boolean A00(C5x7 c5x7, String str) {
        return c5x7.A1o.BZU(str);
    }

    public static boolean A01(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.communitymessaging.notify.defaulthandler.pushdatahandler.CommunityMessagingDefaultNotificationPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.communitymessaging.plugins.notify.defaulthandler.CommunitymessagingNotifyDefaulthandlerKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7WV.A00 != i || (bool = C7WV.A01) == null) ? C7WV.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c5x7.A1m;
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0H(context, 1, fbUserSession);
                        CommunityMessagingDefaultNotificationPushDataHandlerImpl communityMessagingDefaultNotificationPushDataHandlerImpl = new CommunityMessagingDefaultNotificationPushDataHandlerImpl();
                        communityMessagingDefaultNotificationPushDataHandlerImpl.A00 = context;
                        communityMessagingDefaultNotificationPushDataHandlerImpl.A01 = fbUserSession;
                        communityMessagingDefaultNotificationPushDataHandlerImpl.A02 = AbstractC93764aE.A0F();
                        communityMessagingDefaultNotificationPushDataHandlerImpl.A03 = AbstractC93734aB.A0c();
                        communityMessagingDefaultNotificationPushDataHandlerImpl.A04 = C273318u.A01(context, 98761);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0A = communityMessagingDefaultNotificationPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1H = obj;
                } catch (Exception e) {
                    c5x7.A1H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1H != C1Y5.A03;
    }

    public static boolean A02(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.encryptedbackups.onetimecode.generateflow.notification.processor.EbOneTimeCodeNotificationProcessor");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.encryptedbackups.onetimecode.generateflow.notification.plugins.EncryptedbackupsOnetimecodeGenerateflowNotificationKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7WX.A00 != i || (bool = C7WX.A01) == null) ? C7WX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        EbOneTimeCodeNotificationProcessor ebOneTimeCodeNotificationProcessor = new EbOneTimeCodeNotificationProcessor();
                        ebOneTimeCodeNotificationProcessor.A00 = fbUserSession;
                        ebOneTimeCodeNotificationProcessor.A01 = AbstractC93734aB.A0Y();
                        ebOneTimeCodeNotificationProcessor.A02 = C273518x.A00(67219);
                        ebOneTimeCodeNotificationProcessor.A03 = AbstractC93764aE.A0F();
                        ebOneTimeCodeNotificationProcessor.A04 = AbstractC93734aB.A0c();
                        ebOneTimeCodeNotificationProcessor.A05 = C273518x.A00(3);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0D = ebOneTimeCodeNotificationProcessor;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1I = obj;
                } catch (Exception e) {
                    c5x7.A1I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1I != C1Y5.A03;
    }

    public static boolean A03(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.encryptedbackups.pinreset.notification.processor.EbPinResetNotificationProcessor");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.encryptedbackups.pinreset.notification.plugins.EncryptedbackupsPinresetNotificationKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7WY.A00 != i || (bool = C7WY.A01) == null) ? C7WY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        EbPinResetNotificationProcessor ebPinResetNotificationProcessor = new EbPinResetNotificationProcessor();
                        ebPinResetNotificationProcessor.A00 = fbUserSession;
                        ebPinResetNotificationProcessor.A01 = AbstractC93734aB.A0Y();
                        ebPinResetNotificationProcessor.A02 = C273518x.A00(67219);
                        ebPinResetNotificationProcessor.A03 = AbstractC93764aE.A0F();
                        ebPinResetNotificationProcessor.A04 = AbstractC93734aB.A0c();
                        ebPinResetNotificationProcessor.A05 = C273518x.A00(3);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0E = ebPinResetNotificationProcessor;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1J = obj;
                } catch (Exception e) {
                    c5x7.A1J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1J != C1Y5.A03;
    }

    public static boolean A04(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.encryptedbackups.web2mobile.notification.reset.processor.Web2MobileResetNotificationProcessor");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.encryptedbackups.web2mobile.notification.plugins.reset.EncryptedbackupsWeb2mobileNotificationResetKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7WZ.A00 != i || (bool = C7WZ.A01) == null) ? C7WZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        Web2MobileResetNotificationProcessor web2MobileResetNotificationProcessor = new Web2MobileResetNotificationProcessor();
                        web2MobileResetNotificationProcessor.A00 = fbUserSession;
                        web2MobileResetNotificationProcessor.A02 = C273518x.A00(67219);
                        web2MobileResetNotificationProcessor.A01 = AbstractC93734aB.A0Y();
                        web2MobileResetNotificationProcessor.A03 = AbstractC93764aE.A0F();
                        web2MobileResetNotificationProcessor.A04 = AbstractC93734aB.A0c();
                        web2MobileResetNotificationProcessor.A05 = C273518x.A00(3);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0F = web2MobileResetNotificationProcessor;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1K = obj;
                } catch (Exception e) {
                    c5x7.A1K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1K != C1Y5.A03;
    }

    public static boolean A05(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.friending.friendinstall.pushdatahandler.FriendInstallPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.friending.plugins.friendinstall.FriendingFriendinstallKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156687Wc.A00 != i || (bool = AbstractC156687Wc.A01) == null) ? AbstractC156687Wc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        FriendInstallPushDataHandlerImpl friendInstallPushDataHandlerImpl = new FriendInstallPushDataHandlerImpl();
                        friendInstallPushDataHandlerImpl.A00 = fbUserSession;
                        friendInstallPushDataHandlerImpl.A01 = AbstractC93764aE.A0F();
                        friendInstallPushDataHandlerImpl.A03 = AbstractC93764aE.A0E();
                        friendInstallPushDataHandlerImpl.A02 = C273318u.A00(100475);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0H = friendInstallPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1L = obj;
                } catch (Exception e) {
                    c5x7.A1L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1L != C1Y5.A03;
    }

    public static boolean A06(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.montage.notify.addyours.pushdatahandler.MessengerStoriesAddYoursPushDataHandlerImplementation");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.montage.notify.plugins.addyours.MontageNotifyAddyoursKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156737Wh.A00 != i || (bool = AbstractC156737Wh.A01) == null) ? AbstractC156737Wh.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        Context context = c5x7.A1m;
                        C24750yX.A0H(fbUserSession, 1, context);
                        MessengerStoriesAddYoursPushDataHandlerImplementation messengerStoriesAddYoursPushDataHandlerImplementation = new MessengerStoriesAddYoursPushDataHandlerImplementation();
                        messengerStoriesAddYoursPushDataHandlerImplementation.A01 = fbUserSession;
                        messengerStoriesAddYoursPushDataHandlerImplementation.A00 = context;
                        messengerStoriesAddYoursPushDataHandlerImplementation.A02 = AbstractC93764aE.A0F();
                        messengerStoriesAddYoursPushDataHandlerImplementation.A03 = AbstractC93734aB.A0c();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0J = messengerStoriesAddYoursPushDataHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1M = obj;
                } catch (Exception e) {
                    c5x7.A1M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1M != C1Y5.A03;
    }

    public static boolean A07(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.montage.notify.montagemessage.pushdatahandler.MontageMessagePushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.montage.notify.plugins.montagemessage.MontageNotifyMontagemessageKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156747Wi.A00 != i || (bool = AbstractC156747Wi.A01) == null) ? AbstractC156747Wi.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        MontageMessagePushDataHandlerImpl montageMessagePushDataHandlerImpl = new MontageMessagePushDataHandlerImpl();
                        montageMessagePushDataHandlerImpl.A00 = fbUserSession;
                        montageMessagePushDataHandlerImpl.A01 = AbstractC93764aE.A0F();
                        montageMessagePushDataHandlerImpl.A02 = AbstractC93764aE.A0E();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0K = montageMessagePushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1N = obj;
                } catch (Exception e) {
                    c5x7.A1N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1N != C1Y5.A03;
    }

    public static boolean A08(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.montage.notify.storyseen.pushdatahandler.DirectMessageStorySeenPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.montage.notify.plugins.storyseen.MontageNotifyStoryseenKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156757Wj.A00 != i || (bool = AbstractC156757Wj.A01) == null) ? AbstractC156757Wj.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        DirectMessageStorySeenPushDataHandlerImpl directMessageStorySeenPushDataHandlerImpl = new DirectMessageStorySeenPushDataHandlerImpl();
                        directMessageStorySeenPushDataHandlerImpl.A00 = fbUserSession;
                        directMessageStorySeenPushDataHandlerImpl.A01 = AbstractC93764aE.A0F();
                        directMessageStorySeenPushDataHandlerImpl.A02 = AbstractC93764aE.A0E();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0L = directMessageStorySeenPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1O = obj;
                } catch (Exception e) {
                    c5x7.A1O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1O != C1Y5.A03;
    }

    public static boolean A09(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.backgroundaccount.notify.pushdatahandler.BackgroundAccountPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.backgroundaccount.plugins.notify.NotifyBackgroundaccountNotifyKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156777Wl.A00 != i || (bool = AbstractC156777Wl.A01) == null) ? AbstractC156777Wl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        BackgroundAccountPushDataHandlerImpl backgroundAccountPushDataHandlerImpl = new BackgroundAccountPushDataHandlerImpl();
                        backgroundAccountPushDataHandlerImpl.A00 = fbUserSession;
                        backgroundAccountPushDataHandlerImpl.A02 = AbstractC93764aE.A0F();
                        backgroundAccountPushDataHandlerImpl.A01 = C273318u.A00(100223);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0N = backgroundAccountPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1P = obj;
                } catch (Exception e) {
                    c5x7.A1P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1P != C1Y5.A03;
    }

    public static boolean A0A(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.backgroundaccount.replyreminder.pushdatahandler.BackgroundAccountReplyReminderPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.backgroundaccount.plugins.replyreminder.NotifyBackgroundaccountReplyreminderKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156787Wm.A00 != i || (bool = AbstractC156787Wm.A01) == null) ? AbstractC156787Wm.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c5x7.A1m;
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0H(context, 1, fbUserSession);
                        BackgroundAccountReplyReminderPushDataHandlerImpl backgroundAccountReplyReminderPushDataHandlerImpl = new BackgroundAccountReplyReminderPushDataHandlerImpl();
                        backgroundAccountReplyReminderPushDataHandlerImpl.A00 = context;
                        backgroundAccountReplyReminderPushDataHandlerImpl.A01 = fbUserSession;
                        backgroundAccountReplyReminderPushDataHandlerImpl.A04 = AbstractC93764aE.A0F();
                        backgroundAccountReplyReminderPushDataHandlerImpl.A02 = C273318u.A00(100223);
                        backgroundAccountReplyReminderPushDataHandlerImpl.A03 = C273318u.A00(100515);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0O = backgroundAccountReplyReminderPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1Q = obj;
                } catch (Exception e) {
                    c5x7.A1Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1Q != C1Y5.A03;
    }

    public static boolean A0B(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.minos.editmessagepushdatahandler.MessengerMinosEditMessagePushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.minos.plugins.NotifyMinosKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156797Wn.A00 != i || (bool = AbstractC156797Wn.A01) == null) ? AbstractC156797Wn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        MessengerMinosEditMessagePushDataHandlerImpl messengerMinosEditMessagePushDataHandlerImpl = new MessengerMinosEditMessagePushDataHandlerImpl();
                        messengerMinosEditMessagePushDataHandlerImpl.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A1C = messengerMinosEditMessagePushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1R = obj;
                } catch (Exception e) {
                    c5x7.A1R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1R != C1Y5.A03;
    }

    public static boolean A0C(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.minos.pushdatahandler.MessengerMinosPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.minos.plugins.NotifyMinosKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156797Wn.A00 != i || (bool = AbstractC156797Wn.A01) == null) ? AbstractC156797Wn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        MessengerMinosPushDataHandlerImpl messengerMinosPushDataHandlerImpl = new MessengerMinosPushDataHandlerImpl();
                        messengerMinosPushDataHandlerImpl.A00 = fbUserSession;
                        messengerMinosPushDataHandlerImpl.A02 = AbstractC93764aE.A0F();
                        messengerMinosPushDataHandlerImpl.A01 = C273518x.A00(131123);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0P = messengerMinosPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1S = obj;
                } catch (Exception e) {
                    c5x7.A1S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1S != C1Y5.A03;
    }

    public static boolean A0D(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.minos.reactmessagepushdatahandler.MessengerMinosReactMessagePushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.minos.plugins.NotifyMinosKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156797Wn.A00 != i || (bool = AbstractC156797Wn.A01) == null) ? AbstractC156797Wn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        MessengerMinosReactMessagePushDataHandlerImpl messengerMinosReactMessagePushDataHandlerImpl = new MessengerMinosReactMessagePushDataHandlerImpl();
                        messengerMinosReactMessagePushDataHandlerImpl.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A1D = messengerMinosReactMessagePushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1T = obj;
                } catch (Exception e) {
                    c5x7.A1T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1T != C1Y5.A03;
    }

    public static boolean A0E(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.minos.unsendmessagepushdatahandler.MessengerMinosUnsendMessagePushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.minos.plugins.NotifyMinosKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156797Wn.A00 != i || (bool = AbstractC156797Wn.A01) == null) ? AbstractC156797Wn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        MessengerMinosUnsendMessagePushDataHandlerImpl messengerMinosUnsendMessagePushDataHandlerImpl = new MessengerMinosUnsendMessagePushDataHandlerImpl();
                        messengerMinosUnsendMessagePushDataHandlerImpl.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A1E = messengerMinosUnsendMessagePushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1U = obj;
                } catch (Exception e) {
                    c5x7.A1U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1U != C1Y5.A03;
    }

    public static boolean A0F(C5x7 c5x7) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c5x7.A1V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.mqtt.pushdatahandler.WakeupMqttPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.plugins.mqtt.NotifyMqttKillSwitch");
                    if (boolA00 != null) {
                        zBooleanValue = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C7OK.A00;
                        if (i2 != i || (bool = C7OK.A01) == null) {
                            if (C7OK.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.notify.mqtt.NotifyMqttKillSwitch");
                                try {
                                    try {
                                        C7OK.A01 = true;
                                        C7OK.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C7OK.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        WakeupMqttPushDataHandlerImpl wakeupMqttPushDataHandlerImpl = new WakeupMqttPushDataHandlerImpl();
                        wakeupMqttPushDataHandlerImpl.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A1F = wakeupMqttPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1V = obj;
                } catch (Exception e2) {
                    c5x7.A1V = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1V != C1Y5.A03;
    }

    public static boolean A0G(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.notifications.internalnotif.pushdatahandler.InternalNotificationPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.plugins.notifications.internalnotif.NotifyNotificationsInternalnotifKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156807Wo.A00 != i || (bool = AbstractC156807Wo.A01) == null) ? AbstractC156807Wo.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        EnumSet enumSet = InternalNotificationPushDataHandlerImpl.A04;
                        C24750yX.A0G(fbUserSession, 1);
                        InternalNotificationPushDataHandlerImpl internalNotificationPushDataHandlerImpl = new InternalNotificationPushDataHandlerImpl();
                        internalNotificationPushDataHandlerImpl.A00 = fbUserSession;
                        internalNotificationPushDataHandlerImpl.A02 = AbstractC93734aB.A0c();
                        internalNotificationPushDataHandlerImpl.A01 = AbstractC93764aE.A0F();
                        internalNotificationPushDataHandlerImpl.A03 = AbstractC93764aE.A0E();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0R = internalNotificationPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1W = obj;
                } catch (Exception e) {
                    c5x7.A1W = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1W != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e8 A[Catch: Exception -> 0x00ed, all -> 0x00f3, TryCatch #1 {Exception -> 0x00ed, blocks: (B:5:0x0014, B:7:0x001a, B:15:0x0034, B:17:0x004f, B:19:0x00e3, B:21:0x00ea, B:20:0x00e8, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:33:0x0014, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0H(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.notifications.newmessage.pushdatahandler.NewMessagePushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.plugins.notifications.newmessage.NotifyNotificationsNewmessageKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156817Wp.A00 != i || (bool = AbstractC156817Wp.A01) == null) ? AbstractC156817Wp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(68119);
                        if (C18N.A1X(C1CO.A03(), 72341207908358785L)) {
                            NewMessagePushDataHandlerImpl newMessagePushDataHandlerImpl = new NewMessagePushDataHandlerImpl();
                            newMessagePushDataHandlerImpl.A00 = fbUserSession;
                            newMessagePushDataHandlerImpl.A06 = AbstractC93764aE.A0F();
                            newMessagePushDataHandlerImpl.A0D = C273318u.A00(66266);
                            newMessagePushDataHandlerImpl.A0G = (C5H5) AbstractC272018e.A05(49260);
                            newMessagePushDataHandlerImpl.A09 = AbstractC93734aB.A0c();
                            newMessagePushDataHandlerImpl.A0A = AbstractC93764aE.A0E();
                            newMessagePushDataHandlerImpl.A08 = C273518x.A00(99132);
                            newMessagePushDataHandlerImpl.A0B = C273518x.A00(68228);
                            newMessagePushDataHandlerImpl.A05 = C273518x.A00(101247);
                            newMessagePushDataHandlerImpl.A0C = C273518x.A00(101241);
                            newMessagePushDataHandlerImpl.A03 = C273518x.A00(68507);
                            newMessagePushDataHandlerImpl.A04 = C273318u.A00(100469);
                            newMessagePushDataHandlerImpl.A02 = C273518x.A00(82986);
                            newMessagePushDataHandlerImpl.A01 = C273518x.A00(100476);
                            newMessagePushDataHandlerImpl.A07 = C273318u.A00(100475);
                            C1ZH c1zh = (C1ZH) C272118f.A01(16645);
                            newMessagePushDataHandlerImpl.A0F = c1zh;
                            newMessagePushDataHandlerImpl.A0E = c1zh.A00("notification_instance");
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c5x7.A0S = newMessagePushDataHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c5x7.A1X = obj;
                    }
                } catch (Exception e) {
                    c5x7.A1X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1X != C1Y5.A03;
    }

    public static boolean A0I(C5x7 c5x7) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c5x7.A1Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.notifications.reminder.pushdatahandler.ReminderPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.plugins.notifications.reminder.NotifyNotificationsReminderKillSwitch");
                    if (boolA00 != null) {
                        zBooleanValue = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C7OO.A00;
                        if (i2 != i || (bool = C7OO.A01) == null) {
                            if (C7OO.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.notify.notifications.reminder.NotifyNotificationsReminderKillSwitch");
                                try {
                                    try {
                                        C7OO.A01 = true;
                                        C7OO.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C7OO.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c5x7.A1m;
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0H(context, 1, fbUserSession);
                        ReminderPushDataHandlerImpl reminderPushDataHandlerImpl = new ReminderPushDataHandlerImpl();
                        reminderPushDataHandlerImpl.A00 = context;
                        reminderPushDataHandlerImpl.A01 = fbUserSession;
                        reminderPushDataHandlerImpl.A02 = AbstractC93764aE.A0F();
                        reminderPushDataHandlerImpl.A03 = AbstractC93764aE.A0E();
                        reminderPushDataHandlerImpl.A04 = (C122035or) C272118f.A01(98402);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0T = reminderPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1Y = obj;
                } catch (Exception e2) {
                    c5x7.A1Y = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1Y != C1Y5.A03;
    }

    public static boolean A0J(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.notifications.richresponse.pushdatahandler.RichResponsePushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.plugins.notifications.richresponse.NotifyNotificationsRichresponseKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156827Wq.A00 != i || (bool = AbstractC156827Wq.A01) == null) ? AbstractC156827Wq.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        RichResponsePushDataHandlerImpl richResponsePushDataHandlerImpl = new RichResponsePushDataHandlerImpl();
                        richResponsePushDataHandlerImpl.A00 = fbUserSession;
                        richResponsePushDataHandlerImpl.A01 = AbstractC93764aE.A0F();
                        richResponsePushDataHandlerImpl.A02 = AbstractC93764aE.A0E();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0U = richResponsePushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1Z = obj;
                } catch (Exception e) {
                    c5x7.A1Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1Z != C1Y5.A03;
    }

    public static boolean A0K(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.notifications.stalenotif.pushdatahandler.StalePushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.plugins.notifications.stalenotif.NotifyNotificationsStalenotifKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156837Wr.A00 != i || (bool = AbstractC156837Wr.A01) == null) ? AbstractC156837Wr.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c5x7.A1m;
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0H(context, 1, fbUserSession);
                        StalePushDataHandlerImpl stalePushDataHandlerImpl = new StalePushDataHandlerImpl();
                        stalePushDataHandlerImpl.A00 = context;
                        stalePushDataHandlerImpl.A01 = fbUserSession;
                        stalePushDataHandlerImpl.A02 = AbstractC93764aE.A0F();
                        stalePushDataHandlerImpl.A03 = AbstractC93764aE.A0E();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0V = stalePushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1a = obj;
                } catch (Exception e) {
                    c5x7.A1a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1a != C1Y5.A03;
    }

    public static boolean A0L(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.notifications.unwatchedreplyreminder.pushhandler.UnwatchedReplyReminderNotificationPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.plugins.notifications.unwatchedreplyreminder.NotifyNotificationsUnwatchedreplyreminderKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156847Ws.A00 != i || (bool = AbstractC156847Ws.A01) == null) ? AbstractC156847Ws.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c5x7.A1m;
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0H(context, 1, fbUserSession);
                        UnwatchedReplyReminderNotificationPushDataHandlerImpl unwatchedReplyReminderNotificationPushDataHandlerImpl = new UnwatchedReplyReminderNotificationPushDataHandlerImpl();
                        unwatchedReplyReminderNotificationPushDataHandlerImpl.A00 = context;
                        unwatchedReplyReminderNotificationPushDataHandlerImpl.A01 = fbUserSession;
                        unwatchedReplyReminderNotificationPushDataHandlerImpl.A03 = AbstractC93764aE.A0F();
                        unwatchedReplyReminderNotificationPushDataHandlerImpl.A02 = C273318u.A00(100515);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0W = unwatchedReplyReminderNotificationPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1b = obj;
                } catch (Exception e) {
                    c5x7.A1b = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1b != C1Y5.A03;
    }

    public static boolean A0M(C5x7 c5x7) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c5x7.A1c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.notifications.zeropush.pushdatahandler.ZeroPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.plugins.notifications.zeropush.NotifyNotificationsZeropushKillSwitch");
                    if (boolA00 != null) {
                        zBooleanValue = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C7OQ.A00;
                        if (i2 != i || (bool = C7OQ.A01) == null) {
                            if (C7OQ.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.notify.notifications.zeropush.NotifyNotificationsZeropushKillSwitch");
                                try {
                                    try {
                                        C7OQ.A01 = true;
                                        C7OQ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C7OQ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        ZeroPushDataHandlerImpl zeroPushDataHandlerImpl = new ZeroPushDataHandlerImpl();
                        zeroPushDataHandlerImpl.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A1G = zeroPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1c = obj;
                } catch (Exception e2) {
                    c5x7.A1c = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1c != C1Y5.A03;
    }

    public static boolean A0N(C5x7 c5x7) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c5x7.A1d == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.replyreminder.pushdatahandler.impl.MessengerE2eeMessageReminderPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.replyreminder.plugins.pushdatahandler.NotifyReplyreminderPushdatahandlerKillSwitch");
                    if (boolA00 != null) {
                        zBooleanValue = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C7OU.A00;
                        if (i2 != i || (bool = C7OU.A01) == null) {
                            if (C7OU.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.notify.replyreminder.pushdatahandler.NotifyReplyreminderPushdatahandlerKillSwitch");
                                try {
                                    try {
                                        C7OU.A01 = true;
                                        C7OU.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = C7OU.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c5x7.A1m;
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MessengerE2eeMessageReminderPushDataHandlerImpl messengerE2eeMessageReminderPushDataHandlerImpl = new MessengerE2eeMessageReminderPushDataHandlerImpl();
                        messengerE2eeMessageReminderPushDataHandlerImpl.A00 = context;
                        messengerE2eeMessageReminderPushDataHandlerImpl.A01 = fbUserSession;
                        messengerE2eeMessageReminderPushDataHandlerImpl.A03 = AbstractC93764aE.A0F();
                        messengerE2eeMessageReminderPushDataHandlerImpl.A02 = C273518x.A00(100661);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0X = messengerE2eeMessageReminderPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1d = obj;
                } catch (Exception e2) {
                    c5x7.A1d = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1d != C1Y5.A03;
    }

    public static boolean A0O(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.replyreminder.readreplyreminder.pushdatahandler.ReadReplyReminderPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.NotifyReplyreminderReadreplyreminderKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156857Wt.A00 != i || (bool = AbstractC156857Wt.A01) == null) ? AbstractC156857Wt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        Context context = c5x7.A1m;
                        C24750yX.A0H(fbUserSession, 1, context);
                        ReadReplyReminderPushDataHandlerImpl readReplyReminderPushDataHandlerImpl = new ReadReplyReminderPushDataHandlerImpl();
                        readReplyReminderPushDataHandlerImpl.A01 = fbUserSession;
                        readReplyReminderPushDataHandlerImpl.A00 = context;
                        readReplyReminderPushDataHandlerImpl.A04 = AbstractC93734aB.A0c();
                        readReplyReminderPushDataHandlerImpl.A03 = C273318u.A00(100515);
                        readReplyReminderPushDataHandlerImpl.A02 = C273518x.A00(100661);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0Y = readReplyReminderPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1e = obj;
                } catch (Exception e) {
                    c5x7.A1e = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1e != C1Y5.A03;
    }

    public static boolean A0P(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.notify.replyreminder.replyreminderdigest.pushdatahandler.ReplyReminderDigestPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.NotifyReplyreminderReplyreminderdigestKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7Wu.A00 != i || (bool = C7Wu.A01) == null) ? C7Wu.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c5x7.A1m;
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0H(context, 1, fbUserSession);
                        ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl = new ReplyReminderDigestPushDataHandlerImpl();
                        replyReminderDigestPushDataHandlerImpl.A00 = context;
                        replyReminderDigestPushDataHandlerImpl.A01 = fbUserSession;
                        replyReminderDigestPushDataHandlerImpl.A06 = AbstractC93764aE.A0F();
                        replyReminderDigestPushDataHandlerImpl.A07 = AbstractC93734aB.A0c();
                        replyReminderDigestPushDataHandlerImpl.A05 = C273518x.A00(16436);
                        replyReminderDigestPushDataHandlerImpl.A08 = AbstractC29061Hl.A02(fbUserSession, 100663);
                        replyReminderDigestPushDataHandlerImpl.A04 = C273318u.A00(100515);
                        replyReminderDigestPushDataHandlerImpl.A09 = C273318u.A00(100665);
                        replyReminderDigestPushDataHandlerImpl.A03 = C273518x.A00(100661);
                        replyReminderDigestPushDataHandlerImpl.A02 = C273318u.A00(100664);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0Z = replyReminderDigestPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1f = obj;
                } catch (Exception e) {
                    c5x7.A1f = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1f != C1Y5.A03;
    }

    public static boolean A0Q(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1g == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.pagereply.pagemessage.pushdatahandler.PageMessagePushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.pagereply.plugins.pagemessage.PagereplyPagemessageKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156867Wv.A00 != i || (bool = AbstractC156867Wv.A01) == null) ? AbstractC156867Wv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        PageMessagePushDataHandlerImpl pageMessagePushDataHandlerImpl = new PageMessagePushDataHandlerImpl();
                        pageMessagePushDataHandlerImpl.A00 = fbUserSession;
                        pageMessagePushDataHandlerImpl.A03 = AbstractC93734aB.A0c();
                        pageMessagePushDataHandlerImpl.A02 = AbstractC93764aE.A0F();
                        pageMessagePushDataHandlerImpl.A04 = AbstractC93764aE.A0E();
                        pageMessagePushDataHandlerImpl.A01 = C273318u.A00(67833);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0a = pageMessagePushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1g = obj;
                } catch (Exception e) {
                    c5x7.A1g = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1g != C1Y5.A03;
    }

    public static boolean A0R(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.payments.p2p.pushdatahandler.P2pPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.payments.plugins.p2p.PaymentsP2pKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156877Ww.A00 != i || (bool = AbstractC156877Ww.A01) == null) ? AbstractC156877Ww.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 1);
                        P2pPushDataHandlerImpl p2pPushDataHandlerImpl = new P2pPushDataHandlerImpl();
                        p2pPushDataHandlerImpl.A00 = fbUserSession;
                        p2pPushDataHandlerImpl.A01 = AbstractC93764aE.A0F();
                        p2pPushDataHandlerImpl.A03 = AbstractC93764aE.A0E();
                        p2pPushDataHandlerImpl.A02 = C273318u.A00(100475);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0c = p2pPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1h = obj;
                } catch (Exception e) {
                    c5x7.A1h = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1h != C1Y5.A03;
    }

    public static boolean A0S(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.quicksnap.notify.quicksnapreaction.notificationdatahandler.MsgrQuicksnapReactionNotificationPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.quicksnap.notify.plugins.quicksnapreaction.QuicksnapNotifyQuicksnapreactionKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC156907Wz.A00 != i || (bool = AbstractC156907Wz.A01) == null) ? AbstractC156907Wz.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        Context context = c5x7.A1m;
                        C24750yX.A0H(fbUserSession, 1, context);
                        MsgrQuicksnapReactionNotificationPushDataHandlerImpl msgrQuicksnapReactionNotificationPushDataHandlerImpl = new MsgrQuicksnapReactionNotificationPushDataHandlerImpl();
                        msgrQuicksnapReactionNotificationPushDataHandlerImpl.A01 = fbUserSession;
                        msgrQuicksnapReactionNotificationPushDataHandlerImpl.A00 = context;
                        msgrQuicksnapReactionNotificationPushDataHandlerImpl.A02 = AbstractC93764aE.A0F();
                        msgrQuicksnapReactionNotificationPushDataHandlerImpl.A03 = AbstractC93734aB.A0c();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0d = msgrQuicksnapReactionNotificationPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1i = obj;
                } catch (Exception e) {
                    c5x7.A1i = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1i != C1Y5.A03;
    }

    public static boolean A0T(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            c1ye.A02("messaging.quicksnap.notify.quicksnapsent.notificationdatahandler.MsgrQuicksnapSentNotificationPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, "com.facebook.messaging.quicksnap.notify.plugins.quicksnapsent.QuicksnapNotifyQuicksnapsentKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7X0.A00 != i || (bool = C7X0.A01) == null) ? C7X0.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        Context context = c5x7.A1m;
                        C24750yX.A0H(fbUserSession, 1, context);
                        MsgrQuicksnapSentNotificationPushDataHandlerImpl msgrQuicksnapSentNotificationPushDataHandlerImpl = new MsgrQuicksnapSentNotificationPushDataHandlerImpl();
                        msgrQuicksnapSentNotificationPushDataHandlerImpl.A01 = fbUserSession;
                        msgrQuicksnapSentNotificationPushDataHandlerImpl.A00 = context;
                        msgrQuicksnapSentNotificationPushDataHandlerImpl.A02 = AbstractC93764aE.A0F();
                        msgrQuicksnapSentNotificationPushDataHandlerImpl.A03 = AbstractC93734aB.A0c();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0e = msgrQuicksnapSentNotificationPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1j = obj;
                } catch (Exception e) {
                    c5x7.A1j = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1j != C1Y5.A03;
    }

    public static boolean A0U(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            String strA00 = AbstractC165597oP.A00(91);
            c1ye.A02("messaging.rtc.missedcall.pushdatahandler.MissedCallNotificationPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, strA00);
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7X3.A00 != i || (bool = C7X3.A01) == null) ? C7X3.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c5x7.A1m;
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MissedCallNotificationPushDataHandlerImpl missedCallNotificationPushDataHandlerImpl = new MissedCallNotificationPushDataHandlerImpl();
                        missedCallNotificationPushDataHandlerImpl.A00 = context;
                        missedCallNotificationPushDataHandlerImpl.A01 = fbUserSession;
                        C17980lP c17980lP = C17980lP.A00;
                        C24750yX.A0C(c17980lP);
                        missedCallNotificationPushDataHandlerImpl.A02 = c17980lP;
                        missedCallNotificationPushDataHandlerImpl.A04 = AbstractC93764aE.A0F();
                        missedCallNotificationPushDataHandlerImpl.A03 = AbstractC93754aD.A0Q(66317);
                        missedCallNotificationPushDataHandlerImpl.A05 = C273518x.A00(68228);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c5x7.A0i = missedCallNotificationPushDataHandlerImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5x7.A1k = obj;
                } catch (Exception e) {
                    c5x7.A1k = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1k != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0081 A[Catch: Exception -> 0x0086, all -> 0x008c, TryCatch #0 {Exception -> 0x0086, blocks: (B:5:0x0017, B:7:0x001d, B:15:0x0037, B:17:0x0058, B:19:0x007c, B:21:0x0083, B:20:0x0081, B:8:0x0022, B:10:0x0028, B:12:0x002c, B:13:0x0031), top: B:33:0x0017, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0V(C5x7 c5x7) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c5x7.A1l == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5x7.A1p;
            String strA00 = AbstractC165597oP.A00(37);
            c1ye.A02("presence.note.notesnotif.pushdatahandler.NotesNotificationPushDataHandlerImpl");
            try {
                try {
                    Boolean boolA00 = A00(c5x7, strA00);
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C7X9.A00 != i || (bool = C7X9.A01) == null) ? C7X9.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c5x7.A1n;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(147846);
                        C272118f.A01(68119);
                        if (C18N.A1X(C1CO.A03(), 72341207908424322L)) {
                            NotesNotificationPushDataHandlerImpl notesNotificationPushDataHandlerImpl = new NotesNotificationPushDataHandlerImpl();
                            notesNotificationPushDataHandlerImpl.A00 = fbUserSession;
                            notesNotificationPushDataHandlerImpl.A03 = (C126235wo) C272118f.A01(98390);
                            notesNotificationPushDataHandlerImpl.A02 = C273518x.A00(81927);
                            notesNotificationPushDataHandlerImpl.A01 = AbstractC93764aE.A0F();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c5x7.A0n = notesNotificationPushDataHandlerImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c5x7.A1l = obj;
                    }
                } catch (Exception e) {
                    c5x7.A1l = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c5x7.A1l != C1Y5.A03;
    }
}
