package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iul, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39778Iul {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39778Iul[] A01;
    public static final EnumC39778Iul A02;
    public static final EnumC39778Iul A03;
    public static final EnumC39778Iul A04;

    static {
        EnumC39778Iul enumC39778Iul = new EnumC39778Iul("Hidden", 0);
        A03 = enumC39778Iul;
        EnumC39778Iul enumC39778Iul2 = new EnumC39778Iul("Expanded", 1);
        A02 = enumC39778Iul2;
        EnumC39778Iul enumC39778Iul3 = new EnumC39778Iul("PartiallyExpanded", 2);
        A04 = enumC39778Iul3;
        EnumC39778Iul[] enumC39778IulArr = {enumC39778Iul, enumC39778Iul2, enumC39778Iul3};
        A01 = enumC39778IulArr;
        A00 = AbstractC269016z.A00(enumC39778IulArr);
    }

    public EnumC39778Iul(String str, int i) {
    }

    public static EnumC39778Iul valueOf(String str) {
        return (EnumC39778Iul) Enum.valueOf(EnumC39778Iul.class, str);
    }

    public static EnumC39778Iul[] values() {
        return (EnumC39778Iul[]) A01.clone();
    }
}
