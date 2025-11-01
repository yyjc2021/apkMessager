package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIr[] A01;
    public static final CIr A02;
    public static final CIr A03;

    static {
        CIr cIr = new CIr("FleetMigrationEbOn", 0);
        A03 = cIr;
        CIr cIr2 = new CIr("FleetMigrationEbOff", 1);
        A02 = cIr2;
        CIr[] cIrArr = {cIr, cIr2};
        A01 = cIrArr;
        A00 = AbstractC269016z.A00(cIrArr);
    }

    public CIr(String str, int i) {
    }

    public static CIr valueOf(String str) {
        return (CIr) Enum.valueOf(CIr.class, str);
    }

    public static CIr[] values() {
        return (CIr[]) A01.clone();
    }
}
