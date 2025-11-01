package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39801Iv8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39801Iv8[] A01;
    public static final EnumC39801Iv8 A02;
    public static final EnumC39801Iv8 A03;
    public static final EnumC39801Iv8 A04;
    public static final EnumC39801Iv8 A05;

    static {
        EnumC39801Iv8 enumC39801Iv8 = new EnumC39801Iv8("ALWAYS_VISIBLE", 0);
        A03 = enumC39801Iv8;
        EnumC39801Iv8 enumC39801Iv82 = new EnumC39801Iv8("ALWAYS_VISIBLE_UNTIL_CLICKED", 1);
        A04 = enumC39801Iv82;
        EnumC39801Iv8 enumC39801Iv83 = new EnumC39801Iv8("ALWAYS_HIDDEN", 2);
        A02 = enumC39801Iv83;
        EnumC39801Iv8 enumC39801Iv84 = new EnumC39801Iv8("AUTO", 3);
        A05 = enumC39801Iv84;
        EnumC39801Iv8[] enumC39801Iv8Arr = {enumC39801Iv8, enumC39801Iv82, enumC39801Iv83, enumC39801Iv84};
        A01 = enumC39801Iv8Arr;
        A00 = AbstractC269016z.A00(enumC39801Iv8Arr);
    }

    public EnumC39801Iv8(String str, int i) {
    }

    public static EnumC39801Iv8 valueOf(String str) {
        return (EnumC39801Iv8) Enum.valueOf(EnumC39801Iv8.class, str);
    }

    public static EnumC39801Iv8[] values() {
        return (EnumC39801Iv8[]) A01.clone();
    }
}
