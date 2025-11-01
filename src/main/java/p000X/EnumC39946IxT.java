package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39946IxT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39946IxT[] A01;
    public static final EnumC39946IxT A02;
    public static final EnumC39946IxT A03;
    public static final EnumC39946IxT A04;
    public static final EnumC39946IxT A05;
    public static final EnumC39946IxT A06;
    public static final EnumC39946IxT A07;
    public static final EnumC39946IxT A08;
    public final String avatarStickerMechanism;
    public final EnumC39761IuU avatarStickerSurface;
    public final int avatarStickersLocation;
    public final EnumC39773Iug editAvatarsButtonStyle;

    static {
        EnumC39773Iug enumC39773Iug = EnumC39773Iug.A03;
        EnumC39761IuU enumC39761IuU = EnumC39761IuU.A03;
        EnumC39946IxT enumC39946IxT = new EnumC39946IxT(enumC39761IuU, enumC39773Iug, "STICKER_POST", "composer_edit_avatar_button", 0, 3);
        A05 = enumC39946IxT;
        EnumC39946IxT enumC39946IxT2 = new EnumC39946IxT(enumC39761IuU, EnumC39773Iug.A04, "STICKER_POST_WITH_TOP_BANNER", "composer_edit_avatar_button", 1, 3);
        A06 = enumC39946IxT2;
        EnumC39946IxT enumC39946IxT3 = new EnumC39946IxT(null, enumC39773Iug, "COMMENTS", "edit_avatar_button", 2, 1);
        A02 = enumC39946IxT3;
        EnumC39761IuU enumC39761IuU2 = EnumC39761IuU.A02;
        EnumC39946IxT enumC39946IxT4 = new EnumC39946IxT(enumC39761IuU2, enumC39773Iug, "MESSENGER", "edit_avatar_button", 3, 1);
        A03 = enumC39946IxT4;
        EnumC39946IxT enumC39946IxT5 = new EnumC39946IxT(enumC39761IuU2, EnumC39773Iug.A02, "REELS", "edit_avatar_button", 4, 1);
        A04 = enumC39946IxT5;
        EnumC39761IuU enumC39761IuU3 = EnumC39761IuU.A04;
        EnumC39946IxT enumC39946IxT6 = new EnumC39946IxT(enumC39761IuU3, enumC39773Iug, "STORY_COMPOSER", "edit_avatar_button", 5, 1);
        A07 = enumC39946IxT6;
        EnumC39946IxT enumC39946IxT7 = new EnumC39946IxT(enumC39761IuU3, enumC39773Iug, "STORY_REPLY", "edit_avatar_button", 6, 1);
        A08 = enumC39946IxT7;
        EnumC39946IxT[] enumC39946IxTArr = {enumC39946IxT, enumC39946IxT2, enumC39946IxT3, enumC39946IxT4, enumC39946IxT5, enumC39946IxT6, enumC39946IxT7};
        A01 = enumC39946IxTArr;
        A00 = AbstractC269016z.A00(enumC39946IxTArr);
    }

    public EnumC39946IxT(EnumC39761IuU enumC39761IuU, EnumC39773Iug enumC39773Iug, String str, String str2, int i, int i2) {
        this.editAvatarsButtonStyle = enumC39773Iug;
        this.avatarStickersLocation = i2;
        this.avatarStickerMechanism = str2;
        this.avatarStickerSurface = enumC39761IuU;
    }

    public static EnumC39946IxT valueOf(String str) {
        return (EnumC39946IxT) Enum.valueOf(EnumC39946IxT.class, str);
    }

    public static EnumC39946IxT[] values() {
        return (EnumC39946IxT[]) A01.clone();
    }
}
