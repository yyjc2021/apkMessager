package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.8c2 */
/* loaded from: classes5.dex */
public final class EnumC179428c2 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC179428c2[] A01;
    public static final EnumC179428c2 A02;
    public static final EnumC179428c2 A03;
    public static final EnumC179428c2 A04;
    public static final EnumC179428c2 A05;
    public static final EnumC179428c2 A06;
    public final Integer clickableTextResId;
    public final boolean isForSelfMessage;
    public final int testResId;
    public final boolean viewStickerPackOnClick;

    static {
        EnumC179428c2 enumC179428c2 = new EnumC179428c2(null, "AVATAR_HOT_LIKE_OPT_IN_WITH_AVATAR", 0, 2132018995, true, false);
        A03 = enumC179428c2;
        EnumC179428c2 enumC179428c22 = new EnumC179428c2(null, "AVATAR_HOT_LIKE_OPT_IN_WITHOUT_AVATAR", 1, 2132018995, true, false);
        A02 = enumC179428c22;
        EnumC179428c2 enumC179428c23 = new EnumC179428c2(null, "TAP_TO_CREATE_AVATAR", 2, 2132019019, false, false);
        A04 = enumC179428c23;
        EnumC179428c2 enumC179428c24 = new EnumC179428c2(null, "TAP_TO_TRY_AVATAR", 3, 2132019020, false, true);
        A05 = enumC179428c24;
        EnumC179428c2 enumC179428c25 = new EnumC179428c2(2132018941, "TAP_TO_TRY_AVATAR_AUDIO_MESSAGE", 4, 2132018940, false, false);
        A06 = enumC179428c25;
        EnumC179428c2[] enumC179428c2Arr = {enumC179428c2, enumC179428c22, enumC179428c23, enumC179428c24, enumC179428c25};
        A01 = enumC179428c2Arr;
        A00 = AbstractC269016z.A00(enumC179428c2Arr);
    }

    public EnumC179428c2(Integer num, String str, int i, int i2, boolean z, boolean z2) {
        super(str, i);
        this.testResId = i2;
        this.isForSelfMessage = z;
        this.viewStickerPackOnClick = z2;
        this.clickableTextResId = num;
    }

    public static EnumC179428c2 valueOf(String str) {
        return (EnumC179428c2) Enum.valueOf(EnumC179428c2.class, str);
    }

    public static EnumC179428c2[] values() {
        return (EnumC179428c2[]) A01.clone();
    }
}
