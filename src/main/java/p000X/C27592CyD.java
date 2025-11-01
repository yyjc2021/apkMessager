package p000X;

import android.graphics.drawable.Drawable;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.CyD */
/* loaded from: classes6.dex */
public final class C27592CyD {
    public int A00;
    public Drawable A01;
    public Integer A02;

    public static C5D2 A00(Drawable drawable, Integer num, String str, int i, int i2) {
        C27592CyD c27592CyD = new C27592CyD();
        c27592CyD.A01 = drawable;
        c27592CyD.A02 = num;
        c27592CyD.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5D2 c5d2 = new C5D2();
        c5d2.A01 = c27592CyD;
        c5d2.A00 = i2;
        c5d2.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5d2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C27592CyD c27592CyD = (C27592CyD) obj;
                if (!C24750yX.areEqual(this.A02, c27592CyD.A02) || this.A00 != c27592CyD.A00 || !C24750yX.areEqual(this.A01, c27592CyD.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(C18O.A1a(this.A01, this.A02, this.A00));
    }
}
