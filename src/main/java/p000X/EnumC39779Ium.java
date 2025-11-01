package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ium, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39779Ium {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39779Ium[] A01;
    public static final EnumC39779Ium A02;
    public static final EnumC39779Ium A03;
    public static final EnumC39779Ium A04;

    static {
        EnumC39779Ium enumC39779Ium = new EnumC39779Ium("NONE", 0);
        A02 = enumC39779Ium;
        EnumC39779Ium enumC39779Ium2 = new EnumC39779Ium("USERNAME", 1);
        A04 = enumC39779Ium2;
        EnumC39779Ium enumC39779Ium3 = new EnumC39779Ium("PASSWORD", 2);
        A03 = enumC39779Ium3;
        EnumC39779Ium[] enumC39779IumArr = {enumC39779Ium, enumC39779Ium2, enumC39779Ium3};
        A01 = enumC39779IumArr;
        A00 = AbstractC269016z.A00(enumC39779IumArr);
    }

    public EnumC39779Ium(String str, int i) {
    }

    public static EnumC39779Ium valueOf(String str) {
        return (EnumC39779Ium) Enum.valueOf(EnumC39779Ium.class, str);
    }

    public static EnumC39779Ium[] values() {
        return (EnumC39779Ium[]) A01.clone();
    }
}
