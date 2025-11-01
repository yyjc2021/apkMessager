package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.6I3 */
/* loaded from: classes4.dex */
public final class C6I3 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6I3[] A01;
    public static final C6I3 A02;
    public static final C6I3 A03;
    public static final C6I3 A04;
    public static final C6I3 A05;
    public static final C6I3 A06;
    public static final C6I3 A07;
    public static final C6I3 A08;
    public static final C6I3 A09;
    public static final C6I3 A0A;
    public static final C6I3 A0B;
    public static final C6I3 A0C;
    public static final C6I3 A0D;
    public static final C6I3 A0E;
    public static final C6I3 A0F;
    public static final C6I3 A0G;
    public static final C6I3 A0H;
    public static final C6I3 A0I;
    public static final C6I3 A0J;
    public static final C6I3 A0K;
    public static final C6I3 A0L;
    public static final C6I3 A0M;
    public static final C6I3 A0N;
    public static final C6I3 A0O;
    public static final C6I3 A0P;
    public static final C6I3 A0Q;
    public static final C6I3 A0R;
    public static final C6I3 A0S;
    public static final C6I3 A0T;
    public final String value;

    static {
        C6I3 c6i3 = new C6I3(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, XplatRemoteAsset.UNKNOWN);
        A0N = c6i3;
        C6I3 c6i32 = new C6I3("BACKGROUND", 1, "background_player");
        A02 = c6i32;
        C6I3 c6i33 = new C6I3("BACKGROUND_PLAY", 2, "background_play");
        A03 = c6i33;
        C6I3 c6i34 = new C6I3("CANVAS", 3, "canvas");
        A04 = c6i34;
        C6I3 c6i35 = new C6I3("CHANNEL_PLAYER", 4, "channel");
        A06 = c6i35;
        C6I3 c6i36 = new C6I3("CHANNEL_FULLSCREEN_PLAYER", 5, "channel_full_screen");
        A05 = c6i36;
        C6I3 c6i37 = new C6I3("CPC", 6, "cpc");
        A07 = c6i37;
        C6I3 c6i38 = new C6I3("FB_NATIVE_ROOM_COWATCH_PLAYER", 7, "facebook_native_room_cowatch_player");
        A08 = c6i38;
        C6I3 c6i39 = new C6I3("FULL_SCREEN_PLAYER", 8, "full_screen");
        A09 = c6i39;
        C6I3 c6i310 = new C6I3("GAMING_WITH_INJECTED_STORY", 9, "gaming_with_injected_story");
        A0A = c6i310;
        C6I3 c6i311 = new C6I3("GIF_PLAYER", 10, "gif");
        A0B = c6i311;
        C6I3 c6i312 = new C6I3("HUDDLE_BACKGROUND", 11, "huddle_background");
        A0C = c6i312;
        C6I3 c6i313 = new C6I3("HUDDLE_IN_ROOM", 12, "huddle_in_room");
        A0D = c6i313;
        C6I3 c6i314 = new C6I3("HUDDLE_MINI", 13, "huddle_mini");
        A0E = c6i314;
        C6I3 c6i315 = new C6I3("INLINE_PLAYER", 14, "inline");
        A0F = c6i315;
        C6I3 c6i316 = new C6I3("INSTANT_GAME_PLAYER", 15, "instant_game_player");
        A0G = c6i316;
        C6I3 c6i317 = new C6I3("MUSIC_PLAYER", 16, "music_player");
        A0I = c6i317;
        C6I3 c6i318 = new C6I3("MARKETPLACE", 17, "marketplace");
        A0H = c6i318;
        C6I3 c6i319 = new C6I3("OTHERS", 18, "others");
        A0J = c6i319;
        C6I3 c6i320 = new C6I3("SOCIAL_PLAYER", 19, "social_player");
        A0K = c6i320;
        C6I3 c6i321 = new C6I3("TAROT", 20, "tarot");
        A0L = c6i321;
        C6I3 c6i322 = new C6I3("TV_PLAYER", 21, "tv");
        A0M = c6i322;
        C6I3 c6i323 = new C6I3("VIDEO_AUTO_PLAYER", 22, "video_auto_player");
        A0O = c6i323;
        C6I3 c6i324 = new C6I3("VIDEO_HOME_PLAYER", 23, "video_home");
        A0P = c6i324;
        C6I3 c6i325 = new C6I3("WATCH", 24, "watch");
        A0Q = c6i325;
        C6I3 c6i326 = new C6I3("WATCH_AND_BROWSE", 25, "watch_and_browse");
        A0R = c6i326;
        C6I3 c6i327 = new C6I3("WATCH_AND_SCROLL", 26, "watch_scroll");
        A0S = c6i327;
        C6I3 c6i328 = new C6I3("WATCH_AND_SCROLL_APP_BACKGROUND", 27, "watch_scroll_app_background");
        A0T = c6i328;
        C6I3 c6i329 = new C6I3("WATCH_WITH_OVERLAY", 28, "watch_with_overlay");
        C6I3[] c6i3Arr = new C6I3[29];
        System.arraycopy(new C6I3[]{c6i3, c6i32, c6i33, c6i34, c6i35, c6i36, c6i37, c6i38, c6i39, c6i310, c6i311, c6i312, c6i313, c6i314, c6i315, c6i316, c6i317, c6i318, c6i319, c6i320, c6i321, c6i322, c6i323, c6i324, c6i325, c6i326, c6i327}, 0, c6i3Arr, 0, 27);
        System.arraycopy(new C6I3[]{c6i328, c6i329}, 0, c6i3Arr, 27, 2);
        A01 = c6i3Arr;
        A00 = AbstractC269016z.A00(c6i3Arr);
    }

    public C6I3(String str, int i, String str2) {
        super(str, i);
        this.value = str2;
    }

    public static C6I3 valueOf(String str) {
        return (C6I3) Enum.valueOf(C6I3.class, str);
    }

    public static C6I3[] values() {
        return (C6I3[]) A01.clone();
    }
}
