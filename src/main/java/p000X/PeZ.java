package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeZ[] A01;
    public static final PeZ A02;
    public static final PeZ A03;
    public static final PeZ A04;
    public static final PeZ A05;
    public static final PeZ A06;

    static {
        PeZ peZ = new PeZ("AUTO", 0);
        A02 = peZ;
        PeZ peZ2 = new PeZ("MACRO", 1);
        A06 = peZ2;
        PeZ peZ3 = new PeZ("EXTENDED_DOF", 2);
        A05 = peZ3;
        PeZ peZ4 = new PeZ("CONTINUOUS_PICTURE", 3);
        A03 = peZ4;
        PeZ peZ5 = new PeZ("CONTINUOUS_VIDEO", 4);
        A04 = peZ5;
        PeZ[] peZArr = {peZ, peZ2, peZ3, peZ4, peZ5};
        A01 = peZArr;
        A00 = AbstractC269016z.A00(peZArr);
    }

    public PeZ(String str, int i) {
    }

    public static PeZ valueOf(String str) {
        return (PeZ) Enum.valueOf(PeZ.class, str);
    }

    public static PeZ[] values() {
        return (PeZ[]) A01.clone();
    }
}
