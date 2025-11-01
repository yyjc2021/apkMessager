package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIW[] A01;
    public static final CIW A02;

    static {
        CIW ciw = new CIW();
        A02 = ciw;
        CIW[] ciwArr = {ciw};
        A01 = ciwArr;
        A00 = AbstractC269016z.A00(ciwArr);
    }

    public static CIW valueOf(String str) {
        return (CIW) Enum.valueOf(CIW.class, str);
    }

    public static CIW[] values() {
        return (CIW[]) A01.clone();
    }
}
