package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CL1[] A01;
    public static final CL1 A02;
    public static final CL1 A03;
    public static final CL1 A04;
    public final String text;

    static {
        CL1 cl1 = new CL1("RECENT_EMOJIS", 0, "recent_emojis");
        A02 = cl1;
        CL1 cl12 = new CL1("YOUR_REACTIONS", 1, "your_reactions");
        A04 = cl12;
        CL1 cl13 = new CL1("REGULAR", 2, "regular");
        A03 = cl13;
        CL1[] cl1Arr = {cl1, cl12, cl13};
        A01 = cl1Arr;
        A00 = AbstractC269016z.A00(cl1Arr);
    }

    public CL1(String str, int i, String str2) {
        this.text = str2;
    }

    public static CL1 valueOf(String str) {
        return (CL1) Enum.valueOf(CL1.class, str);
    }

    public static CL1[] values() {
        return (CL1[]) A01.clone();
    }
}
