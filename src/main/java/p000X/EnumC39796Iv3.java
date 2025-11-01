package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39796Iv3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39796Iv3[] A01;
    public static final EnumC39796Iv3 A02;
    public static final EnumC39796Iv3 A03;
    public static final EnumC39796Iv3 A04;
    public static final EnumC39796Iv3 A05;

    static {
        EnumC39796Iv3 enumC39796Iv3 = new EnumC39796Iv3("AT", 0);
        A02 = enumC39796Iv3;
        EnumC39796Iv3 enumC39796Iv32 = new EnumC39796Iv3("SLASH", 1);
        A05 = enumC39796Iv32;
        EnumC39796Iv3 enumC39796Iv33 = new EnumC39796Iv3("COMMAND_NAME", 2);
        A03 = enumC39796Iv33;
        EnumC39796Iv3 enumC39796Iv34 = new EnumC39796Iv3("NONE", 3);
        A04 = enumC39796Iv34;
        EnumC39796Iv3[] enumC39796Iv3Arr = {enumC39796Iv3, enumC39796Iv32, enumC39796Iv33, enumC39796Iv34};
        A01 = enumC39796Iv3Arr;
        A00 = AbstractC269016z.A00(enumC39796Iv3Arr);
    }

    public EnumC39796Iv3(String str, int i) {
    }

    public static EnumC39796Iv3 valueOf(String str) {
        return (EnumC39796Iv3) Enum.valueOf(EnumC39796Iv3.class, str);
    }

    public static EnumC39796Iv3[] values() {
        return (EnumC39796Iv3[]) A01.clone();
    }
}
