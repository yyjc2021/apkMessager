package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39858Iw3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39858Iw3[] A01;
    public static final EnumC39858Iw3 A02;
    public static final EnumC39858Iw3 A03;
    public final int maxLines;

    static {
        EnumC39858Iw3 enumC39858Iw3 = new EnumC39858Iw3("ONE_LINE", 0, 1);
        A02 = enumC39858Iw3;
        EnumC39858Iw3 enumC39858Iw32 = new EnumC39858Iw3("TWO_LINES", 1, 2);
        A03 = enumC39858Iw32;
        EnumC39858Iw3[] enumC39858Iw3Arr = {enumC39858Iw3, enumC39858Iw32};
        A01 = enumC39858Iw3Arr;
        A00 = AbstractC269016z.A00(enumC39858Iw3Arr);
    }

    public EnumC39858Iw3(String str, int i, int i2) {
        this.maxLines = i2;
    }

    public static EnumC39858Iw3 valueOf(String str) {
        return (EnumC39858Iw3) Enum.valueOf(EnumC39858Iw3.class, str);
    }

    public static EnumC39858Iw3[] values() {
        return (EnumC39858Iw3[]) A01.clone();
    }
}
