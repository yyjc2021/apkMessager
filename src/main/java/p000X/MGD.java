package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGD[] A01;
    public static final MGD A02;
    public static final MGD A03;
    public static final MGD A04;
    public static final MGD A05;

    static {
        MGD mgd = new MGD("G2", 0);
        A02 = mgd;
        MGD mgd2 = new MGD("G3", 1);
        A03 = mgd2;
        MGD mgd3 = new MGD("G4", 2);
        A04 = mgd3;
        MGD mgd4 = new MGD("OtherMobile", 3);
        A05 = mgd4;
        MGD[] mgdArr = {mgd, mgd2, mgd3, mgd4};
        A01 = mgdArr;
        A00 = AbstractC269016z.A00(mgdArr);
    }

    public MGD(String str, int i) {
    }

    public static MGD valueOf(String str) {
        return (MGD) Enum.valueOf(MGD.class, str);
    }

    public static MGD[] values() {
        return (MGD[]) A01.clone();
    }
}
