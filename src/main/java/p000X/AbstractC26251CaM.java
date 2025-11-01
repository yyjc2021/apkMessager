package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* renamed from: X.CaM */
/* loaded from: classes6.dex */
public abstract class AbstractC26251CaM {
    public static final int[] A00(MigColorScheme migColorScheme, int i, int i2, int i3, boolean z, boolean z2) {
        if (!z2) {
            return new int[]{migColorScheme.BCk()};
        }
        int[] iArr = z ? BsJ.A0O : BsJ.A0P;
        if (i3 < 3 || i < 0 || i2 < 0) {
            return iArr;
        }
        double d = i3 / 3.0d;
        int i4 = (int) (i / d);
        if (i4 > 2) {
            i4 = 2;
        }
        int i5 = (int) (i2 / d);
        if (i5 > 2) {
            i5 = 2;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (i4 <= i5) {
            while (true) {
                AnonymousClass001.A1J(arrayListA0t, iArr[i4]);
                if (i4 == i5) {
                    break;
                }
                i4++;
            }
        }
        return AbstractC12100Xa.A18(arrayListA0t);
    }
}
