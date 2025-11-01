package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iu5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39736Iu5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39736Iu5[] A01;
    public static final EnumC39736Iu5 A02;
    public static final EnumC39736Iu5 A03;

    static {
        EnumC39736Iu5 enumC39736Iu5 = new EnumC39736Iu5("CIRCULAR", 0);
        A02 = enumC39736Iu5;
        EnumC39736Iu5 enumC39736Iu52 = new EnumC39736Iu5("RECTANGLE", 1);
        A03 = enumC39736Iu52;
        EnumC39736Iu5[] enumC39736Iu5Arr = {enumC39736Iu5, enumC39736Iu52, new EnumC39736Iu5("CUSTOM", 2)};
        A01 = enumC39736Iu5Arr;
        A00 = AbstractC269016z.A00(enumC39736Iu5Arr);
    }

    public EnumC39736Iu5(String str, int i) {
    }

    public static EnumC39736Iu5 valueOf(String str) {
        return (EnumC39736Iu5) Enum.valueOf(EnumC39736Iu5.class, str);
    }

    public static EnumC39736Iu5[] values() {
        return (EnumC39736Iu5[]) A01.clone();
    }
}
