package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COC implements E6B {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COC[] A01;
    public static final COC A02;
    public static final COC A03;

    static {
        COC coc = new COC("LOADING", 0);
        A03 = coc;
        COC coc2 = new COC("ERROR", 1);
        A02 = coc2;
        COC[] cocArr = {coc, coc2};
        A01 = cocArr;
        A00 = AbstractC269016z.A00(cocArr);
    }

    public COC(String str, int i) {
    }

    public static COC valueOf(String str) {
        return (COC) Enum.valueOf(COC.class, str);
    }

    public static COC[] values() {
        return (COC[]) A01.clone();
    }
}
