package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pfm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pfm[] A01;
    public static final Pfm A02;
    public static final Pfm A03;
    public static final Pfm A04;
    public static final Pfm A05;
    public static final Pfm A06;
    public static final Pfm A07;
    public static final Pfm A08;
    public static final Pfm A09;

    @Deprecated(message = "Legacy sharesheet should not be used any more")
    public static final Pfm A0A;
    public static final Pfm A0B;
    public static final Pfm A0C;
    public final String actionName;

    static {
        Pfm pfm = new Pfm("PUBLISH", 0, "publish");
        A09 = pfm;
        Pfm pfm2 = new Pfm("PUBLISH_LEGACY_SHARESHEET_ONLY_DO_NOT_USE", 1, "publish");
        A0A = pfm2;
        Pfm pfm3 = new Pfm("LAUNCH_COMPOSER", 2, "launch_composer");
        A05 = pfm3;
        Pfm pfm4 = new Pfm("POST_TO_STORY_SHORTCUT", 3, "post_to_story_shortcut");
        A08 = pfm4;
        Pfm pfm5 = new Pfm("RETURN_TO_ACTIVITY", 4, "return_to_activity");
        A0B = pfm5;
        Pfm pfm6 = new Pfm("LAUNCH_SHORT_FORM_VIDEO_SHARE_SHEET", 5, "launch_short_form_video_share_sheet");
        A06 = pfm6;
        Pfm pfm7 = new Pfm("LAUNCH_BIZAPP_REELS_SHARE_SHEET", 6, "launch_bizapp_reels_share_sheet");
        A03 = pfm7;
        Pfm pfm8 = new Pfm("LAUNCH_BIZAPP_FEED_COMPOSER", 7, "launch_bizapp_feed_composer");
        A02 = pfm8;
        Pfm pfm9 = new Pfm("LAUNCH_VOD_COMPOSER_SHARE_SHEET", 8, "launch_vod_composer_share_sheet");
        A07 = pfm9;
        Pfm pfm10 = new Pfm("LAUNCH_BIZAPP_STORIES_SHARE_SHEET", 9, "launch_bizapp_stories_share_sheet");
        A04 = pfm10;
        Pfm pfm11 = new Pfm("TRANSCODE_VIDEO_ONLY", 10, "transcode_video_only");
        A0C = pfm11;
        Pfm[] pfmArr = {pfm, pfm2, pfm3, pfm4, pfm5, pfm6, pfm7, pfm8, pfm9, pfm10, pfm11};
        A01 = pfmArr;
        A00 = AbstractC269016z.A00(pfmArr);
    }

    public Pfm(String str, int i, String str2) {
        this.actionName = str2;
    }

    public static Pfm valueOf(String str) {
        return (Pfm) Enum.valueOf(Pfm.class, str);
    }

    public static Pfm[] values() {
        return (Pfm[]) A01.clone();
    }
}
