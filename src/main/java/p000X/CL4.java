package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CL4[] A01;
    public static final CL4 A02;
    public static final CL4 A03;
    public static final CL4 A04;
    public static final CL4 A05;
    public final int frequency;

    static {
        CL4 cl4 = new CL4("NONE", 0, 0);
        A04 = cl4;
        CL4 cl42 = new CL4("DAILY", 1, 1);
        A02 = cl42;
        CL4 cl43 = new CL4("WEEKLY", 2, 7);
        A05 = cl43;
        CL4 cl44 = new CL4("MONTHLY", 3, 30);
        A03 = cl44;
        CL4[] cl4Arr = {cl4, cl42, cl43, cl44};
        A01 = cl4Arr;
        A00 = AbstractC269016z.A00(cl4Arr);
    }

    public CL4(String str, int i, int i2) {
        this.frequency = i2;
    }

    public static CL4 valueOf(String str) {
        return (CL4) Enum.valueOf(CL4.class, str);
    }

    public static CL4[] values() {
        return (CL4[]) A01.clone();
    }
}
