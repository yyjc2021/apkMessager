package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LBS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ LBS[] A01;
    public static final LBS A02;
    public static final LBS A03;
    public static final LBS A04;

    static {
        LBS lbs = new LBS("INIT", 0);
        A04 = lbs;
        LBS lbs2 = new LBS("DOWNLOADED", 1);
        A02 = lbs2;
        LBS lbs3 = new LBS("ERROR", 2);
        A03 = lbs3;
        LBS[] lbsArr = {lbs, lbs2, lbs3};
        A01 = lbsArr;
        A00 = AbstractC269016z.A00(lbsArr);
    }

    public LBS(String str, int i) {
    }

    public static LBS valueOf(String str) {
        return (LBS) Enum.valueOf(LBS.class, str);
    }

    public static LBS[] values() {
        return (LBS[]) A01.clone();
    }
}
