package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iu4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39735Iu4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39735Iu4[] A01;
    public static final EnumC39735Iu4 A02;
    public static final EnumC39735Iu4 A03;

    static {
        EnumC39735Iu4 enumC39735Iu4 = new EnumC39735Iu4("SIZE_72", 0);
        A03 = enumC39735Iu4;
        EnumC39735Iu4 enumC39735Iu42 = new EnumC39735Iu4("SIZE_112", 1);
        A02 = enumC39735Iu42;
        EnumC39735Iu4[] enumC39735Iu4Arr = {enumC39735Iu4, enumC39735Iu42};
        A01 = enumC39735Iu4Arr;
        A00 = AbstractC269016z.A00(enumC39735Iu4Arr);
    }

    public EnumC39735Iu4(String str, int i) {
    }

    public static EnumC39735Iu4 valueOf(String str) {
        return (EnumC39735Iu4) Enum.valueOf(EnumC39735Iu4.class, str);
    }

    public static EnumC39735Iu4[] values() {
        return (EnumC39735Iu4[]) A01.clone();
    }
}
