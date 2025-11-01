package p000X;

import android.os.Build;
import java.util.ArrayList;

/* renamed from: X.JmE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41709JmE {
    public final C273418w A00 = C273518x.A00(65777);

    public static final boolean A00(C41709JmE c41709JmE, String[] strArr) {
        if (Build.VERSION.SDK_INT >= 34) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (String str : strArr) {
                if (!C24750yX.areEqual(str, AbstractC22351AkC.A00(0))) {
                    arrayListA0t.add(str);
                }
            }
            strArr = (String[]) arrayListA0t.toArray(new String[0]);
        }
        return ((L77) C273418w.A0D(c41709JmE.A00)).A09(strArr);
    }

    public final boolean A01() {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((L77) C273418w.A0D(this.A00)).A08(AbstractC22351AkC.A00(0));
        }
        return false;
    }

    public final boolean A02(String[] strArr) {
        C24750yX.A0G(strArr, 0);
        return A00(this, strArr) || A01();
    }
}
