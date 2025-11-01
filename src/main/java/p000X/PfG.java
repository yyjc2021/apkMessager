package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes10.dex */
public final class PfG extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfG[] A01;
    public static final PfG A02;
    public static final PfG A03;
    public static final PfG A04;
    public final int value;

    static {
        PfG pfG = new PfG("Audio", 0, 1);
        A02 = pfG;
        PfG pfG2 = new PfG("Video", 1, 2);
        A04 = pfG2;
        PfG pfG3 = new PfG("Mixed", 2, 3);
        A03 = pfG3;
        PfG[] pfGArr = {pfG, pfG2, pfG3};
        A01 = pfGArr;
        A00 = AbstractC269016z.A00(pfGArr);
    }

    public PfG(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static PfG valueOf(String str) {
        return (PfG) Enum.valueOf(PfG.class, str);
    }

    public static PfG[] values() {
        return (PfG[]) A01.clone();
    }
}
