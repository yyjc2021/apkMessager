package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeX[] A01;
    public static final PeX A02;
    public static final PeX A03;
    public static final PeX A04;
    public static final PeX A05;

    static {
        PeX peX = new PeX("TOUCH_UP", 0);
        A05 = peX;
        PeX peX2 = new PeX("APP_START", 1);
        A02 = peX2;
        PeX peX3 = new PeX("SWIPE", 2);
        A04 = peX3;
        PeX peX4 = new PeX("NONE", 3);
        A03 = peX4;
        PeX[] peXArr = {peX, peX2, peX3, peX4};
        A01 = peXArr;
        A00 = AbstractC269016z.A00(peXArr);
    }

    public PeX(String str, int i) {
    }

    public static PeX valueOf(String str) {
        return (PeX) Enum.valueOf(PeX.class, str);
    }

    public static PeX[] values() {
        return (PeX[]) A01.clone();
    }
}
