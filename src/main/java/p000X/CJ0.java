package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ0[] A01;
    public static final CJ0 A02;
    public static final CJ0 A03;

    static {
        CJ0 cj0 = new CJ0("SIGNAL", 0);
        A03 = cj0;
        CJ0 cj02 = new CJ0("MINOS", 1);
        A02 = cj02;
        CJ0[] cj0Arr = {cj0, cj02};
        A01 = cj0Arr;
        A00 = AbstractC269016z.A00(cj0Arr);
    }

    public CJ0(String str, int i) {
    }

    public static CJ0 valueOf(String str) {
        return (CJ0) Enum.valueOf(CJ0.class, str);
    }

    public static CJ0[] values() {
        return (CJ0[]) A01.clone();
    }
}
