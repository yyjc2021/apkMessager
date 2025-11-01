package p000X;

import android.content.res.Resources;
import com.facebook.orca.R;

/* renamed from: X.7Ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156177Ud {
    public static final int A00(Resources resources, BSP bsp, StringBuilder sb) throws Resources.NotFoundException {
        String quantityString;
        int i = bsp.A03;
        int i2 = bsp.A01;
        int i3 = bsp.A02;
        int i4 = i + i2 + i3;
        Object obj = bsp.A04;
        if (obj == C0RG.A00 && i > 0) {
            quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f12013d, i, AnonymousClass001.A1Z(i));
        } else if (obj == C0RG.A01 && i2 > 0) {
            i = i2;
            quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f12013e, i2, AnonymousClass001.A1Z(i2));
        } else {
            if (obj != C0RG.A0C || i3 <= 0) {
                return 0;
            }
            i = i3;
            quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f12013c, i3, AnonymousClass001.A1Z(i3));
        }
        sb.append(quantityString);
        return i4 - i;
    }
}
