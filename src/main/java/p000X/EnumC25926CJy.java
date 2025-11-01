package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25926CJy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25926CJy[] A01;
    public static final EnumC25926CJy A02;
    public static final EnumC25926CJy A03;
    public static final EnumC25926CJy A04;
    public static final EnumC25926CJy A05;

    static {
        EnumC25926CJy enumC25926CJy = new EnumC25926CJy("LOADING", 0);
        A03 = enumC25926CJy;
        EnumC25926CJy enumC25926CJy2 = new EnumC25926CJy("LOADED", 1);
        A02 = enumC25926CJy2;
        EnumC25926CJy enumC25926CJy3 = new EnumC25926CJy("NO_AVATAR", 2);
        A05 = enumC25926CJy3;
        EnumC25926CJy enumC25926CJy4 = new EnumC25926CJy("NOT_ATTEMPTED", 3);
        A04 = enumC25926CJy4;
        EnumC25926CJy[] enumC25926CJyArr = {enumC25926CJy, enumC25926CJy2, enumC25926CJy3, enumC25926CJy4};
        A01 = enumC25926CJyArr;
        A00 = AbstractC269016z.A00(enumC25926CJyArr);
    }

    public EnumC25926CJy(String str, int i) {
    }

    public static EnumC25926CJy valueOf(String str) {
        return (EnumC25926CJy) Enum.valueOf(EnumC25926CJy.class, str);
    }

    public static EnumC25926CJy[] values() {
        return (EnumC25926CJy[]) A01.clone();
    }
}
