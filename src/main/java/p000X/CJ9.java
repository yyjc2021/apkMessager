package p000X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ9[] A01;

    @Deprecated(message = "Transparent backgrounds are preferred for NUX screens for compatibility with gradient backgrounds.", replaceWith = @ReplaceWith(expression = "BackgroundMode.TRANSPARENT", imports = {}))
    public static final CJ9 A02;
    public static final CJ9 A03;

    static {
        CJ9 cj9 = new CJ9("SURFACE", 0);
        A02 = cj9;
        CJ9 cj92 = new CJ9("TRANSPARENT", 1);
        A03 = cj92;
        CJ9[] cj9Arr = {cj9, cj92};
        A01 = cj9Arr;
        A00 = AbstractC269016z.A00(cj9Arr);
    }

    public CJ9(String str, int i) {
    }

    public static CJ9 valueOf(String str) {
        return (CJ9) Enum.valueOf(CJ9.class, str);
    }

    public static CJ9[] values() {
        return (CJ9[]) A01.clone();
    }
}
