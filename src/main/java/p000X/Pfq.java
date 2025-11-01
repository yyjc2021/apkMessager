package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pfq {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pfq[] A01;
    public static final Pfq A02;
    public static final Pfq A03;
    public static final Pfq A04;
    public static final Pfq A05;
    public static final Pfq A06;
    public static final Pfq A07;
    public static final Pfq A08;
    public static final Pfq A09;
    public static final Pfq A0A;
    public static final Pfq A0B;
    public static final Pfq A0C;
    public static final Pfq A0D;
    public static final Pfq A0E;
    public static final Pfq A0F;
    public static final Pfq A0G;
    public final String shortName;

    static {
        Pfq pfq = new Pfq("BYPASS", 0, "bypass");
        A05 = pfq;
        Pfq pfq2 = new Pfq("CURRENT", 1, "current");
        A07 = pfq2;
        Pfq pfq3 = new Pfq("CELL", 2, "cell");
        A06 = pfq3;
        Pfq pfq4 = new Pfq("WIFI_AS_CELL", 3, "wifiascell");
        A0G = pfq4;
        Pfq pfq5 = new Pfq("AVOID_ON_CELL", 4, "avoidoncell");
        A03 = pfq5;
        Pfq pfq6 = new Pfq("AVOID_ON_CELL_DATASAVER", 5, "avoidoncelldatasaver");
        A04 = pfq6;
        Pfq pfq7 = new Pfq("INLINE", 6, "inline");
        A0C = pfq7;
        Pfq pfq8 = new Pfq("SCREEN_WIDTH", 7, "screen");
        A0F = pfq8;
        Pfq pfq9 = new Pfq("MAX_FORMAT_WIDTH", 8, "maxformat");
        A0D = pfq9;
        Pfq pfq10 = new Pfq("MAX_PREFETCH_WIDTH", 9, "maxprefetch");
        A0E = pfq10;
        Pfq pfq11 = new Pfq("FORCE_CURRENT_DROP_FRAME", 10, "dfcurr");
        A0B = pfq11;
        Pfq pfq12 = new Pfq("DROP_FRAME_MIN_WATCHABLE", 11, "dfminmos");
        A08 = pfq12;
        Pfq pfq13 = new Pfq("FLOOR_RAISED", 12, "floorraised");
        A0A = pfq13;
        Pfq pfq14 = new Pfq("DROP_FRAME_MIN_WIDTH_MUTLIPLIER", 13, "dfmul");
        A09 = pfq14;
        Pfq pfq15 = new Pfq("AVOID_ON_ABR", 14, "avoidonabr");
        A02 = pfq15;
        Pfq[] pfqArr = {pfq, pfq2, pfq3, pfq4, pfq5, pfq6, pfq7, pfq8, pfq9, pfq10, pfq11, pfq12, pfq13, pfq14, pfq15, new Pfq("PASSTHROUGH", 15, "pst")};
        A01 = pfqArr;
        A00 = AbstractC269016z.A00(pfqArr);
    }

    public Pfq(String str, int i, String str2) {
        this.shortName = str2;
    }

    public static Pfq valueOf(String str) {
        return (Pfq) Enum.valueOf(Pfq.class, str);
    }

    public static Pfq[] values() {
        return (Pfq[]) A01.clone();
    }
}
