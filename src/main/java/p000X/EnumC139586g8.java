package p000X;

import android.util.SparseArray;

/* renamed from: X.6g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC139586g8 {
    NOT_CACHED(0, "NOT_CACHED"),
    CACHED(1, "CACHED"),
    SEMI_CACHED(2, "SEMI_CACHED"),
    NOT_APPLY(-1, "NOT_APPLY");

    public static final SparseArray A00 = new SparseArray();
    public final String mName;
    public final int mValue;

    static {
        for (EnumC139586g8 enumC139586g8 : values()) {
            A00.put(enumC139586g8.mValue, enumC139586g8);
        }
    }

    EnumC139586g8(int i, String str) {
        this.mValue = i;
        this.mName = str;
    }
}
