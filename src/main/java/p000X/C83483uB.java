package p000X;

import android.accounts.Account;
import android.app.Activity;
import android.app.RemoteInput;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accountpassword.AccountPasswordSetupActivity;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.aibot.launcher.activity.AiBotImmersiveThreadActivity;
import com.facebook.messaging.aibot.memory.activity.ManageAiMemorySettingsActivity;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.auth.LaunchScreenActivity;
import com.facebook.messaging.authapplock.setting.AuthAppLockPreferenceActivity;
import com.facebook.messaging.chatheads.interstitialnux.ChatHeadsInterstitialNuxLauncherActivity;
import com.facebook.messaging.contacts.settings.mesettings.NeueContactsPreferenceActivity;
import com.facebook.messaging.gdpr.MessagingConsentsActivity;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.prefs.MontagePreferenceActivity;
import com.facebook.messaging.omnipicker.OmnipickerIntentHandler;
import com.facebook.messaging.privacycheckup.privacycheckupsetting.PrivacyCheckupSettingsActivity;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.ShareLauncherActivity;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.rtc.interfaces.LinkLogMetadata;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;

/* renamed from: X.3uB */
/* loaded from: classes3.dex */
public final class C83483uB implements CallerContextable {
    public static final C28051Cd A0W;
    public static final C28051Cd A0X;
    public static final String __redex_internal_original_name = "MessengerAppIntentDispatcher";
    public C061504w A00;
    public final Context A02;
    public final FbUserSession A03;
    public final C0M4 A08;
    public final C0M4 A0I;
    public final C0M4 A0K;
    public final C83503uD A0N;
    public final C0M4 A0T;
    public final C0M4 A0R = new C271818c(66262);
    public final C0M4 A09 = new C271818c(99704);
    public final C0M4 A0V = new C271918d(82088);
    public final C0M4 A07 = new C271818c(67309);
    public final C0M4 A06 = new C271818c(16660);
    public final C0M4 A0U = new C271818c(65750);
    public final C0M4 A0A = new C271818c(65727);
    public final C0M4 A0S = new C271918d(65792);
    public final C0M4 A0H = new C271918d(100569);
    public final C0M4 A0B = new C271918d(100095);
    public final C0M4 A05 = new C271818c(163854);
    public final C0M4 A0M = C273518x.A00(131090);
    public final C0M4 A0G = new C271918d(32884);
    public final C0M4 A04 = new C271918d(132363);
    public final C0M4 A0Q = new C271818c(99710);
    public final C0M4 A0L = new C271818c(68228);
    public final C0M4 A0C = new C271818c(65663);
    public final C0M4 A0F = new C271918d(131170);
    public final C0M4 A0E = new C271818c(100514);
    public final C0M4 A0P = new C271818c(114740);
    public boolean A01 = false;
    public final C0M4 A0J = new C271918d(131304);
    public final C83493uC A0O = (C83493uC) AbstractC272018e.A05(98406);
    public final C0M4 A0D = new C271918d(67794);

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        A0W = (C28051Cd) c28051Cd.A06("navigate_to_chat_thread_info/");
        A0X = (C28051Cd) c28051Cd.A06("trigger_bcf_info/");
    }

    public C83483uB(FbUserSession fbUserSession, Context context) {
        this.A03 = fbUserSession;
        this.A0I = new C271918d(context, 100486);
        this.A0K = new C271918d(context, 131602);
        this.A0T = new C271918d(context, 67129);
        this.A08 = new C271918d(context, 99782);
        this.A02 = context;
        this.A0N = C83503uD.A00(fbUserSession);
    }

    public static Parcelable A00(Bundle bundle) {
        Preconditions.checkNotNull(bundle);
        Parcelable parcelable = bundle.getParcelable("intent_handler_delegate_arg1");
        Preconditions.checkNotNull(parcelable);
        return parcelable;
    }

    public static ListenableFuture A01(Context context, Intent intent, Intent intent2, Intent intent3, C83483uB c83483uB, C4S5 c4s5, String str) {
        String strFlattenToString;
        String strCtX;
        Uri referrer = context instanceof Activity ? ((Activity) context).getReferrer() : null;
        if (str != null && str.length() != 0) {
            if ("android-app".equals(referrer != null ? referrer.getScheme() : null) && intent3 != null && C273418w.A0D(c4s5.A00) != null) {
                String strValueOf = String.valueOf(referrer != null ? referrer.getAuthority() : null);
                ComponentName component = intent3.getComponent();
                if (component == null || (strFlattenToString = component.flattenToString()) == null) {
                    strFlattenToString = "";
                }
                if (C18N.A1X(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC272018e.A07(C18N.A0D(), 65552)), 36324569941890759L)) {
                    strCtX = String.valueOf(str);
                } else {
                    strCtX = new C0Ha().CtX(str);
                    C24750yX.A0C(strCtX);
                }
                C24750yX.A0H(strValueOf, 0, strCtX);
                if (((C4JG) c4s5).A00.contains(C24750yX.A04(strValueOf))) {
                    C4JG.A00(C4SF.READ, c4s5, strCtX, strFlattenToString, strValueOf);
                }
            }
        }
        return c83483uB.A0O.A06(context, intent, intent2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ListenableFuture A02(Context context, Intent intent, Intent intent2, Intent intent3, C83483uB c83483uB, Integer num, String str) throws NumberFormatException {
        String string;
        Intent intentA05;
        String str2;
        Parcelable parcelableA00;
        String str3;
        Parcelable parcelable;
        String str4;
        String str5;
        String string2;
        String strA0D;
        String str6;
        Integer num2;
        String string3;
        String string4;
        int i;
        String queryParameter;
        Bundle extras;
        String string5 = null;
        String stringExtra = intent2.getStringExtra("intent_handler_delegate_method");
        if (stringExtra == null) {
            if (intent2.getComponent() != null) {
                intent2.getComponent().getClassName();
            }
            C4S5 c4s5 = (C4S5) c83483uB.A0V.get();
            Context contextA00 = FbInjector.A00();
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324569941825222L) ? c83483uB.A0O.A06(context, intent, intent2) : A01(context, intent, intent2, intent3, c83483uB, c4s5, str);
        }
        if (stringExtra.equals("startNonFacebookActivity")) {
            intent2.removeExtra("intent_handler_delegate_method");
            return c83483uB.A0O.A05(context, intent2);
        }
        C83493uC c83493uC = c83483uB.A0O;
        Bundle extras2 = intent2.getExtras();
        char c = '\uffff';
        switch (stringExtra.hashCode()) {
            case -2135657877:
                if (stringExtra.equals("openCommunitySubThread")) {
                    c = 0;
                    break;
                }
                break;
            case -2010317508:
                if (stringExtra.equals("handleCommunityMessagingJoinCommunity")) {
                    c = 1;
                    break;
                }
                break;
            case -1887087102:
                if (stringExtra.equals("openCommunityChannelList")) {
                    c = 2;
                    break;
                }
                break;
            case -1766595810:
                if (stringExtra.equals("handleBusinessToolsTabIntent")) {
                    c = 3;
                    break;
                }
                break;
            case -1670546981:
                if (stringExtra.equals("createCommunityNickname")) {
                    c = 4;
                    break;
                }
                break;
            case -1663849008:
                if (stringExtra.equals("openMissedCallReminderPreference")) {
                    c = 5;
                    break;
                }
                break;
            case -1643803108:
                if (stringExtra.equals("openManageAiMemoryBottomSheet")) {
                    c = 6;
                    break;
                }
                break;
            case -1631632629:
                if (stringExtra.equals("openAiCharacterDetails")) {
                    c = 7;
                    break;
                }
                break;
            case -1588812087:
                if (stringExtra.equals("openBCBestPractices")) {
                    c = '\b';
                    break;
                }
                break;
            case -1538982036:
                if (stringExtra.equals("openPagePreCallBottomSheet")) {
                    c = '\t';
                    break;
                }
                break;
            case -1529942592:
                if (stringExtra.equals("openThreadListAndCommunityChannelListWithAutoOpenedCoreEvent")) {
                    c = '\n';
                    break;
                }
                break;
            case -1524253958:
                if (stringExtra.equals("openDefaultThreadWithRtc")) {
                    c = 11;
                    break;
                }
                break;
            case -1505121226:
                if (stringExtra.equals("openInAppBrowser")) {
                    c = '\f';
                    break;
                }
                break;
            case -1470728260:
                if (stringExtra.equals("openAiGroupActivity")) {
                    c = '\r';
                    break;
                }
                break;
            case -1458181517:
                if (stringExtra.equals("handleChannelMemberList")) {
                    c = 14;
                    break;
                }
                break;
            case -1434285529:
                if (stringExtra.equals("openDMAInteropOnboardingNux")) {
                    c = 15;
                    break;
                }
                break;
            case -1433772659:
                if (stringExtra.equals("handleChatCaptainInvite")) {
                    c = 16;
                    break;
                }
                break;
            case -1392530718:
                if (stringExtra.equals("showBroadcastChannelInPersonalInbox")) {
                    c = 17;
                    break;
                }
                break;
            case -1246171037:
                if (stringExtra.equals("handleCommunityChannelNotificationSetting")) {
                    c = 18;
                    break;
                }
                break;
            case -1244482900:
                if (stringExtra.equals("openHighlightsTab")) {
                    c = 19;
                    break;
                }
                break;
            case -1120908197:
                if (stringExtra.equals("openCampusCommunityOnboarding")) {
                    c = 20;
                    break;
                }
                break;
            case -1047391933:
                if (stringExtra.equals("handlePrivacyCheckup")) {
                    c = 21;
                    break;
                }
                break;
            case -1010331524:
                if (stringExtra.equals("openDefaultThreadWithAutoCompose")) {
                    c = 22;
                    break;
                }
                break;
            case -912215777:
                if (stringExtra.equals("openMemberChatSuggestionCreation")) {
                    c = 23;
                    break;
                }
                break;
            case -715091829:
                if (stringExtra.equals("openInboxBulkThreadDeletionNux")) {
                    c = 24;
                    break;
                }
                break;
            case -589888076:
                if (stringExtra.equals("openAiTextCustomization")) {
                    c = 25;
                    break;
                }
                break;
            case -569825869:
                if (stringExtra.equals("openReshareHub")) {
                    c = 26;
                    break;
                }
                break;
            case -552333052:
                if (stringExtra.equals("handleCommunityAdminAction")) {
                    c = 27;
                    break;
                }
                break;
            case -518753468:
                if (stringExtra.equals("openCommunityChannel")) {
                    c = 28;
                    break;
                }
                break;
            case -504997303:
                if (stringExtra.equals("openHome")) {
                    c = 29;
                    break;
                }
                break;
            case -471506898:
                if (stringExtra.equals("editContextualProfile")) {
                    c = 30;
                    break;
                }
                break;
            case -465396657:
                if (stringExtra.equals("openMemuOnboardingBottomSheet")) {
                    c = 31;
                    break;
                }
                break;
            case -372329967:
                if (stringExtra.equals("handleAdminAssistBottomSheetUpsell")) {
                    c = ' ';
                    break;
                }
                break;
            case -297238060:
                if (stringExtra.equals("openChannelDirectInviteSheet")) {
                    c = '!';
                    break;
                }
                break;
            case -153070402:
                if (stringExtra.equals("handleTurnOffChannelQuietMode")) {
                    c = '\"';
                    break;
                }
                break;
            case 530967:
                if (stringExtra.equals("openPendingMemberRequestsScreen")) {
                    c = '#';
                    break;
                }
                break;
            case 244460671:
                if (stringExtra.equals("handleChatHostInvitePicker")) {
                    c = '$';
                    break;
                }
                break;
            case 268231318:
                if (stringExtra.equals("openNotesCreation")) {
                    c = '%';
                    break;
                }
                break;
            case 326864221:
                if (stringExtra.equals("handleCommunityChatMemberJoin")) {
                    c = '&';
                    break;
                }
                break;
            case 339242299:
                if (stringExtra.equals("openThreadWithThreadKey")) {
                    c = '\'';
                    break;
                }
                break;
            case 381058537:
                if (stringExtra.equals("openMomentCreation")) {
                    c = '(';
                    break;
                }
                break;
            case 405686774:
                if (stringExtra.equals("createCommunityChannel")) {
                    c = ')';
                    break;
                }
                break;
            case 508475327:
                if (stringExtra.equals("openThreadListAndCommunityChannel")) {
                    c = '*';
                    break;
                }
                break;
            case 644536964:
                if (stringExtra.equals("handleCommunityNotificationSetting")) {
                    c = '+';
                    break;
                }
                break;
            case 771485466:
                if (stringExtra.equals("openThreadRequestsInCommunityInfo")) {
                    c = ',';
                    break;
                }
                break;
            case 786708207:
                if (stringExtra.equals("openEditChannel")) {
                    c = '-';
                    break;
                }
                break;
            case 895868044:
                if (stringExtra.equals("openHomeTab")) {
                    c = '.';
                    break;
                }
                break;
            case 953162609:
                if (stringExtra.equals("openAiCharacterProfileCreation")) {
                    c = '/';
                    break;
                }
                break;
            case 1045011160:
                if (stringExtra.equals("openGroupInviteLink")) {
                    c = '0';
                    break;
                }
                break;
            case 1067123840:
                if (stringExtra.equals("openTopLevelEventCreation")) {
                    c = '1';
                    break;
                }
                break;
            case 1071616332:
                if (stringExtra.equals("openBCPollsNuxBottomSheet")) {
                    c = '2';
                    break;
                }
                break;
            case 1120185628:
                if (stringExtra.equals("openPendingMemberChatSuggestionsScreen")) {
                    c = '3';
                    break;
                }
                break;
            case 1130023834:
                if (stringExtra.equals("openDMAInteropAppSelection")) {
                    c = '4';
                    break;
                }
                break;
            case 1306876674:
                if (stringExtra.equals("openArmadilloPushMessagingNux")) {
                    c = '5';
                    break;
                }
                break;
            case 1313233662:
                if (stringExtra.equals("handleCommunityGeneralChatCreation")) {
                    c = '6';
                    break;
                }
                break;
            case 1349585485:
                if (stringExtra.equals("createCommunity")) {
                    c = '7';
                    break;
                }
                break;
            case 1369099995:
                if (stringExtra.equals("createPoll")) {
                    c = '8';
                    break;
                }
                break;
            case 1385826430:
                if (stringExtra.equals("suggestCommunityChannel")) {
                    c = '9';
                    break;
                }
                break;
            case 1611157957:
                if (stringExtra.equals("openNudityProtectionDefaultOnNux")) {
                    c = ':';
                    break;
                }
                break;
            case 1690494205:
                if (stringExtra.equals("openThreadListAndCommunityChannelList")) {
                    c = ';';
                    break;
                }
                break;
            case 1745633831:
                if (stringExtra.equals("handleShowPinnedMessagesList")) {
                    c = '<';
                    break;
                }
                break;
            case 1777684361:
                if (stringExtra.equals("openMarketingMessageBottomSheet")) {
                    c = '=';
                    break;
                }
                break;
            case 1846022999:
                if (stringExtra.equals("handleBiimToBizappInboxUpsell")) {
                    c = '>';
                    break;
                }
                break;
            case 1984774176:
                if (stringExtra.equals("openInThreadEventCreation")) {
                    c = '?';
                    break;
                }
                break;
            case 2050471604:
                if (stringExtra.equals("handleRecurringNotificationBottomSheet")) {
                    c = '@';
                    break;
                }
                break;
            case 2055708484:
                if (stringExtra.equals("openPrivateReplyTab")) {
                    c = 'A';
                    break;
                }
                break;
            case 2080721842:
                if (stringExtra.equals("openThreadList")) {
                    c = 'B';
                    break;
                }
                break;
            case 2144880603:
                if (stringExtra.equals("openCommunitiesList")) {
                    c = 'C';
                    break;
                }
                break;
        }
        string = "";
        switch (c) {
            case 0:
                return A04(context, intent, extras2, c83493uC);
            case 1:
            case '<':
                intentA05 = AbstractC76803hP.A05(context, intent);
                if (intent.getExtras() != null) {
                    extras = intent.getExtras();
                    intentA05.putExtras(extras);
                }
                return c83493uC.A06(context, intent, intentA05);
            case 2:
                return C83493uC.A02(context, intent, c83493uC, A0D(extras2), extras2.getString("intent_handler_delegate_arg2", ""), null);
            case 3:
                return c83493uC.A0B(context, intent, null, C0RG.A05);
            case 4:
                String strA0D2 = A0D(extras2);
                String string6 = extras2.getString("intent_handler_delegate_arg2", "");
                c83493uC.A09(context, intent);
                intentA05 = AbstractC76803hP.A05(context, intent);
                AbstractC76803hP.A0P(intentA05, strA0D2, string6);
                str2 = "create_nickname";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case 5:
                intentA05 = C18N.A0E(context, MainActivity.class);
                str2 = "extra_open_missed_call_reminder_notifications_settings";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case 6:
                return A03(context, intent, extras2, c83493uC);
            case 7:
                Preconditions.checkNotNull(extras2);
                String string7 = extras2.getString("intent_handler_delegate_arg1");
                C2ON c2on = (C2ON) extras2.getSerializable("intent_handler_delegate_arg2");
                Preconditions.checkNotNull(string7);
                Preconditions.checkNotNull(c2on);
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G != null) {
                    c22367AkTA0G.A0L(context, c2on, string7);
                }
                return AbstractC76803hP.A0E(true);
            case '\b':
                parcelableA00 = A00(extras2);
                intentA05 = C18N.A0E(context, MainActivity.class);
                intentA05.putExtra("broadcast_channel_best_practices_nux", true);
                str3 = "thread_key";
                intentA05.putExtra(str3, parcelableA00);
                return c83493uC.A06(context, intent, intentA05);
            case '\t':
                Preconditions.checkNotNull(extras2);
                Parcelable parcelable2 = extras2.getParcelable("intent_handler_delegate_arg1");
                String string8 = extras2.getString("intent_handler_delegate_arg2");
                Preconditions.checkNotNull(parcelable2);
                Preconditions.checkNotNull(string8);
                intent.putExtra("open_page_pre_call_bottom_sheet", true);
                intent.putExtra("page_pre_call_ad_id", string8);
                intent.putExtra("thread_key", parcelable2);
                intentA05 = C18N.A0E(context, MainActivity.class);
                intentA05.setFlags(67108864);
                intentA05.putExtra("thread_key", parcelable2);
                intentA05.setExtrasClassLoader(MainActivity.class.getClassLoader());
                intentA05.putExtra("trigger", "business_calling");
                return c83493uC.A06(context, intent, intentA05);
            case '\n':
            case ';':
                String strA0D3 = A0D(extras2);
                String string9 = extras2.getString("intent_handler_delegate_arg2", "");
                c83493uC.A09(context, intent);
                if (stringExtra.equals("openThreadListAndCommunityChannelListWithAutoOpenedCoreEvent")) {
                    String string10 = extras2.getString("intent_handler_delegate_arg3", "");
                    if (!string10.equals("")) {
                        return C83493uC.A02(context, intent, c83493uC, strA0D3, string9, string10);
                    }
                }
                return C83493uC.A02(context, intent, c83493uC, strA0D3, string9, null);
            case 11:
                Preconditions.checkNotNull(extras2);
                parcelable = extras2.getParcelable("intent_handler_delegate_arg1");
                parcelableA00 = extras2.getParcelable("intent_handler_delegate_arg2");
                Preconditions.checkNotNull(parcelable);
                Preconditions.checkNotNull(parcelableA00);
                str4 = "rtccall";
                intentA05 = C18N.A0E(context, MainActivity.class);
                intentA05.setFlags(67108864);
                intentA05.putExtra("thread_key", parcelable);
                intentA05.setExtrasClassLoader(MainActivity.class.getClassLoader());
                intentA05.putExtra("trigger", str4);
                str3 = "thread_view_messages_init_params";
                intentA05.putExtra(str3, parcelableA00);
                return c83493uC.A06(context, intent, intentA05);
            case '\f':
                string = extras2 != null ? extras2.getString("intent_handler_delegate_arg1", "") : "";
                intentA05 = AbstractC76803hP.A04(context);
                intentA05.putExtra("target_url", string);
                str5 = "use_in_app_browser";
                intentA05.putExtra(str5, true);
                intentA05.setData(intent.getData());
                return c83493uC.A06(context, intent, intentA05);
            case '\r':
                Preconditions.checkNotNull(extras2);
                Long lValueOf = Long.valueOf(extras2.getLong("intent_handler_delegate_arg1", 0L));
                long[] longArray = extras2.getLongArray("intent_handler_delegate_arg2");
                boolean z = extras2.getBoolean("intent_handler_delegate_arg4", false);
                String string11 = extras2.getString("intent_handler_delegate_arg3", null);
                Preconditions.checkNotNull(lValueOf);
                Preconditions.checkNotNull(longArray);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                while (i < longArray.length) {
                    C18N.A1R(arrayListA0t, longArray[i]);
                    i++;
                }
                return c83493uC.A0F(context, intent, lValueOf, string11, arrayListA0t, z);
            case 14:
                String strA0D4 = A0D(extras2);
                String string12 = extras2.getString("intent_handler_delegate_arg2", "");
                Parcelable parcelable3 = extras2.getParcelable("intent_handler_delegate_arg3");
                Preconditions.checkNotNull(parcelable3);
                c83493uC.A09(context, intent);
                intentA05 = AbstractC76803hP.A04(context);
                AbstractC76803hP.A0P(intentA05, strA0D4, string12);
                intentA05.putExtra("thread_key", parcelable3);
                str5 = "show_channel_member_list";
                intentA05.putExtra(str5, true);
                intentA05.setData(intent.getData());
                return c83493uC.A06(context, intent, intentA05);
            case 15:
                intentA05 = C18N.A0E(context, MainActivity.class);
                str2 = "dma_interop_onboarding_nux";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case 16:
                return A06(context, intent, extras2, c83493uC);
            case 17:
                Preconditions.checkNotNull(extras2);
                ((C209339xO) c83493uC.A0D.get()).A00(C1BN.A08(c83493uC.A0K.get()), null, extras2.getString("intent_handler_delegate_arg2", ""), extras2.getLong("intent_handler_delegate_arg1", 0L));
                return AbstractC76803hP.A0E(true);
            case 18:
                Parcelable parcelableA002 = A00(extras2);
                c83493uC.A09(context, intent);
                intentA05 = AbstractC76803hP.A04(context);
                intentA05.putExtra("thread_key", parcelableA002);
                str5 = "set_channel_notification";
                intentA05.putExtra(str5, true);
                intentA05.setData(intent.getData());
                return c83493uC.A06(context, intent, intentA05);
            case 19:
                C02M.A05("IntentHandlerDelegateImpl.openHighlightsTab", -374514855);
                try {
                    C83493uC.A03(intent, C1BN.A08(AbstractC272018e.A07(context, 65552)), null, c83493uC, num);
                    ListenableFuture listenableFutureA0B = c83493uC.A0B(context, intent, null, C0RG.A0Y);
                    C02M.A00(565558959);
                    return listenableFutureA0B;
                } catch (Throwable th) {
                    th = th;
                    i = -554268131;
                    C02M.A00(i);
                    throw th;
                }
            case 20:
                intentA05 = AbstractC76803hP.A05(context, intent);
                str2 = "show_campus_community_onboarding_flow";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case 21:
                intentA05 = C18N.A0E(context, PrivacyCheckupSettingsActivity.class);
                Uri data = intent.getData();
                if (data != null && (queryParameter = data.getQueryParameter("trigger")) != null) {
                    intentA05.putExtra("trigger", queryParameter);
                }
                return c83493uC.A06(context, intent, intentA05);
            case 22:
                Preconditions.checkNotNull(extras2);
                parcelable = extras2.getParcelable("intent_handler_delegate_arg1");
                parcelableA00 = extras2.getParcelable("intent_handler_delegate_arg2");
                Preconditions.checkNotNull(parcelable);
                Preconditions.checkNotNull(parcelableA00);
                str4 = "autocompose";
                intentA05 = C18N.A0E(context, MainActivity.class);
                intentA05.setFlags(67108864);
                intentA05.putExtra("thread_key", parcelable);
                intentA05.setExtrasClassLoader(MainActivity.class.getClassLoader());
                intentA05.putExtra("trigger", str4);
                str3 = "thread_view_messages_init_params";
                intentA05.putExtra(str3, parcelableA00);
                return c83493uC.A06(context, intent, intentA05);
            case 23:
                if (extras2 == null) {
                    string2 = "";
                } else {
                    string2 = extras2.getString("intent_handler_delegate_arg1", "");
                    string = extras2.getString("intent_handler_delegate_arg2", "");
                }
                intentA05 = AbstractC76803hP.A05(context, intent);
                AbstractC76803hP.A0P(intentA05, string2, string);
                intentA05.putExtra("member_chat_suggestion", true);
                strA0D = "messenger_community_messaging:member_chat_suggestion_qp_v3";
                str6 = "channel_creation_entry_point";
                intentA05.putExtra(str6, strA0D);
                return c83493uC.A06(context, intent, intentA05);
            case 24:
                intentA05 = C18N.A0E(context, MainActivity.class);
                str2 = "inbox_bulk_thread_deletion_nux";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case 25:
                return A07(context, extras2, c83493uC);
            case 26:
                intentA05 = C18N.A0E(context, MainActivity.class);
                str2 = "open_reshare_hub";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case 27:
                strA0D = A0D(extras2);
                String string13 = extras2.getString("intent_handler_delegate_arg2", "");
                intentA05 = AbstractC76803hP.A05(context, intent);
                intentA05.putExtra("community_id", string13);
                str6 = "action";
                intentA05.putExtra(str6, strA0D);
                return c83493uC.A06(context, intent, intentA05);
            case 28:
                Preconditions.checkNotNull(extras2);
                Parcelable parcelable4 = extras2.getParcelable("intent_handler_delegate_arg1");
                String string14 = extras2.getString("intent_handler_delegate_arg2");
                String string15 = extras2.getString("intent_handler_delegate_arg3");
                Preconditions.checkNotNull(parcelable4);
                return c83493uC.A0E(context, intent, (ThreadKey) parcelable4, string14, string15);
            case 29:
                return c83493uC.A0A(context, intent, extras2, extras2 != null ? extras2.getInt("intent_handler_delegate_arg1", 0) : 0);
            case 30:
                String strA0D5 = A0D(extras2);
                String string16 = extras2.getString("intent_handler_delegate_arg2", "");
                c83493uC.A09(context, intent);
                intentA05 = AbstractC76803hP.A05(context, intent);
                AbstractC76803hP.A0P(intentA05, strA0D5, string16);
                str2 = "edit_contextual_profile";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case 31:
                intentA05 = C18N.A0E(context, MainActivity.class);
                intentA05.putExtra(AbstractC93724aA.A00(43), true);
                if (intent.hasExtra("memu_onboarding_thread_key") && intent.getExtras() != null) {
                    intentA05.putExtra("memu_onboarding_thread_key", (Parcelable) AbstractC27652CzN.A00(intent, ThreadKey.class, "memu_onboarding_thread_key"));
                }
                return c83493uC.A06(context, intent, intentA05);
            case ' ':
                strA0D = A0D(extras2);
                String string17 = extras2.getString("intent_handler_delegate_arg2", "");
                String string18 = extras2.getString("intent_handler_delegate_arg3", "");
                intentA05 = AbstractC76803hP.A05(context, intent);
                intentA05.putExtra("community_id", string17);
                intentA05.putExtra("group_id", string18);
                str6 = "admin_assist_upsell_learn_more_action";
                intentA05.putExtra(str6, strA0D);
                return c83493uC.A06(context, intent, intentA05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                String strA0D6 = A0D(extras2);
                String string19 = extras2.getString("intent_handler_delegate_arg2", "");
                Parcelable parcelable5 = extras2.getParcelable("intent_handler_delegate_arg3");
                Preconditions.checkNotNull(parcelable5);
                intentA05 = AbstractC76803hP.A05(context, intent);
                AbstractC76803hP.A0P(intentA05, strA0D6, string19);
                intentA05.putExtra("thread_key", parcelable5);
                intentA05.putExtra("open_channel_direct_invite_sheet", true);
                AbstractC76803hP.A0N(intent, intentA05, "parent_surface");
                return c83493uC.A06(context, intent, intentA05);
            case '\"':
                Parcelable parcelableA003 = A00(extras2);
                intentA05 = AbstractC76803hP.A05(context, intent);
                intentA05.putExtra("thread_key", parcelableA003);
                str2 = "turn_off_channel_quiet_mode";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                String strA0D7 = A0D(extras2);
                String string20 = extras2.getString("intent_handler_delegate_arg2", "");
                if (extras2.getBoolean("intent_handler_delegate_arg3", true)) {
                    C83493uC.A02(context, intent, c83493uC, strA0D7, string20, null);
                }
                intentA05 = AbstractC76803hP.A05(context, intent);
                AbstractC76803hP.A0P(intentA05, strA0D7, string20);
                str2 = "open_pending_member_requests_screen";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '$':
                Parcelable parcelableA004 = A00(extras2);
                String string21 = extras2.getString("intent_handler_delegate_arg2", "");
                String string22 = extras2.getString("intent_handler_delegate_arg3", "");
                intentA05 = AbstractC76803hP.A04(context);
                intentA05.putExtra("community_id", string21);
                intentA05.putExtra("group_id", string22);
                intentA05.putExtra("thread_key", parcelableA004);
                str5 = "show_chat_host_invite_picker";
                intentA05.putExtra(str5, true);
                intentA05.setData(intent.getData());
                return c83493uC.A06(context, intent, intentA05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                intentA05 = AbstractC76803hP.A05(context, intent);
                str2 = "open_notes_creation";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                intentA05 = AbstractC76803hP.A05(context, intent);
                if (extras2 != null) {
                    if (intent.getExtras() != null) {
                        extras2.putAll(intent.getExtras());
                    }
                    intentA05.putExtras(extras2);
                }
                return c83493uC.A06(context, intent, intentA05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Preconditions.checkNotNull(extras2);
                Parcelable parcelable6 = extras2.getParcelable("intent_handler_delegate_arg1");
                Preconditions.checkNotNull(parcelable6);
                return c83493uC.A0C(context, intent, (ThreadKey) parcelable6);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C02M.A05("IntentHandlerDelegateImpl.openMomentCreation", -511773442);
                try {
                    FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
                    C83493uC.A03(intent, fbUserSessionA08, null, c83493uC, num);
                    C24750yX.A0G(fbUserSessionA08, 0);
                    C1FJ c1fjA0E = AbstractC76803hP.A0E(true);
                    C02M.A00(2104289369);
                    return c1fjA0E;
                } catch (Throwable th2) {
                    th = th2;
                    i = -1699609183;
                    C02M.A00(i);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String strA0D8 = A0D(extras2);
                String string23 = extras2.getString("intent_handler_delegate_arg2", "");
                boolean z2 = extras2.getBoolean("intent_handler_delegate_arg3");
                String string24 = extras2.getString("intent_handler_delegate_arg4", "");
                c83493uC.A09(context, intent);
                intentA05 = AbstractC76803hP.A05(context, intent);
                AbstractC76803hP.A0P(intentA05, strA0D8, string23);
                intentA05.putExtra("channel_creation_entry_point", string24);
                intentA05.putExtra("create_channel", true);
                intentA05.putExtra("is_request_to_join_selected", z2);
                return c83493uC.A06(context, intent, intentA05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ThreadKey threadKey = (ThreadKey) A00(extras2);
                String string25 = extras2.getString("intent_handler_delegate_arg2", "");
                String string26 = extras2.getString("intent_handler_delegate_arg3", "");
                c83493uC.A09(context, intent);
                return c83493uC.A0E(context, intent, threadKey, string25, string26);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                String strA0D9 = A0D(extras2);
                String string27 = extras2.getString("intent_handler_delegate_arg2", "");
                intentA05 = AbstractC76803hP.A04(context);
                AbstractC76803hP.A0P(intentA05, strA0D9, string27);
                str5 = "set_community_notification";
                intentA05.putExtra(str5, true);
                intentA05.setData(intent.getData());
                return c83493uC.A06(context, intent, intentA05);
            case ',':
                String strA0D10 = A0D(extras2);
                String string28 = extras2.getString("intent_handler_delegate_arg2", "");
                String string29 = extras2.getString("intent_handler_delegate_arg3", "");
                if (extras2.getBoolean("intent_handler_delegate_arg4", true)) {
                    C83493uC.A02(context, intent, c83493uC, string28, string29, null);
                }
                intentA05 = AbstractC76803hP.A05(context, intent);
                intentA05.putExtra("thread_key", strA0D10);
                str2 = "open_thread_member_requests_screen";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '-':
                Parcelable parcelableA005 = A00(extras2);
                intentA05 = AbstractC76803hP.A05(context, intent);
                intentA05.putExtra("thread_key", parcelableA005);
                str2 = "edit_channel";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '.':
                string = extras2 != null ? extras2.getString("intent_handler_delegate_arg1", "") : "";
                C24750yX.A0G(string, 0);
                Integer[] numArrA00 = C0RG.A00(19);
                int length = numArrA00.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        num2 = numArrA00[i2];
                        if (!C24750yX.areEqual(AbstractC83913v9.A00(num2), string)) {
                            i2++;
                        }
                    } else {
                        num2 = null;
                    }
                }
                Preconditions.checkNotNull(num2);
                return c83493uC.A0B(context, intent, extras2, num2);
            case '/':
                return A05(context, intent, extras2, c83493uC);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return c83493uC.A08(context, intent);
            case '1':
                Intent intentA052 = AbstractC76803hP.A05(context, intent);
                if (intent.getExtras() != null) {
                    intentA052.putExtras(intent.getExtras());
                }
                return C1E6.A09(Boolean.valueOf(AbstractC10200Or.A09(context, intentA052)));
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                intentA05 = C18N.A0E(context, MainActivity.class);
                str2 = "broadcast_channel_polls_nux";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '3':
                String strA0D11 = A0D(extras2);
                String string30 = extras2.getString("intent_handler_delegate_arg2", "");
                if (extras2.getBoolean("intent_handler_delegate_arg3", true)) {
                    C83493uC.A02(context, intent, c83493uC, strA0D11, string30, null);
                }
                intentA05 = AbstractC76803hP.A05(context, intent);
                AbstractC76803hP.A0P(intentA05, strA0D11, string30);
                str2 = "open_pending_member_chat_suggestions_screen";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '4':
                intentA05 = C18N.A0E(context, MainActivity.class);
                str2 = "dma_interop_app_selection";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '5':
                intentA05 = AbstractC76803hP.A05(context, intent);
                str2 = "armadillo-cutover-2023-privacy-bundle-education";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '6':
                intentA05 = AbstractC76803hP.A05(context, intent);
                if (extras2 != null) {
                    intentA05.putExtras(extras2);
                }
                return c83493uC.A06(context, intent, intentA05);
            case '7':
                if (extras2 == null) {
                    string3 = null;
                    strA0D = null;
                } else {
                    string3 = extras2.getString("intent_handler_delegate_arg1", null);
                    strA0D = extras2.getString("intent_handler_delegate_arg2", null);
                    string5 = extras2.getString("intent_handler_delegate_arg3", null);
                }
                intentA05 = AbstractC76803hP.A05(context, intent);
                intentA05.putExtra(ECE.A00(60), true);
                intentA05.putExtra("upgraded_from_group_thread_id", string3);
                intentA05.putExtra(AbstractC22351AkC.A00(144), string5);
                str6 = "community_creation_entrypoint";
                intentA05.putExtra(str6, strA0D);
                return c83493uC.A06(context, intent, intentA05);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                intentA05 = C18N.A0E(context, MainActivity.class);
                str2 = "create_poll";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '9':
                String strA0D12 = A0D(extras2);
                String string31 = extras2.getString("intent_handler_delegate_arg2", "");
                boolean z3 = extras2.getBoolean("intent_handler_delegate_arg3");
                strA0D = extras2.getString("intent_handler_delegate_arg4", "");
                c83493uC.A09(context, intent);
                intentA05 = AbstractC76803hP.A05(context, intent);
                AbstractC76803hP.A0P(intentA05, strA0D12, string31);
                intentA05.putExtra("create_chat_suggestion", true);
                intentA05.putExtra("is_request_to_join_selected", z3);
                if (strA0D == null) {
                    strA0D = "messenger_community_messaging:member_chat_suggestion_qp_v3";
                }
                str6 = "channel_creation_entry_point";
                intentA05.putExtra(str6, strA0D);
                return c83493uC.A06(context, intent, intentA05);
            case ':':
                intentA05 = AbstractC76803hP.A05(context, intent);
                str2 = "open_nudity_protection_default_on_nux";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '=':
                if (extras2 == null) {
                    string4 = "";
                } else {
                    string4 = extras2.getString("intent_handler_delegate_arg1", "");
                    string = extras2.getString("intent_handler_delegate_arg2", "");
                }
                intentA05 = AbstractC76803hP.A05(context, intent);
                intentA05.putExtra("marketing_message_page_id", string4);
                intentA05.putExtra("topic", string);
                str2 = "marketing_message_push_reminder";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '>':
                String string32 = extras2 != null ? extras2.getString("intent_handler_delegate_arg1") : null;
                if (string32 != null) {
                    try {
                        ((C06I) c83493uC.A0G.get()).A01().A0B(context, new Intent("android.intent.action.VIEW", C0C4.A04(string32)));
                    } catch (SecurityException unused) {
                    }
                }
                return new C1FJ(true);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                intentA05 = C18N.A0E(context, MainActivity.class);
                str2 = "extra_open_in_thread_event_creation";
                intentA05.putExtra(str2, true);
                return c83493uC.A06(context, intent, intentA05);
            case '@':
                return c83493uC.A07(context, intent);
            case 'A':
                return c83493uC.A0B(context, intent, null, C0RG.A08);
            case 'B':
                return c83493uC.A09(context, intent);
            case 'C':
                c83493uC.A09(context, intent);
                intentA05 = AbstractC76803hP.A05(context, intent);
                intentA05.putExtra("open_communities_list", true);
                extras = intent.getExtras();
                if (extras != null) {
                    intentA05.putExtras(extras);
                }
                return c83493uC.A06(context, intent, intentA05);
            default:
                return new C1FJ(false);
        }
    }

    public static ListenableFuture A03(Context context, Intent intent, BaseBundle baseBundle, C83493uC c83493uC) {
        Intent intentA0E;
        String string = baseBundle != null ? baseBundle.getString("intent_handler_delegate_arg1", "") : "";
        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC76803hP.A0G(context));
        String strA00 = C4TK.A00(string);
        if ((strA00 == null || !c34781ei.A1T(strA00)) && C34781ei.A0Y(fbUserSessionA08)) {
            intentA0E = C18N.A0E(context, AiBotImmersiveThreadActivity.class);
            intentA0E.putExtra("AiBotImmersiveThreadActivity.thread_id", strA00);
            intentA0E.putExtra("AiBotImmersiveThreadActivity.modified_memory_data", string);
            intentA0E.addFlags(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
        } else {
            C24750yX.A0G(fbUserSessionA08, 0);
            C34781ei.A02(c34781ei);
            if (C18N.A1X(C1CO.A03(), 72340211483873810L)) {
                C24750yX.A0G(string, 0);
                Iterator it = C18O.A0w(string, "&", 0).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List listA0w = C18O.A0w(AnonymousClass001.A0h(it), InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, 0);
                    if (listA0w.size() == 2 && C24750yX.areEqual(listA0w.get(0), "should_skip_bottom_sheet")) {
                        if (C24750yX.areEqual(AbstractC18130li.A0J(C18N.A0w(listA0w, 1), '\''), ConstantsKt.CAMERA_ID_BACK)) {
                            intentA0E = C18N.A0E(context, ManageAiMemorySettingsActivity.class);
                            intentA0E.putExtra(AbstractC22351AkC.A00(119), strA00);
                        }
                    }
                }
                intentA0E = C18N.A0E(context, MainActivity.class);
                intentA0E.putExtra("manage_ai_memory", true);
                intentA0E.putExtra("modified_memories_data", string);
            } else {
                intentA0E = C18N.A0E(context, MainActivity.class);
                intentA0E.putExtra("manage_ai_memory", true);
                intentA0E.putExtra("modified_memories_data", string);
            }
        }
        return c83493uC.A06(context, intent, intentA0E);
    }

    public static ListenableFuture A04(Context context, Intent intent, Bundle bundle, C83493uC c83493uC) {
        Parcelable parcelableA00 = A00(bundle);
        ThreadKey threadKey = (ThreadKey) bundle.getParcelable("intent_handler_delegate_arg2");
        String string = bundle.getString("intent_handler_delegate_arg3");
        String string2 = bundle.getString("intent_handler_delegate_arg4");
        Uri data = intent.getData();
        Intent intentA04 = AbstractC76803hP.A04(context);
        intentA04.setData(data);
        intentA04.putExtra("thread_key", parcelableA00);
        AbstractC76803hP.A0P(intentA04, string, string2);
        intentA04.putExtra("open_channel", true);
        intentA04.putExtra("extra_thread_view_source", EnumC28021Bz.A0f);
        if (threadKey != null) {
            intentA04.putExtra("extra_thread_view_prev_thread_and_maybe_message", new ThreadAndMaybeMessage(threadKey, intent.getStringExtra("subthread_xma_message_id")));
        }
        if (intent.getExtras() != null) {
            Set<String> setKeySet = intent.getExtras().keySet();
            setKeySet.remove("subthread_xma_message_id");
            setKeySet.remove(ECE.A00(86));
            setKeySet.remove("MSF_INTENT_METADATA_ID");
            setKeySet.remove("MSF_INTENT_METADATA_ORIGIN_PACKAGE_NAME");
            setKeySet.remove(AnonymousClass000.A00(178));
            setKeySet.remove("_ci_");
            if (!setKeySet.isEmpty()) {
                C0NX c0nx = (C0NX) AbstractC272018e.A09(c83493uC.A00, 66216);
                String strA00 = AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, setKeySet);
                C18960nH.A0F("IntentHandlerDelegateImpl", AbstractC10760Rg.A0Z("Unexpected extras in intent: ", strA00));
                InterfaceC09250Jq interfaceC09250JqACl = c0nx.ACl("unexpected_extras_v1", 5516555);
                interfaceC09250JqACl.A8c("unexpected_extras", strA00);
                interfaceC09250JqACl.report();
            }
        }
        intentA04.putExtras(intent);
        return c83493uC.A06(context, intent, intentA04);
    }

    public static ListenableFuture A05(Context context, Intent intent, Bundle bundle, C83493uC c83493uC) {
        Preconditions.checkNotNull(bundle);
        String string = bundle.getString("intent_handler_delegate_arg1");
        Serializable serializable = bundle.getSerializable("intent_handler_delegate_arg2");
        Preconditions.checkNotNull(string);
        Preconditions.checkNotNull(serializable);
        if (C18O.A0G() == null) {
            return AbstractC76803hP.A0E(true);
        }
        C24750yX.A0G(string, 1);
        Intent intentPutExtras = AbstractC76803hP.A03().setClassName(context, "com.facebook.messaging.aibot.launcher.activity.AiStudioCharacterProfileCreationActivity").putExtras(AbstractC071909t.A00(C18N.A17("AiStudioCharacterProfileCreationActivity.persona_id", string), C18N.A17("AiStudioCharacterProfileCreationActivity.entry_point", serializable)));
        C24750yX.A0C(intentPutExtras);
        return c83493uC.A06(context, intent, intentPutExtras);
    }

    public static ListenableFuture A06(Context context, Intent intent, Bundle bundle, C83493uC c83493uC) {
        Parcelable parcelableA00 = A00(bundle);
        String string = bundle.getString("intent_handler_delegate_arg2", "");
        String string2 = bundle.getString("intent_handler_delegate_arg3", "");
        String string3 = bundle.getString("intent_handler_delegate_arg4", "");
        boolean z = bundle.getBoolean("intent_handler_delegate_arg5", true);
        c83493uC.A09(context, intent);
        if (z) {
            C83493uC.A02(context, intent, c83493uC, string3, string2, null);
        }
        Intent intentA04 = AbstractC76803hP.A04(context);
        intentA04.putExtra("community_id", string2);
        intentA04.putExtra("group_id", string3);
        intentA04.putExtra("thread_key", parcelableA00);
        intentA04.putExtra(C18M.A00(113), true);
        intentA04.putExtra("thread_name", string);
        intentA04.setData(intent.getData());
        return c83493uC.A06(context, intent, intentA04);
    }

    public static ListenableFuture A07(final Context context, BaseBundle baseBundle, final C83493uC c83493uC) throws NumberFormatException {
        Preconditions.checkNotNull(baseBundle);
        String string = baseBundle.getString("intent_handler_delegate_arg1");
        try {
            FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
            long jA01 = AbstractC76803hP.A01(fbUserSessionA08);
            ((HTL) AbstractC272018e.A09(c83493uC.A00, 477)).A14(context, fbUserSessionA08, new HO1() { // from class: X.4Wo
                @Override // p000X.HO1
                public final void DBq(Intent intent) {
                    C83493uC c83493uC2 = c83493uC;
                    Context context2 = context;
                    intent.putExtra(AbstractC22351AkC.A00(12), true);
                    ((C06I) c83493uC2.A0G.get()).A06().A0B(context2, intent);
                }
            }).DAf((string == null || string.isEmpty()) ? ThreadKey.A0K(Long.parseLong(C18M.A00(17)), jA01) : ThreadKey.A0K(Long.parseLong(string), jA01), 1029, true);
            return AbstractC76803hP.A0E(true);
        } catch (NumberFormatException e) {
            C18960nH.A0N("IntentHandlerDelegateImpl", "Invalid bot_id provided: %s", e, string);
            return new C1FJ(false);
        } catch (Exception e2) {
            C18960nH.A0H("IntentHandlerDelegateImpl", "Error opening AI text customization", e2);
            return new C1FJ(false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:370:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0607 A[PHI: r7
      0x0607: PHI (r7v28 java.lang.Boolean) = 
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v29 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
      (r7v27 boolean)
     binds: [B:495:0x05e7, B:497:0x05f1, B:499:0x0604, B:543:0x0704, B:540:0x06ee, B:535:0x06c0, B:538:0x06d9, B:531:0x06b1, B:528:0x06a2, B:524:0x068f, B:521:0x066e, B:518:0x0663, B:511:0x063d, B:508:0x0632, B:505:0x0620, B:502:0x0614] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x07b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ListenableFuture A08(final Intent intent, Uri uri, final FbUserSession fbUserSession, C83483uB c83483uB, Number number) throws C0FX, URISyntaxException, NumberFormatException {
        boolean z;
        String str;
        String stringExtra;
        Intent intentA0E;
        Class cls;
        int i;
        Parcelable parcelableA05;
        String strA00;
        Bundle extras;
        Bundle extras2;
        String strA002;
        String strA003;
        String strA004;
        C061604x c061604x;
        Iterator it;
        Iterator it2;
        final int i2 = 1;
        ListenableFuture listenableFutureA00 = null;
        listenableFutureA00 = null;
        listenableFutureA00 = null;
        listenableFutureA00 = null;
        listenableFutureA00 = null;
        listenableFutureA00 = null;
        final int i3 = 0;
        int iIntValue = number.intValue();
        boolean zA04 = true;
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                Context context = c83483uB.A02;
                try {
                    C061604x c061604x2 = new C061604x();
                    C061504w c061504wA00 = c83483uB.A00;
                    if (c061504wA00 == null) {
                        c061504wA00 = AbstractC061404v.A00();
                        c83483uB.A00 = c061504wA00;
                    }
                    c061604x2.A01 = c061504wA00;
                    zA04 = c061604x2.A00().A04(context, intent, null);
                } catch (SecurityException e) {
                    AbstractC19000nL.A04(__redex_internal_original_name, "SecurityException occurred while validating family app caller info", e);
                    zA04 = false;
                }
            } else if (iIntValue != 2) {
                throw new IllegalArgumentException();
            }
        }
        if (zA04) {
            if (iIntValue == 0) {
                C4O3 c4o3 = (C4O3) c83483uB.A08.get();
                final Context context2 = c83483uB.A02;
                final C83493uC c83493uC = c83483uB.A0O;
                EN6 en6 = (EN6) c4o3.A02.get();
                String authority = intent.getData().getAuthority();
                switch (authority.hashCode()) {
                    case 109400031:
                        if (authority.equals("share")) {
                            en6.A02.get();
                            C24750yX.A0H(fbUserSession, 1, c83493uC);
                            Intent intentA0E2 = C18N.A0E(context2, ShareLauncherActivity.class);
                            AbstractC76803hP.A0O(intent, intentA0E2, AnonymousClass000.A00(58));
                            A0F(intent, intentA0E2, "message");
                            A0F(intent, intentA0E2, AbstractC93724aA.A00(1315));
                            A0F(intent, intentA0E2, "image_attachment");
                            if (!intent.hasExtra("trigger2")) {
                                if (intent.hasExtra("trigger")) {
                                    parcelableA05 = NavigationTrigger.A05(intent.getStringExtra("trigger"));
                                }
                                AbstractC76803hP.A0O(intent, intentA0E2, "ShareType");
                                A0F(intent, intentA0E2, "game_start_config");
                                A0F(intent, intentA0E2, "source_view_info");
                                strA00 = ECE.A00(205);
                                if (intent.hasExtra(strA00)) {
                                    AbstractC76803hP.A0N(intent, intentA0E2, strA00);
                                    intentA0E2.putExtra("ShareType", ECE.A00(126));
                                }
                                AbstractC76803hP.A0M(intent, intentA0E2, "disable_transition");
                                A0F(intent, intentA0E2, ECE.A00(687));
                                AbstractC76803hP.A0O(intent, intentA0E2, "share_description");
                                AbstractC76803hP.A0O(intent, intentA0E2, "share_attachment_url");
                                AbstractC76803hP.A0O(intent, intentA0E2, "watch_eligible_url");
                                AbstractC76803hP.A0O(intent, intentA0E2, "share_story_url");
                                AbstractC76803hP.A0O(intent, intentA0E2, "share_robotext");
                                AbstractC76803hP.A0O(intent, intentA0E2, "share_body_text_prefill");
                                AbstractC76803hP.A0O(intent, intentA0E2, "page_name");
                                if (intent.hasExtra("page_target")) {
                                    intentA0E2.putExtra("page_target", intent.getLongExtra("page_target", -1L));
                                }
                                AbstractC76803hP.A0O(intent, intentA0E2, "page_post_id");
                                AbstractC76803hP.A0O(intent, intentA0E2, ECE.A00(649));
                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                hashSetA0x.addAll(Arrays.asList("send_as_message_entry_point", "send_as_message_share_source", "share_caption", "share_fbid", "share_media_url", "watch_eligible_url", "share_return_to_fb4a", "share_title", "share_hint_text", "extra_tracking_codes", "share_non_editable_text", ECE.A00(653), "fb_messaging_surface", "fb_messaging_entrypoint", "fb_messaging_share_source", "fb_messaging_surface_hierarchy", "title"));
                                extras = intent.getExtras();
                                if (extras != null && !hashSetA0x.isEmpty()) {
                                    it2 = new ArrayList(extras.keySet()).iterator();
                                    while (it2.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(it2);
                                        if (!hashSetA0x.contains(strA0h)) {
                                            extras.remove(strA0h);
                                        }
                                    }
                                    intentA0E2.putExtras(extras);
                                }
                                if (intent.hasExtra("share_fbid")) {
                                    intentA0E2.putExtra("ShareType", "ShareType.facebookShare");
                                }
                                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                hashSetA0x2.addAll(Arrays.asList(ECE.A00(193), ECE.A00(705)));
                                extras2 = intent.getExtras();
                                if (extras2 != null && !hashSetA0x2.isEmpty()) {
                                    it = new ArrayList(extras2.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String strA0h2 = AnonymousClass001.A0h(it);
                                        if (!hashSetA0x2.contains(strA0h2)) {
                                            extras2.remove(strA0h2);
                                        }
                                    }
                                    intentA0E2.putExtras(extras2);
                                }
                                strA002 = AbstractC44809L6o.A00(461);
                                if (intent.hasExtra(strA002)) {
                                    intentA0E2.putExtra(strA002, intent.getIntExtra(strA002, -1));
                                }
                                if (intent.hasExtra("focus")) {
                                    intentA0E2.putExtra("focus", intent.getSerializableExtra("focus"));
                                }
                                AbstractC76803hP.A0M(intent, intentA0E2, "ignore_back_stack");
                                String strA005 = ECE.A00(639);
                                A0F(intent, intentA0E2, strA005);
                                strA003 = AnonymousClass000.A00(1);
                                if (intent.hasExtra(strA003)) {
                                    ArrayList<? extends Parcelable> parcelableArrayListExtra = intent.getParcelableArrayListExtra(strA003);
                                    if (parcelableArrayListExtra != null) {
                                        C24750yX.A0F(intentA0E2.putParcelableArrayListExtra(strA003, parcelableArrayListExtra));
                                    } else {
                                        Parcelable parcelableExtra = intent.getParcelableExtra(strA003);
                                        if (parcelableExtra != null) {
                                            intentA0E2.putExtra(strA003, parcelableExtra);
                                        }
                                    }
                                }
                                if (intent.hasExtra("is_game_share")) {
                                    intentA0E2.putExtra("ShareType", intent.getBooleanExtra("is_game_picker", false) ? "ShareType.gameContactPicker" : ECE.A00(381));
                                    intentA0E2.putExtra(strA005, intent.getParcelableExtra("game_share_data"));
                                }
                                if (intent.hasExtra("extra_room_id")) {
                                    intentA0E2.putExtra("extra_room_id", intent.getLongExtra("extra_room_id", -1L));
                                }
                                A0F(intent, intentA0E2, AbstractC44809L6o.A00(500));
                                A0F(intent, intentA0E2, AbstractC44809L6o.A00(499));
                                AbstractC76803hP.A0O(intent, intentA0E2, "extra_tracking_codes");
                                if (intent.getType() != null) {
                                    intentA0E2.setType(intent.getType());
                                }
                                AbstractC76803hP.A0O(intent, intentA0E2, ECE.A00(512));
                                AbstractC76803hP.A0O(intent, intentA0E2, "attribution_id_v2");
                                AbstractC76803hP.A0O(intent, intentA0E2, "fb_messaging_attribution_logging_entrypoint");
                                AbstractC76803hP.A0O(intent, intentA0E2, "fb_messaging_initiating_app_id");
                                AbstractC76803hP.A0O(intent, intentA0E2, "fb_messaging_attribution_logging_post_id");
                                AbstractC76803hP.A0O(intent, intentA0E2, "fb_messaging_attribution_logging_content_id");
                                strA004 = ECE.A00(688);
                                if (intent.hasExtra(strA004)) {
                                    if (C18N.A1X(C1CO.A08(), 36319222707534963L)) {
                                        SendTamXMAMessageParams sendTamXMAMessageParams = (SendTamXMAMessageParams) intent.getParcelableExtra(strA004);
                                        if (sendTamXMAMessageParams != null) {
                                            Bundle bundleA0G = C18N.A0G();
                                            bundleA0G.putInt(AbstractC34268GFr.A01("xma_layout_type"), sendTamXMAMessageParams.A01);
                                            bundleA0G.putInt(AbstractC34268GFr.A01(AbstractC93724aA.A00(216)), sendTamXMAMessageParams.A00);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_share_surface"), sendTamXMAMessageParams.A0K);
                                            bundleA0G.putBoolean(AbstractC34268GFr.A01("xma_is_private"), sendTamXMAMessageParams.A0N);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_default_cta"), sendTamXMAMessageParams.A0F);
                                            bundleA0G.putStringArrayList(AbstractC34268GFr.A01("xma_style_list"), (ArrayList) sendTamXMAMessageParams.A0M);
                                            String strA01 = AbstractC34268GFr.A01("xma_expiry_timestamp");
                                            Long l = sendTamXMAMessageParams.A05;
                                            bundleA0G.putLong(strA01, l != null ? l.longValue() : -1L);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_content_creator"), sendTamXMAMessageParams.A07);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_content_creator_id"), sendTamXMAMessageParams.A08);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_content_id"), sendTamXMAMessageParams.A09);
                                            String strA012 = AbstractC34268GFr.A01("xma_content_attribution_id");
                                            Integer num = sendTamXMAMessageParams.A02;
                                            bundleA0G.putInt(strA012, num != null ? num.intValue() : -1);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_preview_uri"), sendTamXMAMessageParams.A0J);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_main_title"), sendTamXMAMessageParams.A0I);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_sub_title"), sendTamXMAMessageParams.A0L);
                                            String strA013 = AbstractC34268GFr.A01("xma_max_main_title_lines");
                                            Integer num2 = sendTamXMAMessageParams.A03;
                                            bundleA0G.putInt(strA013, num2 != null ? num2.intValue() : -1);
                                            String strA014 = AbstractC34268GFr.A01("xma_max_sub_title_lines");
                                            Integer num3 = sendTamXMAMessageParams.A04;
                                            bundleA0G.putInt(strA014, num3 != null ? num3.intValue() : -1);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_header_title"), sendTamXMAMessageParams.A0H);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_header_attribution_uri"), sendTamXMAMessageParams.A0G);
                                            bundleA0G.putString(AbstractC34268GFr.A01("xma_content_uri"), sendTamXMAMessageParams.A0A);
                                            intentA0E2.putExtras(bundleA0G);
                                        }
                                    } else {
                                        C24750yX.A0F(intentA0E2.putExtra(strA004, intent.getParcelableExtra(strA004)));
                                    }
                                }
                                A0F(intent, intentA0E2, AbstractC93724aA.A00(202));
                                AbstractC76803hP.A0O(intent, intentA0E2, AnonymousClass000.A00(79));
                                AbstractC76803hP.A0O(intent, intentA0E2, "fb_sharing_logging_fbid");
                                AbstractC76803hP.A0O(intent, intentA0E2, ECE.A00(514));
                                AbstractC76803hP.A0O(intent, intentA0E2, "fb_sharing_logging_shareable_entity_audience");
                                AbstractC76803hP.A0O(intent, intentA0E2, AbstractC165597oP.A00(208));
                                AbstractC76803hP.A0M(intent, intentA0E2, ECE.A00(156));
                                AbstractC76803hP.A0M(intent, intentA0E2, ECE.A00(691));
                                c061604x = new C061604x();
                                c061604x.A01();
                                if (c061604x.A00().A04(context2, intentA0E2, null)) {
                                    AbstractC76803hP.A0N(intent, intentA0E2, "extra_private_group_id");
                                }
                                C1FJ c1fjA06 = c83493uC.A06(context2, intent, intentA0E2);
                                C24750yX.A0C(c1fjA06);
                                listenableFutureA00 = c1fjA06;
                                break;
                            } else {
                                parcelableA05 = intent.getParcelableExtra("trigger2");
                            }
                            intentA0E2.putExtra("trigger2", parcelableA05);
                            AbstractC76803hP.A0O(intent, intentA0E2, "ShareType");
                            A0F(intent, intentA0E2, "game_start_config");
                            A0F(intent, intentA0E2, "source_view_info");
                            strA00 = ECE.A00(205);
                            if (intent.hasExtra(strA00)) {
                            }
                            AbstractC76803hP.A0M(intent, intentA0E2, "disable_transition");
                            A0F(intent, intentA0E2, ECE.A00(687));
                            AbstractC76803hP.A0O(intent, intentA0E2, "share_description");
                            AbstractC76803hP.A0O(intent, intentA0E2, "share_attachment_url");
                            AbstractC76803hP.A0O(intent, intentA0E2, "watch_eligible_url");
                            AbstractC76803hP.A0O(intent, intentA0E2, "share_story_url");
                            AbstractC76803hP.A0O(intent, intentA0E2, "share_robotext");
                            AbstractC76803hP.A0O(intent, intentA0E2, "share_body_text_prefill");
                            AbstractC76803hP.A0O(intent, intentA0E2, "page_name");
                            if (intent.hasExtra("page_target")) {
                            }
                            AbstractC76803hP.A0O(intent, intentA0E2, "page_post_id");
                            AbstractC76803hP.A0O(intent, intentA0E2, ECE.A00(649));
                            HashSet hashSetA0x3 = AnonymousClass001.A0x();
                            hashSetA0x3.addAll(Arrays.asList("send_as_message_entry_point", "send_as_message_share_source", "share_caption", "share_fbid", "share_media_url", "watch_eligible_url", "share_return_to_fb4a", "share_title", "share_hint_text", "extra_tracking_codes", "share_non_editable_text", ECE.A00(653), "fb_messaging_surface", "fb_messaging_entrypoint", "fb_messaging_share_source", "fb_messaging_surface_hierarchy", "title"));
                            extras = intent.getExtras();
                            if (extras != null) {
                                it2 = new ArrayList(extras.keySet()).iterator();
                                while (it2.hasNext()) {
                                }
                                intentA0E2.putExtras(extras);
                            }
                            if (intent.hasExtra("share_fbid")) {
                            }
                            HashSet hashSetA0x22 = AnonymousClass001.A0x();
                            hashSetA0x22.addAll(Arrays.asList(ECE.A00(193), ECE.A00(705)));
                            extras2 = intent.getExtras();
                            if (extras2 != null) {
                                it = new ArrayList(extras2.keySet()).iterator();
                                while (it.hasNext()) {
                                }
                                intentA0E2.putExtras(extras2);
                            }
                            strA002 = AbstractC44809L6o.A00(461);
                            if (intent.hasExtra(strA002)) {
                            }
                            if (intent.hasExtra("focus")) {
                            }
                            AbstractC76803hP.A0M(intent, intentA0E2, "ignore_back_stack");
                            String strA0052 = ECE.A00(639);
                            A0F(intent, intentA0E2, strA0052);
                            strA003 = AnonymousClass000.A00(1);
                            if (intent.hasExtra(strA003)) {
                            }
                            if (intent.hasExtra("is_game_share")) {
                            }
                            if (intent.hasExtra("extra_room_id")) {
                            }
                            A0F(intent, intentA0E2, AbstractC44809L6o.A00(500));
                            A0F(intent, intentA0E2, AbstractC44809L6o.A00(499));
                            AbstractC76803hP.A0O(intent, intentA0E2, "extra_tracking_codes");
                            if (intent.getType() != null) {
                            }
                            AbstractC76803hP.A0O(intent, intentA0E2, ECE.A00(512));
                            AbstractC76803hP.A0O(intent, intentA0E2, "attribution_id_v2");
                            AbstractC76803hP.A0O(intent, intentA0E2, "fb_messaging_attribution_logging_entrypoint");
                            AbstractC76803hP.A0O(intent, intentA0E2, "fb_messaging_initiating_app_id");
                            AbstractC76803hP.A0O(intent, intentA0E2, "fb_messaging_attribution_logging_post_id");
                            AbstractC76803hP.A0O(intent, intentA0E2, "fb_messaging_attribution_logging_content_id");
                            strA004 = ECE.A00(688);
                            if (intent.hasExtra(strA004)) {
                            }
                            A0F(intent, intentA0E2, AbstractC93724aA.A00(202));
                            AbstractC76803hP.A0O(intent, intentA0E2, AnonymousClass000.A00(79));
                            AbstractC76803hP.A0O(intent, intentA0E2, "fb_sharing_logging_fbid");
                            AbstractC76803hP.A0O(intent, intentA0E2, ECE.A00(514));
                            AbstractC76803hP.A0O(intent, intentA0E2, "fb_sharing_logging_shareable_entity_audience");
                            AbstractC76803hP.A0O(intent, intentA0E2, AbstractC165597oP.A00(208));
                            AbstractC76803hP.A0M(intent, intentA0E2, ECE.A00(156));
                            AbstractC76803hP.A0M(intent, intentA0E2, ECE.A00(691));
                            c061604x = new C061604x();
                            c061604x.A01();
                            if (c061604x.A00().A04(context2, intentA0E2, null)) {
                            }
                            C1FJ c1fjA062 = c83493uC.A06(context2, intent, intentA0E2);
                            C24750yX.A0C(c1fjA062);
                            listenableFutureA00 = c1fjA062;
                        }
                        break;
                    case 658501095:
                        if (authority.equals("omnipicker")) {
                            final OmnipickerIntentHandler omnipickerIntentHandler = (OmnipickerIntentHandler) en6.A01.get();
                            String queryParameter = intent.getData().getQueryParameter(C18M.A00(253));
                            if (AbstractC29281Ij.A09(queryParameter)) {
                                ImmutableList immutableListM410of = ImmutableList.m410of();
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putBoolean("EXTRA_OPEN_OMNI_PICKER", true);
                                bundleA0G2.putParcelableArrayList("EXTRA_OMNI_PICKER_PREPICKED_USERS", new ArrayList<>(immutableListM410of));
                                listenableFutureA00 = c83493uC.A0A(context2, intent, bundleA0G2, 0);
                                break;
                            } else {
                                String[] strArrSplit = queryParameter.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                ImmutableList.Builder builder = ImmutableList.builder();
                                for (String str2 : strArrSplit) {
                                    builder.add((Object) UserKey.A01(str2));
                                }
                                final ImmutableList immutableListBuild = builder.build();
                                C118305hR c118305hR = (C118305hR) C272118f.A01(82800);
                                C473126d c473126dA00 = ((C472926b) AbstractC272018e.A09(omnipickerIntentHandler.A03, 16740)).A00("omni_picker_prepicked_contacts");
                                c473126dA00.A06 = immutableListBuild;
                                c473126dA00.A0H = true;
                                ListenableFuture listenableFutureA02 = c118305hR.A02(fbUserSession, c473126dA00);
                                InterfaceC878647k interfaceC878647k = new InterfaceC878647k(context2, intent, fbUserSession, omnipickerIntentHandler, c83493uC, immutableListBuild, i3) { // from class: X.4XB

                                    /* renamed from: $t */
                                    public final int f377$t;
                                    public final Object A00;
                                    public final Object A01;
                                    public final Object A02;
                                    public final Object A03;
                                    public final Object A04;
                                    public final Object A05;

                                    {
                                        this.f377$t = i3;
                                        this.A00 = omnipickerIntentHandler;
                                        this.A03 = fbUserSession;
                                        this.A01 = context2;
                                        this.A02 = c83493uC;
                                        this.A04 = intent;
                                        this.A05 = immutableListBuild;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // p000X.InterfaceC878647k
                                    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
                                        OmnipickerIntentHandler omnipickerIntentHandler2;
                                        if (this.f377$t != 0) {
                                            omnipickerIntentHandler2 = (OmnipickerIntentHandler) this.A00;
                                            C18N.A0I(omnipickerIntentHandler2.A01).softReport("OmnipickerIntentHandler", "Error loading users for omnipicker intent", (Throwable) obj);
                                        } else {
                                            AbstractCollection abstractCollection = (AbstractCollection) obj;
                                            if (!abstractCollection.isEmpty()) {
                                                Context context3 = (Context) this.A01;
                                                C83493uC c83493uC2 = (C83493uC) this.A02;
                                                Intent intent2 = (Intent) this.A04;
                                                Bundle bundleA0G3 = C18N.A0G();
                                                bundleA0G3.putBoolean("EXTRA_OPEN_OMNI_PICKER", true);
                                                bundleA0G3.putParcelableArrayList("EXTRA_OMNI_PICKER_PREPICKED_USERS", new ArrayList<>(abstractCollection));
                                                return c83493uC2.A0A(context3, intent2, bundleA0G3, 0);
                                            }
                                            omnipickerIntentHandler2 = (OmnipickerIntentHandler) this.A00;
                                        }
                                        Context context4 = (Context) this.A01;
                                        C83493uC c83493uC3 = (C83493uC) this.A02;
                                        Intent intent3 = (Intent) this.A04;
                                        UserKey userKey = (UserKey) ((ImmutableList) this.A05).get(0);
                                        C51S c51s = (C51S) omnipickerIntentHandler2.A02.get();
                                        C24750yX.A0G(userKey, 0);
                                        return c83493uC3.A0C(context4, intent3, C51S.A00(c51s, userKey));
                                    }
                                };
                                C1E5 c1e5 = C1E5.A01;
                                C2AC c2acA00 = C2AA.A00(interfaceC878647k, listenableFutureA02, c1e5);
                                InterfaceC878647k interfaceC878647k2 = new InterfaceC878647k(context2, intent, fbUserSession, omnipickerIntentHandler, c83493uC, immutableListBuild, i2) { // from class: X.4XB

                                    /* renamed from: $t */
                                    public final int f377$t;
                                    public final Object A00;
                                    public final Object A01;
                                    public final Object A02;
                                    public final Object A03;
                                    public final Object A04;
                                    public final Object A05;

                                    {
                                        this.f377$t = i2;
                                        this.A00 = omnipickerIntentHandler;
                                        this.A03 = fbUserSession;
                                        this.A01 = context2;
                                        this.A02 = c83493uC;
                                        this.A04 = intent;
                                        this.A05 = immutableListBuild;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // p000X.InterfaceC878647k
                                    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
                                        OmnipickerIntentHandler omnipickerIntentHandler2;
                                        if (this.f377$t != 0) {
                                            omnipickerIntentHandler2 = (OmnipickerIntentHandler) this.A00;
                                            C18N.A0I(omnipickerIntentHandler2.A01).softReport("OmnipickerIntentHandler", "Error loading users for omnipicker intent", (Throwable) obj);
                                        } else {
                                            AbstractCollection abstractCollection = (AbstractCollection) obj;
                                            if (!abstractCollection.isEmpty()) {
                                                Context context3 = (Context) this.A01;
                                                C83493uC c83493uC2 = (C83493uC) this.A02;
                                                Intent intent2 = (Intent) this.A04;
                                                Bundle bundleA0G3 = C18N.A0G();
                                                bundleA0G3.putBoolean("EXTRA_OPEN_OMNI_PICKER", true);
                                                bundleA0G3.putParcelableArrayList("EXTRA_OMNI_PICKER_PREPICKED_USERS", new ArrayList<>(abstractCollection));
                                                return c83493uC2.A0A(context3, intent2, bundleA0G3, 0);
                                            }
                                            omnipickerIntentHandler2 = (OmnipickerIntentHandler) this.A00;
                                        }
                                        Context context4 = (Context) this.A01;
                                        C83493uC c83493uC3 = (C83493uC) this.A02;
                                        Intent intent3 = (Intent) this.A04;
                                        UserKey userKey = (UserKey) ((ImmutableList) this.A05).get(0);
                                        C51S c51s = (C51S) omnipickerIntentHandler2.A02.get();
                                        C24750yX.A0G(userKey, 0);
                                        return c83493uC3.A0C(context4, intent3, C51S.A00(c51s, userKey));
                                    }
                                };
                                FJ1 fj1 = new FJ1();
                                fj1.A00 = c2acA00;
                                fj1.A01 = Exception.class;
                                fj1.A02 = interfaceC878647k2;
                                c2acA00.addListener(fj1, c1e5);
                                listenableFutureA00 = fj1;
                                break;
                            }
                        }
                        break;
                    case 1434631203:
                        if (authority.equals("settings")) {
                            C206279qR c206279qR = (C206279qR) en6.A03.get();
                            Uri data = intent.getData();
                            boolean z2 = false;
                            if (data != null) {
                                List<String> pathSegments = data.getPathSegments();
                                if (pathSegments.size() == 1) {
                                    NOx nOx = (NOx) C1C7.A04(fbUserSession, 132673);
                                    String strA0w = C18N.A0w(pathSegments, 0);
                                    switch (strA0w.hashCode()) {
                                        case -1338411031:
                                            if (strA0w.equals("enableapplock")) {
                                                cls = AuthAppLockPreferenceActivity.class;
                                                intentA0E = C18N.A0E(context2, cls);
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                        case -1085730695:
                                            if (strA0w.equals("switchaccount")) {
                                                C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                                                intentA0E = C18N.A0E(context2, SwitchAccountActivity.class);
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                        case -991808881:
                                            if (strA0w.equals("people")) {
                                                cls = NeueContactsPreferenceActivity.class;
                                                intentA0E = C18N.A0E(context2, cls);
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                        case -932888519:
                                            if (strA0w.equals("gdpr_consents")) {
                                                String queryParameter2 = data.getQueryParameter(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
                                                String queryParameter3 = data.getQueryParameter("extra_data");
                                                intentA0E = C18N.A0E(context2, MessagingConsentsActivity.class);
                                                if (queryParameter2 != null) {
                                                    intentA0E.putExtra(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, queryParameter2);
                                                }
                                                if (queryParameter3 != null) {
                                                    intentA0E.putExtra("extra_data", queryParameter3);
                                                }
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                        case 323920916:
                                            if (strA0w.equals("contactsupload")) {
                                                i = 380;
                                                intentA0E = C4TN.A00(context2, AbstractC44809L6o.A00(i));
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                        case 858894165:
                                            if (strA0w.equals("bugreporter")) {
                                                String queryParameter4 = data.getQueryParameter("bug_report_source");
                                                Bundle bundleA0G3 = C18N.A0G();
                                                bundleA0G3.putCharSequence("bug_report_source", queryParameter4);
                                                listenableFutureA00 = c83493uC.A0B(context2, AbstractC76803hP.A03(), bundleA0G3, C0RG.A0u);
                                                break;
                                            } else {
                                                listenableFutureA00 = new C1FJ(z2);
                                                break;
                                            }
                                        case 1223447349:
                                            if (strA0w.equals("profilepicture")) {
                                                i = 524;
                                                intentA0E = C4TN.A00(context2, AbstractC44809L6o.A00(i));
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                        case 1236628759:
                                            if (strA0w.equals("montage")) {
                                                cls = MontagePreferenceActivity.class;
                                                intentA0E = C18N.A0E(context2, cls);
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                        case 1349288054:
                                            if (strA0w.equals(AbstractC56223RyW.A00(213))) {
                                                cls = SecurityAlertsActivity.class;
                                                intentA0E = C18N.A0E(context2, cls);
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                        case 1694634008:
                                            if (strA0w.equals("enablechatheads")) {
                                                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c206279qR.A00.get();
                                                if (((L77) C272118f.A01(65777)).A0B()) {
                                                    C18N.A1I(fbSharedPreferences.edit(), C24N.A09, true);
                                                    z2 = true;
                                                    listenableFutureA00 = new C1FJ(z2);
                                                    break;
                                                } else {
                                                    listenableFutureA00 = c83493uC.A06(context2, intent, C18N.A0E(context2, ChatHeadsInterstitialNuxLauncherActivity.class));
                                                    break;
                                                }
                                            }
                                        case 2091526674:
                                            if (strA0w.equals("retryprofilephotoupload")) {
                                                listenableFutureA00 = C1E6.A09(Boolean.valueOf(nOx.A07()));
                                                break;
                                            }
                                            break;
                                        case 2140278243:
                                            if (strA0w.equals("messengeronlypasswordsetup")) {
                                                intentA0E = C18N.A0E(context2, AccountPasswordSetupActivity.class);
                                                intentA0E.putExtra(ECE.A00(160), "started_feature_from_qp");
                                                listenableFutureA00 = c83493uC.A06(context2, intent, intentA0E);
                                                break;
                                            }
                                            listenableFutureA00 = new C1FJ(z2);
                                            break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
            if (uri != null && uri.getAuthority() != null && (uri.getAuthority().equals("com.facebook.katana") || uri.getAuthority().equals("com.facebook.wakizashi"))) {
                Context context3 = c83483uB.A02;
                boolean z3 = true;
                SsoSource ssoSource = new SsoSource(1, "com.facebook.auth.login");
                Account accountA00 = AbstractC156027To.A00(context3, "com.facebook.auth.login");
                FirstPartySsoSessionInfo firstPartySsoSessionInfoA00 = accountA00 == null ? null : C56X.A00(accountA00, context3, ssoSource);
                if (listenableFutureA00 != null || firstPartySsoSessionInfoA00 == null || (str = firstPartySsoSessionInfoA00.A08) == null) {
                    z3 = false;
                    if (!z3) {
                    }
                } else if (intent.getData() == null || intent.getData().getAuthority() == null) {
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                    if (!fbUserSessionImpl.A04 && !str.equals(fbUserSessionImpl.A00)) {
                        if (C18N.A1X(C18N.A0N(c83483uB.A0M), 18309759118890329L)) {
                            C24750yX.A0G(fbUserSession, 0);
                            HashMap mapA0w = AnonymousClass001.A0w();
                            if (intent.hasExtra("extra_launch_uri") && (stringExtra = intent.getStringExtra("extra_launch_uri")) != null) {
                                String str3 = C33651cP.A0c;
                                C24750yX.A0G(str3, 1);
                                if (stringExtra.startsWith(str3)) {
                                    try {
                                        String path = new URI(stringExtra).getPath();
                                        C24750yX.A0C(path);
                                        String strA015 = new C03L("[^\\d]").A01(path, "");
                                        if (strA015.length() != 0) {
                                            String strA0b = AbstractC10760Rg.A0b(str3, strA015, '/');
                                            C24750yX.A0G(strA0b, 1);
                                            if (stringExtra.startsWith(strA0b)) {
                                                mapA0w.put("user_id", strA015);
                                                Long lA0g = AbstractC18180ln.A0g(strA015);
                                                mapA0w.put("thread_view_messages_init_params", ((C30193ECk) AbstractC272018e.A05(100209)).A02(context3, intent, lA0g != null ? ((C51S) C28231Dh.A01(context3, 65901)).A02(lA0g.longValue()) : null));
                                            }
                                        }
                                    } catch (URISyntaxException e2) {
                                        C18960nH.A0K("IntentExtraHandler", "cannot create a uri for deeplink %s", e2, stringExtra);
                                    }
                                }
                            }
                            if (((C469524r) c83483uB.A0L.get()).A02()) {
                                String strA006 = firstPartySsoSessionInfoA00.A00(AbstractC93724aA.A00(287));
                                boolean z4 = c83483uB.A01;
                                if (strA006 == null) {
                                    strA006 = str;
                                }
                                A0E(context3, strA006, mapA0w, z4);
                            } else {
                                A0E(context3, str, mapA0w, c83483uB.A01);
                            }
                        }
                        if (!z3) {
                        }
                    }
                } else {
                    String authority2 = intent.getData().getAuthority();
                    if ((authority2.equals(C18M.A00(947)) || authority2.equals("page_settings_notification")) && AbstractC272018e.A05(98345) != null) {
                        if (!str.equals(((ViewerContext) AbstractC272018e.A05(98345)).mUserId)) {
                        }
                    }
                }
            } else if (listenableFutureA00 == null) {
                Uri data2 = intent.getData();
                Preconditions.checkNotNull(data2);
                if ("mtouch_diode".equals(data2.getQueryParameter("src"))) {
                    String queryParameter5 = intent.getData().getQueryParameter("vcuid");
                    String str4 = ((FbUserSessionImpl) c83483uB.A03).A00;
                    c83483uB.A0G.get();
                    if (C83923vA.A02(intent) && queryParameter5 != null) {
                        NPK npk = (NPK) c83483uB.A04.get();
                        boolean zEquals = queryParameter5.equals(str4);
                        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) npk.A02.get()), C1OD.A04, AbstractC44809L6o.A00(24));
                        if (c62112rgA00.isSampled()) {
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            if (npk.A01) {
                                mapA0w2.put(NHM.A00(C0RG.A0D), ConstantsKt.CAMERA_ID_BACK);
                            }
                            if (!AbstractC29281Ij.A0A(str4)) {
                                mapA0w2.put(NHM.A00(C0RG.A15), str4);
                            }
                            if (!AbstractC29281Ij.A0A(queryParameter5)) {
                                mapA0w2.put(NHM.A00(C0RG.A03), queryParameter5);
                            }
                            mapA0w2.put(NHM.A00(C0RG.A0I), String.valueOf(zEquals));
                            c62112rgA00.A7f("event", EnumC46611MHt.A11.name);
                            c62112rgA00.A6Z("extra", mapA0w2);
                            c62112rgA00.Beo();
                        }
                    }
                    intent.putExtra("extra_account_switch_redirect_source", EEG.A0R.sourceName);
                    z = !str4.equals(queryParameter5);
                } else {
                    z = false;
                }
                Uri data3 = intent.getData();
                if (data3 != null) {
                    boolean zEqualsIgnoreCase = "false".equalsIgnoreCase(data3.getQueryParameter("show_multiaccount"));
                    if (((Boolean) AbstractC272018e.A05(81920)).booleanValue() && z && !zEqualsIgnoreCase) {
                        Context context4 = c83483uB.A02;
                        C28051Cd c28051Cd2 = SwitchAccountActivity.A0G;
                        Intent intentA0E3 = C18N.A0E(context4, SwitchAccountActivity.class);
                        intentA0E3.setFlags(67108864);
                        Uri data4 = intent.getData();
                        Preconditions.checkNotNull(data4);
                        String queryParameter6 = data4.getQueryParameter("vcuid");
                        intentA0E3.setAction("com.facebook.messaging.accountswitch.TRIGGER_DIODE");
                        intentA0E3.putExtra("mtouch_diode_user_id", queryParameter6);
                        listenableFutureA00 = c83483uB.A0O.A06(context4, intent, intentA0E3);
                    } else {
                        Uri data5 = intent.getData();
                        if (data5 != null) {
                            if (data5.getLastPathSegment() != null && intent.hasExtra("adId") && intent.hasExtra("adImpressionClientToken")) {
                                String lastPathSegment = data5.getLastPathSegment();
                                String stringExtra2 = intent.getStringExtra("adImpressionClientToken");
                                String stringExtra3 = intent.getStringExtra("adId");
                                String stringExtra4 = intent.getStringExtra("fb_messaging_surface_hierarchy");
                                c83483uB.A09.get();
                                C24750yX.A0G(fbUserSession, 0);
                                C24750yX.A0G(lastPathSegment, 1);
                                C4SL c4sl = C4SL.UNKNOWN;
                                if (stringExtra4 != null) {
                                    if (AbstractC18130li.A0V(stringExtra4, C18M.A00(100), false)) {
                                        c4sl = C4SL.PAGE_MOBILE_FEED;
                                    } else if (AbstractC18130li.A0V(stringExtra4, "story", false)) {
                                        c4sl = C4SL.PAGE_MOBILE_STORY;
                                    } else if (AbstractC18130li.A0V(stringExtra4, "reels_tab", false)) {
                                        c4sl = C4SL.PAGE_MOBILE_REELS;
                                    }
                                }
                                C4Ui.A00(c4sl, lastPathSegment, null, stringExtra3, stringExtra2);
                            }
                            C4O3 c4o32 = (C4O3) c83483uB.A08.get();
                            Context context5 = c83483uB.A02;
                            C83493uC c83493uC2 = c83483uB.A0O;
                            Uri data6 = intent.getData();
                            listenableFutureA00 = null;
                            listenableFutureA00 = null;
                            if (data6 != null) {
                                String queryParameter7 = data6.getQueryParameter("is_stale_user");
                                if (queryParameter7 != null && queryParameter7.equals(ConstantsKt.CAMERA_ID_BACK)) {
                                    C0M4 c0m4 = c4o32.A01;
                                    ((C37931kS) c0m4.get()).A07(EnumC46611MHt.A1N);
                                    ((C37931kS) c0m4.get()).A09("");
                                }
                                String authority3 = data6.getAuthority();
                                if (authority3 != null) {
                                    intent.setDataAndType(data6.buildUpon().authority(C4O3.A00(authority3.toLowerCase(Locale.US))).build(), intent.getType());
                                    listenableFutureA00 = ((EN6) c4o32.A02.get()).A00(context5, intent, fbUserSession, c83493uC2);
                                }
                            }
                        } else {
                            Preconditions.checkNotNull(data5);
                        }
                    }
                } else {
                    Preconditions.checkNotNull(data3);
                }
                throw C0RU.createAndThrow();
            }
        }
        C92714Vu c92714Vu = (C92714Vu) c83483uB.A0Q.get();
        Bundle extras3 = intent.getExtras();
        return (extras3 == null || !extras3.getBoolean("is_from_messenger_button", false)) ? listenableFutureA00 != null ? listenableFutureA00 : new C1FJ(false) : A0C(extras3, c92714Vu, listenableFutureA00);
    }

    public static ListenableFuture A09(final Intent intent, final Uri uri, final C83483uB c83483uB, final Integer num) throws Exception {
        if ("messaging_notification_click_from_tray".equals(intent.getStringExtra("event_type_extra")) || "messaging_notification_click_from_action_view".equals(intent.getStringExtra("event_type_extra"))) {
            Bundle extras = intent.getExtras();
            ((C5JQ) c83483uB.A0E.get()).A01(intent, extras, c83483uB.A03, __redex_internal_original_name);
            if (extras != null) {
                c83483uB.A0N.A04(extras.getString("notif_android_tag"), (HashMap) extras.get("event_params"), extras.getInt("notif_android_id"));
            }
        }
        Uri data = intent.getData();
        boolean z = false;
        if (data != null && data.isHierarchical() && data.isAbsolute()) {
            z = true;
        }
        if (!z) {
            return new C1FJ(C18N.A0g());
        }
        if (intent.getData() == null || !(!EnumC08810Hd.A00(r0).isEmpty())) {
            return A0A(intent, uri, c83483uB, num);
        }
        final SettableFuture settableFuture = new SettableFuture();
        final Uri data2 = intent.getData();
        if (data2 == null) {
            return new C1FJ(C18N.A0g());
        }
        final C0V4 c0v4 = (C0V4) AbstractC272018e.A07(c83483uB.A02, 277);
        try {
            HashSet hashSetA00 = EnumC08810Hd.A00(data2);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            NavigableSet<C0UV> navigableSetDescendingSet = c0v4.A02.descendingSet();
            C0UV c0uv = null;
            if (navigableSetDescendingSet != null) {
                EnumC08810Hd enumC08810Hd = null;
                for (C0UV c0uv2 : navigableSetDescendingSet) {
                    if (c0uv == null) {
                        EnumC08810Hd enumC08810Hd2 = c0uv2.A00;
                        if (hashSetA00.contains(enumC08810Hd2)) {
                            enumC08810Hd = enumC08810Hd2;
                            c0uv = c0uv2;
                        }
                    }
                    hashSetA0x.addAll(c0uv2.A00.A02());
                }
                if (c0uv != null && enumC08810Hd != null) {
                    String strA01 = enumC08810Hd.A01(data2);
                    if (TextUtils.isEmpty(strA01)) {
                        throw new C11790Vt("Empty keyID in URL");
                    }
                    final C0VC c0vc = new C0VC();
                    c0vc.A00 = c0uv;
                    c0vc.A02 = hashSetA0x;
                    c0vc.A01 = strA01;
                    final String str = ((FbUserSessionImpl) c83483uB.A03).A00;
                    final C0VE c0ve = new C0VE() { // from class: X.4X0
                        @Override // p000X.C0VE
                        public void onFailure(Throwable th) {
                            SettableFuture settableFuture2 = settableFuture;
                            C83483uB c83483uB2 = c83483uB;
                            settableFuture2.setFuture(C83483uB.A0A(intent, uri, c83483uB2, num));
                        }

                        @Override // p000X.C0VE
                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException {
                            try {
                                Intent intent2 = intent;
                                C83483uB c83483uB2 = c83483uB;
                                C28051Cd c28051Cd = C83483uB.A0W;
                                AbstractC07730Ca.A03(c83483uB2.A02, intent2, "FACEBOOK_SIGNED_URI");
                                settableFuture.setFuture(C83483uB.A0A(intent2, uri, c83483uB2, num));
                            } catch (C0FY e) {
                                C83483uB c83483uB3 = c83483uB;
                                C28051Cd c28051Cd2 = C83483uB.A0W;
                                C18N.A0I(c83483uB3.A0A).softReport(C83483uB.__redex_internal_original_name, "Unable to upgrade SignedUri trust level", e);
                                settableFuture.setFuture(C83483uB.A0A(intent, uri, c83483uB3, num));
                            }
                        }
                    };
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final C0U3 c0u3A00 = C0U3.A00(strA01);
                    final C11160Td c11160Td = c0v4.A01;
                    final C0VE c0ve2 = new C0VE() { // from class: X.0VD
                        @Override // p000X.C0VE
                        public void onFailure(Throwable th) {
                            c0ve.onFailure(th);
                        }

                        @Override // p000X.C0VE
                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                            Integer num2;
                            Signature signature;
                            Integer num3;
                            C11310Tu c11310Tu = (C11310Tu) obj;
                            try {
                                C0V4 c0v42 = c0v4;
                                C0VC c0vc2 = c0vc;
                                Uri uri2 = data2;
                                PublicKey publicKey = c11310Tu.A02;
                                String str2 = str;
                                Set set = c0vc2.A02;
                                String queryParameter = uri2.getQueryParameter("__fbs_v2_s");
                                if (TextUtils.isEmpty(queryParameter)) {
                                    throw new C0VL("Missing signature parameter");
                                }
                                TreeMap treeMap = new TreeMap();
                                Iterator<String> it = uri2.getQueryParameterNames().iterator();
                                while (it.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(it);
                                    if (!set.contains(strA0h)) {
                                        treeMap.put(strA0h, uri2.getQueryParameter(strA0h));
                                    }
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(treeMap.size());
                                Iterator itA10 = AnonymousClass001.A10(treeMap);
                                while (itA10.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                    arrayListA0u.add(AbstractC10760Rg.A0k(AnonymousClass001.A0j(entryA13), InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, AnonymousClass001.A0i(entryA13)));
                                }
                                String strA0k = AbstractC10760Rg.A0k(uri2.buildUpon().clearQuery().build().toString(), "?", TextUtils.join("&", arrayListA0u));
                                try {
                                    String queryParameter2 = uri2.getQueryParameter("__fbs_v2_sa");
                                    if (TextUtils.isEmpty(queryParameter2)) {
                                        throw new C11560Uu("Missing signature algorithm param");
                                    }
                                    try {
                                        try {
                                            if (queryParameter2.equals("RS256")) {
                                                num3 = C0RG.A00;
                                            } else {
                                                if (!queryParameter2.equals("ES256")) {
                                                    throw AnonymousClass001.A0L(queryParameter2);
                                                }
                                                num3 = C0RG.A01;
                                            }
                                            signature = Signature.getInstance(num3.intValue() != 0 ? "SHA256withECDSA" : "SHA256withRSA");
                                        } catch (IllegalArgumentException unused) {
                                            if (queryParameter2.equals("SHA256withRSA")) {
                                                num2 = C0RG.A00;
                                            } else {
                                                if (!queryParameter2.equals("SHA256withECDSA")) {
                                                    throw AnonymousClass001.A0L("Unrecognized JCA algorithm");
                                                }
                                                num2 = C0RG.A01;
                                            }
                                            signature = Signature.getInstance(num2.intValue() != 0 ? "SHA256withECDSA" : "SHA256withRSA");
                                        }
                                        signature.initVerify(publicKey);
                                        signature.update(strA0k.getBytes("UTF-8"));
                                        if (signature.verify(Base64.decode(queryParameter, 8))) {
                                            EnumC08810Hd[] enumC08810HdArr = EnumC08810Hd.A00;
                                            String queryParameter3 = uri2.getQueryParameter("__fbs_uh");
                                            String queryParameter4 = uri2.getQueryParameter("__fbs_un");
                                            if (!TextUtils.isEmpty(queryParameter3)) {
                                                if (TextUtils.isEmpty(str2)) {
                                                    throw new C0US("Unable to validate user-bound SignedUri for logged out user");
                                                }
                                                if (TextUtils.isEmpty(queryParameter4)) {
                                                    throw new C0US("Missing nonce URL parameter");
                                                }
                                                Mac mac = Mac.getInstance("HmacSHA256");
                                                byte[] bArrDecode = Base64.decode(queryParameter4, 8);
                                                byte[] bArrDecode2 = Base64.decode(queryParameter3, 8);
                                                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "HmacSHA256");
                                                try {
                                                    byte[] bytes = str2.getBytes("UTF-8");
                                                    mac.init(secretKeySpec);
                                                    mac.update(bytes);
                                                    if (!MessageDigest.isEqual(mac.doFinal(), bArrDecode2)) {
                                                        throw new C0US("User ID does not match the user ID embedded in the URL");
                                                    }
                                                } catch (UnsupportedEncodingException unused2) {
                                                    throw new C0US("Unable to get bytes from nonce URL parameter");
                                                }
                                            }
                                            String queryParameter5 = uri2.getQueryParameter("__fbs_expires");
                                            if (TextUtils.isEmpty(queryParameter5)) {
                                                throw new C11960Wm("Missing expiration parameter");
                                            }
                                            try {
                                                if (Long.parseLong(queryParameter5, 10) - System.currentTimeMillis() < 0) {
                                                    throw new C11960Wm("Past expiration");
                                                }
                                            } catch (NumberFormatException e) {
                                                throw new C11960Wm(AbstractC10760Rg.A0k("Cannot parse expiration parameter value '", queryParameter5, "' as base 10"), e);
                                            }
                                        }
                                        c0v42.A00.Bha(uri2, System.currentTimeMillis() - jCurrentTimeMillis);
                                        c0ve.onSuccess(AnonymousClass001.A0K());
                                    } catch (IllegalArgumentException unused3) {
                                    }
                                } catch (C11560Uu | UnsupportedEncodingException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e2) {
                                    throw new C0VY("Platform error while validating signature", e2);
                                }
                            } catch (C0X4 e3) {
                                C0WD c0wd = c0v4.A00;
                                Uri uri3 = data2;
                                System.currentTimeMillis();
                                c0wd.BhZ(uri3, e3);
                                c0ve.onFailure(e3);
                            }
                        }
                    };
                    try {
                        try {
                            C11310Tu c11310TuB88 = c11160Td.A02.B88(c0u3A00);
                            if (c11310TuB88 != null) {
                                c0ve2.onSuccess(c11310TuB88);
                                return settableFuture;
                            }
                        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
                            c11160Td.A02.CpT(c0u3A00);
                        }
                    } catch (IOException e) {
                        c11160Td.A01.Bfy(c0u3A00, e);
                    }
                    c11160Td.A00.Av3(new C0VE() { // from class: X.0Tq
                        @Override // p000X.C0VE
                        public void onFailure(Throwable th) {
                            c0ve2.onFailure(th);
                        }

                        @Override // p000X.C0VE
                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                            C11310Tu c11310Tu = (C11310Tu) obj;
                            try {
                                c11160Td.A02.D0T(c11310Tu);
                                c0ve2.onSuccess(c11310Tu);
                            } catch (IOException e2) {
                                c11160Td.A01.Bfy(c0u3A00, e2);
                                c0ve2.onFailure(e2);
                            }
                        }
                    }, c0u3A00);
                    return settableFuture;
                }
            }
            throw new C11550Ut("No matching validators found for signature versions");
        } catch (C0X4 e2) {
            C18N.A0I(c83483uB.A0A).softReport(__redex_internal_original_name, "Unable to continue validating SignedUri", e2);
            settableFuture.setFuture(A0A(intent, uri, c83483uB, num));
            return settableFuture;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:434:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x05b5 A[PHI: r7 r11
      0x05b5: PHI (r7v6 java.lang.String) = (r7v9 java.lang.String), (r7v11 java.lang.String) binds: [B:479:0x05b3, B:468:0x0591] A[DONT_GENERATE, DONT_INLINE]
      0x05b5: PHI (r11v4 android.content.Intent) = (r11v6 android.content.Intent), (r11v8 android.content.Intent) binds: [B:479:0x05b3, B:468:0x0591] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x05d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ListenableFuture A0A(Intent intent, Uri uri, C83483uB c83483uB, Integer num) throws Exception {
        C35211fZ c35211fZ;
        FbUserSession fbUserSession;
        String str;
        String strA0k;
        Intent intentA00;
        C08860Hi c08860HiA00;
        Intent intent2;
        String stringExtra;
        boolean z;
        ComponentName component;
        String stringExtra2;
        String className;
        String stringExtra3;
        AbstractCollection abstractCollection;
        EnumC83853uz enumC83853uz;
        ListenableFuture c1fj;
        boolean z2;
        C48c c48cA0V;
        C28051Cd c28051Cd;
        if (intent.hasExtra("extra_monotonic_start_timestamp_ms")) {
            long longExtra = intent.getLongExtra("extra_monotonic_start_timestamp_ms", -1L);
            if (longExtra >= 0) {
                long jNow = longExtra - ((C0Js) c83483uB.A0U.get()).now();
                C81163pn c81163pn = ((C35211fZ) c83483uB.A0D.get()).A03.A00;
                if (c81163pn != null) {
                    c81163pn.A00(jNow);
                }
            }
        }
        Uri data = intent.getData();
        if (data != null && data.getBooleanQueryParameter("log_msgr_notif_delivery", false)) {
            C0M4 c0m4 = c83483uB.A0F;
            C4N9 c4n9 = (C4N9) c0m4.get();
            String queryParameter = data.getQueryParameter("recipient_id");
            String queryParameter2 = data.getQueryParameter("thread_fbid");
            String queryParameter3 = data.getQueryParameter(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM);
            String queryParameter4 = data.getQueryParameter("notif_type");
            String queryParameter5 = data.getQueryParameter("notif_id");
            String queryParameter6 = data.getQueryParameter("sender_id");
            C4UJ c4uj = (C4UJ) c4n9.A00.get();
            c4uj.A03 = queryParameter;
            c4uj.A05 = queryParameter2;
            c4uj.A00 = queryParameter3;
            c4uj.A02 = queryParameter4;
            c4uj.A01 = queryParameter5;
            c4uj.A04 = queryParameter6;
            ((C4N9) c0m4.get()).A01(c83483uB.A03);
        }
        if (intent.getSerializableExtra("show_inbox_with_filter") != null) {
            ((C35331fn) C1C7.A04(c83483uB.A03, 69567)).A00((EnumC28201Db) intent.getSerializableExtra("show_inbox_with_filter"));
        }
        if (intent.getBooleanExtra("force_show_inbox_filter_tabs", false)) {
            ((C35331fn) C1C7.A04(c83483uB.A03, 69567)).A01 = true;
        }
        if (!((C4BJ) c83483uB.A0R.get()).BYw()) {
            C0M4 c0m42 = c83483uB.A0G;
            c0m42.get();
            if (!C83923vA.A01(intent) && !C83933vB.A01(intent)) {
                c0m42.get();
                if (!(C83923vA.A01(intent))) {
                    Uri data2 = intent.getData();
                    if (data2 != null) {
                        List<String> pathSegments = data2.getPathSegments();
                        String authority = data2.getAuthority();
                        if (!TextUtils.isEmpty(authority) && pathSegments.size() == 1 && (authority.equals("user") || authority.equals(C18M.A00(195)))) {
                            String strA0w = C18N.A0w(pathSegments, 0);
                            C48c c48cA0V2 = C18P.A0V(c83483uB.A0C);
                            c48cA0V2.CkF(A0W, AbstractC10760Rg.A0k(authority, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, strA0w));
                            c48cA0V2.commit();
                        }
                        String queryParameter7 = data2.getQueryParameter("link");
                        if ("share".equals(authority) && !AbstractC29281Ij.A0A(queryParameter7) && "mtouch_diode".equals(data2.getQueryParameter("src"))) {
                            if (data2.getBooleanQueryParameter(ECE.A00(667), false)) {
                                boolean booleanQueryParameter = data2.getBooleanQueryParameter("is_group", false);
                                c48cA0V = ((FbSharedPreferences) c83483uB.A0C.get()).edit();
                                if (booleanQueryParameter) {
                                    c28051Cd = A0X;
                                    queryParameter7 = AbstractC10760Rg.A0Z(queryParameter7, ",1");
                                } else {
                                    c48cA0V.CkF(A0X, AbstractC10760Rg.A0k(queryParameter7, ",1,", data2.getQueryParameter(ECE.A00(51))));
                                    c48cA0V.commit();
                                }
                            } else {
                                c48cA0V = C18P.A0V(c83483uB.A0C);
                                c28051Cd = A0X;
                            }
                            c48cA0V.CkF(c28051Cd, queryParameter7);
                            c48cA0V.commit();
                        }
                    }
                    return A0B(intent, c83483uB);
                }
            }
        }
        if (intent.getBooleanExtra("is_from_fb4a", false)) {
            String stringExtra4 = intent.getStringExtra("trigger");
            C35211fZ c35211fZ2 = (C35211fZ) c83483uB.A0D.get();
            fbUserSession = c83483uB.A03;
            c35211fZ2.A04(fbUserSession, stringExtra4);
        } else {
            if (intent.getBooleanExtra("is_diode", false)) {
                c35211fZ = (C35211fZ) c83483uB.A0D.get();
                fbUserSession = c83483uB.A03;
                str = "diode";
            } else {
                boolean booleanExtra = intent.getBooleanExtra("from_notification", false);
                c35211fZ = (C35211fZ) c83483uB.A0D.get();
                fbUserSession = c83483uB.A03;
                if (booleanExtra) {
                    str = "tap_system_tray_notification";
                } else {
                    C1SJ c1sj = c35211fZ.A01;
                    if (c1sj.A05() == null) {
                        c1sj.A0C(fbUserSession, "from_other_app");
                    }
                    c35211fZ.A02.A08("click_point", "from_other_app");
                }
            }
            c35211fZ.A04(fbUserSession, str);
        }
        Integer num2 = C0RG.A00;
        if (num == num2) {
            c83483uB.A0H.get();
            Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
            CharSequence charSequence = resultsFromIntent != null ? resultsFromIntent.getCharSequence("voice_reply") : null;
            if (TextUtils.isEmpty(charSequence)) {
                c83483uB.A05.get();
                Context context = c83483uB.A02;
                String action = intent.getAction();
                if ("com.facebook.orca.notify.ACTION_LIKE".equals(action)) {
                    ((MessagingPerformanceLogger) C272118f.A01(66918)).A0O();
                    c1fj = ((C32946Ffl) AbstractC272018e.A07(context, 100485)).A00(intent, fbUserSession);
                } else {
                    if ("com.facebook.orca.notify.ACTION_SET_RESPOND_REMINDER".equals(action)) {
                        FVQ fvq = (FVQ) AbstractC272018e.A07(context, 99929);
                        C24750yX.A0G(fbUserSession, 0);
                        C40991qj.A01(intent);
                        InterfaceC76673fl interfaceC76673fl = fvq.A00.A00.A00;
                        AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 16694);
                        ThreadKey threadKeyA00 = C40991qj.A00(intent);
                        if (threadKeyA00 == null) {
                            z2 = false;
                        } else {
                            ((C45E) AbstractC272018e.A09(interfaceC76673fl, 66317)).AFz(threadKeyA00, "SetReminder");
                            ((C32864Fdc) C273418w.A0D(fvq.A01)).A00(fbUserSession, threadKeyA00, ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS);
                            z2 = true;
                        }
                    } else if ("com.facebook.orca.notify.ACTION_MARK_AS_READ".equals(action)) {
                        ((MessagingPerformanceLogger) C272118f.A01(66918)).A0O();
                        C4U3 c4u3 = (C4U3) AbstractC272018e.A05(67128);
                        C40991qj.A01(intent);
                        C40991qj c40991qj = (C40991qj) C1C7.A04(fbUserSession, 16694);
                        ThreadKey threadKeyA002 = C40991qj.A00(intent);
                        EnumC83273tb enumC83273tbA00 = AbstractC30191ECi.A00(intent);
                        boolean zA1W = C18O.A1W(C02P.A0Q, c4u3.A02.get());
                        if (threadKeyA002 == null) {
                            C18960nH.A0G("MarkAsReadIntentHandler", "Failed to send like due to null thread key.");
                            if (zA1W) {
                                c4u3.A00.get();
                            }
                            z2 = Boolean.FALSE;
                        } else {
                            c40991qj.A04(threadKeyA002, true);
                            if (zA1W) {
                                ((C82823sl) c4u3.A00.get()).A0I(null, threadKeyA002, enumC83273tbA00, "read", true);
                                C5JT c5jt = (C5JT) c4u3.A01.get();
                                if (enumC83273tbA00 == EnumC83273tb.A2d) {
                                    C5JT.A01(threadKeyA002, c5jt, "notification_mark_as_read_action_success");
                                }
                            }
                            z2 = Boolean.TRUE;
                        }
                    } else {
                        c1fj = null;
                    }
                    c1fj = new C1FJ(z2);
                }
            } else {
                c1fj = C34108G5t.A00(intent, fbUserSession, (C34108G5t) c83483uB.A0I.get(), charSequence.toString(), "voice_reply_intent", false);
            }
            if (c1fj != null) {
                return c1fj;
            }
        }
        Uri data3 = intent.getData();
        String className2 = null;
        if (data3 != null) {
            String string = data3.toString();
            Context context2 = c83483uB.A02;
            Intent intentA02 = AbstractC83583uP.A02(context2, null, string);
            if (intentA02 == null) {
                strA0k = AbstractC10760Rg.A0k(data3.getScheme(), "://", data3.getAuthority());
                intentA02 = AbstractC83583uP.A02(context2, null, strA0k);
            } else {
                strA0k = null;
            }
            C0M4 c0m43 = c83483uB.A0M;
            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m43.get())).Ac4(2324151110471863323L)) {
                AbstractC19670oU abstractC19670oUA00 = AbstractC08840Hg.A00(context2, intent);
                String strBGD = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m43.get())).BGD(18871051211769462L);
                if (strBGD == null) {
                    strBGD = "";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    Map map = (Map) C37991kY.A00().A0S(strBGD, Map.class);
                    for (Object obj : map.keySet()) {
                        if (obj instanceof String) {
                            Object obj2 = map.get(obj);
                            if (obj2 instanceof String) {
                                String str2 = (String) obj2;
                                int iHashCode = str2.hashCode();
                                if (iHashCode != -1924094359) {
                                    if (iHashCode != -1546370392) {
                                        if (iHashCode == -1546361114 && str2.equals("SAME_KEY")) {
                                            enumC83853uz = EnumC83853uz.A06;
                                            linkedHashMap.put(obj, enumC83853uz);
                                        }
                                    } else if (str2.equals("SAME_APP")) {
                                        enumC83853uz = EnumC83853uz.A05;
                                        linkedHashMap.put(obj, enumC83853uz);
                                    }
                                } else if (str2.equals("PUBLIC")) {
                                    enumC83853uz = EnumC83853uz.A04;
                                    linkedHashMap.put(obj, enumC83853uz);
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                C4UO c4uo = (C4UO) c83483uB.A0P.get();
                synchronized (C08860Hi.class) {
                    c08860HiA00 = C08860Hi.A01.A00(c4uo);
                }
                if (strA0k == null) {
                    strA0k = string;
                }
                C24750yX.A0G(c08860HiA00, 0);
                intentA00 = c08860HiA00.A00(context2, abstractC19670oUA00, strA0k, linkedHashMap);
                if (intentA00 != null) {
                    intent2 = intentA00;
                } else {
                    intent2 = intentA02;
                    z = intentA02 != null;
                    if (num != C0RG.A0C && intentA02 != null && (stringExtra = intentA02.getStringExtra("access_scope")) != null && EnumC83853uz.valueOf(stringExtra).equals(EnumC83853uz.A06)) {
                        return new C1FJ(false);
                    }
                    if (className2 == null) {
                        Intent intentA10 = ((C3v0) c83483uB.A0T.get()).A10(context2, intent, fbUserSession, className2);
                        if (intentA10 != null) {
                            return A02(context2, intent, intentA10, intentA02, c83483uB, num2, string);
                        }
                        if (intentA00 != null) {
                            return C1E6.A09(Boolean.valueOf(AbstractC10200Or.A09(context2, intentA00)));
                        }
                    }
                }
                InterfaceC12540aG interfaceC12540aGA00 = AbstractC187008qz.A00();
                LruCache lruCache = C0C4.A00;
                Uri uri2 = Uri.parse(string);
                Map map2 = AbstractC08930Hp.A00;
                C24750yX.A0G(interfaceC12540aGA00, 1);
                if (uri2 != null) {
                    C56332fO c56332fO = new C56332fO(C1NF.A00((C1NF) interfaceC12540aGA00, C1OD.A02, "unified_security_deep_link"), 219);
                    if (c56332fO.A00.isSampled()) {
                        C0HX c0hx = new C0HX();
                        String host = uri2.getHost();
                        if (host != null && (abstractCollection = (AbstractCollection) AbstractC08930Hp.A00.get(host)) != null) {
                            c0hx.A02((String[]) abstractCollection.toArray(new String[0]));
                        }
                        AnonymousClass089 anonymousClass089A03 = new C0Ha().A03(uri2, c0hx.A00());
                        C0H5 c0h5A00 = AbstractC07730Ca.A00(context2, intent);
                        String strA05 = c0h5A00 != null ? c0h5A00.A05() : null;
                        if (intent2 != null) {
                            stringExtra2 = intent2.getStringExtra(!intent2.hasExtra("matched_pattern") ? "route_name" : "matched_pattern");
                            ComponentName component2 = intent2.getComponent();
                            if (component2 != null) {
                                className = component2.getClassName();
                                if (className != null && intent2.hasExtra("target_fragment")) {
                                    className = AbstractC10760Rg.A0P(className, ':', intent2.getIntExtra("target_fragment", -1));
                                }
                            }
                            stringExtra3 = !intent2.hasExtra("access_scope") ? intent2.getStringExtra("access_scope") : intent2.getStringExtra("accessScope");
                            c56332fO.A0C("callsite", "dfa");
                            c56332fO.A0A("has_family_caller", Boolean.valueOf(AnonymousClass001.A1S(strA05)));
                            c56332fO.A0A("is_internal_resolution", Boolean.valueOf(intent.equals(AbstractC76803hP.A03())));
                            c56332fO.A0C("scheme", uri2.getScheme());
                            c56332fO.A0C("authority", uri2.getHost());
                            c56332fO.A0C("sanitized_path", anonymousClass089A03.A00);
                            c56332fO.A0C("sanitized_query", anonymousClass089A03.A01);
                            c56332fO.A0C("caller", strA05);
                            c56332fO.A0C("resolved_handler", className);
                            c56332fO.A0C("matched_pattern", stringExtra2);
                            c56332fO.A0C("access_scope", stringExtra3 != null ? C24750yX.A04(stringExtra3) : null);
                            c56332fO.A0A("is_failing_access", Boolean.valueOf(z));
                            c56332fO.Beo();
                        } else {
                            stringExtra2 = null;
                        }
                        className = null;
                        if (intent2 == null) {
                            stringExtra3 = null;
                        } else if (!intent2.hasExtra("access_scope")) {
                        }
                        c56332fO.A0C("callsite", "dfa");
                        c56332fO.A0A("has_family_caller", Boolean.valueOf(AnonymousClass001.A1S(strA05)));
                        c56332fO.A0A("is_internal_resolution", Boolean.valueOf(intent.equals(AbstractC76803hP.A03())));
                        c56332fO.A0C("scheme", uri2.getScheme());
                        c56332fO.A0C("authority", uri2.getHost());
                        c56332fO.A0C("sanitized_path", anonymousClass089A03.A00);
                        c56332fO.A0C("sanitized_query", anonymousClass089A03.A01);
                        c56332fO.A0C("caller", strA05);
                        c56332fO.A0C("resolved_handler", className);
                        c56332fO.A0C("matched_pattern", stringExtra2);
                        c56332fO.A0C("access_scope", stringExtra3 != null ? C24750yX.A04(stringExtra3) : null);
                        c56332fO.A0A("is_failing_access", Boolean.valueOf(z));
                        c56332fO.Beo();
                    }
                }
                if (intentA00 != null && (component = intentA00.getComponent()) != null) {
                    className2 = component.getClassName();
                }
                if (num != C0RG.A0C) {
                }
                if (className2 == null) {
                }
            } else {
                intentA00 = null;
            }
            if (intentA02 != null && ((intentA02.hasExtra("enforce_scope") && !intentA02.getBooleanExtra("enforce_scope", true)) || EndToEnd.isRunningEndToEndTest())) {
                ComponentName component3 = intentA02.getComponent();
                className2 = component3 != null ? component3.getClassName() : null;
                if (className2 != null) {
                }
            }
            if (intentA00 != null) {
            }
        }
        return A08(intent, uri, fbUserSession, c83483uB, num);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f4 A[PHI: r2
      0x01f4: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v18 java.lang.String) binds: [B:91:0x0039, B:99:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ListenableFuture A0B(Intent intent, C83483uB c83483uB) {
        String str;
        Uri data = intent.getData();
        Preconditions.checkNotNull(data);
        if ("mtouch_diode".equals(data.getQueryParameter("src"))) {
            intent.getData().getQueryParameter("vcuid");
            intent.putExtra("extra_account_switch_redirect_source", EEG.A0R.sourceName);
        }
        Uri data2 = intent.getData();
        Preconditions.checkNotNull(data2);
        String queryParameter = data2.getQueryParameter(ECE.A00(550));
        if (queryParameter == null) {
            List<String> pathSegments = data2.getPathSegments();
            if ("m.me".equals(data2.getAuthority()) && pathSegments.size() > 1 && "i".equals(C18N.A0w(pathSegments, 0).toLowerCase(Locale.US)) && (queryParameter = pathSegments.get(1)) != null) {
                ((C48256My8) c83483uB.A0K.get()).A00(c83483uB.A03, false, queryParameter);
            }
        }
        Uri data3 = intent.getData();
        if (data3 != null) {
            c83483uB.A0J.get();
            String host = data3.getHost();
            if ("msngr.com".equalsIgnoreCase(host) || "www.msngr.com".equalsIgnoreCase(host)) {
                C8JM c8jm = (C8JM) C1C7.A04(c83483uB.A03, 68187);
                Uri data4 = intent.getData();
                String strA00 = AbstractC165597oP.A00(72);
                if (data4 == null) {
                    C78343kV.A03.A05(strA00, "Logged out link open called without a uri", new Object[0]);
                } else {
                    String strA03 = C24750yX.A03(data4);
                    C56332fO c56332fOA00 = C8JM.A00(c8jm, "logged_out_link_opened");
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        LinkLogMetadata linkLogMetadataA00 = AbstractC33529Fr8.A00.A00(extras);
                        if (c56332fOA00 != null) {
                            c56332fOA00.A0C("open_link_from", linkLogMetadataA00.A01);
                            c56332fOA00.A0C("open_link_from_app_version", linkLogMetadataA00.A02);
                            c56332fOA00.A0C("links_referral_surface", linkLogMetadataA00.A05);
                            c56332fOA00.A0C(AbstractC165597oP.A00(100), strA03);
                            c56332fOA00.Beo();
                        }
                        C78343kV.A03.A05(strA00, "Event: %s. url: %s", "logged_out_link_opened", strA03);
                    } else {
                        if (c56332fOA00 != null) {
                            c56332fOA00.A0C(AbstractC165597oP.A00(100), strA03);
                            c56332fOA00.Beo();
                        }
                        C78343kV.A03.A05(strA00, "Event: %s. url: %s", "logged_out_link_opened", strA03);
                    }
                }
            } else {
                String path = data3.getPath();
                if (path != null) {
                    String host2 = data3.getHost();
                    if (!"facebook.com".equalsIgnoreCase(host2)) {
                        boolean z = AbstractC93724aA.A00(212).equalsIgnoreCase(host2);
                        if (!"messenger.com".equalsIgnoreCase(host2)) {
                            boolean z2 = AbstractC93724aA.A00(497).equalsIgnoreCase(host2);
                            if (z || z2) {
                                boolean zStartsWith = AbstractC76803hP.A0I(path).startsWith("/groupcall/link:");
                                boolean zStartsWith2 = AbstractC76803hP.A0I(path).startsWith("/room/");
                                if (!zStartsWith && !zStartsWith2) {
                                    String path2 = data3.getPath();
                                    if (path2 != null) {
                                        String host3 = data3.getHost();
                                        if (!"m.me".equalsIgnoreCase(host3)) {
                                            boolean z3 = "www.m.me".equalsIgnoreCase(host3);
                                            boolean zStartsWith3 = AbstractC76803hP.A0I(path2).startsWith("/v/");
                                            if (z3 && zStartsWith3) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Uri data5 = intent.getData();
        Preconditions.checkNotNull(data5);
        String authority = data5.getAuthority();
        if (authority != null && "m.me".equals(C4O3.A00(authority.toLowerCase(Locale.US)))) {
            C48624NCx c48624NCx = (C48624NCx) AbstractC272018e.A05(132381);
            Uri data6 = intent.getData();
            if (data6 == null) {
                throw AnonymousClass001.A0O();
            }
            List<String> pathSegments2 = data6.getPathSegments();
            N2N n2nA00 = null;
            if (!pathSegments2.isEmpty() && (str = pathSegments2.get(0)) != null && str.length() != 0) {
                if (pathSegments2.size() == 1) {
                    n2nA00 = AbstractC47235Mei.A00(C18N.A0w(pathSegments2, 0), null, null, null);
                } else if (pathSegments2.size() == 2) {
                    n2nA00 = AbstractC47235Mei.A00(C18N.A0w(pathSegments2, 1), C18N.A0w(pathSegments2, 0), null, null);
                }
            }
            C48624NCx.A00(n2nA00, c48624NCx);
        }
        c83483uB.A0S.get();
        Context context = c83483uB.A02;
        return c83483uB.A0O.A06(context, intent, new Intent(context, (Class<?>) LaunchScreenActivity.class));
    }

    public static ListenableFuture A0C(BaseBundle baseBundle, C92714Vu c92714Vu, ListenableFuture listenableFuture) {
        String str;
        c92714Vu.A01 = C273418w.A00(c92714Vu.A03);
        c92714Vu.A02 = baseBundle.getString("diode_trigger", "no_trigger");
        c92714Vu.A00 = baseBundle.getInt("inbox_count", -1);
        C0M4 c0m4 = c92714Vu.A04.A00;
        ((C35261ff) c0m4.get()).A01("a_m_diode_s");
        int iAtr = C273418w.A0B(c92714Vu.A05).Atr(C1DM.A0J, -1);
        if (iAtr != -1) {
            int i = c92714Vu.A00;
            C35261ff c35261ff = (C35261ff) c0m4.get();
            if (iAtr == i) {
                str = "a_m_diode_c";
            } else {
                c35261ff.A01("a_m_diode_i");
                if (iAtr < c92714Vu.A00) {
                    c35261ff = (C35261ff) c0m4.get();
                    str = "a_m_diode_l";
                }
            }
            c35261ff.A01(str);
        }
        return listenableFuture == null ? new C1FJ(false) : listenableFuture;
    }

    public static String A0D(BaseBundle baseBundle) {
        Preconditions.checkNotNull(baseBundle);
        return baseBundle.getString("intent_handler_delegate_arg1", "");
    }

    public static void A0E(Context context, String str, HashMap map, boolean z) {
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        Intent intentPutExtra = C18N.A0E(context, SwitchAccountActivity.class).putExtra("extra_account_switch_redirect_source", EEG.A0L.sourceName).putExtra("silent_switch_account", z).putExtra("extra_account_switch_target_uid", str);
        if (!map.isEmpty()) {
            intentPutExtra.putExtra(ECE.A00(505), map);
        }
        AbstractC10200Or.A09(context, intentPutExtra);
    }

    public static void A0F(Intent intent, Intent intent2, String str) {
        if (intent.hasExtra(str)) {
            intent2.putExtra(str, intent.getParcelableExtra(str));
        }
    }
}
