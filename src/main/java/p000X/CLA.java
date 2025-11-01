package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLA[] A01;
    public static final CLA A02;
    public static final CLA A03;
    public static final CLA A04;
    public static final CLA A05;
    public final int value;

    static {
        CLA cla = new CLA("DEFAULT", 0, 0);
        A02 = cla;
        CLA cla2 = new CLA("VARIANT_1", 1, 1);
        A03 = cla2;
        CLA cla3 = new CLA("VARIANT_2", 2, 2);
        A04 = cla3;
        CLA cla4 = new CLA("VARIANT_3", 3, 3);
        A05 = cla4;
        CLA[] claArr = {cla, cla2, cla3, cla4};
        A01 = claArr;
        A00 = AbstractC269016z.A00(claArr);
    }

    public CLA(String str, int i, int i2) {
        this.value = i2;
    }

    public static CLA valueOf(String str) {
        return (CLA) Enum.valueOf(CLA.class, str);
    }

    public static CLA[] values() {
        return (CLA[]) A01.clone();
    }
}
