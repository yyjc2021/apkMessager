package p000X;

import android.os.Bundle;

/* loaded from: classes9.dex */
public abstract class N4H {
    public static final Integer A00(Bundle bundle, Object obj, String str) {
        if (obj == null) {
            return null;
        }
        int iA00 = AbstractC42008Jth.A00(obj);
        bundle.putInt(str, iA00);
        return Integer.valueOf(iA00);
    }

    public static final Object A01(Bundle bundle, Class cls, String str) {
        int i = bundle.getInt(str, -1);
        if (i == -1) {
            return null;
        }
        return AbstractC42008Jth.A03(cls, Integer.valueOf(i));
    }
}
