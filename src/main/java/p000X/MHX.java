package p000X;

import com.facebook.orca.R$style.C01942;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHX[] A01;
    public static final MHX A02;
    public static final MHX A03;
    public static final MHX A04;
    public static final MHX A05;
    public final int styleRes;

    static {
        MHX mhx = new MHX("DARK", 0, C01942._name_removed__res_0x7f1f01b9);
        A02 = mhx;
        MHX mhx2 = new MHX("DARK_NEXT", 1, C01942._name_removed__res_0x7f1f01b8);
        A03 = mhx2;
        MHX mhx3 = new MHX("DEFAULT", 2, C01942._name_removed__res_0x7f1f01ba);
        A04 = mhx3;
        MHX mhx4 = new MHX("NEXT", 3, C01942._name_removed__res_0x7f1f01bb);
        A05 = mhx4;
        MHX[] mhxArr = {mhx, mhx2, mhx3, mhx4};
        A01 = mhxArr;
        A00 = AbstractC269016z.A00(mhxArr);
    }

    public MHX(String str, int i, int i2) {
        this.styleRes = i2;
    }

    public static MHX valueOf(String str) {
        return (MHX) Enum.valueOf(MHX.class, str);
    }

    public static MHX[] values() {
        return (MHX[]) A01.clone();
    }
}
