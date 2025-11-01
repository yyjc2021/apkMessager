package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pds {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pds[] A01;
    public static final Pds A02;
    public static final Pds A03;

    static {
        Pds pds = new Pds("SHORTEST", 0);
        A03 = pds;
        Pds pds2 = new Pds("LONGEST", 1);
        A02 = pds2;
        Pds[] pdsArr = {pds, pds2, new Pds("NOT_SET", 2)};
        A01 = pdsArr;
        A00 = AbstractC269016z.A00(pdsArr);
    }

    public Pds(String str, int i) {
    }

    public static Pds valueOf(String str) {
        return (Pds) Enum.valueOf(Pds.class, str);
    }

    public static Pds[] values() {
        return (Pds[]) A01.clone();
    }
}
