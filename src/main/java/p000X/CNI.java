package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CNI implements AnonymousClass088 {
    public static final /* synthetic */ CNI[] A00;
    public static final CNI A01;
    public static final CNI A02;
    public final String mValue;

    static {
        CNI cni = new CNI("CLICK_ABOUT_MOREMENU", 0, "click_about_moremenu");
        CNI cni2 = new CNI("CLICK_BADSUGGESTION_MOREMENU", 1, "click_badsuggestion_moremenu");
        CNI cni3 = new CNI("CLICK_BADSUGGESTION_SUBMIT", 2, "click_badsuggestion_submit");
        CNI cni4 = new CNI("CLICK_DOWNLOADIMAGE_MOREMENU", 3, "click_downloadimage_moremenu");
        CNI cni5 = new CNI("CLICK_FORK_IMMERSIVEVIEWER", 4, "click_fork_immersiveviewer");
        CNI cni6 = new CNI("CLICK_GOODSUGGESTION_MOREMENU", 5, "click_goodsuggestion_moremenu");
        CNI cni7 = new CNI("CLICK_HIDE_MOREMENU", 6, "click_hide_moremenu");
        CNI cni8 = new CNI("CLICK_IMAGINE_WITH_META_AI_ABOUT", 7, "click_imagine_with_meta_ai_about");
        CNI cni9 = new CNI("CLICK_IMAGINED_FOR_YOU_HEADER", 8, "click_imagined_for_you_header");
        CNI cni10 = new CNI("CLICK_MEDIA_CAROUSEL", 9, "click_media_carousel");
        CNI cni11 = new CNI("CLICK_MOREMENU_CAROUSEL", 10, "click_moremenu_carousel");
        CNI cni12 = new CNI("CLICK_MOREMENU_IMMERSIVEVIEWER", 11, "click_moremenu_immersiveviewer");
        CNI cni13 = new CNI("CLICK_REFRESH", 12, "click_refresh");
        CNI cni14 = new CNI("CLICK_SHARE_CAROUSEL", 13, "click_share_carousel");
        CNI cni15 = new CNI("CLICK_SHARE_IMMERSIVEVIEWER", 14, "click_share_immersiveviewer");
        CNI cni16 = new CNI("GENAI_IFY_ABOUT_BOTTOMSHEET_IMPRESSION", 15, "genai_ify_about_bottomsheet_impression");
        CNI cni17 = new CNI("GENAI_IFY_CAROUSEL_DISMISS_CLICK", 16, "genai_ify_carousel_dismiss_click");
        CNI cni18 = new CNI("GENAI_IFY_CAROUSEL_IMPRESSION", 17, "genai_ify_carousel_impression");
        CNI cni19 = new CNI("GENAI_IFY_CAROUSEL_LIKE_CLICK", 18, "genai_ify_carousel_like_click");
        CNI cni20 = new CNI("GENAI_IFY_CAROUSEL_PROFILE_CLICK", 19, "genai_ify_carousel_profile_click");
        CNI cni21 = new CNI("GENAI_IFY_CAROUSEL_SHARE_CLICK", 20, "genai_ify_carousel_share_click");
        CNI cni22 = new CNI("IMPRESSION_BOTTOMSHEET_MOREMENU", 21, "impression_bottomsheet_moremenu");
        CNI cni23 = new CNI("SCROLL_MORE_CAROUSEL", 22, "scroll_more_carousel");
        CNI cni24 = new CNI("SCROLL_MORE_IMMERSIVEVIEWER", 23, "scroll_more_immersiveviewer");
        CNI cni25 = new CNI("SETTING_DISABLE_TOGGLE", 24, "memu_in_feed_setting_disable_toggle");
        A01 = cni25;
        CNI cni26 = new CNI("SETTING_ENABLE_TOGGLE", 25, "memu_in_feed_setting_enable_toggle");
        A02 = cni26;
        CNI cni27 = new CNI("SWIPE_LEFT_MEDIA", 26, "swipe_left_media");
        CNI[] cniArr = new CNI[31];
        System.arraycopy(new CNI[]{new CNI("SWIPE_RIGHT_MEDIA", 27, "swipe_right_media"), new CNI("FORK_PROMPT_FETCH", 28, "fork_prompt_fetch"), new CNI("SEED_MEDIA_FETCH", 29, "seed_media_fetch"), new CNI("SEED_PROMPT_FETCH", 30, "seed_prompt_fetch")}, C18O.A1X(new CNI[]{cni, cni2, cni3, cni4, cni5, cni6, cni7, cni8, cni9, cni10, cni11, cni12, cni13, cni14, cni15, cni16, cni17, cni18, cni19, cni20, cni21, cni22, cni23, cni24, cni25, cni26, cni27}, cniArr) ? 1 : 0, cniArr, 27, 4);
        A00 = cniArr;
    }

    public CNI(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static CNI valueOf(String str) {
        return (CNI) Enum.valueOf(CNI.class, str);
    }

    public static CNI[] values() {
        return (CNI[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
