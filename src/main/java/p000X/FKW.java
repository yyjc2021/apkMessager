package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKW[] A01;
    public static final FKW A02;
    public static final FKW A03;

    static {
        FKW fkw = new FKW("ALL_BLOCK_PEOPLE", 0);
        A02 = fkw;
        FKW fkw2 = new FKW("THIRD_PARTY_BLOCK_PEOPLE", 1);
        A03 = fkw2;
        FKW[] fkwArr = {fkw, fkw2};
        A01 = fkwArr;
        A00 = AbstractC269016z.A00(fkwArr);
    }

    public FKW(String str, int i) {
    }

    public static FKW valueOf(String str) {
        return (FKW) Enum.valueOf(FKW.class, str);
    }

    public static FKW[] values() {
        return (FKW[]) A01.clone();
    }
}
