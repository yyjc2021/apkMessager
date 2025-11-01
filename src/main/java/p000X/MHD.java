package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHD[] A01;
    public static final MHD A02;
    public static final MHD A03;
    public final Number type;

    static {
        MHD mhd = new MHD(0, "NEW", 0);
        A02 = mhd;
        MHD mhd2 = new MHD(1, "REUSED", 1);
        A03 = mhd2;
        MHD[] mhdArr = {mhd, mhd2};
        A01 = mhdArr;
        A00 = AbstractC269016z.A00(mhdArr);
    }

    public MHD(Number number, String str, int i) {
        this.type = number;
    }

    public static MHD valueOf(String str) {
        return (MHD) Enum.valueOf(MHD.class, str);
    }

    public static MHD[] values() {
        return (MHD[]) A01.clone();
    }
}
