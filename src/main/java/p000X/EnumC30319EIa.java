package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.EIa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC30319EIa {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC30319EIa[] A01;
    public static final EnumC30319EIa A02;
    public static final EnumC30319EIa A03;
    public static final EnumC30319EIa A04;
    public static final EnumC30319EIa A05;

    static {
        EnumC30319EIa enumC30319EIa = new EnumC30319EIa("SKIP", 0);
        A05 = enumC30319EIa;
        EnumC30319EIa enumC30319EIa2 = new EnumC30319EIa("CURRENT", 1);
        A02 = enumC30319EIa2;
        EnumC30319EIa enumC30319EIa3 = new EnumC30319EIa("NEXT", 2);
        A03 = enumC30319EIa3;
        EnumC30319EIa enumC30319EIa4 = new EnumC30319EIa("PREVIOUS", 3);
        A04 = enumC30319EIa4;
        EnumC30319EIa[] enumC30319EIaArr = {enumC30319EIa, enumC30319EIa2, enumC30319EIa3, enumC30319EIa4};
        A01 = enumC30319EIaArr;
        A00 = AbstractC269016z.A00(enumC30319EIaArr);
    }

    public EnumC30319EIa(String str, int i) {
    }

    public static EnumC30319EIa valueOf(String str) {
        return (EnumC30319EIa) Enum.valueOf(EnumC30319EIa.class, str);
    }

    public static EnumC30319EIa[] values() {
        return (EnumC30319EIa[]) A01.clone();
    }
}
