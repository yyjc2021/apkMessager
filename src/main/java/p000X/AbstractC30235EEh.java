package p000X;

/* renamed from: X.EEh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30235EEh {
    public static final FN5 A00(String str) {
        if (str != null && str.length() != 0) {
            for (FN5 fn5 : FN5.A00) {
                if (C24750yX.areEqual(fn5.loggingName, str)) {
                    return fn5;
                }
            }
        }
        return FN5.A0P;
    }

    public static final boolean A01(FN5 fn5) {
        if (fn5 == null) {
            return true;
        }
        AbstractC33291Fn7 abstractC33291Fn7 = AbstractC33291Fn7.$redex_init_class;
        int iOrdinal = fn5.ordinal();
        return iOrdinal == 0 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 1;
    }
}
