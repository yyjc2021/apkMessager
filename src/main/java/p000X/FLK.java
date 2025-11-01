package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLK[] A01;
    public static final FLK A02;
    public static final FLK A03;
    public final Number type;

    static {
        FLK flk = new FLK(0, "INELIGIBLE", 0);
        A03 = flk;
        FLK flk2 = new FLK(1, "ELIGIBLE", 1);
        A02 = flk2;
        FLK[] flkArr = {flk, flk2};
        A01 = flkArr;
        A00 = AbstractC269016z.A00(flkArr);
    }

    public FLK(Number number, String str, int i) {
        this.type = number;
    }

    public static FLK valueOf(String str) {
        return (FLK) Enum.valueOf(FLK.class, str);
    }

    public static FLK[] values() {
        return (FLK[]) A01.clone();
    }
}
