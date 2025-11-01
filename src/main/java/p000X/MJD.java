package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MJD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MJD[] A01;
    public static final MJD A02;
    public static final MJD A03;
    public static final MJD A04;
    public static final MJD A05;
    public static final MJD A06;
    public static final MJD A07;
    public static final MJD A08;
    public static final MJD A09;
    public static final MJD A0A;
    public static final MJD A0B;
    public static final MJD A0C;
    public static final MJD A0D;
    public static final MJD A0E;
    public static final MJD A0F;
    public static final MJD A0G;
    public static final MJD A0H;
    public static final MJD A0I;
    public static final MJD A0J;
    public static final MJD A0K;
    public static final MJD A0L;
    public static final MJD A0M;
    public static final MJD A0N;
    public static final MJD A0O;
    public static final MJD A0P;
    public static final MJD A0Q;
    public static final MJD A0R;
    public static final MJD A0S;
    public static final MJD A0T;
    public final String stringValue;

    static {
        MJD mjd = new MJD("GAME_START", 0, "gamestart");
        A03 = mjd;
        MJD mjd2 = new MJD("REJECT_PROMISE", 1, "rejectpromise");
        A0I = mjd2;
        MJD mjd3 = new MJD("RESOLVE_PROMISE", 2, "resolvepromise");
        A0L = mjd3;
        MJD mjd4 = new MJD("RESTART", 3, "restart");
        A0M = mjd4;
        MJD mjd5 = new MJD("STOP_WEBVIEW_ACTIVITY", 4, "stopwebviewactivity");
        A0R = mjd5;
        MJD mjd6 = new MJD("UPDATE_NAVBAR", 5, "updatenavbar");
        A0S = mjd6;
        MJD mjd7 = new MJD("PAUSE", 6, "pause");
        A0C = mjd7;
        MJD mjd8 = new MJD("REQUEST_SCREENSHOT", 7, "requestscreenshot");
        A0K = mjd8;
        MJD mjd9 = new MJD("LEGACY_CONTEXT_SWITCH", 8, "context_switch_legacy");
        A07 = mjd9;
        MJD mjd10 = new MJD("IAP_INITIALIZED", 9, "paymentsinitialized");
        A05 = mjd10;
        MJD mjd11 = new MJD("GAME_INFO_FETCHED", 10, "game_info_fetched");
        A02 = mjd11;
        MJD mjd12 = new MJD("RELOAD_WEBVIEW", 11, "reload_webview");
        A0J = mjd12;
        MJD mjd13 = new MJD("VIDEO_INSTANCE_TIMESTAMP_UPDATE", 12, "videoplayerinstancetimestampupdate");
        A0T = mjd13;
        MJD mjd14 = new MJD("SHOW_BANNER_AD", 13, "showwbannerad");
        A0O = mjd14;
        MJD mjd15 = new MJD("HIDE_BANNER_AD", 14, "hidebannerad");
        A04 = mjd15;
        MJD mjd16 = new MJD("INVOKE_FBG_COMPONENT_CALLBACK", 15, "invokefbgcomponentcallback");
        A06 = mjd16;
        MJD mjd17 = new MJD("PLUGIN_GAME_BOTTOM_SHEET_ON_DISMISSED", 16, "plugingamebottomsheetondismissed");
        A0D = mjd17;
        MJD mjd18 = new MJD("PLUGIN_GAME_BOTTOM_SHEET_ON_MESSAGE_RECEIVED", 17, "plugingamebottomsheetonmessagereceived");
        A0E = mjd18;
        MJD mjd19 = new MJD("PLUGIN_VIEWPORT_CHANGED", 18, "pluginviewportchangedevent");
        A0F = mjd19;
        MJD mjd20 = new MJD("RECEIVE_MESSAGE", 19, "receivemessage");
        A0H = mjd20;
        MJD mjd21 = new MJD("SEND_MESSAGE", 20, "sendmessage");
        A0N = mjd21;
        MJD mjd22 = new MJD("SHOW_NEW_GAME_TOAST", 21, "shownewgametoast");
        A0Q = mjd22;
        MJD mjd23 = new MJD("LOG_NEW_GAME_TOAST_IMPRESSION", 22, "lognewgametoastimpression");
        A0A = mjd23;
        MJD mjd24 = new MJD("LOG_NEW_GAME_TOAST_AUTO_DISMISS", 23, "lognewgametoastautodismiss");
        A08 = mjd24;
        MJD mjd25 = new MJD("LOG_NEW_GAME_TOAST_CLICK", 24, "lognewgametoastclick");
        A09 = mjd25;
        MJD mjd26 = new MJD("QUIT", 25, "quit");
        A0G = mjd26;
        MJD mjd27 = new MJD("ON_GENERIC_EVENT", 26, "ongenericevent");
        A0B = mjd27;
        MJD mjd28 = new MJD("SHOW_GENERIC_ACTION_TOAST", 27, "showgenericactiontoast");
        A0P = mjd28;
        MJD mjd29 = new MJD("FLUSH_ARCADE", 28, "flusharcade");
        MJD[] mjdArr = new MJD[29];
        System.arraycopy(new MJD[]{mjd, mjd2, mjd3, mjd4, mjd5, mjd6, mjd7, mjd8, mjd9, mjd10, mjd11, mjd12, mjd13, mjd14, mjd15, mjd16, mjd17, mjd18, mjd19, mjd20, mjd21, mjd22, mjd23, mjd24, mjd25, mjd26, mjd27}, 0, mjdArr, 0, 27);
        System.arraycopy(new MJD[]{mjd28, mjd29}, 0, mjdArr, 27, 2);
        A01 = mjdArr;
        A00 = AbstractC269016z.A00(mjdArr);
    }

    public MJD(String str, int i, String str2) {
        this.stringValue = str2;
    }

    public static MJD valueOf(String str) {
        return (MJD) Enum.valueOf(MJD.class, str);
    }

    public static MJD[] values() {
        return (MJD[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.stringValue;
    }
}
