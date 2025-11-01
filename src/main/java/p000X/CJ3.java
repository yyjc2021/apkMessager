package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ3[] A01;
    public static final CJ3 A02;
    public static final CJ3 A03;

    static {
        CJ3 cj3 = new CJ3("CUSTOM_REACTIONS_EDITOR", 0);
        A02 = cj3;
        CJ3 cj32 = new CJ3("OVERREACT", 1);
        A03 = cj32;
        CJ3[] cj3Arr = {cj3, cj32};
        A01 = cj3Arr;
        A00 = AbstractC269016z.A00(cj3Arr);
    }

    public CJ3(String str, int i) {
    }

    public static CJ3 valueOf(String str) {
        return (CJ3) Enum.valueOf(CJ3.class, str);
    }

    public static CJ3[] values() {
        return (CJ3[]) A01.clone();
    }
}
