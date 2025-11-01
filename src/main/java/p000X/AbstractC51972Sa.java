package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.2Sa */
/* loaded from: classes2.dex */
public abstract class AbstractC51972Sa {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C4O8 A00(Context context, Integer num, int i) {
        int i2;
        C65992yo c65992yo;
        C24750yX.A0G(context, 0);
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            i2 = 0;
        } else if (iIntValue == 2) {
            i2 = -1;
        } else {
            if (iIntValue != 3) {
                if (iIntValue != 4) {
                    return new C4O8(context);
                }
                AnonymousClass671 anonymousClass671 = new AnonymousClass671(context);
                anonymousClass671.A00 = i;
                c65992yo = anonymousClass671;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c65992yo;
            }
            i2 = 1;
        }
        C65992yo c65992yo2 = new C65992yo(context);
        c65992yo2.A01 = i2;
        c65992yo2.A00 = i;
        c65992yo = c65992yo2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c65992yo;
    }

    public static final AbstractC36968HgI A01(int i, int i2, int i3, int i4) {
        if (i == -1) {
            return new C51554OvM(i3, i4);
        }
        if (i != 1) {
            if (i == Integer.MAX_VALUE) {
                return new C51553OvL();
            }
            switch (i) {
                case 2147483645:
                    return new C51533Oux(i2);
                case 2147483646:
                    return new C51555OvN();
            }
        }
        return null;
    }
}
