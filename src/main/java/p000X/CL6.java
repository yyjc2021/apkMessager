package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL6 {
    public static final CL6 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ CL6[] A02;
    public static final CL6 A03;
    public static final CL6 A04;
    public static final CL6 A05;
    public final int intValue;

    static {
        CL6 cl6 = new CL6("AUTO_JOIN", 0, 0);
        A03 = cl6;
        CL6 cl62 = new CL6("CHANNEL_LIST", 1, 1);
        A04 = cl62;
        CL6 cl63 = new CL6("JOIN_INTERSTITIAL", 2, 2);
        A05 = cl63;
        CL6[] cl6Arr = {cl6, cl62, cl63};
        A02 = cl6Arr;
        A01 = AbstractC269016z.A00(cl6Arr);
        A00 = cl6;
    }

    public CL6(String str, int i, int i2) {
        this.intValue = i2;
    }

    public static CL6 valueOf(String str) {
        return (CL6) Enum.valueOf(CL6.class, str);
    }

    public static CL6[] values() {
        return (CL6[]) A02.clone();
    }
}
