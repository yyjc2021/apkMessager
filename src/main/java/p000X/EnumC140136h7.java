package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6h7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC140136h7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC140136h7[] A01;
    public static final EnumC140136h7 A02;
    public static final EnumC140136h7 A03;
    public static final EnumC140136h7 A04;
    public static final EnumC140136h7 A05;
    public final int level;

    static {
        EnumC140136h7 enumC140136h7 = new EnumC140136h7("H1", 0, 1);
        A02 = enumC140136h7;
        EnumC140136h7 enumC140136h72 = new EnumC140136h7("H2", 1, 2);
        A03 = enumC140136h72;
        EnumC140136h7 enumC140136h73 = new EnumC140136h7("H3", 2, 3);
        A04 = enumC140136h73;
        EnumC140136h7 enumC140136h74 = new EnumC140136h7("H4", 3, 4);
        A05 = enumC140136h74;
        EnumC140136h7[] enumC140136h7Arr = {enumC140136h7, enumC140136h72, enumC140136h73, enumC140136h74};
        A01 = enumC140136h7Arr;
        A00 = AbstractC269016z.A00(enumC140136h7Arr);
    }

    public EnumC140136h7(String str, int i, int i2) {
        this.level = i2;
    }

    public static EnumC140136h7 valueOf(String str) {
        return (EnumC140136h7) Enum.valueOf(EnumC140136h7.class, str);
    }

    public static EnumC140136h7[] values() {
        return (EnumC140136h7[]) A01.clone();
    }
}
