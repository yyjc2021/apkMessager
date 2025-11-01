package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PfF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfF[] A01;
    public static final PfF A02;
    public static final PfF A03;
    public static final PfF A04;
    public final String source;

    static {
        PfF pfF = new PfF("STELLA", 0, "Facebook View");
        A04 = pfF;
        PfF pfF2 = new PfF("MILAN", 1, "Merlot");
        A03 = pfF2;
        PfF pfF3 = new PfF("DEFAULT", 2, "default");
        A02 = pfF3;
        PfF[] pfFArr = {pfF, pfF2, pfF3};
        A01 = pfFArr;
        A00 = AbstractC269016z.A00(pfFArr);
    }

    public PfF(String str, int i, String str2) {
        this.source = str2;
    }

    public static PfF valueOf(String str) {
        return (PfF) Enum.valueOf(PfF.class, str);
    }

    public static PfF[] values() {
        return (PfF[]) A01.clone();
    }
}
