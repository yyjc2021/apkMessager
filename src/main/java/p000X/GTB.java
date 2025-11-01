package p000X;

import android.app.Activity;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.credentials.SessionCookie;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.BrowserLiteFullScreenMainProcessActivity;
import com.facebook.browser.lite.BrowserLiteInMainProcessActivity;
import com.facebook.common.util.TriState;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class GTB {
    public static final List A0L = Arrays.asList(EnumC93794aH.A07, EnumC93794aH.A0f, EnumC93794aH.A0P, EnumC93794aH.A0O, EnumC93794aH.A0N, EnumC93794aH.A0Q, EnumC93794aH.A0M, EnumC93794aH.A0b, EnumC93794aH.A0n, EnumC93794aH.A0o, EnumC93794aH.A19, EnumC93794aH.A18, EnumC93794aH.A1A, EnumC93794aH.A10, EnumC93794aH.A11, EnumC93794aH.A1T, EnumC93794aH.A0j, EnumC93794aH.A14, EnumC93794aH.A16, EnumC93794aH.A0H, EnumC93794aH.A0G);
    public Intent A00;
    public final C0M4 A0J = C271818c.A00(3);
    public final C0M4 A08 = AbstractC93744aC.A0F();
    public final C48181MvR A0E = (C48181MvR) C272118f.A01(132517);
    public final C0M4 A0B = C271818c.A00(131141);
    public final C27661Am A02 = (C27661Am) C272118f.A01(65933);
    public final C0M4 A06 = C271918d.A00(132763);
    public final C0M4 A05 = C271818c.A00(101286);
    public final C0M4 A07 = AbstractC93744aC.A0G();
    public final C0M4 A0H = C271918d.A00(100025);
    public final C0M4 A03 = C271818c.A00(67365);
    public final C0M4 A04 = C271918d.A00(147466);
    public final C0M4 A0F = C271918d.A00(147493);
    public final C0M4 A0K = C271918d.A00(82804);
    public final C0M4 A09 = C271818c.A00(101210);
    public final C0M4 A0A = C271918d.A00(101284);
    public final C0M4 A0D = C271918d.A00(131952);
    public final C0M4 A0G = C271918d.A00(131548);
    public final C0M4 A0I = C271918d.A00(101285);
    public final C0M4 A0C = C271818c.A00(99887);
    public C93804aI A01 = new C93804aI(970335138);

    /* JADX WARN: Removed duplicated region for block: B:420:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0427  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A00(Context context, Uri uri, FbUserSession fbUserSession, GTB gtb, Message message, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam, boolean z) {
        boolean z2;
        String str;
        MJR mjr;
        Object obj;
        boolean z3;
        String str2;
        boolean zA1W = C18O.A1W(AbstractC272018e.A05(66263), TriState.YES);
        boolean z4 = messengerInAppBrowserLaunchParam.A0G;
        ArrayList<? extends Parcelable> arrayListA0t = null;
        ArrayList<? extends Parcelable> arrayListA0t2 = null;
        Intent intentA0C = AbstractC93734aB.A0C();
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_LOCALE", context.getResources().getConfiguration().locale);
        MessengerWebViewParams messengerWebViewParams = messengerInAppBrowserLaunchParam.A04;
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_UA", messengerWebViewParams.A05 ? "" : ((GKD) gtb.A06.get()).A01((C02P) gtb.A0B.get(), gtb.A02, messengerWebViewParams.A02));
        intentA0C.putExtra(AbstractC93724aA.A00(596), true);
        String strA1B = ECK.A1B(context);
        C24750yX.A0G(strA1B, 0);
        intentA0C.putExtra(AbstractC44809L6o.A00(203), strA1B);
        intentA0C.putExtra(AnonymousClass000.A00(275), zA1W);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_IS_RAGE_SHAKE_AVAILABLE", zA1W);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_SHOW_TITLE", !messengerWebViewParams.A08);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_SHOW_SUBTITLE", !messengerWebViewParams.A07);
        intentA0C.putExtra("BrowserLiteIntent.IABLoggingExtras.IAB_USER_CLICK_TS", System.currentTimeMillis());
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_IS_E2EE_BLACK_HOLE_ENABLED", A09(fbUserSession, messengerInAppBrowserLaunchParam));
        String strA00 = AbstractC44809L6o.A00(197);
        intentA0C.putExtra(strA00, z);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_SHOW_MENU_ITEM", !z);
        intentA0C.putExtra(AbstractC44809L6o.A00(80), z4);
        intentA0C.putExtra(AbstractC44809L6o.A00(204), true);
        ZonePolicy zonePolicy = messengerInAppBrowserLaunchParam.A02;
        if (zonePolicy == null) {
            zonePolicy = ZonePolicy.A0B;
        }
        String strName = zonePolicy.name();
        if (strName == null) {
            strName = "ALLOW_ALL_POLICY";
        }
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_ZONE_POLICY", strName);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        EnumC93794aH enumC93794aH = messengerInAppBrowserLaunchParam.A03;
        EnumC93794aH enumC93794aH2 = EnumC93794aH.A15;
        if (enumC93794aH == enumC93794aH2) {
            intentA0C.putExtra("BrowserLiteIntent.EXTRA_P2M_IAB_LISTENER", C18N.A1X(interfaceC90164IoA08, 36315314288338567L));
        }
        intentA0C.putExtra(AbstractC44809L6o.A00(196), "THEME_MESSENGER_IAB");
        String str3 = messengerInAppBrowserLaunchParam.A07;
        if (!TextUtils.isEmpty(str3)) {
            String str4 = messengerInAppBrowserLaunchParam.A0A;
            if (!TextUtils.isEmpty(str4)) {
                intentA0C.putExtra("OAUTH_BASE_URI", str3);
                intentA0C.putExtra(AbstractC44809L6o.A00(253), str4);
            }
        }
        if (messengerInAppBrowserLaunchParam.A0E) {
            intentA0C.putExtra("OAUTH_DO_NOT_REMOVE_PREVIOUS_SESSION", true);
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (message != null) {
            try {
                jSONObjectA15.put("message_id", message.A1f);
                ParticipantInfo participantInfo = message.A0L;
                if (participantInfo != null) {
                    jSONObjectA15.put("sender_id", participantInfo.A0G.f3830id);
                }
            } catch (JSONException unused) {
            }
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310314949738748L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36310314949804285L);
        if (!zAc4) {
            z2 = zAc42;
        }
        String string = jSONObjectA15.toString();
        double dAkJ = mobileConfigUnsafeContext.AkJ(37154739881115710L);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_CLOAKING_DETECTION", z2);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_CLOAKING_DETECTION_TRACKING", string);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_CLOAKING_DETECTION_PROACTIVE_SAMPLING_RATE", dAkJ);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_CLOAKING_HTML_CAPTURE", mobileConfigUnsafeContext.Ac4(36310314948821237L));
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(36310314950787326L);
        long jAxI = mobileConfigUnsafeContext.AxI(36591789927563414L);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_CLOAKING_SCREENSHOT_CAPTURE", zAc43);
        intentA0C.putExtra("BrowserLiteIntent.EXTRA_CLOAKING_SCREENSHOT_DELAY", jAxI);
        GKD gkd = (GKD) gtb.A06.get();
        C0M4 c0m4 = gkd.A00.A00;
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) c0m4.get()).Ax1();
        if (!((C4BJ) c0m4.get()).BYw() || viewerContextAx1 == ViewerContext.A01) {
            C18P.A12(C273418w.A06(gkd.A01), "FbBrowserUtil", "No logged in user at IAB session start");
        } else {
            ImmutableList immutableListA00 = ((C43Z) C273418w.A0D(gkd.A04)).A00(viewerContextAx1.mSessionCookiesString);
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            if (immutableListA00 != null) {
                C4GG c4ggA0e = C18N.A0e(immutableListA00);
                while (c4ggA0e.hasNext()) {
                    SessionCookie sessionCookie = (SessionCookie) c4ggA0e.next();
                    Iterator it = C18O.A0w(C18O.A0l(AbstractC93744aC.A0L(gkd.A03), "", 36873526902521941L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).iterator();
                    while (it.hasNext()) {
                        String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it));
                        if (strA0r != null && strA0r.length() != 0 && strA0r.equalsIgnoreCase(sessionCookie.mName) && ((str2 = sessionCookie.mSameSite) == null || str2.length() == 0)) {
                            sessionCookie.mSameSite = "None";
                        }
                    }
                    C18N.A1L(sessionCookie, arrayListA0t3);
                }
            }
            if (!arrayListA0t3.isEmpty()) {
                Bundle bundleA0E = ECK.A0E("https://facebook.com/", arrayListA0t3);
                arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(bundleA0E);
            }
            if (C273418w.A0K(gkd.A02) && !arrayListA0t3.isEmpty()) {
                Bundle bundleA0E2 = ECK.A0E("https://workplace.com/", arrayListA0t3);
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                arrayListA0t.add(bundleA0E2);
            }
        }
        if (!AnonymousClass001.A1S(AnonymousClass039.A00(context, Service.class))) {
            EnumC93794aH enumC93794aH3 = EnumC93794aH.A10;
            int i = R.anim._name_removed__res_0x7f01000a;
            int i2 = R.anim._name_removed__res_0x7f010009;
            if (enumC93794aH == enumC93794aH3) {
                i = R.anim._name_removed__res_0x7f010080;
                i2 = R.anim._name_removed__res_0x7f010082;
            }
            intentA0C.putExtra(AbstractC44809L6o.A00(195), new int[]{i, R.anim._name_removed__res_0x7f010008, R.anim._name_removed__res_0x7f01000b, i2});
        }
        if (C18N.A1X(C1CO.A03(), 72341907988029347L)) {
            intentA0C.putExtra(AbstractC44809L6o.A00(224), messengerInAppBrowserLaunchParam.A01);
        }
        if (messengerWebViewParams.A0A) {
            String string2 = context.getResources().getString(2132019405);
            int iOrdinal = enumC93794aH.ordinal();
            String str5 = iOrdinal != 14 ? iOrdinal != 16 ? iOrdinal != 20 ? null : "MESSENGER_STORY_ADS_REPORT" : "MESSENGER_CLOSE_BROWSER" : "MESSENGER_ADS_REPORT";
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("KEY_LABEL", string2);
            str = "action";
            bundleA0G.putString("action", str5);
            intentA0C.putExtra(AbstractC44809L6o.A00(194), bundleA0G);
        } else {
            boolean z5 = messengerWebViewParams.A09;
            if (!z5) {
                Resources resources = context.getResources();
                gtb.A04.get();
                String string3 = resources.getString(2132019406);
                arrayListA0t2 = AnonymousClass001.A0t();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("KEY_LABEL", string3);
                bundleA0G2.putInt("KEY_ICON_RES", C01903.platform_webview_menu_share_icon);
                bundleA0G2.putString("action", "SHARE_LINK_IN_MESSENGER");
                arrayListA0t2.add(bundleA0G2);
                Bundle bundleA04 = ECH.A04("KEY_LABEL", context.getResources().getString(R.string._name_removed__res_0x7f1400b2));
                bundleA04.putInt("KEY_ICON_RES", C01892.browser_copy);
                bundleA04.putString("action", "COPY_LINK");
                arrayListA0t2.add(bundleA04);
            }
            if (C18N.A1X(C1CO.A08(), 36323908516860775L)) {
                String string4 = context.getResources().getString(R.string._name_removed__res_0x7f140067);
                String strA002 = AbstractC44809L6o.A00(182);
                if (arrayListA0t2 == null) {
                    arrayListA0t2 = AnonymousClass001.A0t();
                }
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putString("KEY_LABEL", string4);
                bundleA0G3.putInt("KEY_ICON_RES", C01892.fb_ic_feedback_outline_20);
                bundleA0G3.putString("action", strA002);
                arrayListA0t2.add(bundleA0G3);
            }
            if (!messengerWebViewParams.A06 && !z5) {
                String strA003 = AbstractC44809L6o.A00(246);
                if (arrayListA0t2 == null) {
                    arrayListA0t2 = AnonymousClass001.A0t();
                }
                Bundle bundleA0G4 = C18N.A0G();
                bundleA0G4.putString("KEY_LABEL", strA003);
                bundleA0G4.putInt("KEY_ICON_RES", -1);
                bundleA0G4.putString("action", null);
                arrayListA0t2.add(bundleA0G4);
            }
            String string5 = context.getResources().getString(R.string._name_removed__res_0x7f1400b0);
            if (arrayListA0t2 == null) {
                arrayListA0t2 = AnonymousClass001.A0t();
            }
            Bundle bundleA0G5 = C18N.A0G();
            bundleA0G5.putString("KEY_LABEL", string5);
            bundleA0G5.putInt("KEY_ICON_RES", C01892.fb_ic_app_facebook_circle_outline_20);
            str = "action";
            bundleA0G5.putString("action", "ACTION_PRIVACY_POLICY");
            arrayListA0t2.add(bundleA0G5);
        }
        if (!MessengerInAppBrowserLaunchParam.A0H.equals(messengerInAppBrowserLaunchParam)) {
            intentA0C.putExtra("BrowserLiteIntent.DISPLAY_HEIGHT_RATIO", messengerWebViewParams.A00);
            String str6 = messengerInAppBrowserLaunchParam.A0C;
            if (!Platform.stringIsNullOrEmpty(str6)) {
                Bundle bundleA0G6 = C18N.A0G();
                bundleA0G6.putString("BrowserLiteIntent.MessengerExtras.KEY_ICON_URL", str6);
                bundleA0G6.putString(str, "ACTION_MESSENGER_OPEN_THREAD");
                intentA0C.putExtra("BrowserLiteIntent.MessengerExtras.EXTRA_PROFILE_ICON", bundleA0G6);
            }
        }
        String strA0e = C18O.A0e();
        Bundle bundleA0G7 = C18N.A0G();
        bundleA0G7.putString(AbstractC44809L6o.A00(206), strA0e);
        bundleA0G7.putString("BrowserLiteIntent.MessengerExtras.EXTRA_PAGE_ID", messengerInAppBrowserLaunchParam.A0B);
        Bundle bundle = messengerInAppBrowserLaunchParam.A00;
        boolean zA0A = A0A(messengerInAppBrowserLaunchParam.A01, enumC93794aH);
        boolean z6 = false;
        if (bundle != null) {
            String string6 = bundle.getString(AbstractC93724aA.A00(339), "");
            if (enumC93794aH == enumC93794aH2 && !"".equals(string6)) {
                z6 = true;
            }
        }
        bundleA0G7.putString(AbstractC44809L6o.A00(205), (!C18N.A1X(C1CO.A08(), 36315314288928397L) || zA0A || z6) ? enumC93794aH.value : "");
        bundleA0G7.putString("BrowserLiteIntent.MessengerExtras.EXTRA_MESSAGE_ID", messengerInAppBrowserLaunchParam.A06);
        bundleA0G7.putString("thread_id", messengerInAppBrowserLaunchParam.A0D);
        bundleA0G7.putDouble("BrowserLiteIntent.MessengerExtras.EXTRA_HEIGHT_RATIO", messengerWebViewParams.A00);
        bundleA0G7.putString(AbstractC44809L6o.A00(71), messengerInAppBrowserLaunchParam.A05);
        String strA004 = AbstractC44809L6o.A00(81);
        Bundle bundleExtra = intentA0C.getBundleExtra(strA004);
        if (bundleExtra != null) {
            bundleExtra.putAll(bundleA0G7);
        } else {
            C24750yX.A0C(intentA0C.putExtra(strA004, bundleA0G7));
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setData(uri);
        if (messengerInAppBrowserLaunchParam.A0F) {
            mjr = MJR.A0I;
            obj = BrowserLiteFullScreenMainProcessActivity.class;
        } else {
            mjr = MJR.A0J;
            obj = BrowserLiteInMainProcessActivity.class;
        }
        Pair pair = new Pair(mjr, obj);
        intentA03.setComponent(new ComponentName(context, (Class<?>) pair.second));
        intentA03.putExtra("BrowserLiteIntent.EXTRA_BROWSER_LITE_FRAGMENT_INVOKE_ORIGIN", (Serializable) pair.first);
        intentA03.addFlags(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
        if (!(context instanceof Activity)) {
            intentA03.addFlags(268435456);
        }
        if (arrayListA0t2 != null) {
            intentA0C.putParcelableArrayListExtra(AbstractC44809L6o.A00(201), arrayListA0t2);
        }
        if (arrayListA0t != null) {
            intentA0C.putParcelableArrayListExtra("BrowserLiteIntent.EXTRA_COOKIES", arrayListA0t);
        }
        intentA03.putExtras(intentA0C);
        intentA03.putExtra(AbstractC44809L6o.A00(22), "fblink_messenger");
        intentA03.putExtra("BrowserLiteIntent.MessengerExtras.EXTRA_SHOULD_HIDE_SHARE", messengerWebViewParams.A09);
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        if (messengerWebViewParams.A04) {
            z3 = C18N.A1X(interfaceC90164IoA082, 36315314288469641L);
        }
        intentA03.putExtra("BrowserLiteIntent.EXTRA_IS_CHECKPOINT_EXTENTION_ENABLED", z3);
        intentA03.putExtra("BrowserLiteIntent.EXTRA_IS_ACCOUNT_SETTING_EXTENSION_ENABLED", messengerWebViewParams.A03 && C18N.A1X(interfaceC90164IoA082, 36315314288404104L));
        intentA03.putExtra("BrowserLiteIntent.EXTRA_REQUEST_LOG_LEVEL", "DOMAINS_WITH_RESOURCES");
        intentA03.putExtra("BrowserLiteIntent.EXTRA_IS_E2EE_BLACK_HOLE_LOGGING_ENABLED", C18N.A1X(C1CO.A08(), 36315314287683201L));
        ZonePolicy zonePolicy2 = messengerInAppBrowserLaunchParam.A02;
        intentA03.putExtra(AbstractC44809L6o.A00(199), C18O.A1W(zonePolicy2, ZonePolicy.A0D));
        intentA03.putExtra(AbstractC44809L6o.A00(198), zonePolicy2 == ZonePolicy.A0B);
        if (A09(fbUserSession, messengerInAppBrowserLaunchParam)) {
            intentA03.putExtra(AbstractC44809L6o.A00(202), C18N.A1X(C1CO.A08(), 36319480406031701L));
        }
        intentA03.putExtra("BrowserLiteIntent.EXTRA_IS_SAFE_BROWSING_IMAGE_ENABLED", true);
        intentA03.putExtra(AbstractC44809L6o.A00(200), ((C122545pm) C1C7.A04(fbUserSession, 82247)).A03() == EnumC122555pn.A05);
        intentA03.putExtra(strA00, A08(fbUserSession, messengerInAppBrowserLaunchParam));
        String str7 = messengerInAppBrowserLaunchParam.A04.A01;
        if (!TextUtils.isEmpty(str7)) {
            intentA03.putExtra("BrowserLiteIntent.MessengerExtras.EXTRA_CHECKPOINT_FLOW_ID", str7);
        }
        Bundle bundle2 = messengerInAppBrowserLaunchParam.A00;
        if (bundle2 != null) {
            intentA03.putExtras(bundle2);
        }
        gtb.A0H.get();
        GM0.A00(intentA03);
        if (AbstractC93734aB.A11() == C02P.A0X) {
            gtb.A0E.A03.put(strA0e, new C48012Ms4());
        }
        return intentA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MessengerInAppBrowserLaunchParam A01(MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        ZonePolicy zonePolicy;
        GJM gjm = new GJM(messengerInAppBrowserLaunchParam);
        EnumC93794aH enumC93794aH = messengerInAppBrowserLaunchParam.A03;
        IabCommonTrait iabCommonTrait = messengerInAppBrowserLaunchParam.A01;
        gjm.A0G = A0A(iabCommonTrait, enumC93794aH);
        if (enumC93794aH == EnumC93794aH.A0i) {
            zonePolicy = ZonePolicy.A0B;
        } else if (A0A(iabCommonTrait, enumC93794aH)) {
            zonePolicy = ZonePolicy.A03;
        } else if (enumC93794aH != EnumC93794aH.A1V) {
            zonePolicy = ZonePolicy.A0D;
        }
        gjm.A02 = zonePolicy;
        return new MessengerInAppBrowserLaunchParam(gjm);
    }

    public static void A02(Activity activity, Context context, Intent intent, Uri uri, FbUserSession fbUserSession, GTB gtb, Message message, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam, Integer num, boolean z) {
        Intent intentA00 = A00(context, uri, fbUserSession, gtb, message, messengerInAppBrowserLaunchParam, z);
        if (intent != null) {
            Bundle bundleA0G = C18N.A0G();
            String strA00 = AbstractC44809L6o.A00(81);
            if (intent.hasExtra(strA00)) {
                bundleA0G.putAll(intent.getBundleExtra(strA00));
            }
            if (intentA00.hasExtra(strA00)) {
                bundleA0G.putAll(intentA00.getBundleExtra(strA00));
            }
            intentA00.putExtras(intent);
            intentA00.putExtra(strA00, bundleA0G);
        }
        AbstractC272018e.A05(82248);
        if (uri == null || !z) {
            if (!A09(fbUserSession, messengerInAppBrowserLaunchParam) || C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341985298686056L)) {
                A05(activity, context, intentA00, fbUserSession, gtb, messengerInAppBrowserLaunchParam, num);
                return;
            }
            ((G9P) gtb.A0C.get()).A00("MessengerBrowserLauncher", "Start loadBlackHoleUrls");
            gtb.A0F.get();
            G5C g5c = new G5C(activity, context, intentA00, uri, fbUserSession, gtb, messengerInAppBrowserLaunchParam, num);
            F7t f7t = new F7t(AbstractC22359AkK.A0l(fbUserSession));
            ECr eCrA00 = ECr.A00(g5c, 106);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7t, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCrA00);
            if (interfaceExecutorC879147rA0P.CtE(EDK.A01(f7t, mailboxFutureImplA06, 72))) {
                return;
            }
            mailboxFutureImplA06.A08();
            return;
        }
        ((G9P) gtb.A0C.get()).A00("MessengerBrowserLauncher", "Start handleAdvancedSafeBrowsingUrl");
        A06(fbUserSession, gtb, messengerInAppBrowserLaunchParam, uri.toString(), "message_url_clicked");
        C0M4 c0m4 = gtb.A08;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C28051Cd c28051Cd = C1DM.A08;
        String strBGH = fbSharedPreferencesA0Q.BGH(C5S3.A08(str));
        if (strBGH == null) {
            strBGH = C18O.A0e();
            C48c c48cA0V = C18P.A0V(c0m4);
            c48cA0V.CkF(C5S3.A08(str), strBGH);
            c48cA0V.commit();
        }
        C93804aI c93804aI = gtb.A01;
        c93804aI.A00();
        c93804aI.A03("qpl_join_id", strBGH);
        C122505pi c122505pi = (C122505pi) C1C7.A04(fbUserSession, 98447);
        c93804aI.A01("start_on_device_database_lookup");
        String string = uri.toString();
        C34087G4c c34087G4c = new C34087G4c(context, intentA00, uri, fbUserSession, gtb, messengerInAppBrowserLaunchParam);
        C24750yX.A0G(string, 1);
        C122515pj c122515pj = c122505pi.A03;
        ECr eCrA002 = ECr.A00(c34087G4c, 101);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c122515pj.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCrA002);
        if (interfaceExecutorC879147rARm.CtE(new C35640Gwp(c122515pj, mailboxFutureImplA062, string, 12))) {
            return;
        }
        mailboxFutureImplA062.cancel(false);
    }

    public static void A03(Activity activity, Context context, Intent intent, Uri uri, FbUserSession fbUserSession, GTB gtb, Message message, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam, Integer num, boolean z) {
        MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParamA01 = A01(messengerInAppBrowserLaunchParam);
        if (A07(context, uri, fbUserSession, gtb, messengerInAppBrowserLaunchParamA01.A03)) {
            return;
        }
        C120075lL c120075lL = (C120075lL) AbstractC272018e.A07(context, 82453);
        if (!((FbUserSessionImpl) fbUserSession).A04 && !c120075lL.A01()) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
            if (mobileConfigUnsafeContext.Ac4(72340434815030286L) || (messengerInAppBrowserLaunchParamA01.A03 == EnumC93794aH.A0H && mobileConfigUnsafeContext.Ac4(72341229383654044L))) {
                c120075lL.A00(new C34975GiT(activity, context, intent, uri, fbUserSession, gtb, message, messengerInAppBrowserLaunchParamA01, messengerInAppBrowserLaunchParam, num, z));
                return;
            }
        }
        A02(activity, context, intent, uri, fbUserSession, gtb, message, messengerInAppBrowserLaunchParam, num, z);
    }

    public static void A04(Activity activity, Context context, Intent intent, FbUserSession fbUserSession, GTB gtb, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam, Integer num) {
        boolean zA0A;
        G9P g9p;
        StringBuilder sbA0k;
        String str;
        C0M4 c0m4 = gtb.A0C;
        ((G9P) c0m4.get()).A00("MessengerBrowserLauncher", AnonymousClass001.A0Z(num, "Start launchIABIntent. requestCode: ", AnonymousClass001.A0k()));
        C120075lL c120075lL = (C120075lL) AbstractC272018e.A07(context, 82453);
        C0M4 c0m42 = gtb.A09;
        C62162rm c62162rm = (C62162rm) c0m42.get();
        EnumC93794aH enumC93794aH = messengerInAppBrowserLaunchParam.A03;
        boolean zA01 = c120075lL.A01();
        C24750yX.A0G(enumC93794aH, 1);
        EnumC93794aH enumC93794aH2 = EnumC93794aH.A0H;
        if (enumC93794aH == enumC93794aH2) {
            C62162rm.A02(c62162rm).markerAnnotate(263198927, "is_iab_cookies_saved", zA01);
        }
        if (activity == null) {
            zA0A = ((C06I) gtb.A0J.get()).A06().A0B(context, intent);
            C62162rm c62162rm2 = (C62162rm) c0m42.get();
            Integer num2 = C0RG.A01;
            AbstractC93754aD.A1N(fbUserSession, num2, 1);
            if (enumC93794aH == enumC93794aH2) {
                C62162rm.A04(c62162rm2, num2, zA0A);
            }
            g9p = (G9P) c0m4.get();
            sbA0k = AnonymousClass001.A0k();
            str = "Finish launchActivity. intentLaunchResult: ";
        } else {
            if (num == null) {
                C62162rm c62162rm3 = (C62162rm) c0m42.get();
                C24750yX.A0G(fbUserSession, 0);
                if (enumC93794aH == enumC93794aH2) {
                    C62162rm.A05(c62162rm3, "Invalid arguments passed to launchIABIntent");
                }
                ((G9P) c0m4.get()).A00("MessengerBrowserLauncher", "Invalid arguments passed to launchIABIntent");
                throw AnonymousClass001.A0L("Not valid arguments. provide requestCode and (activity or fragment) or not any of three");
            }
            zA0A = ((C06I) gtb.A0J.get()).A06().A0A(activity, intent, num.intValue());
            C62162rm c62162rm4 = (C62162rm) c0m42.get();
            Integer num3 = C0RG.A01;
            AbstractC93754aD.A1N(fbUserSession, num3, 1);
            if (enumC93794aH == enumC93794aH2) {
                C62162rm.A04(c62162rm4, num3, zA0A);
            }
            g9p = (G9P) c0m4.get();
            sbA0k = AnonymousClass001.A0k();
            str = "Finish launchActivityForResult with activity. intentLaunchResult: ";
        }
        sbA0k.append(str);
        sbA0k.append(zA0A);
        g9p.A00("MessengerBrowserLauncher", sbA0k.toString());
        G4Y g4y = (G4Y) gtb.A05.get();
        synchronized (g4y) {
            g4y.A00 = 2;
            g4y.A02 = C273418w.A01(g4y.A05);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(final Activity activity, final Context context, final Intent intent, final FbUserSession fbUserSession, final GTB gtb, final MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam, final Integer num) {
        boolean z;
        long j;
        AbstractC83543uH.A01(intent.getData());
        G4Y g4y = (G4Y) gtb.A05.get();
        synchronized (g4y) {
            try {
                if (!g4y.A04) {
                    long jA01 = C273418w.A01(g4y.A05);
                    int i = g4y.A00;
                    if (i == 1) {
                        j = g4y.A01;
                    } else if (i != 2) {
                        if (i == 3) {
                            j = g4y.A03 + 10000;
                        }
                    } else {
                        j = g4y.A02 + 10000;
                    }
                    z = jA01 > j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z ? false : true) {
            ((G9P) gtb.A0C.get()).A00("MessengerBrowserLauncher", "[No-op] PreventDuplicateIABLaunch");
            return;
        }
        if (C18N.A1X(C1CO.A08(), 36321348716807656L)) {
            EnumC93794aH enumC93794aH = messengerInAppBrowserLaunchParam.A03;
            if ((!A0L.contains(enumC93794aH)) && enumC93794aH != EnumC93794aH.A1V) {
                C26769CjG c26769CjG = (C26769CjG) gtb.A0K.get();
                Function0 function0 = new Function0() { // from class: X.HGu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        GTB gtb2 = gtb;
                        FbUserSession fbUserSession2 = fbUserSession;
                        GTB.A04(activity, context, intent, fbUserSession2, gtb2, messengerInAppBrowserLaunchParam, num);
                        return null;
                    }
                };
                EMM emm = new EMM(0, context, fbUserSession, gtb);
                boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
                if (AbstractC40711qG.A00(context) != EnumC40731qI.A03 && C18N.A1X(C1CO.A08(), 36321348716348899L)) {
                    C0M4 c0m4 = ((C26768CjF) C273418w.A0D(c26769CjG.A00)).A00.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                    User userA0Y = C18P.A0Y();
                    C28081Cg c28081Cg = C28061Ce.A01;
                    C28061Ce c28061CeA03 = c28081Cg.A03(C1DM.A6s, userA0Y.A17);
                    if (!fbSharedPreferencesA0R.Ac7(C28061Ce.A00(c28061CeA03, c28061CeA03), false)) {
                        long jA0B = C18N.A0B(C1CO.A08(), 36602823693310388L);
                        FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m4);
                        C28061Ce c28061CeA032 = c28081Cg.A03(C1DM.A6t, C18P.A0Y().A17);
                        long jAtr = jA0B - fbSharedPreferencesA0R2.Atr(C28061Ce.A00(c28061CeA032, c28061CeA032), 0);
                        if (jAtr >= 0 && jAtr > 0) {
                            Object objA05 = AbstractC272018e.A05(82807);
                            C27267Crf c27267Crf = new C27267Crf(fbUserSession, c26769CjG, function0, emm);
                            C271918d c271918dA00 = C271918d.A00(131714);
                            HXU.A00(context);
                            FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
                            if (fragmentActivity != null) {
                                C36871Heg c36871Heg = new C36871Heg(new C22732Aqe(6, fbUserSession, objA05, c27267Crf));
                                C36871Heg c36871Heg2 = new C36871Heg(new C22732Aqe(7, fbUserSession, objA05, c27267Crf));
                                C36871Heg c36871Heg3 = new C36871Heg(new C22732Aqe(8, fbUserSession, objA05, context));
                                C44827L7j c44827L7j = (C44827L7j) c271918dA00.get();
                                C0X0 c0x0BH4 = fragmentActivity.BH4();
                                C24750yX.A0C(c0x0BH4);
                                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.messaging.transparency_iab");
                                n3iA0D.A01(c36871Heg, "on_complete");
                                n3iA0D.A01(c36871Heg2, "on_privacy_policy_click");
                                n3iA0D.A01(c36871Heg3, "on_settings_click");
                                c44827L7j.A0A(context, c0x0BH4, new MSGBloksBottomSheetBehavior(zA0Q, zA0Q, zA0Q), new C34596Gc7(zA0Q ? 1 : 0, fbUserSession, c27267Crf, objA05), n3iA0D.A00(), 50, 75);
                                GET.A00("INTERSTITIAL_SHOWN");
                                return;
                            }
                            return;
                        }
                    }
                }
                function0.invoke();
                return;
            }
        }
        A04(activity, context, intent, fbUserSession, gtb, messengerInAppBrowserLaunchParam, num);
    }

    public static void A06(FbUserSession fbUserSession, GTB gtb, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam, String str, String str2) {
        ZonePolicy zonePolicy = messengerInAppBrowserLaunchParam.A02;
        if (zonePolicy == ZonePolicy.A0B || C18N.A1X(C1CO.A08(), 36319480406031701L)) {
            ((N2Q) gtb.A0D.get()).A00(fbUserSession, str2);
        } else if (zonePolicy == ZonePolicy.A0D && "message_url_clicked".equals(str2)) {
            ((N2Q) gtb.A0D.get()).A01(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(Context context, Uri uri, FbUserSession fbUserSession, GTB gtb, EnumC93794aH enumC93794aH) {
        Intent intentA0D = AbstractC93734aB.A0D(uri);
        if (((C34331dm) gtb.A03.get()).A03(fbUserSession, 44) || ((C48226MwQ) gtb.A0A.get()).A00(uri, fbUserSession)) {
            boolean z = !A0L.contains(enumC93794aH);
            if (C18N.A1X(C1CO.A08(), 36321348716742119L)) {
                boolean z2 = ((G9G) AbstractC272018e.A05(82803)).A00();
                if (!z || !z2) {
                    return false;
                }
            }
        }
        ((G9P) gtb.A0C.get()).A00("MessengerBrowserLauncher", "Start launchSystemBrowser");
        AbstractC10200Or.A0B(context, intentA0D);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(FbUserSession fbUserSession, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        boolean z;
        Object objA11 = AbstractC93734aB.A11();
        AbstractC272018e.A05(101287);
        C122545pm c122545pm = (C122545pm) C1C7.A04(fbUserSession, 82247);
        ZonePolicy zonePolicy = messengerInAppBrowserLaunchParam.A02;
        if (zonePolicy != ZonePolicy.A0B) {
            z = zonePolicy == ZonePolicy.A0D;
        }
        if (objA11 == C02P.A0Q && c122545pm.A03() == EnumC122555pn.A02) {
            return (C18N.A1X(C1CO.A08(), 36315314288862860L) || z) && C18N.A1X(C1CO.A0B(fbUserSession, 0), 36319480406162775L);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(FbUserSession fbUserSession, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        boolean z;
        Object objA11 = AbstractC93734aB.A11();
        AbstractC272018e.A05(101287);
        C122545pm c122545pm = (C122545pm) C1C7.A04(fbUserSession, 82247);
        ZonePolicy zonePolicy = messengerInAppBrowserLaunchParam.A02;
        if (zonePolicy != ZonePolicy.A0B) {
            z = zonePolicy == ZonePolicy.A0D;
        }
        if (objA11 != C02P.A0Q) {
            return false;
        }
        if ((C18N.A1X(C1CO.A0B(fbUserSession, 0), 36319480405572942L) || C18N.A1X(C1CO.A08(), 36319480405638479L)) && c122545pm.A03() == EnumC122555pn.A05) {
            return C18N.A1X(C1CO.A08(), 36315314288862860L) || z;
        }
        return false;
    }

    public static boolean A0A(IabCommonTrait iabCommonTrait, EnumC93794aH enumC93794aH) {
        return A0L.contains(enumC93794aH) || (iabCommonTrait != null && iabCommonTrait.AgX() == C0RG.A00 && iabCommonTrait.AlT().contains(MJC.A08));
    }

    public void A0B(Context context, Uri uri, FbUserSession fbUserSession) {
        A0E(context, uri, fbUserSession, MessengerInAppBrowserLaunchParam.A0H);
    }

    public void A0C(Context context, Uri uri, FbUserSession fbUserSession, Message message, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        EnumC93794aH enumC93794aH2 = enumC93794aH;
        ((G9P) this.A0C.get()).A00("MessengerBrowserLauncher", "Start openBrowser.");
        if (enumC93794aH == null) {
            enumC93794aH2 = EnumC93794aH.A1V;
        }
        MessengerWebViewParams messengerWebViewParams = MessengerInAppBrowserLaunchParam.A0I;
        if (((C48226MwQ) this.A0A.get()).A00(uri, fbUserSession) && uri.getPath() != null && uri.getPath().equals("/business_payments/wizard/")) {
            messengerWebViewParams = new MessengerWebViewParams(null, null, messengerWebViewParams.A00, false, false, true, false, false, false, false);
        }
        MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = new MessengerInAppBrowserLaunchParam(null, enumC93794aH2, messengerWebViewParams, null, null, null, null, null, null, false, false);
        C1E6.A0D(new C35959H8x(2, context, uri, fbUserSession, this, message, messengerInAppBrowserLaunchParam), ((NEn) this.A0G.get()).A01(fbUserSession, threadKey, messengerInAppBrowserLaunchParam));
    }

    @NeverInline
    public void A0D(Context context, Uri uri, FbUserSession fbUserSession, EnumC93794aH enumC93794aH) {
        A0C(context, uri, fbUserSession, null, null, enumC93794aH);
    }

    @NeverInline
    public void A0E(Context context, Uri uri, FbUserSession fbUserSession, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        A03(null, context, null, uri, fbUserSession, this, null, messengerInAppBrowserLaunchParam, null, A08(fbUserSession, messengerInAppBrowserLaunchParam));
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0F(Context context, Uri uri, FbUserSession fbUserSession) {
        boolean z;
        PackageManager packageManager;
        if (!NPS.A06(uri)) {
            z = A0G(uri, fbUserSession);
        }
        if (!z) {
            return false;
        }
        if (this.A00 == null) {
            Intent intentA0C = AbstractC93734aB.A0C();
            this.A00 = intentA0C;
            intentA0C.addCategory("android.intent.category.BROWSABLE");
        }
        this.A00.setData(uri);
        if (!GI2.A00(this.A00, context.getApplicationInfo(), context.getPackageManager()).isEmpty()) {
            return false;
        }
        this.A0I.get();
        Boolean boolA0K = false;
        Boolean boolA0K2 = boolA0K;
        if (uri.getScheme() != null && C0CU.A05(uri) && !uri.toString().startsWith(C33651cP.A1C) && !C0CU.A03(uri) && !C0CU.A06(uri)) {
            boolA0K = AnonymousClass001.A0K();
        }
        if (boolA0K.booleanValue() && (packageManager = context.getPackageManager()) != null) {
            Intent intentA0C2 = AbstractC93734aB.A0C();
            intentA0C2.setData(uri);
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentA0C2, 65536);
            if (!listQueryIntentActivities.isEmpty()) {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityInfo activityInfo = it.next().activityInfo;
                    if (activityInfo != null) {
                        if (GGW.A00.contains(((PackageItemInfo) activityInfo).packageName)) {
                            boolA0K2 = AnonymousClass001.A0K();
                            break;
                        }
                    }
                }
            }
        }
        return !boolA0K2.booleanValue();
    }

    public boolean A0G(Uri uri, FbUserSession fbUserSession) {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        String strBGE = mobileConfigUnsafeContext.BGE(36881751754212644L, "");
        C1Vd.A00(AbstractC33504Fqj.A00, interfaceC90164IoA08, 0);
        mobileConfigUnsafeContext.Ac4(36318801800870491L);
        return (uri == null || !GLV.A02(strBGE, uri.toString())) && C18N.A1X(C1CO.A08(), 2342158323500983932L) && !C18N.A0Q(this.A08).Ac7(C1DM.A1X, false) && (((C34331dm) this.A03.get()).A03(fbUserSession, 44) || ((C48226MwQ) this.A0A.get()).A00(uri, fbUserSession));
    }
}
