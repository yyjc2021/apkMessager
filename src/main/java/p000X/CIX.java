package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIX[] A01;
    public static final CIX A02;

    static {
        CIX cix = new CIX();
        A02 = cix;
        CIX[] cixArr = {cix};
        A01 = cixArr;
        A00 = AbstractC269016z.A00(cixArr);
    }

    public static CIX valueOf(String str) {
        return (CIX) Enum.valueOf(CIX.class, str);
    }

    public static CIX[] values() {
        return (CIX[]) A01.clone();
    }
}
