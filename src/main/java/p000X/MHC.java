package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHC[] A01;
    public static final MHC A02;
    public static final MHC A03;
    public final String value;

    static {
        MHC mhc = new MHC("EXTERNAL_PRODUCT_ID", 0, "EXTERNAL_PRODUCT_ID");
        A02 = mhc;
        MHC mhc2 = new MHC("TIER_ID", 1, "TIER_ID");
        A03 = mhc2;
        MHC[] mhcArr = {mhc, mhc2};
        A01 = mhcArr;
        A00 = AbstractC269016z.A00(mhcArr);
    }

    public MHC(String str, int i, String str2) {
        this.value = str2;
    }

    public static MHC valueOf(String str) {
        return (MHC) Enum.valueOf(MHC.class, str);
    }

    public static MHC[] values() {
        return (MHC[]) A01.clone();
    }
}
