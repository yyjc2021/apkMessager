package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39792Iuz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39792Iuz[] A01;
    public static final EnumC39792Iuz A02;
    public static final EnumC39792Iuz A03;
    public static final EnumC39792Iuz A04;
    public static final EnumC39792Iuz A05;

    static {
        EnumC39792Iuz enumC39792Iuz = new EnumC39792Iuz("LEVEL_1", 0);
        A02 = enumC39792Iuz;
        EnumC39792Iuz enumC39792Iuz2 = new EnumC39792Iuz("LEVEL_2", 1);
        A03 = enumC39792Iuz2;
        EnumC39792Iuz enumC39792Iuz3 = new EnumC39792Iuz("LEVEL_3", 2);
        A04 = enumC39792Iuz3;
        EnumC39792Iuz enumC39792Iuz4 = new EnumC39792Iuz("LEVEL_4", 3);
        A05 = enumC39792Iuz4;
        EnumC39792Iuz[] enumC39792IuzArr = {enumC39792Iuz, enumC39792Iuz2, enumC39792Iuz3, enumC39792Iuz4};
        A01 = enumC39792IuzArr;
        A00 = AbstractC269016z.A00(enumC39792IuzArr);
    }

    public EnumC39792Iuz(String str, int i) {
    }

    public static EnumC39792Iuz valueOf(String str) {
        return (EnumC39792Iuz) Enum.valueOf(EnumC39792Iuz.class, str);
    }

    public static EnumC39792Iuz[] values() {
        return (EnumC39792Iuz[]) A01.clone();
    }
}
