package p000X;

import android.os.Bundle;

/* renamed from: X.MfF */
/* loaded from: classes9.dex */
public abstract class AbstractC47266MfF {
    public static Object A00(Bundle bundle, Class cls, String str) {
        if (!bundle.containsKey(str)) {
            throw AbstractC44815L6u.A0e("key %s is missing but required", new Object[]{str});
        }
        Object objCast = cls.cast(bundle.get(str));
        if (objCast != null) {
            return objCast;
        }
        throw AbstractC44815L6u.A0e("value for required key %s is null", new Object[]{str});
    }
}
