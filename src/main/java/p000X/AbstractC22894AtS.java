package p000X;

import com.facebook.common.dextricks.Constants;

/* renamed from: X.AtS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22894AtS {
    public static final int A00(EnumC22923Atv enumC22923Atv, Integer num, boolean z) {
        int iIntValue = num != null ? num.intValue() : 131073;
        if ((iIntValue & 15) == 1) {
            int iOrdinal = enumC22923Atv.ordinal();
            if (iOrdinal == 1) {
                iIntValue = (iIntValue & (-32769)) | Constants.LOAD_RESULT_WITH_VDEX_ODEX;
            } else if (iOrdinal == 2) {
                iIntValue = (iIntValue | Constants.LOAD_RESULT_PGO) & (-524289);
            }
        }
        return z ? iIntValue & (-131073) : iIntValue;
    }
}
