package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKL[] A01;
    public static final FKL A02;
    public static final FKL A03;

    static {
        FKL fkl = new FKL("NOT_ACTIVE", 0);
        A03 = fkl;
        FKL fkl2 = new FKL("ACTIVE", 1);
        A02 = fkl2;
        FKL[] fklArr = {fkl, fkl2};
        A01 = fklArr;
        A00 = AbstractC269016z.A00(fklArr);
    }

    public FKL(String str, int i) {
    }

    public static FKL valueOf(String str) {
        return (FKL) Enum.valueOf(FKL.class, str);
    }

    public static FKL[] values() {
        return (FKL[]) A01.clone();
    }
}
