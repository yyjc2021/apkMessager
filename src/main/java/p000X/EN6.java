package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.business.bizrtc.pagertcsettings.PageAudioAndVideoCallsSettingActivity;
import com.facebook.messaging.business.plugins.adcreation.data.MessagingAdsIntentHandler;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.composer.keyboardsettings.MessengerKeyboardPreferenceActivity;
import com.facebook.messaging.fxcal.urihandler.FxCalUrlHandlerForMessengerActivity;
import com.facebook.messaging.invites.InviteLinkActivity;
import com.facebook.messaging.messengerprefs.OrcaNotificationPreferenceActivity;
import com.facebook.messaging.messengerprefs.advancedcrypto.readreceiptcontrol.activity.ReadReceiptPreferenceActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.prefs.MontagePreferenceActivity;
import com.facebook.messaging.nativepagereply.adcreation.interstitial.MessagingAdsInterstitialActivity;
import com.facebook.messaging.photos.setting.PhotosAndMediaPreferenceActivity;
import com.facebook.messaging.rtc.links.effectlink.ArEffectIntentHandler;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.ThirdPartyShareIntentHandler;
import com.facebook.messaging.shortlink.ThirdPartyShortlinkIntentHandler;
import com.facebook.messaging.threads.intents.UserThreadIntentHandler;
import com.facebook.messaging.wellbeing.harmfulcontent.safewebsitebrowsing.activity.SafeBrowsingActivity;
import com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign.BlockPeopleActivityV2;
import com.facebook.messaging.wellbeing.selfremediation.restrict.restrictedlist.p071ui.activity.RestrictedAccountsListActivity;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.messenger.neue.availability.MessengerAvailabilityPreferenceActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.p2p.messenger.common.intents.ThirdPartyPaymentAuthorityIntentHandler;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.rtc.interfaces.RtcCallVideoOptions;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserIdentifier;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes7.dex */
public final class EN6 {
    public InterfaceC76673fl A00;
    public final C0M4 A04 = ECF.A0W(null, 132481);
    public final C0M4 A05 = ECF.A0W(null, 100216);
    public final C0M4 A06 = ECF.A0W(null, 69219);
    public final C0M4 A07 = ECF.A0W(null, 100048);
    public final C0M4 A02 = ECF.A0W(null, 100049);
    public final C0M4 A09 = ECF.A0W(null, 100539);
    public final C0M4 A01 = ECF.A0W(null, 99638);
    public final C0M4 A08 = ECF.A0W(null, 99990);
    public final C0M4 A0A = ECF.A0W(null, 100214);
    public final C0M4 A03 = ECF.A0W(null, 67548);
    public final C0M4 A0B = ECF.A0W(null, 99789);

    public EN6(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1216:0x08a4, code lost:
    
        if ("channel".equals(r7) != false) goto L1223;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:1024:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:1030:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:1087:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:1413:0x0d88  */
    /* JADX WARN: Removed duplicated region for block: B:1443:0x0dfc  */
    /* JADX WARN: Removed duplicated region for block: B:1446:0x0e06  */
    /* JADX WARN: Removed duplicated region for block: B:1455:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:1654:0x12fb A[LOOP:4: B:1652:0x12f5->B:1654:0x12fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1657:0x131e  */
    /* JADX WARN: Removed duplicated region for block: B:1659:0x1322  */
    /* JADX WARN: Removed duplicated region for block: B:1662:0x135a  */
    /* JADX WARN: Removed duplicated region for block: B:1728:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1731:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1738:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:895:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A00(Context context, Intent intent, FbUserSession fbUserSession, C83493uC c83493uC) throws C0FX, NumberFormatException {
        String str;
        boolean z;
        Class cls;
        boolean zA0K;
        Uri data;
        String queryParameter;
        Uri uriBuild;
        GTB gtb;
        EnumC93794aH enumC93794aH;
        Intent intentA0E;
        Intent intentA03;
        String strA00;
        String str2;
        String str3;
        Class cls2;
        UserIdentifier userIdentifier;
        String path;
        C0M4 c0m4;
        String strA002;
        Iterator it;
        boolean zA04;
        boolean z2;
        List<String> pathSegments;
        List<String> pathSegments2;
        List<String> pathSegments3;
        Bundle bundleA0G;
        int i;
        ListenableFuture listenableFutureA0A;
        String queryParameter2;
        String scheme;
        String scheme2;
        Intent intentA1B;
        C10E c10eA0M;
        boolean z3;
        boolean zAreEqual;
        boolean zAreEqual2;
        ThreadKey threadKeyA01;
        String strA003;
        boolean z4;
        String authority;
        ListenableFuture listenableFuture;
        String strA004;
        String queryParameter3;
        Uri data2;
        String queryParameter4;
        CLQ clq;
        String queryParameter5;
        String queryParameter6;
        boolean z5;
        Intent intent2 = intent;
        String authority2 = intent2.getData().getAuthority();
        switch (authority2.hashCode()) {
            case -1984277824:
                if (!authority2.equals("msg_messaging_ad_creation_education_from_qp")) {
                    return null;
                }
                C33837Fwf c33837Fwf = (C33837Fwf) this.A05.get();
                C24750yX.A0H(fbUserSession, 1, c83493uC);
                C273418w.A0G(c33837Fwf.A00);
                if (!C18N.A1X(C1CO.A08(), 36321958601771464L)) {
                    Intent intentA0E2 = C18N.A0E(context, MessagingAdsInterstitialActivity.class);
                    intentA0E2.putExtra("entry_point", CLQ.A02.serverValue);
                    AbstractC22359AkK.A16(context, intentA0E2);
                    return AbstractC76803hP.A0E(true);
                }
                String str4 = ((FbUserSessionImpl) fbUserSession).A02;
                Intent intentA05 = AbstractC76803hP.A05(context, intent2);
                intentA05.putExtra(AbstractC76793hO.A00(568), true);
                intentA05.putExtra("page_id", str4);
                return c83493uC.A06(context, intent2, intentA05);
            case -1558003124:
                str3 = "user-thread";
                if (authority2.equals(str3)) {
                    return null;
                }
                UserThreadIntentHandler userThreadIntentHandler = (UserThreadIntentHandler) this.A09.get();
                int iA04 = AbstractC93754aD.A04(fbUserSession, c83493uC, 1);
                Uri data3 = intent2.getData();
                zA0K = false;
                if (data3 != null) {
                    String queryParameter7 = data3.getQueryParameter("invite_token");
                    if (queryParameter7 != null) {
                        ((C32903FeQ) userThreadIntentHandler.A00.get()).A00(fbUserSession, queryParameter7);
                    }
                    List<String> pathSegments4 = data3.getPathSegments();
                    if (!pathSegments4.isEmpty()) {
                        String str5 = pathSegments4.get(0);
                        C24750yX.A0F(str5);
                        try {
                            try {
                            } catch (NumberFormatException e) {
                                AbstractC19000nL.A04("UserThreadIntentHandler", "Failed to parse user ID from third party app", e);
                            }
                        } catch (Throwable unused) {
                        }
                        if (Long.parseLong(str5) > 0) {
                            z3 = true;
                            if (z3) {
                                boolean zAreEqual3 = C24750yX.areEqual(data3.getQueryParameter("is_ai"), ConstantsKt.CAMERA_ID_BACK);
                                if (pathSegments4.size() == iA04) {
                                    zAreEqual2 = C24750yX.areEqual(pathSegments4.get(1), "bot");
                                    zAreEqual = C24750yX.areEqual(pathSegments4.get(1), "phone");
                                } else {
                                    zAreEqual = false;
                                    zAreEqual2 = false;
                                }
                                String queryParameter8 = data3.getQueryParameter("modify_backstack_override");
                                if (queryParameter8 != null) {
                                    intent2.putExtra("modify_backstack_override", queryParameter8.equals(ConstantsKt.CAMERA_ID_BACK));
                                }
                                String queryParameter9 = data3.getQueryParameter("required_logged_user_id");
                                if (queryParameter9 == null) {
                                    queryParameter9 = intent2.getStringExtra("required_logged_user_id");
                                }
                                if (queryParameter9 == null || ECG.A1b(queryParameter9, fbUserSession)) {
                                    if ("voip_notification".equals(intent2.getStringExtra("trigger"))) {
                                        AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A02(context, fbUserSession, 66124);
                                        long longExtra = intent2.getLongExtra("CONTACT_ID", -1L);
                                        if (longExtra >= 0) {
                                            String strValueOf = String.valueOf(longExtra);
                                            new C55322dd(anonymousClass463.A00).A00.cancel(strValueOf, 10010);
                                            C28051Cd c28051Cd = C1DM.A08;
                                            C28051Cd c28051CdA09 = C5S3.A09(strValueOf);
                                            C48c c48cA0A = C273418w.A0A(anonymousClass463.A07);
                                            c48cA0A.Co4(c28051CdA09);
                                            c48cA0A.commit();
                                        }
                                    }
                                    UserFbidIdentifier userFbidIdentifier = new UserFbidIdentifier(str5);
                                    if (zAreEqual2 || zAreEqual3) {
                                        threadKeyA01 = ECH.A0N(userThreadIntentHandler.A07).A01(Long.parseLong(str5));
                                    } else {
                                        C51S c51sA0N = ECH.A0N(userThreadIntentHandler.A07);
                                        threadKeyA01 = zAreEqual ? c51sA0N.A03(Long.parseLong(str5)) : c51sA0N.A04(userFbidIdentifier);
                                    }
                                    try {
                                        String queryParameter10 = data3.getQueryParameter("source_id");
                                        strA003 = queryParameter10 != null ? C7U0.A00(Integer.parseInt(queryParameter10)) : null;
                                    } catch (NumberFormatException unused2) {
                                        C273418w.A06(userThreadIntentHandler.A05).DBI("invalid-source-id-third-party", data3.toString());
                                    }
                                    if (strA003 == null) {
                                        strA003 = "mdotme";
                                    }
                                    C273418w.A0G(userThreadIntentHandler.A08);
                                    if (threadKeyA01 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    if (C24750yX.areEqual(data3.getQueryParameter("intent_trigger"), "mme")) {
                                        Uri uriA04 = null;
                                        try {
                                            uriA04 = C0C4.A04(data3.toString());
                                        } catch (SecurityException | UnsupportedOperationException unused3) {
                                        }
                                        if (uriA04 != null) {
                                            Uri uriA0A = AbstractC22356AkH.A0A(uriA04.buildUpon(), "tactic", "intent_redirect");
                                            if (intent2.getParcelableExtra("entrypoint") == null) {
                                                intent2.putExtra("entrypoint", new NavigationTrigger(C51R.A9L, null, strA003, null, null, strA003, null, null, null, true));
                                                intent2.putExtra("extra_thread_view_source", EnumC28021Bz.A1n);
                                                C273418w.A0G(userThreadIntentHandler.A03);
                                                boolean z6 = false;
                                                C24750yX.A0G(str5, iA04);
                                                if (AbstractC50862Ofx.A00(30).equals(strA003) || AbstractC50862Ofx.A00(31).equals(strA003) || AbstractC50862Ofx.A00(32).equals(strA003)) {
                                                    String queryParameter11 = data3.getQueryParameter("metadata");
                                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), "chat_plugin_loggedin_thread_open");
                                                    if (c62112rgA0A.isSampled()) {
                                                        AbstractC22363AkO.A1C(new EQB(), c62112rgA0A, str5);
                                                        if (queryParameter11 == null) {
                                                            queryParameter11 = "";
                                                        }
                                                        c62112rgA0A.A7f("request_metadata", queryParameter11);
                                                        EQA eqa = new EQA();
                                                        eqa.A06(TraceFieldType.Duration, ECI.A0s());
                                                        c62112rgA0A.A7h(eqa, "loading");
                                                        c62112rgA0A.Beo();
                                                    }
                                                    String queryParameter12 = data3.getQueryParameter("hashed_id");
                                                    z6 = !(queryParameter12 == null || queryParameter12.length() == 0);
                                                }
                                                if (z6) {
                                                    intent2.putExtra("chat_plugin_hashed_id", data3.getQueryParameter("hashed_id"));
                                                }
                                            }
                                            Uri uri = data3;
                                            Uri uriA00 = AbstractC30194ECl.A00(data3.toString());
                                            if (uriA00 != null) {
                                                uri = uriA00;
                                            }
                                            String queryParameter13 = uri.getQueryParameter("text");
                                            if (queryParameter13 != null) {
                                                intent2.putExtra("show_composer", true);
                                                intent2.putExtra("composer_initial_text", queryParameter13);
                                                intent2.putExtra("should_skip_null_state", true);
                                                intent2.putExtra("composer_initial_text_by_m_dot_me", true);
                                            }
                                            intent2.putExtra("trigger", C52N.A00(C0RG.A0f));
                                            G80 g80 = (G80) C273418w.A0D(userThreadIntentHandler.A04);
                                            Uri data4 = intent2.getData();
                                            if (data4 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            g80.A00(data4.getAuthority(), str5, uriA0A.getQuery(), str5);
                                        }
                                    }
                                    String queryParameter14 = data3.getQueryParameter("message_id");
                                    if (queryParameter14 != null) {
                                        intent2.putExtra("extra_thread_view_message_to_show", ECJ.A0P(queryParameter14));
                                    }
                                    ListenableFuture listenableFutureA09 = null;
                                    String queryParameter15 = data3.getQueryParameter("block_entry_point");
                                    String queryParameter16 = data3.getQueryParameter("block_source");
                                    if (queryParameter15 != null && queryParameter16 != null) {
                                        try {
                                            int i2 = Integer.parseInt(queryParameter15);
                                            int i3 = Integer.parseInt(queryParameter16);
                                            if (i2 >= 0 && i3 >= 0) {
                                                intent2.putExtra("block_id", str5);
                                                intent2.putExtra("block_entry_point", i2);
                                                intent2.putExtra("block_source", i3);
                                                listenableFutureA09 = c83493uC.A09(context, intent2);
                                            }
                                        } catch (NumberFormatException e2) {
                                            C18960nH.A0H("UserThreadIntentHandler", "Failed to parse entry point and/or query type from block deeplink", e2);
                                        }
                                    }
                                    if (listenableFutureA09 != null) {
                                        return listenableFutureA09;
                                    }
                                    String queryParameter17 = data3.getQueryParameter("action");
                                    String queryParameter18 = data3.getQueryParameter("product_id");
                                    String queryParameter19 = data3.getQueryParameter("referrer_code");
                                    if (!"open_pdp".equals(queryParameter17) || queryParameter18 == null) {
                                        if ("open_catalog".equals(queryParameter17)) {
                                            intent2.putExtra("pdp_merchant_id", str5);
                                        }
                                        if (zAreEqual2 && !zAreEqual3) {
                                            String queryParameter20 = data3.getQueryParameter("hash");
                                            intent2.putExtra("hash", queryParameter20);
                                            if (queryParameter20 != null) {
                                                intent2.putExtra("use_e2ee", true);
                                            }
                                        } else if (C18N.A1X(ECG.A0d(67762), 36321052380120236L)) {
                                            intent2.putExtra(AbstractC76793hO.A00(544), true);
                                            if (zAreEqual3) {
                                                EnumC28021Bz enumC28021Bz = null;
                                                switch (strA003.hashCode()) {
                                                    case -1729366173:
                                                        if (strA003.equals(C18M.A00(155))) {
                                                            enumC28021Bz = EnumC28021Bz.A0C;
                                                            break;
                                                        }
                                                        break;
                                                    case -1417658729:
                                                        if (strA003.equals(C18M.A00(316))) {
                                                            enumC28021Bz = EnumC28021Bz.A0D;
                                                            break;
                                                        }
                                                        break;
                                                    case -1270001853:
                                                        if (strA003.equals(C18M.A00(318))) {
                                                            enumC28021Bz = EnumC28021Bz.A0F;
                                                            break;
                                                        }
                                                        break;
                                                    case -1105114980:
                                                        if (strA003.equals(C18M.A00(320))) {
                                                            enumC28021Bz = EnumC28021Bz.A0J;
                                                            break;
                                                        }
                                                        break;
                                                    case -1078615980:
                                                        if (strA003.equals("mdotme")) {
                                                            enumC28021Bz = EnumC28021Bz.A1n;
                                                            break;
                                                        }
                                                        break;
                                                    case -805233134:
                                                        if (strA003.equals(AbstractC50862Ofx.A00(98))) {
                                                            enumC28021Bz = EnumC28021Bz.A1J;
                                                            break;
                                                        }
                                                        break;
                                                    case 31443661:
                                                        if (strA003.equals(C18M.A00(317))) {
                                                            enumC28021Bz = EnumC28021Bz.A0E;
                                                            break;
                                                        }
                                                        break;
                                                    case 863587859:
                                                        if (strA003.equals(C18M.A00(319))) {
                                                            enumC28021Bz = EnumC28021Bz.A0I;
                                                            break;
                                                        }
                                                        break;
                                                    case 995713145:
                                                        if (strA003.equals(C18M.A00(322))) {
                                                            enumC28021Bz = EnumC28021Bz.A0H;
                                                            break;
                                                        }
                                                        break;
                                                    case 1564750294:
                                                        if (strA003.equals(C18M.A00(321))) {
                                                            enumC28021Bz = EnumC28021Bz.A0G;
                                                            break;
                                                        }
                                                        break;
                                                }
                                                if (enumC28021Bz != null) {
                                                    intent2.putExtra("extra_thread_view_source", enumC28021Bz);
                                                }
                                            } else {
                                                C24750yX.A0F(intent2.putExtra("trigger", C52N.A00(C0RG.A0S)));
                                            }
                                        }
                                        if (!data3.getBooleanQueryParameter("use_e2ee", false) && !intent2.getBooleanExtra("use_e2ee", false)) {
                                            C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
                                            C24750yX.A0G(threadKeyA01, 1);
                                            if (c34781eiA0U.A1M(fbUserSession, threadKeyA01, false)) {
                                                z4 = C18N.A1X(C1CO.A08(), 36325471885154824L);
                                            }
                                            return (!z4 || intent2.getBooleanExtra("from_notification", false)) ? c83493uC.A0C(context, intent2, threadKeyA01) : c83493uC.A0D(context, intent2, threadKeyA01, null);
                                        }
                                        C273418w.A0J(userThreadIntentHandler.A06, new H8V(context, intent2, userThreadIntentHandler, c83493uC, str5, 3), ((C112695Px) userThreadIntentHandler.A01.get()).A04(fbUserSession, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), userFbidIdentifier.A00), true));
                                    } else {
                                        intent2.putExtra("pdp_merchant_id", str5);
                                        intent2.putExtra("pdp_product_id", queryParameter18);
                                    }
                                    intent2.putExtra("from_referrer", queryParameter19);
                                    if (zAreEqual2) {
                                        if (C18N.A1X(ECG.A0d(67762), 36321052380120236L)) {
                                        }
                                    }
                                } else {
                                    if (!data3.getBooleanQueryParameter("should_switch_account", false) && !intent2.getBooleanExtra("should_switch_account", false)) {
                                        C273418w.A06(userThreadIntentHandler.A05).DBI("UserThreadIntentHandler", AnonymousClass001.A0Z(data3, "Required logged-in user id is not equal to currently logged-in user id: ", AnonymousClass001.A0k()));
                                        return c83493uC.A09(context, intent2);
                                    }
                                    C28051Cd c28051Cd2 = SwitchAccountActivity.A0G;
                                    Intent intentPutExtra = C18N.A0E(context, SwitchAccountActivity.class).putExtra("extra_account_switch_redirect_source", EEG.A0N.sourceName).putExtra("extra_account_switch_target_uid", queryParameter9);
                                    C24750yX.A0C(intentPutExtra);
                                    AbstractC10200Or.A09(context, intentPutExtra);
                                }
                                return AbstractC76803hP.A0E(true);
                            }
                        }
                        C273418w.A06(userThreadIntentHandler.A05).DBI("invalid-user-id-third-party", intent2.toString());
                        z3 = false;
                        if (z3) {
                        }
                    }
                    return null;
                }
                return new C1FJ(zA0K);
            case -957846433:
                str = "msg_messaging_open_ad_creation";
                if (authority2.equals(str)) {
                    return null;
                }
                this.A04.get();
                z = true;
                C24750yX.A0G(fbUserSession, 1);
                Uri data5 = intent2.getData();
                if (data5 != null && (authority = data5.getAuthority()) != null) {
                    switch (authority.hashCode()) {
                        case -957846433:
                            if (authority.equals("msg_messaging_open_ad_creation")) {
                                Uri data6 = intent2.getData();
                                listenableFuture = null;
                                String queryParameter21 = data6 != null ? data6.getQueryParameter("ad_creation_entrypoint") : null;
                                for (CLQ clq2 : CLQ.values()) {
                                    if (C24750yX.areEqual(clq2.serverValue, queryParameter21)) {
                                        Uri data7 = intent2.getData();
                                        C48707NLu.A02(context, (C48707NLu) C1C7.A05(fbUserSession, 132479), clq2, EnumC25889CIj.A02, data7 != null ? data7.getQueryParameter("post_id") : null, true);
                                        return AbstractC76803hP.A0E(true);
                                    }
                                }
                                return listenableFuture;
                            }
                            break;
                        case -419707325:
                            if (authority.equals("msg_messaging_ad_creation_payment_update_success")) {
                                Uri data8 = intent2.getData();
                                listenableFuture = null;
                                listenableFuture = null;
                                listenableFuture = null;
                                listenableFuture = null;
                                if (data8 != null && (queryParameter3 = data8.getQueryParameter((strA004 = AbstractC76793hO.A00(362)))) != null && (data2 = intent2.getData()) != null && (queryParameter4 = data2.getQueryParameter("total_spend_with_offset")) != null) {
                                    LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                    BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                                    mapA0w.put(strA004, queryParameter3);
                                    bitSetA1D.set(0);
                                    mapA0w.put("total_spend_with_offset", C18O.A0c(queryParameter4));
                                    bitSetA1D.set(1);
                                    C49943O5c c49943O5c = new C49943O5c(4);
                                    if (bitSetA1D.nextClearBit(0) < 2) {
                                        throw AnonymousClass001.A0P("Missing Required Props");
                                    }
                                    AbstractC165637oT.A0s(c49943O5c, "com.bloks.www.ads.legos.async_action.update_payment_account", mapA0w, mapA0w2).A00(context, lAoA00);
                                    MessagingAdsIntentHandler.A00(context);
                                    zA0K = Boolean.valueOf(z);
                                    return new C1FJ(zA0K);
                                }
                                return listenableFuture;
                            }
                            break;
                        case -246147645:
                            if (authority.equals("msg_messaging_open_ad_management")) {
                                Uri data9 = intent2.getData();
                                String queryParameter22 = data9 != null ? data9.getQueryParameter("ad_management_entrypoint") : null;
                                CLQ[] clqArrValues = CLQ.values();
                                int length = clqArrValues.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        clq = clqArrValues[i4];
                                        if (!C24750yX.areEqual(clq.serverValue, queryParameter22)) {
                                            i4++;
                                        }
                                    } else {
                                        clq = CLQ.A0C;
                                    }
                                }
                                Uri data10 = intent2.getData();
                                C48707NLu.A02(context, (C48707NLu) C1C7.A05(fbUserSession, 132479), clq, EnumC25889CIj.A03, data10 != null ? data10.getQueryParameter("target_id") : null, false);
                                zA0K = Boolean.valueOf(z);
                                return new C1FJ(zA0K);
                            }
                            break;
                        case 266039070:
                            if (authority.equals("bloks_lwi_generic_client_callback")) {
                                Uri data11 = intent2.getData();
                                listenableFuture = null;
                                listenableFuture = null;
                                if (data11 != null && (queryParameter5 = data11.getQueryParameter("action")) != null) {
                                    Uri data12 = intent2.getData();
                                    if (data12 == null || (queryParameter6 = data12.getQueryParameter("params")) == null) {
                                        queryParameter6 = "";
                                    }
                                    Uri data13 = intent2.getData();
                                    boolean z7 = Boolean.parseBoolean(data13 != null ? data13.getQueryParameter("close_browser") : null);
                                    if (z7) {
                                        z5 = true;
                                        C273418w c273418wA01 = C273318u.A01(context, 147686);
                                        if (z7 == z5) {
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C273418w.A09(c273418wA01);
                                            if (!mobileConfigUnsafeContext.Ac4(36326133309922234L) && !mobileConfigUnsafeContext.Ac4(36326133309987771L)) {
                                                z5 = z7;
                                            }
                                            LAo lAoA002 = AbstractC44889LAi.A00(context, fbUserSession);
                                            HashMap mapA0w3 = AnonymousClass001.A0w();
                                            HashMap mapA0w4 = AnonymousClass001.A0w();
                                            BitSet bitSetA1D2 = AbstractC93734aB.A1D(2);
                                            mapA0w3.put("action", queryParameter5);
                                            bitSetA1D2.set(0);
                                            mapA0w3.put("params", queryParameter6);
                                            bitSetA1D2.set(1);
                                            C49943O5c c49943O5c2 = new C49943O5c(3);
                                            if (bitSetA1D2.nextClearBit(0) < 2) {
                                                throw AnonymousClass001.A0P("Missing Required Props");
                                            }
                                            AbstractC165637oT.A0s(c49943O5c2, "com.bloks.www.ads.legos.async_action.generic_client_callback", mapA0w3, mapA0w4).A00(context, lAoA002);
                                            if (z5) {
                                                MessagingAdsIntentHandler.A00(context);
                                            }
                                            zA0K = Boolean.valueOf(z);
                                        }
                                    } else {
                                        Uri data14 = intent2.getData();
                                        z5 = false;
                                        if (C24750yX.areEqual(data14 != null ? data14.getQueryParameter("close_browser") : null, ConstantsKt.CAMERA_ID_BACK)) {
                                        }
                                        C273418w c273418wA012 = C273318u.A01(context, 147686);
                                        if (z7 == z5) {
                                        }
                                    }
                                    return new C1FJ(zA0K);
                                }
                                return listenableFuture;
                            }
                            break;
                    }
                }
                zA0K = false;
                return new C1FJ(zA0K);
            case -419707325:
                str = "msg_messaging_ad_creation_payment_update_success";
                if (authority2.equals(str)) {
                }
                break;
            case -364826023:
                str2 = "facebook.com";
                if (!authority2.equals(str2)) {
                    return null;
                }
                ThirdPartyShortlinkIntentHandler thirdPartyShortlinkIntentHandler = (ThirdPartyShortlinkIntentHandler) this.A08.get();
                String authority3 = intent2.getData().getAuthority();
                switch (authority3.hashCode()) {
                    case -364826023:
                        if (authority3.equals("facebook.com")) {
                            List<String> pathSegments5 = intent2.getData().getPathSegments();
                            if (pathSegments5.isEmpty() || Platform.stringIsNullOrEmpty(C18N.A0w(pathSegments5, 0))) {
                                return null;
                            }
                            String strA0w = C18N.A0w(pathSegments5, 0);
                            Locale locale = Locale.US;
                            String lowerCase = strA0w.toLowerCase(locale);
                            if ("fx_cal".equals(lowerCase)) {
                                thirdPartyShortlinkIntentHandler.A06.get();
                                C24750yX.A0G(c83493uC, 2);
                                Uri data15 = intent2.getData();
                                boolean zA1V = false;
                                if (data15 != null && (path = data15.getPath()) != null) {
                                    zA1V = AbstractC165627oS.A1V(AbstractC18130li.A0V(path, "/fx_cal/msgr/", false) ? 1 : 0);
                                }
                                zA0K = false;
                                if (zA1V) {
                                    if (data15 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    if (C24750yX.areEqual(data15.getPathSegments().size() > 2 ? data15.getPathSegments().get(2) : "", "passwordless_ig_reset_password") && data15.getQueryParameter("nextUrl") != null) {
                                        Intent intentA0E3 = C18N.A0E(context, FxCalUrlHandlerForMessengerActivity.class);
                                        intentA0E3.setData(data15);
                                        c83493uC.A06(context, intent2, intentA0E3);
                                        zA0K = AnonymousClass001.A0K();
                                    }
                                }
                            } else {
                                if ("groupcall".equals(lowerCase)) {
                                    C34352GJm c34352GJm = (C34352GJm) thirdPartyShortlinkIntentHandler.A0G.get();
                                    Uri data16 = intent2.getData();
                                    Preconditions.checkNotNull(data16);
                                    C24750yX.A0G(fbUserSession, 0);
                                    boolean zA1Z = AbstractC22357AkI.A1Z(data16);
                                    C34352GJm.A00(context, null, data16, fbUserSession, c34352GJm, new RtcCallVideoOptions(zA1Z, false), null, 0, "meetup_third_party_intent", null, null, null, 4, false, false);
                                    return AbstractC76803hP.A0E(zA1Z);
                                }
                                if (!"msgr_recover".equals(lowerCase)) {
                                    if (pathSegments5.size() == 4 && "groups".equals(C18N.A0w(pathSegments5, 0).toLowerCase(locale)) && "chats".equals(C18N.A0w(pathSegments5, 2).toLowerCase(locale))) {
                                        String str6 = pathSegments5.get(3);
                                        String str7 = pathSegments5.get(1);
                                        ListenableFuture listenableFutureA0E = null;
                                        try {
                                            long j = Long.parseLong(str6);
                                            C272118f.A01(147651);
                                            listenableFutureA0E = c83493uC.A0E(context, intent2, ThreadKey.A05(j), str7, null);
                                        } catch (NumberFormatException unused4) {
                                        }
                                        if (listenableFutureA0E != null) {
                                            return listenableFutureA0E;
                                        }
                                    }
                                    return ThirdPartyShortlinkIntentHandler.A00(context, intent2, fbUserSession, thirdPartyShortlinkIntentHandler, c83493uC, "messages");
                                }
                                C0M4 c0m42 = thirdPartyShortlinkIntentHandler.A08;
                                if (AbstractC93754aD.A1W(c0m42)) {
                                    User userAwz = ((C4BJ) c0m42.get()).Awz();
                                    if (!C83933vB.A01(intent2) || userAwz == null || (userIdentifier = userAwz.A0l) == null || !C83933vB.A00(intent2).equals(userIdentifier.getId())) {
                                        ((NPK) thirdPartyShortlinkIntentHandler.A01.get()).A0B(EnumC46611MHt.A2B);
                                        cls2 = SwitchAccountActivity.class;
                                    } else {
                                        AnonymousClass001.A09().postDelayed(new O88((C83933vB) thirdPartyShortlinkIntentHandler.A09.get()), 2000L);
                                        ((NPK) thirdPartyShortlinkIntentHandler.A01.get()).A0B(EnumC46611MHt.A29);
                                        cls2 = MainActivity.class;
                                    }
                                } else {
                                    ((NPK) thirdPartyShortlinkIntentHandler.A01.get()).A0B(EnumC46611MHt.A2A);
                                    cls2 = AccountLoginActivity.class;
                                }
                                c83493uC.A06(context, intent2, C18N.A0E(context, cls2));
                                zA0K = true;
                            }
                            return new C1FJ(zA0K);
                        }
                        throw AnonymousClass001.A0L("Unexpected URI authority");
                    case 3294905:
                        if (authority3.equals("m.me")) {
                            Uri data17 = intent2.getData();
                            Preconditions.checkNotNull(data17);
                            String queryParameter23 = data17.getQueryParameter("text");
                            if (queryParameter23 != null) {
                                intent2.putExtra("show_composer", true);
                                intent2.putExtra("composer_initial_text", queryParameter23);
                                intent2.putExtra("should_skip_null_state", true);
                                intent2.putExtra("composer_initial_text_by_m_dot_me", true);
                            }
                            boolean booleanQueryParameter = data17.getBooleanQueryParameter("is_ai", false);
                            List<String> pathSegments6 = data17.getPathSegments();
                            if (pathSegments6.isEmpty() || Platform.stringIsNullOrEmpty(C18N.A0w(pathSegments6, 0))) {
                                return c83493uC.A09(context, intent2);
                            }
                            String strA0w2 = C18N.A0w(pathSegments6, 0);
                            Locale locale2 = Locale.US;
                            String lowerCase2 = strA0w2.toLowerCase(locale2);
                            intent2.putExtra("trigger", "mdotme");
                            if (pathSegments6.size() == 1) {
                                if (!booleanQueryParameter) {
                                    C0M4 c0m43 = thirdPartyShortlinkIntentHandler.A0F;
                                    C2AH c2ahA01 = ((GCX) c0m43.get()).A01(fbUserSession, lowerCase2);
                                    return c2ahA01 == null ? GCX.A00(c0m43) : ECI.A0n(thirdPartyShortlinkIntentHandler.A0E, new C35934H7y(context, intent2, fbUserSession, thirdPartyShortlinkIntentHandler, c83493uC, lowerCase2, 1), c2ahA01);
                                }
                            } else if (!booleanQueryParameter) {
                                if (!"j".equals(lowerCase2) || !C18N.A1X(C1CO.A08(), 36316250590292962L)) {
                                    if ("cm".equals(lowerCase2)) {
                                        intentA0E = AbstractC76803hP.A05(context, intent2);
                                        intentA0E.putExtra(AbstractC76793hO.A00(174), true);
                                        String strA005 = AbstractC76793hO.A00(63);
                                        intentA0E.putExtra(strA005, intent2.hasExtra(strA005) ? intent2.getIntExtra(strA005, -1) : CommunityMessagingJoinFlowEntrypoint.A0L.value);
                                    } else if ("ch".equals(lowerCase2)) {
                                        intentA0E = AbstractC76803hP.A05(context, intent2);
                                        intentA0E.putExtra(AbstractC76793hO.A00(173), true);
                                        String strA006 = AbstractC76793hO.A00(63);
                                        intentA0E.putExtra(strA006, intent2.hasExtra(strA006) ? intent2.getIntExtra(strA006, -1) : CommunityMessagingJoinFlowEntrypoint.A0L.value);
                                        String strA007 = AbstractC93724aA.A00(185);
                                        if (intent2.hasExtra(strA007) && intent2.getExtras() != null) {
                                            intentA0E.putExtra(strA007, intent2.getExtras().getParcelable(strA007));
                                        }
                                    } else {
                                        C272118f.A01(67851);
                                        if ("ce".equals(lowerCase2) && C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320283567931567L)) {
                                            intentA0E = AbstractC76803hP.A05(context, intent2);
                                            strA002 = AbstractC76793hO.A00(527);
                                        } else {
                                            if (!"cp".equals(lowerCase2) || !C18N.A1X(C1CO.A08(), 36325239956723931L)) {
                                                if ("i".equals(lowerCase2)) {
                                                    if (pathSegments6.size() < 2) {
                                                        return c83493uC.A09(context, intent2);
                                                    }
                                                    String strA0w3 = C18N.A0w(pathSegments6, 1);
                                                    Intent intentA0E4 = C18N.A0E(context, InviteLinkActivity.class);
                                                    Preconditions.checkArgument(!Platform.stringIsNullOrEmpty(strA0w3));
                                                    intentA0E4.putExtra("invite_token", strA0w3);
                                                    c83493uC.A06(context, intent2, intentA0E4);
                                                    return AbstractC76803hP.A0E(true);
                                                }
                                                if ("pay".equals(lowerCase2)) {
                                                    List<String> pathSegments7 = intent2.getData().getPathSegments();
                                                    List<String> pathSegments8 = intent2.getData().getPathSegments();
                                                    if (pathSegments8 == null || pathSegments8.size() != 2 || !C18N.A0w(pathSegments8, 0).equals("pay") || AbstractC29281Ij.A0A(C18N.A0w(pathSegments8, 1).toLowerCase(locale2))) {
                                                        c0m4 = thirdPartyShortlinkIntentHandler.A0F;
                                                    } else {
                                                        String lowerCase3 = C18N.A0w(pathSegments7, 1).toLowerCase(locale2);
                                                        c0m4 = thirdPartyShortlinkIntentHandler.A0F;
                                                        C2AH c2ahA012 = ((GCX) c0m4.get()).A01(fbUserSession, lowerCase3);
                                                        if (c2ahA012 != null) {
                                                            return ECI.A0n(thirdPartyShortlinkIntentHandler.A0E, new C35930H7u(context, intent2, fbUserSession, thirdPartyShortlinkIntentHandler, c83493uC), c2ahA012);
                                                        }
                                                    }
                                                    return GCX.A00(c0m4);
                                                }
                                                if (MDo.__redex_internal_original_name.equals(lowerCase2)) {
                                                    Intent intentA01 = ((ThirdPartyPaymentAuthorityIntentHandler) thirdPartyShortlinkIntentHandler.A0C.get()).A01.A01(intent2, fbUserSession);
                                                    return intentA01 == null ? AbstractC76803hP.A0E(false) : c83493uC.A06(context, intent2, intentA01);
                                                }
                                                if (!"v".equals(lowerCase2) && !"vid".equals(lowerCase2)) {
                                                    if ("rn".equals(lowerCase2) && pathSegments6.size() == 2) {
                                                        String lowerCase4 = C18N.A0w(pathSegments6, 1).toLowerCase(locale2);
                                                        String queryParameter24 = data17.getQueryParameter("cadence");
                                                        String queryParameter25 = data17.getQueryParameter("topic");
                                                        String queryParameter26 = data17.getQueryParameter("app_id");
                                                        String queryParameter27 = data17.getQueryParameter("ref");
                                                        String queryParameter28 = data17.getQueryParameter("mm_user_ref");
                                                        String queryParameter29 = data17.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                                                        intent2.putExtra("app_id", queryParameter26);
                                                        intent2.putExtra("ref", queryParameter27);
                                                        intent2.putExtra("topic", queryParameter25);
                                                        intent2.putExtra("cadence", queryParameter24);
                                                        intent2.putExtra(AbstractC76793hO.A00(628), lowerCase4);
                                                        intent2.putExtra("mm_user_ref", queryParameter28);
                                                        intent2.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, queryParameter29);
                                                        return c83493uC.A07(context, intent2);
                                                    }
                                                    if ("care_csat".equals(lowerCase2)) {
                                                        HashMap mapA0w5 = AnonymousClass001.A0w();
                                                        Iterator<String> it2 = data17.getQueryParameterNames().iterator();
                                                        while (it2.hasNext()) {
                                                            String strA0h = AnonymousClass001.A0h(it2);
                                                            mapA0w5.put(strA0h, data17.getQueryParameter(strA0h));
                                                        }
                                                        N6E.A00(context, fbUserSession, mapA0w5);
                                                        return AbstractC76803hP.A0E(true);
                                                    }
                                                    if ("ai".equals(lowerCase2) && pathSegments6.size() == 2) {
                                                        ThirdPartyShortlinkIntentHandler.A01(context, fbUserSession, thirdPartyShortlinkIntentHandler, c83493uC, C18N.A0w(pathSegments6, 1));
                                                    } else if (AbstractC165597oP.A00(143).equals(lowerCase2) && pathSegments6.size() == 2) {
                                                        return c83493uC.A0F(context, intent2, C18O.A0c(C18N.A0w(pathSegments6, 1)), null, Collections.emptyList(), data17.getBooleanQueryParameter("is_rpg", false));
                                                    }
                                                    return GCX.A00(thirdPartyShortlinkIntentHandler.A0F);
                                                }
                                                RtcCallVideoOptions rtcCallVideoOptions = RtcCallVideoOptions.A02;
                                                Preconditions.checkNotNull(intent2.getData());
                                                C061604x c061604x = new C061604x();
                                                it = C0Cj.A0f.iterator();
                                                while (it.hasNext()) {
                                                    c061604x.A03((C061204t) it.next(), AbstractC28621Fn.A00);
                                                }
                                                c061604x.A04("MESSENGER_JOIN_REQUEST");
                                                zA04 = c061604x.A00().A04(context, intent2, null);
                                                if (!intent2.getBooleanExtra("bypass_interstitial", false)) {
                                                    z2 = zA04;
                                                }
                                                ArrayList<String> stringArrayListExtra = intent2.getStringArrayListExtra("expected_participant_ids");
                                                int intExtra = intent2.getIntExtra("expected_participant_count", 0);
                                                String stringExtra = intent2.getStringExtra("original_user_id");
                                                String stringExtra2 = intent2.getStringExtra("rtc_call_trigger");
                                                C8JM.A06((C8JM) C1C7.A03(thirdPartyShortlinkIntentHandler.A0H, fbUserSession, 68187), "room_app_enter_success");
                                                C34352GJm c34352GJm2 = (C34352GJm) thirdPartyShortlinkIntentHandler.A0G.get();
                                                Uri data18 = intent2.getData();
                                                if (!zA04) {
                                                    intent2 = null;
                                                }
                                                return c34352GJm2.A01(context, intent2, data18, fbUserSession, rtcCallVideoOptions, null, Integer.valueOf(intExtra), "meetup_third_party_intent", stringExtra, stringExtra2, stringArrayListExtra, false, z2);
                                            }
                                            intentA0E = AbstractC76803hP.A05(context, intent2);
                                            strA002 = "campus_link";
                                        }
                                        intentA0E.putExtra(strA002, true);
                                    }
                                    Bundle extras = intent2.getExtras();
                                    if (extras != null) {
                                        intentA0E.putExtras(extras);
                                    }
                                    return c83493uC.A06(context, intent2, intentA0E);
                                }
                                return c83493uC.A08(context, intent2);
                            }
                            return ThirdPartyShortlinkIntentHandler.A01(context, fbUserSession, thirdPartyShortlinkIntentHandler, c83493uC, lowerCase2);
                        }
                        throw AnonymousClass001.A0L("Unexpected URI authority");
                    case 97166346:
                        if (authority3.equals("fb.me")) {
                            return ThirdPartyShortlinkIntentHandler.A00(context, intent2, fbUserSession, thirdPartyShortlinkIntentHandler, c83493uC, "msg");
                        }
                        throw AnonymousClass001.A0L("Unexpected URI authority");
                    case 1012394886:
                        if (authority3.equals("msngr.com")) {
                            Preconditions.checkNotNull(intent2.getData());
                            List<String> pathSegments9 = intent2.getData().getPathSegments();
                            if (pathSegments9.isEmpty() || TextUtils.isEmpty((CharSequence) C18N.A0p(pathSegments9))) {
                                return null;
                            }
                            RtcCallVideoOptions rtcCallVideoOptions2 = RtcCallVideoOptions.A02;
                            Preconditions.checkNotNull(intent2.getData());
                            C061604x c061604x2 = new C061604x();
                            it = C0Cj.A0f.iterator();
                            while (it.hasNext()) {
                            }
                            c061604x2.A04("MESSENGER_JOIN_REQUEST");
                            zA04 = c061604x2.A00().A04(context, intent2, null);
                            if (!intent2.getBooleanExtra("bypass_interstitial", false)) {
                            }
                            ArrayList<String> stringArrayListExtra2 = intent2.getStringArrayListExtra("expected_participant_ids");
                            int intExtra2 = intent2.getIntExtra("expected_participant_count", 0);
                            String stringExtra3 = intent2.getStringExtra("original_user_id");
                            String stringExtra22 = intent2.getStringExtra("rtc_call_trigger");
                            C8JM.A06((C8JM) C1C7.A03(thirdPartyShortlinkIntentHandler.A0H, fbUserSession, 68187), "room_app_enter_success");
                            C34352GJm c34352GJm22 = (C34352GJm) thirdPartyShortlinkIntentHandler.A0G.get();
                            Uri data182 = intent2.getData();
                            if (!zA04) {
                            }
                            return c34352GJm22.A01(context, intent2, data182, fbUserSession, rtcCallVideoOptions2, null, Integer.valueOf(intExtra2), "meetup_third_party_intent", stringExtra3, stringExtra22, stringArrayListExtra2, false, z2);
                        }
                        throw AnonymousClass001.A0L("Unexpected URI authority");
                    case 1404265510:
                        if (authority3.equals("messenger.com")) {
                            Preconditions.checkNotNull(intent2.getData());
                            List<String> pathSegments10 = intent2.getData().getPathSegments();
                            if (pathSegments10.isEmpty() || Platform.stringIsNullOrEmpty(C18N.A0w(pathSegments10, 0))) {
                                return null;
                            }
                            String lowerCase5 = C18N.A0w(pathSegments10, 0).toLowerCase(Locale.US);
                            int size = pathSegments10.size();
                            if ("groupcall".equals(lowerCase5)) {
                                C34352GJm c34352GJm3 = (C34352GJm) thirdPartyShortlinkIntentHandler.A0G.get();
                                Uri data19 = intent2.getData();
                                C24750yX.A0G(fbUserSession, 0);
                                boolean zA1Z2 = AbstractC22357AkI.A1Z(data19);
                                C34352GJm.A00(context, null, data19, fbUserSession, c34352GJm3, new RtcCallVideoOptions(zA1Z2, false), null, 0, "meetup_third_party_intent", null, null, null, zA1Z2 ? 1 : 0, false, false);
                                return AbstractC76803hP.A0E(zA1Z2);
                            }
                            if ("ar".equals(lowerCase5) && size > 1) {
                                return ((C209119wq) thirdPartyShortlinkIntentHandler.A03.get()).A00(context, intent2, fbUserSession, c83493uC);
                            }
                            if (("ai".equals(lowerCase5) || "metaai".equals(lowerCase5)) && size > 1) {
                                thirdPartyShortlinkIntentHandler.A02.get();
                                C18O.A1L(fbUserSession, 0, c83493uC);
                                String scheme3 = intent2.getScheme();
                                Uri data20 = intent2.getData();
                                if (data20 == null || (pathSegments = data20.getPathSegments()) == null) {
                                    pathSegments = C17700kr.A00;
                                }
                                if (C24750yX.areEqual(GEQ.A00(scheme3, pathSegments), "chat")) {
                                    if (AbstractC22359AkK.A0U().A15(fbUserSession)) {
                                        Uri data21 = intent2.getData();
                                        C2ON c2on = null;
                                        if (data21 != null && (queryParameter2 = data21.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE)) != null) {
                                            int iHashCode = queryParameter2.hashCode();
                                            if (iHashCode != 396775562) {
                                                if (iHashCode != 1153987309) {
                                                    if (iHashCode == 1411997017 && queryParameter2.equals("fb_bookmark")) {
                                                        c2on = C2ON.A0N;
                                                    }
                                                } else if (queryParameter2.equals("fb_thread")) {
                                                    c2on = C2ON.A0P;
                                                }
                                            } else if (queryParameter2.equals("fb_feed_ugc_aqp_see_all")) {
                                                c2on = C2ON.A0O;
                                            }
                                        }
                                        Bundle bundleA0G2 = C18N.A0G();
                                        bundleA0G2.putBoolean(AbstractC76793hO.A00(288), true);
                                        bundleA0G2.putSerializable(AbstractC76793hO.A00(287), c2on);
                                        listenableFutureA0A = c83493uC.A0A(context, intent2, bundleA0G2, 0);
                                    } else {
                                        AbstractC165617oR.A1T((C133746Pz) C28231Dh.A01(context, 49494), 2132018198);
                                        listenableFutureA0A = AbstractC76803hP.A0E(true);
                                    }
                                    C24750yX.A0F(listenableFutureA0A);
                                    return listenableFutureA0A;
                                }
                                String scheme4 = intent2.getScheme();
                                Uri data22 = intent2.getData();
                                if (data22 == null || (pathSegments2 = data22.getPathSegments()) == null) {
                                    pathSegments2 = C17700kr.A00;
                                }
                                String strA008 = GEQ.A00(scheme4, pathSegments2);
                                if (C24750yX.areEqual(strA008 != null ? C24750yX.A04(strA008) : null, "tab")) {
                                    bundleA0G = C18N.A0G();
                                    i = 286;
                                } else {
                                    String scheme5 = intent2.getScheme();
                                    Uri data23 = intent2.getData();
                                    if (data23 == null || (pathSegments3 = data23.getPathSegments()) == null) {
                                        pathSegments3 = C17700kr.A00;
                                    }
                                    String strA009 = GEQ.A00(scheme5, pathSegments3);
                                    if (!C24750yX.areEqual(strA009 != null ? C24750yX.A04(strA009) : null, "voice")) {
                                        return AbstractC76803hP.A0E(true);
                                    }
                                    bundleA0G = C18N.A0G();
                                    i = 117;
                                }
                                bundleA0G.putBoolean(AbstractC76793hO.A00(i), true);
                                ListenableFuture listenableFutureA0A2 = c83493uC.A0A(context, intent2, bundleA0G, 0);
                                C24750yX.A0C(listenableFutureA0A2);
                                return listenableFutureA0A2;
                            }
                            if (size > 1 && "inter_app/redirect".equals(AbstractC10760Rg.A0k(lowerCase5, "/", C18N.A0w(pathSegments10, 1)))) {
                                Fv9 fv9 = (Fv9) thirdPartyShortlinkIntentHandler.A07.get();
                                C24750yX.A0G(fbUserSession, 1);
                                Set setUnmodifiableSet = Collections.unmodifiableSet(new OL2(4));
                                Set setA18 = ECG.A18(new String[]{"com.instagram.android", "com.facebook.wakizashi", "com.oculus.twilight", "com.facebook.katana", "com.facebook.lite", "com.whatsapp", AnonymousClass000.A00(66)});
                                C061604x c061604x3 = new C061604x();
                                Iterator it3 = setUnmodifiableSet.iterator();
                                while (it3.hasNext()) {
                                    c061604x3.A03((C061204t) it3.next(), setA18);
                                }
                                c061604x3.A01();
                                boolean z8 = false;
                                if (c061604x3.A00().A04(context, intent2, new GzO(1))) {
                                    Uri data24 = intent2.getData();
                                    if (data24 == null) {
                                        throw AnonymousClass001.A0P(AbstractC76793hO.A00(170));
                                    }
                                    String queryParameter30 = data24.getQueryParameter("account_id");
                                    String queryParameter31 = data24.getQueryParameter(C18M.A00(176));
                                    if (queryParameter31 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    try {
                                        Uri uriA042 = C0C4.A04(queryParameter31);
                                        if (uriA042 != null && !AbstractC29281Ij.A0D(queryParameter30, queryParameter31) && (scheme = data24.getScheme()) != null && scheme.equals("https") && (scheme2 = uriA042.getScheme()) != null && scheme2.equals("fb-messenger")) {
                                            if (AbstractC18140lj.A0c(queryParameter30, ((FbUserSessionImpl) fbUserSession).A00, false)) {
                                                intentA1B = AbstractC93734aB.A0C();
                                                intentA1B.setData(uriA042);
                                                c10eA0M = C09a.A00().A09();
                                            } else {
                                                Iterator itA14 = ECH.A14((InterfaceC36412HRm) C273418w.A0D(fv9.A00));
                                                while (true) {
                                                    if (!itA14.hasNext()) {
                                                        intentA1B = AccountLoginActivity.A1B(context, "inter_app_identity_switch");
                                                    } else if (AbstractC18140lj.A0c(queryParameter30, ((MessengerAccountInfo) itA14.next()).A0A, false)) {
                                                        C28051Cd c28051Cd3 = SwitchAccountActivity.A0G;
                                                        intentA1B = C18N.A0E(context, SwitchAccountActivity.class).putExtra("extra_account_switch_redirect_source", EEG.A0O.sourceName).putExtra("extra_account_switch_target_uid", queryParameter30);
                                                    }
                                                }
                                                C24750yX.A0C(intentA1B);
                                                c10eA0M = C18O.A0M();
                                            }
                                            c10eA0M.A0B(context, intentA1B);
                                            z8 = true;
                                        }
                                    } catch (SecurityException | UnsupportedOperationException unused5) {
                                    }
                                }
                                return new C1FJ(z8);
                            }
                            if (size <= 2) {
                                if (size == 1) {
                                    if (AbstractC93724aA.A00(1009).equals(lowerCase5)) {
                                        Uri data25 = intent2.getData();
                                        Intent intentA0E5 = C18N.A0E(context, MainActivity.class);
                                        intentA0E5.setExtrasClassLoader(MainActivity.class.getClassLoader());
                                        intentA0E5.setData(data25);
                                        intentA0E5.putExtra(AbstractC76793hO.A00(199), true);
                                        return c83493uC.A06(context, intent2, intentA0E5);
                                    }
                                } else if (size >= 2) {
                                }
                                return ThirdPartyShortlinkIntentHandler.A00(context, intent2, fbUserSession, thirdPartyShortlinkIntentHandler, c83493uC, "t");
                            }
                            if ("tyi/mobile/redirect".equals(AbstractC10760Rg.A12(lowerCase5, "/", C18N.A0w(pathSegments10, 1), "/", C18N.A0w(pathSegments10, 2)))) {
                                thirdPartyShortlinkIntentHandler.A0B.get();
                                return null;
                            }
                            break;
                        }
                        throw AnonymousClass001.A0L("Unexpected URI authority");
                    default:
                        throw AnonymousClass001.A0L("Unexpected URI authority");
                }
            case -246147645:
                str = "msg_messaging_open_ad_management";
                if (authority2.equals(str)) {
                }
                break;
            case 3121:
                if (!authority2.equals("ar")) {
                    return null;
                }
                ArEffectIntentHandler arEffectIntentHandler = (ArEffectIntentHandler) this.A06.get();
                C18P.A1I(fbUserSession, c83493uC);
                return ((C209119wq) C273418w.A0D(arEffectIntentHandler.A00)).A00(context, intent2, fbUserSession, c83493uC);
            case 3294905:
                str2 = "m.me";
                if (!authority2.equals(str2)) {
                }
                break;
            case 3599307:
                str3 = "user";
                if (authority2.equals(str3)) {
                }
                break;
            case 97166346:
                str2 = "fb.me";
                if (!authority2.equals(str2)) {
                }
                break;
            case 109400031:
                if (!authority2.equals("share")) {
                    return null;
                }
                ThirdPartyShareIntentHandler thirdPartyShareIntentHandler = (ThirdPartyShareIntentHandler) this.A07.get();
                C18P.A1I(fbUserSession, c83493uC);
                C1FJ c1fjA06 = c83493uC.A06(context, intent2, thirdPartyShareIntentHandler.A01.A00(intent2));
                C24750yX.A0C(c1fjA06);
                return c1fjA06;
            case 266039070:
                str = "bloks_lwi_generic_client_callback";
                if (authority2.equals(str)) {
                }
                break;
            case 1012394886:
                str2 = "msngr.com";
                if (!authority2.equals(str2)) {
                }
                break;
            case 1382682413:
                if (!authority2.equals("payments")) {
                    return null;
                }
                Intent intentA012 = ((ThirdPartyPaymentAuthorityIntentHandler) this.A0B.get()).A01.A01(intent2, fbUserSession);
                return intentA012 == null ? AbstractC76803hP.A0E(false) : c83493uC.A06(context, intent2, intentA012);
            case 1404265510:
                str2 = "messenger.com";
                if (!authority2.equals(str2)) {
                }
                break;
            case 1434631203:
                if (!authority2.equals("settings")) {
                    return null;
                }
                C34321GIb c34321GIb = (C34321GIb) this.A0A.get();
                Uri data26 = intent2.getData();
                if (data26 == null) {
                    return AbstractC76803hP.A0E(false);
                }
                List<String> pathSegments11 = data26.getPathSegments();
                z = true;
                if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("photos_and_media")) {
                    cls = PhotosAndMediaPreferenceActivity.class;
                } else {
                    if (pathSegments11.size() != 1 || !C18N.A0w(pathSegments11, 0).equals(AnonymousClass000.A00(253))) {
                        if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("systemnotifications")) {
                            return c83493uC.A05(context, AbstractC33232Fm8.A00(context));
                        }
                        int size2 = pathSegments11.size();
                        String strA0010 = AbstractC22351AkC.A00(75);
                        if (size2 == 1 && C18N.A0w(pathSegments11, 0).equals("systemappsetting")) {
                            intentA03 = AbstractC76803hP.A03();
                            strA00 = AbstractC44809L6o.A00(4);
                        } else if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("ignore_battery_optimizations")) {
                            intentA03 = AbstractC76803hP.A03();
                            strA00 = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS";
                        } else {
                            if (pathSegments11.size() != 1 || !C18N.A0w(pathSegments11, 0).equals("montage")) {
                                if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("bloks_native_embedded_shell")) {
                                    return C34321GIb.A00(context, intent2, c83493uC);
                                }
                                if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("keyboardsettings")) {
                                    intentA0E = C18N.A0E(context, MessengerKeyboardPreferenceActivity.class);
                                    intentA0E.putExtra("from_deep_link", true);
                                } else {
                                    if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals(AnonymousClass000.A00(192))) {
                                        GI3 gi3 = c34321GIb.A02;
                                        C24750yX.A0G(fbUserSession, 0);
                                        gtb = (GTB) C273418w.A0D(gi3.A00);
                                        uriBuild = GI3.A00(gi3, "settings");
                                        enumC93794aH = EnumC93794aH.A02;
                                    } else if (pathSegments11.size() == 1 && (C18N.A0w(pathSegments11, 0).equals("activestatus") || C18N.A0w(pathSegments11, 0).equals("activestatussetting"))) {
                                        intentA0E = C18N.A0E(context, MessengerAvailabilityPreferenceActivity.class);
                                        intentA0E.putExtra(UserFlowLoggerImpl.SOURCE_ANNOTATION, AbstractC50862Ofx.A00(33));
                                    } else if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("pagertcsetting")) {
                                        intentA0E = C18N.A0E(context, PageAudioAndVideoCallsSettingActivity.class);
                                        c34321GIb.A00.get();
                                        C1BN.A0A();
                                        intentA0E.putExtra("auto_turn_on", C18N.A1X(C1CO.A08(), 36313570531089762L));
                                        String queryParameter32 = data26.getQueryParameter("entry_point");
                                        intentA0E.putExtra("rtc_settings_entrypoint", (queryParameter32 == null || !queryParameter32.equals("chatbot")) ? EnumC32456FKy.A05 : EnumC32456FKy.A03);
                                    } else if (pathSegments11.size() == 3 && C18N.A0w(pathSegments11, 0).equals("gdpr") && C18N.A0w(pathSegments11, 1).equals("consent") && C18N.A0w(pathSegments11, 2).equals("dyi")) {
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        Iterator<String> it4 = data26.getQueryParameterNames().iterator();
                                        while (it4.hasNext()) {
                                            String strA0h2 = AnonymousClass001.A0h(it4);
                                            arrayListA0t.add(new Pair(strA0h2, data26.getQueryParameter(strA0h2)));
                                        }
                                        GI3 gi32 = c34321GIb.A02;
                                        C24750yX.A0G(fbUserSession, 0);
                                        Uri.Builder builderBuildUpon = GI3.A00(gi32, "gdpr/consent/dyi").buildUpon();
                                        Iterator it5 = arrayListA0t.iterator();
                                        while (it5.hasNext()) {
                                            Pair pair = (Pair) it5.next();
                                            builderBuildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
                                        }
                                        uriBuild = builderBuildUpon.build();
                                        gtb = (GTB) C273418w.A0D(gi32.A00);
                                        enumC93794aH = EnumC93794aH.A0C;
                                    } else {
                                        if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("sapienz")) {
                                            zA0K = false;
                                            if (EndToEnd.A05() && (data = intent2.getData()) != null && (queryParameter = data.getQueryParameter("cmd")) != null) {
                                                if (queryParameter.equals("crash")) {
                                                    throw new C36175HHo("Sapienz triggred runtime crash");
                                                }
                                                zA0K = Boolean.valueOf(z);
                                            }
                                            return new C1FJ(zA0K);
                                        }
                                        if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("restrictedaccountslist")) {
                                            cls = RestrictedAccountsListActivity.class;
                                        } else if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("blockedaccountslist")) {
                                            cls = BlockPeopleActivityV2.class;
                                        } else {
                                            if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("youth_help_center")) {
                                                return C1E6.A09(Boolean.valueOf(((G9H) c34321GIb.A01.get()).A00(context, AbstractC22356AkH.A0A(ECI.A0B().authority("extbrowser"), "url", "https://www.facebook.com/help/300747499233033?helpref=faq_content"))));
                                            }
                                            if (pathSegments11.size() == 1 && C18N.A0w(pathSegments11, 0).equals("read_receipt")) {
                                                cls = ReadReceiptPreferenceActivity.class;
                                            } else {
                                                if (pathSegments11.size() != 1 || !C18N.A0w(pathSegments11, 0).equals("qp_advanced_safe_browsing_settings")) {
                                                    return c83493uC.A0B(context, intent2, null, C0RG.A0u);
                                                }
                                                cls = SafeBrowsingActivity.class;
                                            }
                                        }
                                    }
                                    intentA0E = GTB.A00(context, uriBuild, fbUserSession, gtb, null, AbstractC33009Fhk.A00(enumC93794aH), false);
                                }
                                return c83493uC.A06(context, intent2, intentA0E);
                            }
                            cls = MontagePreferenceActivity.class;
                        }
                        intentA03.setAction(strA00);
                        intentA03.addCategory("android.intent.category.DEFAULT");
                        intentA03.setData(C0C4.A04(AbstractC10760Rg.A0Z(strA0010, context.getPackageName())));
                        return c83493uC.A05(context, intentA03);
                    }
                    cls = OrcaNotificationPreferenceActivity.class;
                }
                intentA0E = C18N.A0E(context, cls);
                return c83493uC.A06(context, intent2, intentA0E);
            default:
                return null;
        }
    }

    public ArrayList A01() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add("fb-messenger://msg_messaging_ad_creation_payment_update_success");
        arrayListA0t.add("fb-messenger://msg_messaging_open_ad_creation");
        arrayListA0t.add("fb-messenger://msg_messaging_open_ad_management");
        arrayListA0t.add("fb-messenger://bloks_lwi_generic_client_callback");
        arrayListA0t.add("fb-messenger://msg_messaging_ad_creation_education_from_qp");
        arrayListA0t.add("fb-messenger://ar");
        arrayListA0t.add("fb-messenger://share");
        arrayListA0t.add("fb-messenger-secure://share");
        arrayListA0t.add("fb-messenger://user");
        arrayListA0t.add("fb-messenger://user-thread");
        arrayListA0t.add("fb-messenger-secure://omnipicker");
        arrayListA0t.add("fb-messenger://fb.me");
        arrayListA0t.add("fb-messenger://facebook.com");
        arrayListA0t.add("fb-messenger://messenger.com");
        arrayListA0t.add("fb-messenger://m.me");
        arrayListA0t.add("fb-messenger://msngr.com");
        arrayListA0t.add(AbstractC93724aA.A00(38));
        arrayListA0t.add("fb-messenger-secure://settings");
        arrayListA0t.add("fb-messenger://payments");
        return arrayListA0t;
    }
}
