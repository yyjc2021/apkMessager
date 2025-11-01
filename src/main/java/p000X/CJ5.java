package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ5[] A01;
    public static final CJ5 A02;
    public static final CJ5 A03;

    static {
        CJ5 cj5 = new CJ5("OMNI_PICKER", 0);
        A03 = cj5;
        CJ5 cj52 = new CJ5("INVITE_FRIENDS", 1);
        A02 = cj52;
        CJ5[] cj5Arr = {cj5, cj52};
        A01 = cj5Arr;
        A00 = AbstractC269016z.A00(cj5Arr);
    }

    public CJ5(String str, int i) {
    }

    public static CJ5 valueOf(String str) {
        return (CJ5) Enum.valueOf(CJ5.class, str);
    }

    public static CJ5[] values() {
        return (CJ5[]) A01.clone();
    }
}
