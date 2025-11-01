package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;

/* renamed from: X.Mbi */
/* loaded from: classes9.dex */
public abstract class AbstractC47064Mbi {
    public static final int A00(Context context, C0A1 c0a1) {
        View viewA0B;
        C24750yX.A0G(context, 1);
        C08290Eo c08290Eo = c0a1.A00;
        int i = c08290Eo.A0C(8).A00;
        int i2 = c08290Eo.A0C(2).A00;
        Activity activityA07 = AbstractC44812L6r.A07(context);
        if (activityA07 != null && (viewA0B = ECF.A0B(activityA07)) != null) {
            if (viewA0B.getPaddingBottom() == 0) {
                return i;
            }
            int i3 = i - i2;
            if (i3 >= 0) {
                return i3;
            }
        }
        return 0;
    }
}
