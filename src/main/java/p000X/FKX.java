package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKX[] A01;
    public static final FKX A02;
    public static final FKX A03;

    static {
        FKX fkx = new FKX("STORAGE_TOO_LOW", 0);
        A03 = fkx;
        FKX fkx2 = new FKX("DEFAULT", 1);
        A02 = fkx2;
        FKX[] fkxArr = {fkx, fkx2};
        A01 = fkxArr;
        A00 = AbstractC269016z.A00(fkxArr);
    }

    public FKX(String str, int i) {
    }

    public static FKX valueOf(String str) {
        return (FKX) Enum.valueOf(FKX.class, str);
    }

    public static FKX[] values() {
        return (FKX[]) A01.clone();
    }
}
