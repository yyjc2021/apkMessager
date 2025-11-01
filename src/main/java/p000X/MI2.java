package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MI2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI2[] A01;
    public static final MI2 A02;
    public static final MI2 A03;
    public static final MI2 A04;
    public static final MI2 A05;
    public static final MI2 A06;
    public static final MI2 A07;
    public final long epsilon;
    public final long numSecondsAgo;

    static {
        MI2 mi2 = new MI2("RECENT", 0, 0L, 604800L);
        A03 = mi2;
        MI2 mi22 = new MI2("RECENT_TWO_YEARS", 1, 0L, 63072000L);
        A04 = mi22;
        MI2 mi23 = new MI2("THREE_MONTHS_AGO", 2, 7776000L, 604800L);
        A06 = mi23;
        MI2 mi24 = new MI2("SIX_MONTHS_AGO", 3, 15552000L, 604800L);
        A05 = mi24;
        MI2 mi25 = new MI2("ONE_YEAR_AGO", 4, 31536000L, 604800L);
        A02 = mi25;
        MI2 mi26 = new MI2("TWO_YEAR_AGO", 5, 63072000L, 604800L);
        A07 = mi26;
        MI2[] mi2Arr = {mi2, mi22, mi23, mi24, mi25, mi26, new MI2("THREE_YEAR_AGO", 6, 94608000L, 604800L)};
        A01 = mi2Arr;
        A00 = AbstractC269016z.A00(mi2Arr);
    }

    public MI2(String str, int i, long j, long j2) {
        this.numSecondsAgo = j;
        this.epsilon = j2;
    }

    public static MI2 valueOf(String str) {
        return (MI2) Enum.valueOf(MI2.class, str);
    }

    public static MI2[] values() {
        return (MI2[]) A01.clone();
    }
}
