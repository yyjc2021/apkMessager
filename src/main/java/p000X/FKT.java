package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKT[] A01;
    public static final FKT A02;
    public static final FKT A03;

    static {
        FKT fkt = new FKT("PENDING", 0);
        A02 = fkt;
        FKT fkt2 = new FKT("PUBLISHED", 1);
        A03 = fkt2;
        FKT[] fktArr = {fkt, fkt2};
        A01 = fktArr;
        A00 = AbstractC269016z.A00(fktArr);
    }

    public FKT(String str, int i) {
    }

    public static FKT valueOf(String str) {
        return (FKT) Enum.valueOf(FKT.class, str);
    }

    public static FKT[] values() {
        return (FKT[]) A01.clone();
    }
}
