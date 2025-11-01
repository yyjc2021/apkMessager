package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.SmL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57381SmL {
    public static final List A00(TWI twi, Integer num, int i) {
        int iA06;
        if (!twi.A0K) {
            int[] iArr = twi.A0L;
            if ((iArr.length / 5) - twi.A04 != 0) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (num != null) {
                    iA06 = num.intValue();
                } else {
                    iA06 = twi.A08;
                    if (iA06 < 0) {
                        iA06 = TWI.A06(twi, iArr, i);
                    }
                }
                if (i < 0) {
                    return arrayListA0t;
                }
                while (true) {
                    twi.A0b(i);
                    twi.A0P(i);
                    if (iA06 < 0) {
                        return arrayListA0t;
                    }
                    i = iA06;
                    iA06 = TWI.A06(twi, twi.A0L, iA06);
                }
            }
        }
        return C17700kr.A00;
    }
}
