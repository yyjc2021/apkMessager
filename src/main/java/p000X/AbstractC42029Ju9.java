package p000X;

/* renamed from: X.Ju9 */
/* loaded from: classes8.dex */
public abstract class AbstractC42029Ju9 {
    public static Long A00(AbstractC09640Lv abstractC09640Lv, Integer num, String str, int i) {
        abstractC09640Lv.A07("avatar_session_id", str);
        int iIntValue = num.intValue();
        abstractC09640Lv.A07("product", iIntValue != 0 ? iIntValue != 1 ? "e2ee_ranking" : "search" : "ranking");
        return Long.valueOf(i);
    }

    public static final String A01(EnumC39761IuU enumC39761IuU) {
        int iOrdinal = enumC39761IuU.ordinal();
        if (iOrdinal == 0) {
            return "message_thread";
        }
        if (iOrdinal == 1) {
            return AbstractC93724aA.A00(420);
        }
        if (iOrdinal == 2) {
            return "story";
        }
        throw C18N.A16();
    }

    public static final String A02(EnumC39821IvS enumC39821IvS) {
        int i;
        switch (enumC39821IvS.ordinal()) {
            case 0:
                return "comment_composer";
            case 1:
                return AbstractC93724aA.A00(1333);
            case 2:
                return "story_composer";
            case 3:
                return "story_view";
            case 4:
                i = 744;
                break;
            case 5:
                i = 21;
                break;
            default:
                throw C18N.A16();
        }
        return AbstractC22351AkC.A00(i);
    }

    public static void A03(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, Integer num, String str) {
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A7f("avatar_session_id", str);
        int iIntValue = num.intValue();
        c62112rg.A7f("product", iIntValue != 0 ? iIntValue != 1 ? "e2ee_ranking" : "search" : "ranking");
    }

    public static void A04(AbstractC09640Lv abstractC09640Lv, EnumC39761IuU enumC39761IuU) {
        abstractC09640Lv.A07("referrer_surface", A01(enumC39761IuU));
    }

    public static void A05(AbstractC09640Lv abstractC09640Lv, EnumC39761IuU enumC39761IuU, EnumC39821IvS enumC39821IvS) {
        abstractC09640Lv.A07("referrer_surface", A01(enumC39761IuU));
        abstractC09640Lv.A07(AbstractC165597oP.A00(43), A02(enumC39821IvS));
    }

    public static void A06(AbstractC09640Lv abstractC09640Lv, Integer num, int i, int i2) {
        abstractC09640Lv.A07("sticker_type", num.intValue() != 0 ? "static" : "animated_sticker");
        abstractC09640Lv.A06("sticker_rank", Long.valueOf(i));
        abstractC09640Lv.A06("sticker_page_index", Long.valueOf(i2));
    }

    public static void A07(AbstractC09640Lv abstractC09640Lv, Integer num, int i, long j) {
        abstractC09640Lv.A06("sticker_template_id", Long.valueOf(j));
        abstractC09640Lv.A07("sticker_type", num.intValue() != 0 ? "static" : "animated_sticker");
        Long lValueOf = Long.valueOf(i);
        abstractC09640Lv.A06("sticker_rank", lValueOf);
        abstractC09640Lv.A06("sticker_page_index", lValueOf);
        abstractC09640Lv.A06("page_number", 0L);
        abstractC09640Lv.A06("total_pages", 1L);
    }

    public static void A08(AbstractC09640Lv abstractC09640Lv, Integer num, Long l, int i) {
        abstractC09640Lv.A06("page_number", l);
        abstractC09640Lv.A06("total_pages", 1L);
        abstractC09640Lv.A07("sticker_type", num.intValue() != 0 ? "static" : "animated_sticker");
        Long lValueOf = Long.valueOf(i);
        abstractC09640Lv.A06("sticker_rank", lValueOf);
        abstractC09640Lv.A06("sticker_page_index", lValueOf);
    }

    public static void A09(AbstractC09640Lv abstractC09640Lv, Integer num, boolean z, boolean z2, boolean z3) {
        abstractC09640Lv.A07("sticker_type", num.intValue() != 0 ? "static" : "animated_sticker");
        abstractC09640Lv.A03("is_avatar_sticker", Boolean.valueOf(z));
        abstractC09640Lv.A03("is_social_sticker", Boolean.valueOf(z2));
        abstractC09640Lv.A03("is_instant_avatar_sticker", Boolean.valueOf(z3));
    }
}
