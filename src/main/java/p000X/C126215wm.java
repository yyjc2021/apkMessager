package p000X;

import android.app.ForegroundServiceStartNotAllowedException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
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
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.analytics.ttrc.surface.notification.event.OnNotification;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingDefaultNotification;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChannelCreationNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatJoinRequestAddedNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatMentionsAndRepliesNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityDirectInviteNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityInviteLinkJoinNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityLevelDirectInviteNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityTrendingNotification;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.notify.defaulthandler.pushdatahandler.CommunityMessagingDefaultNotificationPushDataHandlerImpl;
import com.facebook.messaging.contacts.plugins.statuschange.pushdatahandler.MessengerStatusChangePushDataHandlerImpl;
import com.facebook.messaging.encryptedbackups.networkverification.notification.plugins.processor.EbNetworkVerificationRestoreNotificationProcessor;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.notification.plugins.processor.EbOneTimeCodeNotificationProcessor;
import com.facebook.messaging.encryptedbackups.pinreset.notification.plugins.processor.EbPinResetNotificationProcessor;
import com.facebook.messaging.encryptedbackups.web2mobile.notification.plugins.reset.processor.Web2MobileResetNotificationProcessor;
import com.facebook.messaging.events.plugins.reminder.pushdatahandler.EventReminderPushDataHandlerImpl;
import com.facebook.messaging.groups.plugins.joinrequest.pushdatahandler.JoinRequestPushDataHandlerImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.pushdatahandler.PageMessageAggregatedReminderPushDataHandlerImpl;
import com.facebook.messaging.notify.LoggedOutMessageNotification;
import com.facebook.messaging.notify.SimpleMessageNotification;
import com.facebook.messaging.notify.minos.plugins.pushdatahandler.MessengerMinosPushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.chatencouragement.pushdatahandler.ChatEncouragementPushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.internalnotif.pushdatahandler.InternalNotificationPushDataHandlerImpl;
import com.facebook.messaging.notify.plugins.notifications.unwatchedreplyreminder.pushhandler.UnwatchedReplyReminderNotificationPushDataHandlerImpl;
import com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.pushdatahandler.ReadReplyReminderPushDataHandlerImpl;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.pushdatahandler.ReplyReminderDigestPushDataHandlerImpl;
import com.facebook.messaging.notify.survey.model.MessagingNotificationSurveyData;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.onetrace.OneTraceInfo;
import com.facebook.messaging.pagereply.plugins.profileplusmessage.pushdatahandler.ProfilePlusMessagePushDataHandlerImpl;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.reactions.plugins.reactions.pushdatahandler.MessageReactionPushDataHandlerImpl;
import com.facebook.messaging.rtc.bic.plugins.bicconsentrequest.pushdatahandler.BicConsentRequestPushDataHandlerImpl;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate.pushdatahandler.GroupCallUpdatePushDataHandlerImpl;
import com.facebook.messaging.rtc.plugins.missedcall.pushdatahandler.MissedCallNotificationPushDataHandlerImpl;
import com.facebook.messaging.rtc.plugins.tryareffect.pushdatahandler.TryArEffectPushDataHandlerImpl;
import com.facebook.messaging.rtc.plugins.voip.pushdatahandler.VoipPushDataHandlerImpl;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushdatahandler.pushdatahandler.SecureMessageOverWAPushDataHandlerImpl;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.notify.pushdatahandler.MessageRequestPushDataHandlerImpl;
import com.facebook.messagingconnectivitylogger.mclbase.MessagingConnectivityLogger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.TimeToOnlineExpectationsTrackerJNI;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.constants.PushProperty;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.enums.EnumEntries;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.5wm */
/* loaded from: classes4.dex */
public final class C126215wm implements InterfaceC164297lu, CallerContextable {
    public static boolean A0l = false;
    public static final C50612Kw A0m;
    public static final String __redex_internal_original_name = "OrcaFbPushDataHandler";
    public final Context A00;
    public final C4BJ A01;
    public final FbUserSession A02;
    public final C49Y A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C101054ni A0Z;
    public final C82823sl A0a;
    public final C126235wo A0b;
    public final C97334h4 A0c;
    public final C126255wq A0d;
    public final C56H A0e;
    public final C1ZI A0f;
    public final C5H5 A0g;
    public final Context A0h;
    public final C273418w A0i;
    public final C273418w A0j;
    public final C1ZH A0k;

    static {
        NotificationType[] notificationTypeArr = new NotificationType[235];
        System.arraycopy(new NotificationType[]{NotificationType.A4p, NotificationType.A5e, NotificationType.A6U, NotificationType.A5d, NotificationType.A6O, NotificationType.A5f, NotificationType.A4i, NotificationType.A6P, NotificationType.A6n, NotificationType.A5g, NotificationType.A4f, NotificationType.A4h, NotificationType.A3k, NotificationType.A5L, NotificationType.A5F, NotificationType.A5G, NotificationType.A5O, NotificationType.A5M, NotificationType.A5I, NotificationType.A5H, NotificationType.A5K, NotificationType.A5J, NotificationType.A5N, NotificationType.A3c, NotificationType.A3M, NotificationType.A5m, NotificationType.A5q}, 0, notificationTypeArr, 0, 27);
        System.arraycopy(new NotificationType[]{NotificationType.A63, NotificationType.A5o, NotificationType.A62, NotificationType.A3h, NotificationType.A3g, NotificationType.A3i, NotificationType.A55, NotificationType.A4M, NotificationType.A4O, NotificationType.A4N, NotificationType.A4W, NotificationType.A4V, NotificationType.A4X, NotificationType.A4Y, NotificationType.A4U, NotificationType.A4o, NotificationType.A4d, NotificationType.A3j, NotificationType.A4c, NotificationType.A4R, NotificationType.A1D, NotificationType.A1C, NotificationType.A6C, NotificationType.A4y, NotificationType.A50, NotificationType.A4x, NotificationType.A4z}, 0, notificationTypeArr, 27, 27);
        System.arraycopy(new NotificationType[]{NotificationType.A3X, NotificationType.A4l, NotificationType.A4S, NotificationType.A4T, NotificationType.A51, NotificationType.A52, NotificationType.A59, NotificationType.A3o, NotificationType.A3v, NotificationType.A3u, NotificationType.A46, NotificationType.A45, NotificationType.A4A, NotificationType.A3l, NotificationType.A42, NotificationType.A43, NotificationType.A44, NotificationType.A4F, NotificationType.A3n, NotificationType.A4C, NotificationType.A3w, NotificationType.A3x, NotificationType.A47, NotificationType.A3m, NotificationType.A40, NotificationType.A48, NotificationType.A41}, 0, notificationTypeArr, 54, 27);
        System.arraycopy(new NotificationType[]{NotificationType.A3p, NotificationType.A49, NotificationType.A3y, NotificationType.A4B, NotificationType.A3q, NotificationType.A3t, NotificationType.A3s, NotificationType.A3r, NotificationType.A3z, NotificationType.A1E, NotificationType.A4E, NotificationType.A4H, NotificationType.A4J, NotificationType.A4I, NotificationType.A4K, NotificationType.A4L, NotificationType.A4G, NotificationType.A4e, NotificationType.A4D, NotificationType.A4b, NotificationType.A4a, NotificationType.A65, NotificationType.A4t, NotificationType.A4v, NotificationType.A4w, NotificationType.A56, NotificationType.A64}, 0, notificationTypeArr, 81, 27);
        System.arraycopy(new NotificationType[]{NotificationType.A5Q, NotificationType.A3b, NotificationType.A67, NotificationType.A0o, NotificationType.A0n, NotificationType.A4u, NotificationType.A4s, NotificationType.A4r, NotificationType.A4q, NotificationType.A5B, NotificationType.A5A, NotificationType.A5C, NotificationType.A5D, NotificationType.A5E, NotificationType.A1b, NotificationType.A1c, NotificationType.A1g, NotificationType.A1k, NotificationType.A1l, NotificationType.A1n, NotificationType.A1o, NotificationType.A1p, NotificationType.A1t, NotificationType.A1v, NotificationType.A1w, NotificationType.A1x, NotificationType.A1y}, 0, notificationTypeArr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(new NotificationType[]{NotificationType.A21, NotificationType.A22, NotificationType.A23, NotificationType.A24, NotificationType.A2M, NotificationType.A2N, NotificationType.A20, NotificationType.A1q, NotificationType.A2B, NotificationType.A2I, NotificationType.A2G, NotificationType.A2J, NotificationType.A2L, NotificationType.A2H, NotificationType.A27, NotificationType.A1i, NotificationType.A1d, NotificationType.A2K, NotificationType.A2C, NotificationType.A2D, NotificationType.A2E, NotificationType.A2F, NotificationType.A1r, NotificationType.A2A, NotificationType.A28, NotificationType.A1s, NotificationType.A29}, 0, notificationTypeArr, 135, 27);
        System.arraycopy(new NotificationType[]{NotificationType.A1u, NotificationType.A1m, NotificationType.A1h, NotificationType.A1f, NotificationType.A2s, NotificationType.A2h, NotificationType.A2g, NotificationType.A2R, NotificationType.A2S, NotificationType.A30, NotificationType.A2z, NotificationType.A2T, NotificationType.A2t, NotificationType.A2x, NotificationType.A2w, NotificationType.A2Q, NotificationType.A1Y, NotificationType.A1X, NotificationType.A2W, NotificationType.A2V, NotificationType.A2f, NotificationType.A2i, NotificationType.A2q, NotificationType.A2p, NotificationType.A2O, NotificationType.A2v, NotificationType.A2b}, 0, notificationTypeArr, 162, 27);
        System.arraycopy(new NotificationType[]{NotificationType.A2c, NotificationType.A2a, NotificationType.A1a, NotificationType.A1Z, NotificationType.A2P, NotificationType.A2Z, NotificationType.A2Y, NotificationType.A2X, NotificationType.A6j, NotificationType.A6W, NotificationType.A6X, NotificationType.A6Z, NotificationType.A6a, NotificationType.A6b, NotificationType.A6c, NotificationType.A6f, NotificationType.A6h, NotificationType.A6d, NotificationType.A6e, NotificationType.A6g, NotificationType.A6i, NotificationType.A6k, NotificationType.A6Y, NotificationType.A15, NotificationType.A2U, NotificationType.A2d, NotificationType.A2e}, 0, notificationTypeArr, 189, 27);
        System.arraycopy(new NotificationType[]{NotificationType.A2k, NotificationType.A2o, NotificationType.A2n, NotificationType.A2m, NotificationType.A2j, NotificationType.A2l, NotificationType.A2r, NotificationType.A2u, NotificationType.A4j, NotificationType.A25, NotificationType.A26, NotificationType.A1e, NotificationType.A1j, NotificationType.A1z, NotificationType.A54, NotificationType.A2y, NotificationType.A53, NotificationType.A58, NotificationType.A57}, 0, notificationTypeArr, 216, 19);
        A0m = C50612Kw.A00(notificationTypeArr);
    }

    public C126215wm(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = (C4BJ) C272118f.A01(66262);
        this.A0b = (C126235wo) C272118f.A01(98390);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0d = (C126255wq) AbstractC272018e.A07(contextA00, 98761);
        this.A0e = (C56H) C272118f.A01(99132);
        this.A0S = C273518x.A00(68566);
        this.A0E = C273518x.A00(67118);
        this.A0a = (C82823sl) C272118f.A01(82986);
        this.A0i = C273518x.A00(81927);
        this.A0J = C273518x.A00(67802);
        this.A0g = (C5H5) AbstractC272018e.A05(49260);
        this.A0K = C273518x.A00(101247);
        this.A0X = C273518x.A00(101241);
        this.A0j = C273518x.A00(131141);
        this.A0Z = (C101054ni) C1C7.A02(null, fbUserSession, 49185);
        this.A0G = C273518x.A00(68507);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0h = contextA002;
        this.A03 = (C49Y) C28231Dh.A01(contextA002, 65619);
        this.A0A = C273518x.A00(65663);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A00 = contextA003;
        this.A0N = AbstractC29061Hl.A02(fbUserSession, 98374);
        this.A0P = C273318u.A00(100472);
        this.A0c = (C97334h4) C272118f.A01(98389);
        C1ZH c1zh = (C1ZH) C272118f.A01(16645);
        this.A0k = c1zh;
        this.A0f = c1zh.A00("notification_instance");
        this.A05 = C273518x.A00(49272);
        this.A04 = C273518x.A00(65725);
        this.A0T = C273518x.A00(66068);
        this.A0C = C273518x.A00(65648);
        this.A0Y = C273318u.A00(67523);
        this.A0B = C273518x.A00(66942);
        this.A0W = AbstractC29061Hl.A02(fbUserSession, 98567);
        this.A0H = C273318u.A00(100469);
        this.A06 = C273518x.A00(68931);
        this.A0I = C273518x.A00(100658);
        this.A0D = C273518x.A00(100476);
        this.A0F = C27791Ba.A00(contextA003, 99101);
        this.A0V = C273518x.A00(32976);
        this.A0L = C273318u.A00(132484);
        this.A0M = C273518x.A00(148153);
        this.A0Q = C273518x.A00(68933);
        this.A0U = C273518x.A00(68119);
        this.A09 = C273518x.A00(65824);
        this.A0R = AbstractC29061Hl.A02(fbUserSession, 100467);
        this.A07 = C273518x.A00(16679);
        this.A0O = AbstractC29061Hl.A02(fbUserSession, 49302);
        this.A08 = C273518x.A00(68701);
    }

    private final C02P A00() {
        return (C02P) this.A0j.A00.get();
    }

    private final C110905Ic A01() {
        return (C110905Ic) this.A0i.A00.get();
    }

    private final void A02(C126345wz c126345wz, PushProperty pushProperty, AbstractC38141kx abstractC38141kx, String str) throws Resources.NotFoundException {
        String str2;
        C82823sl c82823sl;
        String str3;
        if (str == null || str.length() == 0) {
            A03(c126345wz, pushProperty, "d1_invalid_playload", abstractC38141kx.toString());
            A01().A09(pushProperty, "d1_invalid_playload");
            A05(pushProperty, "Notification dropped (No user)");
            return;
        }
        if (A00() != C02P.A0Q) {
            C34226GDj c34226GDjA01 = ((GQM) C273418w.A0D(this.A0K)).A01(this.A0g.A00());
            C24750yX.A0C(c34226GDjA01);
            if (c34226GDjA01.A06) {
                c82823sl = this.A0a;
                str3 = "d1_eaten_messenger";
                C82823sl.A07(c82823sl, pushProperty, str3, null);
                c126345wz.A02(str3, null);
                A01().A09(pushProperty, str3);
                return;
            }
            String strA0k = AbstractC93744aC.A0k(this.A00.getResources(), 2132018603);
            LoggedOutMessageNotification loggedOutMessageNotification = new LoggedOutMessageNotification(EnumC83273tb.A1l, pushProperty);
            loggedOutMessageNotification.A01 = strA0k;
            loggedOutMessageNotification.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C126235wo.A00(this.A0b).Bm8(loggedOutMessageNotification);
        }
        String strA00 = this.A0g.A00();
        C24750yX.A0C(strA00);
        FirstPartySsoSessionInfo firstPartySsoSessionInfoA00 = C47915MqQ.A00(this.A00, (C47915MqQ) C273418w.A0D(this.A0X));
        if (firstPartySsoSessionInfoA00 != null && (str2 = firstPartySsoSessionInfoA00.A08) != null && str2.equals(strA00)) {
            c82823sl = this.A0a;
            str3 = "d1_eaten_fb4a";
            C82823sl.A07(c82823sl, pushProperty, str3, null);
            c126345wz.A02(str3, null);
            A01().A09(pushProperty, str3);
            return;
        }
        String strA0k2 = AbstractC93744aC.A0k(this.A00.getResources(), 2132018603);
        LoggedOutMessageNotification loggedOutMessageNotification2 = new LoggedOutMessageNotification(EnumC83273tb.A1l, pushProperty);
        loggedOutMessageNotification2.A01 = strA0k2;
        loggedOutMessageNotification2.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C126235wo.A00(this.A0b).Bm8(loggedOutMessageNotification2);
    }

    private final void A03(C126345wz c126345wz, PushProperty pushProperty, String str, String str2) {
        C82823sl c82823sl = this.A0a;
        FbUserSession fbUserSession = this.A02;
        c82823sl.A0O(pushProperty, str, str2);
        ((C5JV) C273418w.A0D(this.A05)).A07(fbUserSession, pushProperty, __redex_internal_original_name, str);
        c126345wz.A02(str, str2);
    }

    public static void A04(EnumC83273tb enumC83273tb, PushProperty pushProperty, String str) {
        SimpleMessageNotification simpleMessageNotification = new SimpleMessageNotification(enumC83273tb, pushProperty, str);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        ((C45E) C273318u.A05(contextA00, 66317)).BmB(simpleMessageNotification);
    }

    private final void A05(PushProperty pushProperty, String str) {
        String str2 = pushProperty.A0A;
        String str3 = pushProperty.A09;
        String str4 = pushProperty.A0C;
        String str5 = pushProperty.A0D;
        String str6 = pushProperty.A0E;
        String str7 = pushProperty.A0B;
        String str8 = pushProperty.A0F;
        C1ZI c1zi = this.A0f;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(", messageId:");
        sb.append(str2);
        sb.append(", messageTypeId:");
        sb.append(str3);
        sb.append(", mtrid:");
        sb.append(str7);
        sb.append(", notificationId:");
        sb.append(str4);
        sb.append(", type:");
        sb.append(str5);
        sb.append(", pnid:");
        sb.append(str6);
        sb.append(", pushInfraNotifId:");
        sb.append(str8);
        c1zi.Bet("notif_processing", sb.toString());
    }

    @Override // p000X.InterfaceC164297lu
    public boolean BR9(C186418px c186418px, String str) {
        C50612Kw c50612Kw = A0m;
        EnumEntries enumEntries = NotificationType.A01;
        if (c50612Kw.contains(AbstractC126305wv.A00(str))) {
            return true;
        }
        C02P c02pA00 = A00();
        C02P c02p = C02P.A0Q;
        if (c02pA00 == c02p && AbstractC126305wv.A00(str) == NotificationType.A35) {
            C273418w.A0G(this.A0B);
            if (C18N.A1X(C1CO.A03(), 72341048994634188L)) {
                return true;
            }
        }
        if (A00() == c02p && AbstractC126305wv.A00(str) == NotificationType.A4P) {
            return true;
        }
        if (A00() != c02p) {
            return false;
        }
        C273418w.A0G(this.A0P);
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c186418px.A01;
        C24750yX.A0G(abstractC38141kx, 0);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        if (abstractC38141kxA0G != null) {
            return abstractC38141kxA0G.A0d("f_i") || abstractC38141kxA0G.A0d("c_i");
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:2408:0x02d8, code lost:
    
        if (((com.facebook.mobileconfig.factory.MobileConfigUnsafeContext) p000X.GJ2.A00(r3)).AcD(r2, 36311148169071392L) != false) goto L2419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2413:0x031f, code lost:
    
        if (r0 == false) goto L2401;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2426:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:2429:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:2437:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:2438:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:2446:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:2455:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:2475:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:2486:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:2490:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:2496:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:2498:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:3241:0x12a5 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TRY_LEAVE, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3352:0x1574 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3363:0x1621 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3393:0x188d A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3396:0x1895  */
    /* JADX WARN: Removed duplicated region for block: B:3397:0x1896  */
    /* JADX WARN: Removed duplicated region for block: B:3401:0x18a3 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3403:0x18a9  */
    /* JADX WARN: Removed duplicated region for block: B:3408:0x18ba  */
    /* JADX WARN: Removed duplicated region for block: B:3411:0x18ef  */
    /* JADX WARN: Removed duplicated region for block: B:3416:0x1900  */
    /* JADX WARN: Removed duplicated region for block: B:3419:0x190b  */
    /* JADX WARN: Removed duplicated region for block: B:3422:0x1916  */
    /* JADX WARN: Removed duplicated region for block: B:3425:0x1921  */
    /* JADX WARN: Removed duplicated region for block: B:3438:0x1960 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3445:0x1994 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3449:0x19ac A[Catch: Exception -> 0x30f3, all -> 0x30f5, LOOP:3: B:3447:0x19a6->B:3449:0x19ac, LOOP_END, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3451:0x19d1 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TRY_LEAVE, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3454:0x19db  */
    /* JADX WARN: Removed duplicated region for block: B:3538:0x1bb5 A[Catch: Exception -> 0x30c1, all -> 0x30c3, TRY_LEAVE, TryCatch #88 {Exception -> 0x30c1, blocks: (B:2537:0x06b5, B:2584:0x0779, B:2958:0x0d78, B:3059:0x0f37, B:3062:0x0f5f, B:3063:0x0f91, B:3087:0x1008, B:3113:0x1070, B:3139:0x10d8, B:3165:0x1140, B:3174:0x1167, B:3207:0x11f1, B:3460:0x19f0, B:3486:0x1a58, B:3518:0x1ada, B:3520:0x1af6, B:3521:0x1afa, B:3523:0x1b09, B:3525:0x1b54, B:3528:0x1b5c, B:3537:0x1b74, B:3531:0x1b63, B:3538:0x1bb5), top: B:4526:0x06a4, outer: #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:3792:0x232a  */
    /* JADX WARN: Removed duplicated region for block: B:3911:0x25a8 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3914:0x25b9 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3920:0x25ca  */
    /* JADX WARN: Removed duplicated region for block: B:3923:0x25cf  */
    /* JADX WARN: Removed duplicated region for block: B:3924:0x25d0 A[PHI: r8 r37 r39
      0x25d0: PHI (r8v10 java.lang.Long) = (r8v9 java.lang.Long), (r8v13 java.lang.Long) binds: [B:3922:0x25cd, B:3913:0x25b7] A[DONT_GENERATE, DONT_INLINE]
      0x25d0: PHI (r37v5 java.lang.Long) = (r37v4 java.lang.Long), (r37v8 java.lang.Long) binds: [B:3922:0x25cd, B:3913:0x25b7] A[DONT_GENERATE, DONT_INLINE]
      0x25d0: PHI (r39v7 java.lang.String) = (r39v6 java.lang.String), (r39v10 java.lang.String) binds: [B:3922:0x25cd, B:3913:0x25b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:3926:0x25d4 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3929:0x25fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:3933:0x2650 A[Catch: Exception -> 0x30f3, all -> 0x30f5, TRY_LEAVE, TryCatch #9 {Exception -> 0x30f3, blocks: (B:2543:0x06d4, B:2575:0x0754, B:2616:0x07fd, B:2648:0x087f, B:2680:0x0901, B:2712:0x0983, B:2744:0x0a05, B:2776:0x0a87, B:2808:0x0b09, B:2840:0x0b8b, B:2872:0x0c0d, B:2904:0x0c8f, B:2932:0x0d04, B:2990:0x0dfc, B:2992:0x0e11, B:2993:0x0e14, B:2995:0x0e21, B:2997:0x0e2a, B:2999:0x0e33, B:3000:0x0e41, B:3015:0x0e8d, B:3024:0x0eb0, B:3033:0x0ed3, B:3072:0x0fb0, B:3074:0x0fc2, B:3075:0x0fc5, B:3077:0x0fd0, B:3078:0x0fd3, B:3183:0x118c, B:3233:0x1259, B:3235:0x127d, B:3237:0x1282, B:3240:0x1292, B:3241:0x12a5, B:3267:0x1305, B:3276:0x132a, B:3278:0x133b, B:3280:0x135e, B:3281:0x1362, B:3284:0x136a, B:3287:0x137b, B:3289:0x13cb, B:3291:0x13d1, B:3292:0x13d5, B:3293:0x13df, B:3295:0x13e3, B:3296:0x13e7, B:3303:0x1475, B:3306:0x147d, B:3309:0x1485, B:3312:0x148d, B:3315:0x1495, B:3317:0x149b, B:3318:0x14af, B:3319:0x14b2, B:3321:0x14c0, B:3322:0x14c6, B:3324:0x14cc, B:3325:0x14d2, B:3327:0x1525, B:3335:0x1540, B:3337:0x1550, B:3354:0x157a, B:3355:0x157c, B:3356:0x15da, B:3357:0x15dd, B:3359:0x15e1, B:3360:0x15e3, B:3361:0x1610, B:3363:0x1621, B:3387:0x184d, B:3388:0x1856, B:3390:0x1879, B:3391:0x187f, B:3393:0x188d, B:3399:0x1899, B:3401:0x18a3, B:3404:0x18aa, B:3406:0x18b4, B:3409:0x18bb, B:3412:0x18f0, B:3414:0x18fa, B:3417:0x1901, B:3420:0x190c, B:3423:0x1917, B:3426:0x1922, B:3428:0x192c, B:3431:0x1933, B:3433:0x193d, B:3435:0x1943, B:3436:0x195a, B:3438:0x1960, B:3440:0x1968, B:3441:0x196f, B:3442:0x1970, B:3443:0x1990, B:3445:0x1994, B:3446:0x199a, B:3447:0x19a6, B:3449:0x19ac, B:3450:0x19c0, B:3365:0x1631, B:3367:0x164f, B:3369:0x167b, B:3371:0x16ae, B:3373:0x16e3, B:3375:0x1716, B:3376:0x1741, B:3377:0x1772, B:3378:0x17a3, B:3379:0x17ce, B:3380:0x1801, B:3385:0x182c, B:3348:0x1568, B:3349:0x156b, B:3350:0x156e, B:3351:0x1571, B:3352:0x1574, B:3353:0x1577, B:3330:0x1531, B:3333:0x1539, B:3331:0x1534, B:3332:0x1537, B:3301:0x146a, B:3451:0x19d1, B:3588:0x1c96, B:3590:0x1cb9, B:3591:0x1cbc, B:3593:0x1cc8, B:3595:0x1ccd, B:3596:0x1cd0, B:3598:0x1cd8, B:3599:0x1ce0, B:3608:0x1d1d, B:3610:0x1d40, B:3611:0x1d43, B:3613:0x1d4f, B:3615:0x1d54, B:3616:0x1d57, B:3618:0x1d6a, B:3620:0x1d72, B:3621:0x1d93, B:3630:0x1db7, B:3639:0x1dd6, B:3648:0x1dfa, B:3650:0x1e08, B:3651:0x1e0c, B:3653:0x1e2e, B:3655:0x1e58, B:3656:0x1e5c, B:3660:0x1e82, B:3665:0x1e8e, B:3667:0x1e94, B:3668:0x1eaa, B:3670:0x1eb0, B:3671:0x1ecf, B:3673:0x1ed5, B:3674:0x1ef9, B:3675:0x1efd, B:3695:0x1fcc, B:3677:0x1f40, B:3678:0x1f47, B:3680:0x1f5f, B:3683:0x1f67, B:3686:0x1f6f, B:3688:0x1f75, B:3694:0x1f8a, B:3696:0x1fd2, B:3698:0x1fe5, B:3697:0x1fd5, B:3699:0x1ff4, B:3708:0x2014, B:3710:0x2022, B:3711:0x2025, B:3713:0x2029, B:3714:0x202c, B:3723:0x2093, B:3726:0x20b6, B:3728:0x20bc, B:3729:0x20c3, B:3730:0x20c7, B:3732:0x20d4, B:3733:0x20df, B:3735:0x20f9, B:3737:0x2101, B:3738:0x2130, B:3740:0x2142, B:3742:0x2150, B:3743:0x2160, B:3745:0x216e, B:3746:0x2172, B:3748:0x2180, B:3749:0x2186, B:3751:0x2194, B:3752:0x219a, B:3754:0x21a8, B:3755:0x21ae, B:3757:0x21bc, B:3758:0x21c2, B:3760:0x21c6, B:3761:0x21d2, B:3776:0x2228, B:3778:0x2246, B:3779:0x2294, B:3781:0x22a1, B:3783:0x22ad, B:3784:0x22b4, B:3789:0x2320, B:3785:0x22ee, B:3786:0x22ff, B:3788:0x230c, B:3798:0x2340, B:3807:0x2360, B:3816:0x2380, B:3825:0x239f, B:3834:0x23c2, B:3836:0x23dc, B:3837:0x23e0, B:3839:0x23ee, B:3840:0x23f7, B:3842:0x240d, B:3843:0x2411, B:3845:0x2437, B:3847:0x243d, B:3848:0x2441, B:3849:0x2445, B:3857:0x2468, B:3858:0x246a, B:3856:0x2465, B:3867:0x24b8, B:3869:0x24d2, B:3870:0x24d5, B:3872:0x24e1, B:3873:0x24e4, B:3875:0x24ef, B:3876:0x24f2, B:3878:0x24fa, B:3879:0x2502, B:3881:0x2521, B:3882:0x2527, B:3892:0x254c, B:3901:0x2570, B:3903:0x2581, B:3905:0x258a, B:3906:0x258e, B:3908:0x2597, B:3909:0x259f, B:3911:0x25a8, B:3912:0x25b0, B:3914:0x25b9, B:3926:0x25d4, B:3927:0x25de, B:3932:0x2600, B:3933:0x2650, B:3942:0x2684, B:3951:0x26a6, B:2531:0x0680), top: B:4502:0x0629, outer: #60 }] */
    /* JADX WARN: Removed duplicated region for block: B:3936:0x2670  */
    /* JADX WARN: Removed duplicated region for block: B:3960:0x26ce  */
    /* JADX WARN: Removed duplicated region for block: B:3961:0x26d0  */
    /* JADX WARN: Removed duplicated region for block: B:4013:0x27f2  */
    /* JADX WARN: Removed duplicated region for block: B:4018:0x283d  */
    /* JADX WARN: Removed duplicated region for block: B:4038:0x2911  */
    /* JADX WARN: Removed duplicated region for block: B:4043:0x293a  */
    /* JADX WARN: Removed duplicated region for block: B:4045:0x294b  */
    /* JADX WARN: Removed duplicated region for block: B:4057:0x29d4  */
    /* JADX WARN: Removed duplicated region for block: B:4100:0x2b1f A[Catch: all -> 0x310b, TryCatch #74 {, blocks: (B:4077:0x2a49, B:4079:0x2a7c, B:4080:0x2aa3, B:4082:0x2aad, B:4083:0x2abd, B:4085:0x2ac3, B:4087:0x2ac7, B:4089:0x2acf, B:4092:0x2ad8, B:4091:0x2ad3, B:4095:0x2ae4, B:4097:0x2af2, B:4099:0x2b09, B:4100:0x2b1f, B:4102:0x2b49, B:4103:0x2b5b, B:4107:0x2b93, B:4120:0x2bbe, B:4109:0x2b9e, B:4111:0x2ba4, B:4113:0x2ba8, B:4121:0x2bc4, B:4116:0x2bb4, B:4118:0x2bb8, B:4104:0x2b6d), top: B:4574:0x2a49 }] */
    /* JADX WARN: Removed duplicated region for block: B:4129:0x2be2  */
    /* JADX WARN: Removed duplicated region for block: B:4132:0x2bf5  */
    /* JADX WARN: Removed duplicated region for block: B:4141:0x2c20  */
    /* JADX WARN: Removed duplicated region for block: B:4154:0x2c68  */
    /* JADX WARN: Removed duplicated region for block: B:4190:0x2d34  */
    @Override // p000X.InterfaceC164297lu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CHr(Context context, C186418px c186418px, PushProperty pushProperty, PushInfraMetaData pushInfraMetaData) throws Resources.NotFoundException {
        boolean z;
        String strA00;
        boolean zAreEqual;
        boolean zA03;
        boolean z2;
        Number number;
        NewMessageNotification newMessageNotificationA00;
        OneTraceInfo oneTraceInfoA00;
        String str;
        Message messageA08;
        String strA0T;
        boolean z3;
        HashMap mapA00;
        String strA17;
        boolean z4;
        String strA0b;
        C1YE c1ye;
        long j;
        Throwable th;
        int i;
        boolean z5;
        boolean z6;
        EnumC126405xC enumC126405xCA00;
        long j2;
        String strA0L;
        Long lValueOf;
        Long lValueOf2;
        ThreadKey threadKeyA0J;
        AbstractC38141kx abstractC38141kxA0G;
        ThreadKey threadKeyA0G;
        boolean z7;
        MailboxFutureImpl mailboxFutureImplA04;
        Executor executorA0E;
        MailboxCallback c35659Gxi;
        long j3;
        boolean zA0F;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j4;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj2;
        boolean zA00;
        Boolean bool3;
        Object obj3;
        ThreadKey threadKeyA05;
        Integer num;
        String strA002;
        C2A9 c2a9;
        CommunityMessagingNotification messengerCommunityChatNotification;
        AbstractC38141kx abstractC38141kxA0G2;
        LinkedHashMap linkedHashMapA10;
        String string;
        String str2;
        Long l;
        Long l2;
        String str3;
        Long l3;
        String str4;
        String str5;
        String str6;
        Integer num2;
        Map map;
        Map mapA10;
        Iterator itA10;
        String string2;
        boolean zA002;
        Boolean bool4;
        Object obj4;
        boolean zA003;
        Boolean bool5;
        Object obj5;
        boolean zBooleanValue3;
        Object obj6;
        boolean zA004;
        Boolean bool6;
        Object obj7;
        boolean zA005;
        Boolean bool7;
        Object obj8;
        boolean zA006;
        Boolean bool8;
        Object obj9;
        boolean zA007;
        Boolean bool9;
        Object obj10;
        boolean zBooleanValue4;
        Boolean bool10;
        Object obj11;
        String strA0q;
        boolean zA008;
        Boolean bool11;
        Object obj12;
        boolean zA009;
        Boolean bool12;
        Object obj13;
        boolean zBooleanValue5;
        Boolean bool13;
        Object obj14;
        boolean zBooleanValue6;
        Boolean bool14;
        Object obj15;
        boolean zBooleanValue7;
        Boolean bool15;
        Object obj16;
        boolean zBooleanValue8;
        Boolean bool16;
        Object obj17;
        boolean zBooleanValue9;
        Boolean bool17;
        Object obj18;
        boolean zBooleanValue10;
        Boolean bool18;
        Object obj19;
        boolean zBooleanValue11;
        Boolean bool19;
        Object obj20;
        boolean zBooleanValue12;
        Boolean bool20;
        Object obj21;
        boolean zBooleanValue13;
        Boolean bool21;
        Object obj22;
        boolean zBooleanValue14;
        Boolean bool22;
        Object obj23;
        boolean zBooleanValue15;
        Boolean bool23;
        Object obj24;
        C4A5 c4a5A03;
        long j5;
        String str7;
        String str8;
        String string3;
        String string4;
        C0M4 c0m4 = this.A0Q.A00;
        c0m4.get();
        Context context2 = this.A00;
        HashMap mapA002 = C126315ww.A00(context2);
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c186418px.A01;
        C0M4 c0m42 = this.A0P.A00;
        c0m42.get();
        C24750yX.A0G(abstractC38141kx, 0);
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("params");
        String str9 = pushProperty.A0F;
        String str10 = pushProperty.A0C;
        if (abstractC38141kxA0G3 != null) {
            C0FA.A0J(abstractC38141kxA0G3.A0G("lc"), null);
            C110905Ic c110905IcA01 = A01();
            boolean zA0I = ((C1GO) this.A04.A00.get()).A0I();
            EnumC110885Ia enumC110885Ia = pushProperty.A04;
            if ((enumC110885Ia != EnumC110885Ia.A04 && enumC110885Ia != EnumC110885Ia.A06) || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322130400594517L)) {
                boolean zA06 = C110905Ic.A06(c110905IcA01, pushProperty, "received");
                C94424bR c94424bR = (C94424bR) C273418w.A0D(c110905IcA01.A03);
                String str11 = pushProperty.A0A;
                Integer num3 = C0RG.A00;
                if (zA06) {
                    String str12 = pushProperty.A09;
                    String str13 = pushProperty.A0I;
                    String str14 = pushProperty.A0B;
                    c94424bR.A04(num3, "open_message", "trace_debug", str11, null, str10, str12, str13, str9, AbstractC10760Rg.A0Z("is_enabled = 1, mi_trace_id = ", str14));
                    UserFlowConfig.UserFlowConfigBuilder userFlowConfigBuilder = new UserFlowConfig.UserFlowConfigBuilder("notification_open_messages", false);
                    userFlowConfigBuilder.mTtlMs = LocationComponentOptions.STALE_STATE_DELAY_MS;
                    long jA00 = C110905Ic.A00(c110905IcA01, pushProperty.A00);
                    boolean zIsOngoingFlow = C110905Ic.A01(c110905IcA01).isOngoingFlow(jA00);
                    C110905Ic.A01(c110905IcA01).flowStartIfNotOngoing(jA00, userFlowConfigBuilder.build());
                    UserFlowLogger userFlowLoggerA01 = C110905Ic.A01(c110905IcA01);
                    BT1 bt1 = C110905Ic.A08;
                    userFlowLoggerA01.flowMarkPoint(jA00, bt1.A01);
                    if (str11 != null) {
                        C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, "mid", str11);
                    }
                    String str15 = pushProperty.A0D;
                    if (str15 != null) {
                        C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, "push_notif_type", str15);
                    }
                    C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, "push_source", enumC110885Ia.toString());
                    C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, "is_background", zA0I);
                    C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, "is_bg_account", false);
                    if (str10 != null) {
                        C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, "notification_id", str10);
                    }
                    Integer num4 = pushProperty.A06;
                    if (num4 != null) {
                        C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, "priority_diff", num4.intValue());
                    }
                    if (str9 != null) {
                        C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, "push_infra_notif_id", str9, str11);
                    }
                    C110905Ic.A01(c110905IcA01).flowAnnotateWithCrucialData(jA00, zIsOngoingFlow ? "mtrid_1" : "mtrid", String.valueOf(str14));
                    C110905Ic.A01(c110905IcA01).flowAnnotateWithCrucialData(jA00, "start_time_ms", String.valueOf(C273418w.A00(c110905IcA01.A02)));
                    C110905Ic.A01(c110905IcA01).flowAnnotateWithCrucialData(jA00, "c", bt1.A00);
                    Iterator itA102 = AnonymousClass001.A10(mapA002);
                    while (itA102.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA102);
                        C110905Ic.A01(c110905IcA01).flowAnnotate(jA00, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                    }
                } else {
                    c94424bR.A04(num3, "open_message", "trace_debug", str11, null, str10, pushProperty.A09, pushProperty.A0I, str9, AbstractC10760Rg.A0Z("is_enabled = 0, mi_trace_id = ", pushProperty.A0B));
                }
            } else if (C110905Ic.A06(c110905IcA01, pushProperty, "add_annotations")) {
                long jA002 = C110905Ic.A00(c110905IcA01, pushProperty.A00);
                if (C110905Ic.A01(c110905IcA01).isOngoingFlow(jA002)) {
                    C110905Ic.A03(c110905IcA01, pushProperty, jA002);
                    C110905Ic.A01(c110905IcA01).flowAnnotate(jA002, "is_background", zA0I);
                    C110905Ic.A01(c110905IcA01).flowAnnotate(jA002, "is_bg_account", false);
                    for (Map.Entry entry : mapA002.entrySet()) {
                        C110905Ic.A01(c110905IcA01).flowAnnotate(jA002, (String) entry.getKey(), (String) entry.getValue());
                    }
                } else {
                    C110905Ic.A05(c110905IcA01, pushProperty, "add_orca_handler_annotations");
                }
            }
        }
        this.A08.A00.get();
        final FbUserSession fbUserSession = this.A02;
        ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343346802206584L);
        NotificationType notificationType = NotificationType.A6C;
        final String str16 = pushProperty.A0D;
        if (notificationType.A00(str16)) {
            String string5 = "";
            if (abstractC38141kx.A0G("params") != null) {
                AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kx.A0G("params");
                if (abstractC38141kxA0G4.A0G("usecase") != null) {
                    string3 = abstractC38141kxA0G4.A0G("usecase").toString();
                    C24750yX.A0C(string3);
                } else {
                    string3 = "";
                }
                if (abstractC38141kxA0G4.A0G("envelope_class") != null) {
                    string4 = abstractC38141kxA0G4.A0G("envelope_class").toString();
                    C24750yX.A0C(string4);
                } else {
                    string4 = "";
                }
                if (abstractC38141kxA0G4.A0G("envelope_type") != null) {
                    string5 = abstractC38141kxA0G4.A0G("envelope_type").toString();
                    C24750yX.A0C(string5);
                }
            } else {
                string3 = "";
                string4 = "";
            }
            AbstractC872243y.A00().Cf4(pushProperty.A06, Long.valueOf(pushProperty.A03 * 1000), Long.valueOf(pushProperty.A02), str10 == null ? "null_wa_push_id" : str10, pushProperty.A0E, str9, string3, string4, string5);
            int iOrdinal = pushProperty.A04.ordinal();
            Integer num5 = (iOrdinal == 6 || iOrdinal == 8) ? C0RG.A01 : iOrdinal != 2 ? C0RG.A00 : C0RG.A0C;
            AbstractC31411Sq.A00().D74(num5, C0RG.A00, str9, str10);
            ((C119585kO) this.A0O.A00.get()).A00 = num5;
        }
        String str17 = C08600Gd.A00.A0B;
        boolean z8 = false;
        if (str17 != null && (str17.equals("com.google.android.c2dm.intent.RECEIVE") || str17.equals("com.facebook.rti.fbns.intent.RECEIVE"))) {
            z8 = true;
        }
        if (!A0l && z8) {
            A0l = true;
            if (!notificationType.A00(str16)) {
                str10 = null;
            }
            TimeToOnlineExpectationsTrackerJNI.addColdStartNotifAnnotations(str10, str9, null, null);
        }
        C110905Ic c110905IcA012 = A01();
        int i2 = pushProperty.A00;
        c110905IcA012.A07(i2, "handler_received");
        C02P c02pA00 = A00();
        C02P c02p = C02P.A0Q;
        if (c02pA00 == c02p && str16 != null && ((NotificationType.A5e.A00(str16) || NotificationType.A4p.A00(str16) || NotificationType.A3o.A00(str16)) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342423385875219L))) {
            C57322hW.A00(context2, fbUserSession).A02(new HashMap());
        }
        C126345wz c126345wzA02 = ((C126335wy) this.A0H.A00.get()).A02(pushProperty);
        C0M4 c0m43 = this.A0D.A00;
        ((C5RE) c0m43.get()).A01(pushProperty, "onNotification", null);
        A05(pushProperty, "Receive decrypted push");
        if (A00() != C02P.A0X) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            C02P c02pA002 = A00();
            C02P c02p2 = C02P.A0D;
            if (c02pA002 != c02p2) {
                c0m42.get();
                String strA003 = C126325wx.A00(abstractC38141kx);
                C4BJ c4bj = this.A01;
                boolean zBYw = c4bj.BYw();
                if (!NotificationType.A3h.A00(str16) || NotificationType.A3g.A00(str16)) {
                    z = true;
                    A01().A07(i2, "pre_reg_push_check");
                    if (c02p != A00() && NotificationType.A62.A00(str16) && !zBYw) {
                        if (strA003 != null) {
                            C126235wo.A00(this.A0b).Bmd(new SimpleMessageNotification(EnumC83273tb.A3a, pushProperty, strA003));
                            return;
                        }
                        return;
                    }
                    C5H5 c5h5 = this.A0g;
                    strA00 = c5h5.A00();
                    C24750yX.A0C(strA00);
                    A01().A07(i2, "push_receiver_check");
                    if (strA00.length() == 0) {
                        A03(c126345wzA02, pushProperty, "d1_no_user", null);
                        str7 = "Notification dropped (No user)";
                    } else {
                        String strA0J = C0FA.A0J(abstractC38141kx.A0G("target_uid"), null);
                        if (abstractC38141kxA0G3 != null) {
                            c0m42.get();
                            zAreEqual = C24750yX.areEqual(C0FA.A0J(abstractC38141kxA0G3.A0G("tvt"), null), EnumC126355x0.A03.value);
                            zA03 = ((C126325wx) c0m42.get()).A03(fbUserSession, abstractC38141kxA0G3, strA0J);
                            if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36318419548649316L)) {
                                C126365x1 c126365x1 = (C126365x1) this.A06.A00.get();
                                c0m42.get();
                                if (abstractC38141kxA0G3.A0e("android_survey_enabled")) {
                                    boolean z9 = AbstractC93744aC.A1T(abstractC38141kxA0G3, "android_survey_enabled", false);
                                    C0M4 c0m44 = c126365x1.A01.A00;
                                    c0m44.get();
                                    String strA0J2 = C0FA.A0J(abstractC38141kxA0G3.A0G("n"), null);
                                    c0m44.get();
                                    String strA0J3 = C0FA.A0J(abstractC38141kxA0G3.A0G("uid"), null);
                                    c0m44.get();
                                    String strA0J4 = C0FA.A0J(abstractC38141kxA0G3.A0G("u"), null);
                                    c0m44.get();
                                    String strA0J5 = C0FA.A0J(abstractC38141kxA0G3.A0G("PushNotifID"), null);
                                    if (strA0J2 != null && strA0J3 != null && strA0J4 != null && strA0J5 != null) {
                                        if (z9) {
                                            boolean z10 = C1CO.A0C(36318419548649316L);
                                            c126365x1.A00 = z10;
                                        }
                                    }
                                    C126375x2 c126375x2 = (C126375x2) this.A0I.A00.get();
                                    C5Yc c5YcA00 = C126255wq.A00(abstractC38141kxA0G3);
                                    String strA0b2 = str16;
                                    C0M4 c0m45 = c126375x2.A00.A00;
                                    c0m45.get();
                                    String strA0J6 = C0FA.A0J(abstractC38141kxA0G3.A0G("survey_id"), null);
                                    if (NotificationType.A5e.A00(str16) && C5Yc.NONE != c5YcA00) {
                                        strA0b2 = AbstractC10760Rg.A0b(str16, C24750yX.A04(c5YcA00.name()), '_');
                                    }
                                    c0m45.get();
                                    String strA0J7 = C0FA.A0J(abstractC38141kxA0G3.A0G("PushNotifID"), null);
                                    if (strA0J6 != null && strA0J7 != null) {
                                        c126375x2.A02.put(strA0J7, new MessagingNotificationSurveyData(strA0J6, strA0J7, strA0b2));
                                    }
                                }
                            }
                        } else {
                            zAreEqual = false;
                            zA03 = false;
                        }
                        ViewerContext viewerContextB4H = ((AnonymousClass497) this.A0C.A00.get()).B4H();
                        String str18 = viewerContextB4H != null ? viewerContextB4H.mUserId : null;
                        if (((C2AO) this.A0T.A00.get()).A09() && ((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                            z2 = true;
                            if (!C24750yX.areEqual(str18, strA0J)) {
                            }
                            boolean zAreEqual2 = C24750yX.areEqual(strA0J, strA00);
                            A01().A07(i2, "bg_account_check");
                            if (z) {
                                A01().A07(i2, "logged_in_user_check");
                                boolean z11 = pushProperty.A0J;
                                if (zBYw) {
                                    A01().A07(i2, "logged_out_push_check");
                                    if (zBYw) {
                                    }
                                    A01().A07(i2, "logging_out_check");
                                    if (!c4bj.BZ1()) {
                                    }
                                }
                            }
                        } else {
                            z2 = false;
                            boolean zAreEqual22 = C24750yX.areEqual(strA0J, strA00);
                            A01().A07(i2, "bg_account_check");
                            if (!z || zAreEqual22 || zA03 || (z2 && !notificationType.A00(str16))) {
                                A01().A07(i2, "logged_in_user_check");
                                boolean z112 = pushProperty.A0J;
                                if (!zBYw || z112) {
                                    A01().A07(i2, "logged_out_push_check");
                                    if (zBYw || !z112) {
                                        A01().A07(i2, "logging_out_check");
                                        if (!c4bj.BZ1()) {
                                            A05(pushProperty, "Notification dropped (User is logged out)");
                                            A03(c126345wzA02, pushProperty, "user_is_logging_out", null);
                                            return;
                                        }
                                        c126345wzA02.A00("process_notification");
                                        if (str16 != null) {
                                            C1ON.A00().Cjl(new OnNotification(str16));
                                        }
                                        ImmutableMap immutableMap = C5x4.A01;
                                        if (str16 == null) {
                                            number = null;
                                        } else {
                                            ImmutableMap immutableMap2 = C5x4.A00;
                                            String upperCase = str16.toUpperCase(Locale.ROOT);
                                            C24750yX.A0C(upperCase);
                                            number = (Number) immutableMap2.get(upperCase);
                                        }
                                        Integer num6 = null;
                                        if (number != null) {
                                            int iIntValue = number.intValue();
                                            if (iIntValue == 10000) {
                                                C273418w.A0G(this.A0U);
                                                c4a5A03 = C1CO.A03();
                                                j5 = 72341207908358785L;
                                            } else if (iIntValue == 24745) {
                                                this.A0U.A00.get();
                                                c4a5A03 = C1CO.A03();
                                                j5 = 72341207908489859L;
                                            }
                                            if (!((MobileConfigUnsafeContext) c4a5A03).Ac4(j5)) {
                                                number = null;
                                            }
                                        } else {
                                            if (abstractC38141kxA0G3 != null && (abstractC38141kxA0G3.A0d("f_i") || abstractC38141kxA0G3.A0d("c_i"))) {
                                                num6 = 10096;
                                            }
                                            number = num6;
                                        }
                                        if (number != null) {
                                            C5x6 c5x6 = (C5x6) C1Y5.A00("com_facebook_messaging_notify_plugins_interfaces_pushdatahandler_NotificationPushDataHandlerInterfaceSpec", "All", new Object[]{context, fbUserSession, this.A0f, pushInfraMetaData});
                                            int iIntValue2 = number.intValue();
                                            C5x7 c5x7 = c5x6.A00;
                                            AtomicInteger atomicInteger = C1Y5.A04;
                                            atomicInteger.getAndIncrement();
                                            c1ye = c5x7.A1p;
                                            c1ye.A05("messaging.notify.pushdatahandler.NotificationPushDataHandlerInterfaceSpec", "generateNotification");
                                            try {
                                                try {
                                                    try {
                                                        if (iIntValue2 == 10194) {
                                                            if (C5x7.A0M(c5x7)) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A04("messaging.notify.notifications.zeropush.pushdatahandler.ZeroPushDataHandlerImpl", "generateNotification");
                                                                ((C1ZH) C272118f.A01(16645)).A00("notification_instance").Bes(AbstractC10760Rg.A0x("Wakeup: notifId = ", str10, "; msgId = ", pushProperty.A0A));
                                                                enumC126405xCA00 = EnumC126405xC.A06;
                                                                j2 = c1ye.A00;
                                                                if (Systrace.A0F(j2)) {
                                                                    C0CT.A00(j2, 820237276);
                                                                }
                                                                C110905Ic c110905IcA013 = A01();
                                                                StringBuilder sb = new StringBuilder();
                                                                sb.append("generate_notif_result:");
                                                                sb.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                c110905IcA013.A07(i2, sb.toString());
                                                                if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                    A01().A09(pushProperty, "push_handler_suppression");
                                                                } else if (enumC126405xCA00 == null) {
                                                                    this.A0U.A00.get();
                                                                    boolean z12 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341207908686468L);
                                                                    if (number == null || z12) {
                                                                        if (NotificationType.A4p.A00(str16) || NotificationType.A65.A00(str16) || NotificationType.A5e.A00(str16) || NotificationType.A6U.A00(str16) || NotificationType.A1E.A00(str16)) {
                                                                            if (z112) {
                                                                                A02(c126345wzA02, pushProperty, abstractC38141kx, strA003);
                                                                            } else {
                                                                                String strA0J8 = C0FA.A0J(abstractC38141kx.A0G("title"), null);
                                                                                String str19 = zA03 ? strA0J : null;
                                                                                if (NotificationType.A5e.A00(str16) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287066196961L)) {
                                                                                    ((MessagingConnectionBlackoutLogger) C273418w.A0D(this.A0E)).A09();
                                                                                }
                                                                                if (abstractC38141kxA0G3 != null) {
                                                                                    MessengerAccountType messengerAccountType = (strA0J == null || !zAreEqual) ? MessengerAccountType.A03 : MessengerAccountType.A08;
                                                                                    synchronized (this) {
                                                                                        String str20 = pushProperty.A0A;
                                                                                        ((C5RE) c0m43.get()).A01(pushProperty, "processNewMessage", null);
                                                                                        A05(pushProperty, "Process new message notification");
                                                                                        C126255wq c126255wq = this.A0d;
                                                                                        ImmutableMap immutableMap3 = C126255wq.A0A;
                                                                                        Message messageA04 = c126255wq.A04(fbUserSession, C7UP.A00(pushProperty), abstractC38141kxA0G3, strA003, strA0J8, str19, zA03, NotificationType.A1E.A00(str16));
                                                                                        if (messageA04 == null) {
                                                                                            A03(c126345wzA02, pushProperty, "d1_invalid_playload", abstractC38141kxA0G3.toString());
                                                                                            A01().A09(pushProperty, "d1_invalid_playload");
                                                                                            this.A0f.Bet("notif_processing", AbstractC10760Rg.A0x("Notification dropped (Invalid payload), messageId:", str20, ", notificationId:", str10));
                                                                                        } else {
                                                                                            ServerMessageAlertFlags serverMessageAlertFlagsA02 = C126255wq.A02(abstractC38141kxA0G3);
                                                                                            if (C2A7.A0b(messageA04)) {
                                                                                                C5QF c5qf = new C5QF(messageA04);
                                                                                                C57152hC c57152hC = InterfaceC77103i2.A00;
                                                                                                C5QF.A00(c5qf, C57152hC.A01);
                                                                                                messageA04 = AbstractC93734aB.A0g(c5qf);
                                                                                            }
                                                                                            if (!AbstractC126385xA.A00() && ((str = messageA04.A1f) == null || (messageA08 = this.A0Z.A08(str)) == null || messageA08.A2C)) {
                                                                                                this.A03.Cus(C79a.A00);
                                                                                            }
                                                                                            if (A00() == c02p || ((C474826x) C273418w.A0D(this.A0G)).A02()) {
                                                                                                this.A0e.A00(fbUserSession, messageA04);
                                                                                                boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA0G3, "fbm_client_dedup", false);
                                                                                                boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kxA0G3, "ctn", false);
                                                                                                boolean zA1T3 = AbstractC93744aC.A1T(abstractC38141kxA0G3, "dma_consent_undecided", false);
                                                                                                C90254Jb c90254Jb = (C90254Jb) C273418w.A0D(this.A0N);
                                                                                                if (str19 != null) {
                                                                                                    newMessageNotificationA00 = c90254Jb.A00(messengerAccountType, messageA04, serverMessageAlertFlagsA02, pushProperty, null, str19, AnonymousClass001.A0w(), zA1T, zA1T2, zA03, zA1T3);
                                                                                                } else {
                                                                                                    HashMap mapA0w = AnonymousClass001.A0w();
                                                                                                    C24750yX.A0G(serverMessageAlertFlagsA02, 2);
                                                                                                    newMessageNotificationA00 = c90254Jb.A00(messengerAccountType, messageA04, serverMessageAlertFlagsA02, pushProperty, null, null, mapA0w, zA1T, zA1T2, zA03, zA1T3);
                                                                                                }
                                                                                                C126235wo c126235wo = this.A0b;
                                                                                                long j6 = 2342158877552093508L;
                                                                                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                                                                                OneTraceInfo oneTraceInfo = null;
                                                                                                if ((mobileConfigUnsafeContext.Ac4(2342158877552093508L) || mobileConfigUnsafeContext.Ac4(2342158877552159045L)) && (oneTraceInfoA00 = AbstractC33241FmH.A00(abstractC38141kxA0G3)) != null) {
                                                                                                    String str21 = oneTraceInfoA00.A01;
                                                                                                    if (str21 == null || str21.length() == 0) {
                                                                                                        String str22 = oneTraceInfoA00.A02;
                                                                                                        if (str22 != null && str22.length() != 0) {
                                                                                                        }
                                                                                                    } else {
                                                                                                        j6 = 2342158877552159045L;
                                                                                                    }
                                                                                                    if (mobileConfigUnsafeContext.Ac4(j6)) {
                                                                                                        oneTraceInfo = oneTraceInfoA00;
                                                                                                    }
                                                                                                }
                                                                                                c126235wo.A02(fbUserSession, newMessageNotificationA00, oneTraceInfo);
                                                                                            } else {
                                                                                                C34226GDj c34226GDjA01 = ((GQM) C273418w.A0D(this.A0K)).A01(c5h5.A00());
                                                                                                C24750yX.A0C(c34226GDjA01);
                                                                                                if (c34226GDjA01.A05) {
                                                                                                    C82823sl.A07(this.A0a, pushProperty, "d1_eaten_messenger", null);
                                                                                                    c126345wzA02.A02("d1_eaten_messenger", null);
                                                                                                    A01().A09(pushProperty, "d1_eaten_messenger");
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else if (notificationType.A00(str16)) {
                                                                            ((C54432bj) this.A0S.A00.get()).A00();
                                                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287066196961L)) {
                                                                                ((MessagingConnectionBlackoutLogger) C273418w.A0D(this.A0E)).A0A();
                                                                            }
                                                                            if (!AbstractC126385xA.A00()) {
                                                                                String str23 = zA03 ? strA0J : null;
                                                                                if (A00() != c02p2) {
                                                                                    ((C1283362l) C273418w.A0D(this.A0R)).A00(abstractC38141kx);
                                                                                    String strA172 = null;
                                                                                    String str24 = pushProperty.A0A;
                                                                                    A05(pushProperty, "Process zero payload");
                                                                                    EnumC110885Ia enumC110885Ia2 = pushProperty.A04;
                                                                                    int iOrdinal2 = enumC110885Ia2.ordinal();
                                                                                    Integer num7 = (iOrdinal2 == 6 || iOrdinal2 == 8) ? C0RG.A01 : iOrdinal2 != 2 ? C0RG.A00 : C0RG.A0C;
                                                                                    AbstractC31411Sq.A00().D74(num7, C0RG.A00, str9, str10);
                                                                                    ((C119585kO) C273418w.A0D(this.A0O)).A00 = num7;
                                                                                    C57322hW c57322hWA00 = C57322hW.A00(context2, fbUserSession);
                                                                                    if (abstractC38141kxA0G3 != null) {
                                                                                        try {
                                                                                            strA0T = C37991kY.A00().A0T(abstractC38141kxA0G3);
                                                                                        } catch (AbstractC79203mA e) {
                                                                                            C18960nH.A0Q(__redex_internal_original_name, e, AbstractC76793hO.A00(684));
                                                                                        }
                                                                                        z3 = true;
                                                                                        if (str23 == null) {
                                                                                            z3 = false;
                                                                                            User userAwz = c4bj.Awz();
                                                                                            str23 = userAwz != null ? userAwz.A17 : null;
                                                                                        }
                                                                                        C4IW c4iw = new C4IW(AbstractC93754aD.A0K(), fbUserSession, (C126315ww) c0m4.get());
                                                                                        String strName = enumC110885Ia2.name();
                                                                                        Integer num8 = pushProperty.A06;
                                                                                        C0M4 c0m46 = this.A04.A00;
                                                                                        mapA00 = C4FI.A00(c4iw, pushInfraMetaData, Boolean.valueOf(((C1GO) c0m46.get()).A0I()), null, num8, strA0T, strName, str23, mapA002);
                                                                                        if (mapA00 == null) {
                                                                                            z4 = Boolean.parseBoolean(AbstractC93734aB.A17(C18M.A00(244), mapA00));
                                                                                            strA172 = AbstractC93734aB.A17("thread_id", mapA00);
                                                                                            strA17 = AbstractC93734aB.A17("atid", mapA00);
                                                                                            if (C18N.A1X(C1CO.A08(), 36316229117094861L)) {
                                                                                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                                                                                sbA0k.append("fake_");
                                                                                                strA0b = AnonymousClass001.A0b(AbstractC066106z.A00(), sbA0k);
                                                                                            } else {
                                                                                                strA0b = null;
                                                                                            }
                                                                                            if (strA17 == null) {
                                                                                                strA17 = strA0b;
                                                                                            }
                                                                                            if (!C18N.A1X(C1CO.A03(), 72342423384957707L)) {
                                                                                                mapA00.put(AbstractC76793hO.A00(238), AbstractC09850Mz.A01(C1CL.A02(fbUserSession)));
                                                                                            }
                                                                                            if (strA17 != null) {
                                                                                                mapA00.put("atid", strA17);
                                                                                            }
                                                                                            String str25 = (String) mapA00.get("wa_push_id");
                                                                                            String str26 = (String) mapA00.get("use_case");
                                                                                            if (strA17 != null) {
                                                                                                ((C4A1) C273418w.A0D(this.A0W)).A01(pushInfraMetaData, Boolean.valueOf(((C1GO) c0m46.get()).A0I()), num8, strA17, strA0b, strName, strA172, str25, str26, mapA002, z4);
                                                                                            }
                                                                                        } else {
                                                                                            strA17 = null;
                                                                                            z4 = false;
                                                                                        }
                                                                                        ((FbNetworkManager) C273418w.A0D(this.A09)).A0E();
                                                                                        if (z3 || str23 == null) {
                                                                                            if (C18N.A1X(C273418w.A09(this.A0Y), 36316229116046278L)) {
                                                                                                A05(pushProperty, "Handle push with work manager");
                                                                                                c57322hWA00.A01(num8, strName, mapA00);
                                                                                            } else {
                                                                                                if (mapA00 != null && !z4) {
                                                                                                    try {
                                                                                                        ((C78743lH) C273418w.A0D(this.A0V)).A00(context2);
                                                                                                        this.A0f.Bet("notif_processing", AbstractC10760Rg.A16(AbstractC76793hO.A00(307), str24, ", notificationId:", str10, AbstractC76793hO.A00(107), strA172, ", atid:", strA17));
                                                                                                        c4iw.A00(C0RG.A0Y, AbstractC93734aB.A17("push_notif_id", mapA00), AbstractC93734aB.A17("wa_push_id", mapA00), null, null);
                                                                                                    } catch (IllegalStateException e2) {
                                                                                                        if (Build.VERSION.SDK_INT < 31 || !(e2 instanceof ForegroundServiceStartNotAllowedException)) {
                                                                                                            throw e2;
                                                                                                        }
                                                                                                        boolean zA1X = C18N.A1X(C1CO.A08(), 36316229116701643L);
                                                                                                        C1T1 c1t1 = (C1T1) C273418w.A0D(this.A0J);
                                                                                                        C1T1.A04(c1t1, new C22430AlU(6, c1t1, zA1X), 1);
                                                                                                        if (zA1X) {
                                                                                                            C18960nH.A0Q(__redex_internal_original_name, e2, AbstractC76793hO.A00(301));
                                                                                                        } else {
                                                                                                            C18960nH.A0Q(__redex_internal_original_name, e2, AbstractC76793hO.A00(MapboxConstants.ANIMATION_DURATION));
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                c57322hWA00.A02(mapA00);
                                                                                            }
                                                                                        } else if (C18N.A1X(C273418w.A09(this.A0M), 36319965738123117L)) {
                                                                                            ((C48263MyF) C273418w.A0D(this.A0L)).A00(context2, str23, mapA00);
                                                                                        } else if (!C18N.A1X(C1CO.A08(), 36316229117225935L)) {
                                                                                            C272118f.A01(100349);
                                                                                            C157387Zv.A00("GENERIC_TINCAN_MESSAGE").CjK(fbUserSession, pushProperty, abstractC38141kx);
                                                                                        }
                                                                                    } else {
                                                                                        strA0T = null;
                                                                                        z3 = true;
                                                                                        if (str23 == null) {
                                                                                        }
                                                                                        C4IW c4iw2 = new C4IW(AbstractC93754aD.A0K(), fbUserSession, (C126315ww) c0m4.get());
                                                                                        String strName2 = enumC110885Ia2.name();
                                                                                        Integer num82 = pushProperty.A06;
                                                                                        C0M4 c0m462 = this.A04.A00;
                                                                                        mapA00 = C4FI.A00(c4iw2, pushInfraMetaData, Boolean.valueOf(((C1GO) c0m462.get()).A0I()), null, num82, strA0T, strName2, str23, mapA002);
                                                                                        if (mapA00 == null) {
                                                                                        }
                                                                                        ((FbNetworkManager) C273418w.A0D(this.A09)).A0E();
                                                                                        if (z3) {
                                                                                            if (C18N.A1X(C273418w.A09(this.A0Y), 36316229116046278L)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else if (abstractC38141kxA0G3 != null && strA003 != null && strA003.length() != 0 && !AbstractC93744aC.A1T(abstractC38141kxA0G3, "is_silent", false)) {
                                                                                C126235wo.A00(this.A0b).BmB(new SimpleMessageNotification(EnumC83273tb.A3U, pushProperty, strA003));
                                                                            }
                                                                        } else {
                                                                            C272118f.A01(100349);
                                                                            C157387Zv.A00(str16).CjK(fbUserSession, pushProperty, abstractC38141kx);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c1ye.A00();
                                                            enumC126405xCA00 = null;
                                                            C110905Ic c110905IcA0132 = A01();
                                                            StringBuilder sb2 = new StringBuilder();
                                                            sb2.append("generate_notif_result:");
                                                            sb2.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                            c110905IcA0132.A07(i2, sb2.toString());
                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                            }
                                                        } else {
                                                            try {
                                                                try {
                                                                    if (iIntValue2 == 10000) {
                                                                        if (C5x7.A0H(c5x7)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.notify.notifications.newmessage.pushdatahandler.NewMessagePushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A0S.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j4 = c1ye.A00;
                                                                            if (Systrace.A0F(j4)) {
                                                                                C0CT.A00(j4, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA01322 = A01();
                                                                            StringBuilder sb22 = new StringBuilder();
                                                                            sb22.append("generate_notif_result:");
                                                                            sb22.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA01322.A07(i2, sb22.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA013222 = A01();
                                                                        StringBuilder sb222 = new StringBuilder();
                                                                        sb222.append("generate_notif_result:");
                                                                        sb222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA013222.A07(i2, sb222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 10152) {
                                                                        if (C5x7.A0V(c5x7)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("presence.note.notesnotif.pushdatahandler.NotesNotificationPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A0n.A00(pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA0132222 = A01();
                                                                            StringBuilder sb2222 = new StringBuilder();
                                                                            sb2222.append("generate_notif_result:");
                                                                            sb2222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA0132222.A07(i2, sb2222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA01322222 = A01();
                                                                        StringBuilder sb22222 = new StringBuilder();
                                                                        sb22222.append("generate_notif_result:");
                                                                        sb22222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA01322222.A07(i2, sb22222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 10098) {
                                                                        if (c5x7.A13 == null) {
                                                                            try {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.notify.notifications.chatencouragement.pushdatahandler.ChatEncouragementPushDataHandlerImpl");
                                                                                try {
                                                                                    Boolean boolA00 = C5x7.A00(c5x7, "com.facebook.messaging.notify.plugins.notifications.chatencouragement.NotifyNotificationsChatencouragementKillSwitch");
                                                                                    if (boolA00 != null) {
                                                                                        zBooleanValue15 = boolA00.booleanValue();
                                                                                    } else {
                                                                                        int i3 = C1Y5.A00;
                                                                                        int i4 = C7OM.A00;
                                                                                        if (i4 != i3 || (bool23 = C7OM.A01) == null) {
                                                                                            if (C7OM.A01 == null || i4 != i3) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.notify.notifications.chatencouragement.NotifyNotificationsChatencouragementKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7OM.A01 = true;
                                                                                                        C7OM.A00 = i3;
                                                                                                    } finally {
                                                                                                    }
                                                                                                } catch (Exception e3) {
                                                                                                    throw e3;
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue15 = C7OM.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue15 = bool23.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue15) {
                                                                                        c5x7.A0Q = new ChatEncouragementPushDataHandlerImpl();
                                                                                        obj24 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj24 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A13 = obj24;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e4) {
                                                                                    c5x7.A13 = C1Y5.A03;
                                                                                    throw e4;
                                                                                }
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A13 != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.notify.notifications.chatencouragement.pushdatahandler.ChatEncouragementPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A0Q.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA013222222 = A01();
                                                                            StringBuilder sb222222 = new StringBuilder();
                                                                            sb222222.append("generate_notif_result:");
                                                                            sb222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA013222222.A07(i2, sb222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA0132222222 = A01();
                                                                        StringBuilder sb2222222 = new StringBuilder();
                                                                        sb2222222.append("generate_notif_result:");
                                                                        sb2222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA0132222222.A07(i2, sb2222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 10003) {
                                                                        if (C5x7.A05(c5x7)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.friending.friendinstall.pushdatahandler.FriendInstallPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A0H.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j4 = c1ye.A00;
                                                                            if (Systrace.A0F(j4)) {
                                                                                C0CT.A00(j4, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA01322222222 = A01();
                                                                            StringBuilder sb22222222 = new StringBuilder();
                                                                            sb22222222.append("generate_notif_result:");
                                                                            sb22222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA01322222222.A07(i2, sb22222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA013222222222 = A01();
                                                                        StringBuilder sb222222222 = new StringBuilder();
                                                                        sb222222222.append("generate_notif_result:");
                                                                        sb222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA013222222222.A07(i2, sb222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 26376) {
                                                                        if (c5x7.A0u == null) {
                                                                            try {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.afs.messengerafssubscriptioncanceleddevicesettings.pushdatahandler.MessengerAFSSubscriptionCanceledDeviceSettingsPushDataHandlerImpl");
                                                                                try {
                                                                                    Boolean boolA002 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafssubscriptioncanceleddevicesettings.AfsMessengerafssubscriptioncanceleddevicesettingsKillSwitch");
                                                                                    if (boolA002 != null) {
                                                                                        zBooleanValue14 = boolA002.booleanValue();
                                                                                    } else {
                                                                                        int i5 = C1Y5.A00;
                                                                                        int i6 = C7NP.A00;
                                                                                        if (i6 != i5 || (bool22 = C7NP.A01) == null) {
                                                                                            if (C7NP.A01 == null || i6 != i5) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafssubscriptioncanceleddevicesettings.AfsMessengerafssubscriptioncanceleddevicesettingsKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NP.A01 = true;
                                                                                                        C7NP.A00 = i5;
                                                                                                    } finally {
                                                                                                    }
                                                                                                } catch (Exception e5) {
                                                                                                    throw e5;
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue14 = C7NP.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue14 = bool22.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue14) {
                                                                                        c5x7.A06 = new C0117x369d6e3c();
                                                                                        obj23 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj23 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0u = obj23;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e6) {
                                                                                    c5x7.A0u = C1Y5.A03;
                                                                                    throw e6;
                                                                                }
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0u != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafssubscriptioncanceleddevicesettings.pushdatahandler.MessengerAFSSubscriptionCanceledDeviceSettingsPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A06.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA0132222222222 = A01();
                                                                            StringBuilder sb2222222222 = new StringBuilder();
                                                                            sb2222222222.append("generate_notif_result:");
                                                                            sb2222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA0132222222222.A07(i2, sb2222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA01322222222222 = A01();
                                                                        StringBuilder sb22222222222 = new StringBuilder();
                                                                        sb22222222222.append("generate_notif_result:");
                                                                        sb22222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA01322222222222.A07(i2, sb22222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 26780) {
                                                                        if (c5x7.A0p == null) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.afs.messengerafslinkingbothsubscribed.pushdatahandler.MessengerAFSLinkingBothSubscribedPushDataHandlerImpl");
                                                                            try {
                                                                                try {
                                                                                    Boolean boolA003 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafslinkingbothsubscribed.AfsMessengerafslinkingbothsubscribedKillSwitch");
                                                                                    if (boolA003 != null) {
                                                                                        zBooleanValue13 = boolA003.booleanValue();
                                                                                    } else {
                                                                                        int i7 = C1Y5.A00;
                                                                                        int i8 = C7NK.A00;
                                                                                        if (i8 != i7 || (bool21 = C7NK.A01) == null) {
                                                                                            if (C7NK.A01 == null || i8 != i7) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafslinkingbothsubscribed.AfsMessengerafslinkingbothsubscribedKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NK.A01 = true;
                                                                                                        C7NK.A00 = i7;
                                                                                                    } finally {
                                                                                                    }
                                                                                                } catch (Exception e7) {
                                                                                                    throw e7;
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue13 = C7NK.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue13 = bool21.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue13) {
                                                                                        c5x7.A01 = new MessengerAFSLinkingBothSubscribedPushDataHandlerImpl();
                                                                                        obj22 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj22 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0p = obj22;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e8) {
                                                                                    c5x7.A0p = C1Y5.A03;
                                                                                    throw e8;
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0p != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafslinkingbothsubscribed.pushdatahandler.MessengerAFSLinkingBothSubscribedPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A01.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA013222222222222 = A01();
                                                                            StringBuilder sb222222222222 = new StringBuilder();
                                                                            sb222222222222.append("generate_notif_result:");
                                                                            sb222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA013222222222222.A07(i2, sb222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA0132222222222222 = A01();
                                                                        StringBuilder sb2222222222222 = new StringBuilder();
                                                                        sb2222222222222.append("generate_notif_result:");
                                                                        sb2222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA0132222222222222.A07(i2, sb2222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 27085) {
                                                                        if (c5x7.A0x == null) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.afs.messengerafsyouthshouldcancelsubscription.pushdatahandler.MessengerAFSYouthShouldCancelSubscriptionPushDataHandlerImpl");
                                                                            try {
                                                                                try {
                                                                                    Boolean boolA004 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafsyouthshouldcancelsubscription.AfsMessengerafsyouthshouldcancelsubscriptionKillSwitch");
                                                                                    if (boolA004 != null) {
                                                                                        zBooleanValue12 = boolA004.booleanValue();
                                                                                    } else {
                                                                                        int i9 = C1Y5.A00;
                                                                                        int i10 = C7NS.A00;
                                                                                        if (i10 != i9 || (bool20 = C7NS.A01) == null) {
                                                                                            if (C7NS.A01 == null || i10 != i9) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafsyouthshouldcancelsubscription.AfsMessengerafsyouthshouldcancelsubscriptionKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NS.A01 = true;
                                                                                                        C7NS.A00 = i9;
                                                                                                    } catch (Exception e9) {
                                                                                                        throw e9;
                                                                                                    }
                                                                                                } finally {
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue12 = C7NS.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue12 = bool20.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue12) {
                                                                                        c5x7.A09 = new MessengerAFSYouthShouldCancelSubscriptionPushDataHandlerImpl();
                                                                                        obj21 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj21 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0x = obj21;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e10) {
                                                                                    c5x7.A0x = C1Y5.A03;
                                                                                    throw e10;
                                                                                }
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0x != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafsyouthshouldcancelsubscription.pushdatahandler.MessengerAFSYouthShouldCancelSubscriptionPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A09.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA01322222222222222 = A01();
                                                                            StringBuilder sb22222222222222 = new StringBuilder();
                                                                            sb22222222222222.append("generate_notif_result:");
                                                                            sb22222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA01322222222222222.A07(i2, sb22222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA013222222222222222 = A01();
                                                                        StringBuilder sb222222222222222 = new StringBuilder();
                                                                        sb222222222222222.append("generate_notif_result:");
                                                                        sb222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA013222222222222222.A07(i2, sb222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 26670) {
                                                                        if (c5x7.A0o == null) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.afs.messengerafscancelincomplete.pushdatahandler.MessengerAFSCancelationIncompletePushDataHandlerImpl");
                                                                            try {
                                                                                try {
                                                                                    Boolean boolA005 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafscancelincomplete.AfsMessengerafscancelincompleteKillSwitch");
                                                                                    if (boolA005 != null) {
                                                                                        zBooleanValue11 = boolA005.booleanValue();
                                                                                    } else {
                                                                                        int i11 = C1Y5.A00;
                                                                                        int i12 = C7NJ.A00;
                                                                                        if (i12 != i11 || (bool19 = C7NJ.A01) == null) {
                                                                                            if (C7NJ.A01 == null || i12 != i11) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafscancelincomplete.AfsMessengerafscancelincompleteKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NJ.A01 = true;
                                                                                                        C7NJ.A00 = i11;
                                                                                                    } catch (Exception e11) {
                                                                                                        throw e11;
                                                                                                    }
                                                                                                } finally {
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue11 = C7NJ.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue11 = bool19.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue11) {
                                                                                        c5x7.A00 = new MessengerAFSCancelationIncompletePushDataHandlerImpl();
                                                                                        obj20 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj20 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0o = obj20;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e12) {
                                                                                    c5x7.A0o = C1Y5.A03;
                                                                                    throw e12;
                                                                                }
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0o != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafscancelincomplete.pushdatahandler.MessengerAFSCancelationIncompletePushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A00.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA0132222222222222222 = A01();
                                                                            StringBuilder sb2222222222222222 = new StringBuilder();
                                                                            sb2222222222222222.append("generate_notif_result:");
                                                                            sb2222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA0132222222222222222.A07(i2, sb2222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA01322222222222222222 = A01();
                                                                        StringBuilder sb22222222222222222 = new StringBuilder();
                                                                        sb22222222222222222.append("generate_notif_result:");
                                                                        sb22222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA01322222222222222222.A07(i2, sb22222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 29852) {
                                                                        if (c5x7.A0v == null) {
                                                                            try {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.afs.messengerafsunlinkingdeferreddowngradenextbillingcycle.pushdatahandler.MessengerAFSUnlinkingDeferredDowngradeNextBillingCyclePushDataHandlerImpl");
                                                                                try {
                                                                                    Boolean boolA006 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafsunlinkingdeferreddowngradenextbillingcycle.AfsMessengerafsunlinkingdeferreddowngradenextbillingcycleKillSwitch");
                                                                                    if (boolA006 != null) {
                                                                                        zBooleanValue10 = boolA006.booleanValue();
                                                                                    } else {
                                                                                        int i13 = C1Y5.A00;
                                                                                        int i14 = C7NQ.A00;
                                                                                        if (i14 != i13 || (bool18 = C7NQ.A01) == null) {
                                                                                            if (C7NQ.A01 == null || i14 != i13) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafsunlinkingdeferreddowngradenextbillingcycle.AfsMessengerafsunlinkingdeferreddowngradenextbillingcycleKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NQ.A01 = true;
                                                                                                        C7NQ.A00 = i13;
                                                                                                    } finally {
                                                                                                    }
                                                                                                } catch (Exception e13) {
                                                                                                    throw e13;
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue10 = C7NQ.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue10 = bool18.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue10) {
                                                                                        c5x7.A07 = new C0119xc9413a86();
                                                                                        obj19 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj19 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0v = obj19;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e14) {
                                                                                    c5x7.A0v = C1Y5.A03;
                                                                                    throw e14;
                                                                                }
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0v != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafsunlinkingdeferreddowngradenextbillingcycle.pushdatahandler.MessengerAFSUnlinkingDeferredDowngradeNextBillingCyclePushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A07.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA013222222222222222222 = A01();
                                                                            StringBuilder sb222222222222222222 = new StringBuilder();
                                                                            sb222222222222222222.append("generate_notif_result:");
                                                                            sb222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA013222222222222222222.A07(i2, sb222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA0132222222222222222222 = A01();
                                                                        StringBuilder sb2222222222222222222 = new StringBuilder();
                                                                        sb2222222222222222222.append("generate_notif_result:");
                                                                        sb2222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA0132222222222222222222.A07(i2, sb2222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 29853) {
                                                                        if (c5x7.A0t == null) {
                                                                            try {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.afs.messengerafsstandardunlinking.pushdatahandler.MessengerAFSStandardUnlinkingPushDataHandlerImpl");
                                                                                try {
                                                                                    Boolean boolA007 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafsstandardunlinking.AfsMessengerafsstandardunlinkingKillSwitch");
                                                                                    if (boolA007 != null) {
                                                                                        zBooleanValue9 = boolA007.booleanValue();
                                                                                    } else {
                                                                                        int i15 = C1Y5.A00;
                                                                                        int i16 = C7NO.A00;
                                                                                        if (i16 != i15 || (bool17 = C7NO.A01) == null) {
                                                                                            if (C7NO.A01 == null || i16 != i15) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafsstandardunlinking.AfsMessengerafsstandardunlinkingKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NO.A01 = true;
                                                                                                        C7NO.A00 = i15;
                                                                                                    } finally {
                                                                                                    }
                                                                                                } catch (Exception e15) {
                                                                                                    throw e15;
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue9 = C7NO.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue9 = bool17.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue9) {
                                                                                        c5x7.A05 = new MessengerAFSStandardUnlinkingPushDataHandlerImpl();
                                                                                        obj18 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj18 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0t = obj18;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e16) {
                                                                                    c5x7.A0t = C1Y5.A03;
                                                                                    throw e16;
                                                                                }
                                                                            } catch (Throwable th8) {
                                                                                th = th8;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0t != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafsstandardunlinking.pushdatahandler.MessengerAFSStandardUnlinkingPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A05.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA01322222222222222222222 = A01();
                                                                            StringBuilder sb22222222222222222222 = new StringBuilder();
                                                                            sb22222222222222222222.append("generate_notif_result:");
                                                                            sb22222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA01322222222222222222222.A07(i2, sb22222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA013222222222222222222222 = A01();
                                                                        StringBuilder sb222222222222222222222 = new StringBuilder();
                                                                        sb222222222222222222222.append("generate_notif_result:");
                                                                        sb222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA013222222222222222222222.A07(i2, sb222222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 30512) {
                                                                        if (c5x7.A0s == null) {
                                                                            try {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.afs.messengerafsmultiplesubscriptionvariablepricing.pushdatahandler.MessengerAFSMultipleSubscriptionVariablePricingPushDataHandlerImpl");
                                                                                try {
                                                                                    Boolean boolA008 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafsmultiplesubscriptionvariablepricing.AfsMessengerafsmultiplesubscriptionvariablepricingKillSwitch");
                                                                                    if (boolA008 != null) {
                                                                                        zBooleanValue8 = boolA008.booleanValue();
                                                                                    } else {
                                                                                        int i17 = C1Y5.A00;
                                                                                        int i18 = C7NN.A00;
                                                                                        if (i18 != i17 || (bool16 = C7NN.A01) == null) {
                                                                                            if (C7NN.A01 == null || i18 != i17) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafsmultiplesubscriptionvariablepricing.AfsMessengerafsmultiplesubscriptionvariablepricingKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NN.A01 = true;
                                                                                                        C7NN.A00 = i17;
                                                                                                    } finally {
                                                                                                    }
                                                                                                } catch (Exception e17) {
                                                                                                    throw e17;
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue8 = C7NN.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue8 = bool16.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue8) {
                                                                                        c5x7.A04 = new C0115xea223504();
                                                                                        obj17 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj17 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0s = obj17;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e18) {
                                                                                    c5x7.A0s = C1Y5.A03;
                                                                                    throw e18;
                                                                                }
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0s != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafsmultiplesubscriptionvariablepricing.pushdatahandler.MessengerAFSMultipleSubscriptionVariablePricingPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A04.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA0132222222222222222222222 = A01();
                                                                            StringBuilder sb2222222222222222222222 = new StringBuilder();
                                                                            sb2222222222222222222222.append("generate_notif_result:");
                                                                            sb2222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA0132222222222222222222222.A07(i2, sb2222222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA01322222222222222222222222 = A01();
                                                                        StringBuilder sb22222222222222222222222 = new StringBuilder();
                                                                        sb22222222222222222222222.append("generate_notif_result:");
                                                                        sb22222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA01322222222222222222222222.A07(i2, sb22222222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 30947) {
                                                                        if (c5x7.A0w == null) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.afs.messengerafsupgradedevicesetting.pushdatahandler.MessengerAFSUpgradeDeviceSettingPushDataHandlerImpl");
                                                                            try {
                                                                                try {
                                                                                    Boolean boolA009 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafsupgradedevicesetting.AfsMessengerafsupgradedevicesettingKillSwitch");
                                                                                    if (boolA009 != null) {
                                                                                        zBooleanValue7 = boolA009.booleanValue();
                                                                                    } else {
                                                                                        int i19 = C1Y5.A00;
                                                                                        int i20 = C7NR.A00;
                                                                                        if (i20 != i19 || (bool15 = C7NR.A01) == null) {
                                                                                            if (C7NR.A01 == null || i20 != i19) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafsupgradedevicesetting.AfsMessengerafsupgradedevicesettingKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NR.A01 = true;
                                                                                                        C7NR.A00 = i19;
                                                                                                        c1ye.A01();
                                                                                                    } catch (Exception e19) {
                                                                                                        throw e19;
                                                                                                    }
                                                                                                } finally {
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue7 = C7NR.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue7 = bool15.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue7) {
                                                                                        c5x7.A08 = new MessengerAFSUpgradeDeviceSettingPushDataHandlerImpl();
                                                                                        obj16 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj16 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0w = obj16;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e20) {
                                                                                    c5x7.A0w = C1Y5.A03;
                                                                                    throw e20;
                                                                                }
                                                                            } catch (Throwable th10) {
                                                                                th = th10;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0w != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafsupgradedevicesetting.pushdatahandler.MessengerAFSUpgradeDeviceSettingPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A08.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA013222222222222222222222222 = A01();
                                                                            StringBuilder sb222222222222222222222222 = new StringBuilder();
                                                                            sb222222222222222222222222.append("generate_notif_result:");
                                                                            sb222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA013222222222222222222222222.A07(i2, sb222222222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA0132222222222222222222222222 = A01();
                                                                        StringBuilder sb2222222222222222222222222 = new StringBuilder();
                                                                        sb2222222222222222222222222.append("generate_notif_result:");
                                                                        sb2222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA0132222222222222222222222222.A07(i2, sb2222222222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 29850) {
                                                                        if (c5x7.A0r == null) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycle.pushdatahandler.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeNextBillingCyclePushDataHandlerImpl");
                                                                            try {
                                                                                try {
                                                                                    Boolean boolA0010 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycle.AfsMessengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycleKillSwitch");
                                                                                    if (boolA0010 != null) {
                                                                                        zBooleanValue6 = boolA0010.booleanValue();
                                                                                    } else {
                                                                                        int i21 = C1Y5.A00;
                                                                                        int i22 = C7NM.A00;
                                                                                        if (i22 != i21 || (bool14 = C7NM.A01) == null) {
                                                                                            if (C7NM.A01 == null || i22 != i21) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycle.AfsMessengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycleKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NM.A01 = true;
                                                                                                        C7NM.A00 = i21;
                                                                                                        c1ye.A01();
                                                                                                    } catch (Exception e21) {
                                                                                                        throw e21;
                                                                                                    }
                                                                                                } finally {
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue6 = C7NM.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue6 = bool14.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue6) {
                                                                                        c5x7.A03 = new C0113xab13406b();
                                                                                        obj15 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj15 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0r = obj15;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e22) {
                                                                                    c5x7.A0r = C1Y5.A03;
                                                                                    throw e22;
                                                                                }
                                                                            } catch (Throwable th11) {
                                                                                th = th11;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0r != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngradenextbillingcycle.pushdatahandler.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradeNextBillingCyclePushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A03.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA01322222222222222222222222222 = A01();
                                                                            StringBuilder sb22222222222222222222222222 = new StringBuilder();
                                                                            sb22222222222222222222222222.append("generate_notif_result:");
                                                                            sb22222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA01322222222222222222222222222.A07(i2, sb22222222222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA013222222222222222222222222222 = A01();
                                                                        StringBuilder sb222222222222222222222222222 = new StringBuilder();
                                                                        sb222222222222222222222222222.append("generate_notif_result:");
                                                                        sb222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA013222222222222222222222222222.A07(i2, sb222222222222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 29851) {
                                                                        if (c5x7.A0q == null) {
                                                                            try {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngrade.pushdatahandler.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradePushDataHandlerImpl");
                                                                                try {
                                                                                    Boolean boolA0011 = C5x7.A00(c5x7, "com.facebook.messaging.afs.plugins.messengerafslinkingmultiplesubscriptiondeferreddowngrade.AfsMessengerafslinkingmultiplesubscriptiondeferreddowngradeKillSwitch");
                                                                                    if (boolA0011 != null) {
                                                                                        zBooleanValue5 = boolA0011.booleanValue();
                                                                                    } else {
                                                                                        int i23 = C1Y5.A00;
                                                                                        int i24 = C7NL.A00;
                                                                                        if (i24 != i23 || (bool13 = C7NL.A01) == null) {
                                                                                            if (C7NL.A01 == null || i24 != i23) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngrade.AfsMessengerafslinkingmultiplesubscriptiondeferreddowngradeKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7NL.A01 = true;
                                                                                                        C7NL.A00 = i23;
                                                                                                        c1ye.A01();
                                                                                                    } catch (Exception e23) {
                                                                                                        throw e23;
                                                                                                    }
                                                                                                } finally {
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue5 = C7NL.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue5 = bool13.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue5) {
                                                                                        c5x7.A02 = new C0111x8d87c909();
                                                                                        obj14 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj14 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0q = obj14;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e24) {
                                                                                    c5x7.A0q = C1Y5.A03;
                                                                                    throw e24;
                                                                                }
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0q != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.afs.messengerafslinkingmultiplesubscriptiondeferreddowngrade.pushdatahandler.MessengerAFSLinkingMultipleSubscriptionsDeferredDowngradePushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A02.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA0132222222222222222222222222222 = A01();
                                                                            StringBuilder sb2222222222222222222222222222 = new StringBuilder();
                                                                            sb2222222222222222222222222222.append("generate_notif_result:");
                                                                            sb2222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA0132222222222222222222222222222.A07(i2, sb2222222222222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA01322222222222222222222222222222 = A01();
                                                                        StringBuilder sb22222222222222222222222222222 = new StringBuilder();
                                                                        sb22222222222222222222222222222.append("generate_notif_result:");
                                                                        sb22222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA01322222222222222222222222222222.A07(i2, sb22222222222222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 10218) {
                                                                        if (c5x7.A19 == null) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.rtc.voip.pushdatahandler.VoipPushDataHandlerImpl");
                                                                            try {
                                                                                try {
                                                                                    Boolean boolBZU = c5x7.A1o.BZU("com.facebook.messaging.rtc.plugins.voip.RtcVoipKillSwitch");
                                                                                    if (boolBZU != null) {
                                                                                        zA009 = boolBZU.booleanValue();
                                                                                    } else {
                                                                                        int i25 = C1Y5.A00;
                                                                                        zA009 = (C7Bp.A00 != i25 || (bool12 = C7Bp.A01) == null) ? C7Bp.A00(c1ye, atomicInteger, i25) : bool12.booleanValue();
                                                                                    }
                                                                                    if (zA009) {
                                                                                        c5x7.A0k = new VoipPushDataHandlerImpl(c5x7.A1n);
                                                                                        obj13 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj13 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A19 = obj13;
                                                                                    long j7 = c1ye.A00;
                                                                                    if (Systrace.A0F(j7)) {
                                                                                        C0CT.A00(j7, -1763805368);
                                                                                    }
                                                                                } catch (Throwable th13) {
                                                                                    th = th13;
                                                                                    j = c1ye.A00;
                                                                                    if (!Systrace.A0F(j)) {
                                                                                        throw th;
                                                                                    }
                                                                                    i = -1763805368;
                                                                                    C0CT.A00(j, i);
                                                                                    throw th;
                                                                                }
                                                                            } catch (Exception e25) {
                                                                                c5x7.A19 = C1Y5.A03;
                                                                                throw e25;
                                                                            }
                                                                        }
                                                                        if (c5x7.A19 != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.rtc.voip.pushdatahandler.VoipPushDataHandlerImpl", "generateNotification");
                                                                            ((C126335wy) AbstractC272018e.A05(100469)).A02(pushProperty).A00.A06((short) 216);
                                                                            enumC126405xCA00 = EnumC126405xC.A06;
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA013222222222222222222222222222222 = A01();
                                                                            StringBuilder sb222222222222222222222222222222 = new StringBuilder();
                                                                            sb222222222222222222222222222222.append("generate_notif_result:");
                                                                            sb222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA013222222222222222222222222222222.A07(i2, sb222222222222222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA0132222222222222222222222222222222 = A01();
                                                                        StringBuilder sb2222222222222222222222222222222 = new StringBuilder();
                                                                        sb2222222222222222222222222222222.append("generate_notif_result:");
                                                                        sb2222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA0132222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 30948) {
                                                                        if (c5x7.A16 == null) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A02("messaging.rtc.bic.bicconsentrequest.pushdatahandler.BicConsentRequestPushDataHandlerImpl");
                                                                            try {
                                                                                try {
                                                                                    Boolean boolA0012 = C5x7.A00(c5x7, "com.facebook.messaging.rtc.bic.plugins.bicconsentrequest.RtcBicBicconsentrequestKillSwitch");
                                                                                    if (boolA0012 != null) {
                                                                                        zA008 = boolA0012.booleanValue();
                                                                                    } else {
                                                                                        int i26 = C1Y5.A00;
                                                                                        zA008 = (C7X1.A00 != i26 || (bool11 = C7X1.A01) == null) ? C7X1.A00(c1ye, atomicInteger, i26) : bool11.booleanValue();
                                                                                    }
                                                                                    if (zA008) {
                                                                                        c5x7.A0g = new BicConsentRequestPushDataHandlerImpl();
                                                                                        obj12 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj12 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A16 = obj12;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Throwable th14) {
                                                                                    th = th14;
                                                                                    j = c1ye.A00;
                                                                                    if (!Systrace.A0F(j)) {
                                                                                        throw th;
                                                                                    }
                                                                                    i = -1763805368;
                                                                                    C0CT.A00(j, i);
                                                                                    throw th;
                                                                                }
                                                                            } catch (Exception e26) {
                                                                                c5x7.A16 = C1Y5.A03;
                                                                                throw e26;
                                                                            }
                                                                        }
                                                                        if (c5x7.A16 != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.rtc.bic.bicconsentrequest.pushdatahandler.BicConsentRequestPushDataHandlerImpl", "generateNotification");
                                                                            enumC126405xCA00 = c5x7.A0g.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                            j4 = c1ye.A00;
                                                                            if (Systrace.A0F(j4)) {
                                                                                C0CT.A00(j4, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA01322222222222222222222222222222222 = A01();
                                                                            StringBuilder sb22222222222222222222222222222222 = new StringBuilder();
                                                                            sb22222222222222222222222222222222.append("generate_notif_result:");
                                                                            sb22222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA01322222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA013222222222222222222222222222222222 = A01();
                                                                        StringBuilder sb222222222222222222222222222222222 = new StringBuilder();
                                                                        sb222222222222222222222222222222222.append("generate_notif_result:");
                                                                        sb222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA013222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else if (iIntValue2 == 10219) {
                                                                        if (c5x7.A0y == null) {
                                                                            try {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A02("messaging.contacts.statuschange.pushdatahandler.MessengerStatusChangePushDataHandlerImpl");
                                                                                try {
                                                                                    Boolean boolA0013 = C5x7.A00(c5x7, "com.facebook.messaging.contacts.plugins.statuschange.ContactsStatuschangeKillSwitch");
                                                                                    if (boolA0013 != null) {
                                                                                        zBooleanValue4 = boolA0013.booleanValue();
                                                                                    } else {
                                                                                        int i27 = C1Y5.A00;
                                                                                        int i28 = AbstractC155407Nn.A00;
                                                                                        if (i28 != i27 || (bool10 = AbstractC155407Nn.A01) == null) {
                                                                                            if (AbstractC155407Nn.A01 == null || i28 != i27) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A03("messaging.contacts.statuschange.ContactsStatuschangeKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        AbstractC155407Nn.A01 = true;
                                                                                                        AbstractC155407Nn.A00 = i27;
                                                                                                        c1ye.A01();
                                                                                                    } finally {
                                                                                                    }
                                                                                                } catch (Exception e27) {
                                                                                                    throw e27;
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue4 = AbstractC155407Nn.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue4 = bool10.booleanValue();
                                                                                        }
                                                                                    }
                                                                                    if (zBooleanValue4) {
                                                                                        c5x7.A0B = new MessengerStatusChangePushDataHandlerImpl();
                                                                                        obj11 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj11 = C1Y5.A03;
                                                                                    }
                                                                                    c5x7.A0y = obj11;
                                                                                    C18P.A17(c1ye);
                                                                                } catch (Exception e28) {
                                                                                    c5x7.A0y = C1Y5.A03;
                                                                                    throw e28;
                                                                                }
                                                                            } catch (Throwable th15) {
                                                                                th = th15;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c5x7.A0y != C1Y5.A03) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.contacts.statuschange.pushdatahandler.MessengerStatusChangePushDataHandlerImpl", "generateNotification");
                                                                            MessengerStatusChangePushDataHandlerImpl messengerStatusChangePushDataHandlerImpl = c5x7.A0B;
                                                                            FbUserSession fbUserSession2 = c5x7.A1n;
                                                                            C24750yX.A0G(fbUserSession2, 2);
                                                                            if (((C02P) C273418w.A0D(messengerStatusChangePushDataHandlerImpl.A02)) != c02p) {
                                                                                enumC126405xCA00 = EnumC126405xC.A07;
                                                                            } else {
                                                                                C273418w.A0G(messengerStatusChangePushDataHandlerImpl.A01);
                                                                                AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kx.A0G("params");
                                                                                if (abstractC38141kxA0G5 == null || (strA0q = AbstractC93744aC.A0q(abstractC38141kxA0G5, "uid", null)) == null || !abstractC38141kxA0G5.A0d("is_messenger_user")) {
                                                                                    enumC126405xCA00 = EnumC126405xC.A05;
                                                                                } else {
                                                                                    messengerStatusChangePushDataHandlerImpl.A00.A00(fbUserSession2, AbstractC93744aC.A1T(abstractC38141kxA0G5, "is_messenger_user", false), strA0q);
                                                                                    enumC126405xCA00 = EnumC126405xC.A08;
                                                                                }
                                                                            }
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C110905Ic c110905IcA0132222222222222222222222222222222222 = A01();
                                                                            StringBuilder sb2222222222222222222222222222222222 = new StringBuilder();
                                                                            sb2222222222222222222222222222222222.append("generate_notif_result:");
                                                                            sb2222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                            c110905IcA0132222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222.toString());
                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                            }
                                                                        }
                                                                        c1ye.A00();
                                                                        enumC126405xCA00 = null;
                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222 = A01();
                                                                        StringBuilder sb22222222222222222222222222222222222 = new StringBuilder();
                                                                        sb22222222222222222222222222222222222.append("generate_notif_result:");
                                                                        sb22222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                        c110905IcA01322222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222.toString());
                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                        }
                                                                    } else {
                                                                        try {
                                                                            try {
                                                                                if (iIntValue2 == 10014) {
                                                                                    if (C5x7.A0R(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.payments.p2p.pushdatahandler.P2pPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0c.A00(c5x7.A1m, c5x7.A1n, pushProperty, c5x7.A1q, abstractC38141kx);
                                                                                        j3 = c1ye.A00;
                                                                                        if (Systrace.A0F(j3)) {
                                                                                            C0CT.A00(j3, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA013222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA0132222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb2222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb2222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb2222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA0132222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10220) {
                                                                                    if (C5x7.A0I(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.notify.notifications.reminder.pushdatahandler.ReminderPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0T.A00(abstractC38141kx);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb22222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb22222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb22222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA01322222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA013222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA013222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 31266) {
                                                                                    if (C5x7.A0N(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.notify.replyreminder.pushdatahandler.impl.MessengerE2eeMessageReminderPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0X.A00(pushProperty, abstractC38141kx);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb2222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb2222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb2222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA0132222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA01322222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb22222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb22222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb22222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA01322222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10016) {
                                                                                    if (C5x7.A0K(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.notify.notifications.stalenotif.pushdatahandler.StalePushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0V.A00(pushProperty, abstractC38141kx);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA013222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA0132222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb2222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb2222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb2222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA0132222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10018) {
                                                                                    if (c5x7.A1B == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.notify.pushdatahandler.MessageRequestPushDataHandlerImpl");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0014 = C5x7.A00(c5x7, "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.notify.WellbeingUnknowncontactMessagerequestsNotifyKillSwitch");
                                                                                                if (boolA0014 != null) {
                                                                                                    zA007 = boolA0014.booleanValue();
                                                                                                } else {
                                                                                                    int i29 = C1Y5.A00;
                                                                                                    zA007 = (C7X7.A00 != i29 || (bool9 = C7X7.A01) == null) ? C7X7.A00(c1ye, atomicInteger, i29) : bool9.booleanValue();
                                                                                                }
                                                                                                if (zA007) {
                                                                                                    c5x7.A0m = new MessageRequestPushDataHandlerImpl();
                                                                                                    obj10 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj10 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A1B = obj10;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Exception e29) {
                                                                                                c5x7.A1B = C1Y5.A03;
                                                                                                throw e29;
                                                                                            }
                                                                                        } catch (Throwable th16) {
                                                                                            th = th16;
                                                                                            j = c1ye.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i = -1763805368;
                                                                                            C0CT.A00(j, i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A1B != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.notify.pushdatahandler.MessageRequestPushDataHandlerImpl", "generateNotification");
                                                                                        MessageRequestPushDataHandlerImpl messageRequestPushDataHandlerImpl = c5x7.A0m;
                                                                                        Context context3 = c5x7.A1m;
                                                                                        FbUserSession fbUserSession3 = c5x7.A1n;
                                                                                        C24750yX.A0G(context3, 0);
                                                                                        C24750yX.A0G(fbUserSession3, 1);
                                                                                        C0M4 c0m47 = messageRequestPushDataHandlerImpl.A00.A00;
                                                                                        c0m47.get();
                                                                                        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kx.A0G("params");
                                                                                        c0m47.get();
                                                                                        String strA004 = C126325wx.A00(abstractC38141kx);
                                                                                        if (abstractC38141kxA0G6 == null || strA004 == null) {
                                                                                            enumC126405xCA00 = EnumC126405xC.A05;
                                                                                        } else {
                                                                                            C126235wo.A00((C126235wo) C273418w.A0D(messageRequestPushDataHandlerImpl.A01)).BmA(new MessageRequestNotification(((C126325wx) c0m47.get()).A02(fbUserSession3, abstractC38141kxA0G6), pushProperty, AbstractC93744aC.A0k(context3.getResources(), 2132018603), strA004, false));
                                                                                            enumC126405xCA00 = EnumC126405xC.A09;
                                                                                        }
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb22222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb22222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb22222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA01322222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA013222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA013222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10017) {
                                                                                    if (C5x7.A0G(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.notify.notifications.internalnotif.pushdatahandler.InternalNotificationPushDataHandlerImpl", "generateNotification");
                                                                                        InternalNotificationPushDataHandlerImpl internalNotificationPushDataHandlerImpl = c5x7.A0R;
                                                                                        if (InternalNotificationPushDataHandlerImpl.A04.contains((C02P) C273418w.A0D(internalNotificationPushDataHandlerImpl.A02))) {
                                                                                            C273418w.A0G(internalNotificationPushDataHandlerImpl.A01);
                                                                                            String strA005 = C126325wx.A00(abstractC38141kx);
                                                                                            if (strA005 == null) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A05;
                                                                                            } else {
                                                                                                C126235wo.A00((C126235wo) C273418w.A0D(internalNotificationPushDataHandlerImpl.A03)).Blz(new SimpleMessageNotification(EnumC83273tb.A1i, pushProperty, strA005));
                                                                                                enumC126405xCA00 = EnumC126405xC.A09;
                                                                                            }
                                                                                        } else {
                                                                                            enumC126405xCA00 = EnumC126405xC.A07;
                                                                                        }
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb2222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb2222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA0132222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA01322222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb22222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb22222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb22222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA01322222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10151) {
                                                                                    if (C5x7.A09(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.notify.backgroundaccount.notify.pushdatahandler.BackgroundAccountPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0N.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA013222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb2222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb2222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb2222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA0132222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10034) {
                                                                                    if (c5x7.A10 == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.events.reminder.pushdatahandler.EventReminderPushDataHandlerImpl");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0015 = C5x7.A00(c5x7, "com.facebook.messaging.events.plugins.reminder.EventsReminderKillSwitch");
                                                                                                if (boolA0015 != null) {
                                                                                                    zA006 = boolA0015.booleanValue();
                                                                                                } else {
                                                                                                    int i30 = C1Y5.A00;
                                                                                                    zA006 = (AbstractC156667Wa.A00 != i30 || (bool8 = AbstractC156667Wa.A01) == null) ? AbstractC156667Wa.A00(c1ye, atomicInteger, i30) : bool8.booleanValue();
                                                                                                }
                                                                                                if (zA006) {
                                                                                                    c5x7.A0G = new EventReminderPushDataHandlerImpl();
                                                                                                    obj9 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj9 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A10 = obj9;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Exception e30) {
                                                                                                c5x7.A10 = C1Y5.A03;
                                                                                                throw e30;
                                                                                            }
                                                                                        } catch (Throwable th17) {
                                                                                            th = th17;
                                                                                            j = c1ye.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i = -1763805368;
                                                                                            C0CT.A00(j, i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A10 != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.events.reminder.pushdatahandler.EventReminderPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0G.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb22222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb22222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb22222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA01322222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA013222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10031) {
                                                                                    if (c5x7.A11 == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.groups.joinrequest.pushdatahandler.JoinRequestPushDataHandlerImpl");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0016 = C5x7.A00(c5x7, "com.facebook.messaging.groups.plugins.joinrequest.GroupsJoinrequestKillSwitch");
                                                                                                if (boolA0016 != null) {
                                                                                                    zA005 = boolA0016.booleanValue();
                                                                                                } else {
                                                                                                    int i31 = C1Y5.A00;
                                                                                                    zA005 = (AbstractC156707We.A00 != i31 || (bool7 = AbstractC156707We.A01) == null) ? AbstractC156707We.A00(c1ye, atomicInteger, i31) : bool7.booleanValue();
                                                                                                }
                                                                                                if (zA005) {
                                                                                                    c5x7.A0I = new JoinRequestPushDataHandlerImpl();
                                                                                                    obj8 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj8 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A11 = obj8;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Exception e31) {
                                                                                                c5x7.A11 = C1Y5.A03;
                                                                                                throw e31;
                                                                                            }
                                                                                        } catch (Throwable th18) {
                                                                                            th = th18;
                                                                                            j = c1ye.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i = -1763805368;
                                                                                            C0CT.A00(j, i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A11 != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.groups.joinrequest.pushdatahandler.JoinRequestPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0I.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb2222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb2222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA0132222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb22222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb22222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb22222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA01322222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10088) {
                                                                                    if (c5x7.A17 == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.rtc.groupcall.notify.callupdate.pushdatahandler.GroupCallUpdatePushDataHandlerImpl");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0017 = C5x7.A00(c5x7, "com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate.RtcGroupcallNotifyCallupdateKillSwitch");
                                                                                                if (boolA0017 != null) {
                                                                                                    zA004 = boolA0017.booleanValue();
                                                                                                } else {
                                                                                                    int i32 = C1Y5.A00;
                                                                                                    zA004 = (C7X2.A00 != i32 || (bool6 = C7X2.A01) == null) ? C7X2.A00(c1ye, atomicInteger, i32) : bool6.booleanValue();
                                                                                                }
                                                                                                if (zA004) {
                                                                                                    c5x7.A0h = new GroupCallUpdatePushDataHandlerImpl();
                                                                                                    obj7 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj7 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A17 = obj7;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Throwable th19) {
                                                                                                th = th19;
                                                                                                j = c1ye.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i = -1763805368;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Exception e32) {
                                                                                            c5x7.A17 = C1Y5.A03;
                                                                                            throw e32;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A17 != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.rtc.groupcall.notify.callupdate.pushdatahandler.GroupCallUpdatePushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0h.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA013222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb2222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb2222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb2222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA0132222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10040) {
                                                                                    if (C5x7.A07(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.montage.notify.montagemessage.pushdatahandler.MontageMessagePushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0K.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb22222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb22222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb22222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA01322222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA013222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10059) {
                                                                                    if (C5x7.A08(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.montage.notify.storyseen.pushdatahandler.DirectMessageStorySeenPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0L.A00(pushProperty, abstractC38141kx);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb2222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb2222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA0132222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb22222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb22222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb22222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA01322222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10042) {
                                                                                    if (c5x7.A15 == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        String strA006 = AbstractC165597oP.A00(35);
                                                                                        c1ye.A02("messaging.reactions.reactions.pushdatahandler.MessageReactionPushDataHandlerImpl");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0018 = C5x7.A00(c5x7, strA006);
                                                                                                if (boolA0018 != null) {
                                                                                                    zBooleanValue3 = boolA0018.booleanValue();
                                                                                                } else {
                                                                                                    int i33 = C1Y5.A00;
                                                                                                    Boolean boolA0019 = AbstractC183848kw.A00(i33);
                                                                                                    zBooleanValue3 = boolA0019 != null ? boolA0019.booleanValue() : AbstractC183848kw.A01(c1ye, atomicInteger, i33);
                                                                                                }
                                                                                                if (zBooleanValue3) {
                                                                                                    c5x7.A0f = new MessageReactionPushDataHandlerImpl();
                                                                                                    obj6 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj6 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A15 = obj6;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Throwable th20) {
                                                                                                th = th20;
                                                                                                j = c1ye.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i = -1763805368;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Exception e33) {
                                                                                            c5x7.A15 = C1Y5.A03;
                                                                                            throw e33;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A15 != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.reactions.reactions.pushdatahandler.MessageReactionPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0f.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA013222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb2222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb2222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb2222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA0132222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10189) {
                                                                                    if (c5x7.A0z == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.encryptedbackups.networkverification.notification.processor.EbNetworkVerificationRestoreNotificationProcessor");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0020 = C5x7.A00(c5x7, "com.facebook.messaging.encryptedbackups.networkverification.notification.plugins.EncryptedbackupsNetworkverificationNotificationKillSwitch");
                                                                                                if (boolA0020 != null) {
                                                                                                    zA003 = boolA0020.booleanValue();
                                                                                                } else {
                                                                                                    int i34 = C1Y5.A00;
                                                                                                    zA003 = (C7WW.A00 != i34 || (bool5 = C7WW.A01) == null) ? C7WW.A00(c1ye, atomicInteger, i34) : bool5.booleanValue();
                                                                                                }
                                                                                                if (zA003) {
                                                                                                    c5x7.A0C = new EbNetworkVerificationRestoreNotificationProcessor();
                                                                                                    obj5 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj5 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A0z = obj5;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Throwable th21) {
                                                                                                th = th21;
                                                                                                j = c1ye.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i = -1763805368;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Exception e34) {
                                                                                            c5x7.A0z = C1Y5.A03;
                                                                                            throw e34;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A0z != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.encryptedbackups.networkverification.notification.processor.EbNetworkVerificationRestoreNotificationProcessor", "generateNotification");
                                                                                        EbNetworkVerificationRestoreNotificationProcessor ebNetworkVerificationRestoreNotificationProcessor = c5x7.A0C;
                                                                                        C273418w.A0G(ebNetworkVerificationRestoreNotificationProcessor.A01);
                                                                                        String strA007 = C126325wx.A00(abstractC38141kx);
                                                                                        C0M4 c0m48 = ebNetworkVerificationRestoreNotificationProcessor.A01.A00;
                                                                                        c0m48.get();
                                                                                        AbstractC38141kx abstractC38141kxA0G7 = abstractC38141kx.A0G("params");
                                                                                        if (((C02P) C273418w.A0D(ebNetworkVerificationRestoreNotificationProcessor.A02)) != c02p) {
                                                                                            enumC126405xCA00 = EnumC126405xC.A07;
                                                                                        } else if (abstractC38141kxA0G7 != null) {
                                                                                            C126325wx c126325wx = (C126325wx) c0m48.get();
                                                                                            FbUserSession fbUserSession4 = ebNetworkVerificationRestoreNotificationProcessor.A00;
                                                                                            ThreadKey threadKeyA02 = c126325wx.A02(fbUserSession4, abstractC38141kxA0G7);
                                                                                            if (threadKeyA02 == null || strA007 == null) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A05;
                                                                                            } else {
                                                                                                ((C22A) AbstractC29061Hl.A06(fbUserSession4, 66213)).A0I(threadKeyA02.A02, true);
                                                                                                enumC126405xCA00 = EnumC126405xC.A08;
                                                                                            }
                                                                                        }
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb22222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb22222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb22222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA01322222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA013222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10188) {
                                                                                    if (c5x7.A18 == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.rtc.tryareffect.pushdatahandler.TryArEffectPushDataHandlerImpl");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0021 = C5x7.A00(c5x7, "com.facebook.messaging.rtc.plugins.tryareffect.RtcTryareffectKillSwitch");
                                                                                                if (boolA0021 != null) {
                                                                                                    zA002 = boolA0021.booleanValue();
                                                                                                } else {
                                                                                                    int i35 = C1Y5.A00;
                                                                                                    zA002 = (C7X4.A00 != i35 || (bool4 = C7X4.A01) == null) ? C7X4.A00(c1ye, atomicInteger, i35) : bool4.booleanValue();
                                                                                                }
                                                                                                if (zA002) {
                                                                                                    c5x7.A0j = new TryArEffectPushDataHandlerImpl();
                                                                                                    obj4 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj4 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A18 = obj4;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Throwable th22) {
                                                                                                th = th22;
                                                                                                j = c1ye.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                i = -1763805368;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Exception e35) {
                                                                                            c5x7.A18 = C1Y5.A03;
                                                                                            throw e35;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A18 != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.rtc.tryareffect.pushdatahandler.TryArEffectPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0j.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA0132222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb22222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb22222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA01322222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10096) {
                                                                                    if (C5x7.A01(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.communitymessaging.notify.defaulthandler.pushdatahandler.CommunityMessagingDefaultNotificationPushDataHandlerImpl", "generateNotification");
                                                                                        CommunityMessagingDefaultNotificationPushDataHandlerImpl communityMessagingDefaultNotificationPushDataHandlerImpl = c5x7.A0A;
                                                                                        FbUserSession fbUserSession5 = communityMessagingDefaultNotificationPushDataHandlerImpl.A01;
                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                        AbstractC38141kx abstractC38141kxA0G8 = abstractC38141kx.A0G("params");
                                                                                        if (abstractC38141kxA0G8 != null) {
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA008 = C126325wx.A00(abstractC38141kx);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "title", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0J9 = C0FA.A0J(C126325wx.A01(abstractC38141kx, "subtitle") ? abstractC38141kx.A0G("subtitle") : abstractC38141kxA0G8.A0G("gn"), null);
                                                                                            if (strA0J9 == null) {
                                                                                                strA0J9 = "";
                                                                                            }
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0G8, C126325wx.A01(abstractC38141kxA0G8, "c_i") ? "c_i" : "f_i", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "g_i", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "cpid", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "uid", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA0G8, MDq.__redex_internal_original_name, null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            int iA02 = AbstractC93744aC.A02(abstractC38141kxA0G8, "c_h", 0);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            if (C126325wx.A01(abstractC38141kxA0G8, "t_k")) {
                                                                                                String strA0q8 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "t_k", null);
                                                                                                long j8 = strA0q8 != null ? Long.parseLong(strA0q8) : 0L;
                                                                                                C272118f.A01(147651);
                                                                                                threadKeyA05 = ThreadKey.A05(j8);
                                                                                            } else {
                                                                                                threadKeyA05 = null;
                                                                                            }
                                                                                            String strA0i = pushProperty.A0A;
                                                                                            if (strA0i == null) {
                                                                                                strA0i = C18P.A0i();
                                                                                            }
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            boolean zEquals = ConstantsKt.CAMERA_ID_BACK.equals(AbstractC93744aC.A0q(abstractC38141kxA0G8, "p_s", null));
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            boolean zEquals2 = ConstantsKt.CAMERA_ID_BACK.equals(AbstractC93744aC.A0q(abstractC38141kxA0G8, "cse", null));
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q9 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "survey_id", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q10 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "p_t_id", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q11 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "s_t_id", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            String strA0q12 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "t_n", null);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            boolean zA1T4 = AbstractC93744aC.A1T(abstractC38141kxA0G8, "c_i_rpl", false);
                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                            boolean zA1T5 = AbstractC93744aC.A1T(abstractC38141kxA0G8, "is_n_mr_c", false);
                                                                                            if (((C02P) C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A03)) == c02p && strA008 != null && strA008.length() != 0 && strA0q2 != null && strA0q2.length() != 0 && strA0q3 != null && strA0q3.length() != 0 && strA0q4 != null && strA0q4.length() != 0 && str16 != null && str16.length() != 0) {
                                                                                                Locale locale = Locale.US;
                                                                                                C24750yX.A0D(locale);
                                                                                                String upperCase2 = str16.toUpperCase(locale);
                                                                                                C24750yX.A0C(upperCase2);
                                                                                                switch (EnumC83273tb.A00(upperCase2).ordinal()) {
                                                                                                    case 55:
                                                                                                    case 66:
                                                                                                        num = C0RG.A01;
                                                                                                        strA002 = C7U3.A00(num);
                                                                                                        break;
                                                                                                    case 69:
                                                                                                        num = C0RG.A0u;
                                                                                                        strA002 = C7U3.A00(num);
                                                                                                        break;
                                                                                                    case 99:
                                                                                                        num = C0RG.A0Y;
                                                                                                        strA002 = C7U3.A00(num);
                                                                                                        break;
                                                                                                    default:
                                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                        strA002 = AbstractC93744aC.A0q(abstractC38141kxA0G8, C126325wx.A01(abstractC38141kxA0G8, "st") ? "st" : AbstractC76793hO.A00(223), null);
                                                                                                        if (strA002 == null) {
                                                                                                            strA002 = C7U3.A00(C0RG.A00);
                                                                                                            break;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                boolean zEquals3 = ConstantsKt.CAMERA_ID_BACK.equals(AbstractC93744aC.A0q(abstractC38141kxA0G8, "igm", null));
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                String strA0q13 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "lh", null);
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                int iA022 = AbstractC93744aC.A02(abstractC38141kxA0G8, "l_b", 0);
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                int iA023 = AbstractC93744aC.A02(abstractC38141kxA0G8, "tt", 0);
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                String strA0q14 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "rtj_r_id", null);
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                AbstractC38141kx abstractC38141kxA0G9 = abstractC38141kx.A0G("params");
                                                                                                boolean z13 = false;
                                                                                                if (abstractC38141kxA0G9 != null && AbstractC93744aC.A02(abstractC38141kxA0G9, "l_m", 0) != 0) {
                                                                                                    z13 = true;
                                                                                                }
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                if (abstractC38141kxA0G8.A0d(OG9.__redex_internal_original_name)) {
                                                                                                    int iA024 = AbstractC93744aC.A02(abstractC38141kxA0G8, OG9.__redex_internal_original_name, 0);
                                                                                                    if (iA024 == 0) {
                                                                                                        c2a9 = C2A9.A04;
                                                                                                    } else if (iA024 == 1) {
                                                                                                        c2a9 = C2A9.A03;
                                                                                                    } else if (iA024 == 2) {
                                                                                                        c2a9 = C2A9.A0P;
                                                                                                    } else if (iA024 == 3) {
                                                                                                        c2a9 = C2A9.A0R;
                                                                                                    } else if (iA024 == 4) {
                                                                                                        c2a9 = C2A9.A0Q;
                                                                                                    } else if (iA024 == 5) {
                                                                                                        c2a9 = C2A9.A07;
                                                                                                    }
                                                                                                } else {
                                                                                                    c2a9 = C2A9.A0N;
                                                                                                }
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                boolean zA1T6 = AbstractC93744aC.A1T(abstractC38141kxA0G8, "ch", false);
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                String strA0q15 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "d", null);
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                boolean zA1T7 = AbstractC93744aC.A1T(abstractC38141kxA0G8, "mc_notif_is_da", false);
                                                                                                C126255wq c126255wq2 = (C126255wq) C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A04);
                                                                                                ImmutableMap immutableMap4 = C126255wq.A0A;
                                                                                                Message messageA042 = c126255wq2.A04(fbUserSession5, C7UP.A00(pushProperty), abstractC38141kxA0G8, strA008, strA0q2, null, false, false);
                                                                                                EnumC83273tb enumC83273tbA00 = EnumC83273tb.A00(upperCase2);
                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                String strA0q16 = AbstractC93744aC.A0q(abstractC38141kxA0G8, "large_icon", null);
                                                                                                switch (enumC83273tbA00.ordinal()) {
                                                                                                    case 51:
                                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                        boolean zA1T8 = AbstractC93744aC.A1T(abstractC38141kxA0G8, "cm_a_m_i_c", false);
                                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                        String strA0q17 = AbstractC93744aC.A0q(abstractC38141kx, "target_uid", null);
                                                                                                        boolean zA032 = ((C126325wx) C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02)).A03(fbUserSession5, abstractC38141kxA0G8, strA0q17);
                                                                                                        if (threadKeyA05 != null) {
                                                                                                            String str27 = zA032 ? strA0q17 : null;
                                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                            messengerCommunityChatNotification = new MessengerCommunityChatNotification(messageA042, c2a9, threadKeyA05, pushProperty, str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0i, strA0q16, strA0q5, strA0q6, null, strA0q9, strA0q10, strA0q11, str27, AbstractC93744aC.A0q(abstractC38141kxA0G8, "ei", null), iA02, false, zEquals, zEquals2, zA1T4, z13, zA1T6, zA1T8);
                                                                                                            HashMap mapA0w2 = AnonymousClass001.A0w();
                                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                            abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                            if (abstractC38141kxA0G2 != null) {
                                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                                String strA0q18 = AbstractC93744aC.A0q(abstractC38141kxA0G2, "is_rtj", null);
                                                                                                                if (strA0q18 != null) {
                                                                                                                    mapA0w2.put(AbstractC22351AkC.A00(163), strA0q18);
                                                                                                                }
                                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                                mapA0w2.put("is_direct_add", String.valueOf(AbstractC93744aC.A1T(abstractC38141kxA0G2, "mc_notif_is_da", false)));
                                                                                                                C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                                String strA0q19 = AbstractC93744aC.A0q(abstractC38141kxA0G2, "ei", null);
                                                                                                                if (strA0q19 != null) {
                                                                                                                    mapA0w2.put("event_id", strA0q19);
                                                                                                                }
                                                                                                            }
                                                                                                            CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA03 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w2);
                                                                                                            linkedHashMapA10 = C18N.A10();
                                                                                                            Long l4 = communityMessagingNotificationsLoggerModelA03.A04;
                                                                                                            string = l4 == null ? l4.toString() : null;
                                                                                                            str2 = "";
                                                                                                            if (string == null) {
                                                                                                                string = "";
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                            l = communityMessagingNotificationsLoggerModelA03.A07;
                                                                                                            if (l != null || (string = l.toString()) == null) {
                                                                                                                String string6 = "";
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_thread_id", string6);
                                                                                                            l2 = communityMessagingNotificationsLoggerModelA03.A05;
                                                                                                            if (l2 != null || (string = l2.toString()) == null) {
                                                                                                                String string7 = "";
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_group_id", string7);
                                                                                                            linkedHashMapA10.put("notification_logger_event", "notification_click");
                                                                                                            linkedHashMapA10.put("notification_logger_surface", communityMessagingNotificationsLoggerModelA03.A02.name());
                                                                                                            linkedHashMapA10.put("notification_logger_source", "notification");
                                                                                                            linkedHashMapA10.put("notification_logger_action", communityMessagingNotificationsLoggerModelA03.A01.name());
                                                                                                            str3 = communityMessagingNotificationsLoggerModelA03.A0B;
                                                                                                            if (str3 == null) {
                                                                                                                str3 = "";
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_notification_type", str3);
                                                                                                            l3 = communityMessagingNotificationsLoggerModelA03.A06;
                                                                                                            if (l3 != null || (string = l3.toString()) == null) {
                                                                                                                String string8 = "";
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_sender_id", string8);
                                                                                                            str4 = communityMessagingNotificationsLoggerModelA03.A08;
                                                                                                            if (str4 == null) {
                                                                                                                str4 = "";
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_community_notification_id", str4);
                                                                                                            str5 = communityMessagingNotificationsLoggerModelA03.A0C;
                                                                                                            if (str5 == null) {
                                                                                                                str5 = "";
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_push_notification_id", str5);
                                                                                                            str6 = communityMessagingNotificationsLoggerModelA03.A0A;
                                                                                                            if (str6 == null) {
                                                                                                                str6 = "";
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_message_id", str6);
                                                                                                            num2 = communityMessagingNotificationsLoggerModelA03.A03;
                                                                                                            if (num2 != null && (string2 = num2.toString()) != null) {
                                                                                                                str2 = string2;
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_join_behavior", str2);
                                                                                                            map = communityMessagingNotificationsLoggerModelA03.A00;
                                                                                                            if (map != null && !map.isEmpty()) {
                                                                                                                linkedHashMapA10.put("notification_logger_extras_count", String.valueOf(map.size()));
                                                                                                                int i36 = 0;
                                                                                                                for (Object obj25 : map.entrySet()) {
                                                                                                                    int i37 = i36 + 1;
                                                                                                                    if (i36 < 0) {
                                                                                                                        AbstractC16250gj.A1L();
                                                                                                                        throw C0RU.createAndThrow();
                                                                                                                    }
                                                                                                                    Map.Entry entry2 = (Map.Entry) obj25;
                                                                                                                    linkedHashMapA10.put(AbstractC10760Rg.A0V("notification_logger_extras_key_", i36), entry2.getKey());
                                                                                                                    linkedHashMapA10.put(AbstractC10760Rg.A0V("notification_logger_extras_value_", i36), entry2.getValue());
                                                                                                                    i36 = i37;
                                                                                                                }
                                                                                                            }
                                                                                                            mapA10 = messengerCommunityChatNotification.A06;
                                                                                                            if (mapA10 == null) {
                                                                                                                mapA10 = C18N.A10();
                                                                                                                messengerCommunityChatNotification.A06 = mapA10;
                                                                                                            }
                                                                                                            ArrayList arrayListA0u = AnonymousClass001.A0u(linkedHashMapA10.size());
                                                                                                            itA10 = AnonymousClass001.A10(linkedHashMapA10);
                                                                                                            while (itA10.hasNext()) {
                                                                                                                Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                                                                                                                arrayListA0u.add(mapA10.put(entryA132.getKey(), entryA132.getValue()));
                                                                                                            }
                                                                                                            ((C45E) C273318u.A05(communityMessagingDefaultNotificationPushDataHandlerImpl.A00, 66317)).BmB(messengerCommunityChatNotification);
                                                                                                            enumC126405xCA00 = EnumC126405xC.A09;
                                                                                                            j2 = c1ye.A00;
                                                                                                            if (Systrace.A0F(j2)) {
                                                                                                            }
                                                                                                            C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                            StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                            c110905IcA013222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                            }
                                                                                                        }
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                        c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 52:
                                                                                                        if (threadKeyA05 != null) {
                                                                                                            messengerCommunityChatNotification = new MessengerCommunityChatMentionsAndRepliesNotification(threadKeyA05, pushProperty, str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0i, strA0q16, strA0q5, strA0q6, strA0q9, iA02, false, zEquals, zEquals2, zA1T5);
                                                                                                            HashMap mapA0w22 = AnonymousClass001.A0w();
                                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                            abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                            if (abstractC38141kxA0G2 != null) {
                                                                                                            }
                                                                                                            CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA032 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w22);
                                                                                                            linkedHashMapA10 = C18N.A10();
                                                                                                            Long l42 = communityMessagingNotificationsLoggerModelA032.A04;
                                                                                                            if (l42 == null) {
                                                                                                            }
                                                                                                            str2 = "";
                                                                                                            if (string == null) {
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                            l = communityMessagingNotificationsLoggerModelA032.A07;
                                                                                                            if (l != null) {
                                                                                                                String string62 = "";
                                                                                                                linkedHashMapA10.put("notification_logger_thread_id", string62);
                                                                                                                l2 = communityMessagingNotificationsLoggerModelA032.A05;
                                                                                                                if (l2 != null) {
                                                                                                                    String string72 = "";
                                                                                                                    linkedHashMapA10.put("notification_logger_group_id", string72);
                                                                                                                    linkedHashMapA10.put("notification_logger_event", "notification_click");
                                                                                                                    linkedHashMapA10.put("notification_logger_surface", communityMessagingNotificationsLoggerModelA032.A02.name());
                                                                                                                    linkedHashMapA10.put("notification_logger_source", "notification");
                                                                                                                    linkedHashMapA10.put("notification_logger_action", communityMessagingNotificationsLoggerModelA032.A01.name());
                                                                                                                    str3 = communityMessagingNotificationsLoggerModelA032.A0B;
                                                                                                                    if (str3 == null) {
                                                                                                                    }
                                                                                                                    linkedHashMapA10.put("notification_logger_notification_type", str3);
                                                                                                                    l3 = communityMessagingNotificationsLoggerModelA032.A06;
                                                                                                                    if (l3 != null) {
                                                                                                                        String string82 = "";
                                                                                                                        linkedHashMapA10.put("notification_logger_sender_id", string82);
                                                                                                                        str4 = communityMessagingNotificationsLoggerModelA032.A08;
                                                                                                                        if (str4 == null) {
                                                                                                                        }
                                                                                                                        linkedHashMapA10.put("notification_logger_community_notification_id", str4);
                                                                                                                        str5 = communityMessagingNotificationsLoggerModelA032.A0C;
                                                                                                                        if (str5 == null) {
                                                                                                                        }
                                                                                                                        linkedHashMapA10.put("notification_logger_push_notification_id", str5);
                                                                                                                        str6 = communityMessagingNotificationsLoggerModelA032.A0A;
                                                                                                                        if (str6 == null) {
                                                                                                                        }
                                                                                                                        linkedHashMapA10.put("notification_logger_message_id", str6);
                                                                                                                        num2 = communityMessagingNotificationsLoggerModelA032.A03;
                                                                                                                        if (num2 != null) {
                                                                                                                            str2 = string2;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        linkedHashMapA10.put("notification_logger_join_behavior", str2);
                                                                                                                        map = communityMessagingNotificationsLoggerModelA032.A00;
                                                                                                                        if (map != null) {
                                                                                                                            linkedHashMapA10.put("notification_logger_extras_count", String.valueOf(map.size()));
                                                                                                                            int i362 = 0;
                                                                                                                            while (r14.hasNext()) {
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        mapA10 = messengerCommunityChatNotification.A06;
                                                                                                                        if (mapA10 == null) {
                                                                                                                        }
                                                                                                                        ArrayList arrayListA0u2 = AnonymousClass001.A0u(linkedHashMapA10.size());
                                                                                                                        itA10 = AnonymousClass001.A10(linkedHashMapA10);
                                                                                                                        while (itA10.hasNext()) {
                                                                                                                        }
                                                                                                                        ((C45E) C273318u.A05(communityMessagingDefaultNotificationPushDataHandlerImpl.A00, 66317)).BmB(messengerCommunityChatNotification);
                                                                                                                        enumC126405xCA00 = EnumC126405xC.A09;
                                                                                                                        j2 = c1ye.A00;
                                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                                        }
                                                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                                        StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                                        sb22222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                                        sb22222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                                        c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                }
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                        StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                        sb222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                        sb222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                        c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 58:
                                                                                                        if (threadKeyA05 != null) {
                                                                                                            messengerCommunityChatNotification = new MessengerCommunityDirectInviteNotification(threadKeyA05, pushProperty, Integer.valueOf(iA022), Integer.valueOf(iA023), str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0q16, strA0q5, strA0q6, strA0q13, strA0q9, strA0q15, false, zEquals3, zEquals, zEquals2, zA1T7);
                                                                                                            HashMap mapA0w222 = AnonymousClass001.A0w();
                                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                            abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                            if (abstractC38141kxA0G2 != null) {
                                                                                                            }
                                                                                                            CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA0322 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w222);
                                                                                                            linkedHashMapA10 = C18N.A10();
                                                                                                            Long l422 = communityMessagingNotificationsLoggerModelA0322.A04;
                                                                                                            if (l422 == null) {
                                                                                                            }
                                                                                                            str2 = "";
                                                                                                            if (string == null) {
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                            l = communityMessagingNotificationsLoggerModelA0322.A07;
                                                                                                            if (l != null) {
                                                                                                            }
                                                                                                        }
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                        c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 60:
                                                                                                        if (threadKeyA05 != null) {
                                                                                                            messengerCommunityChatNotification = new MessengerCommunityChannelCreationNotification(threadKeyA05, pushProperty, Integer.valueOf(iA022), Integer.valueOf(iA023), str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, null, strA0q16, strA0q5, strA0q6, strA0q9, strA0q15, false, zEquals, zEquals2);
                                                                                                            HashMap mapA0w2222 = AnonymousClass001.A0w();
                                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                            abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                            if (abstractC38141kxA0G2 != null) {
                                                                                                            }
                                                                                                            CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA03222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w2222);
                                                                                                            linkedHashMapA10 = C18N.A10();
                                                                                                            Long l4222 = communityMessagingNotificationsLoggerModelA03222.A04;
                                                                                                            if (l4222 == null) {
                                                                                                            }
                                                                                                            str2 = "";
                                                                                                            if (string == null) {
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                            l = communityMessagingNotificationsLoggerModelA03222.A07;
                                                                                                            if (l != null) {
                                                                                                            }
                                                                                                        }
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                        StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                        sb22222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                        sb22222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                        c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 61:
                                                                                                        if (threadKeyA05 != null) {
                                                                                                            messengerCommunityChatNotification = new MessengerCommunityTrendingNotification(threadKeyA05, pushProperty, Integer.valueOf(iA022), Integer.valueOf(iA023), str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, null, strA0q16, strA0q5, strA0q6, strA0q9, false, zEquals, zEquals2);
                                                                                                            HashMap mapA0w22222 = AnonymousClass001.A0w();
                                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                            abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                            if (abstractC38141kxA0G2 != null) {
                                                                                                            }
                                                                                                            CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA032222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w22222);
                                                                                                            linkedHashMapA10 = C18N.A10();
                                                                                                            Long l42222 = communityMessagingNotificationsLoggerModelA032222.A04;
                                                                                                            if (l42222 == null) {
                                                                                                            }
                                                                                                            str2 = "";
                                                                                                            if (string == null) {
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                            l = communityMessagingNotificationsLoggerModelA032222.A07;
                                                                                                            if (l != null) {
                                                                                                            }
                                                                                                        }
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                        StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                        sb222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                        sb222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                        c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                                                                                        messengerCommunityChatNotification = new MessengerCommunityLevelDirectInviteNotification(pushProperty, Integer.valueOf(iA022), str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0q16, strA0q5, strA0q6, strA0q13, strA0q9, null, false, zEquals3, zEquals, zEquals2, zA1T7);
                                                                                                        HashMap mapA0w222222 = AnonymousClass001.A0w();
                                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                        abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                        if (abstractC38141kxA0G2 != null) {
                                                                                                        }
                                                                                                        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA0322222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w222222);
                                                                                                        linkedHashMapA10 = C18N.A10();
                                                                                                        Long l422222 = communityMessagingNotificationsLoggerModelA0322222.A04;
                                                                                                        if (l422222 == null) {
                                                                                                        }
                                                                                                        str2 = "";
                                                                                                        if (string == null) {
                                                                                                        }
                                                                                                        linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                        l = communityMessagingNotificationsLoggerModelA0322222.A07;
                                                                                                        if (l != null) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 64:
                                                                                                        messengerCommunityChatNotification = new MessengerCommunityLevelDirectInviteNotification(pushProperty, Integer.valueOf(iA022), str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0q16, strA0q5, strA0q6, strA0q13, strA0q9, strA0q15, false, zEquals3, zEquals, zEquals2, zA1T7);
                                                                                                        HashMap mapA0w2222222 = AnonymousClass001.A0w();
                                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                        abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                        if (abstractC38141kxA0G2 != null) {
                                                                                                        }
                                                                                                        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA03222222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w2222222);
                                                                                                        linkedHashMapA10 = C18N.A10();
                                                                                                        Long l4222222 = communityMessagingNotificationsLoggerModelA03222222.A04;
                                                                                                        if (l4222222 == null) {
                                                                                                        }
                                                                                                        str2 = "";
                                                                                                        if (string == null) {
                                                                                                        }
                                                                                                        linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                        l = communityMessagingNotificationsLoggerModelA03222222.A07;
                                                                                                        if (l != null) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 76:
                                                                                                        if (threadKeyA05 != null) {
                                                                                                            messengerCommunityChatNotification = new MessengerCommunityChatNotification(messageA042, c2a9, threadKeyA05, pushProperty, str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0i, strA0q16, strA0q5, strA0q6, strA0q7, strA0q9, null, null, null, null, iA02, false, zEquals, zEquals2, false, z13, zA1T6, false);
                                                                                                            HashMap mapA0w22222222 = AnonymousClass001.A0w();
                                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                            abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                            if (abstractC38141kxA0G2 != null) {
                                                                                                            }
                                                                                                            CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA032222222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w22222222);
                                                                                                            linkedHashMapA10 = C18N.A10();
                                                                                                            Long l42222222 = communityMessagingNotificationsLoggerModelA032222222.A04;
                                                                                                            if (l42222222 == null) {
                                                                                                            }
                                                                                                            str2 = "";
                                                                                                            if (string == null) {
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                            l = communityMessagingNotificationsLoggerModelA032222222.A07;
                                                                                                            if (l != null) {
                                                                                                            }
                                                                                                        }
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                        c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 77:
                                                                                                        messengerCommunityChatNotification = new CommunityMessagingDefaultNotification(threadKeyA05, EnumC83273tb.A2O, pushProperty, null, str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0i, strA0q16, strA002, strA0q5, strA0q6, strA0q9, strA0q12, null, false, zEquals, zEquals2);
                                                                                                        HashMap mapA0w222222222 = AnonymousClass001.A0w();
                                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                        abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                        if (abstractC38141kxA0G2 != null) {
                                                                                                        }
                                                                                                        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA0322222222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w222222222);
                                                                                                        linkedHashMapA10 = C18N.A10();
                                                                                                        Long l422222222 = communityMessagingNotificationsLoggerModelA0322222222.A04;
                                                                                                        if (l422222222 == null) {
                                                                                                        }
                                                                                                        str2 = "";
                                                                                                        if (string == null) {
                                                                                                        }
                                                                                                        linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                        l = communityMessagingNotificationsLoggerModelA0322222222.A07;
                                                                                                        if (l != null) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 78:
                                                                                                    case 80:
                                                                                                    case 81:
                                                                                                        messengerCommunityChatNotification = new MessengerCommunityChatJoinRequestAddedNotification(threadKeyA05, pushProperty, Integer.valueOf(iA022), str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0q16, strA0q5, strA0q6, strA0q9, strA0q14, strA0q15, false, zEquals, zEquals2);
                                                                                                        HashMap mapA0w2222222222 = AnonymousClass001.A0w();
                                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                        abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                        if (abstractC38141kxA0G2 != null) {
                                                                                                        }
                                                                                                        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA03222222222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w2222222222);
                                                                                                        linkedHashMapA10 = C18N.A10();
                                                                                                        Long l4222222222 = communityMessagingNotificationsLoggerModelA03222222222.A04;
                                                                                                        if (l4222222222 == null) {
                                                                                                        }
                                                                                                        str2 = "";
                                                                                                        if (string == null) {
                                                                                                        }
                                                                                                        linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                        l = communityMessagingNotificationsLoggerModelA03222222222.A07;
                                                                                                        if (l != null) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 98:
                                                                                                        if (threadKeyA05 != null) {
                                                                                                            messengerCommunityChatNotification = new MessengerCommunityInviteLinkJoinNotification(threadKeyA05, pushProperty, Integer.valueOf(iA022), str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0q16, strA0q5, strA0q6, strA0q9, false, zEquals, zEquals2);
                                                                                                            HashMap mapA0w22222222222 = AnonymousClass001.A0w();
                                                                                                            C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                            abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                            if (abstractC38141kxA0G2 != null) {
                                                                                                            }
                                                                                                            CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA032222222222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w22222222222);
                                                                                                            linkedHashMapA10 = C18N.A10();
                                                                                                            Long l42222222222 = communityMessagingNotificationsLoggerModelA032222222222.A04;
                                                                                                            if (l42222222222 == null) {
                                                                                                            }
                                                                                                            str2 = "";
                                                                                                            if (string == null) {
                                                                                                            }
                                                                                                            linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                            l = communityMessagingNotificationsLoggerModelA032222222222.A07;
                                                                                                            if (l != null) {
                                                                                                            }
                                                                                                        }
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                        StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                        sb22222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                        sb22222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                        c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                        }
                                                                                                        break;
                                                                                                    default:
                                                                                                        if (enumC83273tbA00 != EnumC83273tb.A21) {
                                                                                                            enumC83273tbA00 = EnumC83273tb.A2A;
                                                                                                        }
                                                                                                        messengerCommunityChatNotification = new CommunityMessagingDefaultNotification(threadKeyA05, enumC83273tbA00, pushProperty, Integer.valueOf(iA022), str16, strA0q2, strA0J9, strA008, strA0q3, strA0q4, strA0i, strA0q16, strA002, strA0q5, strA0q6, strA0q9, strA0q12, strA0q15, false, zEquals, zEquals2);
                                                                                                        HashMap mapA0w222222222222 = AnonymousClass001.A0w();
                                                                                                        C273418w.A0D(communityMessagingDefaultNotificationPushDataHandlerImpl.A02);
                                                                                                        abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                                                                                                        if (abstractC38141kxA0G2 != null) {
                                                                                                        }
                                                                                                        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModelA0322222222222 = C5JW.A01.A03(fbUserSession5, messengerCommunityChatNotification, mapA0w222222222222);
                                                                                                        linkedHashMapA10 = C18N.A10();
                                                                                                        Long l422222222222 = communityMessagingNotificationsLoggerModelA0322222222222.A04;
                                                                                                        if (l422222222222 == null) {
                                                                                                        }
                                                                                                        str2 = "";
                                                                                                        if (string == null) {
                                                                                                        }
                                                                                                        linkedHashMapA10.put("notification_logger_community_id", string);
                                                                                                        l = communityMessagingNotificationsLoggerModelA0322222222222.A07;
                                                                                                        if (l != null) {
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                            } else {
                                                                                                enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                    C0CT.A00(j2, 820237276);
                                                                                                }
                                                                                                C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                sb222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                sb222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb2222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb2222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10051) {
                                                                                    if (C5x7.A0Q(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.pagereply.pagemessage.pushdatahandler.PageMessagePushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0a.A00(c5x7.A1m, c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb22222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb22222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 10089) {
                                                                                    if (c5x7.A12 == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.nativepagereply.aggregatedreminder.pushdatahandler.PageMessageAggregatedReminderPushDataHandlerImpl");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0022 = C5x7.A00(c5x7, "com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.NativepagereplyAggregatedreminderKillSwitch");
                                                                                                if (boolA0022 != null) {
                                                                                                    zA00 = boolA0022.booleanValue();
                                                                                                } else {
                                                                                                    int i38 = C1Y5.A00;
                                                                                                    zA00 = (AnonymousClass232.A00 != i38 || (bool3 = AnonymousClass232.A01) == null) ? AnonymousClass232.A00(c1ye, atomicInteger, i38) : bool3.booleanValue();
                                                                                                }
                                                                                                if (zA00) {
                                                                                                    c5x7.A0M = new PageMessageAggregatedReminderPushDataHandlerImpl();
                                                                                                    obj3 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj3 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A12 = obj3;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Exception e36) {
                                                                                                c5x7.A12 = C1Y5.A03;
                                                                                                throw e36;
                                                                                            }
                                                                                        } catch (Throwable th23) {
                                                                                            th = th23;
                                                                                            j = c1ye.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i = -1763805368;
                                                                                            C0CT.A00(j, i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A12 != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.nativepagereply.aggregatedreminder.pushdatahandler.PageMessageAggregatedReminderPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0M.A00(c5x7.A1n, pushProperty, abstractC38141kx);
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb22222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb22222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else if (iIntValue2 == 8880) {
                                                                                    if (c5x7.A14 == null) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A02("messaging.pagereply.profileplusmessage.pushdatahandler.ProfilePlusMessagePushDataHandlerImpl");
                                                                                        try {
                                                                                            try {
                                                                                                Boolean boolA0023 = C5x7.A00(c5x7, "com.facebook.messaging.pagereply.plugins.profileplusmessage.PagereplyProfileplusmessageKillSwitch");
                                                                                                if (boolA0023 != null) {
                                                                                                    zBooleanValue2 = boolA0023.booleanValue();
                                                                                                } else {
                                                                                                    int i39 = C1Y5.A00;
                                                                                                    int i40 = C7OV.A00;
                                                                                                    if (i40 != i39 || (bool2 = C7OV.A01) == null) {
                                                                                                        if (C7OV.A01 == null || i40 != i39) {
                                                                                                            atomicInteger.getAndIncrement();
                                                                                                            c1ye.A03("messaging.pagereply.profileplusmessage.PagereplyProfileplusmessageKillSwitch");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    C7OV.A01 = true;
                                                                                                                    C7OV.A00 = i39;
                                                                                                                    c1ye.A01();
                                                                                                                } catch (Exception e37) {
                                                                                                                    throw e37;
                                                                                                                }
                                                                                                            } finally {
                                                                                                            }
                                                                                                        }
                                                                                                        zBooleanValue2 = C7OV.A01.booleanValue();
                                                                                                    } else {
                                                                                                        zBooleanValue2 = bool2.booleanValue();
                                                                                                    }
                                                                                                }
                                                                                                if (zBooleanValue2) {
                                                                                                    c5x7.A0b = new ProfilePlusMessagePushDataHandlerImpl();
                                                                                                    obj2 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj2 = C1Y5.A03;
                                                                                                }
                                                                                                c5x7.A14 = obj2;
                                                                                                C18P.A17(c1ye);
                                                                                            } catch (Exception e38) {
                                                                                                c5x7.A14 = C1Y5.A03;
                                                                                                throw e38;
                                                                                            }
                                                                                        } catch (Throwable th24) {
                                                                                            th = th24;
                                                                                            j = c1ye.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i = -1763805368;
                                                                                            C0CT.A00(j, i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    if (c5x7.A14 != C1Y5.A03) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.pagereply.profileplusmessage.pushdatahandler.ProfilePlusMessagePushDataHandlerImpl", "generateNotification");
                                                                                        ProfilePlusMessagePushDataHandlerImpl profilePlusMessagePushDataHandlerImpl = c5x7.A0b;
                                                                                        Context context4 = c5x7.A1m;
                                                                                        FbUserSession fbUserSession6 = c5x7.A1n;
                                                                                        C24750yX.A0G(context4, 0);
                                                                                        C24750yX.A0G(fbUserSession6, 1);
                                                                                        if (((C02P) C273418w.A0D(profilePlusMessagePushDataHandlerImpl.A01)) != c02p) {
                                                                                            enumC126405xCA00 = EnumC126405xC.A07;
                                                                                        } else {
                                                                                            C0M4 c0m49 = profilePlusMessagePushDataHandlerImpl.A00.A00;
                                                                                            c0m49.get();
                                                                                            AbstractC38141kx abstractC38141kxA0G10 = abstractC38141kx.A0G("params");
                                                                                            if (abstractC38141kxA0G10 != null) {
                                                                                                c0m49.get();
                                                                                                String strA009 = C126325wx.A00(abstractC38141kx);
                                                                                                String strA0q20 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "PushNotifID", null);
                                                                                                String strA0q21 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "path", null);
                                                                                                String strA0q22 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "s_p", null);
                                                                                                String strA0q23 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "p_t", null);
                                                                                                String strA0q24 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "dpi", null);
                                                                                                String strA0q25 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "p_n", null);
                                                                                                String strA0q26 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "p_p", null);
                                                                                                String str28 = pushProperty.A0H;
                                                                                                String strA0q27 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "n", null);
                                                                                                String str29 = pushProperty.A08;
                                                                                                String strA0q28 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "p_m_t", null);
                                                                                                if (strA0q28 == null || strA0q28.length() == 0 || strA0q23 == null || strA0q23.length() == 0) {
                                                                                                    strA0q23 = AbstractC93744aC.A0q(abstractC38141kxA0G10, "e", null);
                                                                                                } else {
                                                                                                    strA009 = strA0q28;
                                                                                                }
                                                                                                if (str28 == null || strA0q24 == null || strA0q25 == null || strA009 == null) {
                                                                                                    enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                } else {
                                                                                                    PageMessageNotification pageMessageNotification = new PageMessageNotification(EnumC83273tb.A3Y, pushProperty);
                                                                                                    pageMessageNotification.A03 = strA0q20;
                                                                                                    pageMessageNotification.A0D = strA0q21;
                                                                                                    pageMessageNotification.A0A = strA0q22;
                                                                                                    pageMessageNotification.A0C = strA0q23;
                                                                                                    pageMessageNotification.A0B = strA009;
                                                                                                    pageMessageNotification.A05 = strA0q24;
                                                                                                    pageMessageNotification.A06 = strA0q25;
                                                                                                    pageMessageNotification.A07 = strA0q26;
                                                                                                    pageMessageNotification.A08 = str28;
                                                                                                    pageMessageNotification.A09 = null;
                                                                                                    pageMessageNotification.A02 = strA0q27;
                                                                                                    pageMessageNotification.A04 = str29;
                                                                                                    pageMessageNotification.A00 = null;
                                                                                                    pageMessageNotification.A01 = null;
                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                    C126235wo.A00((C126235wo) C273418w.A0D(profilePlusMessagePushDataHandlerImpl.A02)).Bmb(pageMessageNotification);
                                                                                                    enumC126405xCA00 = EnumC126405xC.A09;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        j4 = c1ye.A00;
                                                                                        if (Systrace.A0F(j4)) {
                                                                                            C0CT.A00(j4, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                } else {
                                                                                    if (iIntValue2 == 24745) {
                                                                                        if (c5x7.A1A == null) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A02("messaging.tincan.tincanoverwamsys.pushdatahandler.pushdatahandler.SecureMessageOverWAPushDataHandlerImpl");
                                                                                            try {
                                                                                                try {
                                                                                                    Boolean boolBZU2 = c5x7.A1o.BZU("com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushdatahandler.TincanTincanoverwamsysPushdatahandlerKillSwitch");
                                                                                                    if (boolBZU2 != null) {
                                                                                                        zBooleanValue = boolBZU2.booleanValue();
                                                                                                    } else {
                                                                                                        int i41 = C1Y5.A00;
                                                                                                        int i42 = AbstractC90554Km.A00;
                                                                                                        if (i42 != i41 || (bool = AbstractC90554Km.A01) == null) {
                                                                                                            if (AbstractC90554Km.A01 == null || i42 != i41) {
                                                                                                                atomicInteger.getAndIncrement();
                                                                                                                c1ye.A03("messaging.tincan.tincanoverwamsys.pushdatahandler.TincanTincanoverwamsysPushdatahandlerKillSwitch");
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        AbstractC90554Km.A01 = true;
                                                                                                                        AbstractC90554Km.A00 = i41;
                                                                                                                        c1ye.A01();
                                                                                                                    } catch (Exception e39) {
                                                                                                                        throw e39;
                                                                                                                    }
                                                                                                                } finally {
                                                                                                                }
                                                                                                            }
                                                                                                            zBooleanValue = AbstractC90554Km.A01.booleanValue();
                                                                                                        } else {
                                                                                                            zBooleanValue = bool.booleanValue();
                                                                                                        }
                                                                                                    }
                                                                                                    if (zBooleanValue) {
                                                                                                        c5x7.A0l = new SecureMessageOverWAPushDataHandlerImpl(c5x7.A1n);
                                                                                                        obj = C1Y5.A02;
                                                                                                    } else {
                                                                                                        obj = C1Y5.A03;
                                                                                                    }
                                                                                                    c5x7.A1A = obj;
                                                                                                    long j9 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j9)) {
                                                                                                        C0CT.A00(j9, -1763805368);
                                                                                                    }
                                                                                                } catch (Exception e40) {
                                                                                                    c5x7.A1A = C1Y5.A03;
                                                                                                    throw e40;
                                                                                                }
                                                                                            } finally {
                                                                                                th = th;
                                                                                                j = c1ye.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                }
                                                                                                i = -1763805368;
                                                                                                C0CT.A00(j, i);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        if (c5x7.A1A != C1Y5.A03) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.tincan.tincanoverwamsys.pushdatahandler.pushdatahandler.SecureMessageOverWAPushDataHandlerImpl", "generateNotification");
                                                                                            enumC126405xCA00 = c5x7.A0l.A00(c5x7.A1m, c5x7.A1n, pushProperty, c5x7.A1r, abstractC38141kx);
                                                                                            if (zA0F) {
                                                                                                C0CT.A00(j3, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 10221) {
                                                                                        if (C5x7.A03(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.encryptedbackups.pinreset.notification.processor.EbPinResetNotificationProcessor", "generateNotification");
                                                                                            EbPinResetNotificationProcessor ebPinResetNotificationProcessor = c5x7.A0E;
                                                                                            C273418w.A0G(ebPinResetNotificationProcessor.A03);
                                                                                            String strA0010 = C126325wx.A00(abstractC38141kx);
                                                                                            InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(ebPinResetNotificationProcessor.A02.A00);
                                                                                            C1DO c1do = C1DO.A07;
                                                                                            C24750yX.A0D(c1do);
                                                                                            if (!C18N.A1V(c1do, interfaceC90164IoA01, 36315726620993615L)) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A03;
                                                                                            } else if (((C02P) C273418w.A0D(ebPinResetNotificationProcessor.A04)) != c02p) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A07;
                                                                                            } else if (strA0010 == null) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A05;
                                                                                            } else if (AbstractC93754aD.A1X(ebPinResetNotificationProcessor.A01)) {
                                                                                                AbstractC93754aD.A0c(ebPinResetNotificationProcessor.A05).A0B(FbInjector.A00(), AbstractC93744aC.A04(AbstractC93734aB.A0C(), "fb-messenger-secure://encrypted_backup/pin_reset").addFlags(65536));
                                                                                                enumC126405xCA00 = EnumC126405xC.A06;
                                                                                            } else {
                                                                                                A04(EnumC83273tb.A2T, pushProperty, strA0010);
                                                                                                enumC126405xCA00 = EnumC126405xC.A08;
                                                                                            }
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 10135) {
                                                                                        if (C5x7.A02(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.encryptedbackups.onetimecode.generateflow.notification.processor.EbOneTimeCodeNotificationProcessor", "generateNotification");
                                                                                            EbOneTimeCodeNotificationProcessor ebOneTimeCodeNotificationProcessor = c5x7.A0D;
                                                                                            C273418w.A0G(ebOneTimeCodeNotificationProcessor.A03);
                                                                                            String strA0011 = C126325wx.A00(abstractC38141kx);
                                                                                            InterfaceC90164Io interfaceC90164IoA012 = AnonymousClass223.A01(ebOneTimeCodeNotificationProcessor.A02.A00);
                                                                                            C1DO c1do2 = C1DO.A07;
                                                                                            C24750yX.A0D(c1do2);
                                                                                            if (!C18N.A1V(c1do2, interfaceC90164IoA012, 2342158735823087617L)) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A03;
                                                                                            } else if (((C02P) C273418w.A0D(ebOneTimeCodeNotificationProcessor.A04)) != c02p) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A07;
                                                                                            } else if (strA0011 == null) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A05;
                                                                                            } else if (C18N.A1V(c1do2, AnonymousClass223.A01(ebOneTimeCodeNotificationProcessor.A02.A00), 2342158735822628863L) && AbstractC93754aD.A1X(ebOneTimeCodeNotificationProcessor.A01)) {
                                                                                                AbstractC93754aD.A0c(ebOneTimeCodeNotificationProcessor.A05).A0B(FbInjector.A00(), AbstractC93744aC.A04(AbstractC93734aB.A0C(), "fb-messenger-secure://encrypted_backup/one_time_code").addFlags(65536));
                                                                                                enumC126405xCA00 = EnumC126405xC.A06;
                                                                                            } else {
                                                                                                A04(EnumC83273tb.A2V, pushProperty, strA0011);
                                                                                                enumC126405xCA00 = EnumC126405xC.A08;
                                                                                            }
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 10225) {
                                                                                        if (C5x7.A0F(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.mqtt.pushdatahandler.WakeupMqttPushDataHandlerImpl", "generateNotification");
                                                                                            enumC126405xCA00 = EnumC126405xC.A06;
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 10226) {
                                                                                        if (C5x7.A06(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.montage.notify.addyours.pushdatahandler.MessengerStoriesAddYoursPushDataHandlerImplementation", "generateNotification");
                                                                                            enumC126405xCA00 = c5x7.A0J.A00(pushProperty, abstractC38141kx);
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 41396) {
                                                                                        if (C5x7.A0P(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.replyreminder.replyreminderdigest.pushdatahandler.ReplyReminderDigestPushDataHandlerImpl", "generateNotification");
                                                                                            ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl = c5x7.A0Z;
                                                                                            if (((C02P) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A07)) != c02p) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A07;
                                                                                            } else {
                                                                                                C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A06);
                                                                                                String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
                                                                                                C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A06);
                                                                                                String strA0012 = C126325wx.A00(abstractC38141kx);
                                                                                                C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A06);
                                                                                                AbstractC38141kx abstractC38141kxA0G11 = abstractC38141kx.A0G("params");
                                                                                                if (abstractC38141kxA0G11 != null) {
                                                                                                    C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A06);
                                                                                                    String strA0q29 = AbstractC93744aC.A0q(abstractC38141kxA0G11, "a", null);
                                                                                                    String strA0q30 = AbstractC93744aC.A0q(abstractC38141kxA0G11, "tt", null);
                                                                                                    String strA0q31 = AbstractC93744aC.A0q(abstractC38141kxA0G11, "tks", null);
                                                                                                    String strA0q32 = AbstractC93744aC.A0q(abstractC38141kxA0G11, "ss", null);
                                                                                                    AbstractC38141kx abstractC38141kxA0G12 = abstractC38141kxA0G11.A0G("c_l");
                                                                                                    String strA0L2 = abstractC38141kxA0G12 != null ? abstractC38141kxA0G12.A0L() : null;
                                                                                                    C5JT c5jt = (C5JT) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A04);
                                                                                                    C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A02);
                                                                                                    c5jt.A05(null, strA0q29, "digest", str10, GFQ.A00(null, null, null, strA0L2, null));
                                                                                                    if (strA0r == null || strA0r.length() == 0 || strA0q31 == null || strA0q32 == null) {
                                                                                                        ReplyReminderDigestPushDataHandlerImpl.A03(null, replyReminderDigestPushDataHandlerImpl, 16, strA0q29, str10, null);
                                                                                                    } else if (strA0L2 == null || AbstractC18130li.A0Q(strA0L2)) {
                                                                                                        C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A02);
                                                                                                        ReplyReminderDigestPushDataHandlerImpl.A03(null, replyReminderDigestPushDataHandlerImpl, null, strA0q29, str10, GFQ.A00(null, null, null, strA0L2, "Invalid candidate list"));
                                                                                                        if (strA0012 == null || strA0012.length() == 0 || strA0q30 == null || strA0q30.length() == 0 || strA0q29 == null || strA0q29.length() == 0) {
                                                                                                            ReplyReminderDigestPushDataHandlerImpl.A03(null, replyReminderDigestPushDataHandlerImpl, 16, strA0q29, str10, null);
                                                                                                        } else {
                                                                                                            long j10 = Long.parseLong(strA0q30);
                                                                                                            if (j10 == 15) {
                                                                                                                z7 = true;
                                                                                                            } else if (j10 == 1) {
                                                                                                                z7 = false;
                                                                                                            } else {
                                                                                                                enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                            }
                                                                                                            F7m f7m = new F7m((C4GJ) AbstractC29061Hl.A06(replyReminderDigestPushDataHandlerImpl.A01, 16585));
                                                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7m, 0);
                                                                                                            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                                                                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35644Gwt(f7m, mailboxFutureImplA04, strA0q29, 2, z7), false);
                                                                                                            executorA0E = C273418w.A0E(replyReminderDigestPushDataHandlerImpl.A05);
                                                                                                            c35659Gxi = new C35659Gxi(replyReminderDigestPushDataHandlerImpl, pushProperty, strA0q29, str10, strA0r, strA0012, strA0q31, strA0q32, z7);
                                                                                                            mailboxFutureImplA04.addResultCallback(executorA0E, c35659Gxi);
                                                                                                            enumC126405xCA00 = EnumC126405xC.A02;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            JsonArray jsonArrayA05 = AbstractC51127Okb.A05((JsonElement) C5I4.A03.A00(strA0L2, JsonElementSerializer.A00));
                                                                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                                                            Iterator it = jsonArrayA05.iterator();
                                                                                                            while (it.hasNext()) {
                                                                                                                JsonObject jsonObjectA06 = AbstractC51127Okb.A06((JsonElement) it.next());
                                                                                                                LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(jsonObjectA06.size()));
                                                                                                                for (Map.Entry<String, JsonElement> entry3 : jsonObjectA06.entrySet()) {
                                                                                                                    linkedHashMap.put(entry3.getKey(), AbstractC18130li.A0J(entry3.getValue().toString(), '\"'));
                                                                                                                }
                                                                                                                arrayListA0t.add(linkedHashMap);
                                                                                                            }
                                                                                                            F7m f7m2 = new F7m((C4GJ) AbstractC29061Hl.A06(replyReminderDigestPushDataHandlerImpl.A01, 16585));
                                                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(f7m2, 0);
                                                                                                            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                                                                                                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P2, new EGD(11, f7m2, arrayListA0t, mailboxFutureImplA04), false);
                                                                                                            executorA0E = C273418w.A0E(replyReminderDigestPushDataHandlerImpl.A05);
                                                                                                            c35659Gxi = new GxP(replyReminderDigestPushDataHandlerImpl, pushProperty, str10, strA0r, strA0q31, strA0q32, arrayListA0t);
                                                                                                        } catch (Exception e41) {
                                                                                                            C18960nH.A0H("ReplyReminderDigestPushDataHandlerImpl", "Failed to parse candidate list for reply reminder digest", e41);
                                                                                                        }
                                                                                                        mailboxFutureImplA04.addResultCallback(executorA0E, c35659Gxi);
                                                                                                        enumC126405xCA00 = EnumC126405xC.A02;
                                                                                                    }
                                                                                                    enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                } else {
                                                                                                    enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                }
                                                                                            }
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 45798) {
                                                                                        if (C5x7.A0O(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.replyreminder.readreplyreminder.pushdatahandler.ReadReplyReminderPushDataHandlerImpl", "generateNotification");
                                                                                            ReadReplyReminderPushDataHandlerImpl readReplyReminderPushDataHandlerImpl = c5x7.A0Y;
                                                                                            if (((C02P) C273418w.A0D(readReplyReminderPushDataHandlerImpl.A04)) != c02p) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A07;
                                                                                            } else {
                                                                                                String str30 = pushProperty.A0H;
                                                                                                if (str30 == null) {
                                                                                                    enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                } else {
                                                                                                    C5Y9 c5y9 = new C5Y9((C4GJ) AbstractC29061Hl.A06(readReplyReminderPushDataHandlerImpl.A01, 16585));
                                                                                                    Executor executorA1F = AbstractC93734aB.A1F(16436);
                                                                                                    C273418w c273418wA00 = C273518x.A00(16433);
                                                                                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(c5y9, 0);
                                                                                                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P3);
                                                                                                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P3, new C35638Gwn(c5y9, mailboxFutureImplA042, str30, 2), false);
                                                                                                    mailboxFutureImplA042.addResultCallback(executorA1F, new GxR(c273418wA00, readReplyReminderPushDataHandlerImpl, pushProperty, c5y9, executorA1F, str30, 1));
                                                                                                    enumC126405xCA00 = EnumC126405xC.A02;
                                                                                                }
                                                                                            }
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 45799) {
                                                                                        if (C5x7.A0C(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.minos.pushdatahandler.MessengerMinosPushDataHandlerImpl", "generateNotification");
                                                                                            MessengerMinosPushDataHandlerImpl messengerMinosPushDataHandlerImpl = c5x7.A0P;
                                                                                            String strA0013 = AbstractC44809L6o.A00(250);
                                                                                            FbUserSession fbUserSession7 = messengerMinosPushDataHandlerImpl.A00;
                                                                                            C46263LvF c46263LvF = new C46263LvF((C4GJ) AbstractC29061Hl.A06(fbUserSession7, 16585));
                                                                                            String str31 = str9;
                                                                                            if (str9 == null) {
                                                                                                str31 = "";
                                                                                            }
                                                                                            if (str31.length() == 0) {
                                                                                                C18960nH.A0E(strA0013, "Missing push infra notification id");
                                                                                            } else {
                                                                                                try {
                                                                                                    C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                    AbstractC38141kx abstractC38141kxA0G13 = abstractC38141kx.A0G("params");
                                                                                                    if (abstractC38141kxA0G13 == null) {
                                                                                                        C18960nH.A0E(strA0013, "Missing params in minos notification payload");
                                                                                                        enumC126405xCA00 = EnumC126405xC.A04;
                                                                                                    } else {
                                                                                                        C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                        long jA03 = C0FA.A03(abstractC38141kxA0G13.A0G("lcbm"), 0L);
                                                                                                        if (Long.valueOf(jA03) != null && (jA03 & 1) == 1) {
                                                                                                            C48650NEo c48650NEoA00 = MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl);
                                                                                                            long jGenerateFlowId = C48650NEo.A00(c48650NEoA00).generateFlowId(977733362, str31.hashCode());
                                                                                                            C48650NEo.A00(c48650NEoA00).flowStartIfNotOngoing(jGenerateFlowId, new UserFlowConfig("labyrinth_push", false));
                                                                                                            c48650NEoA00.A01.put(str31, Long.valueOf(jGenerateFlowId));
                                                                                                        }
                                                                                                        C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                        if (AbstractC93744aC.A02(abstractC38141kxA0G13, "tt", 0) == 15) {
                                                                                                            String str32 = ((FbUserSessionImpl) fbUserSession7).A02;
                                                                                                            if (C24750yX.areEqual(str32, ConstantsKt.CAMERA_ID_FRONT)) {
                                                                                                                C18960nH.A0E(strA0013, "Missing valid logged in user");
                                                                                                                MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl).A01(str31, "Missing valid logged in user");
                                                                                                                enumC126405xCA00 = EnumC126405xC.A04;
                                                                                                            } else {
                                                                                                                C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                String strA0q33 = AbstractC93744aC.A0q(abstractC38141kxA0G13, "m_em_mk_fbid", null);
                                                                                                                Long lA0g = strA0q33 != null ? AbstractC18180ln.A0g(strA0q33) : null;
                                                                                                                C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                String strA0q34 = AbstractC93744aC.A0q(abstractC38141kxA0G13, "m_em_mk_id", null);
                                                                                                                byte[] bArrDecode = strA0q34 != null ? Base64.decode(strA0q34, 2) : null;
                                                                                                                C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                String strA0q35 = AbstractC93744aC.A0q(abstractC38141kxA0G13, "m_em", null);
                                                                                                                byte[] bArrDecode2 = strA0q35 != null ? Base64.decode(strA0q35, 2) : null;
                                                                                                                C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                String strA0q36 = AbstractC93744aC.A0q(abstractC38141kxA0G13, "m_em_ms", null);
                                                                                                                byte[] bArrDecode3 = strA0q36 != null ? Base64.decode(strA0q36, 2) : null;
                                                                                                                C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                String strA0q37 = AbstractC93744aC.A0q(abstractC38141kxA0G13, "m_em_s_pk", null);
                                                                                                                byte[] bArrDecode4 = strA0q37 != null ? Base64.decode(strA0q37, 2) : null;
                                                                                                                String strA0q38 = pushProperty.A0H;
                                                                                                                if (strA0q38 == null) {
                                                                                                                    C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                    strA0q38 = AbstractC93744aC.A0q(abstractC38141kxA0G13, "uid", null);
                                                                                                                }
                                                                                                                C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                Long lValueOf3 = Long.valueOf(C0FA.A03(abstractC38141kxA0G13.A0G(MDp.__redex_internal_original_name), 0L));
                                                                                                                C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                String strA0q39 = AbstractC93744aC.A0q(abstractC38141kxA0G13, "oti", null);
                                                                                                                C273418w.A0G(messengerMinosPushDataHandlerImpl.A02);
                                                                                                                long jA032 = C0FA.A03(abstractC38141kxA0G13.A0G("m_em_mv"), 1L);
                                                                                                                if (lA0g == null || bArrDecode == null || bArrDecode2 == null || bArrDecode3 == null || strA0q38 == null || bArrDecode4 == null || lValueOf3 == null || strA0q39 == null) {
                                                                                                                    C18960nH.A0E(strA0013, "Missing required fields in minos notification payload");
                                                                                                                    MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl).A01(str31, "Missing required fields in minos notification payload");
                                                                                                                    enumC126405xCA00 = EnumC126405xC.A04;
                                                                                                                } else {
                                                                                                                    byte[] bArrA0Z = new C47P().A0Z(abstractC38141kx);
                                                                                                                    C48650NEo c48650NEoA002 = MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl);
                                                                                                                    long jLongValue = lA0g.longValue();
                                                                                                                    int length = bArrA0Z.length;
                                                                                                                    Long l5 = (Long) c48650NEoA002.A01.get(str31);
                                                                                                                    if (l5 != null) {
                                                                                                                        UserFlowLogger userFlowLoggerA00 = C48650NEo.A00(c48650NEoA002);
                                                                                                                        long jLongValue2 = l5.longValue();
                                                                                                                        userFlowLoggerA00.flowMarkPoint(jLongValue2, "message_processing_begin");
                                                                                                                        C48650NEo.A00(c48650NEoA002).flowAnnotate(jLongValue2, "push_infra_notif_id", str31);
                                                                                                                        C48650NEo.A00(c48650NEoA002).flowAnnotate(jLongValue2, "otid", strA0q39);
                                                                                                                        C48650NEo.A00(c48650NEoA002).flowAnnotate(jLongValue2, "user_id", str32);
                                                                                                                        C48650NEo.A00(c48650NEoA002).flowAnnotate(jLongValue2, "sender_id", strA0q38);
                                                                                                                        C48650NEo.A00(c48650NEoA002).flowAnnotate(jLongValue2, "mek_fbid", jLongValue);
                                                                                                                        C48650NEo.A00(c48650NEoA002).flowAnnotate(jLongValue2, "push_payload_size_bytes", length);
                                                                                                                        try {
                                                                                                                            String processId = TimeToOnlineExpectationsTrackerJNI.getProcessId();
                                                                                                                            C24750yX.A0C(processId);
                                                                                                                            if (processId.length() > 0) {
                                                                                                                                C48650NEo.A00(c48650NEoA002).flowAnnotate(jLongValue2, "tto_process_uuid", processId);
                                                                                                                            }
                                                                                                                        } catch (Exception e42) {
                                                                                                                            C18960nH.A0I("MSGNotifLabyrinthLoggerImpl", "Failed to get process ID from TimeToOnlineExpectationsTrackerJNI", e42);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    C03G c03g = new C03G();
                                                                                                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P4 = C18N.A0P(c46263LvF, 2);
                                                                                                                    MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P4);
                                                                                                                    C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rA0P4, new C30256EFj(c46263LvF, mailboxFutureImplA043, str32, strA0q38, 1), false);
                                                                                                                    mailboxFutureImplA043.addResultCallback(new C49647Nsh(messengerMinosPushDataHandlerImpl, c46263LvF, lA0g, lValueOf3, str31, strA0q39, c03g, bArrDecode, bArrDecode2, bArrDecode4, bArrDecode3, jA032));
                                                                                                                    enumC126405xCA00 = EnumC126405xC.A02;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl).A01(str31, "Not a 1:1 thread");
                                                                                                            enumC126405xCA00 = EnumC126405xC.A04;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Exception e43) {
                                                                                                    C18960nH.A0H(strA0013, "Error processing minos notification", e43);
                                                                                                    MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl).A01(str31, e43.toString());
                                                                                                }
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                    C0CT.A00(j2, 820237276);
                                                                                                }
                                                                                                C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                }
                                                                                            }
                                                                                            enumC126405xCA00 = EnumC126405xC.A04;
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                            }
                                                                                            C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 45800) {
                                                                                        if (C5x7.A0E(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.minos.unsendmessagepushdatahandler.MessengerMinosUnsendMessagePushDataHandlerImpl", "generateNotification");
                                                                                            enumC126405xCA00 = EnumC126405xC.A02;
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 45801) {
                                                                                        if (C5x7.A0B(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.minos.editmessagepushdatahandler.MessengerMinosEditMessagePushDataHandlerImpl", "generateNotification");
                                                                                            enumC126405xCA00 = EnumC126405xC.A02;
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 45802) {
                                                                                        if (C5x7.A0D(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.minos.reactmessagepushdatahandler.MessengerMinosReactMessagePushDataHandlerImpl", "generateNotification");
                                                                                            enumC126405xCA00 = EnumC126405xC.A02;
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 10232) {
                                                                                        if (C5x7.A0A(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.backgroundaccount.replyreminder.pushdatahandler.BackgroundAccountReplyReminderPushDataHandlerImpl", "generateNotification");
                                                                                            enumC126405xCA00 = c5x7.A0O.A00(pushProperty, abstractC38141kx);
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 10010) {
                                                                                        if (C5x7.A0U(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.rtc.missedcall.pushdatahandler.MissedCallNotificationPushDataHandlerImpl", "generateNotification");
                                                                                            MissedCallNotificationPushDataHandlerImpl missedCallNotificationPushDataHandlerImpl = c5x7.A0i;
                                                                                            C273418w.A0G(missedCallNotificationPushDataHandlerImpl.A05);
                                                                                            if (C18N.A1X(C1CO.A0B(missedCallNotificationPushDataHandlerImpl.A01, 0), 36316555533167841L)) {
                                                                                                C273418w.A0G(missedCallNotificationPushDataHandlerImpl.A04);
                                                                                                String strA0r2 = AbstractC93754aD.A0r(abstractC38141kx, "title");
                                                                                                if (strA0r2 == null) {
                                                                                                    strA0r2 = C18N.A0t(missedCallNotificationPushDataHandlerImpl.A00, 2132032211);
                                                                                                }
                                                                                                C273418w.A0G(missedCallNotificationPushDataHandlerImpl.A04);
                                                                                                String strA0014 = C126325wx.A00(abstractC38141kx);
                                                                                                C273418w.A0G(missedCallNotificationPushDataHandlerImpl.A04);
                                                                                                AbstractC38141kx abstractC38141kxA0G14 = abstractC38141kx.A0G("params");
                                                                                                if (abstractC38141kxA0G14 == null) {
                                                                                                    enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                } else {
                                                                                                    C273418w.A0G(missedCallNotificationPushDataHandlerImpl.A04);
                                                                                                    String strA0q40 = AbstractC93744aC.A0q(abstractC38141kxA0G14, "a", null);
                                                                                                    C273418w.A0G(missedCallNotificationPushDataHandlerImpl.A04);
                                                                                                    String strA0q41 = AbstractC93744aC.A0q(abstractC38141kxA0G14, "u", null);
                                                                                                    C273418w.A0G(missedCallNotificationPushDataHandlerImpl.A04);
                                                                                                    if (C126325wx.A01(abstractC38141kxA0G14, "t_k")) {
                                                                                                        String strA0q42 = AbstractC93744aC.A0q(abstractC38141kxA0G14, "t_k", null);
                                                                                                        threadKeyA0G = ThreadKey.A0G(strA0q42 != null ? Long.parseLong(strA0q42) : 0L);
                                                                                                    } else {
                                                                                                        threadKeyA0G = null;
                                                                                                    }
                                                                                                    C273418w.A0G(missedCallNotificationPushDataHandlerImpl.A04);
                                                                                                    ((C45E) C273418w.A0D(missedCallNotificationPushDataHandlerImpl.A03)).BmB(new MissedCallNotification((strA0q41 == null || !Objects.equal(AbstractC93744aC.A0q(abstractC38141kxA0G14, "tvt", null), EnumC126355x0.A03.value)) ? MessengerAccountType.A03 : MessengerAccountType.A08, threadKeyA0G, new C4MI(), pushProperty, C0RG.A00, strA0r2, strA0014, strA0q40, strA0q41, null, null, null, null, null, null, missedCallNotificationPushDataHandlerImpl.A02.now(), false));
                                                                                                    enumC126405xCA00 = EnumC126405xC.A09;
                                                                                                }
                                                                                            } else {
                                                                                                enumC126405xCA00 = EnumC126405xC.A03;
                                                                                            }
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 10233) {
                                                                                        if (C5x7.A04(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.encryptedbackups.web2mobile.notification.reset.processor.Web2MobileResetNotificationProcessor", "generateNotification");
                                                                                            Web2MobileResetNotificationProcessor web2MobileResetNotificationProcessor = c5x7.A0F;
                                                                                            InterfaceC90164Io interfaceC90164IoA013 = AnonymousClass223.A01(web2MobileResetNotificationProcessor.A02.A00);
                                                                                            C1DO c1do3 = C1DO.A07;
                                                                                            C24750yX.A0D(c1do3);
                                                                                            if (!C18N.A1V(c1do3, interfaceC90164IoA013, 36315726622435422L)) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A03;
                                                                                            } else if (((C02P) C273418w.A0D(web2MobileResetNotificationProcessor.A04)) != c02p) {
                                                                                                enumC126405xCA00 = EnumC126405xC.A07;
                                                                                            } else {
                                                                                                C273418w.A0G(web2MobileResetNotificationProcessor.A03);
                                                                                                String strA0015 = C126325wx.A00(abstractC38141kx);
                                                                                                if (strA0015 == null) {
                                                                                                    enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                } else if (AbstractC93754aD.A1X(web2MobileResetNotificationProcessor.A01)) {
                                                                                                    Context contextA00 = FbInjector.A00();
                                                                                                    C27398CuL c27398CuL = (C27398CuL) AbstractC272018e.A05(82165);
                                                                                                    C24750yX.A0F(contextA00);
                                                                                                    Intent intentA00 = c27398CuL.A00(contextA00, "web2mobile_reset", null);
                                                                                                    AbstractC93754aD.A0c(web2MobileResetNotificationProcessor.A05).A0B(contextA00, intentA00 != null ? intentA00.addFlags(65536) : null);
                                                                                                    enumC126405xCA00 = EnumC126405xC.A06;
                                                                                                } else {
                                                                                                    A04(EnumC83273tb.A2W, pushProperty, strA0015);
                                                                                                    enumC126405xCA00 = EnumC126405xC.A08;
                                                                                                }
                                                                                            }
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 10234) {
                                                                                        if (C5x7.A0J(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.notifications.richresponse.pushdatahandler.RichResponsePushDataHandlerImpl", "generateNotification");
                                                                                            enumC126405xCA00 = c5x7.A0U.A00(pushProperty, abstractC38141kx);
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 43858) {
                                                                                        if (C5x7.A0L(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.notify.notifications.unwatchedreplyreminder.pushhandler.UnwatchedReplyReminderNotificationPushDataHandlerImpl", "generateNotification");
                                                                                            UnwatchedReplyReminderNotificationPushDataHandlerImpl unwatchedReplyReminderNotificationPushDataHandlerImpl = c5x7.A0W;
                                                                                            C273418w.A0G(unwatchedReplyReminderNotificationPushDataHandlerImpl.A03);
                                                                                            AbstractC38141kx abstractC38141kxA0G15 = abstractC38141kx.A0G("params");
                                                                                            if (abstractC38141kxA0G15 == null || (abstractC38141kxA0G = abstractC38141kxA0G15.A0G("a")) == null) {
                                                                                                strA0L = null;
                                                                                                if (abstractC38141kxA0G15 != null) {
                                                                                                }
                                                                                                lValueOf = null;
                                                                                                if (abstractC38141kxA0G15 != null) {
                                                                                                    AbstractC38141kx abstractC38141kxA0G16 = abstractC38141kxA0G15.A0G("f");
                                                                                                    lValueOf2 = abstractC38141kxA0G16 == null ? Long.valueOf(abstractC38141kxA0G16.A0A()) : null;
                                                                                                    AbstractC38141kx abstractC38141kxA0G17 = abstractC38141kxA0G15.A0G("n");
                                                                                                    Long lValueOf4 = abstractC38141kxA0G17 != null ? Long.valueOf(abstractC38141kxA0G17.A0A()) : null;
                                                                                                    threadKeyA0J = lValueOf2 != null ? ThreadKey.A0J(0L, lValueOf2.longValue()) : null;
                                                                                                    ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationPushDataHandlerImpl.A02)).A05(threadKeyA0J, strA0L, "unopened", str10, null);
                                                                                                    if (strA0L != null || lValueOf2 == null || lValueOf == null || lValueOf4 == null) {
                                                                                                        ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationPushDataHandlerImpl.A02)).A06(threadKeyA0J, "invalid_payload", strA0L, "unopened", str10, null);
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                    } else {
                                                                                                        F7e f7e = new F7e((C4GJ) AbstractC29061Hl.A06(unwatchedReplyReminderNotificationPushDataHandlerImpl.A01, 16585));
                                                                                                        Executor executorA1F2 = AbstractC93734aB.A1F(16398);
                                                                                                        long jLongValue3 = lValueOf2.longValue();
                                                                                                        long jLongValue4 = lValueOf.longValue();
                                                                                                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P5 = C18N.A0P(f7e, 0);
                                                                                                        MailboxFutureImpl mailboxFutureImplA044 = AbstractC62092re.A04(interfaceExecutorC879147rA0P5);
                                                                                                        C18P.A1A(mailboxFutureImplA044, interfaceExecutorC879147rA0P5, new Gx3(f7e, mailboxFutureImplA044, lValueOf4, strA0L, jLongValue3, jLongValue4), false);
                                                                                                        mailboxFutureImplA044.addResultCallback(executorA1F2, new GxR(f7e, unwatchedReplyReminderNotificationPushDataHandlerImpl, pushProperty, lValueOf2, executorA1F2, strA0L, 0));
                                                                                                        enumC126405xCA00 = EnumC126405xC.A02;
                                                                                                    }
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                        C0CT.A00(j2, 820237276);
                                                                                                    }
                                                                                                    C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                    StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                    sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                    sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                    c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                    }
                                                                                                }
                                                                                                if (abstractC38141kxA0G15 != null) {
                                                                                                    AbstractC38141kx abstractC38141kxA0G172 = abstractC38141kxA0G15.A0G("n");
                                                                                                    if (abstractC38141kxA0G172 != null) {
                                                                                                    }
                                                                                                    if (lValueOf2 != null) {
                                                                                                    }
                                                                                                    ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationPushDataHandlerImpl.A02)).A05(threadKeyA0J, strA0L, "unopened", str10, null);
                                                                                                    if (strA0L != null) {
                                                                                                        ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationPushDataHandlerImpl.A02)).A06(threadKeyA0J, "invalid_payload", strA0L, "unopened", str10, null);
                                                                                                        enumC126405xCA00 = EnumC126405xC.A05;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                        C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                                        StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                                        sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                                        c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (lValueOf2 != null) {
                                                                                                }
                                                                                                ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationPushDataHandlerImpl.A02)).A05(threadKeyA0J, strA0L, "unopened", str10, null);
                                                                                                if (strA0L != null) {
                                                                                                }
                                                                                            } else {
                                                                                                strA0L = abstractC38141kxA0G.A0L();
                                                                                            }
                                                                                            AbstractC38141kx abstractC38141kxA0G18 = abstractC38141kxA0G15.A0G("ucr_t");
                                                                                            if (abstractC38141kxA0G18 != null) {
                                                                                                lValueOf = Long.valueOf(abstractC38141kxA0G18.A0A());
                                                                                            } else {
                                                                                                lValueOf = null;
                                                                                                if (abstractC38141kxA0G15 != null) {
                                                                                                }
                                                                                                if (abstractC38141kxA0G15 != null) {
                                                                                                }
                                                                                                if (lValueOf2 != null) {
                                                                                                }
                                                                                                ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationPushDataHandlerImpl.A02)).A05(threadKeyA0J, strA0L, "unopened", str10, null);
                                                                                                if (strA0L != null) {
                                                                                                }
                                                                                            }
                                                                                            AbstractC38141kx abstractC38141kxA0G162 = abstractC38141kxA0G15.A0G("f");
                                                                                            if (abstractC38141kxA0G162 == null) {
                                                                                                if (abstractC38141kxA0G15 != null) {
                                                                                                }
                                                                                                if (lValueOf2 != null) {
                                                                                                }
                                                                                                ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationPushDataHandlerImpl.A02)).A05(threadKeyA0J, strA0L, "unopened", str10, null);
                                                                                                if (strA0L != null) {
                                                                                                }
                                                                                            }
                                                                                            AbstractC38141kx abstractC38141kxA0G1722 = abstractC38141kxA0G15.A0G("n");
                                                                                            if (abstractC38141kxA0G1722 != null) {
                                                                                            }
                                                                                            if (lValueOf2 != null) {
                                                                                            }
                                                                                            ((C5JT) C273418w.A0D(unwatchedReplyReminderNotificationPushDataHandlerImpl.A02)).A05(threadKeyA0J, strA0L, "unopened", str10, null);
                                                                                            if (strA0L != null) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 13235) {
                                                                                        if (C5x7.A0T(c5x7)) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.quicksnap.notify.quicksnapsent.notificationdatahandler.MsgrQuicksnapSentNotificationPushDataHandlerImpl", "generateNotification");
                                                                                            enumC126405xCA00 = c5x7.A0e.A00(pushProperty, abstractC38141kx);
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                            C110905Ic c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                            StringBuilder sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                            sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                            c110905IcA01322222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb22222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                            if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                            }
                                                                                        }
                                                                                    } else if (iIntValue2 == 13236 && C5x7.A0S(c5x7)) {
                                                                                        atomicInteger.getAndIncrement();
                                                                                        c1ye.A04("messaging.quicksnap.notify.quicksnapreaction.notificationdatahandler.MsgrQuicksnapReactionNotificationPushDataHandlerImpl", "generateNotification");
                                                                                        enumC126405xCA00 = c5x7.A0d.A00(pushProperty, abstractC38141kx);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        C110905Ic c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                        StringBuilder sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                        sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                        sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                        c110905IcA013222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                        if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                        }
                                                                                    }
                                                                                    c1ye.A00();
                                                                                    enumC126405xCA00 = null;
                                                                                    C110905Ic c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = A01();
                                                                                    StringBuilder sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = new StringBuilder();
                                                                                    sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append("generate_notif_result:");
                                                                                    sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.append(enumC126405xCA00 != null ? XplatRemoteAsset.UNKNOWN : enumC126405xCA00);
                                                                                    c110905IcA0132222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.A07(i2, sb2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222.toString());
                                                                                    if (enumC126405xCA00 != EnumC126405xC.A0A) {
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th25) {
                                                                                th = th25;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = 820237276;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e44) {
                                                                            throw e44;
                                                                        }
                                                                    }
                                                                } catch (Exception e45) {
                                                                    throw e45;
                                                                }
                                                            } catch (Throwable th26) {
                                                                th = th26;
                                                                j = c1ye.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                    throw th;
                                                                }
                                                                i = 820237276;
                                                                C0CT.A00(j, i);
                                                                throw th;
                                                            }
                                                        }
                                                    } finally {
                                                        c1ye.A00();
                                                    }
                                                } finally {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                    }
                                                    i = 820237276;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e46) {
                                                throw e46;
                                            }
                                        }
                                        if (NotificationType.A5e.A00(str16) || NotificationType.A4p.A00(str16) || notificationType.A00(str16)) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                            if (NotificationType.A3o.A00(str16)) {
                                            }
                                        }
                                        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                        if ((!mobileConfigUnsafeContext2.Ac4(36313652138286607L) || !z5) && !AbstractC126385xA.A00()) {
                                            EnumC110885Ia enumC110885Ia3 = EnumC110885Ia.A06;
                                            EnumC110885Ia enumC110885Ia4 = pushProperty.A04;
                                            if (enumC110885Ia3 == enumC110885Ia4 || EnumC110885Ia.A04 == enumC110885Ia4) {
                                                final C97334h4 c97334h4 = this.A0c;
                                                c97334h4.A01.execute(new Runnable() { // from class: X.5xD
                                                    public static final String __redex_internal_original_name = "OrcaFbPushMqttClientActiveCallback$wakeupMqtt$1";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        final C97334h4 c97334h42 = c97334h4;
                                                        final FbUserSession fbUserSession8 = fbUserSession;
                                                        String str33 = str16;
                                                        ScheduledFuture scheduledFuture = c97334h42.A00;
                                                        if (scheduledFuture != null) {
                                                            scheduledFuture.cancel(false);
                                                        }
                                                        C97334h4.A00(c97334h42, str33, true);
                                                        c97334h42.A00 = c97334h42.A01.schedule(new Runnable() { // from class: X.5xE
                                                            public static final String __redex_internal_original_name = "OrcaFbPushMqttClientActiveCallback$acquireMqtt$1";

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                C97334h4 c97334h43 = c97334h42;
                                                                C97334h4.A00(c97334h43, null, false);
                                                                c97334h43.A00 = null;
                                                            }
                                                        }, 60L, TimeUnit.SECONDS);
                                                    }
                                                });
                                            }
                                        }
                                        if (z5 && mobileConfigUnsafeContext2.Ac4(36313652138352144L)) {
                                            ((C36841iS) this.A07.A00.get()).A00(AbstractC10760Rg.A0Z("push_notification:", str16));
                                        }
                                        if (!NotificationType.A6O.A00(str16)) {
                                            z6 = NotificationType.A6U.A00(str16);
                                        }
                                        if (A00() == c02p && z6 && mobileConfigUnsafeContext2.Ac4(36321121087997251L) && mobileConfigUnsafeContext2.Ac4(36321121086031155L)) {
                                            AbstractC29061Hl.A06(fbUserSession, 132604);
                                        }
                                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343192184039097L)) {
                                            GGK.A00(AbstractC10760Rg.A0Z("push_notification:", str16));
                                        }
                                        C39111mo c39111mo = MessagingConnectivityLogger.Companion;
                                        MessagingConnectivityLogger.setAppTrigger(AbstractC10760Rg.A0Z("push_notification:", str16));
                                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                                        if (!fbUserSessionImpl.A04) {
                                            MessagingConnectivityLogger.startMarkerOnNotification(fbUserSessionImpl.A00);
                                        }
                                        c1ye = "push_notification:";
                                        if (!AbstractC126385xA.A00()) {
                                            c1ye = "push_notification:";
                                            if (abstractC38141kx.A0d("params")) {
                                                AbstractC38141kx abstractC38141kxA0G19 = abstractC38141kx.A0G("params");
                                                c1ye = abstractC38141kxA0G19;
                                                if (abstractC38141kxA0G19 != null) {
                                                    boolean zA0d = abstractC38141kxA0G19.A0d("trace_info");
                                                    c1ye = abstractC38141kxA0G19;
                                                    if (zA0d) {
                                                        String strA0q43 = AbstractC93744aC.A0q(abstractC38141kxA0G19, "trace_info", null);
                                                        c1ye = abstractC38141kxA0G19;
                                                        if (strA0q43 != null) {
                                                            c1ye = abstractC38141kxA0G19;
                                                            if (strA0q43.length() != 0) {
                                                                Bundle bundleA0G = C18N.A0G();
                                                                bundleA0G.putString("traceInfo", strA0q43);
                                                                NOz nOz = (NOz) AbstractC93754aD.A0l(132404);
                                                                nOz.A0M = true;
                                                                nOz.A06(bundleA0G, fbUserSession, null, C18M.A00(551), false);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return;
                                    }
                                    A03(c126345wzA02, pushProperty, "d1_logoutpush_to_loginuser", null);
                                    str7 = "Notification dropped (Logout push to login user)";
                                } else {
                                    A03(c126345wzA02, pushProperty, "d1_loginpush_to_logoutuser", null);
                                    str7 = "Notification dropped (Login push to logout user)";
                                }
                            } else {
                                A03(c126345wzA02, pushProperty, "d1_wrong_user", AbstractC10760Rg.A0x("target = ", strA0J, ", receiver = ", strA00));
                                str7 = "Notification dropped (Wrong user)";
                            }
                        }
                    }
                } else {
                    z = false;
                    if (NotificationType.A3i.A00(str16)) {
                    }
                    A01().A07(i2, "pre_reg_push_check");
                    if (c02p != A00()) {
                    }
                    C5H5 c5h52 = this.A0g;
                    strA00 = c5h52.A00();
                    C24750yX.A0C(strA00);
                    A01().A07(i2, "push_receiver_check");
                    if (strA00.length() == 0) {
                    }
                }
            } else if (((FbSharedPreferences) this.A0A.A00.get()).Ac7(AbstractC83223tV.A0v, true)) {
                GJ2 gj2 = (GJ2) this.A0F.A00.get();
                if (!((MobileConfigUnsafeContext) GJ2.A00(gj2)).AcD(C1DO.A07, 36311148185258815L) && !((C873544s) C273418w.A0D(gj2.A02)).A00()) {
                    AbstractC93754aD.A14(gj2.A00);
                    C4A5 c4a5A032 = C1CO.A03();
                    C1DO c1do4 = C1DO.A0A;
                    long jA0A = C18N.A0A(c1do4, c4a5A032, 72624546901657231L);
                    if (jA0A != 0) {
                        if (jA0A != 1) {
                            if (jA0A != 2) {
                                if (abstractC38141kxA0G3 != null && ConstantsKt.CAMERA_ID_BACK.equals(C0FA.A0J(abstractC38141kxA0G3.A0G("m_f"), null))) {
                                    return;
                                }
                                c0m42.get();
                                String strA0032 = C126325wx.A00(abstractC38141kx);
                                C4BJ c4bj2 = this.A01;
                                boolean zBYw2 = c4bj2.BYw();
                                if (NotificationType.A3h.A00(str16)) {
                                    z = true;
                                    A01().A07(i2, "pre_reg_push_check");
                                    if (c02p != A00()) {
                                    }
                                    C5H5 c5h522 = this.A0g;
                                    strA00 = c5h522.A00();
                                    C24750yX.A0C(strA00);
                                    A01().A07(i2, "push_receiver_check");
                                    if (strA00.length() == 0) {
                                    }
                                }
                            }
                        }
                    } else if (!((GKB) C273418w.A0D(gj2.A04)).A01()) {
                        C48c c48cA0A = C273418w.A0A(gj2.A01);
                        c48cA0A.Ck8(GJ2.A09, 0);
                        c48cA0A.CkB(GJ2.A0A, 0L);
                        C18N.A1I(c48cA0A, GJ2.A08, false);
                        boolean zA1V = C18N.A1V(c1do4, GJ2.A00(gj2), 36311148177984302L);
                        boolean zA1V2 = C18N.A1V(c1do4, GJ2.A00(gj2), 36320485428511145L);
                        boolean zA1V3 = C18N.A1V(c1do4, GJ2.A00(gj2), 36320485429297583L);
                        if (!zA1V) {
                            if (!zA1V2) {
                            }
                        }
                    }
                }
                str8 = "fbm_inbox_enabled";
            } else {
                c126345wzA02.A02("is_fb4a_and_message_push_enabled", null);
                str7 = "FB4A notification setting is off";
            }
            A05(pushProperty, str7);
            return;
        }
        str8 = "is_paa_product";
        c126345wzA02.A02(str8, null);
    }

    @Override // p000X.InterfaceC164297lu
    public /* synthetic */ boolean CjR() {
        return false;
    }
}
