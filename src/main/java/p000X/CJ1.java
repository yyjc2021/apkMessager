package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ1[] A01;
    public static final CJ1 A02;
    public static final CJ1 A03;

    static {
        CJ1 cj1 = new CJ1("MEDIA_STACK", 0);
        A02 = cj1;
        CJ1 cj12 = new CJ1("PROMPT_CARD", 1);
        A03 = cj12;
        CJ1[] cj1Arr = {cj1, cj12};
        A01 = cj1Arr;
        A00 = AbstractC269016z.A00(cj1Arr);
    }

    public CJ1(String str, int i) {
    }

    public static CJ1 valueOf(String str) {
        return (CJ1) Enum.valueOf(CJ1.class, str);
    }

    public static CJ1[] values() {
        return (CJ1[]) A01.clone();
    }
}
