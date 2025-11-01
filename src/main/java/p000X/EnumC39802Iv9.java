package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39802Iv9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39802Iv9[] A01;
    public static final EnumC39802Iv9 A02;
    public static final EnumC39802Iv9 A03;
    public static final EnumC39802Iv9 A04;
    public static final EnumC39802Iv9 A05;

    static {
        EnumC39802Iv9 enumC39802Iv9 = new EnumC39802Iv9("AD_BREAK_SCRUBBER_DOT", 0);
        A03 = enumC39802Iv9;
        EnumC39802Iv9 enumC39802Iv92 = new EnumC39802Iv9("AD_BREAK_DEBUG_POINT", 1);
        A02 = enumC39802Iv92;
        EnumC39802Iv9 enumC39802Iv93 = new EnumC39802Iv9("POLL_DOT", 2);
        A05 = enumC39802Iv93;
        EnumC39802Iv9 enumC39802Iv94 = new EnumC39802Iv9("PLAYER_BEHAVIOR", 3);
        A04 = enumC39802Iv94;
        EnumC39802Iv9[] enumC39802Iv9Arr = {enumC39802Iv9, enumC39802Iv92, enumC39802Iv93, enumC39802Iv94, new EnumC39802Iv9("CHAPTER", 4)};
        A01 = enumC39802Iv9Arr;
        A00 = AbstractC269016z.A00(enumC39802Iv9Arr);
    }

    public EnumC39802Iv9(String str, int i) {
    }

    public static EnumC39802Iv9 valueOf(String str) {
        return (EnumC39802Iv9) Enum.valueOf(EnumC39802Iv9.class, str);
    }

    public static EnumC39802Iv9[] values() {
        return (EnumC39802Iv9[]) A01.clone();
    }
}
