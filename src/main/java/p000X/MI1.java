package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MI1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI1[] A01;
    public static final MI1 A02;
    public static final MI1 A03;
    public static final MI1 A04;
    public static final MI1 A05;
    public final float headerTopMargin;
    public final float layoutTopMargin;

    static {
        MI1 mi1 = new MI1("EMPTY", 0.0f, 0.0f, 0);
        A04 = mi1;
        MI1 mi12 = new MI1("FULL_SCREEN", 0.0f, 0.0f, 1);
        A05 = mi12;
        MI1 mi13 = new MI1("BOTTOM_SHEET", 16.0f, 0.0f, 2);
        A02 = mi13;
        MI1 mi14 = new MI1("BOTTOM_SHEET_EDGE2EDGE", 0.0f, 16.0f, 3);
        A03 = mi14;
        MI1[] mi1Arr = {mi1, mi12, mi13, mi14};
        A01 = mi1Arr;
        A00 = AbstractC269016z.A00(mi1Arr);
    }

    public MI1(String str, float f, float f2, int i) {
        this.layoutTopMargin = f;
        this.headerTopMargin = f2;
    }

    public static MI1 valueOf(String str) {
        return (MI1) Enum.valueOf(MI1.class, str);
    }

    public static MI1[] values() {
        return (MI1[]) A01.clone();
    }
}
