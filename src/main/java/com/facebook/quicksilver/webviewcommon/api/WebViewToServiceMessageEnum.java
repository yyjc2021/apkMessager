package com.facebook.quicksilver.webviewcommon.api;

import java.util.HashSet;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C0RG;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class WebViewToServiceMessageEnum {
    public static HashSet A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ WebViewToServiceMessageEnum[] A02;
    public static final WebViewToServiceMessageEnum A03;
    public static final WebViewToServiceMessageEnum A04;
    public static final WebViewToServiceMessageEnum A05;
    public static final WebViewToServiceMessageEnum A06;
    public static final WebViewToServiceMessageEnum A07;
    public static final WebViewToServiceMessageEnum A08;
    public static final WebViewToServiceMessageEnum A09;
    public static final WebViewToServiceMessageEnum A0A;
    public static final WebViewToServiceMessageEnum A0B;
    public static final WebViewToServiceMessageEnum A0C;
    public static final WebViewToServiceMessageEnum A0D;
    public static final WebViewToServiceMessageEnum A0E;
    public static final WebViewToServiceMessageEnum A0F;
    public static final WebViewToServiceMessageEnum A0G;
    public static final WebViewToServiceMessageEnum A0H;
    public static final WebViewToServiceMessageEnum A0I;
    public static final WebViewToServiceMessageEnum A0J;
    public static final WebViewToServiceMessageEnum A0K;
    public static final WebViewToServiceMessageEnum A0L;
    public static final WebViewToServiceMessageEnum A0M;
    public static final WebViewToServiceMessageEnum A0N;
    public static final WebViewToServiceMessageEnum A0O;
    public static final WebViewToServiceMessageEnum A0P;
    public static final WebViewToServiceMessageEnum A0Q;
    public static final WebViewToServiceMessageEnum A0R;
    public static final WebViewToServiceMessageEnum A0S;
    public static final WebViewToServiceMessageEnum A0T;
    public static final WebViewToServiceMessageEnum A0U;
    public static final WebViewToServiceMessageEnum A0V;
    public static final WebViewToServiceMessageEnum A0W;
    public static final WebViewToServiceMessageEnum A0X;
    public static final WebViewToServiceMessageEnum A0Y;
    public static final WebViewToServiceMessageEnum A0Z;
    public static final WebViewToServiceMessageEnum A0a;
    public static final WebViewToServiceMessageEnum A0b;
    public static final WebViewToServiceMessageEnum A0c;
    public static final WebViewToServiceMessageEnum A0d;
    public static final WebViewToServiceMessageEnum A0e;
    public static final WebViewToServiceMessageEnum A0f;
    public static final WebViewToServiceMessageEnum A0g;
    public static final WebViewToServiceMessageEnum A0h;
    public static final WebViewToServiceMessageEnum A0i;
    public static final WebViewToServiceMessageEnum A0j;
    public static final WebViewToServiceMessageEnum A0k;
    public static final WebViewToServiceMessageEnum A0l;
    public static final WebViewToServiceMessageEnum A0m;
    public static final WebViewToServiceMessageEnum A0n;
    public static final WebViewToServiceMessageEnum A0o;
    public static final WebViewToServiceMessageEnum A0p;
    public static final WebViewToServiceMessageEnum A0q;
    public static final WebViewToServiceMessageEnum A0r;
    public static final WebViewToServiceMessageEnum A0s;
    public static final WebViewToServiceMessageEnum A0t;
    public static final WebViewToServiceMessageEnum A0u;
    public static final WebViewToServiceMessageEnum A0v;
    public static final WebViewToServiceMessageEnum A0w;
    public static final WebViewToServiceMessageEnum A0x;
    public static final WebViewToServiceMessageEnum A0y;
    public static final WebViewToServiceMessageEnum A0z;
    public static final WebViewToServiceMessageEnum A10;
    public final String stringValue;

    static {
        WebViewToServiceMessageEnum webViewToServiceMessageEnumA0O = AbstractC44813L6s.A0O("INIT_HANDSHAKE", "inithandshake", 0);
        A0T = webViewToServiceMessageEnumA0O;
        WebViewToServiceMessageEnum webViewToServiceMessageEnumA0O2 = AbstractC44813L6s.A0O("LOG_ERROR", "logerror", 1);
        A0X = webViewToServiceMessageEnumA0O2;
        WebViewToServiceMessageEnum webViewToServiceMessageEnumA0O3 = AbstractC44813L6s.A0O("LOG_FUNNEL_EVENT", "log_funnel_event", 2);
        A0Y = webViewToServiceMessageEnumA0O3;
        WebViewToServiceMessageEnum webViewToServiceMessageEnumA0O4 = AbstractC44813L6s.A0O("GAME_EXIT", "game_exit", 3);
        A0I = webViewToServiceMessageEnumA0O4;
        A0E = AbstractC44813L6s.A0O("EXIT_TO_GAMING", "exit_to_gaming", 4);
        A06 = AbstractC44813L6s.A0O("CLOSE_GAME_BUTTON_CLICK", "close_game_button_click", 5);
        A0n = AbstractC44813L6s.A0O("SCREENSHOT_CAPTURE_BUTTON_CLICK", "screenshot_capture_button_click", 6);
        A0y = AbstractC44813L6s.A0O("WEBVIEW_ACTIVITY_VISIBLE", "webview_activity_visible", 7);
        A0x = AbstractC44813L6s.A0O("WEBVIEW_ACTIVITY_HIDDEN", "webview_activity_hidden", 8);
        A0t = AbstractC44813L6s.A0O("SHARE_ICON_CLICK", "share_icon_clicked", 9);
        A0i = AbstractC44813L6s.A0O("ON_USER_INTERACTION", "on_user_interaction", 10);
        A0D = AbstractC44813L6s.A0O("ENTER_PIP_MODE", "enter_pip_mode", 11);
        A0z = AbstractC44813L6s.A0O("WEBVIEW_GAME_PAUSE", "webview_game_pause", 12);
        A10 = AbstractC44813L6s.A0O("WEBVIEW_GAME_RESUME", "webview_game_resume", 13);
        A0S = AbstractC44813L6s.A0O("INITIALIZE_ASYNC", QuicksilverClientControlledMessageEnum.A0E.toString(), 14);
        A0b = AbstractC44813L6s.A0O("ON_BEGIN_LOAD", QuicksilverClientControlledMessageEnum.A0G.toString(), 15);
        A0e = AbstractC44813L6s.A0O("ON_PROGRESS_LOAD", QuicksilverClientControlledMessageEnum.A0K.toString(), 16);
        A0d = AbstractC44813L6s.A0O("ON_GAME_READY", QuicksilverClientControlledMessageEnum.A0J.toString(), 17);
        A0f = AbstractC44813L6s.A0O("ON_SCORE", QuicksilverClientControlledMessageEnum.A0L.toString(), 18);
        A0r = AbstractC44813L6s.A0O("SET_SESSION_DATA", QuicksilverClientControlledMessageEnum.A0R.toString(), 19);
        A0M = AbstractC44813L6s.A0O("GET_INTERSTITIAL_AD_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A03), 20);
        A0P = AbstractC44813L6s.A0O("GET_REWARDED_VIDEO_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A04), 21);
        A0O = AbstractC44813L6s.A0O("GET_REWARDED_INTERSTITIAL_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A05), 22);
        A0U = AbstractC44813L6s.A0O("LOAD_AD_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A06), 23);
        A0u = AbstractC44813L6s.A0O("SHOW_AD_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A07), 24);
        A0V = AbstractC44813L6s.A0O("LOAD_BANNER_AD_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A1O), 25);
        A0R = AbstractC44813L6s.A0O("HIDE_BANNER_AD_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A02), 26);
        A0F = AbstractC44813L6s.A0O("FETCH_CATALOG_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A08), 27);
        A0G = AbstractC44813L6s.A0O("FETCH_PURCHASES_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A09), 28);
        A07 = AbstractC44813L6s.A0O("CONSUME_PURCHASE_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A0B), 29);
        A0k = AbstractC44813L6s.A0O("PURCHASE_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A0A), 30);
        A0q = AbstractC44813L6s.A0O("SET_PLAYER_DATA_ASYNC", QuicksilverClientControlledMessageEnum.A0Q.toString(), 31);
        A0N = AbstractC44813L6s.A0O("GET_PLAYER_DATA_ASYNC", QuicksilverClientControlledMessageEnum.A0C.toString(), 32);
        A0L = AbstractC44813L6s.A0O("GET_CONNECTED_PLAYER_ASYNC", QuicksilverClientControlledMessageEnum.A0B.toString(), 33);
        A0H = AbstractC44813L6s.A0O("FLUSH_PLAYER_DATA_ASYNC", QuicksilverClientControlledMessageEnum.A08.toString(), 34);
        A0o = AbstractC44813L6s.A0O("SEND_PASSTHROUGH_ASYNC", QuicksilverClientControlledMessageEnum.A0O.toString(), 35);
        A04 = AbstractC44813L6s.A0O("CAN_CREATE_SHORTCUT_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A0Y), 36);
        A0C = AbstractC44813L6s.A0O("CREATE_SHORTCUT_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A0j), 37);
        A0h = AbstractC44813L6s.A0O("ON_SWITCH_GAME_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A0C), 38);
        A0Q = AbstractC44813L6s.A0O("GET_SINGLE_PLAYER_INFO_ASYNC", QuicksilverClientControlledMessageEnum.A0D.toString(), 39);
        A0c = AbstractC44813L6s.A0O("ON_END_GAME", QuicksilverClientControlledMessageEnum.A0I.toString(), 40);
        A08 = AbstractC44813L6s.A0O("CONTEXT_CHOOSE_ASYNC", QuicksilverClientControlledMessageEnum.A03.toString(), 41);
        A0B = AbstractC44813L6s.A0O("CONTEXT_SWITCH_ASYNC", QuicksilverClientControlledMessageEnum.A06.toString(), 42);
        A05 = AbstractC44813L6s.A0O("CHANGE_CONTEXT_ASYNC", QuicksilverClientControlledMessageEnum.A02.toString(), 43);
        A09 = AbstractC44813L6s.A0O("CONTEXT_CREATE_ASYNC", QuicksilverClientControlledMessageEnum.A04.toString(), 44);
        A0A = AbstractC44813L6s.A0O("CONTEXT_PLAYERS_FETCH_ASYNC", QuicksilverClientControlledMessageEnum.A05.toString(), 45);
        A0Z = AbstractC44813L6s.A0O("MATCH_PLAYER_ASYNC", QuicksilverClientControlledMessageEnum.A0F.toString(), 46);
        A0s = AbstractC44813L6s.A0O("SHARE_ASYNC", QuicksilverClientControlledMessageEnum.A0S.toString(), 47);
        A0g = AbstractC44813L6s.A0O("ON_SUBSCRIBE_BOT_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A0N), 48);
        A0w = AbstractC44813L6s.A0O("SHOW_GENERIC_DIALOG_ASYNC", QuicksilverClientControlledMessageEnum.A0U.toString(), 49);
        A0v = AbstractC44813L6s.A0O("SHOW_GENERIC_ACTION_ASYNC", QuicksilverClientControlledMessageEnum.A0T.toString(), 50);
        A0W = AbstractC44813L6s.A0O("LOAD_TOURNAMENT_CONTENT", "loadtournamentcontent", 51);
        A0j = AbstractC44813L6s.A0O("PERFORM_HAPTIC_FEEDBACK_ASYNC", QuicksilverClientControlledMessageEnum.A0M.toString(), 52);
        A0a = AbstractC44813L6s.A0O("NAVIGATE_TO_CAMERA_WITH_EFFECT_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A1G), 53);
        A0m = AbstractC44813L6s.A0O("REGISTER_SCREENSHOT_PROVIDER", QuicksilverServerControlledMessageEnum.A00(C0RG.A00), 54);
        A03 = AbstractC44813L6s.A0O("AUTHORIZE_ASYNC", QuicksilverServerControlledMessageEnum.A00(C0RG.A0D), 55);
        A0p = AbstractC44813L6s.A0O("SET_CLIPBOARD_TEXT_ASYNC", QuicksilverClientControlledMessageEnum.A0P.toString(), 56);
        A0K = AbstractC44813L6s.A0O("GET_CLIPBOARD_TEXT_ASYNC", QuicksilverClientControlledMessageEnum.A0A.toString(), 57);
        A0l = AbstractC44813L6s.A0O("QUIT", QuicksilverClientControlledMessageEnum.A0N.toString(), 58);
        WebViewToServiceMessageEnum webViewToServiceMessageEnumA0O5 = AbstractC44813L6s.A0O("GENERIC_ACTION_CTA_CLICK", QuicksilverClientControlledMessageEnum.A09.toString(), 59);
        A0J = webViewToServiceMessageEnumA0O5;
        WebViewToServiceMessageEnum[] webViewToServiceMessageEnumArr = new WebViewToServiceMessageEnum[60];
        System.arraycopy(new WebViewToServiceMessageEnum[]{A0T, A0X, A0Y, A0I, A0E, A06, A0n, A0y, A0x, A0t, A0i, A0D, A0z, A10, A0S, A0b, A0e, A0d, A0f, A0r, A0M, A0P, A0O, A0U, A0u, A0V, A0R}, 0, webViewToServiceMessageEnumArr, 0, 27);
        System.arraycopy(new WebViewToServiceMessageEnum[]{A0F, A0G, A07, A0k, A0q, A0N, A0L, A0H, A0o, A04, A0C, A0h, A0Q, A0c, A08, A0B, A05, A09, A0A, A0Z, A0s, A0g, A0w, A0v, A0W, A0j, A0a}, 0, webViewToServiceMessageEnumArr, 27, 27);
        System.arraycopy(new WebViewToServiceMessageEnum[]{A0m, A03, A0p, A0K, A0l, webViewToServiceMessageEnumA0O5}, 0, webViewToServiceMessageEnumArr, 54, 6);
        A02 = webViewToServiceMessageEnumArr;
        A01 = AbstractC269016z.A00(webViewToServiceMessageEnumArr);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A00 = hashSetA0x;
        hashSetA0x.add(webViewToServiceMessageEnumA0O);
        A00.add(webViewToServiceMessageEnumA0O3);
        A00.add(webViewToServiceMessageEnumA0O2);
        A00.add(webViewToServiceMessageEnumA0O4);
    }

    public WebViewToServiceMessageEnum(String str, int i, String str2) {
        this.stringValue = str2;
    }

    public static WebViewToServiceMessageEnum valueOf(String str) {
        return (WebViewToServiceMessageEnum) Enum.valueOf(WebViewToServiceMessageEnum.class, str);
    }

    public static WebViewToServiceMessageEnum[] values() {
        return (WebViewToServiceMessageEnum[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.stringValue;
    }
}
