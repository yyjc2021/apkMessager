package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKY[] A01;
    public static final FKY A02;
    public static final FKY A03;

    static {
        FKY fky = new FKY("EVEN_WIDTH", 0);
        A03 = fky;
        FKY fky2 = new FKY("CENTERED", 1);
        A02 = fky2;
        FKY[] fkyArr = {fky, fky2};
        A01 = fkyArr;
        A00 = AbstractC269016z.A00(fkyArr);
    }

    public FKY(String str, int i) {
    }

    public static FKY valueOf(String str) {
        return (FKY) Enum.valueOf(FKY.class, str);
    }

    public static FKY[] values() {
        return (FKY[]) A01.clone();
    }
}
