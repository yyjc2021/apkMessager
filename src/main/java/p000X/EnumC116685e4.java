package p000X;

import android.util.SparseArray;

/* renamed from: X.5e4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC116685e4 {
    UNKNOWN(0),
    GREEN(1),
    YELLOW(2),
    RED(3);

    public static final SparseArray A00 = new SparseArray();
    public final int mValue;

    static {
        for (EnumC116685e4 enumC116685e4 : values()) {
            A00.put(enumC116685e4.mValue, enumC116685e4);
        }
    }

    EnumC116685e4(int i) {
        this.mValue = i;
    }
}
