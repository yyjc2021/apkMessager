package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CL0[] A01;
    public static final CL0 A02;
    public static final CL0 A03;
    public static final CL0 A04;
    public final int index;

    static {
        CL0 cl0 = new CL0("NO_STICKER", 0, 0);
        A02 = cl0;
        CL0 cl02 = new CL0("SMALL_WHITE_BACKGROUND", 1, 1);
        A04 = cl02;
        CL0 cl03 = new CL0("SMALL_BLACK_BACKGROUND", 2, 2);
        A03 = cl03;
        CL0[] cl0Arr = {cl0, cl02, cl03, new CL0("LARGE_TRANSPARENT_BACKGROUND", 3, 3)};
        A01 = cl0Arr;
        A00 = AbstractC269016z.A00(cl0Arr);
    }

    public CL0(String str, int i, int i2) {
        this.index = i2;
    }

    public static CL0 valueOf(String str) {
        return (CL0) Enum.valueOf(CL0.class, str);
    }

    public static CL0[] values() {
        return (CL0[]) A01.clone();
    }
}
