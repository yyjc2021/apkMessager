package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ix8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39925Ix8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39925Ix8[] A01;
    public static final EnumC39925Ix8 A02;
    public static final EnumC39925Ix8 A03;
    public static final EnumC39925Ix8 A04;
    public static final EnumC39925Ix8 A05;
    public static final EnumC39925Ix8 A06;
    public final EnumC40079Izt iconSize;
    public final float pressedStateSize;

    static {
        EnumC39925Ix8 enumC39925Ix8 = new EnumC39925Ix8(EnumC40079Izt.SIZE_16, "INLINE", 44.0f, 0);
        A04 = enumC39925Ix8;
        EnumC39925Ix8 enumC39925Ix82 = new EnumC39925Ix8(EnumC40079Izt.SIZE_20, "EXTRA_SMALL", 44.0f, 1);
        A02 = enumC39925Ix82;
        EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_24;
        EnumC39925Ix8 enumC39925Ix83 = new EnumC39925Ix8(enumC40079Izt, "SMALL", 44.0f, 2);
        A06 = enumC39925Ix83;
        EnumC39925Ix8 enumC39925Ix84 = new EnumC39925Ix8(enumC40079Izt, "FEED", 36.0f, 3);
        A03 = enumC39925Ix84;
        EnumC39925Ix8 enumC39925Ix85 = new EnumC39925Ix8(enumC40079Izt, "NAVIGATION", 40.0f, 4);
        A05 = enumC39925Ix85;
        EnumC39925Ix8[] enumC39925Ix8Arr = {enumC39925Ix8, enumC39925Ix82, enumC39925Ix83, enumC39925Ix84, enumC39925Ix85, new EnumC39925Ix8(enumC40079Izt, "LARGE", 48.0f, 5)};
        A01 = enumC39925Ix8Arr;
        A00 = AbstractC269016z.A00(enumC39925Ix8Arr);
    }

    public EnumC39925Ix8(EnumC40079Izt enumC40079Izt, String str, float f, int i) {
        this.iconSize = enumC40079Izt;
        this.pressedStateSize = f;
    }

    public static EnumC39925Ix8 valueOf(String str) {
        return (EnumC39925Ix8) Enum.valueOf(EnumC39925Ix8.class, str);
    }

    public static EnumC39925Ix8[] values() {
        return (EnumC39925Ix8[]) A01.clone();
    }
}
