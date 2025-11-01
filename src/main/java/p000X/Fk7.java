package p000X;

import android.content.res.Resources;
import java.util.Arrays;

/* loaded from: classes7.dex */
public abstract class Fk7 {
    public static final String A00(Resources resources, C5XY c5xy, Object[] objArr, int i, int i2) {
        int iOrdinal = c5xy.ordinal();
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String string = iOrdinal != 1 ? resources.getString(i2, objArrCopyOf) : resources.getString(i, objArrCopyOf);
        C24750yX.A0C(string);
        return string;
    }
}
