package p000X;

import android.content.Context;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0r {
    public static final DPV A00(Context context, int i) {
        String strA0r = AbstractC22360AkL.A0r(context.getResources(), i, R.plurals._name_removed__res_0x7f1200e1);
        C24750yX.A0C(strA0r);
        DPV dpv = new DPV();
        dpv.A01 = strA0r;
        dpv.A00 = i * 3600000;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dpv;
    }
}
