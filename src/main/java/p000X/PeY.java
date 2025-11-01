package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeY[] A01;
    public static final PeY A02;
    public static final PeY A03;
    public static final PeY A04;
    public static final PeY A05;
    public static final PeY A06;

    static {
        PeY peY = new PeY("OFF", 0);
        A03 = peY;
        PeY peY2 = new PeY("AUTO", 1);
        A02 = peY2;
        PeY peY3 = new PeY("ON", 2);
        A04 = peY3;
        PeY peY4 = new PeY("TORCH", 3);
        A06 = peY4;
        PeY peY5 = new PeY("SOFTWARE_ON", 4);
        A05 = peY5;
        PeY[] peYArr = {peY, peY2, peY3, peY4, peY5};
        A01 = peYArr;
        A00 = AbstractC269016z.A00(peYArr);
    }

    public PeY(String str, int i) {
    }

    public static PeY valueOf(String str) {
        return (PeY) Enum.valueOf(PeY.class, str);
    }

    public static PeY[] values() {
        return (PeY[]) A01.clone();
    }
}
