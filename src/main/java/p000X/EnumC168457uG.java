package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC168457uG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC168457uG[] A01;
    public static final EnumC168457uG A02;
    public static final EnumC168457uG A03;
    public static final EnumC168457uG A04;

    static {
        EnumC168457uG enumC168457uG = new EnumC168457uG("NOT_RENDERED", 0);
        A03 = enumC168457uG;
        EnumC168457uG enumC168457uG2 = new EnumC168457uG("VISIBLE", 1);
        A04 = enumC168457uG2;
        EnumC168457uG enumC168457uG3 = new EnumC168457uG("INVISIBLE", 2);
        A02 = enumC168457uG3;
        EnumC168457uG[] enumC168457uGArr = {enumC168457uG, enumC168457uG2, enumC168457uG3};
        A01 = enumC168457uGArr;
        A00 = AbstractC269016z.A00(enumC168457uGArr);
    }

    public EnumC168457uG(String str, int i) {
    }

    public static EnumC168457uG valueOf(String str) {
        return (EnumC168457uG) Enum.valueOf(EnumC168457uG.class, str);
    }

    public static EnumC168457uG[] values() {
        return (EnumC168457uG[]) A01.clone();
    }
}
