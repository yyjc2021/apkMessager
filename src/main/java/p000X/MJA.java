package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MJA {
    public static final MJA[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ MJA[] A02;
    public static final MJA A03;
    public static final MJA A04;
    public static final MJA A05;
    public static final MJA A06;
    public static final MJA A07;
    public final String value;

    static {
        MJA mja = new MJA("STATIC", 0, "static");
        A07 = mja;
        MJA mja2 = new MJA("ANIMATED", 1, "animated");
        A03 = mja2;
        MJA mja3 = new MJA("ANIMATED_WHILE_LOADING", 2, "animated_while_loading");
        A05 = mja3;
        MJA mja4 = new MJA("ANIMATED_WHILE_LOADED", 3, "animated_while_loaded");
        A04 = mja4;
        MJA mja5 = new MJA("DISABLED", 4, "disabled");
        A06 = mja5;
        MJA[] mjaArr = {mja, mja2, mja3, mja4, mja5};
        A02 = mjaArr;
        C268916y c268916yA00 = AbstractC269016z.A00(mjaArr);
        A01 = c268916yA00;
        A00 = (MJA[]) c268916yA00.toArray(new MJA[0]);
    }

    public MJA(String str, int i, String str2) {
        this.value = str2;
    }

    public static MJA valueOf(String str) {
        return (MJA) Enum.valueOf(MJA.class, str);
    }

    public static MJA[] values() {
        return (MJA[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
