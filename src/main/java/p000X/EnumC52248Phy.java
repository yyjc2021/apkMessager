package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Phy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52248Phy {
    public static final /* synthetic */ EnumC52248Phy[] A00;
    public static final EnumC52248Phy A01;
    public final String serverValue;

    static {
        EnumC52248Phy enumC52248PhyA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = enumC52248PhyA00;
        EnumC52248Phy enumC52248PhyA002 = A00("ADD_YOURS_STICKER", 1);
        EnumC52248Phy enumC52248PhyA003 = A00("AUTO_DUBBING_REVIEW", 2);
        EnumC52248Phy enumC52248PhyA004 = A00("BLOKS", 3);
        EnumC52248Phy enumC52248PhyA005 = A00("CREATOR_PLAYLIST", 4);
        EnumC52248Phy enumC52248PhyA006 = A00("CUSTOM_AUDIO", 5);
        EnumC52248Phy enumC52248PhyA007 = A00("EDITS_APP", 6);
        EnumC52248Phy enumC52248PhyA008 = A00("EFFECT", 7);
        EnumC52248Phy enumC52248PhyA009 = A00("FACEBOOK_PAGE_PROFILE", 8);
        EnumC52248Phy enumC52248PhyA0010 = A00("FACEBOOK_PROFILE", 9);
        EnumC52248Phy enumC52248PhyA0011 = A00("FACEBOOK_USER_PROFILE", 10);
        EnumC52248Phy enumC52248PhyA0012 = A00("FAN_CONTENT_CHALLENGE", 11);
        EnumC52248Phy enumC52248PhyA0013 = A00("FEED_REMIX", 12);
        EnumC52248Phy enumC52248PhyA0014 = A00("GENAI_TRANSPARENCY", 13);
        EnumC52248Phy enumC52248PhyA0015 = A00("GIPHY_CLIPS", 14);
        EnumC52248Phy enumC52248PhyA0016 = A00("GROUP", 15);
        EnumC52248Phy enumC52248PhyA0017 = A00("GROUP_SEE_ORIGINAL_POST", 16);
        EnumC52248Phy enumC52248PhyA0018 = A00("HASHTAG", 17);
        EnumC52248Phy enumC52248PhyA0019 = A00("INSTANT_GAMES", 18);
        EnumC52248Phy enumC52248PhyA0020 = A00("LASSO_PROFILE", 19);
        EnumC52248Phy enumC52248PhyA0021 = A00("LASSO_UGC_SOUNDTRACK", 20);
        EnumC52248Phy enumC52248PhyA0022 = A00("LIBRARY_MUSIC", 21);
        EnumC52248Phy enumC52248PhyA0023 = A00("LIKED_REELS", 22);
        EnumC52248Phy enumC52248PhyA0024 = A00("LINKED_PRODUCT_ITEM", 23);
        EnumC52248Phy enumC52248PhyA0025 = A00("LINKED_VOD", 24);
        EnumC52248Phy enumC52248PhyA0026 = A00("LOCAL_HUB_LINKED_PROFILE", 25);
        EnumC52248Phy enumC52248PhyA0027 = A00("LOCATION", 26);
        EnumC52248Phy[] enumC52248PhyArr = new EnumC52248Phy[46];
        System.arraycopy(new EnumC52248Phy[]{A00("METAVERSE_APP", 27), A00("META_VERIFIED_LINK", 28), A00("META_VERIFIED_PREMIUM_VIDEO", 29), A00("OFFICIAL_PMV", 30), A00("ORIGINALITY_LABEL", 31), A00("OTHER", 32), A00("PARTNER", 33), A00("POLL", 34), A00("REELS_SURPRISE", 35), A00("REMIX", 36), A00("SAVED_REELS", 37), A00("SHADOW_IG_USER", 38), A00("SLIDER_POLL_STICKER", 39), A00("SOUND_SYNC", 40), A00("STATIC_TEXT", 41), A00("TAGGED_EVENT", 42), A00("TAP_TO_DEEP_DIVE", 43), A00("TEMPLATE", 44), A00("WITH_TAGS", 45)}, C18O.A1X(new EnumC52248Phy[]{enumC52248PhyA00, enumC52248PhyA002, enumC52248PhyA003, enumC52248PhyA004, enumC52248PhyA005, enumC52248PhyA006, enumC52248PhyA007, enumC52248PhyA008, enumC52248PhyA009, enumC52248PhyA0010, enumC52248PhyA0011, enumC52248PhyA0012, enumC52248PhyA0013, enumC52248PhyA0014, enumC52248PhyA0015, enumC52248PhyA0016, enumC52248PhyA0017, enumC52248PhyA0018, enumC52248PhyA0019, enumC52248PhyA0020, enumC52248PhyA0021, enumC52248PhyA0022, enumC52248PhyA0023, enumC52248PhyA0024, enumC52248PhyA0025, enumC52248PhyA0026, enumC52248PhyA0027}, enumC52248PhyArr) ? 1 : 0, enumC52248PhyArr, 27, 19);
        A00 = enumC52248PhyArr;
    }

    public EnumC52248Phy(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static EnumC52248Phy A00(String str, int i) {
        return new EnumC52248Phy(str, i, str);
    }

    public static EnumC52248Phy valueOf(String str) {
        return (EnumC52248Phy) Enum.valueOf(EnumC52248Phy.class, str);
    }

    public static EnumC52248Phy[] values() {
        return (EnumC52248Phy[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
