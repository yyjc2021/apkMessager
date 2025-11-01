package p000X;

import android.os.BaseBundle;

/* renamed from: X.Mc1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47083Mc1 {
    public static Integer A00(BaseBundle baseBundle) {
        String string = baseBundle.getString("JS_BRIDGE_EXTENSION_TYPE");
        if (string != null && string.length() != 0) {
            for (Integer num : C0RG.A00(5)) {
                if (C24750yX.areEqual(AbstractC47084Mc2.A00(num), string)) {
                    return num;
                }
            }
        }
        return C0RG.A0Y;
    }
}
