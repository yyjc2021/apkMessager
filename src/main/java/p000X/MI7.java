package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MI7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI7[] A01;
    public static final MI7 A02;
    public static final MI7 A03;
    public static final MI7 A04;
    public static final MI7 A05;
    public static final MI7 A06;
    public static final MI7 A07;
    public static final MI7 A08;
    public static final MI7 A09;
    public static final MI7 A0A;
    public static final MI7 A0B;
    public static final MI7 A0C;
    public static final MI7 A0D;
    public static final MI7 A0E;
    public static final MI7 A0F;
    public static final MI7 A0G;
    public static final MI7 A0H;
    public final int code;
    public final String logTag;

    static {
        MI7 mi7 = new MI7(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, -1, "unknown_request");
        A0H = mi7;
        MI7 mi72 = new MI7("FB4A_GAME_SHARE", 1, 8883, "fb_game_share");
        A05 = mi72;
        MI7 mi73 = new MI7("FB4A_SCORE_SHARE", 2, 8884, "fb_score_share");
        A07 = mi73;
        MI7 mi74 = new MI7("MESSENGER_GAME_SHARE", 3, 8885, "messenger_game_share");
        A0C = mi74;
        MI7 mi75 = new MI7("CHALLENGE_CREATION_REQUEST", 4, 8887, "messenger_challenge_creation");
        A03 = mi75;
        MI7 mi76 = new MI7("MESSENGER_ASYNC_SHARE", 5, 8888, "messenger_async_share");
        A0B = mi76;
        MI7 mi77 = new MI7("FB4A_ASYNC_SHARE", 6, 8889, "fb_async_share");
        A04 = mi77;
        MI7 mi78 = new MI7("FB4A_INSPIRATION_SCORE_SHARE", 7, 8890, "fb_inspiration_score_share");
        A06 = mi78;
        MI7 mi79 = new MI7("MESSENGER_MONTAGE_SCORE_SHARE", 8, 8891, "messenger_montage_score_share");
        A0D = mi79;
        MI7 mi710 = new MI7("FB4A_SCREENSHOT_SHARE", 9, 8892, "fb_screenshot_share");
        A08 = mi710;
        MI7 mi711 = new MI7("MESSENGER_SCREENSHOT_SHARE", 10, 8893, "messenger_screenshot_share");
        A0E = mi711;
        MI7 mi712 = new MI7("LIVE_STREAMING_PERMISSIONS", 11, 8894, "live_streaming_permissions");
        A0A = mi712;
        MI7 mi713 = new MI7("PURCHASE_REQUEST_CODE", 12, 8895, "iap_purchase_request");
        A0G = mi713;
        MI7 mi714 = new MI7("GROUP_CREATION_REQUEST", 13, 9995, "messenger_group_creation");
        A09 = mi714;
        MI7 mi715 = new MI7("OVERLAY_PERMISSION_REQUEST", 14, 8896, "overlay_permission");
        A0F = mi715;
        MI7 mi716 = new MI7("AR_GAMES_SHARE", 15, 8897, "fb_ar_game_share");
        A02 = mi716;
        MI7[] mi7Arr = {mi7, mi72, mi73, mi74, mi75, mi76, mi77, mi78, mi79, mi710, mi711, mi712, mi713, mi714, mi715, mi716};
        A01 = mi7Arr;
        A00 = AbstractC269016z.A00(mi7Arr);
    }

    public MI7(String str, int i, int i2, String str2) {
        this.code = i2;
        this.logTag = str2;
    }

    public static MI7 valueOf(String str) {
        return (MI7) Enum.valueOf(MI7.class, str);
    }

    public static MI7[] values() {
        return (MI7[]) A01.clone();
    }
}
