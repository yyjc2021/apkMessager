package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ4[] A01;
    public static final CJ4 A02;
    public static final CJ4 A03;

    static {
        CJ4 cj4 = new CJ4("DEFAULT", 0);
        A02 = cj4;
        CJ4 cj42 = new CJ4("PENDING_JOINER", 1);
        A03 = cj42;
        CJ4[] cj4Arr = {cj4, cj42};
        A01 = cj4Arr;
        A00 = AbstractC269016z.A00(cj4Arr);
    }

    public CJ4(String str, int i) {
    }

    public static CJ4 valueOf(String str) {
        return (CJ4) Enum.valueOf(CJ4.class, str);
    }

    public static CJ4[] values() {
        return (CJ4[]) A01.clone();
    }
}
