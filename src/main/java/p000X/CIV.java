package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIV[] A01;
    public static final CIV A02;

    static {
        CIV civ = new CIV("SETTINGS", 0);
        A02 = civ;
        CIV[] civArr = {civ, new CIV("HIDE", 1)};
        A01 = civArr;
        A00 = AbstractC269016z.A00(civArr);
    }

    public CIV(String str, int i) {
    }

    public static CIV valueOf(String str) {
        return (CIV) Enum.valueOf(CIV.class, str);
    }

    public static CIV[] values() {
        return (CIV[]) A01.clone();
    }
}
