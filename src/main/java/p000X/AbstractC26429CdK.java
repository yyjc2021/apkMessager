package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.CdK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26429CdK {
    public static final Drawable A00(C41681s6 c41681s6, MigColorScheme migColorScheme, boolean z) {
        float f;
        boolean zA01 = C0BV.A01(migColorScheme.BHB());
        int iBOc = zA01 ? migColorScheme.BOc() : migColorScheme.Abf();
        if (z) {
            f = 0.54f;
        } else {
            f = 0.07f;
            if (zA01) {
                f = 0.2f;
            }
        }
        return AbstractC50172Iv.A05(AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f19000a), AbstractC43351vP.A06(iBOc, (int) (255.0f * f)));
    }
}
