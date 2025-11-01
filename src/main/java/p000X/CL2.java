package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CL2[] A01;
    public static final CL2 A02;
    public static final CL2 A03;
    public static final CL2 A04;
    public static final CL2 A05;
    public final int decisionVal;

    static {
        CL2 cl2 = new CL2("FAILURE", 0, -1);
        A03 = cl2;
        CL2 cl22 = new CL2("NO_DECISION_MADE", 1, 0);
        A05 = cl22;
        CL2 cl23 = new CL2("BACKUP_CREATED", 2, 1);
        A02 = cl23;
        CL2 cl24 = new CL2("LOCAL_DEVICE_ONLY", 3, 2);
        A04 = cl24;
        CL2[] cl2Arr = {cl2, cl22, cl23, cl24};
        A01 = cl2Arr;
        A00 = AbstractC269016z.A00(cl2Arr);
    }

    public CL2(String str, int i, int i2) {
        this.decisionVal = i2;
    }

    public static CL2 valueOf(String str) {
        return (CL2) Enum.valueOf(CL2.class, str);
    }

    public static CL2[] values() {
        return (CL2[]) A01.clone();
    }
}
