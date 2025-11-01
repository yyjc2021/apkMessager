package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.29j */
/* loaded from: classes2.dex */
public abstract class AbstractC480029j {
    public static final long A00(C49D c49d) {
        return A05(c49d, C01882._name_removed__res_0x7f19000d);
    }

    public static final long A01(C49D c49d) {
        return A05(c49d, C01882._name_removed__res_0x7f19000e);
    }

    public static final long A02(C49D c49d) {
        return A05(c49d, 2132344832);
    }

    public static final long A03(C49D c49d) {
        return A05(c49d, 2132344837);
    }

    public static final long A04(C49D c49d) {
        return A05(c49d, C01882._name_removed__res_0x7f19001b);
    }

    public static final long A05(C49D c49d, int i) {
        C24750yX.A0G(c49d, 0);
        return c49d.BAl().A05(i) | 9221401712017801216L;
    }

    @NeverInline
    public static final Drawable A06(C49D c49d, int i) {
        return A07(c49d, c49d.BAl().A07(i));
    }

    public static final Drawable A07(C49D c49d, int i) {
        C24750yX.A0G(c49d, 0);
        Drawable drawableA0A = c49d.BAl().A0A(i);
        if (drawableA0A != null) {
            return drawableA0A;
        }
        throw AbstractC10760Rg.A04("Drawable resource not found for ID #0x", Integer.toHexString(i));
    }

    public static final String A08(C49D c49d, int i) {
        C24750yX.A0G(c49d, 0);
        String strA0C = c49d.BAl().A0C(i);
        if (strA0C != null) {
            return strA0C;
        }
        throw AbstractC10760Rg.A04("String resource not found for ID #0x", Integer.toHexString(i));
    }

    public static final String A09(C49D c49d, Object obj, int i) {
        C24750yX.A0G(c49d, 0);
        C24750yX.A0G(obj, 2);
        String strA0D = c49d.BAl().A0D(i, obj);
        if (strA0D != null) {
            return strA0D;
        }
        throw AbstractC10760Rg.A04("String resource not found for ID #0x", Integer.toHexString(i));
    }

    public static final String A0A(C49D c49d, Object[] objArr, int i) {
        C24750yX.A0G(c49d, 0);
        String strA0D = c49d.BAl().A0D(i, Arrays.copyOf(objArr, objArr.length));
        if (strA0D != null) {
            return strA0D;
        }
        throw AbstractC10760Rg.A04("String resource not found for ID #0x", Integer.toHexString(i));
    }
}
