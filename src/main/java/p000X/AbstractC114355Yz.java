package p000X;

import android.content.Context;
import java.util.List;

/* renamed from: X.5Yz */
/* loaded from: classes4.dex */
public abstract class AbstractC114355Yz {
    public static final String A00(Context context, int i, int i2) {
        String string = context.getString(2132024714, Integer.valueOf(i), Integer.valueOf(i2));
        C24750yX.A0C(string);
        StringBuilder sb = new StringBuilder();
        AbstractC49542Gf.A08(null, sb, true);
        AbstractC49542Gf.A08(string, sb, true);
        String string2 = sb.toString();
        C24750yX.A0C(string2);
        return string2;
    }

    public static final String A01(E7D e7d, List list) {
        C24750yX.A0G(list, 1);
        Object objA0Z = AbstractC12100Xa.A0Z(list);
        if ((objA0Z instanceof C5BH) || (objA0Z instanceof C5BJ)) {
            return AbstractC22351AkC.A00(449);
        }
        if (!(objA0Z instanceof C5BL) && !(objA0Z instanceof C5BN)) {
            if (objA0Z instanceof C5BP) {
                return "android.widget.RadioButton";
            }
            if (!(e7d instanceof C109585Cb)) {
                return !(e7d instanceof C109765Ct) ? "android.widget.Button" : "android.widget.RadioButton";
            }
        }
        return "android.widget.CompoundButton";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A02(E7D e7d, List list) {
        AbstractC156937Xd abstractC156937Xd;
        C24750yX.A0G(list, 1);
        Object obj = (InterfaceC165347no) AbstractC12100Xa.A0Z(list);
        AbstractC156937Xd abstractC156937Xd2 = obj instanceof AbstractC156937Xd ? (AbstractC156937Xd) obj : null;
        return (abstractC156937Xd2 != null && abstractC156937Xd2.A00) || ((e7d instanceof AbstractC156937Xd) && (abstractC156937Xd = (AbstractC156937Xd) e7d) != null && abstractC156937Xd.A00);
    }
}
