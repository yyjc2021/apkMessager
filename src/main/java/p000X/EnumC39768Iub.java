package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iub, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39768Iub {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39768Iub[] A01;
    public static final EnumC39768Iub A02;
    public static final EnumC39768Iub A03;
    public static final EnumC39768Iub A04;

    static {
        EnumC39768Iub enumC39768Iub = new EnumC39768Iub("PARTIAL_APP_SWITCH", 0);
        A04 = enumC39768Iub;
        EnumC39768Iub enumC39768Iub2 = new EnumC39768Iub("FULL_APP_SWITCH", 1);
        A02 = enumC39768Iub2;
        EnumC39768Iub enumC39768Iub3 = new EnumC39768Iub("LIGHTWEIGHT_APP_SWITCH", 2);
        A03 = enumC39768Iub3;
        EnumC39768Iub[] enumC39768IubArr = {enumC39768Iub, enumC39768Iub2, enumC39768Iub3};
        A01 = enumC39768IubArr;
        A00 = AbstractC269016z.A00(enumC39768IubArr);
    }

    public EnumC39768Iub(String str, int i) {
    }

    public static EnumC39768Iub valueOf(String str) {
        return (EnumC39768Iub) Enum.valueOf(EnumC39768Iub.class, str);
    }

    public static EnumC39768Iub[] values() {
        return (EnumC39768Iub[]) A01.clone();
    }
}
