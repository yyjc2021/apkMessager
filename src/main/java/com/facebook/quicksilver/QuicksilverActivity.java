package com.facebook.quicksilver;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.breakpad.BreakpadManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.model.CloudGamingSupportedFeature;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10200Or;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC18130li;
import p000X.AbstractC19000nL;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36438HSt;
import p000X.AbstractC40364JBh;
import p000X.AbstractC41551rr;
import p000X.AbstractC41631rz;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47357Mgm;
import p000X.AbstractC48587NBc;
import p000X.AbstractC48941Ndl;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C05A;
import p000X.C07260Aa;
import p000X.C0A7;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0Ll;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C124755u4;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1YA;
import p000X.C24750yX;
import p000X.C25212BsP;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27801Bb;
import p000X.C27831D8n;
import p000X.C28231Dh;
import p000X.C2pS;
import p000X.C37780HxL;
import p000X.C37991kY;
import p000X.C40340JAj;
import p000X.C40778JRx;
import p000X.C41681s6;
import p000X.C41717JmN;
import p000X.C41724JmU;
import p000X.C43411vV;
import p000X.C43961wV;
import p000X.C45589LgU;
import p000X.C45611zV;
import p000X.C46797MQj;
import p000X.C47838Mp9;
import p000X.C47843MpE;
import p000X.C47970MrL;
import p000X.C48215Mw4;
import p000X.C48288Myf;
import p000X.C48318MzC;
import p000X.C48352Mzq;
import p000X.C48412N3v;
import p000X.C48645NEf;
import p000X.C48944Ndo;
import p000X.C49151Nhb;
import p000X.C49779Nyi;
import p000X.C49832O0k;
import p000X.C4A5;
import p000X.C52W;
import p000X.C60842pM;
import p000X.C84783ws;
import p000X.DialogC37896Hzm;
import p000X.EB9;
import p000X.ECF;
import p000X.ECG;
import p000X.ECJ;
import p000X.EnumC25981CMb;
import p000X.EnumC46629MIl;
import p000X.EnumC46668MKu;
import p000X.EnumC60882pR;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC44126KrW;
import p000X.InterfaceC44330Kuq;
import p000X.InterfaceC50475OUm;
import p000X.InterfaceC55672eG;
import p000X.InterfaceC75653dP;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC882149b;
import p000X.LFO;
import p000X.LFk;
import p000X.LT8;
import p000X.MI0;
import p000X.MJ1;
import p000X.MX1;
import p000X.MXX;
import p000X.NH0;
import p000X.NP2;
import p000X.NPR;
import p000X.OS9;
import p000X.ViewOnSystemUiVisibilityChangeListenerC34513Gal;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class QuicksilverActivity extends FbFragmentActivity implements InterfaceC83863v3, InterfaceC882149b, InterfaceC50475OUm, ComponentCallbacks2, InterfaceC55672eG, InterfaceC44126KrW, OS9 {
    public Fragment A01;
    public DialogC37896Hzm A02;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C41681s6 A09;
    public LithoView A0A;
    public LT8 A0C;
    public C27831D8n A0D;
    public NH0 A0E;
    public C37780HxL A0F;
    public C43961wV A0G;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public int A00 = 1;
    public boolean A0V = false;
    public boolean A0U = false;
    public boolean A0I = false;
    public boolean A0K = false;
    public boolean A0J = false;
    public final EB9 A0Y = new C49779Nyi(this);
    public final View.OnSystemUiVisibilityChangeListener A0W = new ViewOnSystemUiVisibilityChangeListenerC34513Gal(this, 1);
    public final NPR A0e = (NPR) C272118f.A01(132785);
    public final C0M4 A0X = AbstractC93744aC.A0G();
    public final C47843MpE A0f = (C47843MpE) C272118f.A01(131235);
    public final C0M4 A0a = C271818c.A00(131792);
    public final C0M4 A0d = C271818c.A00(131979);
    public final C0M4 A0b = C271818c.A00(132781);
    public final C0M4 A0c = C271818c.A00(132789);
    public final Queue A0Z = new ConcurrentLinkedQueue();
    public boolean A0L = true;
    public Runnable A0H = null;
    public C46797MQj A0B = (C46797MQj) C28231Dh.A01(this, 131234);
    public MXX A03 = (MXX) C28231Dh.A01(this, 132784);

    public static C124755u4 A1A(QuicksilverActivity quicksilverActivity) {
        LT8 lt8 = quicksilverActivity.A0C;
        if (lt8 == null || lt8.A1X() == null) {
            return null;
        }
        return quicksilverActivity.A0C.A1X().A02;
    }

    private QuicksilverIntentExtras A1B() throws UnsupportedEncodingException {
        String str;
        Integer num;
        String strA1D;
        String strDecode = null;
        Intent intent = getIntent();
        C24750yX.A0G(intent, 0);
        String stringExtra = intent.getStringExtra("app_id");
        String stringExtra2 = intent.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
        if (stringExtra2 == null || stringExtra2.length() == 0) {
            stringExtra2 = XplatRemoteAsset.UNKNOWN;
        }
        Serializable serializableExtra = intent.getSerializableExtra("source_context");
        MJ1 mj1ValueOf = serializableExtra instanceof String ? MJ1.valueOf((String) serializableExtra) : (MJ1) serializableExtra;
        String stringExtra3 = intent.getStringExtra("source_id");
        if (mj1ValueOf == null || stringExtra3 == null || stringExtra3.length() == 0) {
            mj1ValueOf = MJ1.SOLO;
        }
        String stringExtra4 = intent.getStringExtra("invitation_id");
        int longExtra = (int) intent.getLongExtra("game_type", -1L);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(AbstractC76793hO.A00(636));
        ImmutableList immutableListCopyOf = stringArrayListExtra != null ? ImmutableList.copyOf((Collection) stringArrayListExtra) : null;
        String stringExtra5 = intent.getStringExtra("entry_point_data");
        if (stringExtra5 == null || !C24750yX.A0W("%", 1, stringExtra5)) {
            strDecode = stringExtra5;
        } else {
            try {
                strDecode = URLDecoder.decode(stringExtra5, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        String stringExtra6 = intent.getStringExtra("game_link");
        boolean booleanExtra = intent.getBooleanExtra("tab_redirection", false);
        boolean booleanExtra2 = intent.getBooleanExtra("open_tab_on_close", false);
        boolean booleanExtra3 = intent.getBooleanExtra("open_play_pivot_tab_on_close", false);
        boolean z = false;
        boolean z2 = false;
        String stringExtra7 = intent.getStringExtra("cloud_binary_id");
        String stringExtra8 = intent.getStringExtra("cgreferral");
        String stringExtra9 = intent.getStringExtra("cloud_session_id");
        String stringExtra10 = intent.getStringExtra("coplay_session_id");
        if (stringExtra9 == null) {
            stringExtra9 = String.valueOf(new Random().nextInt());
        }
        String stringExtra11 = intent.getStringExtra("instant_tournament_sticker_id");
        String stringExtra12 = intent.getStringExtra("entrypoint_video_id");
        String stringExtra13 = intent.getStringExtra(AbstractC76793hO.A00(27));
        String stringExtra14 = intent.getStringExtra(AbstractC76793hO.A00(436));
        String stringExtra15 = intent.getStringExtra(AbstractC76793hO.A00(401));
        String strA00 = AbstractC76793hO.A00(452);
        String stringExtra16 = intent.getStringExtra(strA00);
        String stringExtra17 = intent.getStringExtra("gd_impression_id");
        intent.getBooleanExtra("intent_is_coplay", false);
        String stringExtra18 = intent.getStringExtra("play_style");
        String stringExtra19 = intent.getStringExtra("environment_type");
        String strA0X = AbstractC44811L6q.A0X(this, Property.SYMBOL_Z_ORDER_SOURCE);
        if ("home_screen_shortcut".equals(strA0X)) {
            this.A0M.get();
            Integer num2 = C0RG.A0j;
            Integer num3 = C0RG.A03;
            Integer num4 = C0RG.A0Z;
            C18Q.A0W(num2, num3, num4);
            stringExtra2 = AbstractC47357Mgm.A00(num4, num3);
            str = "ANDROID_INSTANT_GAME_SHORTCUT";
        } else {
            str = "IG_REDIRECTION";
            if ("fb_reels".equals(strA0X)) {
                String upperCase = AbstractC44811L6q.A0X(this, strA00).toUpperCase(Locale.ROOT);
                if (upperCase.equals("A2U_ARCADE_UNIT")) {
                    num = C0RG.A00;
                } else if (upperCase.equals("A2U_BOT_MENU")) {
                    num = C0RG.A01;
                } else if (upperCase.equals("A2U_BOT_MESSAGE")) {
                    num = C0RG.A0C;
                } else if (upperCase.equals("A2U_FEED_UNIT")) {
                    num = C0RG.A0N;
                } else if (upperCase.equals("A2U_JEWEL_NOTIFICATION")) {
                    num = C0RG.A0Y;
                } else if (upperCase.equals("A2U_QUICK_PROMOTION")) {
                    num = C0RG.A0j;
                } else if (upperCase.equals("A2U_TAB_NOTIFICATION")) {
                    num = C0RG.A0u;
                } else if (upperCase.equals("ADMIN_MESSAGE")) {
                    num = C0RG.A15;
                } else if (upperCase.equals("ADS")) {
                    num = C0RG.A1G;
                } else if (upperCase.equals("ALOHA_GAMEHOST")) {
                    num = C0RG.A1O;
                } else if (upperCase.equals("APP_ATTRIBUTION")) {
                    num = C0RG.A02;
                } else if (upperCase.equals("AYMT")) {
                    num = C0RG.A03;
                } else if (upperCase.equals("BOT_MENU")) {
                    num = C0RG.A04;
                } else if (upperCase.equals("BOT_NULL_STATE")) {
                    num = C0RG.A05;
                } else if (upperCase.equals("BRACKETS")) {
                    num = C0RG.A06;
                } else if (upperCase.equals("CANVAS")) {
                    num = C0RG.A07;
                } else if (upperCase.equals("CHAINING")) {
                    num = C0RG.A08;
                } else if (upperCase.equals("CLOUD_REENGAGEMENT_NOTIFICATION")) {
                    num = C0RG.A09;
                } else if (upperCase.equals("CONTEXT_CHOOSE")) {
                    num = C0RG.A0A;
                } else if (upperCase.equals("CONTEXT_CREATE")) {
                    num = C0RG.A0B;
                } else if (upperCase.equals("CONTEXT_UPDATE")) {
                    num = C0RG.A0D;
                } else if (upperCase.equals("COPLAY")) {
                    num = C0RG.A0E;
                } else if (upperCase.equals("CUSTOM_SHARE")) {
                    num = C0RG.A0F;
                } else if (upperCase.equals(AbstractC36434HSp.A00(189))) {
                    num = C0RG.A0G;
                } else if (upperCase.equals(AbstractC36434HSp.A00(188))) {
                    num = C0RG.A0H;
                } else if (upperCase.equals("CUSTOM_INVITE_SHARE")) {
                    num = C0RG.A0I;
                } else if (upperCase.equals("DATA_BUG")) {
                    num = C0RG.A0J;
                } else if (upperCase.equals("EMBEDDED_PLAYER")) {
                    num = C0RG.A0K;
                } else if (upperCase.equals("EMOJI_EASTER_EGG")) {
                    num = C0RG.A0L;
                } else if (upperCase.equals("FB_REDIRECTION_TAB")) {
                    num = C0RG.A0M;
                } else if (upperCase.equals("FB_GG_LINK")) {
                    num = C0RG.A0O;
                } else if (upperCase.equals("GAME_PUSH_NOTIFICATION")) {
                    num = C0RG.A0P;
                } else if (upperCase.equals("GAME_SHARE")) {
                    num = C0RG.A0Q;
                } else if (upperCase.equals("GAME_SWITCH")) {
                    num = C0RG.A0R;
                } else if (upperCase.equals("GAMEHUB")) {
                    num = C0RG.A0S;
                } else if (upperCase.equals("GAMEHUB_BOOKMARKS")) {
                    num = C0RG.A0T;
                } else if (upperCase.equals("GAMES_HUB_SEARCH")) {
                    num = C0RG.A0U;
                } else if (upperCase.equals("GAMES_TAB_NOTIFICATION")) {
                    num = C0RG.A0V;
                } else if (upperCase.equals("GROUP_GAMES_TAB")) {
                    num = C0RG.A0W;
                } else if (upperCase.equals("GROUP_TOURNAMENTS")) {
                    num = C0RG.A0X;
                } else if (upperCase.equals("HOME_SCREEN_SHORTCUT")) {
                    num = C0RG.A0Z;
                } else if (upperCase.equals("INSTANT_TOURNAMENT_STICKER")) {
                    num = C0RG.A0a;
                } else if (upperCase.equals("LEADERBOARDS")) {
                    num = C0RG.A0b;
                } else if (upperCase.equals("LIVE_VIDEO")) {
                    num = C0RG.A0c;
                } else if (upperCase.equals("M_ME_LINK")) {
                    num = C0RG.A0d;
                } else if (upperCase.equals("M_SUGGESTIONS")) {
                    num = C0RG.A0e;
                } else if (upperCase.equals("MESSENGER_BUSINESS_ATTACHMENT")) {
                    num = C0RG.A0f;
                } else if (upperCase.equals("MESSENGER_COMPOSER")) {
                    num = C0RG.A0g;
                } else if (upperCase.equals("MESSENGER_COMPOSER_SMS")) {
                    num = C0RG.A0h;
                } else if (upperCase.equals("MESSENGER_DIODING")) {
                    num = C0RG.A0i;
                } else if (upperCase.equals("MESSENGER_DIODING_TAB")) {
                    num = C0RG.A0k;
                } else if (upperCase.equals("MESSENGER_ONE_LINE_COMPOSER")) {
                    num = C0RG.A0l;
                } else if (upperCase.equals("MESSENGER_SIDEBAR")) {
                    num = C0RG.A0m;
                } else if (upperCase.equals("MINI_CHAINING")) {
                    num = C0RG.A0n;
                } else if (upperCase.equals("NEW_FRIEND_MESSAGE_RECOMMENDATION")) {
                    num = C0RG.A0o;
                } else if (upperCase.equals("NON_MESSENGER_WAP_NOTIFICATION")) {
                    num = C0RG.A0p;
                } else if (upperCase.equals("PAGE_PLAY_GAME_BUTTON")) {
                    num = C0RG.A0q;
                } else if (upperCase.equals("PLAY_FROM_POST_EDGE_STORY")) {
                    num = C0RG.A0r;
                } else if (upperCase.equals("PLAYED_FROM_POST_NOTIFICATION")) {
                    num = C0RG.A0s;
                } else if (upperCase.equals("PRESENCE")) {
                    num = C0RG.A0t;
                } else if (upperCase.equals("QUICK_PROMOTION")) {
                    num = C0RG.A0v;
                } else if (upperCase.equals("RATINGS")) {
                    num = C0RG.A0w;
                } else if (upperCase.equals("REELS_LABEL")) {
                    num = C0RG.A0x;
                } else if (upperCase.equals("REELS_PUNCHLINE")) {
                    num = C0RG.A0y;
                } else if (upperCase.equals("REELS_BOTTOMSHEET")) {
                    num = C0RG.A0z;
                } else if (upperCase.equals("REELS_AGGREGATION_PAGE")) {
                    num = C0RG.A10;
                } else if (upperCase.equals("REELS_AR_GAME_PROFILE_PAGE_META_TEXT")) {
                    num = C0RG.A11;
                } else if (upperCase.equals("REELS_AR_GAME_PROFILE_PAGE_PLAY_BUTTON")) {
                    num = C0RG.A12;
                } else if (upperCase.equals("REELS_AR_GAME_AUGMENT_TRY_IT_BUTTON")) {
                    num = C0RG.A13;
                } else if (upperCase.equals("REAL_TIME_COMMUNICATION")) {
                    num = C0RG.A14;
                } else if (upperCase.equals("RECENTLY_PLAYED")) {
                    num = C0RG.A16;
                } else if (upperCase.equals(AbstractC50862Ofx.A00(170))) {
                    num = C0RG.A17;
                } else if (upperCase.equals("STALE_THREAD_RESURRECTION")) {
                    num = C0RG.A18;
                } else if (upperCase.equals("STICKERS")) {
                    num = C0RG.A19;
                } else if (upperCase.equals("STREAMER_DASHBOARD")) {
                    num = C0RG.A1A;
                } else if (upperCase.equals("AR_GAME_STORY_MIDCARD")) {
                    num = C0RG.A1B;
                } else if (upperCase.equals("TOASTS")) {
                    num = C0RG.A1C;
                } else if (upperCase.equals("TOURNAMENT_MENU_NOTIFICATION")) {
                    num = C0RG.A1D;
                } else if (upperCase.equals("TOURNAMENTS")) {
                    num = C0RG.A1E;
                } else {
                    if (!upperCase.equals("TURN_REMINDER_NOTIFICATION")) {
                        throw AnonymousClass001.A0L(upperCase);
                    }
                    num = C0RG.A1F;
                }
                this.A0M.get();
                Integer num5 = C0RG.A0j;
                Integer num6 = C0RG.A07;
                C18Q.A0W(num5, num6, num);
                stringExtra2 = AbstractC47357Mgm.A00(num, num6);
                z = true;
            }
            if ("ar_game_story_cta".equals(strA0X)) {
                z2 = true;
            }
        }
        String strA0X2 = AbstractC44811L6q.A0X(this, "app_id");
        if (strA0X2 != null && (strA1D = A1D(strA0X2)) != null) {
            stringExtra = strA1D;
        }
        return new QuicksilverIntentExtras(mj1ValueOf, immutableListCopyOf, stringExtra15, stringExtra7, stringExtra8, stringExtra9, stringExtra14, stringExtra3, stringExtra10, stringExtra13, strDecode, stringExtra16, str, stringExtra12, stringExtra, stringExtra6, stringExtra17, stringExtra19, stringExtra11, stringExtra4, stringExtra18, stringExtra2, longExtra, z2, z, false, false, booleanExtra, booleanExtra3, booleanExtra2);
    }

    public static String A1C(QuicksilverActivity quicksilverActivity) {
        return AbstractC22356AkH.A0B(quicksilverActivity) != null ? quicksilverActivity.A1D(AbstractC22356AkH.A0B(quicksilverActivity).getString("app_id", "")) : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.Map] */
    private String A1D(String str) {
        if (str == null) {
            return "";
        }
        HashMap mapA0n = AbstractC44815L6u.A0n(A2g());
        try {
            Object objA0S = C37991kY.A00().A0S(C18N.A0v(C1CO.A08(), 36874038036791578L), Map.class);
            C24750yX.A0K(objA0S, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String?, kotlin.String?>");
            ?? A02 = C07260Aa.A02(objA0S);
            if (A02 != 0) {
                mapA0n = A02;
            }
        } catch (IOException e) {
            AbstractC19000nL.A04("QuicksilverMobileConfig", "Failed to parse crossplay redirection app IDs", e);
        }
        return mapA0n.containsKey(str) ? AnonymousClass001.A0c(str, mapA0n) : str;
    }

    public static void A1E(Intent intent, QuicksilverActivity quicksilverActivity) {
        String strA1D;
        quicksilverActivity.setIntent(intent);
        String stringExtra = quicksilverActivity.getIntent().getStringExtra("app_id");
        if (stringExtra != null) {
            stringExtra = quicksilverActivity.A1D(stringExtra);
        }
        C48215Mw4 c48215Mw4 = quicksilverActivity.A0E.A09;
        if (c48215Mw4 != null && (strA1D = quicksilverActivity.A1D(c48215Mw4.A0f)) != null && strA1D.equals(stringExtra)) {
            Integer num = C0RG.A0C;
            NH0 nh0 = quicksilverActivity.A0E;
            if (!num.equals(nh0.A0E) && nh0.A09.A0u) {
                return;
            }
        }
        try {
            Fragment fragmentA0X = quicksilverActivity.BH4().A0X(R.id._name_removed__res_0x7f0b127a);
            if (fragmentA0X != null) {
                AbstractC22359AkK.A1D(fragmentA0X, quicksilverActivity.BH4());
            }
            Fragment fragmentA0X2 = quicksilverActivity.BH4().A0X(R.id._name_removed__res_0x7f0b0146);
            if (fragmentA0X2 != null) {
                AbstractC22359AkK.A1D(fragmentA0X2, quicksilverActivity.BH4());
            }
            QuicksilverIntentExtras quicksilverIntentExtrasA1B = quicksilverActivity.A1B();
            LT8 lt8 = new LT8();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("param_intent_extras", quicksilverIntentExtrasA1B);
            lt8.setArguments(bundleA0G);
            quicksilverActivity.A0C = lt8;
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(quicksilverActivity);
            c0a7A0F.A0O(quicksilverActivity.A0C, R.id._name_removed__res_0x7f0b127a);
            c0a7A0F.A06();
            quicksilverActivity.BH4().A0s();
        } catch (IllegalArgumentException | IllegalStateException e) {
            C18960nH.A0J("instant_games", "exception while restarting quicksilver fragment", e);
            quicksilverActivity.finish();
        }
        quicksilverActivity.getIntent();
        ((C48288Myf) quicksilverActivity.A0S.get()).A00(stringExtra);
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0327  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A1F(Bundle bundle, QuicksilverActivity quicksilverActivity) throws UnsupportedEncodingException {
        View viewFindViewById;
        Uri uriBuild;
        String strA00;
        Map mapA0z;
        LinkedHashMap linkedHashMapA10;
        quicksilverActivity.A0J = false;
        C48288Myf c48288Myf = (C48288Myf) quicksilverActivity.A0S.get();
        String stringExtra = quicksilverActivity.getIntent().getStringExtra("app_id");
        if (stringExtra != null) {
            stringExtra = quicksilverActivity.A1D(stringExtra);
        }
        c48288Myf.A00(stringExtra);
        if (AbstractC22358AkJ.A04(quicksilverActivity) == 1) {
            quicksilverActivity.A00 = 1;
        } else {
            quicksilverActivity.A00 = 11;
        }
        int intExtra = quicksilverActivity.getIntent().getIntExtra("extra_game_orientation", quicksilverActivity.A00);
        quicksilverActivity.A00 = intExtra;
        quicksilverActivity.setRequestedOrientation(intExtra);
        quicksilverActivity.getWindow().getDecorView().setSystemUiVisibility(5894);
        quicksilverActivity.getWindow().addFlags(128);
        int i = quicksilverActivity.A00;
        int i2 = C01932._name_removed__res_0x7f1e069d;
        if (i == 11) {
            i2 = C01932._name_removed__res_0x7f1e069e;
        }
        quicksilverActivity.setContentView(i2);
        String strA1C = A1C(quicksilverActivity);
        boolean zA1R = A1R(quicksilverActivity);
        ((MX1) quicksilverActivity.A0Q.get()).A00();
        QuicksilverIntentExtras quicksilverIntentExtrasA1B = quicksilverActivity.A1B();
        C0M4 c0m4 = quicksilverActivity.A0b;
        ((C49151Nhb) c0m4.get()).A04 = quicksilverIntentExtrasA1B.A0B;
        ((C49151Nhb) c0m4.get()).A06 = quicksilverIntentExtrasA1B.A0F;
        ((C49151Nhb) c0m4.get()).A07 = quicksilverIntentExtrasA1B.A0M;
        ((C49151Nhb) c0m4.get()).A02 = Boolean.valueOf(zA1R);
        C49151Nhb c49151Nhb = (C49151Nhb) c0m4.get();
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 0);
        c49151Nhb.A03 = num;
        ((C49151Nhb) c0m4.get()).A00 = 0;
        C24750yX.A0G(quicksilverActivity.A0e, 1);
        Object objA11 = AbstractC93734aB.A11();
        C02P c02p = C02P.A0Q;
        if (objA11 != c02p || !((C45611zV) AbstractC272018e.A05(98361)).A0H()) {
            if (quicksilverActivity.A3H(strA1C, zA1R)) {
                quicksilverActivity.A3F();
                return;
            }
            C0M4 c0m42 = quicksilverActivity.A0c;
            ((C48412N3v) c0m42.get()).A0H = false;
            quicksilverActivity.A0V = false;
            ((C48412N3v) c0m42.get()).A06();
            if (bundle == null) {
                if (C0A8.A01(quicksilverActivity.BH4())) {
                    try {
                        LT8 lt8 = new LT8();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("param_intent_extras", quicksilverIntentExtrasA1B);
                        lt8.setArguments(bundleA0G);
                        quicksilverActivity.A0C = lt8;
                        C0A7 c0a7A0F = AbstractC22357AkI.A0F(quicksilverActivity);
                        c0a7A0F.A0O(quicksilverActivity.A0C, R.id._name_removed__res_0x7f0b127a);
                        c0a7A0F.A06();
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        C18960nH.A0J("instant_games", "exception while setting up quicksilver activity", e);
                    }
                }
            }
            quicksilverActivity.A09 = AbstractC22352AkD.A0L(quicksilverActivity);
            quicksilverActivity.A0G = C43961wV.A00((ViewStub) quicksilverActivity.A2e(R.id._name_removed__res_0x7f0b0f48));
            if (!quicksilverActivity.A3G()) {
                A1G(quicksilverActivity);
            }
            if (quicksilverActivity.A0R.get() == c02p) {
                C0Ll c0Ll = C0Ll.A05;
                synchronized (c0Ll) {
                    c0Ll.A02 = c0Ll.A04.now();
                }
            }
            if (quicksilverActivity.A3G() && (viewFindViewById = quicksilverActivity.findViewById(R.id._name_removed__res_0x7f0b0147)) != null) {
                viewFindViewById.setVisibility(0);
            }
            quicksilverActivity.A0U = true;
            return;
        }
        String str = quicksilverIntentExtrasA1B.A0M;
        String str2 = quicksilverIntentExtrasA1B.A0F;
        boolean z = false;
        if (str2 != null) {
            C4A5 c4a5A0M = AbstractC44815L6u.A0M();
            C1DO c1do = C1DO.A0A;
            List listA0w = C18O.A0w(AbstractC44814L6t.A0n(c1do, c4a5A0M, 72904673258504583L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            if (str != null && ((AbstractC18130li.A0V(AbstractC44814L6t.A0n(c1do, AbstractC44815L6u.A0M(), 72904673258897800L), str, false) || AbstractC18130li.A0V(AbstractC44814L6t.A0n(c1do, AbstractC44815L6u.A0M(), 72904673258963337L), str, false) || AbstractC18130li.A0V(AbstractC44814L6t.A0n(c1do, AbstractC44815L6u.A0M(), 72904673259028874L), str, false)) && listA0w != null && listA0w.contains(str2) && C18N.A1X(AbstractC44815L6u.A0M(), 72341723305025073L))) {
                z = true;
            }
        }
        C1BN.A0G(AbstractC272018e.A05(65552));
        if (C18N.A1X(C1CO.A08(), 36311075155675812L) || z) {
            String strA0k = C18O.A0k(ECJ.A0S(), 36874025109160214L);
            String strA0k2 = C18O.A0k(ECJ.A0S(), 36874025109029141L);
            if (A1V(str, strA0k) || A1V(str, strA0k2) || z) {
                Uri.Builder builder = new Uri.Builder();
                builder.scheme("fb");
                builder.authority(AnonymousClass000.A00(47));
                builder.appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, str);
                builder.appendQueryParameter("appid", str2);
                builder.appendQueryParameter("payload", quicksilverIntentExtrasA1B.A0B);
                MJ1 mj1 = quicksilverIntentExtrasA1B.A01;
                if (mj1 != null) {
                    builder.appendQueryParameter("context_type", String.valueOf(mj1));
                }
                builder.appendQueryParameter("context_id", quicksilverIntentExtrasA1B.A08);
                String str3 = quicksilverIntentExtrasA1B.A0L;
                if (str3 != null) {
                    builder.appendQueryParameter("play_style", str3);
                }
                C271918d c271918dA00 = C271918d.A00(148112);
                if (str2 != null) {
                    C4A5 c4a5A0M2 = AbstractC44815L6u.A0M();
                    C1DO c1do2 = C1DO.A0A;
                    if (C18N.A1V(c1do2, c4a5A0M2, 72341723305418293L)) {
                        c271918dA00.get();
                        String strA03 = C24750yX.A03(builder.build());
                        if (str == null) {
                            strA00 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            mapA0z = AbstractC165637oT.A0z(AbstractC165597oP.A00(106), C24750yX.A04(strA00), C18N.A17("game_id", str2), C18N.A17("game_url", strA03));
                            linkedHashMapA10 = C18N.A10();
                            if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) >= 0) {
                                throw AnonymousClass001.A0P("Missing required params");
                            }
                            LinkedHashMap linkedHashMapA102 = C18N.A10();
                            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC48941Ndl.A00);
                            }
                            new C48944Ndo(true, "com.bloks.www.bloks.instant_games.account_linking_upsell.screen_query", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(quicksilverActivity, new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(quicksilverActivity, null, false));
                        } else {
                            if (AbstractC18130li.A0V(AbstractC44814L6t.A0n(c1do2, AbstractC44815L6u.A0M(), 72904673258897800L), str, false)) {
                                strA00 = "MESSENGER_A2U";
                            } else if (AbstractC18130li.A0V(AbstractC44814L6t.A0n(c1do2, AbstractC44815L6u.A0M(), 72904673258963337L), str, false)) {
                                strA00 = AbstractC22351AkC.A00(340);
                            } else if (AbstractC18130li.A0V(AbstractC44814L6t.A0n(c1do2, AbstractC44815L6u.A0M(), 72904673259028874L), str, false)) {
                                strA00 = "MESSENGER_DXMA";
                            }
                            mapA0z = AbstractC165637oT.A0z(AbstractC165597oP.A00(106), C24750yX.A04(strA00), C18N.A17("game_id", str2), C18N.A17("game_url", strA03));
                            linkedHashMapA10 = C18N.A10();
                            if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) >= 0) {
                            }
                        }
                    } else {
                        if (z) {
                            AbstractC272018e.A05(148113);
                            String strA032 = C24750yX.A03(builder.build());
                            Uri.Builder builder2 = new Uri.Builder();
                            builder2.scheme("fb");
                            builder2.authority("hzw_launcher");
                            builder2.appendPath("");
                            builder2.appendQueryParameter("referrer", XplatRemoteAsset.UNKNOWN);
                            builder2.appendQueryParameter(AbstractC22351AkC.A00(757), "CUSTOM");
                            builder2.appendQueryParameter(AbstractC22351AkC.A00(513), strA032);
                            uriBuild = ECG.A06(builder2);
                        } else {
                            uriBuild = builder.build();
                        }
                        AbstractC10200Or.A08(quicksilverActivity, new Intent("android.intent.action.VIEW", uriBuild));
                    }
                }
            }
        }
        quicksilverActivity.finish();
    }

    public static void A1G(QuicksilverActivity quicksilverActivity) {
        quicksilverActivity.A0G.A01();
        LithoView lithoView = (LithoView) quicksilverActivity.A0G.A01();
        quicksilverActivity.A2g();
        boolean zA1P = AnonymousClass001.A1P(quicksilverActivity.A00, 11);
        boolean zA1T = A1T(quicksilverActivity);
        boolean zEquals = C0RG.A01.equals(quicksilverActivity.A0E.A0E);
        EB9 eb9 = quicksilverActivity.A0Y;
        C25212BsP c25212BsP = new C25212BsP();
        c25212BsP.A02 = zA1P;
        c25212BsP.A01 = zEquals;
        c25212BsP.A03 = zA1T;
        c25212BsP.A00 = eb9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c25212BsP);
    }

    public static void A1H(QuicksilverActivity quicksilverActivity) {
        if (!quicksilverActivity.A3G()) {
            super.onBackPressed();
            return;
        }
        if (((C41717JmN) quicksilverActivity.A0N.get()).A00() == null) {
            C41717JmN c41717JmN = (C41717JmN) quicksilverActivity.A0N.get();
            if (c41717JmN.A01 == null) {
                c41717JmN.A01 = C18O.A0e();
            }
        }
        ((C41717JmN) quicksilverActivity.A0N.get()).A01(AbstractC22351AkC.A00(175), "os_back_button");
        A1J(quicksilverActivity);
        A1N(quicksilverActivity, C18N.A0g());
    }

    public static void A1I(QuicksilverActivity quicksilverActivity) {
        if (AbstractC48587NBc.A00()) {
            Intent intentA0E = C18N.A0E(quicksilverActivity, FBGamingDMAOptoutSheetActivity.class);
            intentA0E.putExtras(quicksilverActivity.getIntent());
            intentA0E.setFlags(1342242816);
            AbstractC10200Or.A09(quicksilverActivity, intentA0E);
        }
        quicksilverActivity.finish();
    }

    public static void A1J(QuicksilverActivity quicksilverActivity) {
        if (quicksilverActivity.A3G()) {
            LT8 lt8 = quicksilverActivity.A0C;
            if (lt8 != null) {
                lt8.A1Z(MI0.A03);
            }
            AbstractC44810L6p.A0Q(quicksilverActivity.A07).A0G = true;
            C0M4 c0m4 = quicksilverActivity.A07;
            String string = c0m4 != null ? Long.toString(AbstractC44810L6p.A0Q(c0m4).A06()) : null;
            EB9 eb9 = quicksilverActivity.A0Y;
            quicksilverActivity.A3H(A1C(quicksilverActivity), A1R(quicksilverActivity));
            C24750yX.A0G(eb9, 0);
            C37780HxL c37780HxL = new C37780HxL();
            c37780HxL.A04 = eb9;
            String str = c37780HxL.A05;
            if (str == null || str.length() == 0) {
                c37780HxL.A05 = string;
            }
            c37780HxL.A06 = false;
            quicksilverActivity.A0F = c37780HxL;
            C0X0 c0x0BH4 = quicksilverActivity.BH4();
            quicksilverActivity.A0L = false;
            try {
                C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
                c0a7A0F.A0O(quicksilverActivity.A0F, R.id._name_removed__res_0x7f0b0146);
                c0a7A0F.A06();
            } catch (IllegalStateException e) {
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) quicksilverActivity.A0T.get()).ACl("instant_game_arcade_open_failure", 817893797);
                interfaceC09250JqACl.A8c("product", "instant_games");
                interfaceC09250JqACl.CxF(e);
                interfaceC09250JqACl.report();
                quicksilverActivity.finish();
            }
        }
    }

    public static void A1K(QuicksilverActivity quicksilverActivity) {
        quicksilverActivity.A3G();
        super.onBackPressed();
    }

    public static void A1L(QuicksilverActivity quicksilverActivity) {
        quicksilverActivity.A3G();
        super.onBackPressed();
    }

    public static void A1M(QuicksilverActivity quicksilverActivity) {
        C0X0 c0x0BH4 = quicksilverActivity.BH4();
        if (quicksilverActivity.A0F != null) {
            try {
                C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
                c0a7A0F.A0L(quicksilverActivity.A0F);
                c0a7A0F.A06();
            } catch (IllegalStateException e) {
                C18N.A0I(quicksilverActivity.A0X).softReport(AbstractC22351AkC.A00(25), "Arcade Fragment is in a bad state", e);
                C0M4 c0m4 = quicksilverActivity.A07;
                if (c0m4 != null) {
                    AbstractC44810L6p.A0Q(c0m4).A0L("quicksilver_view_error", "Arcade Fragment is in a bad state", e);
                }
                quicksilverActivity.finish();
            }
        }
        LT8 lt8 = quicksilverActivity.A0C;
        if (lt8 != null) {
            lt8.A1a(MI0.A03);
        }
        AbstractC44810L6p.A0Q(quicksilverActivity.A07).A0G = false;
    }

    public static void A1N(QuicksilverActivity quicksilverActivity, Boolean bool) {
        if (!quicksilverActivity.A3G() || quicksilverActivity.A0A == null || quicksilverActivity.A09 == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        quicksilverActivity.A0L = zBooleanValue;
        C41717JmN c41717JmN = (C41717JmN) quicksilverActivity.A0N.get();
        if (c41717JmN.A01 == null) {
            c41717JmN.A01 = C18O.A0e();
        }
        c41717JmN.A01("start_arcade_session", "game_launched");
        FbUserSession fbUserSessionA03 = ((C19p) C272118f.A01(66011)).A03(quicksilverActivity);
        NH0 nh0 = quicksilverActivity.A0E;
        if (nh0 != null) {
            if ((C0RG.A00.equals(nh0.A0E) && C18N.A1X(AbstractC44815L6u.A0M(), 72343166414104201L)) || C18N.A1X(AbstractC44815L6u.A0M(), 72343166414169738L)) {
                quicksilverActivity.A0A.A10(quicksilverActivity.A0D.A02(fbUserSessionA03, null, null, quicksilverActivity.A09, quicksilverActivity.A0Y, 0, AnonymousClass001.A1P(quicksilverActivity.A00, 11), A1S(quicksilverActivity), zBooleanValue, false, false, true, true));
                return;
            }
        }
        A1O(quicksilverActivity, bool, null);
        LithoView lithoView = quicksilverActivity.A0A;
        C27831D8n c27831D8n = quicksilverActivity.A0D;
        C41681s6 c41681s6 = quicksilverActivity.A09;
        boolean zA1P = AnonymousClass001.A1P(quicksilverActivity.A00, 11);
        boolean zA1S = A1S(quicksilverActivity);
        lithoView.A10(c27831D8n.A02(fbUserSessionA03, null, A1A(quicksilverActivity), c41681s6, quicksilverActivity.A0Y, 0, zA1P, zA1S, zBooleanValue, A1T(quicksilverActivity), C0RG.A01.equals(quicksilverActivity.A0E.A0E), true, false));
        if (A1U(quicksilverActivity)) {
            try {
                ((C41724JmU) quicksilverActivity.A05.get()).A0E = new C40778JRx(fbUserSessionA03, quicksilverActivity, bool);
                ((C41724JmU) quicksilverActivity.A05.get()).A03(fbUserSessionA03);
            } catch (NoSuchFieldError e) {
                C0M4 c0m4 = quicksilverActivity.A07;
                if (c0m4 != null) {
                    AbstractC44810L6p.A0Q(c0m4).A0L("exception_message", AbstractC10760Rg.A1C("GraphQL JNI field missing: ", e), e);
                }
            }
        }
    }

    public static void A1O(final QuicksilverActivity quicksilverActivity, final Boolean bool, String str) {
        C48215Mw4 c48215Mw4 = quicksilverActivity.A0E.A09;
        LT8 lt8 = quicksilverActivity.A0C;
        if (lt8 != null) {
            C40340JAj c40340JAjA1X = lt8.A1X();
            final FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(quicksilverActivity);
            if (c40340JAjA1X != null) {
                c40340JAjA1X.A02(fbUserSessionA0Z, new InterfaceC44330Kuq() { // from class: X.NzD
                    @Override // p000X.InterfaceC44330Kuq
                    public final void BwW() {
                        QuicksilverActivity quicksilverActivity2 = quicksilverActivity;
                        FbUserSession fbUserSession = fbUserSessionA0Z;
                        Boolean bool2 = bool;
                        LithoView lithoView = quicksilverActivity2.A0A;
                        C27831D8n c27831D8n = quicksilverActivity2.A0D;
                        C41681s6 c41681s6 = quicksilverActivity2.A09;
                        boolean zA1P = AnonymousClass001.A1P(quicksilverActivity2.A00, 11);
                        boolean zA1S = QuicksilverActivity.A1S(quicksilverActivity2);
                        boolean zBooleanValue = bool2.booleanValue();
                        lithoView.A10(c27831D8n.A02(fbUserSession, null, QuicksilverActivity.A1A(quicksilverActivity2), c41681s6, quicksilverActivity2.A0Y, 0, zA1P, zA1S, zBooleanValue, QuicksilverActivity.A1T(quicksilverActivity2), C0RG.A01.equals(quicksilverActivity2.A0E.A0E), false, false));
                    }
                }, quicksilverActivity.A1D(c48215Mw4 == null ? null : c48215Mw4.A0f), quicksilverActivity.A0E.A0G, str);
            }
        }
    }

    public static void A1P(QuicksilverActivity quicksilverActivity, Runnable runnable) {
        Queue queue = quicksilverActivity.A0Z;
        if (!queue.isEmpty()) {
            queue.add(runnable);
        } else {
            queue.add(runnable);
            AbstractC93734aB.A0I(quicksilverActivity.A08).post(runnable);
        }
    }

    private void A1Q(Runnable runnable) {
        if (this.A02 == null) {
            DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(this);
            this.A02 = dialogC37896Hzm;
            dialogC37896Hzm.A04(getResources().getString(2132023201));
        }
        this.A02.show();
        FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(this);
        C46797MQj c46797MQj = this.A0B;
        C48318MzC c48318MzC = new C48318MzC(this, runnable);
        C24750yX.A0G(fbUserSessionA0Z, 1);
        if (((C1YA) C272118f.A01(67656)).A00()) {
            A1I(c48318MzC.A00);
            return;
        }
        MXX mxx = c46797MQj.A01;
        mxx.A03 = c48318MzC;
        C273418w.A0J(mxx.A02, LFk.A00(mxx, 10), AbstractC93744aC.A0T(fbUserSessionA0Z, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45589LgU.class, null, "FBGamingDMAInfo", null, "fbandroid", null, 1023670313, 0, 4053499868L, 4053499868L, false, true))));
    }

    public static boolean A1R(QuicksilverActivity quicksilverActivity) {
        int longExtra = (int) quicksilverActivity.getIntent().getLongExtra("game_type", -1L);
        return longExtra == 1 || longExtra == 2;
    }

    public static boolean A1S(QuicksilverActivity quicksilverActivity) {
        C48215Mw4 c48215Mw4;
        NH0 nh0 = quicksilverActivity.A0E;
        return (nh0 == null || (c48215Mw4 = nh0.A09) == null || c48215Mw4.A09 != EnumC25981CMb.LANDSCAPE) ? false : true;
    }

    public static boolean A1T(QuicksilverActivity quicksilverActivity) {
        C48215Mw4 c48215Mw4;
        ImmutableList immutableList;
        if (quicksilverActivity.A0I) {
            return true;
        }
        NH0 nh0 = quicksilverActivity.A0E;
        if (nh0 == null || (c48215Mw4 = nh0.A09) == null || (immutableList = c48215Mw4.A0J) == null) {
            return false;
        }
        EnumC46629MIl enumC46629MIl = EnumC46629MIl.TAKE_SCREENSHOT;
        CloudGamingSupportedFeature cloudGamingSupportedFeature = new CloudGamingSupportedFeature();
        cloudGamingSupportedFeature.A00 = enumC46629MIl;
        return immutableList.contains(cloudGamingSupportedFeature);
    }

    public static boolean A1U(QuicksilverActivity quicksilverActivity) {
        NH0 nh0;
        if (!C18N.A1X(AbstractC44815L6u.A0M(), 72343166413842054L) && (nh0 = quicksilverActivity.A0E) != null) {
            if (C0RG.A01.equals(nh0.A0E) || !C18N.A1X(AbstractC44815L6u.A0M(), 72343166413776517L)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A1V(String str, String str2) {
        List listA0t;
        if (str != null && str.length() != 0 && str2.length() != 0) {
            Locale locale = Locale.ROOT;
            String strA1B = AbstractC93734aB.A1B(locale, str);
            List listA0x = AbstractC93744aC.A0x(AbstractC93734aB.A1B(locale, str2), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            if (listA0x.isEmpty()) {
                listA0t = C17700kr.A00;
                while (i < r6) {
                }
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                for (String str3 : C18N.A1b(listA0t, 0)) {
                    int iA03 = AbstractC44810L6p.A03(str3, 1);
                    int i = 0;
                    boolean z = false;
                    while (i <= iA03) {
                        int i2 = iA03;
                        if (!z) {
                            i2 = i;
                        }
                        boolean zA1K = AbstractC93764aE.A1K(str3, i2);
                        if (z) {
                            if (!zA1K) {
                                break;
                            }
                            iA03--;
                        } else if (zA1K) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    String strA0o = AbstractC93754aD.A0o(iA03, i, str3);
                    if (strA0o != null && strA0o.length() != 0 && AbstractC18130li.A0V(strA1B, strA0o, false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        this.A01 = fragment;
        if (fragment instanceof LT8) {
            this.A0C = (LT8) fragment;
            getIntent();
            FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(this);
            this.A0C.A03 = new C47970MrL(fbUserSessionA0Z, this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        JSONObject jSONObjectA15;
        JSONArray jSONArrayA12;
        ((MX1) this.A0Q.get()).A00();
        MXX mxx = this.A0B.A01;
        mxx.A01 = null;
        mxx.A03 = null;
        MXX mxx2 = this.A03;
        mxx2.A01 = null;
        mxx2.A03 = null;
        C0M4 c0m4 = this.A0O;
        if (c0m4 != null && c0m4.get() != null) {
            this.A0O.get();
        }
        super.A2n();
        this.A02 = null;
        C0M4 c0m42 = this.A05;
        if (c0m42 != null && c0m42.get() != null) {
            C41724JmU c41724JmU = (C41724JmU) this.A05.get();
            c41724JmU.A0I = null;
            c41724JmU.A0E = null;
            c41724JmU.A02();
        }
        C48288Myf c48288Myf = (C48288Myf) this.A0S.get();
        String customData = BreakpadManager.getCustomData("current_instant_game");
        if (customData == null || customData.length() == 0) {
            jSONObjectA15 = AnonymousClass001.A15();
        } else {
            try {
                jSONObjectA15 = C18N.A18(customData);
            } catch (JSONException unused) {
            }
        }
        String customData2 = BreakpadManager.getCustomData("historical_instant_games");
        if (customData2 == null || customData2.length() == 0) {
            jSONArrayA12 = AbstractC44810L6p.A12();
        } else {
            try {
                jSONArrayA12 = new JSONArray(customData2);
            } catch (JSONException unused2) {
            }
        }
        try {
            jSONObjectA15.put("end_time", C273418w.A00(c48288Myf.A00));
            jSONArrayA12.put(jSONObjectA15);
        } catch (JSONException unused3) {
        } catch (Throwable th) {
            BreakpadManager.setCustomData("historical_instant_games", jSONArrayA12.toString(), C18N.A1Z());
            BreakpadManager.removeCustomData("current_instant_game");
            throw th;
        }
        BreakpadManager.setCustomData("historical_instant_games", jSONArrayA12.toString(), new Object[0]);
        BreakpadManager.removeCustomData("current_instant_game");
        this.A0C = null;
        if (this.A0R.get() == C02P.A0Q) {
            C0Ll c0Ll = C0Ll.A05;
            synchronized (c0Ll) {
                if (c0Ll.A02 > 0) {
                    c0Ll.A03.gamesActiveDuration += c0Ll.A04.now() - c0Ll.A02;
                    c0Ll.A02 = 0L;
                }
            }
        }
        this.A0I = false;
        ((C48645NEf) this.A0d.get()).A00("");
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(final Intent intent) {
        super.A30(intent);
        if (!this.A0J || !C18N.A1X(C1CO.A0A(A2g()), 36320429593870666L)) {
            if (!this.A0U) {
                return;
            }
            if (!this.A0V) {
                Runnable runnable = new Runnable() { // from class: X.OC2
                    public static final String __redex_internal_original_name = "QuicksilverActivity$$ExternalSyntheticLambda4";

                    @Override // java.lang.Runnable
                    public final void run() {
                        QuicksilverActivity.A1E(intent, this);
                    }
                };
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 2342163438807236937L)) {
                    A1Q(runnable);
                    return;
                } else {
                    A1E(intent, this);
                    return;
                }
            }
        }
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(final Bundle bundle) throws UnsupportedEncodingException {
        super.A31(bundle);
        boolean booleanExtra = getIntent() != null ? getIntent().getBooleanExtra("skip_consent_check_for_orientation_recreation", false) : false;
        Runnable runnable = new Runnable() { // from class: X.OC1
            public static final String __redex_internal_original_name = "QuicksilverActivity$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() throws UnsupportedEncodingException {
                QuicksilverActivity.A1F(bundle, this);
            }
        };
        A1C(this);
        A1R(this);
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A08(), 2342163438807236937L) || booleanExtra) {
            this.A0H = runnable;
            getIntent().removeExtra("skip_consent_check_for_orientation_recreation");
            A1F(bundle, this);
        } else {
            this.A0J = true;
            getIntent().removeExtra("skip_consent_check_for_orientation_recreation");
            A1Q(runnable);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A06 = ECF.A0U(this, 115100);
        this.A0N = ECF.A0U(this, 115097);
        this.A0D = (C27831D8n) AbstractC272018e.A05(83224);
        this.A0S = C271918d.A00(132783);
        this.A0R = C271818c.A00(131141);
        this.A04 = AbstractC22352AkD.A0J(this, 114841);
        this.A08 = C271918d.A00(16396);
        this.A0P = C271818c.A00(131140);
        this.A0M = ECF.A0U(this, 115101);
        this.A0T = C271918d.A00(66216);
        C27801Bb c27801BbA0U = ECF.A0U(this, 132801);
        this.A07 = ECF.A0U(this, 132782);
        this.A0O = ECF.A0U(this, 132811);
        this.A0Q = ECF.A0U(this, 115643);
        this.A05 = ECF.A0U(this, 115290);
        this.A0E = ((C47838Mp9) c27801BbA0U.get()).A00;
        C48352Mzq c48352Mzq = (C48352Mzq) this.A0a.get();
        A2g();
        AbstractC44811L6q.A0N(new C2pS((C60842pM) c48352Mzq.A01.get(), EnumC60882pR.A04), AnonymousClass000.A00(72)).A06(new C49832O0k(c48352Mzq, 1), C18N.A14(c48352Mzq.A02));
        C49151Nhb c49151Nhb = (C49151Nhb) this.A0b.get();
        if (c49151Nhb.A08) {
            return;
        }
        ((C52W) C273418w.A0D(c49151Nhb.A09)).A05.A03(c49151Nhb);
        c49151Nhb.A08 = true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A39() {
        return false;
    }

    public void A3F() {
        C0M4 c0m4 = this.A0c;
        ((C48412N3v) c0m4.get()).A0H = true;
        ((C48412N3v) c0m4.get()).A02 = AbstractC93734aB.A1C(this);
        this.A0V = true;
        Intent intentA0E = C18N.A0E(this, QuicksilverWebviewService.class);
        intentA0E.putExtra("quicksilver_intent", A1B());
        try {
            AbstractC10200Or.A00(this, intentA0E);
        } catch (Exception e) {
            AbstractC44810L6p.A0Q(this.A07).A0L("webview_service_start_fail", AbstractC22351AkC.A00(428), e);
            finish();
        }
        this.A0U = true;
    }

    public boolean A3G() {
        if (!NPR.A04()) {
            return false;
        }
        C18P.A0v();
        return !C18N.A1X(C1CO.A03(), 72343166413710980L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0088, code lost:
    
        if (p000X.AbstractC18130li.A0V(p000X.AbstractC44814L6t.A0n(p000X.C1DO.A0A, p000X.C1CO.A08(), 36874038036594969L), r8, false) == false) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A3H(String str, boolean z) {
        if (str != null && !z) {
            String stringExtra = getIntent().getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
            Boolean boolValueOf = Boolean.valueOf("fb_reels".equals(stringExtra));
            if (stringExtra != null) {
                String[] strArrSplit = stringExtra.split("%7E");
                if (strArrSplit.length > 1 && "reels".equals(strArrSplit[1])) {
                    boolValueOf = true;
                }
            }
            boolean zEquals = "ar_game_story_cta".equals(stringExtra);
            if (boolValueOf.booleanValue() || zEquals) {
                return true;
            }
            C1BN.A0G(AbstractC272018e.A05(65552));
            boolean zEquals2 = str.equals("");
            if (zEquals2 || !AbstractC18130li.A0V(C18O.A0k(C1CO.A08(), 36874038041575711L), str, false)) {
                this.A0P.get();
                AbstractC44810L6p.A1I(AbstractC272018e.A05(65552));
                if (!zEquals2) {
                }
                this.A0P.get();
                return false;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50475OUm
    public boolean AEY(int i, long j) {
        boolean z;
        int i2;
        int i3 = this.A00;
        if (i3 == i && i3 == getRequestedOrientation()) {
            z = false;
        } else {
            setRequestedOrientation(i);
            getIntent().putExtra("extra_game_orientation", i);
            z = true;
        }
        if (getIntent().getLongExtra("game_type", -1L) == j || !((i2 = (int) j) == 1 || i2 == 2)) {
            if (z) {
            }
            return z;
        }
        getIntent().putExtra("game_type", j);
        z = true;
        Intent intent = getIntent();
        QuicksilverIntentExtras quicksilverIntentExtras = this.A0E.A0A;
        intent.putExtra("cloud_session_id", quicksilverIntentExtras != null ? quicksilverIntentExtras.A06 : null);
        getIntent().putExtra("skip_consent_check_for_orientation_recreation", true);
        NP2 np2A0Q = AbstractC44810L6p.A0Q(this.A07);
        NP2.A02(EnumC46668MKu.A0Z, np2A0Q, AnonymousClass001.A0w());
        synchronized (np2A0Q) {
            np2A0Q.A01 = 0L;
        }
        np2A0Q.A0E.clear();
        recreate();
        return z;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AOM() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AON() {
        return true;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        LifecycleOwner lifecycleOwner = this.A01;
        return lifecycleOwner instanceof InterfaceC83863v3 ? ((InterfaceC83863v3) lifecycleOwner).AYw() : AbstractC93724aA.A00(1223);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (findViewById(R.id._name_removed__res_0x7f0b1279) == null) {
            super.onBackPressed();
            return;
        }
        if (this.A0J) {
            super.onBackPressed();
            return;
        }
        LT8 lt8 = this.A0C;
        if (lt8 != null && lt8.A0V) {
            super.onBackPressed();
        } else {
            if (BH4().A0X(R.id._name_removed__res_0x7f0b0146) == null) {
                A1H(this);
                return;
            }
            ((C41717JmN) this.A0N.get()).A01("resume_game", "os_back_button");
            A1M(this);
            A1N(this, AnonymousClass001.A0K());
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(2057313258);
        super.onPause();
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
        C0DX.A07(-383288469, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        if (Build.VERSION.SDK_INT < 35 || getApplicationInfo().targetSdkVersion < 35 || getWindow() == null) {
            return;
        }
        final int color = getColor(C01872._name_removed__res_0x7f18000c);
        C43411vV.A02(getWindow(), color);
        AbstractC41551rr.A04(this, false, false);
        AbstractC41631rz.A00(getWindow().getDecorView(), new InterfaceC75653dP() { // from class: X.NmO
            @Override // p000X.InterfaceC75653dP
            public final boolean A97(int i, int i2, int i3, int i4) {
                QuicksilverActivity quicksilverActivity = this.A01;
                int i5 = color;
                View viewFindViewById = quicksilverActivity.findViewById(R.id._name_removed__res_0x7f0b1279);
                if (viewFindViewById == null) {
                    return true;
                }
                viewFindViewById.setBackgroundColor(i5);
                View viewA0B = ECF.A0B(quicksilverActivity);
                if (viewA0B != null) {
                    viewA0B.setBackgroundColor(i5);
                }
                if (QuicksilverActivity.A1S(quicksilverActivity)) {
                    viewFindViewById.setPadding(0, 0, i3, 0);
                    return true;
                }
                viewFindViewById.setPadding(0, i2, 0, i4);
                return true;
            }
        });
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        LT8 lt8;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1 || (lt8 = this.A0C) == null) {
            return;
        }
        LT8.A06(lt8);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1212656621);
        super.onResume();
        if (A3G() && A1U(this)) {
            ((C41724JmU) this.A05.get()).A03(AbstractC36438HSt.A0Z(this));
        }
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(this.A0W);
        C0DX.A07(1685317706, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-2136539780);
        super.onStart();
        C0DX.A07(1392394466, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(717874187);
        C0M4 c0m4 = this.A05;
        if (c0m4 != null && c0m4.get() != null) {
            ((C41724JmU) this.A05.get()).A02();
        }
        super.onStop();
        C0DX.A07(2068215956, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        }
    }
}
