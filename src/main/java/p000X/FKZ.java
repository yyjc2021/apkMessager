package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKZ[] A01;
    public static final FKZ A02;
    public static final FKZ A03;

    static {
        FKZ fkz = new FKZ("CENTER", 0);
        A02 = fkz;
        FKZ fkz2 = new FKZ("TOP", 1);
        A03 = fkz2;
        FKZ[] fkzArr = {fkz, fkz2, new FKZ("LEFT", 2)};
        A01 = fkzArr;
        A00 = AbstractC269016z.A00(fkzArr);
    }

    public FKZ(String str, int i) {
    }

    public static FKZ valueOf(String str) {
        return (FKZ) Enum.valueOf(FKZ.class, str);
    }

    public static FKZ[] values() {
        return (FKZ[]) A01.clone();
    }
}
