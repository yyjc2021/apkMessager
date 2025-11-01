package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class HVR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ HVR[] A01;
    public static final HVR A02;
    public static final HVR A03;
    public static final HVR A04;
    public static final HVR A05;
    public final int value;

    static {
        HVR hvr = new HVR("ON", 0, 0);
        A04 = hvr;
        HVR hvr2 = new HVR("OFF", 1, 1);
        A03 = hvr2;
        HVR hvr3 = new HVR("WIFI_ONLY", 2, 2);
        A05 = hvr3;
        HVR hvr4 = new HVR("DEFAULT", 3, 3);
        A02 = hvr4;
        HVR[] hvrArr = {hvr, hvr2, hvr3, hvr4};
        A01 = hvrArr;
        A00 = AbstractC269016z.A00(hvrArr);
    }

    public HVR(String str, int i, int i2) {
        this.value = i2;
    }

    public static HVR valueOf(String str) {
        return (HVR) Enum.valueOf(HVR.class, str);
    }

    public static HVR[] values() {
        return (HVR[]) A01.clone();
    }
}
