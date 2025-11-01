package p000X;

import android.content.res.Resources;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.JDq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40421JDq {
    public static final int A00(Resources resources, boolean z) {
        int i;
        if (AbstractC36435HSq.A0I(resources) == 2) {
            i = C01882._name_removed__res_0x7f190015;
        } else {
            i = C01882._name_removed__res_0x7f19001b;
            if (z) {
                i = C01882._name_removed__res_0x7f190115;
            }
        }
        return resources.getDimensionPixelSize(i);
    }
}
