package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52209Pfy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52209Pfy[] A01;
    public static final EnumC52209Pfy A02;
    public static final EnumC52209Pfy A03;
    public static final EnumC52209Pfy A04;
    public static final EnumC52209Pfy A05;
    public static final EnumC52209Pfy A06;
    public static final EnumC52209Pfy A07;
    public static final EnumC52209Pfy A08;
    public static final EnumC52209Pfy A09;
    public static final EnumC52209Pfy A0A;
    public static final EnumC52209Pfy A0B;
    public final String analyticsTag;
    public final String styleCategory;

    static {
        EnumC52209Pfy enumC52209Pfy = new EnumC52209Pfy("SATP_TEXT", 0, "TEXT_BACKGROUND", "TEXT_BASE");
        A0A = enumC52209Pfy;
        EnumC52209Pfy enumC52209Pfy2 = new EnumC52209Pfy("BOOMERANG", 1, "BOOMERANG", null);
        A03 = enumC52209Pfy2;
        EnumC52209Pfy enumC52209Pfy3 = new EnumC52209Pfy("MUSIC", 2, "MUSIC", "MUSIC_PICKER");
        A06 = enumC52209Pfy3;
        EnumC52209Pfy enumC52209Pfy4 = new EnumC52209Pfy("IMAGINE", 3, "IMAGINE", null);
        A05 = enumC52209Pfy4;
        EnumC52209Pfy enumC52209Pfy5 = new EnumC52209Pfy("TRY_IT", 4, "TRY_IT", null);
        A0B = enumC52209Pfy5;
        EnumC52209Pfy enumC52209Pfy6 = new EnumC52209Pfy("ADD_YOURS_TEMPLATES", 5, "ADD_YOURS_TEMPLATES", null);
        A02 = enumC52209Pfy6;
        EnumC52209Pfy enumC52209Pfy7 = new EnumC52209Pfy("PROMOTION", 6, "PROMOTION", "MUSIC_PICKER");
        A09 = enumC52209Pfy7;
        EnumC52209Pfy enumC52209Pfy8 = new EnumC52209Pfy("PHOTO_COLLAGE", 7, "PHOTO_COLLAGE", "PHOTO_COLLAGE");
        A08 = enumC52209Pfy8;
        EnumC52209Pfy enumC52209Pfy9 = new EnumC52209Pfy("PERSONALIZED_MUSIC_1", 8, "PERSONALIZED_MUSIC_1", "MUSIC_PICKER");
        A07 = enumC52209Pfy9;
        EnumC52209Pfy enumC52209Pfy10 = new EnumC52209Pfy("CAMERA", 9, "CAMERA", null);
        A04 = enumC52209Pfy10;
        EnumC52209Pfy[] enumC52209PfyArr = {enumC52209Pfy, enumC52209Pfy2, enumC52209Pfy3, enumC52209Pfy4, enumC52209Pfy5, enumC52209Pfy6, enumC52209Pfy7, enumC52209Pfy8, enumC52209Pfy9, enumC52209Pfy10, new EnumC52209Pfy("STORIES_ARCHIVE", 10, "STORIES_ARCHIVE", null)};
        A01 = enumC52209PfyArr;
        A00 = AbstractC269016z.A00(enumC52209PfyArr);
    }

    public EnumC52209Pfy(String str, int i, String str2, String str3) {
        this.analyticsTag = str2;
        this.styleCategory = str3;
    }

    public static EnumC52209Pfy valueOf(String str) {
        return (EnumC52209Pfy) Enum.valueOf(EnumC52209Pfy.class, str);
    }

    public static EnumC52209Pfy[] values() {
        return (EnumC52209Pfy[]) A01.clone();
    }
}
