package p000X;

import android.content.Context;
import com.facebook.orca.R;

/* loaded from: classes6.dex */
public final class D98 {
    public static final D98 A00 = new D98();

    public static final String A00(Context context, C22614AoY c22614AoY) {
        C24750yX.A0G(c22614AoY, 1);
        return C18N.A0t(context, c22614AoY.A01 == C1CQ.OUTGOING_REQUEST ? 2132030349 : 2132030348);
    }

    public final C22614AoY A01(C22614AoY c22614AoY, E9U e9u) {
        C24750yX.A0G(c22614AoY, 0);
        C1CQ c1cq = c22614AoY.A01;
        int iOrdinal = c1cq.ordinal();
        if (iOrdinal == 5) {
            C22614AoY c22614AoYA00 = C22614AoY.A00(c22614AoY, C1CQ.OUTGOING_REQUEST, c1cq, 831);
            e9u.Cv2(c22614AoY, c22614AoYA00);
            return c22614AoYA00;
        }
        if (iOrdinal != 4) {
            return c22614AoY;
        }
        C22614AoY c22614AoYA002 = C22614AoY.A00(c22614AoY, C1CQ.CAN_REQUEST, c1cq, 831);
        e9u.AE7(c22614AoY);
        return c22614AoYA002;
    }

    public final String A02(Context context, C122265pH c122265pH) {
        int i;
        int i2;
        C24750yX.A0G(c122265pH, 1);
        Integer num = c122265pH.A02;
        if (num == C0RG.A00) {
            if (!c122265pH.A09 || (i2 = c122265pH.A00) <= 0) {
                return " ";
            }
            String strA0r = AbstractC22360AkL.A0r(context.getResources(), i2, R.plurals._name_removed__res_0x7f1200e5);
            C24750yX.A0F(strA0r);
            return strA0r;
        }
        if (num == C0RG.A01) {
            i = 2132022895;
        } else {
            if (num != C0RG.A0C) {
                return " ";
            }
            i = 2132022903;
        }
        return AbstractC22353AkE.A0v(context, i);
    }

    public final String A03(Context context, C22614AoY c22614AoY) {
        int i;
        C24750yX.A0G(c22614AoY, 1);
        C1CQ c1cq = c22614AoY.A01;
        if (c1cq == C1CQ.CAN_REQUEST) {
            if (c22614AoY.A02 != C1CQ.OUTGOING_REQUEST) {
                int i2 = c22614AoY.A00;
                if (i2 <= 0) {
                    return " ";
                }
                String strA0r = AbstractC22360AkL.A0r(context.getResources(), i2, R.plurals._name_removed__res_0x7f1200e5);
                C24750yX.A0F(strA0r);
                return strA0r;
            }
            i = 2132030352;
        } else {
            if (c1cq != C1CQ.OUTGOING_REQUEST) {
                return " ";
            }
            i = 2132030353;
        }
        return C18N.A0t(context, i);
    }
}
