package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56748SUh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56748SUh[] A01;
    public static final EnumC56748SUh A02;
    public static final EnumC56748SUh A03;
    public static final EnumC56748SUh A04;
    public static final EnumC56748SUh A05;
    public static final EnumC56748SUh A06;
    public static final EnumC56748SUh A07;
    public static final EnumC56748SUh A08;
    public static final EnumC56748SUh A09;
    public static final EnumC56748SUh A0A;
    public final String analyticsName;

    static {
        EnumC56748SUh enumC56748SUh = new EnumC56748SUh("NONE", 0, "NULL");
        A08 = enumC56748SUh;
        EnumC56748SUh enumC56748SUh2 = new EnumC56748SUh("MEDIA_PICKER", 1, "media_picker");
        A05 = enumC56748SUh2;
        EnumC56748SUh enumC56748SUh3 = new EnumC56748SUh("PLACE_PICKER", 2, "place_picker");
        A09 = enumC56748SUh3;
        EnumC56748SUh enumC56748SUh4 = new EnumC56748SUh("LIFE_EVENT_TYPE_PICKER", 3, "life_event_type_picker");
        A04 = enumC56748SUh4;
        EnumC56748SUh enumC56748SUh5 = new EnumC56748SUh("GIF_PICKER", 4, "gif_picker");
        A03 = enumC56748SUh5;
        EnumC56748SUh enumC56748SUh6 = new EnumC56748SUh("MINUTIAE", 5, "minutiae");
        A06 = enumC56748SUh6;
        EnumC56748SUh enumC56748SUh7 = new EnumC56748SUh("MUSIC", 6, "music_picker");
        A07 = enumC56748SUh7;
        EnumC56748SUh enumC56748SUh8 = new EnumC56748SUh("TRANSLITERATION_KEYBOARD", 7, "transliteration_keyboard");
        A0A = enumC56748SUh8;
        EnumC56748SUh enumC56748SUh9 = new EnumC56748SUh("CAMERA", 8, "camera");
        A02 = enumC56748SUh9;
        EnumC56748SUh[] enumC56748SUhArr = {enumC56748SUh, enumC56748SUh2, enumC56748SUh3, enumC56748SUh4, enumC56748SUh5, enumC56748SUh6, enumC56748SUh7, enumC56748SUh8, enumC56748SUh9, new EnumC56748SUh("FUNDRAISER_BENEFICIARY_SEARCH", 9, "fundraiser_beneficiary_search")};
        A01 = enumC56748SUhArr;
        A00 = AbstractC269016z.A00(enumC56748SUhArr);
    }

    public EnumC56748SUh(String str, int i, String str2) {
        this.analyticsName = str2;
    }

    public static EnumC56748SUh valueOf(String str) {
        return (EnumC56748SUh) Enum.valueOf(EnumC56748SUh.class, str);
    }

    public static EnumC56748SUh[] values() {
        return (EnumC56748SUh[]) A01.clone();
    }
}
