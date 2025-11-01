package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iu6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39737Iu6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39737Iu6[] A01;
    public static final EnumC39737Iu6 A02;
    public static final EnumC39737Iu6 A03;

    static {
        EnumC39737Iu6 enumC39737Iu6 = new EnumC39737Iu6("TOP", 0);
        A03 = enumC39737Iu6;
        EnumC39737Iu6 enumC39737Iu62 = new EnumC39737Iu6("BOTTOM", 1);
        A02 = enumC39737Iu62;
        EnumC39737Iu6[] enumC39737Iu6Arr = {enumC39737Iu6, enumC39737Iu62};
        A01 = enumC39737Iu6Arr;
        A00 = AbstractC269016z.A00(enumC39737Iu6Arr);
    }

    public EnumC39737Iu6(String str, int i) {
    }

    public static EnumC39737Iu6 valueOf(String str) {
        return (EnumC39737Iu6) Enum.valueOf(EnumC39737Iu6.class, str);
    }

    public static EnumC39737Iu6[] values() {
        return (EnumC39737Iu6[]) A01.clone();
    }
}
