package p000X;

import com.facebook.graphql.enums.EnumHelper;

/* renamed from: X.83V, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C83V {
    public static final Integer A00(String str) {
        C6HJ c6hj;
        int i;
        if (str == null || (c6hj = (C6HJ) EnumHelper.A00(str, C6HJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null) {
            return null;
        }
        int iOrdinal = c6hj.ordinal();
        if (iOrdinal == 1) {
            i = 2132023809;
        } else {
            if (iOrdinal != 2) {
                return null;
            }
            i = 2132023810;
        }
        return Integer.valueOf(i);
    }
}
