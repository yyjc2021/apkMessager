package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Pfg */
/* loaded from: classes10.dex */
public final class EnumC52198Pfg extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52198Pfg[] A01;
    public static final EnumC52198Pfg A02;
    public static final EnumC52198Pfg A03;
    public static final EnumC52198Pfg A04;
    public static final EnumC52198Pfg A05;
    public static final EnumC52198Pfg A06;
    public static final EnumC52198Pfg A07;
    public static final EnumC52198Pfg A08;
    public final int intValue;

    static {
        EnumC52198Pfg enumC52198Pfg = new EnumC52198Pfg("INITIAL", 0, 0);
        A05 = enumC52198Pfg;
        EnumC52198Pfg enumC52198Pfg2 = new EnumC52198Pfg("ABS_LAYOUT", 1, 1);
        A02 = enumC52198Pfg2;
        EnumC52198Pfg enumC52198Pfg3 = new EnumC52198Pfg("STRETCH", 2, 2);
        A08 = enumC52198Pfg3;
        EnumC52198Pfg enumC52198Pfg4 = new EnumC52198Pfg("MULTILINE_STRETCH", 3, 3);
        A07 = enumC52198Pfg4;
        EnumC52198Pfg enumC52198Pfg5 = new EnumC52198Pfg("FLEX_LAYOUT", 4, 4);
        A04 = enumC52198Pfg5;
        EnumC52198Pfg enumC52198Pfg6 = new EnumC52198Pfg("MEASURE", 5, 5);
        A06 = enumC52198Pfg6;
        EnumC52198Pfg enumC52198Pfg7 = new EnumC52198Pfg("ABS_MEASURE", 6, 6);
        A03 = enumC52198Pfg7;
        EnumC52198Pfg[] enumC52198PfgArr = {enumC52198Pfg, enumC52198Pfg2, enumC52198Pfg3, enumC52198Pfg4, enumC52198Pfg5, enumC52198Pfg6, enumC52198Pfg7, new EnumC52198Pfg("FLEX_MEASURE", 7, 7)};
        A01 = enumC52198PfgArr;
        A00 = AbstractC269016z.A00(enumC52198PfgArr);
    }

    public EnumC52198Pfg(String str, int i, int i2) {
        super(str, i);
        this.intValue = i2;
    }

    public static EnumC52198Pfg valueOf(String str) {
        return (EnumC52198Pfg) Enum.valueOf(EnumC52198Pfg.class, str);
    }

    public static EnumC52198Pfg[] values() {
        return (EnumC52198Pfg[]) A01.clone();
    }
}
