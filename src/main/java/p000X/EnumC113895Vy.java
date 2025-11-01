package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5Vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC113895Vy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC113895Vy[] A01;
    public static final EnumC113895Vy A02;
    public static final EnumC113895Vy A03;
    public static final EnumC113895Vy A04;
    public static final EnumC113895Vy A05;
    public static final EnumC113895Vy A06;
    public static final EnumC113895Vy A07;
    public static final EnumC113895Vy A08;
    public static final EnumC113895Vy A09;
    public static final EnumC113895Vy A0A;
    public static final EnumC113895Vy A0B;
    public static final EnumC113895Vy A0C;
    public final String value;

    static {
        EnumC113895Vy enumC113895Vy = new EnumC113895Vy("NONE", 0, "");
        A08 = enumC113895Vy;
        EnumC113895Vy enumC113895Vy2 = new EnumC113895Vy("IGNORE_FOR_WEBHOOK", 1, "ignore_for_webhook");
        A06 = enumC113895Vy2;
        EnumC113895Vy enumC113895Vy3 = new EnumC113895Vy("POSTBACK_DATA", 2, "postback_data");
        A0A = enumC113895Vy3;
        EnumC113895Vy enumC113895Vy4 = new EnumC113895Vy("QUICK_REPLIES", 3, "quick_replies");
        A0B = enumC113895Vy4;
        EnumC113895Vy enumC113895Vy5 = new EnumC113895Vy("QUICK_REPLY_TYPE", 4, "quick_reply_type");
        A0C = enumC113895Vy5;
        EnumC113895Vy enumC113895Vy6 = new EnumC113895Vy("AD_ID", 5, "ad_id");
        A02 = enumC113895Vy6;
        EnumC113895Vy enumC113895Vy7 = new EnumC113895Vy("AD_TYPE", 6, "ad_type");
        A03 = enumC113895Vy7;
        EnumC113895Vy enumC113895Vy8 = new EnumC113895Vy("MARKETPLACE_TAB_MESSAGE", 7, "marketplace_tab_message");
        A07 = enumC113895Vy8;
        EnumC113895Vy enumC113895Vy9 = new EnumC113895Vy("BROADCAST_UNIT_ID", 8, "broadcast_unit_id");
        A04 = enumC113895Vy9;
        EnumC113895Vy enumC113895Vy10 = new EnumC113895Vy("PERSONA", 9, "persona");
        A09 = enumC113895Vy10;
        EnumC113895Vy enumC113895Vy11 = new EnumC113895Vy("CHAT_ENTITY_XMD", 10, "chat_entity_xmd");
        A05 = enumC113895Vy11;
        EnumC113895Vy[] enumC113895VyArr = {enumC113895Vy, enumC113895Vy2, enumC113895Vy3, enumC113895Vy4, enumC113895Vy5, enumC113895Vy6, enumC113895Vy7, enumC113895Vy8, enumC113895Vy9, enumC113895Vy10, enumC113895Vy11, new EnumC113895Vy("POSTBACK", 11, "postback")};
        A01 = enumC113895VyArr;
        A00 = AbstractC269016z.A00(enumC113895VyArr);
    }

    public EnumC113895Vy(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC113895Vy valueOf(String str) {
        return (EnumC113895Vy) Enum.valueOf(EnumC113895Vy.class, str);
    }

    public static EnumC113895Vy[] values() {
        return (EnumC113895Vy[]) A01.clone();
    }
}
