package p000X;

import android.util.SparseIntArray;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R$style.C01942;
import kotlin.Deprecated;

@Deprecated(message = "Please use FDSButton instead.")
/* renamed from: X.JjT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41551JjT {
    public static SparseIntArray A00;
    public static SparseIntArray A01;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A00 = sparseIntArray;
        sparseIntArray.append(1, C01942._name_removed__res_0x7f1f018c);
        A00.append(2, C01942._name_removed__res_0x7f1f018a);
        A00.append(8, C01942._name_removed__res_0x7f1f018b);
        A00.append(4, C01942._name_removed__res_0x7f1f0189);
        A00.append(256, C01942._name_removed__res_0x7f1f018d);
        A00.append(1024, C01942._name_removed__res_0x7f1f0192);
        A00.append(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH, C01942._name_removed__res_0x7f1f0194);
        A00.append(4096, C01942._name_removed__res_0x7f1f0197);
        A00.append(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, C01942._name_removed__res_0x7f1f0199);
        A00.append(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, C01942._name_removed__res_0x7f1f019b);
        A00.append(Constants.LOAD_RESULT_PGO, C01942._name_removed__res_0x7f1f019c);
        A00.append(65536, C01942._name_removed__res_0x7f1f018e);
        A00.append(131072, C01942._name_removed__res_0x7f1f0190);
        A00.append(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, C01942._name_removed__res_0x7f1f0193);
        A00.append(Constants.LOAD_RESULT_WITH_VDEX_ODEX, C01942._name_removed__res_0x7f1f0195);
        A00.append(Constants.LOAD_RESULT_NEED_REOPTIMIZATION, C01942._name_removed__res_0x7f1f0198);
        A00.append(2097152, C01942._name_removed__res_0x7f1f019a);
        A00.append(4194304, C01942._name_removed__res_0x7f1f019d);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        A01 = sparseIntArray2;
        sparseIntArray2.append(1, C01942._name_removed__res_0x7f1f01ae);
        A01.append(2, C01942._name_removed__res_0x7f1f01ad);
        A01.append(4, C01942._name_removed__res_0x7f1f01ac);
        A01.append(1024, C01942._name_removed__res_0x7f1f01b0);
        A01.append(4096, C01942._name_removed__res_0x7f1f01b2);
        A01.append(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, C01942._name_removed__res_0x7f1f01b1);
        A01.append(Constants.LOAD_RESULT_NEED_REOPTIMIZATION, C01942._name_removed__res_0x7f1f01b3);
    }

    public static final int[] A00(SparseIntArray sparseIntArray, int i) {
        int i2;
        int i3 = i & 16776960;
        if (i3 == 256 || i3 == 512 || i3 == 1024 || i3 == 2048 || i3 == 4096 || i3 == 8192 || i3 == 16384) {
            i ^= i3;
            if (i3 == 256) {
                i2 = 65536;
            } else if (i3 == 512) {
                i2 = 131072;
            } else if (i3 == 1024) {
                i2 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
            } else if (i3 == 2048) {
                i2 = Constants.LOAD_RESULT_WITH_VDEX_ODEX;
            } else if (i3 == 4096) {
                i2 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
            } else if (i3 == 8192) {
                i2 = 2097152;
            } else if (i3 == 16384) {
                i2 = 4194304;
            }
            i |= i2;
        }
        return new int[]{sparseIntArray.get(i & 255, -1), sparseIntArray.get(i & 16776960, -1)};
    }
}
