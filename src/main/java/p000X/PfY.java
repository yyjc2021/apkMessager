package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PfY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfY[] A01;
    public static final PfY A02;
    public static final PfY A03;
    public static final PfY A04;
    public static final PfY A05;
    public static final PfY A06;
    public static final PfY A07;
    public final int rawValue;

    static {
        PfY pfY = new PfY("SUCCESS", 0, 0);
        A07 = pfY;
        PfY pfY2 = new PfY("BUFFER_TOO_SMALL", 1, 1);
        A02 = pfY2;
        PfY pfY3 = new PfY("FRAME_INCOMPLETE", 2, 2);
        A04 = pfY3;
        PfY pfY4 = new PfY("FRAME_INVALID", 3, 3);
        A05 = pfY4;
        PfY pfY5 = new PfY("SIGNATURE_INVALID", 4, 4);
        A06 = pfY5;
        PfY pfY6 = new PfY("FAILED", 5, 5);
        A03 = pfY6;
        PfY[] pfYArr = {pfY, pfY2, pfY3, pfY4, pfY5, pfY6};
        A01 = pfYArr;
        A00 = AbstractC269016z.A00(pfYArr);
    }

    public PfY(String str, int i, int i2) {
        this.rawValue = i2;
    }

    public static PfY valueOf(String str) {
        return (PfY) Enum.valueOf(PfY.class, str);
    }

    public static PfY[] values() {
        return (PfY[]) A01.clone();
    }
}
