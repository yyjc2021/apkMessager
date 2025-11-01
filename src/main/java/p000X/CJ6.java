package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ6[] A01;
    public static final CJ6 A02;
    public static final CJ6 A03;

    static {
        CJ6 cj6 = new CJ6("PHOTO", 0);
        A02 = cj6;
        CJ6 cj62 = new CJ6("VIDEO", 1);
        A03 = cj62;
        CJ6[] cj6Arr = {cj6, cj62, new CJ6("DEFAULT", 2)};
        A01 = cj6Arr;
        A00 = AbstractC269016z.A00(cj6Arr);
    }

    public CJ6(String str, int i) {
    }

    public static CJ6 valueOf(String str) {
        return (CJ6) Enum.valueOf(CJ6.class, str);
    }

    public static CJ6[] values() {
        return (CJ6[]) A01.clone();
    }
}
