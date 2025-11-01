package p000X;

import android.content.Context;

/* loaded from: classes7.dex */
public abstract class EMO {
    public static final String A00(Context context, Integer num, boolean z) {
        int i;
        if (z) {
            return AbstractC22353AkE.A0v(context, 2132030026);
        }
        int iIntValue = num.intValue();
        if (iIntValue == 2) {
            i = 2132030029;
        } else if (iIntValue == 3) {
            i = 2132030032;
        } else if (iIntValue == 4) {
            i = 2132030027;
        } else if (iIntValue == 5) {
            i = 2132030031;
        } else {
            if (iIntValue != 1) {
                return "";
            }
            i = 2132030028;
        }
        return C18N.A0t(context, i);
    }
}
