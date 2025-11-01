package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.launcher.activity.AiBotImmersivePickerWithPreviewFragmentActivity;
import com.facebook.messaging.aibot.launcher.activity.AiBotImmersiveThreadActivity;
import com.facebook.messaging.analytics.perf.MessagingInteractionStateManager;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.IntentOpenThread;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchEnd;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchStart;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.IntentHandled;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.OnIntentOpenThreadList;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3uC */
/* loaded from: classes3.dex */
public final class C83493uC {
    public InterfaceC76673fl A00;
    public final C0M4 A0C = new C271918d((InterfaceC76673fl) null, 67054);
    public final C0M4 A0G = new C271818c(3);
    public final C0M4 A0F = new C271818c(65777);
    public final C0M4 A03 = new C271818c(67861);
    public final C0M4 A0K = new C271918d((InterfaceC76673fl) null, 65552);
    public final C0M4 A0H = new C271918d((InterfaceC76673fl) null, 82949);
    public final C0M4 A0S = new C271818c(66918);
    public final C0M4 A0B = new C271818c(82986);
    public final C0M4 A0V = new C271818c(66920);
    public final C0M4 A0T = new C271818c(66919);
    public final C0M4 A0A = new C271818c(67820);
    public final C0M4 A0Q = new C271918d((InterfaceC76673fl) null, 100080);
    public final C0M4 A0R = new C271918d((InterfaceC76673fl) null, 67794);
    public final C0M4 A0U = new C271918d((InterfaceC76673fl) null, 147626);
    public final C0M4 A08 = new C271918d((InterfaceC76673fl) null, 101281);
    public final C0M4 A09 = new C271918d((InterfaceC76673fl) null, 101282);
    public final C0M4 A0W = new C271818c(65750);
    public final C0M4 A0X = new C271918d((InterfaceC76673fl) null, 32884);
    public final C0M4 A0P = new C271918d((InterfaceC76673fl) null, 32885);
    public final C0M4 A0I = new C271918d((InterfaceC76673fl) null, 65802);
    public final C0M4 A05 = new C271918d((InterfaceC76673fl) null, 83048);
    public final C0M4 A06 = new C271918d((InterfaceC76673fl) null, 83072);
    public final C0M4 A0M = new C271918d((InterfaceC76673fl) null, 100503);
    public final C0M4 A04 = new C271818c(68682);
    public final C0M4 A0J = new C271918d((InterfaceC76673fl) null, 100209);
    public final C0M4 A0E = new C271818c(66946);
    public final C0M4 A0Z = new C271818c(68118);
    public final C0M4 A0Y = new C271918d((InterfaceC76673fl) null, 100098);
    public final C0M4 A01 = new C271918d((InterfaceC76673fl) null, 67037);
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 100091);
    public final C0M4 A0N = new C271818c(68129);
    public final C0M4 A0a = new C271818c(100507);
    public final C0M4 A0O = new C271818c(65727);
    public final C0M4 A0D = new C271818c(69438);
    public final C0M4 A07 = new C271818c(65663);
    public final C0M4 A0L = new C271918d((InterfaceC76673fl) null, 99091);

    public C83493uC(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public static NavigationTrigger A00(Intent intent, NavigationTrigger navigationTrigger) {
        return NavigationTrigger.A02(AbstractC92494Uk.A00(intent.getExtras(), navigationTrigger), navigationTrigger.A05, navigationTrigger.A08, navigationTrigger.A07, navigationTrigger.A06, navigationTrigger.A00, navigationTrigger.A09);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v5, types: [com.google.common.util.concurrent.SettableFuture, java.lang.Object] */
    public static ListenableFuture A01(final Context context, final Intent intent, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, NavigationTrigger navigationTrigger2, MessageDeepLinkInfo messageDeepLinkInfo, ThreadViewMessagesInitParams threadViewMessagesInitParams, final C83493uC c83493uC, String str) {
        Intent intentA00;
        Parcelable parcelable;
        int i;
        C1FJ c1fjA06;
        Activity activity;
        C02M.A05("IntentHandlerDelegateImpl.openThreadAsActivity", 1461797463);
        try {
            if (intent.hasExtra("notification_id")) {
                String strA00 = ECE.A00(622);
                if (intent.hasExtra(strA00)) {
                    ((AnonymousClass531) c83493uC.A0C.get()).A09(intent.getStringExtra(strA00), intent.getIntExtra("notification_id", -1));
                }
            }
            boolean z = intent.getBooleanExtra("modify_backstack_override", true);
            boolean booleanExtra = intent.getBooleanExtra("disable_composer", false);
            boolean booleanExtra2 = intent.getBooleanExtra("use_thread_transition", false);
            if (z) {
                Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
                intent2.setFlags(67108864);
                intent2.putExtra("thread_key", threadKey);
                intent2.setExtrasClassLoader(MainActivity.class.getClassLoader());
                intentA00 = intent2;
            } else {
                intentA00 = ((C135486Wt) c83493uC.A0I.get()).A00(context, threadKey);
            }
            intentA00.putExtra("trigger", str);
            if (booleanExtra2 && (activity = (Activity) AnonymousClass039.A00(context, Activity.class)) != null) {
                activity.overridePendingTransition(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f010070);
            }
            ?? r12 = "thread_view_messages_init_params";
            intentA00.putExtra("thread_view_messages_init_params", threadViewMessagesInitParams);
            try {
                r12 = navigationTrigger2;
                intentA00.putExtra("extra_thread_view_source", intent.getSerializableExtra("extra_thread_view_source"));
                intentA00.putExtra("notification_type", intent.getSerializableExtra("notification_type"));
                parcelable = r12;
            } catch (Exception e) {
                ?? A0k = AnonymousClass001.A0k();
                A0k.append("incomingIntent is: ");
                A0k.append(intent);
                A0k.append(", trigger is:");
                A0k.append(str);
                A0k.append(", trigger2 is:");
                A0k.append(navigationTrigger);
                A0k.append(", entryPoint is:");
                A0k.append(r12);
                C18N.A0I(c83493uC.A0O).softReport("IntentHandlerDelegateImpl", A0k.toString(), e);
                parcelable = r12;
            }
            intentA00.putExtra("extra_thread_view_message_to_show", messageDeepLinkInfo);
            intentA00.putExtra("clear_montage_composition", intent.getBooleanExtra("clear_montage_composition", false));
            intentA00.putExtra("thread_view_cowatch_launcher_params", intent.getParcelableExtra("thread_view_cowatch_launcher_params"));
            intentA00.putExtra("cowatch_launcher_params_json", intent.getStringExtra("cowatch_launcher_params_json"));
            intentA00.putExtra("extra_thread_view_source_string", intent.getStringExtra("extra_thread_view_source_string"));
            intentA00.putExtra("thread_view_open_cowatch_dialog", intent.getBooleanExtra("thread_view_open_cowatch_dialog", false));
            if (navigationTrigger != null) {
                intentA00.putExtra("trigger2", navigationTrigger);
            }
            if (navigationTrigger2 != null) {
                intentA00.putExtra("entrypoint", parcelable);
            }
            intentA00.putExtra("thread_settings_page_id", intent.getIntExtra("thread_settings_page_id", 0));
            intentA00.putExtra("show_add_members_page", intent.getBooleanExtra("show_add_members_page", false));
            intentA00.putExtra("show_turn_on_show_carrier_message", intent.getBooleanExtra("show_turn_on_show_carrier_message", false));
            intentA00.putExtra("recurring_notification", intent.getStringExtra("recurring_notification"));
            intentA00.putExtra("topic", intent.getStringExtra("topic"));
            intentA00.putExtra("cadence", intent.getStringExtra("cadence"));
            intentA00.putExtra("error", intent.getStringExtra("error"));
            intentA00.putExtra("launch_thread_view_as_activity", intent.getBooleanExtra("launch_thread_view_as_activity", false));
            intentA00.putExtra("broadcast_channel_membership_milestone_number", intent.getIntExtra("broadcast_channel_membership_milestone_number", 0));
            if (intent.getStringExtra("app_id") != null) {
                AbstractC76803hP.A0N(intent, intentA00, "app_id");
            }
            if (intent.getStringExtra("ref") != null) {
                AbstractC76803hP.A0N(intent, intentA00, "ref");
            }
            if (intent.getStringExtra("mm_user_ref") != null) {
                AbstractC76803hP.A0N(intent, intentA00, "mm_user_ref");
            }
            if (intent.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE) != null) {
                AbstractC76803hP.A0N(intent, intentA00, Property.SYMBOL_Z_ORDER_SOURCE);
            }
            if (intent.getStringExtra("partner_token") != null) {
                AbstractC76803hP.A0N(intent, intentA00, "partner_token");
            }
            if (intent.getBooleanExtra("open_page_pre_call_bottom_sheet", false)) {
                intentA00.putExtra("open_page_pre_call_bottom_sheet", true);
                AbstractC76803hP.A0N(intent, intentA00, "page_pre_call_ad_id");
            }
            if (booleanExtra) {
                intentA00.putExtra("disable_composer", true);
            }
            Integer num = C0RG.A00;
            A03(intent, fbUserSession, threadKey, c83493uC, num);
            String stringExtra = intent.getStringExtra("communityID");
            if (!TextUtils.isEmpty(stringExtra) && intent.getBooleanExtra("from_notification", false)) {
                CommunityMessagingLoggerModel communityMessagingLoggerModel = (CommunityMessagingLoggerModel) intent.getParcelableExtra("logger");
                if (communityMessagingLoggerModel == null) {
                    communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, stringExtra, null, C18O.A0g(threadKey), null, "notification", "messenger", C18M.A00(248), null, null, null);
                }
                ((C22724AqU) c83493uC.A05.get()).A03(communityMessagingLoggerModel);
                CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) intent.getParcelableExtra(AbstractC93724aA.A00(427));
                if (communityMessagingNotificationsLoggerModel != null) {
                    C5JW.A00((C5JW) c83493uC.A06.get(), communityMessagingNotificationsLoggerModel);
                }
            }
            C0M4 c0m4 = c83493uC.A0H;
            c0m4.get();
            if (C140996id.A02(fbUserSession)) {
                final ?? settableFuture = new SettableFuture();
                C140996id c140996id = (C140996id) c0m4.get();
                final Intent intent3 = intentA00;
                Function0 function0 = new Function0() { // from class: X.4YC
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        C83493uC c83493uC2 = c83493uC;
                        Context context2 = context;
                        Intent intent4 = intent;
                        Intent intent5 = intent3;
                        SettableFuture settableFuture2 = settableFuture;
                        C1E6.A0D(new ED8(settableFuture2, c83493uC2, 71), c83493uC2.A06(context2, intent4, intent5));
                        return null;
                    }
                };
                C24750yX.A0G(context, 0);
                C24750yX.A0G(fbUserSession, 1);
                C140996id.A01(fbUserSession, c140996id, threadKey, new C22549AnT(19, function0, context, intentA00));
                i = -748885357;
                c1fjA06 = settableFuture;
            } else {
                if (intent.getBooleanExtra("from_notification", false)) {
                    C25W.A00(fbUserSession, context);
                    C25W.A02(new IntentOpenThread(threadKey));
                }
                C1ON.A00().Cjl(new IntentHandled(C0RG.A01, num));
                boolean zEquals = C52N.A00(C0RG.A0f).equals(str);
                if (zEquals) {
                    c83493uC.A08.get();
                    C24750yX.A0G(fbUserSession, 0);
                    long j = threadKey.A05;
                    String str2 = threadViewMessagesInitParams.A0J;
                    if (str2 != null) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "m_dot_me_jwt_link_click");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A6X("user_id", Long.valueOf(j));
                            c62112rgA0A.A6X("page_id", Long.valueOf(threadKey.A02));
                            c62112rgA0A.A7f("jwt_token", str2);
                            c62112rgA0A.Beo();
                        }
                    }
                    C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(((C33713FuN) c83493uC.A09.get()).A00), C18M.A00(1514));
                    if (c62112rgA0A2.isSampled()) {
                        C4OU c4ou = new C4OU();
                        String strValueOf = String.valueOf(threadKey.A02);
                        c4ou.A07("id", strValueOf);
                        c62112rgA0A2.A7h(c4ou, "page");
                        C4OW c4ow = new C4OW();
                        c4ow.A03("is_logged_in", true);
                        c4ow.A07("id", String.valueOf(j));
                        C4OV c4ov = new C4OV();
                        c4ov.A03("is_onsite", true);
                        c4ov.A01(MKG.ANDROID, "platform");
                        PlatformRefParams platformRefParams = threadViewMessagesInitParams.A04;
                        c4ov.A07("ref_param", platformRefParams != null ? platformRefParams.A00 : null);
                        C4OU c4ou2 = new C4OU();
                        c4ou2.A07("id", strValueOf);
                        c62112rgA0A2.A7h(c4ou2, "page");
                        c62112rgA0A2.A7h(c4ow, "user");
                        c62112rgA0A2.A7h(c4ov, "request");
                        c62112rgA0A2.Beo();
                    }
                }
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324595711629027L) && zEquals) {
                    PlatformRefParams platformRefParams2 = threadViewMessagesInitParams.A04;
                    String str3 = platformRefParams2 != null ? platformRefParams2.A00 : null;
                    C48c c48cA0V = C18P.A0V(c83493uC.A07);
                    c48cA0V.CkF(C18O.A0K(C1DM.A46.A06("m_dot_me_ref_param"), threadKey.toString()), str3);
                    c48cA0V.commit();
                }
                i = 1648690439;
                c1fjA06 = c83493uC.A06(context, intent, intentA00);
            }
            C02M.A00(i);
            return c1fjA06;
        } catch (Throwable th) {
            C02M.A00(824099239);
            throw th;
        }
    }

    public static ListenableFuture A02(Context context, Intent intent, C83493uC c83493uC, String str, String str2, String str3) {
        Intent intentA05 = AbstractC76803hP.A05(context, intent);
        AbstractC76803hP.A0P(intentA05, str, str2);
        intentA05.putExtra("open_channel_list", true);
        if (str3 != null) {
            intentA05.putExtra(AbstractC22351AkC.A00(70), str3);
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intentA05.putExtras(extras);
        }
        return c83493uC.A06(context, intent, intentA05);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01b9 A[PHI: r7
      0x01b9: PHI (r7v2 int) = (r7v1 int), (r7v4 int), (r7v5 int) binds: [B:156:0x019d, B:158:0x01aa, B:160:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(Intent intent, FbUserSession fbUserSession, ThreadKey threadKey, C83493uC c83493uC, Integer num) {
        Long lValueOf;
        int iHashCode;
        String str;
        C81163pn c81163pn;
        String str2;
        String str3 = intent.getBooleanExtra("from_notification", false) ? "notification" : intent.getBooleanExtra("from_shortcut", false) ? "shortcut" : intent.getBooleanExtra("is_diode", false) ? "diode" : "android_external";
        if (threadKey != null) {
            ((C4H1) C272118f.A01(32951)).A01(threadKey, "navigate to thread from notification");
            C35211fZ c35211fZ = (C35211fZ) c83493uC.A0R.get();
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(num, 3);
            HashMap map = new HashMap();
            String strA0z = threadKey.A0z();
            C24750yX.A0C(strA0z);
            String strValueOf = String.valueOf(C0RG.A01 == num);
            String strValueOf2 = String.valueOf(C0RG.A0C == num);
            map.put("thread_key", strA0z);
            map.put("use_chat_head", strValueOf);
            map.put("use_bubble", strValueOf2);
            C35221fa c35221fa = c35211fZ.A02;
            c35221fa.A06("thread_key", strA0z);
            c35221fa.A06("use_chat_head", strValueOf);
            c35221fa.A06("use_bubble", strValueOf2);
            if (!"notification".equals(str3)) {
                str2 = "shortcut".equals(str3) ? ThreadKey.A0u(threadKey) ? "tap_sms_shortcut" : "tap_shortcut" : "tap_system_tray_notification";
                lValueOf = null;
                c35211fZ.A01.A08(null, fbUserSession, str3, AbstractC140986ic.A00(threadKey, null, null, null), "app", map);
                c81163pn = c35211fZ.A03.A00;
                if (c81163pn != null) {
                    c81163pn.A04(str3);
                    c81163pn.A03(AbstractC140986ic.A00(threadKey, null, null, null));
                }
                if (intent.getBooleanExtra("is_message_request", false)) {
                    ((GQQ) c83493uC.A0Q.get()).A03(EnumC28011By.A0S, threadKey, "notification", String.valueOf(threadKey.A02));
                }
            }
            c35211fZ.A01.A0C(fbUserSession, str2);
            c35221fa.A07("click_point", str2);
            lValueOf = null;
            c35211fZ.A01.A08(null, fbUserSession, str3, AbstractC140986ic.A00(threadKey, null, null, null), "app", map);
            c81163pn = c35211fZ.A03.A00;
            if (c81163pn != null) {
            }
            if (intent.getBooleanExtra("is_message_request", false)) {
            }
        } else {
            C35211fZ c35211fZ2 = (C35211fZ) c83493uC.A0R.get();
            C24750yX.A0G(fbUserSession, 0);
            lValueOf = null;
            c35211fZ2.A06(fbUserSession, str3, "thread_list", null);
            c35211fZ2.A02.A09(str3, "external_referrer");
        }
        if (intent.hasExtra("extra_monotonic_start_timestamp_ms")) {
            long longExtra = intent.getLongExtra("extra_monotonic_start_timestamp_ms", -1L);
            if (longExtra >= 0) {
                ((C0Js) c83493uC.A0W.get()).now();
                lValueOf = Long.valueOf(longExtra);
            }
        }
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c83493uC.A0S.get();
        String strA0z2 = threadKey != null ? threadKey.A0z() : null;
        C24750yX.A0G(num, 2);
        if (strA0z2 != null) {
            iHashCode = strA0z2.hashCode();
            MessagingInteractionStateManager messagingInteractionStateManager = (MessagingInteractionStateManager) messagingPerformanceLogger.A0I.A00.get();
            long jLongValue = lValueOf != null ? lValueOf.longValue() : messagingPerformanceLogger.A01;
            MessagingInteractionStateManager.A00(messagingInteractionStateManager, 5505034, iHashCode);
            messagingInteractionStateManager.A01.markerStart(5505034, iHashCode, jLongValue, TimeUnit.MILLISECONDS);
            MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505034, iHashCode, Property.SYMBOL_Z_ORDER_SOURCE, str3);
            MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505034, iHashCode, "navigation_surface", AbstractC83883v5.A00(num));
            if (messagingPerformanceLogger.A0t()) {
                str = "cold_start";
            } else if (messagingPerformanceLogger.A0u()) {
                str = "luke_warm_start";
            } else {
                if (MessagingPerformanceLogger.A0N(messagingPerformanceLogger)) {
                    str = "warm_start";
                }
                if (messagingPerformanceLogger.A0t()) {
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerStart(5505175);
                }
            }
            MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505034, iHashCode, str, true);
            if (messagingPerformanceLogger.A0t()) {
            }
        } else {
            iHashCode = 0;
        }
        int i = 5505027;
        if (!MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5505027)) {
            i = 5505028;
            if (!MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5505028)) {
                i = 5505026;
                if (MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5505026)) {
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(i, Property.SYMBOL_Z_ORDER_SOURCE, str3);
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(i, "navigation_surface", AbstractC83883v5.A00(num));
                }
            }
        }
        if (MessagingPerformanceLogger.A09(messagingPerformanceLogger).isMarkerOn(5537534)) {
            MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5537534, Property.SYMBOL_Z_ORDER_SOURCE, str3);
            MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5537534, "navigation_surface", AbstractC83883v5.A00(num));
        }
        messagingPerformanceLogger.A00 = iHashCode;
        MessagingPerformanceLogger.A0G(messagingPerformanceLogger);
        Object obj = c83493uC.A0T.get();
        intent.getAction();
        synchronized (obj) {
        }
        Object obj2 = c83493uC.A0V.get();
        intent.getAction();
        synchronized (obj2) {
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("navigation_surface", AbstractC83883v5.A00(num));
        builder.put(Property.SYMBOL_Z_ORDER_SOURCE, str3);
        builder.build();
        C1WL c1wl = (C1WL) c83493uC.A0A.get();
        Iterator it = AbstractC12100Xa.A0e(c1wl.A0C, c1wl.A0B).iterator();
        while (it.hasNext()) {
            ((AbstractC63092tJ) it.next()).A0V(Property.SYMBOL_Z_ORDER_SOURCE, str3);
        }
        ((AbstractC63092tJ) c1wl.A04.A00.get()).A0V(Property.SYMBOL_Z_ORDER_SOURCE, str3);
    }

    private boolean A04(Intent intent, ThreadKey threadKey) {
        return intent.getBooleanExtra("from_shortcut", false) && ((C113995Wk) this.A0a.get()).A03(threadKey);
    }

    public C1FJ A05(Context context, Intent intent) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getCallingActivity() != null) {
                ((C06I) this.A0G.get()).A02().A0A(activity, intent, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            }
            return new C1FJ(AnonymousClass001.A0K());
        }
        intent.setFlags(intent.getFlags() | 268435456);
        ((C06I) this.A0G.get()).A02().A0B(context, intent);
        return new C1FJ(AnonymousClass001.A0K());
    }

    public C1FJ A06(Context context, Intent intent, Intent intent2) {
        boolean z = false;
        HashSet hashSet = new HashSet();
        hashSet.addAll(Arrays.asList("extra_account_switch_redirect_source", "extra_account_switch_target_uid", "focus_compose", "from_notification", "show_inbox", "note_id", "note_notification_type", "note_creators", "send_as_message_entry_point", "extra_tracking_codes", "workchat_share_extension", "show_composer", "silent_switch_account", "composer_start_voice_recording"));
        if (intent.hasExtra("open_camera")) {
            hashSet.add("open_camera");
        }
        if (intent.hasExtra("create_prompt")) {
            hashSet.add("create_prompt");
        }
        if (intent.hasExtra("create_poll")) {
            hashSet.add("create_poll");
        }
        if (intent.hasExtra("fb_messaging_surface_hierarchy")) {
            hashSet.add("fb_messaging_surface_hierarchy");
        }
        if (intent.hasExtra("block_id")) {
            hashSet.add("block_id");
            if (intent.hasExtra("block_entry_point")) {
                hashSet.add("block_entry_point");
            }
            if (intent.hasExtra("block_source")) {
                hashSet.add("block_source");
            }
        }
        if (intent.hasExtra("thread_type")) {
            hashSet.add("thread_type");
        }
        if (intent.hasExtra("extra_thread_view_params")) {
            hashSet.add("extra_thread_view_params");
        }
        if (intent.hasExtra("jewel_dedup_id")) {
            hashSet.add("jewel_dedup_id");
        }
        if (intent.hasExtra("composer_initial_text")) {
            hashSet.add("composer_initial_text");
        }
        if (intent.hasExtra("open_page_pre_call_bottom_sheet")) {
            hashSet.add("open_page_pre_call_bottom_sheet");
        }
        if (intent.hasExtra("page_pre_call_ad_id")) {
            hashSet.add("page_pre_call_ad_id");
        }
        if (intent.hasExtra("show_qr_code_error_dialog")) {
            hashSet.add("show_qr_code_error_dialog");
        }
        if (intent.hasExtra("hash")) {
            hashSet.add("hash");
        }
        if (intent.hasExtra("open_inbox_drawer_folder")) {
            hashSet.add("open_inbox_drawer_folder");
        }
        if (intent.hasExtra("EXTRA_OPEN_MARKETPLACE_FOLDER")) {
            hashSet.add("EXTRA_OPEN_MARKETPLACE_FOLDER");
        }
        if (intent.hasExtra("launch_audio_vm_bottom_sheet")) {
            hashSet.add("launch_audio_vm_bottom_sheet");
        }
        if (intent.hasExtra("send_default_reply_message")) {
            hashSet.add("send_default_reply_message");
        }
        if (intent.hasExtra("default_reply_message_text")) {
            hashSet.add("default_reply_message_text");
        }
        if (intent.hasExtra("is_caller_for_unanswered_call")) {
            hashSet.add("is_caller_for_unanswered_call");
        }
        if (intent.hasExtra("open_keyboard_for_custom_message")) {
            hashSet.add("open_keyboard_for_custom_message");
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C0M4 c0m4 = this.A0X;
        c0m4.get();
        if (C83923vA.A01(intent)) {
            z = true;
            hashSet.add("intent_auth_type_extra_key");
        } else {
            c0m4.get();
            if (C83923vA.A02(intent) || C83933vB.A01(intent) || ((C83943vC) this.A0P.get()).A00(null, intent)) {
                z = true;
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null && !hashSet.isEmpty()) {
            Iterator it = new ArrayList(extras.keySet()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!hashSet.contains(str)) {
                    extras.remove(str);
                }
            }
            intent2.putExtras(extras);
        }
        if (z) {
            intent2.setData(intent.getData());
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getCallingActivity() != null) {
                ((C06I) this.A0G.get()).A06().A0A(activity, intent2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            }
            return new C1FJ(true);
        }
        intent2.setFlags(intent2.getFlags() | 268435456);
        ((C06I) this.A0G.get()).A06().A0B(context, intent2);
        return new C1FJ(true);
    }

    public ListenableFuture A07(Context context, Intent intent) {
        Intent intentA05 = AbstractC76803hP.A05(context, intent);
        Uri data = intent.getData();
        if (data != null) {
            List<String> pathSegments = data.getPathSegments();
            String str = pathSegments.size() != 1 ? "" : (String) C18N.A0p(pathSegments);
            String queryParameter = data.getQueryParameter("ref");
            String queryParameter2 = data.getQueryParameter("cadence");
            String queryParameter3 = data.getQueryParameter("topic");
            String queryParameter4 = data.getQueryParameter("app_id");
            String queryParameter5 = data.getQueryParameter("mm_user_ref");
            String queryParameter6 = data.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
            intentA05.putExtra("topic", queryParameter3);
            intentA05.putExtra("cadence", queryParameter2);
            intentA05.putExtra("recurring_notification", str);
            intentA05.putExtra("app_id", queryParameter4);
            intentA05.putExtra("ref", queryParameter);
            intentA05.putExtra("mm_user_ref", queryParameter5);
            intentA05.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, queryParameter6);
        }
        if (intent.getExtras() != null) {
            intentA05.putExtras(intent.getExtras());
        }
        return A06(context, intent, intentA05);
    }

    public ListenableFuture A08(Context context, Intent intent) {
        C0M4 c0m4;
        C179708cY c179708cY;
        String strA00;
        Intent intentA05 = AbstractC76803hP.A05(context, intent);
        boolean booleanExtra = intent.getBooleanExtra("is_msgr_channels_direct_invite", false);
        boolean booleanExtra2 = intent.getBooleanExtra("is_msgr_channels_new_channel_notif", false);
        String strA002 = ECE.A00(155);
        String stringExtra = intent.getStringExtra(strA002);
        if (booleanExtra || booleanExtra2) {
            intentA05.putExtra("is_msgr_channels_direct_invite", booleanExtra);
            intentA05.putExtra("is_msgr_channels_new_channel_notif", booleanExtra2);
            AbstractC76803hP.A0N(intent, intentA05, "thread_key");
            c0m4 = this.A0N;
            c179708cY = (C179708cY) c0m4.get();
            strA00 = "invite_notif";
        } else {
            C0Js c0Js = (C0Js) C272118f.A01(65750);
            intentA05.putExtra("is_group_invite_link", true);
            intentA05.putExtra("group_invite_link_open_ts", c0Js.now());
            intentA05.putExtra(strA002, stringExtra);
            c0m4 = this.A0N;
            c179708cY = (C179708cY) c0m4.get();
            strA00 = AbstractC22351AkC.A00(157);
        }
        c179708cY.A0A(strA00);
        C179708cY c179708cY2 = (C179708cY) c0m4.get();
        C179708cY.A00(c179708cY2).markerStart(947008942, true);
        C179708cY.A00(c179708cY2).markerAnnotate(947008942, "entry_point", AbstractC33249FmP.A00(intentA05).mValue);
        return A06(context, intent, intentA05);
    }

    public ListenableFuture A09(Context context, Intent intent) {
        intent.getBooleanExtra("is_from_fb4a", false);
        intent.getStringExtra("fb_app_switch_to_messenger_qpl_join_id");
        C1ON.A00().Cjl(new OnIntentOpenThreadList("received_intent_open_thread_list"));
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        Integer num = C0RG.A00;
        A03(intent, fbUserSessionA06, null, this, num);
        C1ON.A00().Cjl(new IntentHandled(num, num));
        return A0B(context, intent, null, num);
    }

    public ListenableFuture A0A(Context context, Intent intent, Bundle bundle, int i) {
        Intent intentA0E = C18N.A0E(context, MainActivity.class);
        if (bundle != null) {
            intentA0E.putExtras(bundle);
        }
        intentA0E.setFlags(i);
        return A06(context, intent, intentA0E);
    }

    public ListenableFuture A0B(Context context, Intent intent, Bundle bundle, Integer num) {
        Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
        intent2.setExtrasClassLoader(MainActivity.class.getClassLoader());
        intent2.setData(intent.getData());
        AbstractC83903v8.A00(intent2, num, "EXTRA_SAVED_TAB");
        if (bundle != null) {
            intent2.putExtras(bundle);
        }
        return A06(context, intent, intent2);
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x042e A[Catch: all -> 0x04f1, TryCatch #0 {all -> 0x04f1, blocks: (B:161:0x0008, B:163:0x003a, B:165:0x0044, B:167:0x006f, B:168:0x0073, B:169:0x007b, B:175:0x009d, B:177:0x00a3, B:181:0x00ac, B:183:0x00b2, B:186:0x00bb, B:187:0x00c8, B:190:0x00d3, B:194:0x00de, B:195:0x00f2, B:197:0x00fb, B:200:0x0105, B:202:0x0116, B:204:0x0132, B:206:0x0138, B:207:0x014c, B:208:0x015b, B:209:0x0162, B:210:0x016a, B:212:0x016e, B:213:0x016f, B:214:0x0177, B:215:0x0178, B:216:0x0179, B:218:0x0185, B:219:0x0189, B:221:0x01cc, B:223:0x01d2, B:225:0x01da, B:227:0x01e0, B:231:0x01ed, B:233:0x01f5, B:240:0x020e, B:238:0x0206, B:241:0x0288, B:243:0x029b, B:245:0x029f, B:247:0x02a9, B:252:0x02b1, B:254:0x02bf, B:256:0x02c5, B:257:0x02e9, B:259:0x02fa, B:261:0x0308, B:263:0x0322, B:265:0x032e, B:270:0x033c, B:272:0x0346, B:276:0x0359, B:278:0x0370, B:286:0x03ff, B:287:0x0408, B:285:0x03f3, B:279:0x038c, B:281:0x0392, B:282:0x03d2, B:273:0x034b, B:275:0x0353, B:288:0x042e, B:290:0x043f, B:292:0x0459, B:293:0x045d, B:295:0x0473, B:296:0x0492, B:298:0x04a6, B:299:0x04b0, B:301:0x04c4, B:302:0x04ce, B:228:0x01e7, B:309:0x04f0, B:174:0x008f, B:172:0x0088, B:211:0x016b), top: B:313:0x0008, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A0C(Context context, Intent intent, final ThreadKey threadKey) {
        NavigationTrigger navigationTriggerA00;
        boolean z;
        ListenableFuture listenableFutureA01;
        int i;
        boolean z2;
        Intent intent2;
        C02M.A05("IntentHandlerDelegateImpl.openThreadWithThreadKey", 1435284584);
        try {
            C0M4 c0m4 = this.A0J;
            ThreadViewMessagesInitParams threadViewMessagesInitParamsA02 = ((C30193ECk) c0m4.get()).A02(context, intent, threadKey);
            String stringExtra = intent.getStringExtra("trigger");
            NavigationTrigger navigationTrigger = (NavigationTrigger) intent.getParcelableExtra("trigger2");
            NavigationTrigger navigationTrigger2 = (NavigationTrigger) intent.getParcelableExtra("entrypoint");
            if (navigationTrigger2 == null) {
                String stringExtra2 = intent.getStringExtra("extra_entry_point_base_tag");
                navigationTriggerA00 = null;
                if (stringExtra2 != null) {
                    String stringExtra3 = intent.getStringExtra("extra_entry_point_section_tag");
                    String stringExtra4 = intent.getStringExtra("extra_entry_point_extra_data");
                    boolean booleanExtra = intent.getBooleanExtra("extra_entry_point_is_legacy", false);
                    String stringExtra5 = intent.getStringExtra("extra_entry_point_messenger_entry_point_tag");
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("extra_entry_point_custom_tags");
                    navigationTriggerA00 = A00(intent, NavigationTrigger.A02(stringArrayListExtra != null ? ImmutableList.copyOf((Collection) stringArrayListExtra) : null, stringExtra2, stringExtra3, stringExtra4, NavigationTrigger.A07(stringExtra5), intent.getStringExtra("fb_messaging_surface_hierarchy"), booleanExtra));
                }
            } else {
                navigationTriggerA00 = A00(intent, navigationTrigger2);
            }
            String queryParameter = AbstractC29281Ij.A0A(intent.getStringExtra("extra_launch_uri")) ? null : C0C4.A04(intent.getStringExtra("extra_launch_uri")).getQueryParameter("messenger_discovery_entry_point");
            if (AbstractC29281Ij.A0A(stringExtra) && !AbstractC29281Ij.A0A(queryParameter)) {
                stringExtra = queryParameter;
            }
            if (navigationTriggerA00 == null && !AbstractC29281Ij.A0A(queryParameter)) {
                navigationTriggerA00 = stringExtra == null ? null : A00(intent, NavigationTrigger.A02(null, stringExtra, null, null, NavigationTrigger.A07(queryParameter), null, true));
            }
            String stringExtra6 = intent.getStringExtra("fb_messaging_attribution_logging_entrypoint");
            if (navigationTriggerA00 == null && navigationTrigger == null && !AbstractC29281Ij.A0A(stringExtra6)) {
                navigationTriggerA00 = stringExtra6 == null ? null : A00(intent, NavigationTrigger.A02(null, stringExtra6, null, null, null, null, true));
            }
            boolean z3 = false;
            z3 = false;
            if (!"shortcut".equals(stringExtra)) {
                z = intent.getBooleanExtra("from_shortcut", false);
            }
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            if (z) {
                this.A0U.get();
                C24750yX.A0G(fbUserSessionA06, 0);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(507));
                if (c62112rgA0A.isSampled()) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    if (threadKey != null) {
                        mapA0w.put("thread_id", threadKey.A0y());
                        mapA0w.put("thread_type", threadKey.A06.name());
                    }
                    c62112rgA0A.A7f("event", "thread_shortcut_entered");
                    c62112rgA0A.A6Z("extra", mapA0w);
                    c62112rgA0A.Beo();
                }
                intent.putExtra("extra_thread_view_source", EnumC28021Bz.A0o);
            }
            synchronized (((C1NX) this.A0T.get())) {
                C24750yX.A0G(threadKey, 0);
            }
            synchronized (((C83893v6) this.A0V.get())) {
            }
            C1WL c1wl = (C1WL) this.A0A.get();
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            c1wl.A00(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552)), "intent_tread_view");
            C31621Vq c31621Vq = (C31621Vq) c1wl.A09.A00.get();
            final int i2 = 1;
            c31621Vq.A00 = true;
            c31621Vq.A0I("intent_open_thread");
            C31601Vo c31601Vo = (C31601Vo) c1wl.A01.A00.get();
            c31601Vo.A01 = true;
            c31601Vo.A0I("intent_open_thread");
            MessageDeepLinkInfo messageDeepLinkInfo = (MessageDeepLinkInfo) intent.getParcelableExtra("extra_thread_view_message_to_show");
            String stringExtra7 = intent.getStringExtra("hash");
            if (stringExtra7 == null || stringExtra7.isEmpty() || stringExtra7.length() > 20) {
                ThreadViewMessagesInitParams threadViewMessagesInitParamsA022 = ((C30193ECk) c0m4.get()).A02(context, intent, threadKey);
                boolean z4 = true;
                if (!intent.getBooleanExtra("prefer_chat_if_possible", true) || threadViewMessagesInitParamsA022.A0F != null || (!Platform.stringIsNullOrEmpty(threadViewMessagesInitParamsA022.A0E)) || threadViewMessagesInitParamsA022.A08 != null) {
                    z4 = false;
                }
                if (z4) {
                    C0M4 c0m42 = this.A01;
                    if (((C48202Ak) c0m42.get()).A01()) {
                        if (A04(intent, threadKey)) {
                            Integer num = C0RG.A0C;
                            A03(intent, fbUserSessionA06, threadKey, this, num);
                            C1ON.A00().Cjl(new IntentHandled(C0RG.A01, num));
                            listenableFutureA01 = ((C34442GSc) this.A02.get()).A05(context, fbUserSessionA06, threadKey);
                            i = 87580524;
                        } else {
                            C126565xc c126565xc = (C126565xc) this.A0Y.get();
                            C24750yX.A0G(fbUserSessionA06, 0);
                            if (C126565xc.A00(threadKey, c126565xc)) {
                                final C4H1 c4h1 = (C4H1) C272118f.A01(32951);
                                Context applicationContext = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320601393152619L) ? context.getApplicationContext() : context;
                                C0M4 c0m43 = this.A0Z;
                                c0m43.get();
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342062607048881L)) {
                                    final int iHashCode = threadKey.A0z().hashCode();
                                    c4h1.A01(threadKey, "IntentHandlerDelegateImpl start parallel fetch");
                                    C25W.A02(new ThreadViewParallelFetchStart(iHashCode));
                                    C34251de.A03.A04(applicationContext, fbUserSessionA06, threadKey, new InterfaceC162417ih() { // from class: X.8s5
                                        @Override // p000X.InterfaceC162417ih
                                        public final void C5C() {
                                            int i3 = iHashCode;
                                            C4H1 c4h12 = c4h1;
                                            ThreadKey threadKey2 = threadKey;
                                            C25W.A01(null, new ThreadViewParallelFetchEnd(i3));
                                            c4h12.A01(threadKey2, "IntentHandlerDelegateImpl parallel fetch message list completed");
                                        }
                                    });
                                }
                                c0m43.get();
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342062607114418L)) {
                                    final int i3 = z3 ? 1 : 0;
                                    C34251de.A03.A05(applicationContext, fbUserSessionA06, threadKey, new InterfaceC162417ih(c4h1, threadKey, i3) { // from class: X.4NC

                                        /* renamed from: $t */
                                        public final int f359$t;
                                        public final Object A00;
                                        public final Object A01;

                                        {
                                            this.f359$t = i3;
                                            this.A00 = c4h1;
                                            this.A01 = threadKey;
                                        }

                                        @Override // p000X.InterfaceC162417ih
                                        public final void C5C() {
                                            ((C4H1) this.A00).A01((ThreadKey) this.A01, this.f359$t != 0 ? "IntentHandlerDelegateImpl parallel fetch composer completed" : "IntentHandlerDelegateImpl parallel fetch title bar completed");
                                        }
                                    });
                                }
                                c0m43.get();
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342062607179955L)) {
                                    C34251de.A03.A03(applicationContext, fbUserSessionA06, threadKey, new InterfaceC162417ih(c4h1, threadKey, i2) { // from class: X.4NC

                                        /* renamed from: $t */
                                        public final int f359$t;
                                        public final Object A00;
                                        public final Object A01;

                                        {
                                            this.f359$t = i2;
                                            this.A00 = c4h1;
                                            this.A01 = threadKey;
                                        }

                                        @Override // p000X.InterfaceC162417ih
                                        public final void C5C() {
                                            ((C4H1) this.A00).A01((ThreadKey) this.A01, this.f359$t != 0 ? "IntentHandlerDelegateImpl parallel fetch composer completed" : "IntentHandlerDelegateImpl parallel fetch title bar completed");
                                        }
                                    });
                                }
                            }
                            listenableFutureA01 = A01(context, intent, fbUserSessionA06, threadKey, navigationTrigger, navigationTriggerA00, messageDeepLinkInfo, threadViewMessagesInitParamsA02, this, stringExtra);
                            i = -818149128;
                        }
                    } else if (((Boolean) AbstractC272018e.A09(this.A00, 98399)).booleanValue() && ((L77) this.A0F.get()).A0B() && ((Activity) ((C24J) C273418w.A0D(((C24E) this.A03.get()).A00)).A00.get()) == null && !((C48202Ak) c0m42.get()).A01()) {
                        z2 = true;
                        if (intent.getBooleanExtra("from_shortcut", false)) {
                        }
                        if (!z2) {
                        }
                    } else {
                        z2 = false;
                        if (!z2) {
                            if (navigationTriggerA00 != null && !AbstractC29281Ij.A0A(navigationTriggerA00.A0A())) {
                                stringExtra = navigationTriggerA00.A0A();
                            } else if (intent.getBooleanExtra("is_from_fb4a", false)) {
                                stringExtra = AbstractC10760Rg.A0Z("is_from_fb4a_", stringExtra);
                            }
                            Integer num2 = C0RG.A01;
                            A03(intent, fbUserSessionA06, threadKey, this, num2);
                            C1ON.A00().Cjl(new IntentHandled(num2, num2));
                            if (ThreadKey.A0m(threadKey)) {
                                long j = threadKey.A04;
                                intent2 = new Intent(AnonymousClass000.A00(7));
                                intent2.putExtra("com.facebook.orca.chatheads.EXTRA_GROUP_THREAD_FBID", j);
                                intent2.putExtra("thread_view_messages_init_params", threadViewMessagesInitParamsA02);
                                intent2.putExtra("extra_thread_view_message_to_show", messageDeepLinkInfo);
                            } else if (ThreadKey.A0q(threadKey)) {
                                String string = Long.toString(threadKey.A02);
                                intent2 = new Intent(AnonymousClass000.A00(7));
                                intent2.putExtra(AnonymousClass000.A00(222), string);
                                intent2.putExtra("thread_view_messages_init_params", threadViewMessagesInitParamsA02);
                                intent2.putExtra("extra_thread_view_message_to_show", messageDeepLinkInfo);
                                AbstractC76803hP.A0O(intent, intent2, "fb_messaging_surface_hierarchy");
                                AbstractC76803hP.A0O(intent, intent2, "attribution_id_v2");
                                AbstractC76803hP.A0O(intent, intent2, "fb_messaging_initiating_app_id");
                                AbstractC76803hP.A0O(intent, intent2, "fb_messaging_attribution_logging_entrypoint");
                                AbstractC76803hP.A0O(intent, intent2, "fb_messaging_attribution_logging_post_id");
                                AbstractC76803hP.A0O(intent, intent2, "fb_messaging_attribution_logging_content_id");
                            } else {
                                intent2 = new Intent(AnonymousClass000.A00(7));
                                intent2.putExtra(ECE.A00(145), threadKey.toString());
                                intent2.putExtra("thread_view_messages_init_params", threadViewMessagesInitParamsA02);
                            }
                            if (stringExtra != null) {
                                intent2.putExtra(AnonymousClass000.A00(9), stringExtra);
                            } else {
                                intent2.putExtra(AnonymousClass000.A00(9), "from_notification");
                            }
                            intent2.putExtra(C18M.A00(168), ((FbUserSessionImpl) fbUserSessionA06).A00);
                            intent2.setClass(context, ChatHeadService.class);
                            ((C5Uq) this.A04.get()).A00(context, intent2);
                            listenableFutureA01 = AbstractC76803hP.A0E(true);
                            i = 813884629;
                        }
                    }
                }
            } else {
                Uri data = intent.getData();
                String queryParameter2 = data != null ? data.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE) : null;
                String queryParameter3 = data != null ? data.getQueryParameter("source_id") : null;
                if ((queryParameter2 == null || !queryParameter2.equals(AbstractC22351AkC.A00(701))) && (queryParameter3 == null || !queryParameter3.equals("8585216"))) {
                    z3 = true;
                }
                C1OB c1ob = (C1OB) C1C7.A03(this.A00, fbUserSessionA06, 16586);
                GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                graphQlQueryParamSet.A06("hash", stringExtra7);
                graphQlQueryParamSet.A04("should_send_admin_text", Boolean.valueOf(z3));
                C84803wu c84803wu = new C84803wu(I5Y.class, "ResolveQRLinkMutation", null, null, "fbandroid", 431949314, 0, 2981254146L, 2981254146L, false, true);
                ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
                C1E6.A0E(new C35957H8v(context, intent, fbUserSessionA06, threadKey, navigationTrigger, navigationTriggerA00, messageDeepLinkInfo, threadViewMessagesInitParamsA02, this, stringExtra7, stringExtra, (ExecutorService) C272118f.A01(16437)), c1ob.A06(new C99824lL(c84803wu)), (ExecutorService) C272118f.A01(16421));
                listenableFutureA01 = AbstractC76803hP.A0E(true);
                i = 1680914772;
            }
            C02M.A00(i);
            return listenableFutureA01;
        } catch (Throwable th) {
            C02M.A00(-683199577);
            throw th;
        }
    }

    public ListenableFuture A0D(Context context, Intent intent, ThreadKey threadKey, Long l) {
        Intent intentA0E;
        C272118f.A01(67762);
        if (C34781ei.A0Y(C1BN.A08(AbstractC76803hP.A0G(context)))) {
            String stringExtra = intent.getStringExtra("extra_thread_view_source_string");
            C24750yX.A0G(threadKey, 2);
            intentA0E = C18N.A0E(context, AiBotImmersiveThreadActivity.class);
            intentA0E.putExtra(AbstractC22351AkC.A00(246), (String) null);
            intentA0E.putExtra(AbstractC22351AkC.A00(248), threadKey);
            intentA0E.putExtra(AbstractC22351AkC.A00(249), stringExtra);
            intentA0E.putExtra(AbstractC22351AkC.A00(247), false);
            if (l != null) {
                intentA0E.putExtra(AbstractC22351AkC.A00(245), l.longValue());
            }
        } else {
            intentA0E = C18N.A0E(context, AiBotImmersivePickerWithPreviewFragmentActivity.class);
            if (l != null) {
                intentA0E.putExtra(AbstractC22351AkC.A00(242), l);
            }
            intentA0E.putExtra(AbstractC22351AkC.A00(243), threadKey);
            intentA0E.putExtra(AbstractC22351AkC.A00(244), intent.getStringExtra("extra_thread_view_source_string"));
        }
        return A06(context, intent, intentA0E);
    }

    public ListenableFuture A0E(Context context, Intent intent, ThreadKey threadKey, String str, String str2) {
        String queryParameter;
        String queryParameter2;
        EnumC83273tb enumC83273tbA00;
        boolean zContainsKey;
        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC76803hP.A0G(context));
        Bundle extras = intent.getExtras();
        if (extras != null && (communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) extras.getParcelable(AbstractC93724aA.A00(185))) != null) {
            String str3 = communityMessagingNotificationsLoggerModel.A09;
            if (!TextUtils.isEmpty(str3)) {
                C5JW.A00((C5JW) this.A06.get(), communityMessagingNotificationsLoggerModel);
                C82823sl c82823sl = (C82823sl) this.A0B.get();
                C24750yX.A0G(str3, 1);
                c82823sl.A0I(null, threadKey, null, str3, true);
            }
        }
        C1WL c1wl = (C1WL) this.A0A.get();
        C24750yX.A0G(fbUserSessionA08, 0);
        c1wl.A00(fbUserSessionA08, "intent_tread_view");
        C31601Vo c31601Vo = (C31601Vo) C273418w.A0D(c1wl.A01);
        c31601Vo.A01 = true;
        c31601Vo.A0I("intent_open_community_channel");
        String string = C2M9.A09.toString();
        c31601Vo.A0V("thread_type", string);
        if (str != null) {
            c31601Vo.A0V("cm_group_id", str);
        }
        C1WP c1wp = (C1WP) C273418w.A0D(c1wl.A03);
        c1wp.A01 = true;
        c1wp.A0I("intent_open_community_channel");
        c1wp.A0V("thread_type", string);
        if (str != null) {
            c1wp.A0V("cm_group_id", str);
        }
        Uri data = intent.getData();
        if (data != null) {
            queryParameter = data.getQueryParameter("message_id");
            queryParameter2 = data.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
            if (queryParameter != null) {
                intent.putExtra("extra_thread_view_message_to_show", new MessageDeepLinkInfo(null, null, queryParameter, "", AnonymousClass001.A0x(), 1L, -1L, false));
            }
        } else {
            queryParameter = null;
            queryParameter2 = null;
        }
        GRf gRf = (GRf) this.A0M.get();
        C24750yX.A0G(threadKey, 2);
        boolean z = false;
        if (intent.getStringExtra("communityID") != null && (enumC83273tbA00 = AbstractC30191ECi.A00(intent)) != null) {
            boolean booleanExtra = intent.getBooleanExtra("from_notification", false);
            InterfaceC76673fl interfaceC76673fl = gRf.A00.A00.A00;
            Integer num = C1C7.A00;
            C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSessionA08, 98550);
            if (booleanExtra) {
                C33732Fuh c33732Fuh = (C33732Fuh) c29931Lm.get();
                long j = threadKey.A04;
                synchronized (c33732Fuh) {
                    zContainsKey = c33732Fuh.A00.containsKey(Long.valueOf(j));
                }
                if (zContainsKey) {
                    String str4 = enumC83273tbA00.stringValue;
                    if (C24750yX.areEqual(str4, EnumC83273tb.A28.stringValue) || C24750yX.areEqual(str4, EnumC83273tb.A2N.stringValue) || C24750yX.areEqual(str4, EnumC83273tb.A1y.stringValue) || C24750yX.areEqual(str4, EnumC83273tb.A20.stringValue) || C24750yX.areEqual(str4, EnumC83273tb.A2M.stringValue)) {
                        z = true;
                    }
                }
            }
        }
        if (z || queryParameter != null || AbstractC29281Ij.A0B(queryParameter2, "bloks_cm_admod_review")) {
            if (AbstractC29281Ij.A0B(queryParameter2, "bloks_cm_admod_review")) {
                intent.putExtra("modify_backstack_override", false);
            }
            return A0C(context, intent, threadKey);
        }
        Intent intentA04 = AbstractC76803hP.A04(context);
        intentA04.setData(data);
        intentA04.putExtra("thread_key", threadKey);
        AbstractC76803hP.A0P(intentA04, str, str2);
        intentA04.putExtra("open_channel", true);
        intentA04.putExtras(intent);
        return A06(context, intent, intentA04);
    }

    public SettableFuture A0F(Context context, Intent intent, Long l, String str, List list, boolean z) {
        FbUserSession fbUserSessionA08 = C1BN.A08(this.A0K.get());
        SettableFuture settableFuture = new SettableFuture();
        C272118f.A01(67762);
        ListenableFuture listenableFutureA09 = A09(context, intent);
        if (C18N.A1X(C1CO.A05(fbUserSessionA08), 72342406204236536L)) {
            try {
                Long l2 = (Long) ((C463822g) C1C7.A03(this.A00, fbUserSessionA08, 65769)).A03(ImmutableList.copyOf((Collection) list), l, str).get();
                long jLongValue = l2.longValue();
                listenableFutureA09 = (z && C18N.A1X(C1CO.A03(), 72342406204695294L)) ? A06(context, intent, AbstractC26276Cal.A00(context, EnumC25904CJc.A02, l2, l.longValue())) : C18N.A1X(C1CO.A03(), 72342406204302073L) ? A0D(context, intent, ThreadKey.A03(jLongValue), l) : A0C(context, intent, ThreadKey.A03(jLongValue));
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(AbstractC22351AkC.A00(303), e);
            }
        }
        settableFuture.setFuture(listenableFutureA09);
        return settableFuture;
    }
}
