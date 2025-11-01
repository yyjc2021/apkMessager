package p000X;

import com.facebook.orca.R$drawable.C01914;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pg8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pg8[] A01;
    public static final Pg8 A02;
    public static final Pg8 A03;
    public static final Pg8 A04;
    public static final Pg8 A05;
    public static final Pg8 A06;
    public static final Pg8 A07;
    public static final Pg8 A08;
    public static final Pg8 A09;
    public static final Pg8 A0A;
    public static final Pg8 A0B;
    public final int contentDescriptionResId;
    public final int icon;

    /* renamed from: id */
    public final String f3124id;
    public final int layoutCapacity;

    static {
        Pg8 pg8 = new Pg8("TWO_BY_TWO", "two_by_two", 0, 2132024614, C01914.stories_creative_formats_thumbnail_assets_4_grid_default_44, 4);
        A0A = pg8;
        Pg8 pg82 = new Pg8("ONE_BY_TWO", "one_by_two", 1, 2132024610, C01914.stories_creative_formats_thumbnail_assets_2_horiz_default_44, 2);
        A06 = pg82;
        Pg8 pg83 = new Pg8("ONE_BY_THREE", "one_by_three", 2, 2132024609, C01914.stories_creative_formats_thumbnail_assets_3_horiz_default_44, 3);
        A05 = pg83;
        Pg8 pg84 = new Pg8("TWO_BY_ONE", "two_by_one", 3, 2132024612, C01914.stories_creative_formats_thumbnail_assets_2_vert_default_44, 2);
        A08 = pg84;
        Pg8 pg85 = new Pg8("TWO_BY_THREE", "two_by_three", 4, 2132024613, C01914.stories_creative_formats_thumbnail_assets_6_grid_default_44, 6);
        A09 = pg85;
        Pg8 pg86 = new Pg8("ONE_AND_TWO", "one_and_two", 5, 2132024608, C01914.stories_creative_formats_thumbnail_assets_1_and_2_default_44, 3);
        A04 = pg86;
        Pg8 pg87 = new Pg8("LEFT_TO_RIGHT", "left_to_right", 6, 2132024607, -1, 2);
        A03 = pg87;
        Pg8 pg88 = new Pg8("RIGHT_TO_LEFT", "right_to_left", 7, 2132024611, -1, 2);
        A07 = pg88;
        Pg8 pg89 = new Pg8("FULL_SCREEN", "full_screen", 8, 2132024606, -1, 1);
        A02 = pg89;
        Pg8 pg810 = new Pg8("UNSET", "unset", 9, 0, -1, -1);
        A0B = pg810;
        Pg8[] pg8Arr = {pg8, pg82, pg83, pg84, pg85, pg86, pg87, pg88, pg89, pg810};
        A01 = pg8Arr;
        A00 = AbstractC269016z.A00(pg8Arr);
    }

    public Pg8(String str, String str2, int i, int i2, int i3, int i4) {
        this.f3124id = str2;
        this.contentDescriptionResId = i2;
        this.icon = i3;
        this.layoutCapacity = i4;
    }

    public static Pg8 valueOf(String str) {
        return (Pg8) Enum.valueOf(Pg8.class, str);
    }

    public static Pg8[] values() {
        return (Pg8[]) A01.clone();
    }
}
