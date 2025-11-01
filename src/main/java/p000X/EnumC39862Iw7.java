package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39862Iw7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39862Iw7[] A01;
    public static final EnumC39862Iw7 A02;
    public static final EnumC39862Iw7 A03;
    public final EnumC40079Izt fbIconSize;

    static {
        EnumC39862Iw7 enumC39862Iw7 = new EnumC39862Iw7(EnumC40079Izt.SIZE_24, "SIZE_24", 0);
        A03 = enumC39862Iw7;
        EnumC39862Iw7 enumC39862Iw72 = new EnumC39862Iw7(EnumC40079Izt.SIZE_20, "SIZE_20", 1);
        A02 = enumC39862Iw72;
        EnumC39862Iw7[] enumC39862Iw7Arr = {enumC39862Iw7, enumC39862Iw72};
        A01 = enumC39862Iw7Arr;
        A00 = AbstractC269016z.A00(enumC39862Iw7Arr);
    }

    public EnumC39862Iw7(EnumC40079Izt enumC40079Izt, String str, int i) {
        this.fbIconSize = enumC40079Izt;
    }

    public static EnumC39862Iw7 valueOf(String str) {
        return (EnumC39862Iw7) Enum.valueOf(EnumC39862Iw7.class, str);
    }

    public static EnumC39862Iw7[] values() {
        return (EnumC39862Iw7[]) A01.clone();
    }
}
